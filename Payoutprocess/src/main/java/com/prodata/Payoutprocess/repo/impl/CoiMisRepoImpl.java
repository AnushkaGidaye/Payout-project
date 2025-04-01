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

import com.prodata.Payoutprocess.model.Export_coiMisFile;
import com.prodata.Payoutprocess.repo.CoiMisRepo;

@Service
public  class CoiMisRepoImpl implements CoiMisRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource dataSource;


	@Override
	public List<String> fetchdownloadlistName() { // upload file

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[COIMISExportFileName] ",
				String.class);
	}

	@Override
	public List<String> fetchFileName() { // upload file

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[CoiMiSFileName] where Flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> fetchuploadName() { // upload file

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[CoiMiSFileName] where Flag = 'Y'",
				String.class);
	}

	@Override
	public List<Export_coiMisFile> CoiMisMasterExportOKCase(String startdate, String enddate) {

		final String query = "SELECT \r\n"
				+ "    authDate, dueDate, policyNo, appNo, clientNo, ownerBeneficiaryName, assigneeName, \r\n"
				+ "    amount, mode, type, bifurcation, productCode, productName, prn, payeeName, \r\n"
				+ "    reprocessPrn, reason,  payeeName2, accountNo, ifsc, \r\n"
				+ "    beneficiaryNameAsPerBank, oneRsStatus, remark, status, finalRemark, \r\n"
				+ "    holdReason, actionedBy \r\n"
				+ "FROM [payout].[dbo].[COI_MIS_Export_Conso] where upl_date between '"+ startdate + "' and '" + enddate + "'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_coiMisFile>>() {

			@Override
			public List<Export_coiMisFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_coiMisFile> onersdataList = new ArrayList<Export_coiMisFile>();
				while (rs.next()) {
					Export_coiMisFile oners = new Export_coiMisFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		
		
	//		jdbctemplate.update(
	//				"truncate table [payout].[dbo].[COI_MIS_Export_Conso]");
	 
		
		jdbctemplate.update(
				"insert into [payout].[dbo].[COI_MIS_Export_Conso] (authDate,clientNo,prn,amount,policyNo,appNo,ownerBeneficiaryName,productCode,type,accountNo,ifsc,mode) \r\n"
				+ "select authDate,clntNum,reqnNo,amount,chdrNum,ttmPrcNo,sapName,cntType,pymtSurc,bankAccKey,ifsc,remark from [payout].[dbo].[CoiMisCpdEle]");

		jdbctemplate.update(
				"update [payout].[dbo].[COI_MIS_Export_Conso] set upl_date = '" + today + "' where upl_date is null ");
		
		jdbctemplate.update(
				"update a set  a.holdReason=b.source from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[holdfile] b  where a.policyNo = b.[contract no]");

		jdbctemplate.update(
				"update a set  a.holdReason=b.source from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[holdfile] b  where a.policyNo = b.[contract no]");

		jdbctemplate.update(
				"update   a set  a.dueDate=b.payoutDate from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[RegisterCoiBaseFile] b  where a.policyNo = b.policy");

		jdbctemplate.update(
				"update   a set  a.dueDate=b.payoutDate from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[RegisterCoiBaseFile] b  where a.policyNo = b.policy");

		jdbctemplate.update(
				"update   a set  a.bifurcation='Base' from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[RegisterCoiBaseFile] b  where a.policyNo = b.policy");

		jdbctemplate.update(
				"update [payout].[dbo].[COI_MIS_Export_Conso]  set bifurcation = 'NON BASE' where bifurcation is null");
		 	
		jdbctemplate.update(
				"update a set  a.assigneeId=b.clntnum from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[RegisterglregqueryR2] b  where a.policyNo = b.contractno");
	 	
		jdbctemplate.update(
				"update a set  a.assigneeName=b.custfullname from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[RegisterglregqueryR3] b  where a.assigneeId = b.clientnumber");
		jdbctemplate.update(
				"update a set  a.productname=b.ProductName from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[COI_MIS_ProductCode] b  where a.productCode = b.productCode");
		
		jdbctemplate.update(
				" WITH OrderedData AS (\r\n"
				+ "    SELECT *, ROW_NUMBER() OVER (PARTITION BY reqnNo ORDER BY reqnNo DESC) AS rn\r\n"
				+ "    FROM [payout].[dbo].[CoiMisReversalReprocess]\r\n"
				+ ")\r\n"
				+ "UPDATE a\r\n"
				+ "SET  \r\n"
				+ "    a.reason = b.finalRemark,  \r\n"
				+ "    a.reprocessPrn = b.reprocessPrn  \r\n"
				+ "FROM [payout].[dbo].[COI_MIS_Export_Conso] a  \r\n"
				+ "JOIN OrderedData b ON a.prn = b.reqnNo  \r\n"
				+ "WHERE b.rn = 1;");
	
//		jdbctemplate.update(
//				"update a set  a.reason=b.finalRemark ,a.reprocessPrn = b.reqnNo from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[CoiMisReversalReprocess] b  where a.prn = b.reqnNo");
	
		jdbctemplate.update(
				"update a set  a.beneficiaryNameAsPerBank = b.rs1Name, a.oneRsStatus= b.remarkOners,a.remark=b.finalRemarkOners from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[RegisterSamplingConso] b  where a.accountNo = b.accountNo");
	
		jdbctemplate.update(
				"update a set  a.finalRemark=b.disbursalFinalStatus  from [payout].[dbo].[COI_MIS_Export_Conso] a, [payout].[dbo].[CoiMISCordysSpool] b  where a.prn = b.reqnNo");
	
		jdbctemplate.update(
				"update  [payout].[dbo].[COI_MIS_Export_Conso]  set   actionedBy = 'PRODATA' ");
	
		jdbctemplate.update(
				"update  [payout].[dbo].[COI_MIS_Export_Conso]  set   payeeName = ownerBeneficiaryName , payeeName2 = ownerBeneficiaryName ");
	
		jdbctemplate.update(
				"update  [payout].[dbo].[COI_MIS_Export_Conso]  set remark = 'Mismatch' where remark in ('Partial Ok','Need To Check')");

		jdbctemplate.update(
				"update  [payout].[dbo].[COI_MIS_Export_Conso]  set remark = 'Match' where remark in ('Ok To Process OneRS')");

		jdbctemplate.update(
				"update  [payout].[dbo].[COI_MIS_Export_Conso]  set status = 'PROCESSED' where remark in ('Match')");

		jdbctemplate.update(
				"update [payout].[dbo].[COI_MIS_Export_Conso] set status = 'REVERSED' where remark in ('Mismatch')");
							
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[COI_MIS_Export_Conso] SET authDate = CONVERT(VARCHAR, TRY_CAST(LEFT(authDate, 10) AS DATE), 105) WHERE TRY_CAST(LEFT(authDate, 10) AS DATE) IS NOT NULL");
	
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[COI_MIS_Export_Conso]\r\n"
				+ "SET dueDate = FORMAT(CAST(dueDate AS DATETIME), 'dd-MM-yyyy')");
	
		
		
	 
		return false;
	}

}
