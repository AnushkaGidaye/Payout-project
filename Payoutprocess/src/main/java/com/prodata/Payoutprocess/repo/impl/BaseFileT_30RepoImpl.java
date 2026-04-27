package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT30;
import com.prodata.Payoutprocess.repo.BaseFileT_30Repo;
 
 
@Service
public class BaseFileT_30RepoImpl implements BaseFileT_30Repo {

	@Autowired
	private JdbcTemplate jdbctemplate;

	
	@Override
	public List<BaseFileStatus> baseFileStatusT30() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaseFileStatus> countOfT30() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getLatestCountDataEntry(String empId, String currentdate) {
		// TODO Auto-generated method stub		 
		return 0;
	}

	@Override
	public int updateUserPartial(String empId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	
	//add remark epm call log
	@Override
	public BaseFileT30 getappDetailsDataEntry(String empId) {

		BaseFileT30 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT30] where T30_Flag='N' and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set appLockedDate=null,T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate())\r\n"
					+ "and T30_Flag='Y' and  T30_Remarks = 'DataEntryPool' select count(*) \r\n"
					+ "from [payout].[dbo].[tbl_payoutfileT30] where T30_Flag='N' and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						" select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName\r\n"
						+ ",T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,\r\n"
						+ "assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid\r\n"
						+ ",trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] \r\n"
						+ "where T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')  and T30_Flag = 'N'  order by T30_DueDate Asc\r\n"
						+ "",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT30] set T30_assignto=?,appLockedDate=GETDATE() \r\n"
						+ " where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT30] \r\n"
						+ " where (T30_assignto is null or T30_assignto = '') and T30_Flag = 'N' and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU') \r\n"
						+ " order by T30_DueDate Asc)",
						empId);

				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set	appLockedDate=null, \r\n"
						+ "T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T30_Flag='N' and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFileT30 getappDetailsPartial(String empId) {

		BaseFileT30 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT30] where T30_flag='N' and T30_Remarks = 'Partial OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set appLockedDate=null,T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T30_flag='N' and  T30_Remarks = 'Partial OK' select count(*) from [payout].[dbo].[tbl_payoutfileT30] where T30_flag='Y' and T30_Remarks = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks='Partial OK'  and T30_Flag = 'N'  order by T30_DueDate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT30] set T30_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT30] where (T30_assignto is null or T30_assignto = '') and T30_flag = 'N' and  T30_Remarks = 'Partial OK' order by T30_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT30] set	appLockedDate=null,T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T30_Flag='N' and T30_Remarks = 'Partial OK'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFileT30 getappDetailsNtbc(String empId) {

		BaseFileT30 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT30] where T30_Flag='N' and T30_Remarks = 'Need To Be Check'",
					Integer.class);
			
//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT30] set appLockedDate=null,T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T30_Flag='Y'select count(*) from [payout].[dbo].[tbl_payoutfileT30] where T30_flag='N' and T30_Remarks = 'Need To Be Check'");

			
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set appLockedDate=null,T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T30_Flag='Y'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_assignto=NULL where T30_Flag='N' and T30_Remarks = 'Need To Be Check'");

			
			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,\r\n"
						+ "T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc\r\n"
						+ " ,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason\r\n"
						+ " from [payout].[dbo].[tbl_payoutfileT30]\r\n"
						+ " where (T30_assignto is null or T30_assignto = '')\r\n"
						+ " and T30_Flag = 'N' and T30_Remarks = 'Need To Be Check'\r\n"
						+ " order by maturitydate Asc",
						new BaseFileRowMapper());
				
//				jdbctemplate.update(
//						"update [payout].[dbo].[tbl_payoutfileT30] set T30_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT30] where (T30_assignto is null or T30_assignto = '') and T30_Flag='N' and T30_Remarks = 'Need To Be Check' order by T30_DueDate Asc)",
//						empId);
				
//				jdbctemplate.update("UPDATE TOP (1) [payout].[dbo].[tbl_payoutfileT30]\r\n"
//						+ "SET T30_assignto = ?, \r\n"
//						+ "    appLockedDate = GETDATE()\r\n"
//						+ "WHERE (T30_assignto IS NULL OR T30_assignto = '')\r\n"
//						+ "  AND T30_Flag = 'N'\r\n"
//						+ "  AND T30_Remarks = 'Need To Be Check'\r\n"
//						+ "ORDER BY T30_DueDate ASC");
				
				
//				jdbctemplate.update(
//					    "UPDATE TOP (1) [payout].[dbo].[tbl_payoutfileT30] " +
//					    "SET T30_assignto = ?, appLockedDate = GETDATE() " +
//					    "WHERE (T30_assignto IS NULL OR T30_assignto = '') " +
//					    "AND T30_Flag = 'N' " +
//					    "AND T30_Remarks = 'Need To Be Check' " +
//					    "ORDER BY T30_DueDate ASC",
//					    empId   // ✅ this is required
//					);
				
				
				jdbctemplate.update(
					    "UPDATE t SET T30_assignto = ?, appLockedDate = GETDATE() " +
					    "FROM ( " +
					    "   SELECT TOP (1) * " +
					    "   FROM [payout].[dbo].[tbl_payoutfileT30] WITH (ROWLOCK, READPAST, UPDLOCK) " +
					    "   WHERE (T30_assignto IS NULL OR T30_assignto = '') " +
					    "   AND T30_Flag = 'N' " +
					    "   AND T30_Remarks = 'Need To Be Check' " +
					    "   ORDER BY T30_DueDate ASC " +
					    ") t",
					    empId
					);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT30] set appLockedDate=null,T30_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T30_Flag='N' and T30_Remarks = 'Need To Be Check'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	private static class BaseFileRowMapper implements RowMapper<BaseFileT30> {
		@Override
		public BaseFileT30 mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileT30 baseFileModel = new BaseFileT30();

			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custfullname"));
			baseFileModel.setApplicationno(rs.getString("appno"));
			baseFileModel.setT30_AccNo(rs.getString("T30_AccNo"));
			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setT30_onersaccno(rs.getString("T30_onersaccno"));
			baseFileModel.setT30_sheet_BeneName(rs.getString("T30_sheet_BeneName"));
			baseFileModel.setT30_onersifsc(rs.getString("T30_onersifsc"));
			baseFileModel.setT30_bank_status(rs.getString("T30_bank_status"));
			baseFileModel.setT30_bank_remark(rs.getString("T30_bank_remark"));
			baseFileModel.setMicrcode(rs.getString("micrcode"));
			baseFileModel.setMergeifsc(rs.getString("mergeifsc"));
			baseFileModel.setBankname(rs.getString("bankname"));
 			baseFileModel.setBranchname(rs.getString("branchname"));
			baseFileModel.setDeuDate(rs.getString("maturitydate"));
			baseFileModel.setType(rs.getString("type"));
			baseFileModel.setAssignedid(rs.getString("assigneeid"));
			baseFileModel.setAssignedname(rs.getString("assigneename"));
			baseFileModel.setSrcebus(rs.getString("srcebus"));
			baseFileModel.setDeathDate(rs.getString("deathdate"));
			baseFileModel.setEpmRecevDate(rs.getString("recvd30"));
			baseFileModel.setEpmAccNumber(rs.getString("epmac"));
			baseFileModel.setEpmCallDesc(rs.getString("calldesc30"));
			baseFileModel.setTrusteeclientid(rs.getString("trusteeclientid"));
			baseFileModel.setTrusteename(rs.getString("trusteename"));
			baseFileModel.setT30remark(rs.getString("T30_Remarks"));
			baseFileModel.setBankacc(rs.getString("bankacc"));
			baseFileModel.setDiscripancyreason(rs.getString("T30_discripancyreason"));

			return baseFileModel;
		}
	}
	
	@Override
	public BaseFileT30 gett30Discrepancy(String empId) {

		BaseFileT30 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT30]  where T30_Remarks =  'Discrepancy'",
					Integer.class);
			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks='Discrepancy' order by maturitydate Asc",
						new BaseFileRowMapper());
			}
		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	
	@Override
	public int updateUserNtbc(String empId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BaseFileT30 searchpolicyPartialOk(String policyData) {

		BaseFileT30 getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks = 'Partial OK' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	 
		}
 
	

	@Override
	public BaseFileT30 searchpolicyNeedToBeCheck(String policyData) {

		BaseFileT30 getdata = null;
	
		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks = 'Need To Be Check' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFileT30 searchpolicyDataEntry(String policyData) {

		BaseFileT30 getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU') and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFileT30 searchpolicyDiscrepancy(String policyData) {

		BaseFileT30 getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T30_AccNo,ifsccode,T30_onersaccno,T30_sheet_BeneName,T30_onersifsc,T30_bank_status,T30_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc30,recvd30,epmac,trusteeclientid,trusteename,T30_Remarks,T30_discripancyreason from [payout].[dbo].[tbl_payoutfileT30] where T30_Remarks like '%Dis%' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFileT30 getOneRsDetails(String vaccNo) {

		BaseFileT30 getdata = null;

		
		getdata = jdbctemplate.queryForObject( "SELECT  top(1) Bene_Name, Remarks, CURRENT_STATUS, IFSC_CODE, CREDIT_ACCOUNT_NO  \r\n"
				+ " FROM [SheetKraft].[dbo].[tbl_SamplingOneRs]  \r\n"
				+ " WHERE CREDIT_ACCOUNT_NO = ? \r\n"
				+ " AND formattedDate = ( \r\n"
				+ " SELECT MAX(formattedDate)  \r\n"
				+ " FROM [SheetKraft].[dbo].[tbl_SamplingOneRs] \r\n"
				+ " WHERE CREDIT_ACCOUNT_NO = ?)",
				new OneRsRowMapper(), vaccNo , vaccNo );

		return getdata;
	}

	private static class OneRsRowMapper implements RowMapper<BaseFileT30> {
		@Override
		public BaseFileT30 mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileT30 baseFileModel = new BaseFileT30();

			baseFileModel.setT30_sheet_BeneName(rs.getString("Bene_Name"));
			baseFileModel.setT30_bank_remark(rs.getString("Remarks"));
			baseFileModel.setT30_bank_status(rs.getString("CURRENT_STATUS"));
			baseFileModel.setT30_onersifsc(rs.getString("IFSC_CODE"));
			baseFileModel.setT30_onersaccno(rs.getString("CREDIT_ACCOUNT_NO"));

			return baseFileModel;
		}
	}


	@Override
	public boolean insertpartialok(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {
				
				String updateQuery = " UPDATE [payout].[dbo].[tbl_payoutfileT30]  SET mandate_flag = CASE \r\n"
						+ " WHEN T30_AccNo <> ? THEN 'Y'  WHEN ifsccode <> ? THEN 'Y' \r\n"
						+ " WHEN clientnumber <> ? THEN 'Y'  WHEN reqntype <> ? THEN 'Y'  ELSE mandate_flag \r\n"
						+ " END WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getT30_AccNo(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

				

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? ,  T30_finalRemarks='Discrepancy' , T30_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T30_Remarks='Partial OK",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT30] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , T30_finalRemarks='Discrepancy' , T30_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T30_Remarks='Partial OK'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?,[T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? ,  [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , T30_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ?  , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks='Partial OK'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getReqntype(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else {
 
				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?,[T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? ,  "
						+ "[T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? ,  [T30_finalRemarks] = 'OK TO PROCESS ONE RS' , "
						+ "[T30_Remarks] = 'OK TO PROCESS' ,   [current_Status] = 'REONE DONE',Bank_Proof = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks='Partial OK'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getMainPaymentMode(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='ONE RS NOT DONE' WHERE contractno=? and T30_Remarks = 'Partial OK'",
						coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
	
	@Override
	public boolean insertneedtobecheck(BaseFileT30 coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {
				
				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT30]  SET mandate_flag = CASE \r\n"
						+ "WHEN T30_AccNo <> ? THEN 'Y'  WHEN ifsccode <> ? THEN 'Y'\r\n"
						+ " WHEN clientnumber <> ? THEN 'Y' WHEN reqntype <> ? THEN 'Y' ELSE mandate_flag \r\n"
						+ " END  WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);


				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?,  [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y', status = ? , T30_finalRemarks='Discrepancy',T30_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?  where contractno = ? and T30_Remarks='Need To Be Check'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT30] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , T30_finalRemarks='Discrepancy',T30_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T30_Remarks='Need To Be Check'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? ,  [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , T30_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ?, ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks='Need To Be Check'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getReqntype(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , [T30_finalRemarks] = 'OK TO PROCESS ONE RS',[T30_Remarks] = 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks='Need To Be Check'",
						coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getMainPaymentMode(),coinitiated.getNrenro(), coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertDataEntry(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?,  T30_bank_remark=?,T30_bank_status=?,T30_onersaccno=?,T30_onersifsc=?,"
						+ "[T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? ,  T30_finalRemarks='Discrepancy' , T30_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
						coinitiated.getT30_AccNo(), coinitiated.getT30_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT30_onersaccno(), coinitiated.getT30_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT30] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getCheckName().equals("Name matched")) {

				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT30] " + "SET mandate_flag = CASE "
						+ "WHEN T30_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
						+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
						+ "END " + "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getT30_AccNo(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getReqntype(), policyno);

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?,  T30_bank_remark=?,T30_bank_status=?,T30_onersaccno=?,T30_onersifsc=?,"
						+ "T30_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T30_finalRemarks = 'OK TO PROCESS ONE RS',  T30_Flag = 'Y' , [T30_assignto] = ? , [T30_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
						coinitiated.getT30_AccNo(), coinitiated.getT30_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT30_onersaccno(), coinitiated.getT30_onersifsc(),coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Partial Ok")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T30_finalRemarks = 'Partial OK',  T30_Flag = 'Y',"
						+ "T30_AccNo=? ,T30_sheet_BeneName=?,  T30_bank_remark=?,T30_bank_status=?,T30_onersaccno=?,T30_onersifsc=?,"
								+ " [T30_assignto] = ? , [T30_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
						coinitiated.getT30_AccNo(), coinitiated.getT30_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT30_onersaccno(), coinitiated.getT30_onersifsc(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Need To Check")) {

				jdbctemplate.update(
						" Update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks ='Need To Be Check' , [current_Status] = 'REONE PENDING' , T30_finalRemarks = 'Need To Be Check',  T30_Flag = 'Y' ,T30_AccNo = ? , T30_sheet_BeneName=?, "
								+ " T30_bank_remark=?,T30_bank_status=?,T30_onersaccno=?,T30_onersifsc=?,[T30_assignto] = ? , [T30_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
								coinitiated.getT30_AccNo(), coinitiated.getT30_sheet_BeneName(), coinitiated.getBankRemarks(),
								coinitiated.getBankStatus(), coinitiated.getT30_onersaccno(), coinitiated.getT30_onersifsc(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (!coinitiated.getAdddiscr().equals("")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?,  T30_bank_remark=?,T30_bank_status=?,T30_onersaccno=?,T30_onersifsc=?,"
						+ " [T30_discripancyreason] = ? , [T30_assignto] = ? , "
								+ "[T30_ProcessDate] = ? ,  T30_Flag = 'D',T30_Remarks = 'Discrepancy',  T30_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
								+ "  where contractno = ? ",
								coinitiated.getT30_AccNo(), coinitiated.getT30_sheet_BeneName(), coinitiated.getBankRemarks(),
								coinitiated.getBankStatus(), coinitiated.getT30_onersaccno(), coinitiated.getT30_onersifsc(),
								coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
						coinitiated.getPolicyno());
			}


		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertdiscrepancy(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone) {

		if (coinitiated.getCheckName().equals("Name matched")) {

			String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT30] SET mandate_flag = CASE\r\n"
					+ "WHEN T30_AccNo <> ? THEN 'Y' WHEN ifsccode <> ? THEN 'Y' \r\n"
					+ "WHEN clientnumber <> ? THEN 'Y'WHEN reqntype <> ? THEN 'Y' ELSE mandate_flag \r\n"
					+ "END WHERE contractno = ?";

			jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
					coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, T30_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T30_finalRemarks = 'OK TO PROCESS ONE RS',  T30_Flag = 'Y' , [T30_assignto] = ? , [T30_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T30_Remarks like '%dis%'",
					coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
					coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
					coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
					coinitiated.getMainPaymentMode(), coinitiated.getNrenro(), coinitiated.getPolicyno());

		}

		else if (!coinitiated.getDiscripancytag().equals("")) {

			jdbctemplate.update(

					"Update [payout].[dbo].[tbl_payoutfileT30] set  T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'D',T30_Remarks = 'Discrepancy',  T30_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
							+ "  where contractno = ? ",
							coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
					coinitiated.getPolicyno());

		} else if (coinitiated.getReason().equals("Refer To Ipru")) {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?,  [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? ,  [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , T30_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T30_Remarks like '%dis%'",

					coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(), coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
					coinitiated.getBankproof(), coinitiated.getPolicyno());

		} else if (coinitiated.getAdddiscr() != "") {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo=? ,T30_sheet_BeneName=?, T30_onersaccno=?,T30_onersifsc=?, [T30_KYCName] = ? , [T30_bankProof_Name] = ? , [T30_namediscripancy] = ? , [T30_discripancyreason] = ? , [T30_assignto] = ? , [T30_ProcessDate] = ? ,  T30_Flag = 'Y' , status = ? , T30_finalRemarks='Discrepancy',T30_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?   where contractno = ? and T30_Remarks like '%dis%'",

					coinitiated.getT30_AccNo(),coinitiated.getT30_sheet_BeneName(),coinitiated.getT30_onersaccno(),coinitiated.getT30_onersifsc(),
					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
					coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

		}

		if (isOneRupeeNotDone) {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
					coinitiated.getPolicyno());
		}

		return false;
	}

	@Override
	public BaseFileT30 insertOneRsNotDone(BaseFileT30 coinitiated, String policyno) {

		BaseFileT30 getdata = null;

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo = ? , ifsccode = ? , T30_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
				 coinitiated.getT30_AccNo(),coinitiated.getIfsccode(),coinitiated.getPolicyno());

		return getdata;

	}


}
