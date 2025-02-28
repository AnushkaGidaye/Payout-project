package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.repo.BaseFileT_01Repo;
  

@Service
public class BaseFileT_01RepoImpl implements BaseFileT_01Repo {

	@Autowired
	private JdbcTemplate jdbctemplate;

	@Override
	public int getLatestCountPartial() {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[tbl_payoutfileT01] where  T01_Remarks = 'Partial OK'",Integer.class);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT01] where [T01_Remarks] = 'Partial OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[tbl_payoutfileT01] where[T01_Remarks] = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks='Partial OK'",
						new BaseFileRowMapperT1());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT01] where [T01_Remarks] = 'Partial OK')",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and [T01_Remarks] = 'Partial OK'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	private static class BaseFileRowMapper implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();

			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custname"));
			baseFileModel.setApplicationno(rs.getString("appno"));
			baseFileModel.setAccountnumber(rs.getString("bankaccno"));
			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setOnersaccno(rs.getString("onersaccno"));
			baseFileModel.setOnersname(rs.getString("rs1name"));
			baseFileModel.setOnersifsc(rs.getString("onersifsc"));
			baseFileModel.setBankStatus(rs.getString("bank_status"));
			baseFileModel.setBankRemarks(rs.getString("bank_remark"));
			baseFileModel.setMicrcode(rs.getString("micrcode"));
			baseFileModel.setMergeifsc(rs.getString("mergeifsc"));
			baseFileModel.setBankname(rs.getString("bankname"));
			baseFileModel.setNmcode(rs.getString("nmcode"));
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
			return baseFileModel;
		}
	}


	
	@Override
	public int updateUserPartial(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT01] set [T01_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks = 'Partial OK')",
				empId);

		return i;
	}

	@Override
	public int getLatestCountNtbc() {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks = 'Need To Be Check'",
				Integer.class);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {

		BaseFile getData = null;

		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from  [payout].[dbo].[tbl_payoutfileT01] where T01_Flag = 'Y' and  T01_Remarks = 'Need To Be Check'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[tbl_payoutfileT01] where [T01_Remarks] = 'Need To Be Check'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks = 'Need To Be Check'  \r\n"
						+ " order by maturitydate Asc",
						new BaseFileRowMapperT1());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set T01_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT01] where (T01_assignto is null or T01_assignto = '') and T01_flag='Y' and T01_Remarks = 'Need To Be Check' )",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and [T01_Remarks] = 'Need To Be Check'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFile searchpolicyPartialOk(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks = 'Partial OK' and [contractno] =  ?",
				new BaseFileRowMapperT1(), policyData);

		return getdata;
	}
	
	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks = 'DataEntryPool' and T01_flag = 'Y' and [T01_Remarks]!='Ok To Process' and [contractno] =  ?",
				new BaseFileRowMapperT1(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode, \r\n"
				+ " T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc \r\n"
				+ " ,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason\r\n"
				+ "from [payout].[dbo].[tbl_payoutfileT01] \r\n"
				+ "where T01_flag = 'Y' and [contractno] =  ? and [T01_Remarks]='Need To Be Check'",
				new BaseFileRowMapperT1(), policyData);

		return getdata;
	}

	@Override
	public int updateUserNtbc(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [T01_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T01_assignto] = ? and [T01_flag] = 'Y')",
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
	public boolean insertpartialok(BaseFile coinitiated, String policyno , boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  status = ? ,T01_finalRemarks='Discrepancy' , T01_Remarks = 'Discrepancy',[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(),  coinitiated.getBankproof(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT01] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  status = ? ,T01_finalRemarks='Discrepancy' , T01_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(),  coinitiated.getBankproof(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?,[T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  status = ? , [T01_finalRemarks]='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
						coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_onersaccno(),
						coinitiated.getT01_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?, [T01_KYCName] = ? , [T01_bankProof_Name] = ?  , [T01_namediscripancy] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,   status = ? , [T01_finalRemarks] = 'OK TO PROCESS' , [T01_Remarks]= 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
						coinitiated.getT01_AccNo() , coinitiated.getT01_sheet_BeneName() ,coinitiated.getT01_onersaccno() , 
						coinitiated.getT01_onersifsc() ,coinitiated.getKycName(), coinitiated.getBankProofName(), 
						coinitiated.getCheckName(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(), 
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  status = ? ,T01_finalRemarks='Discrepancy' , T01_Remarks = 'Discrepancy',[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T01_Remarks = 'Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(),  coinitiated.getBankproof(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT01] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  status = ? ,T01_finalRemarks='Discrepancy' , T01_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T01_Remarks = 'Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(),  coinitiated.getBankproof(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?,[T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  status = ? , [T01_finalRemarks]='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T01_Remarks = 'Need To Be Check'",
						coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_onersaccno(),
						coinitiated.getT01_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?, [T01_KYCName] = ? , [T01_bankProof_Name] = ?  , [T01_namediscripancy] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,   status = ? , [T01_finalRemarks] = 'OK TO PROCESS' , [T01_Remarks]= 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T01_Remarks = 'Need To Be Check'",
						coinitiated.getT01_AccNo() , coinitiated.getT01_sheet_BeneName() ,coinitiated.getT01_onersaccno() , 
						coinitiated.getT01_onersifsc() ,coinitiated.getKycName(), coinitiated.getBankProofName(), 
						coinitiated.getCheckName(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(), 
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
	
//	@Override
//	public boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
//		// TODO Auto-generated method stub
//		return false;
//	}
	
	@Override
	public boolean insertdiscrepancyT01(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {

		if (coinitiated.getCheckName().equals("Name matched")) {

			String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT01] " + "SET mandate_flag = CASE "
					+ "WHEN T01_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
					+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
					+ "END " + "WHERE contractno = ?";

			jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
					coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?, T01_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T01_finalRemarks = 'OK TO PROCESS ONE RS',  T01_Flag = 'Y' , [T01_assignto] = ? , [T01_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T01_Remarks like '%dis%'",
					coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_onersaccno(),
					coinitiated.getT01_onersifsc(),coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
					coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
					coinitiated.getMainPaymentMode(), coinitiated.getNrenro(), coinitiated.getPolicyno());

		}

		else if (!coinitiated.getDiscripancytag().equals("")) {

			jdbctemplate.update(

					"Update [payout].[dbo].[tbl_payoutfileT01] set  [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  T01_Remarks = 'Discrepacy',  T01_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
							+ "  where contractno = ? ",
					coinitiated.getDiscripancytag(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
					coinitiated.getPolicyno());

		} else if (coinitiated.getReason().equals("Refer To Ipru")) {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?, [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  T01_Flag = 'Y' , status = ? , T01_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T01_Remarks like '%dis%'",

					coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_onersaccno(),
					coinitiated.getT01_onersifsc(), coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
					coinitiated.getBankproof(), coinitiated.getPolicyno());

		} else if (coinitiated.getAdddiscr() != "") {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT01] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  T01_Flag = 'Y' , status = ? , T01_finalRemarks='Discrepancy',T01_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?   where contractno = ? and T01_Remarks like '%dis%'",

					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getAdddiscr(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
					coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

		}

		if (isOneRupeeNotDone) {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
					coinitiated.getPolicyno());
		}

		return false;
	}
	
	
	
	@Override
	public boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {
 
			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  T01_Flag = 'Y' , status = ? ,  T01_finalRemarks='Discrepancy' , T01_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T01_Remarks='DataEntryPool'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT01] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getCheckName().equals("Name matched")) {

				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT01] " + "SET mandate_flag = CASE "
						+ "WHEN T01_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
						+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
						+ "END " + "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getT01_AccNo(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo=? ,T01_sheet_BeneName=?, T01_onersaccno=?,T01_onersifsc=?, T01_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T01_finalRemarks = 'OK TO PROCESS ONE RS',  T01_Flag = 'Y' , [T01_assignto] = ? , [T01_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T01_Remarks = 'DataEntryPool'",
						coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_onersaccno(),
						coinitiated.getT01_onersifsc(),coinitiated.getRemarkby(), coinitiated.getRemarkdate(), 
						coinitiated.getIfsccode(), coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Partial Ok")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_finalRemarks = 'Partial OK',  T01_Flag = 'Y',T01_AccNo=? ,T01_sheet_BeneName=?,  T01_bank_remark=?,T01_bank_status=?,T01_onersaccno=?,T01_onersifsc=?,"
								+ " [T01_assignto] = ? , [T01_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T01_Remarks = 'DataEntryPool'",
						coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_bank_remark(),
						coinitiated.getT01_bank_status(), coinitiated.getT01_onersaccno(), coinitiated.getT01_onersifsc(),
						coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Need To Check")) {

				jdbctemplate.update(
						" Update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks ='Need To Be Check' , [current_Status] = 'REONE PENDING' , T01_finalRemarks = 'Need To Be Check',  T01_Flag = 'Y' ,T01_AccNo = ? , T01_sheet_BeneName=?, "
						+ " T01_bank_remark=?,T01_bank_status=?,T01_onersaccno=?,T01_onersifsc=?,[T01_assignto] = ? , [T01_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T01_Remarks = 'DataEntryPool'",
						coinitiated.getT01_AccNo(), coinitiated.getT01_sheet_BeneName(), coinitiated.getT01_bank_remark(),
						coinitiated.getT01_bank_status(), coinitiated.getT01_onersaccno(), coinitiated.getT01_onersifsc(),
						coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (!coinitiated.getAdddiscr().equals("")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT01] set  [T01_discripancyreason] = ? , [T01_assignto] = ? , "
								+ "[T01_ProcessDate] = ? ,  T01_Flag = 'Y',T01_Remarks = 'Discrepacy',  T01_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
								+ "  where contractno = ? ",
						coinitiated.getAdddiscr(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
						coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {	
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
						coinitiated.getPolicyno());
			}
			
//			
//			if(coinitiated.getPolicyno() != null) {
//				
//				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set [T01_Remarks]='ONE RS NOT DONE', [T01_AccNo] = ?,[ifsccode]=? where contractno=?",coinitiated.getVaccountnumber(),coinitiated.getIfsccode(),policyno);
//				
//			}
//		else if(coinitiated.getT01_AccNo() == coinitiated.getT01_onersaccno() && coinitiated.getCustomername() == coinitiated.getT01_sheet_BeneName()) {
//				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set [T01_Remarks] = 'Ok To Process' , "
//						+ "[current_Status] = 'REONE DONE' ,[T01_finalRemarks] = 'OK TO PROCESS ONE RS' , T01_Flag='Y' ,"
//						+ " [T01_assignto] = 'System Done',[T01_AccNo] = ?,[ifsccode]=? where contractno=?"
//						,coinitiated.getVaccountnumber(),coinitiated.getIfsccode(),policyno);
// 			}
//			
//			
//			else if(coinitiated.getT01_sheet_BeneName()=="NA" || coinitiated.getCustomername() != coinitiated.getT01_sheet_BeneName()){
//				
//				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T01_Flag='Y',[T01_AccNo] = ?,[ifsccode]=? where contractno=?",coinitiated.getVaccountnumber(),coinitiated.getIfsccode(),policyno);
//				
//			}else {
//				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or SUBSTRING(onersname,0,LEN(onersname)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark='Data Entry',[T01_AccNo] = ?,[ifsccode]=? and contractno=?",coinitiated.getVaccountnumber(),coinitiated.getIfsccode(),policyno);
//			}
////
////			if (coinitiated.getDiscripancytag() != "") {
////
////				jdbctemplate.update(
////						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
////						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
////						coinitiated.getDiscripancytag(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
////						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());
////
////				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
////					jdbctemplate.update(
////							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
////							policyno);
////
////				}
////
////			} else if (coinitiated.getAdddiscr() != "") {
////
////				jdbctemplate.update(
////						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
////						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
////						coinitiated.getAdddiscr(), coinitiated.getRemarkby(), coinitiated.getRemarkdate(),
////						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());
////
////			} else if (coinitiated.getReason().equals("Refer To Ipru")) {
////
////				jdbctemplate.update(
////						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
////						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
////						coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
////						coinitiated.getBankproof(), coinitiated.getPolicyno());
////
////			} else {
////
////				jdbctemplate.update(
////						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ?  , [T01_namediscripancy] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks] = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
////						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
////						coinitiated.getRemarkby(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
////						coinitiated.getBankproof(), coinitiated.getPolicyno());
////
////			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public List<BaseFileStatus> baseFileStatusT01() {

		List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();

		l = jdbctemplate.query(
				"select type,total,done,pending from [payout].[dbo].[BaseFileStatus] where processName='T-01'",
				new statusRowMapper());

		return l;
	}

	private static class statusRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus baseFileStatus = new BaseFileStatus();
			baseFileStatus.setType(rs.getString("type"));
			baseFileStatus.setTotal_T01(rs.getString("total"));
			baseFileStatus.setDone_T01(rs.getString("done"));
			baseFileStatus.setPending_T01(rs.getString("pending"));
			return baseFileStatus;
		}
	}

	@Override
	public List<BaseFileStatus> countOfT01() {

		List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();

		l = jdbctemplate.query(
				"select total,partialOk,needToBeCheck from [payout].[dbo].[BaseFileStatus] where processName='countOfT01'",
				new mainCountRowMapper());

		return l;
	}

	private static class mainCountRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus mainCount = new BaseFileStatus();
			mainCount.setTotalCount_T01(rs.getString("total"));
			mainCount.setTotalPartialOk_T01(rs.getString("partialOk"));
			mainCount.setTotalNeedToBeCheck_T01(rs.getString("needToBeCheck"));
			return mainCount;
		}
	}

	@Override
	public int getLatestCountDataEntry() {
 	 	return jdbctemplate.queryForObject("select count(*) from  [payout].[dbo].[tbl_payoutfileT01] where  T01_Flag='Y' and  [T01_Remarks] = 'DataEntryPool'",Integer.class);
	}

	@Override
	public int updateDataEntry(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [T01_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T01_assignto] = ? and [T01_flag] = 'Y' and ([T01_Remarks] != 'Ok To Process' or T01_Remarks is null))",empId);

		return i;
	}

	@Override
	public BaseFile getappDetailsDataEntry(String empId) {

		BaseFile getData = null;

		try {
			//int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and ([T01_Remarks] not in ('Ok To Process','Need To Be Check','Partial Ok') or T01_Remarks is null)",Integer.class);
			int count = jdbctemplate.queryForObject("select count(*) from  [payout].[dbo].[tbl_payoutfileT01] where T01_flag='Y' and  [T01_Remarks] = 'DataEntryPool'",Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[tbl_payoutfileT01]  where T01_flag='Y' and  T01_Remarks = 'DataEntryPool' ");

			if (count > 0) {
				getData = jdbctemplate.queryForObject("select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName \r\n"
						+ ",T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type, \r\n"
						+ "assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid \r\n"
						+ ",trusteename,T01_Remarks,T01_discripancyreason  from [payout].[dbo].[tbl_payoutfileT01] \r\n"
						+ "where T01_Remarks='DataEntryPool'  and T01_Flag = 'Y'  order by T01_DueDate Asc\r\n"
						+ "",new BaseFileRowMapperT1());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set T01_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT01] where ([T01_assignto] is null or [T01_assignto] = '') and T01_flag='Y' and  T01_Remarks  = 'DataEntryPool')",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT01] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y' and  T01_Remarks ='DataEntryPool'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public BaseFile getappDetailsDiscrepancy(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT01]  where T01_Remarks = 'Discrepancy' and T01_Flag = 'Y'",
					Integer.class);
			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks='Discrepancy'and T01_Flag = 'Y' order by maturitydate Asc",
						new BaseFileRowMapperT1());

			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}
	
	private static class BaseFileRowMapperT1 implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();


			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custfullname"));
			baseFileModel.setApplicationno(rs.getString("appno"));
			baseFileModel.setT01_AccNo(rs.getString("T01_AccNo"));
			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setT01_onersaccno(rs.getString("T01_onersaccno"));
			baseFileModel.setT01_sheet_BeneName(rs.getString("T01_sheet_BeneName"));
			baseFileModel.setT01_onersifsc(rs.getString("T01_onersifsc"));
			baseFileModel.setT01_bank_status(rs.getString("T01_bank_status"));
			baseFileModel.setT01_bank_remark(rs.getString("T01_bank_remark"));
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
			baseFileModel.setT01remark(rs.getString("T01_Remarks"));
			baseFileModel.setBankacc(rs.getString("bankacc"));
			baseFileModel.setT01discripancyreason(rs.getString("T01_discripancyreason"));

			return baseFileModel;
		}
	}


	@Override
	public int updateUserdiscrepany(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [T01_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T01_assignto] = ? and [T01_flag] = 'Y' and ([T01_Remarks] != 'Ok To Process' or T01_Remarks is null))",empId);

		return i;
	}

 
	@Override
	public BaseFile insertOneRsNotDone(BaseFile coinitiated, String policyno) {


		BaseFile getdata = null;

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo = ? , ifsccode = ? , T01_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
				 coinitiated.getT01_AccNo(),coinitiated.getIfsccode(),coinitiated.getPolicyno());
 
		return getdata;

	
//		BaseFile getData = null;
//
//		try {
//			int count = jdbctemplate.queryForObject(
//					"select count(*) from [payout].[dbo].[tbl_payoutfileT01]  where T01_Remarks =  'Discrepacy' ",
//					Integer.class);
//			if (count > 0) {
//				getData = jdbctemplate.queryForObject(
//						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks='Discrepacy' order by maturitydate Asc",
//						new BaseFileRowMapperT1());
//
//			}
//
//		} catch (Exception e) {
//			getData = null;
//			e.printStackTrace();
//		}
//
//		return getData;
	}

	private static class BaseFileRemarkUpdate implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();

			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setT01_AccNo(rs.getString("T01_AccNo"));
			return baseFileModel;
		}
	}



	@Override
	public int getLatestCountDiscrepancy() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[tbl_payoutfileT01]  where T01_Remarks = 'Discrepancy' and T01_Flag = 'Y'",
				Integer.class);
	}

	@Override
	public BaseFile searchpolicyDiscrepancy(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,T01_AccNo,ifsccode,T01_onersaccno,T01_sheet_BeneName,T01_onersifsc,T01_bank_status,T01_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T01_Remarks,T01_discripancyreason from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks like 'Disc%' and [contractno] = ?",
				new BaseFileRowMapperT1(), policyData);

		return getdata;
	}




	

}
