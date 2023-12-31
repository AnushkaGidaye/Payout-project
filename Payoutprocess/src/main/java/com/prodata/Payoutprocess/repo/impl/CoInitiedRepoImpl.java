package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.CoIniModel;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Component
@Service
public class CoInitiedRepoImpl implements CoInitedRepo {

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	private DataSource datasource;

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList(
				"select [Filename] from [payout].[dbo].[CoInitiatedMISUploadFile] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFetchFileName() {

		return jdbctemplate.queryForList("select [filename] from [payout].[dbo].[coIniExportFile] where flag='Y'",
				String.class);

	}

	@Override
	public boolean executquery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_CoInitiatedMis] (AuthDate,PolicyNo,AppNo,ClientNo,OwnerBeneficiaryName,\r\n"
						+ "Amount,Mode,Type,ProductCode,PRN,PayeeName,AccountNo,IFSC)select AUTHDATE,CHDRNUM,TTMPRCNO\r\n"
						+ ",CLNTNUM,SAP_NAME,AMOUNT,REMARK,PYMTSURC,CNTTYPE,REQNNO,SAP_NAME,BANKKEY,IFSC from [payout].[dbo].[tbl_CoiniCpdEle]\r\n"
						+ "WHERE REQNNO NOT IN (SELECT REQNNO FROM [payout].[dbo].[tbl_CoInitiatedMis])");
		jdbctemplate.update(
				"update a set a.DueDate=b.[Date] from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[tbl_CoinitiedbaseFile] b where a.PolicyNo=b.[Contract]");
		jdbctemplate
				.update("update [payout].[dbo].[tbl_CoInitiatedMis] set Bifurcation='BASE' where DueDate is not null");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis] set DueDate='NA' , Bifurcation='NON BASE' where DueDate is null");
		jdbctemplate.update("update a set a.ProductName=b.ProductName from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[tbl_CoinitiedProductFile] b where a.ProductCode=b.ProductCode");
		jdbctemplate.update("update a set a.HoldReason=b.[source] from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[holdfile] b where a.PolicyNo=b.[contract no]");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		return false;

	}

	@Override
	public String insertCoInibase(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertCpdELE(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertProCode(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<CoIniModel> coIniMISExportfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean uploadSamplingStatus(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplSamplingFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

}
