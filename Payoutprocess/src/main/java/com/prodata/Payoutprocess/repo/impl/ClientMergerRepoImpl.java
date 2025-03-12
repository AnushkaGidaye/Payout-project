package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Export_ClientMergerFile;
import com.prodata.Payoutprocess.repo.ClientMergerRepo;

@Service
public class ClientMergerRepoImpl implements ClientMergerRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource dataSource;

	@Override
	public List<String> fetchFileName() { // upload file

		return jdbctemplate.queryForList(
				"select [FileNames] from [payout].[dbo].[ClientMergerFileName] where Flag = 'Y' order by [FileNames]",
				String.class);
	}

	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"insert into [payout].[dbo].[ClientMergerConso] (payDate,authDate,clntNum,reqnNo,amount,reqnType,chdrNum,ttmPrcNo,sapName,cntType,pymtSurc,bankAccKey,ifsc,bankDesc,bankKey ) \r\n"
						+ "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,CONCAT(LGIVNAME,LSURNAME) as SAPNAME, CNTTYPE,PYMTSURC,BANKACCKEY,IFSC,BANKDESC,BANKKEY from [payout].[dbo].[tbl_disbursalspool]");

		jdbctemplate.update(
				"insert into [payout].[dbo].[ClientMergerConsoForCPD] (payDate,authDate,clntNum,reqnNo,amount,reqnType,chdrNum,ttmPrcNo,sapName,cntType,pymtSurc,bankAccKey,ifsc,bankDesc,bankKey ) \r\n"
						+ "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,CONCAT(LGIVNAME,LSURNAME) as SAPNAME, CNTTYPE,PYMTSURC,BANKACCKEY,IFSC,BANKDESC,BANKKEY from [payout].[dbo].[tbl_disbursalspool]");

		jdbctemplate.update(
				"update [payout].[d	bo].[ClientMergerConso] set upl_date = '" + today + "' where upl_date is null ");

		jdbctemplate.update(
				"update [payout].[dbo].[ClientMergerConsoForCPD] set upl_date = '" + today + "' where upl_date is null ");

				
		jdbctemplate.update(
				"update [payout].[dbo].[ClientMergerConsoForCPD] set remark = 'ELECTRONIC' where reqnType != '1'");

		jdbctemplate
				.update("update [payout].[dbo].[ClientMergerConsoForCPD] set remark = 'CHEQUE' where reqnType = '1'");


		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]  \r\n"
				+ "WHERE chdrNum IN (SELECT chdrNum FROM [payout].[dbo].[ClientMergerConsoReport])");

		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]  \r\n"
				+ "WHERE chdrNum IN (SELECT policyNo FROM [payout].[dbo].[ClientMergerCopyOfConso])");

		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]  \r\n"
				+ "WHERE chdrNum IN (SELECT policyNo FROM [payout].[dbo].[ClientMergerRawData])");

		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]  \r\n"
				+ "WHERE chdrNum IN (SELECT policyNo FROM [payout].[dbo].[ClientMergerGCBConso])");

		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]  \r\n"
				+ "WHERE chdrNum IN (SELECT policyno FROM [payout].[dbo].[ClientMergerGCBConsoPayoutFile])");

		jdbctemplate.update(
				"update a set a.chqEleTot = 'ELE'  from [payout].[dbo].[ClientMergerConso] a,[payout].[dbo].[tbl_TotElectronic] b where a.chdrNum=b.ContractNo");

		jdbctemplate.update(
				"update a set a.chqEleTot = 'CHQ'  from [payout].[dbo].[ClientMergerConso] a,[payout].[dbo].[tbl_totcheque] b where a.chdrNum=b.ContractNo");

//		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]\r\n"
//				+ "WHERE chdrNum IN (SELECT ContractNo FROM [payout].[dbo].[tbl_TotElectronic])"); 
//  	
//		jdbctemplate.update("DELETE FROM [payout].[dbo].[ClientMergerConso]\r\n"
//				+ "WHERE chdrNum IN (SELECT ContractNo FROM [payout].[dbo].[tbl_totcheque])"); 

		return false;
	}

	@Override
	public List<String> fetchdownloadlistName() {

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[ClientMergerExportFileName] ",
				String.class);
	}

	@Override
	public List<Export_ClientMergerFile> ClientMergerExport(String startdate, String enddate) {

		final String query = "select payDate,authDate,clntNum,reqnNo,amount,reqnType,chdrNum,ttmPrcNo,sapName,cntType,pymtSurc,bankAccKey,ifsc,bankDesc,bankKey  from [payout].[dbo].[ClientMergerConso] where chqEleTot is null and pymtSurc !='IA' and upl_date between '"+ startdate + "' and '" + enddate +"'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_ClientMergerFile>>() {

			@Override
			public List<Export_ClientMergerFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_ClientMergerFile> onersdataList = new ArrayList<Export_ClientMergerFile>();
				while (rs.next()) {
					Export_ClientMergerFile oners = new Export_ClientMergerFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public List<Export_ClientMergerFile> BankFundedExport(String startdate, String enddate) {

		final String query = "select chdrNum,reqnNo, 'Reverse' as reason, BankSelfRemark   from [payout].[dbo].[ClientMergerConsoForCPD] where BankSelfRemark is not null  AND BankSelfRemark = 'BANK FUNDED' and upl_date between '"+ startdate + "' and '" + enddate +"'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_ClientMergerFile>>() {

			@Override
			public List<Export_ClientMergerFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_ClientMergerFile> onersdataList = new ArrayList<Export_ClientMergerFile>();
				while (rs.next()) {
					Export_ClientMergerFile oners = new Export_ClientMergerFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public List<Export_ClientMergerFile> SelfFundedExport(String startdate, String enddate) {

		final String query = "select chdrNum,reqnNo, 'Reverse' as reason, BankSelfRemark   from [payout].[dbo].[ClientMergerConsoForCPD] where BankSelfRemark is not null and glClientNo = '00161187' and clntNum = '00161187' and upl_date between '"+startdate+"' and '"+enddate+"'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_ClientMergerFile>>() {

			@Override
			public List<Export_ClientMergerFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_ClientMergerFile> onersdataList = new ArrayList<Export_ClientMergerFile>();
				while (rs.next()) {
					Export_ClientMergerFile oners = new Export_ClientMergerFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public List<Export_ClientMergerFile> ClientCpdEleExport(String startdate, String enddate) {

		final String query = "select payDate,authDate,clntNum,reqnNo,amount,reqnType,chdrNum,ttmPrcNo,sapName,cntType,pymtSurc,bankAccKey,ifsc,bankDesc,bankKey,remark  from [payout].[dbo].[ClientMergerConsoForCPD] where upl_date between '"+ startdate + "' and '" + enddate +"'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_ClientMergerFile>>() {

			@Override
			public List<Export_ClientMergerFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_ClientMergerFile> onersdataList = new ArrayList<Export_ClientMergerFile>();
				while (rs.next()) {
					Export_ClientMergerFile oners = new Export_ClientMergerFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

}
