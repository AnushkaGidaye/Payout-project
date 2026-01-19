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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Export_RegisterFile;
import com.prodata.Payoutprocess.repo.RegisterRepo;

@Service
public class RegisterRepoImpl implements RegisterRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource dataSource;

	
	Date date = Calendar.getInstance().getTime();
	DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
	String today = Formatter.format(date);
	
	@Override
	public List<String> fetchFileName() { // upload file

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[RegisterFile] where Flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> fetchuploadName() { // upload file

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[RegisterFile] where Flag = 'Y'",
				String.class);
	}

	@Override
	public boolean uplRegisterBasefile(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplBaseFileRegister](?) }");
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
	public boolean uplEpmCallLogFile(String string) {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		try {
			// System.out.println(string + "input of sp");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplRegisterEPMCallLog](?) }");
			jdbctemplate.update("update [payout].[dbo].[RegisterEPMCallLog] set upl_date = '" + today + "'");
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
	public boolean uplSamplingStatusConso(String string) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		
		try {
			// System.out.println(string + "input of sp");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplRegisterSamplingConso](?) }");
			
			jdbctemplate.update("update [payout].[dbo].[RegisterSamplingConso] set upl_date = '"+today+"'");
			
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
	public boolean uplRegisterTOF(String string) {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		try {
			// System.out.println(string + "input of sp");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplRegisterTOF](?) }");
			jdbctemplate.update("update [payout].[dbo].[RegisterSamplingConso] set upl_date = '"+today+"'");
			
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
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

//		jdbctemplate.update(
//				"insert into [payout].[dbo].[YesturdayRegisterMasterConsoBKP] select * from [payout].[dbo].[RegisterMasterConso]");

 
		
//		jdbctemplate.update(
//				"insert into [payout].[dbo].[RegisterMasterConso] (policyNo,sacstyp,sacsCurBal,userProfile,datime)  select RLDGACCT,SACSTYP,SACSCURBAL,USER_PROFILE,DATIME from [payout].[dbo].[RegisterMailFile]");
//	
	
		jdbctemplate.update("delete from [payout].[dbo].[RegisterMasterConso] where  upl_date = '" + today + "'");
		
		jdbctemplate.update(
				"insert into [payout].[dbo].[RegisterMasterConso] (policyNo,sacstyp,sacsCurBal,userProfile,datime,upl_date)  select policyNo,SACSTYP,SACSCURBAL,USER_PROFILE,DATIME,upl_date from [payout].[dbo].[RegisterMailFile]");

		
//		jdbctemplate.update("INSERT INTO [payout].[dbo].[RegisterMasterConso] \r\n"
//			    + "    (policyNo, sacstyp, sacsCurBal, userProfile, datime)\r\n"
//			    + "SELECT \r\n"
//			    + "    RLDGACCT, SACSTYP, SACSCURBAL, USER_PROFILE, DATIME\r\n"
//			    + "FROM \r\n"
//			    + "    [payout].[dbo].[RegisterMailFile] AS rmf\r\n"
//			    + "WHERE \r\n"
//			    + "    NOT EXISTS (\r\n"
//			    + "        SELECT 1\r\n"
//			    + "        FROM [payout].[dbo].[RegisterMasterConso] AS rmc\r\n"
//			    + "        WHERE rmc.policyNo = rmf.RLDGACCT\r\n"
//			    + "    )");

//		jdbctemplate.update(
//				"update [payout].[dbo].[RegisterMasterConso] set upl_date = '" + today + "' where upl_date is null ");
 		
		jdbctemplate.update("delete from [payout].[dbo].[RegisterMasterConso] where sacstyp ='PS'");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[RegisterMasterConso] SET datime = FORMAT(CAST(LEFT(datime, 10) AS DATE), 'dd-MM-yyyy') WHERE ISDATE(LEFT(datime, 10)) = 1");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[RegisterMasterConso]  SET todayDate = FORMAT(GETDATE(), 'dd-MM-yyyy') WHERE todayDate IS NULL OR ISDATE(LEFT(todayDate, 10)) = 1");

//		jdbctemplate.update(
//				"DELETE FROM [payout].[dbo].[RegisterMasterConso] WHERE TRY_CAST(datime AS DATE) IS NOT NULL AND TRY_CAST(datime AS DATE) < DATEFROMPARTS(YEAR(GETDATE()) - 1, 1, 1)");

//		jdbctemplate.update(
//				"DELETE FROM [RegisterMasterConso] WHERE TRY_CAST(CONVERT(DATETIME, datime, 105) AS DATETIME) IS NOT NULL AND YEAR(TRY_CAST(CONVERT(DATETIME, datime, 105) AS DATETIME)) NOT IN (YEAR(GETDATE()), YEAR(GETDATE()) - 1)");

		
		jdbctemplate.update("DELETE FROM [payout].[dbo].[RegisterMasterConso] WHERE TRY_CAST(datime AS DATE) IS NOT NULL AND YEAR(TRY_CAST(datime AS DATE)) NOT IN (2024, 2025, 2026)");
		
		jdbctemplate.update("DELETE FROM [RegisterMasterConso] WHERE TRY_CAST(CONVERT(DATETIME, datime, 105) AS DATETIME) IS NOT NULL AND YEAR(TRY_CAST(CONVERT(DATETIME, datime, 105) AS DATETIME)) NOT IN (2024, 2025, 2026)");

		jdbctemplate.update(
				"UPDATE [RegisterMasterConso]  SET ageing = DATEDIFF(DAY,  TRY_CAST(SUBSTRING(LTRIM(RTRIM(datime)), 7, 4) + '-' +  SUBSTRING(LTRIM(RTRIM(datime)), 4, 2) + '-' +  SUBSTRING(LTRIM(RTRIM(datime)), 1, 2) AS DATETIME),  GETDATE())  WHERE   TRY_CAST(SUBSTRING(LTRIM(RTRIM(datime)), 7, 4) + '-' +  SUBSTRING(LTRIM(RTRIM(datime)), 4, 2) + '-' +  SUBSTRING(LTRIM(RTRIM(datime)), 1, 2) AS DATETIME) IS NOT NULL;");

		jdbctemplate.update(
				"update a set a.prn = b.prn,a.payDate = b.payDate,a.authDate=b.authDate,a.remark=b.YesRemark,a.reason =b.reason,a.accNo=b.accNo,a.ifscCode=b.ifscCode,a.nmCode=b.nmCode,a.mode=b.YesMode,a.oneRsName =b.oneRsName,a.cordysRemark=b.cordysRemark from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[YesturdayRegisterMasterConsoBKP] b  where a.policyNo = b.policyNo");

		
		
		jdbctemplate.update("DELETE FROM [payout].[dbo].[RegisterMasterConso] WHERE sacsCurBal not like '-%'");
		
//		jdbctemplate.update("UPDATE [payout].[dbo].[RegisterMasterConso]  \r\n"
//				+ "SET sacsCurBal = LEFT(sacsCurBal, CHARINDEX('.', sacsCurBal) + 2)  \r\n"
//				+ "WHERE sacsCurBal LIKE '%.%';");
//		

//		jdbctemplate.update("delete from [payout].[dbo].[RegisterMasterConso] where LEN(policyNo) > 8");
		jdbctemplate.update(
				"update a set a.ageingBucket = b.ageing   from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[tbl_RegisterAging] b  where a.ageing = b.days");
		jdbctemplate.update(
				"WITH CTE AS (\r\n"
				+ "    SELECT *, ROW_NUMBER() OVER (PARTITION BY policyNo ORDER BY callId DESC) AS rn\r\n"
				+ "    FROM [payout].[dbo].[RegisterEPMCallLog]\r\n"
				+ ")\r\n"
				+ "UPDATE a\r\n"
				+ "SET a.callDesc = c.callDesc, \r\n"
				+ "    a.recDate = c.recvdDateDateFormat\r\n"
				+ "FROM [payout].[dbo].[RegisterMasterConso] a\r\n"
				+ "JOIN CTE c ON a.policyNo = c.policyNo\r\n"
				+ "WHERE c.rn = 1;");
	
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[RegisterMasterConso]  \r\n"
				+ "SET recDate = FORMAT(TRY_CONVERT(DATETIME, recDate, 107), 'dd-MM-yyyy') where recDate is not null");
	
		
		jdbctemplate.update(
				"update a set  a.tof=b.callType from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterTOF] b  where a.policyNo = b.contractNo");

		jdbctemplate.update(
				"update a set  a.tof=b.callType from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterTOF] b  where a.policyNo = b.contractNo");
		jdbctemplate.update(
				"update a set  a.source=b.source,a.holdcallDesc = b.calldesc,a.ownership = b.ownership,a.department=b.department,a.callId = b.[call id] from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[holdfile] b  where a.policyNo = b.[contract no]");
		jdbctemplate.update(
				"update a set  a.ChqPolicyNo=b.policyNo,a.chqCallId = b.callId from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterChequeReprocessingMis] b  where a.policyNo = b.policyNo");
		jdbctemplate.update(
				" update a set  a.clientNumber=b.customerclientno, a.customerName = b.custfullname,a.applicationNumber=b.applicationno, a.policystatus= b.policystatus  from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[Registerbasic_d] b  where a.policyNo = b.contractno");

		jdbctemplate.update(
				"update a set  a.assigneeId=b.clntnum from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterglregqueryR2] b  where a.policyNo = b.contractno");
		jdbctemplate.update(
				"update a set  a.assigneeName=b.custfullname from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterglregqueryR3] b  where a.assigneeId = b.clientnumber");
		jdbctemplate.update(
				"update a set  a.productcode = b.productcode,  a.deathDate=b.deathdate ,a.mwpa = b.srcebus from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterglregqueryR1] b  where a.policyNo = b.contractno");
		jdbctemplate.update(
				"WITH OrderedData AS (\r\n"
				+ "    SELECT *, ROW_NUMBER() OVER (PARTITION BY ContractNo ORDER BY PRN DESC) AS rn\r\n"
				+ "    FROM [payout].[dbo].[tbl_TotElectronic]\r\n"
				+ "    WHERE PaymentReason IN ('GCB', 'SB', 'RP_AM', 'RP_FRU', 'RP_SB', 'FRULIP', 'RP_GCB', 'RP_MU', 'RP_EO', 'EO', 'AM', 'MU')\r\n"
				+ ")\r\n"
				+ "UPDATE a\r\n"
				+ "SET  \r\n"
				+ "    a.TOTCustName = b.CustomerName,  \r\n"
				+ "    a.TOTPRN = b.PRN,  \r\n"
				+ "    a.clientId = b.ClientID,  \r\n"
				+ "    a.reqnType = b.ReqnType,  \r\n"
				+ "    a.paymentReason = b.PaymentReason,  \r\n"
				+ "    a.TOTAuthDate = b.AuthDate,  \r\n"
				+ "    a.statusDecision = b.StatusDecision,  \r\n"
				+ "    a.TOTRemark = b.Remarks,  \r\n"
				+ "    a.TOTFinalRemark = b.FinalRemark  \r\n"
				+ "FROM [payout].[dbo].[RegisterMasterConso] a  \r\n"
				+ "JOIN OrderedData b ON a.policyNo = b.ContractNo  \r\n"
				+ "WHERE b.rn = 1;\r\n"
				+ "");
		jdbctemplate.update(
				"WITH OrderedData AS (\r\n"
				+ "    SELECT *, ROW_NUMBER() OVER (PARTITION BY ContractNo ORDER BY PRNNo DESC) AS rn\r\n"
				+ "    FROM [payout].[dbo].[tbl_totcheque]\r\n"
				+ "    WHERE PaymentReason IN ('GCB', 'SB', 'RP_AM', 'RP_FRU', 'RP_SB', 'FRULIP', 'RP_GCB', 'RP_MU', 'RP_EO', 'EO', 'AM', 'MU')\r\n"
				+ ")\r\n"
				+ "UPDATE a\r\n"
				+ "SET  \r\n"
				+ "    a.TOTCustName = b.CustomerName,  \r\n"
				+ "    a.TOTPRN = b.PRNNo,  \r\n"
				+ "    a.clientId = b.ClientNo,  \r\n"
				+ "    a.reqnType = b.PaymentType,  \r\n"
				+ "    a.paymentReason = b.PaymentReason,  \r\n"
				+ "    a.TOTAuthDate = b.AuthDate,  \r\n"
				+ "    a.statusDecision = b.FinalDestination,  \r\n"
				+ "    a.TOTRemark = b.FinalDecision,  \r\n"
				+ "    a.TOTFinalRemark = b.StandardRemarks  \r\n"
				+ "FROM [payout].[dbo].[RegisterMasterConso] a  \r\n"
				+ "JOIN OrderedData b ON a.policyNo = b.ContractNo  \r\n"
				+ "WHERE b.rn = 1;\r\n"
				+ "");
		jdbctemplate.update(
				"update a set  a.sampling=b.sampling, a.SamplingRemark= b.remark2,a.rsName=b.rs1Name,a.rsStatus=b.remarkOners from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterSamplingConso] b  where a.TOTPRN = b.reqnNo");
		jdbctemplate.update(
				"update a set  a.callSource=b.callsource from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[cncfile] b  where a.policyNo = b.policyno and b.callsource = 'Legal'");
		jdbctemplate.update(
				" update a set  a.legalMis=b.callSource from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[registerLegalMIS] b  where a.policyNo = b.policyno");
		jdbctemplate.update(
				"update a set  a.baseNonBase=b.payoutDate from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[RegisterCoiBaseFile] b  where a.policyNo = b.policy");
		jdbctemplate.update(
				"update a set  a.reason=b.reason from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[CoiMisReversalReprocess] b  where a.policyNo = b.chdrNum and a.reason is null");
		jdbctemplate.update(
				"update a set  a.finalRemark=b.finalRemark from [payout].[dbo].[RegisterMasterConso] a, [payout].[dbo].[CoiMisReversalReprocess] b  where a.policyNo = b.chdrNum and a.finalRemark is null");
		
		jdbctemplate.update(
				"update [payout].[dbo].[RegisterMasterConso] set baseNonBase = 'Base' where baseNonBase is not null");

		jdbctemplate.update(
				"update [payout].[dbo].[RegisterMasterConso] set baseNonBase = 'Non base' where baseNonBase is null");

		return false;
	}

	@Override
	public List<String> fetchdownloadlistName() { // upload file

		return jdbctemplate.queryForList("select [FileNames] from [payout].[dbo].[RegisterExportFileName] ",
				String.class);
	}

	@Override
	public List<Export_RegisterFile> RegisterMasterExportOKCase(String startdate, String enddate) {

		final String query = "select policyNo,applicationNumber,policyStatus,productCode,sacstyp,sacsCurBal,userProfile,datime,todayDate,ageing,ageingBucket,mode,prn,payDate,authDate,remark,reason,accNo,ifscCode,nmCode,YesMode,oneRsName,cordysRemark,callDesc,recDate,ChqPolicyNo,chqCallId,tof,source,holdcallDesc,ownership,department,callId,clientNumber,customerName,assigneeId,assigneeName,deathDate,mwpa,TOTCustName,TOTPRN,clientId,reqnType,paymentReason,TOTAuthDate,statusDecision,TOTRemark,TOTFinalRemark,status,work,sampling,SamplingRemark,rsName,rsStatus,callSource,legalMis,baseNonBase from [payout].[dbo].[RegisterMasterConso] where upl_date between '"+ startdate + "' and '" + enddate + "'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_RegisterFile>>() {

			@Override
			public List<Export_RegisterFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_RegisterFile> onersdataList = new ArrayList<Export_RegisterFile>();
				while (rs.next()) {
					Export_RegisterFile oners = new Export_RegisterFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47),
							rs.getString(48), rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52),
							rs.getString(53), rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}

	@Override
	public boolean uplRegisterMIS(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplRegisterMISYesturday](?) }");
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
