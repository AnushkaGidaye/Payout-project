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
import com.prodata.Payoutprocess.model.BaseFileT90;
import com.prodata.Payoutprocess.repo.BaseFileT_90Repo; 
 
@Service
public class BaseFileT_90RepoImpl implements BaseFileT_90Repo  {

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Override
	public List<BaseFileStatus> baseFileStatusT90() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaseFileStatus> countOfT90() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getLatestCountDataEntryT90(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateUserPartial(String empId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BaseFileT90 getappDetailsDataEntryT90(String empId) {

		BaseFileT90 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT90] where T90_Flag='N' and T90_Remarks = 'DataEntryPool'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT90] set appLockedDate=null,T90_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate())\r\n"
					+ " and T90_Flag='Y' and  T90_Remarks = 'DataEntryPool' select count(*)  \r\n"
					+ " from [payout].[dbo].[tbl_payoutfileT90] where T90_Flag='N' and T90_Remarks = 'DataEntryPool'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						" select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName\r\n"
						+ ",T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,\r\n"
						+ "assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid\r\n"
						+ ",trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] \r\n"
						+ "where T90_Remarks='DataEntryPool'  and T90_Flag = 'N'  order by T90_DueDate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set T90_assignto=?,appLockedDate=GETDATE() \r\n"
						+ " where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT90] \r\n"
						+ " where (T90_assignto is null or T90_assignto = '') and T90_Flag = 'N' and  T90_Remarks = 'DataEntryPool' \r\n"
						+ " order by T90_DueDate Asc)",
						empId);

				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT90] set	appLockedDate=null, \r\n"
						+ "T90_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T90_Flag='N' and T90_Remarks = 'DataEntryPool'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFileT90 getappDetailsPartial(String empId) {

		BaseFileT90 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT90] where T90_flag='N' and T90_Remarks = 'Partial OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT90] set appLockedDate=null,T90_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T90_flag='N' and  T90_Remarks = 'Partial OK' select count(*) from [payout].[dbo].[tbl_payoutfileT90] where T90_flag='Y' and T90_Remarks = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks='Partial OK'  and T90_Flag = 'N'  order by T90_DueDate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set T90_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT90] where (T90_assignto is null or T90_assignto = '') and T90_flag = 'N' and  T90_Remarks = 'Partial OK' order by T90_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set	appLockedDate=null,T90_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T90_Flag='N' and T90_Remarks = 'Partial OK'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateUserNtbc(String empId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BaseFileT90 getappDetailsNtbc(String empId) {

		BaseFileT90 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT90] where T90_Flag='N' and T90_Remarks = 'Need To Be Check'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT90] set appLockedDate=null,T90_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T90_Flag='Y'select count(*) from [payout].[dbo].[tbl_payoutfileT90] where T90_flag='N' and T90_Remarks = 'Need To Be Check'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,\r\n"
						+ "T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc\r\n"
						+ " ,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason\r\n"
						+ " from [payout].[dbo].[tbl_payoutfileT90]\r\n"
						+ " where (T90_assignto is null or T90_assignto = '')\r\n"
						+ " and T90_Flag = 'N' and T90_Remarks = 'Need To Be Check'\r\n"
						+ " order by maturitydate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set T90_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT90] where (T90_assignto is null or T90_assignto = '') and T90_Flag='N' and T90_Remarks = 'Need To Be Check' order by T90_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set appLockedDate=null,T90_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T90_Flag='N' and T90_Remarks = 'Need To Be Check'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFileT90 getT90Discrepancy(String empid) {

		BaseFileT90 getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT90]  where T90_Remarks like 'Disc%'  ",
					Integer.class);
			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks like 'Disc%' order by maturitydate Asc",
						new BaseFileRowMapper());
			}
		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFileT90 searchpolicyPartialOk(String policyData) {

		BaseFileT90 getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks = 'Partial OK' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	 
		}

	@Override
	public BaseFileT90 searchpolicyNeedToBeCheck(String policyData) {

		BaseFileT90 getdata = null;
	
		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks = 'Need To Be Check' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFileT90 searchpolicyDataEntry(String policyData) {

		BaseFileT90 getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks = 'DataEntryPool' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFileT90 searchpolicyDiscrepancy(String policyData) {

		BaseFileT90 getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T90_AccNo,ifsccode,T90_onersaccno,T90_sheet_BeneName,T90_onersifsc,T90_bank_status,T90_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T90_Remarks,T90_discripancyreason from [payout].[dbo].[tbl_payoutfileT90] where T90_Remarks like '%Dis%' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFileT90 getOneRsDetails(String vaccNo) {

		BaseFileT90 getdata = null;

		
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

	@Override
	public boolean insertpartialok(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {
				
				String updateQuery = " UPDATE [payout].[dbo].[tbl_payoutfileT90]  SET mandate_flag = CASE \r\n"
						+ " WHEN T90_AccNo <> ? THEN 'Y'  WHEN ifsccode <> ? THEN 'Y' \r\n"
						+ " WHEN clientnumber <> ? THEN 'Y'  WHEN reqntype <> ? THEN 'Y'  ELSE mandate_flag \r\n"
						+ " END WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getT90_AccNo(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

				

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? ,  T90_finalRemarks='Discrepancy' , T90_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T90_Remarks='Partial OK",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT90] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , T90_finalRemarks='Discrepancy' , T90_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T90_Remarks='Partial OK'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?,[T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? ,  [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , T90_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ?  , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks='Partial OK'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getReqntype(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else {
 
				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?,[T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? ,  [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? ,  [T90_finalRemarks] = 'OK TO PROCESS ONE RS' , [T90_Remarks] = 'OK TO PROCESS' ,   [current_Status] = 'REONE DONE',Bank_Proof = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks='Partial OK'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getMainPaymentMode(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks='ONE RS NOT DONE' WHERE contractno=? and T90_Remarks = 'Partial OK'",
						coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertneedtobecheck(BaseFileT90 coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {
				
				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT90]  SET mandate_flag = CASE \r\n"
						+ "WHEN T90_AccNo <> ? THEN 'Y'  WHEN ifsccode <> ? THEN 'Y'\r\n"
						+ " WHEN clientnumber <> ? THEN 'Y' WHEN reqntype <> ? THEN 'Y' ELSE mandate_flag \r\n"
						+ " END  WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);


				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?,  [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y', status = ? , T90_finalRemarks='Discrepancy',T90_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?  where contractno = ? and T90_Remarks='Need To Be Check'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT90] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , T90_finalRemarks='Discrepancy',T90_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T90_Remarks='Need To Be Check'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? ,  [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , T90_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ?, ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks='Need To Be Check'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getReqntype(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , [T90_finalRemarks] = 'OK TO PROCESS ONE RS',[T90_Remarks] = 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks='Need To Be Check'",
						coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getMainPaymentMode(),coinitiated.getNrenro(), coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertDataEntry(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?,  T90_bank_remark=?,T90_bank_status=?,T90_onersaccno=?,T90_onersifsc=?,"
						+ "[T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? ,  T90_finalRemarks='Discrepancy' , T90_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T90_Remarks='DataEntryPool'",
						coinitiated.getT90_AccNo(), coinitiated.getT90_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT90_onersaccno(), coinitiated.getT90_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT90] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getCheckName().equals("Name matched")) {

				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT90] " + "SET mandate_flag = CASE "
						+ "WHEN T90_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
						+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
						+ "END " + "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getT90_AccNo(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getReqntype(), policyno);

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?,  T90_bank_remark=?,T90_bank_status=?,T90_onersaccno=?,T90_onersifsc=?,"
						+ "T90_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T90_finalRemarks = 'OK TO PROCESS ONE RS',  T90_Flag = 'Y' , [T90_assignto] = ? , [T90_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks = 'DataEntryPool'",
						coinitiated.getT90_AccNo(), coinitiated.getT90_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT90_onersaccno(), coinitiated.getT90_onersifsc(),coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Partial Ok")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T90_finalRemarks = 'Partial OK',  T90_Flag = 'Y',"
						+ "T90_AccNo=? ,T90_sheet_BeneName=?,  T90_bank_remark=?,T90_bank_status=?,T90_onersaccno=?,T90_onersifsc=?,"
								+ " [T90_assignto] = ? , [T90_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks = 'DataEntryPool'",
						coinitiated.getT90_AccNo(), coinitiated.getT90_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT90_onersaccno(), coinitiated.getT90_onersifsc(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Need To Check")) {

				jdbctemplate.update(
						" Update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks ='Need To Be Check' , [current_Status] = 'REONE PENDING' , T90_finalRemarks = 'Need To Be Check',  T90_Flag = 'Y' ,T90_AccNo = ? , T90_sheet_BeneName=?, "
								+ " T90_bank_remark=?,T90_bank_status=?,T90_onersaccno=?,T90_onersifsc=?,[T90_assignto] = ? , [T90_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks = 'DataEntryPool'",
								coinitiated.getT90_AccNo(), coinitiated.getT90_sheet_BeneName(), coinitiated.getBankRemarks(),
								coinitiated.getBankStatus(), coinitiated.getT90_onersaccno(), coinitiated.getT90_onersifsc(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (!coinitiated.getAdddiscr().equals("")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?,  T90_bank_remark=?,T90_bank_status=?,T90_onersaccno=?,T90_onersifsc=?,"
						+ " [T90_discripancyreason] = ? , [T90_assignto] = ? , "
								+ "[T90_ProcessDate] = ? ,  T90_Flag = 'D',T90_Remarks = 'Discrepacy',  T90_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
								+ "  where contractno = ? ",
								coinitiated.getT90_AccNo(), coinitiated.getT90_sheet_BeneName(), coinitiated.getBankRemarks(),
								coinitiated.getBankStatus(), coinitiated.getT90_onersaccno(), coinitiated.getT90_onersifsc(),
								coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
						coinitiated.getPolicyno());
			}


		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertdiscrepancy(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone) {

		if (coinitiated.getCheckName().equals("Name matched")) {

			String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT90] SET mandate_flag = CASE\r\n"
					+ "WHEN T90_AccNo <> ? THEN 'Y' WHEN ifsccode <> ? THEN 'Y' \r\n"
					+ "WHEN clientnumber <> ? THEN 'Y'WHEN reqntype <> ? THEN 'Y' ELSE mandate_flag \r\n"
					+ "END WHERE contractno = ?";

			jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
					coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, T90_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T90_finalRemarks = 'OK TO PROCESS ONE RS',  T90_Flag = 'Y' , [T90_assignto] = ? , [T90_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T90_Remarks like '%dis%'",
					coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
					coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
					coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
					coinitiated.getMainPaymentMode(), coinitiated.getNrenro(), coinitiated.getPolicyno());

		}

		else if (!coinitiated.getDiscripancytag().equals("")) {

			jdbctemplate.update(

					"Update [payout].[dbo].[tbl_payoutfileT90] set  T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'D',T90_Remarks = 'Discrepacy',  T90_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
							+ "  where contractno = ? ",
							coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
					coinitiated.getPolicyno());

		} else if (coinitiated.getReason().equals("Refer To Ipru")) {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?,  [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? ,  [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , T90_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T90_Remarks like '%dis%'",

					coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(), coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
					coinitiated.getBankproof(), coinitiated.getPolicyno());

		} else if (coinitiated.getAdddiscr() != "") {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT90] set T90_AccNo=? ,T90_sheet_BeneName=?, T90_onersaccno=?,T90_onersifsc=?, [T90_KYCName] = ? , [T90_bankProof_Name] = ? , [T90_namediscripancy] = ? , [T90_discripancyreason] = ? , [T90_assignto] = ? , [T90_ProcessDate] = ? ,  T90_Flag = 'Y' , status = ? , T90_finalRemarks='Discrepancy',T90_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?   where contractno = ? and T90_Remarks like '%dis%'",

					coinitiated.getT90_AccNo(),coinitiated.getT90_sheet_BeneName(),coinitiated.getT90_onersaccno(),coinitiated.getT90_onersifsc(),
					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
					coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

		}

		if (isOneRupeeNotDone) {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT90] set T90_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
					coinitiated.getPolicyno());
		}

		return false;
	}

	

	private static class BaseFileRowMapper implements RowMapper<BaseFileT90> {
		@Override
		public BaseFileT90 mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileT90 baseFileModel = new BaseFileT90();

			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custfullname"));
			baseFileModel.setApplicationno(rs.getString("appno"));
			baseFileModel.setT90_AccNo(rs.getString("T90_AccNo"));
			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setT90_onersaccno(rs.getString("T90_onersaccno"));
			baseFileModel.setT90_sheet_BeneName(rs.getString("T90_sheet_BeneName"));
			baseFileModel.setT90_onersifsc(rs.getString("T90_onersifsc"));
			baseFileModel.setT90_bank_status(rs.getString("T90_bank_status"));
			baseFileModel.setT90_bank_remark(rs.getString("T90_bank_remark"));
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
			baseFileModel.setEpmRecevDate(rs.getString("recvd"));
			baseFileModel.setEpmAccNumber(rs.getString("epmac"));
			baseFileModel.setEpmCallDesc(rs.getString("calldesc"));
			baseFileModel.setTrusteeclientid(rs.getString("trusteeclientid"));
			baseFileModel.setTrusteename(rs.getString("trusteename"));
			baseFileModel.setT90remark(rs.getString("T90_Remarks"));
			baseFileModel.setBankacc(rs.getString("bankacc"));
			baseFileModel.setDiscripancyreason(rs.getString("T90_discripancyreason"));

			return baseFileModel;
		}
	}

	private static class OneRsRowMapper implements RowMapper<BaseFileT90> {
		@Override
		public BaseFileT90 mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileT90 baseFileModel = new BaseFileT90();

			baseFileModel.setT90_sheet_BeneName(rs.getString("Bene_Name"));
			baseFileModel.setT90_bank_remark(rs.getString("Remarks"));
			baseFileModel.setT90_bank_status(rs.getString("CURRENT_STATUS"));
			baseFileModel.setT90_onersifsc(rs.getString("IFSC_CODE"));
			baseFileModel.setT90_onersaccno(rs.getString("CREDIT_ACCOUNT_NO"));

			return baseFileModel;
		}
	}

	@Override
	public BaseFileT90 oneRsNotDone(BaseFileT90 coinitiated, String policyno) {

		BaseFileT90 getData = null; 

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT90] set [T90_AccNo] = ? , [ifsccode] = ? , T90_finalRemarks = 'One Rs Not Found' , T90_Remarks='One Rs Not Found'  WHERE contractno=?",
				coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),coinitiated.getPolicyno());
 
		return getData;

	}


	
}
