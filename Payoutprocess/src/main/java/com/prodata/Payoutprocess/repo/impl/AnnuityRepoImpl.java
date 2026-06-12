package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;
import com.prodata.Payoutprocess.model.Export_ClientMergerFile;
import com.prodata.Payoutprocess.repo.AnnuityRepo;
import com.prodata.Payoutprocess.model.Annuity_EPM_FileExport;
import com.prodata.Payoutprocess.model.Annuity_MIS_FileExport;

@Service
public class AnnuityRepoImpl implements AnnuityRepo {

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	private DataSource dataSource;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[AnnuityFileName] where flag='Y'",
				String.class);
	}

	@Override
	public boolean exeQuery() {
		
//		final String query = "" 
		return false;
	}
	
	

	@Override
	public List<Export_AnnuityFile> annuityFile(String startdate, String enddate) {

		final String query = "select chdrNum,repNum,applicationNo,nextPayDate,regPay,callDesc,recvDate,mandateRefNo,reqType,effectiveDate, \r\n"
				+ " nmCode,bankAccNo,mandateStatus,ifsc_code,mergeIfsc,deathDate,nmCode,payMode,remark,trusteeclientid,trusteename,deathDate, \r\n"
				+ " clientNumber,custFullName, samplingAccountNo,originalStatus,originalNameStatus,sampling,samplingRemark,'REAMARK2',true_false, oneRsName,OneRsAccNo,BankRemark \r\n"
				+ " from  [payout].[dbo].[Annity_File] where  convert(date,nextPayDate,105) between '"+ startdate + "' and '" + enddate + "'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_AnnuityFile>>() {
			@Override
			public List<Export_AnnuityFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_AnnuityFile> studentList = new ArrayList<Export_AnnuityFile>();
				while (rs.next()) {
					Export_AnnuityFile student = new Export_AnnuityFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22)
							, rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27)
							, rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),rs.getString(32),rs.getString(33),rs.getString(34));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}
	

	

		@Override
		public List<Export_AnnuityFile> annuityEPMFile(String startdate, String enddate) {

						
			
			jdbctemplate.update(

				    "TRUNCATE TABLE [payout].[dbo].[Annuity_EPM_FileExport]"

				);


				// ==========================================
				// STEP 2 : INSERT ONLY REQUIRED DATA
				// ==========================================

				jdbctemplate.update(

				    "INSERT INTO [payout].[dbo].[Annuity_EPM_FileExport] " +
				    "(PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SAP_NAME,PYMTSURC,BANKACCKEY,BANKDESC,BANKKEY,IFSC,Calldesc,RecvdDateDateFormat,EPM_AC)"  +
				    "SELECT A.PAYDATE,A.AUTHDATE,A.CLNTNUM,A.REQNNO,A.PAYAMT,A.REQNTYPE,A.CHDRNUM,A.TTMPRCNO,ISNULL(A.LGIVNAME,'') + ' ' +ISNULL(A.LSURNAME,'') AS SAP_NAME,A.PYMTSURC,A.BANKACCKEY,A.BANKDESC,A.BANKKEY,A.IFSC,ISNULL(T.Calldesc,'') AS Calldesc,ISNULL(T.RecvdDateDateFormat,'') AS RecvdDateDateFormat," +

				     // ==========================================
				    // EPM ACCOUNT LOGIC
				    // ==========================================

				    "CASE WHEN T.Calldesc LIKE '%Account NO:%' THEN LTRIM(RTRIM(SUBSTRING(T.Calldesc,CHARINDEX('Account NO:', T.Calldesc) + LEN('Account NO:'),CASE WHEN PATINDEX('%[^0-9]%',SUBSTRING( T.Calldesc,CHARINDEX('Account NO:', T.Calldesc) + LEN('Account NO:'),50)) > 0 THEN PATINDEX('%[^0-9]%',SUBSTRING( T.Calldesc, CHARINDEX('Account NO:', T.Calldesc) + LEN('Account NO:'), 50 )) - 1 ELSE 50 END ) )) ELSE '' END AS EPM_AC " +

					// ==========================================
				    // MAIN TABLE
				    // ==========================================

				    "FROM [payout].[dbo].[Annuity_0430_upload] A " +


					"INNER JOIN ( SELECT Policyno, Calldesc, RecvdDateDateFormat, Callid FROM ( SELECT REPLACE(LTRIM(RTRIM(Policyno)),' ','') AS Policyno, Calldesc, RecvdDateDateFormat, Callid, ROW_NUMBER() OVER ( PARTITION BY REPLACE(LTRIM(RTRIM(Policyno)),' ','') ORDER BY Callid DESC ) AS RN FROM [payout].[dbo].[Annuity_CallDetails_Temp] ) X WHERE RN = 1 ) T " +
				    
					// POLICY MATCH
				    // ==========================================

				    "ON REPLACE(LTRIM(RTRIM(A.CHDRNUM)),' ','') = T.Policyno WHERE LTRIM(RTRIM(UPPER(A.PYMTSURC))) IN ('EO','FRULIP','GCB','MU','PL','SB') AND ISNULL(LTRIM(RTRIM(A.REQNTYPE)),'') <> '1'");


				// ==========================================
				// FINAL QUERY
				// ==========================================

				final String query =
						"SELECT PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SAP_NAME,PYMTSURC,BANKACCKEY,BANKDESC,BANKKEY,IFSC,Calldesc,RecvdDateDateFormat,EPM_AC " +
						"FROM [payout].[dbo].[Annuity_EPM_FileExport]";
		
			System.out.println(query);

			return jdbctemplate.query(query,
			        new ResultSetExtractor<List<Export_AnnuityFile>>() {			@Override
			public List<Export_AnnuityFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_AnnuityFile> onersdataList = new ArrayList<Export_AnnuityFile>();
				while (rs.next()) {
					Export_AnnuityFile oners = new Export_AnnuityFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4),rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8),rs.getString(9), rs.getString(10),
							rs.getString(11), rs.getString(12),rs.getString(13),
							rs.getString(14), rs.getString(15),rs.getString(16), rs.getString(17));

					onersdataList.add(oners);

				}
				return onersdataList;

			}

		});

	}
		
		@Override
		public List annuityMISFile(String startdate, String enddate) {

		    final String query =
		            "SELECT Cont_no,Date,Client_ID,PRN,Amt,mode " +
		            "FROM [payout].[dbo].[Annuity_MIS__Sheet1_FileExport] " +
		            "WHERE CONVERT(date,Date,105) BETWEEN '" + startdate + "' AND '" + enddate + "'";

		    return jdbctemplate.query(query,
		            new ResultSetExtractor<List<Annuity_MIS_FileExport>>() {

		        		        	@Override
		        	public List<Annuity_MIS_FileExport> extractData(ResultSet rs)
		        	        throws SQLException, DataAccessException {

		        	    List<Annuity_MIS_FileExport> transactionList =
		        	            new ArrayList<Annuity_MIS_FileExport>();

		        	    while (rs.next()) {

		        	        Annuity_MIS_FileExport rs1 = new Annuity_MIS_FileExport();

		        	        rs1.setContNo(rs.getString(1));
		        	        rs1.setDate(rs.getString(2));
		        	        rs1.setClientId(rs.getString(3));
		        	        rs1.setPrn(rs.getString(4));
		        	        rs1.setAmt(rs.getString(5));
		        	        rs1.setMode(rs.getString(6));

		        	        transactionList.add(rs1);
		        	    }

		        	    return transactionList;
		        	}		    });
		}		
		
		
	@Override
	public int getLatestCountPartial(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select  count(*) from  [payout].[dbo].[Annity_File] where  remark  = 'Partial OK' and assignto = ? and upl_date = ?",
				Integer.class, empId, currentdate);
	}

	@Override
	public AnnuityFile getappDetailsPartial(String empId) {

		AnnuityFile getData = null;

		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[Annity_File] where remark  = 'Partial OK' ",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[Annity_File] set appLockedDate=null,[assignto]=NULL where remark  = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) [chdrNum],applicationNo,deuDate,deathDate,mandateRefNo,reqType,clientNumber,callDesc,bankAccNo,ifsc_code,MICR_Code,mergeIfsc,Bank_Name,nmCode,Branch_Name,custFullName,oneRsName,OneRsAccNo,OneRsIfscCode,BankStatus,BankRemark  from [payout].[dbo].[Annity_File] where (assignto is null or assignto = '')  and remark  = 'Partial OK' order by deuDate desc",
						new AnnuityFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [assignto]=?,appLockedDate=GETDATE() where [chdrNum]=(select top(1) [chdrNum] from [payout].[dbo].[Annity_File] where (assignto is null or assignto = '') and remark  = 'Partial OK' order by deuDate desc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [appLockedDate]=null,[assignto]=NULL where [appLockedDate] < dateadd(mi,-15,getdate()) and remark  = 'Partial OK'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public AnnuityFile getappDetailsNTBC(String empId) {

		AnnuityFile getData = null;

		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[Annity_File] where  remark = 'NEED TO BE CHECK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[Annity_File] set appLockedDate=null,[assignto]=NULL where remark = 'NEED TO BE CHECK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) [chdrNum],applicationNo,deuDate,deathDate,mandateRefNo,reqType,clientNumber,callDesc,bankAccNo,ifsc_code,MICR_Code,mergeIfsc,Bank_Name,nmCode,Branch_Name,custFullName,oneRsName,OneRsAccNo,OneRsIfscCode,BankStatus,BankRemark  from [payout].[dbo].[Annity_File] where   remark = 'NEED TO BE CHECK' order by deuDate desc",
						new AnnuityFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [assignto]=?,appLockedDate=GETDATE() where [chdrNum]=(SELECT TOP (1) [chdrNum] FROM [payout].[dbo].[Annity_File] where remark = 'NEED TO BE CHECK')",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [appLockedDate]=null,[assignto]=NULL where remark = 'NEED TO BE CHECK'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	private static class AnnuityFileRowMapper implements RowMapper<AnnuityFile> {
		@Override
		public AnnuityFile mapRow(ResultSet rs, int rowNum) throws SQLException {

			AnnuityFile annuityFile = new AnnuityFile();

			annuityFile.setPolicyNo(rs.getString("chdrNum"));
			annuityFile.setApplicationNo(rs.getString("applicationNo"));
			annuityFile.setDeuDate(rs.getString("deuDate"));
			annuityFile.setDeathDate(rs.getString("deathDate"));
			annuityFile.setMandateRefNo(rs.getString("mandateRefNo"));
			annuityFile.setPaymentMode(rs.getString("reqType"));
			annuityFile.setClientNumber(rs.getString("clientNumber"));
			annuityFile.setCallDesc(rs.getString("callDesc"));
			annuityFile.setAccNumber(rs.getString("bankAccNo"));
			annuityFile.setIfscCode(rs.getString("ifsc_code"));
			annuityFile.setMicrcode(rs.getString("MICR_Code"));
			annuityFile.setMergeifsc(rs.getString("mergeIfsc"));
			annuityFile.setBankname(rs.getString("Bank_Name"));
			annuityFile.setNmcode(rs.getString("nmCode"));
			annuityFile.setBranchname(rs.getString("Branch_Name"));
			annuityFile.setCustomername(rs.getString("custFullName"));
			annuityFile.setOnersname(rs.getString("oneRsName"));
			annuityFile.setOnersaccno(rs.getString("OneRsAccNo"));
			annuityFile.setOnersifsc(rs.getString("OneRsIfscCode"));
			annuityFile.setBankStatus(rs.getString("BankStatus"));
			annuityFile.setBankRemarks(rs.getString("BankRemark"));

			return annuityFile;
		}
	}

	@Override
	public AnnuityFile searchpolicyPartialOk(String policyData) {

		AnnuityFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select [chdrNum],applicationNo,deuDate,deathDate,mandateRefNo,reqType,clientNumber,callDesc,bankAccNo,ifsc_code,MICR_Code,mergeIfsc,Bank_Name,nmCode,Branch_Name,custFullName,oneRsName,OneRsAccNo,OneRsIfscCode,BankStatus,BankRemark from [payout].[dbo].[Annity_File] where [chdrNum] =  ? and flag = 'Y' and remark = 'PARTIAL OK'",
				new AnnuityFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public AnnuityFile searchpolicyNeedToBeCheck(String policyData) {

		AnnuityFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select [chdrNum],applicationNo,deuDate,deathDate,mandateRefNo,reqType,clientNumber,callDesc,bankAccNo,ifsc_code,MICR_Code,mergeIfsc,Bank_Name,nmCode,Branch_Name,custFullName,oneRsName,OneRsAccNo,OneRsIfscCode,BankStatus,BankRemark from [payout].[dbo].[Annity_File] where [chdrNum] =  ? and flag = 'Y' and remark = 'NEED TO BE CHECK'",
				new AnnuityFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public int updateUserPartial(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[Annity_File] set [assignto] = NULL where [chdrNum] =(SELECT TOP (1) [chdrNum] FROM  [payout].[dbo].[Annity_File] where [assignto] = ? and flag = 'Y' and remark = 'PARTIAL OK')",
				empId);

		return i;
	}

	@Override
	public List<String> discripancytag() {

		return jdbctemplate.queryForList(
				"select distinct [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'",
				String.class);
	}

	@Override
	public int getLatestCountNTBC(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[Annity_File] where [assignto]=? and  upl_date=? and remark  = 'Need To Be Check'",
				Integer.class, empId, currentdate);
	}

	@Override
	public int updateUserNTBC(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[Annity_File] set [assignto] = NULL where [chdrNum] =(SELECT TOP (1) [chdrNum] FROM  [payout].[dbo].[Annity_File] where [assignto] = ?  and remark  = 'Need To Be Check')",
				empId);

		return i;
	}

	@Override
	public boolean insertpartialok(AnnuityFile annuity, String policyno) {

		try {

			if (annuity.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ? , [Discrepancy_Reason] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'DISCREPANCY CASE' where [chdrNum] = ? and [remark]='PARTIAL OK'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(),
						annuity.getDiscripancytag(), annuity.getRemarkby(), annuity.getRemarkdate(),
						annuity.getRemarks(), annuity.getPolicyNo());

			} else if (annuity.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ? , [Discrepancy_Reason] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'DISCREPANCY CASE'  where [chdrNum] = ? and [remark]='PARTIAL OK'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(),
						annuity.getDiscripancytag(), annuity.getRemarkby(), annuity.getRemarkdate(),
						annuity.getRemarks(), annuity.getPolicyNo());

			} else if (annuity.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ?  , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'REFER TO IPRU'  where [chdrNum] = ? and [remark]='PARTIAL OK'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(), annuity.getRemarkby(),
						annuity.getRemarkdate(), annuity.getRemarks(), annuity.getPolicyNo());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [Name_Discrepancy] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'OK TO PROCESS'  where [chdrNum] = ? and [remark]='PARTIAL OK'",
						annuity.getCheckName(), annuity.getRemarkby(), annuity.getRemarkdate(), annuity.getRemarks(),
						annuity.getPolicyNo());

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertneedtobecheck(AnnuityFile annuity, String policyno) {

		try {

			if (annuity.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ? , [Discrepancy_Reason] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? ,final_Remarks = 'DISCREPANCY CASE'  where [chdrNum] = ? and remark  = 'Need To Be Check'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(),
						annuity.getDiscripancytag(), annuity.getRemarkby(), annuity.getRemarkdate(),
						annuity.getRemarks(), annuity.getPolicyNo());

			} else if (annuity.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ? , [Discrepancy_Reason] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'DISCREPANCY CASE'  where [chdrNum] = ? and remark  = 'Need To Be Check'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(),
						annuity.getDiscripancytag(), annuity.getRemarkby(), annuity.getRemarkdate(),
						annuity.getRemarks(), annuity.getPolicyNo());

			} else if (annuity.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ?  , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? ,final_Remarks = 'REFER TO IPRU'  where [chdrNum] = ? and remark  = 'Need To Be Check'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(), annuity.getRemarkby(),
						annuity.getRemarkdate(), annuity.getRemarks(), annuity.getPolicyNo());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [Name_Discrepancy] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'OK TO PROCESS' where [chdrNum] = ? and remark  = 'Need To Be Check'",
						annuity.getCheckName(), annuity.getRemarkby(), annuity.getRemarkdate(), annuity.getRemarks(),
						annuity.getPolicyNo());

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public List<AnnuityFile> marqueCount() {
		return null;

//		List<BaseFileStatus> li = jdbctemplate.query(
//				"select (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y') as partialOk,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y') as needToBeCheck,(select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark = 'OK TO PROCESS' and [accno remark] != 'No Mandate') as okToProcess,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] != 'No Mandate') as oneRsNotFound,(select count(*) as count from [payout].[dbo].[payoutfile] where current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate') as discrepancy",
//				new MarqueRowMapper());
//		return li;
	}
	
	@Override
	public boolean uploadAnnuityCallDetails(String fileName) {

	    try {

	        Connection con = dataSource.getConnection();

	        CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_Annuity_CallDetails_upload](?) }" );

	        cs.setString(1, fileName);
            cs.execute();
            cs.close();
            con.close();

	    }

	    catch (Exception e) {

	        e.printStackTrace();
           return false;
	    }

	    return true;
	}	
	
	@Override
	public boolean uploadDisbursalSpool(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[Sp_AnnuitySamplingConso](?) }"); // store
																											// procedure
																											// name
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


		
//	private static class MarqueRowMapper implements RowMapper<BaseFileStatus> {
//		@Override
//		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
//			BaseFileStatus marque = new BaseFileStatus();
//			marque.setPartialOk(rs.getString("partialOk"));
//			marque.setNeedToBeCheck(rs.getString("needToBeCheck"));
//			marque.setOkToProcess(rs.getString("okToProcess"));
//			marque.setOneRsNotFound(rs.getString("oneRsNotFound"));
//			marque.setDiscrepancyCases(rs.getString("discrepancy"));
//			return marque;
//		}
//	}

}
