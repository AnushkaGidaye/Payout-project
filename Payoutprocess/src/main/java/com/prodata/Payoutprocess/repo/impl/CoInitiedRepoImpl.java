package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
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
						+ "Amount,Mode,Type,ProductCode,PRN,PayeeName,AccountNo,IFSC,upl_date)select AUTHDATE,CHDRNUM,TTMPRCNO\r\n"
						+ ",CLNTNUM,SAP_NAME,AMOUNT,REMARK,PYMTSURC,CNTTYPE,REQNNO,SAP_NAME,BANKACCKEY,IFSC,upl_date from [payout].[dbo].[tbl_CoiniCpdEle]\r\n"
						+ "WHERE  REQNNO NOT IN (SELECT REQNNO FROM [payout].[dbo].[tbl_CoInitiatedMis]) and PYMTSURC in ('Mu','EO','GCB','FRULIP','IA')");
		jdbctemplate.update(
				"update a set a.DueDate=b.[Date] from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[tbl_CoinitiedbaseFile] b where a.PolicyNo=b.[Contract]");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis] set Bifurcation='BASE' where DueDate is not null  and  DueDate!='NA'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis] set DueDate='NA',Bifurcation='NON BASE' where DueDate is null");
		jdbctemplate.update(
				"update a set a.ProductName=b.ProductName from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[tbl_CoinitiedProductFile] b where a.ProductCode=b.ProductCode");
		jdbctemplate.update(
				"update a set a.HoldReason=b.[source] from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[holdfile] b where a.PolicyNo=b.[contract no]");
		jdbctemplate.update(
				"update a set a.FinalRemark=DISBURSAL_FINAL_STATUS from [payout].[dbo].[tbl_CoInitiatedMis] a ,[payout].[dbo].[tbl_DisbursalTOTFile] b where  a.PRN=b.REQNNO");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis] set FinalRemark='REVERSED' where HoldReason is not null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis] set FinalRemark='Processed' where FinalRemark!='REVERSED'");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_CoInitiatedMis] SET AuthDate = CONVERT(varchar(10), AuthDate, 105)");
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_CoInitiatedMis] set AuthDate = FORMAT(cast(AuthDate as date),'dd-MM-yyyy')");
		jdbctemplate.update(
				"update a set a.BeneficiaryNameAsPerBank=b.RS1_Name,a.OneRsStatus=b.RemarkOners,a.FinRemOnersSampling=b.FinalRemarkOners from  [payout].[dbo].[tbl_CoInitiatedMis]  a ,[payout].[dbo].[tbl_coiniSamplingStatus] b where a.AccountNo=b.BANKACCKEY and  b.PYMTSURC in ('GCB','EO','FRULIP','IA','MU','SB')");

		jdbctemplate.update(
				"update a set a.AssigneeName=b.AssigneeName from  [payout].[dbo].[tbl_CoInitiatedMis]  a, [payout].[dbo].[tbl_CoIniContractBO] b where a.PolicyNo=b.contractno");

		jdbctemplate.update(
				"update a set a.ReprocessPRN=b.ReprocessPRN,a.Reason=b.DelayRemark from [payout].[dbo].[tbl_CoInitiatedMis] a,[payout].[dbo].[tbl_CoiniReversalReprocess] b where a.PolicyNo=b.CHDRNUM");

		jdbctemplate
				.update("update [payout].[dbo]. [tbl_CoInitiatedMis] set Reason='Done' where ReprocessPRN is not null");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis]  set Status='Success' , Remark='Matched' where FinRemOnersSampling='Ok To Process OneRS'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_CoInitiatedMis]  set Status='Failed' , Remark='Mismatched' where FinRemOnersSampling!='Ok To Process OneRS'");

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
	public String insert_payoutContractLevel(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertReversalReprocess(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertClientMargerBo(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertRgisterBoBFSF(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<CoIniModel> coIniMISExportfile(String startdate, String enddate) {

		final String query = "select AuthDate,DueDate,PolicyNo,AppNo,ClientNo,OwnerBeneficiaryName,AssigneeName,Amount,Mode,Type,Bifurcation,ProductCode,ProductName,PRN,PayeeName,ReprocessPRN,Reason,PayeeName,\r\n"
				+ "AccountNo,IFSC,BeneficiaryNameAsPerBank,OneRsStatus,Remark,Status,FinalRemark,HoldReason,'PRODATA' from  [payout].[dbo].[tbl_CoInitiatedMis] where  upl_date  between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<CoIniModel>>() {
			@Override
			public List<CoIniModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<CoIniModel> studentList = new ArrayList<CoIniModel>();
				while (rs.next()) {
					CoIniModel student = new CoIniModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public boolean uploadSamplingStatus(String string) {
		try (Connection con = datasource.getConnection()) {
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

	@Override
	public List<CoIniModel> clientMargerExportfile(String startdate, String enddate) {
		
	
		
		jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMargerExport] (\r\n"
				+ "    PAYDATE, AUTHDATE, CLNTNUM, REQNNO, AMOUNT, REQNTYPE, CHDRNUM, TTMPRCNO, SAP_NAME, CNTTYPE, PYMTSURC,\r\n"
				+ "    BANKACCKEY, IFSC, BANKDESC, BANKKEY, REMARK, upl_date, upl_name\r\n"
				+ ")\r\n"
				+ "SELECT \r\n"
				+ "    PAYDATE, AUTHDATE, CLNTNUM, REQNNO, AMOUNT, REQNTYPE, CHDRNUM, TTMPRCNO, SAP_NAME, CNTTYPE, PYMTSURC,\r\n"
				+ "    BANKACCKEY, IFSC, BANKDESC, BANKKEY, REMARK, upl_date, upl_name\r\n"
				+ "FROM \r\n"
				+ "    [payout].[dbo].[tbl_CoiniCpdEle] src\r\n"
				+ "WHERE \r\n"
				+ "    NOT EXISTS (\r\n"
				+ "        SELECT 1 \r\n"
				+ "        FROM [payout].[dbo].[tbl_ClientMargerExport] dest\r\n"
				+ "        WHERE src.REQNNO = dest.REQNNO\r\n"
				+ "    )");

		jdbctemplate.update(
				"update a set a.OwnRemark=b.BoOwnRemark from [payout].[dbo].[tbl_ClientMargerExport] a ,[payout].[dbo].[tbl_ClientMargerBo] b where a.CHDRNUM=b.ContractNumber");

		jdbctemplate.update(  //GCB Conso file backend store procedure upload  Facilities only
				"update a set a.GcbPolicy=b.ContractNo from [payout].[dbo].[tbl_ClientMargerExport] a, [payout].[dbo].[tbl_GcbConso] b where a.CHDRNUM=b.ContractNo");

		final String query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,'',AMOUNT,REQNTYPE,PYMTSURC,CHDRNUM,OwnRemark from [payout].[dbo].[tbl_ClientMargerExport] where OwnRemark='CM' and GcbPolicy is null and   upl_date  between '"
				+ startdate + "' and '" + enddate + "'";

		 System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<CoIniModel>>() {
			@Override
			public List<CoIniModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<CoIniModel> studentList = new ArrayList<CoIniModel>();
				while (rs.next()) {
					CoIniModel student = new CoIniModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<CoIniModel> bankFundedSelfFunded(String startdate, String enddate) {

		
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CpdEleToday]");
		
		jdbctemplate.update("insert into [payout].[dbo].[tbl_CpdEleToday]([PAYDATE] ,[AUTHDATE] ,[CLNTNUM] ,[REQNNO] ,[AMOUNT] ,[REQNTYPE] ,[CHDRNUM] ,[TTMPRCNO] ,\r\n"
				+ "[SAP_NAME] ,[CNTTYPE] ,[PYMTSURC] ,[BANKACCKEY] ,[IFSC] ,[BANKDESC] ,[BANKKEY] ,[REMARK] ,[upl_date] ,[upl_name]) select [PAYDATE] ,[AUTHDATE] ,[CLNTNUM] ,[REQNNO] ,[AMOUNT] ,[REQNTYPE] ,\r\n"
				+ "[CHDRNUM] ,[TTMPRCNO] ,[SAP_NAME] ,[CNTTYPE] ,[PYMTSURC] ,[BANKACCKEY] ,[IFSC] ,[BANKDESC] ,[BANKKEY] ,[REMARK] ,[upl_date]\r\n"
				+ ",[upl_name]  from [payout].[dbo].[tbl_CoiniCpdEle]  where tbl_CoiniCpdEle.upl_date=(SELECT CAST( GETDATE() AS Date ))");
		
		jdbctemplate.update("update a set a.ClntnumRgisterBO=b.CLNTNUM from   [payout].[dbo]. [tbl_CpdEleToday] a ,  [payout].[dbo].[tbl_RegisterBoBFSF] b where a.CHDRNUM=b.Contract");
		
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_CpdEleToday] set RemarkBFSF='Reverse',ReasonBFSF='Self Funded' where ClntnumRgisterBO='00161187' and  CLNTNUM=ClntnumRgisterBO");
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_CpdEleToday] set RemarkBFSF='OK'  where ClntnumRgisterBO='00161187' and  CLNTNUM!=ClntnumRgisterBO");
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_CpdEleToday] set RemarkBFSF='OK' where ClntnumRgisterBO!='00161187' and  CLNTNUM=ClntnumRgisterBO");
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_CpdEleToday] set RemarkBFSF='Reverse',ReasonBFSF='Bank Funded'  where ClntnumRgisterBO!='00161187' and CLNTNUM!=ClntnumRgisterBO");

		final String query = "select CHDRNUM,REQNNO,RemarkBFSF,ReasonBFSF from [payout].[dbo].[tbl_CpdEleToday] where PYMTSURC!='IA' and RemarkBFSF='Reverse' and  upl_date  between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<CoIniModel>>() {
			@Override
			public List<CoIniModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<CoIniModel> studentList = new ArrayList<CoIniModel>();
				while (rs.next()) {
					CoIniModel student = new CoIniModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

}
