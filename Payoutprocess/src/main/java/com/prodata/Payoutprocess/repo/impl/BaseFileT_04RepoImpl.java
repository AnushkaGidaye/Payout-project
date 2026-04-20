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
import com.prodata.Payoutprocess.repo.BaseFileT_04Repo;

@Service
public class BaseFileT_04RepoImpl implements BaseFileT_04Repo {

	@Autowired
	private JdbcTemplate jdbctemplate;

//====================deepak data entry pool 02-02-2024 

	@Override
	public int getLatestCountDataEntry(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[tbl_payoutfileT04] where T04_assignto=? and T04_ProcessDate=? and T04_Remarks in ('DataEntryPool','EMP Call Log')",
				Integer.class, empId, currentdate);
	}
//======================END of data entry pool ===============

	@Override
	public BaseFile getappDetailsDataEntry(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT04] where T04_flag='N' and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) \r\n"
							+ "and T04_flag='Y' and  T04_Remarks = 'DataEntryPool' select count(*) \r\n"
							+ "from [payout].[dbo].[tbl_payoutfileT04] where T04_flag='N' and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName\r\n"
								+ " ,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,\r\n"
								+ " assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid\r\n"
								+ " ,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] \r\n"
								+ " where T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')  and T04_Flag = 'N'  order by T04_DueDate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						" update [payout].[dbo].[tbl_payoutfileT04] set T04_assignto=?,appLockedDate=GETDATE() \r\n"
								+ " where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT04] \r\n"
								+ " where (T04_assignto is null or T04_assignto = '') and T04_flag = 'N' and  T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU') \r\n"
								+ " order by T04_DueDate Asc)",
						empId);

				jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04] set	appLockedDate=null,\r\n"
						+ " T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='N' and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	/// deepak changes end for DE Pool

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[tbl_payoutfileT04] where T04_assignto=? and T04_ProcessDate=? and T04_Remarks = 'Partial OK'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT04] where T04_flag='N' and T04_Remarks = 'Partial OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='N' and  T04_Remarks = 'Partial OK' select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and T04_Remarks = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks='Partial OK'  and T04_Flag = 'N'  order by T04_DueDate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT04] set T04_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT04] where (T04_assignto is null or T04_assignto = '') and T04_flag = 'N' and  T04_Remarks = 'Partial OK' order by T04_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT04] set	appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='N' and T04_Remarks = 'Partial OK'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public int updateUserPartial(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set [T04_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[tbl_payoutfileT04] where  [T04_assignto] = ? and [T04_flag] = 'N' and T04_Remarks = 'Partial OK')",
				empId);

		return i;
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[tbl_payoutfileT04] where T04_assignto=? and T04_ProcessDate=? and T04_Remarks = 'Need To Be Check'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT04] where T04_flag='N' and T04_Remarks = 'Need To Be Check'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='Y'select count(*) from [payout].[dbo].[payoutfile] where T04_flag='N' and T04_Remarks = 'Need To Be Check'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,\r\n"
								+ "T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc\r\n"
								+ ",branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason\r\n"
								+ "from [payout].[dbo].[tbl_payoutfileT04] \r\n"
								+ "where (T04_assignto is null or T04_assignto = '') \r\n"
								+ "and T04_flag = 'N' and T04_Remarks = 'Need To Be Check' \r\n"
								+ "order by maturitydate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT04] set T04_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[tbl_payoutfileT04] where (T04_assignto is null or T04_assignto = '') and T04_flag='N' and T04_Remarks = 'Need To Be Check' order by T04_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT04] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='N' and T04_Remarks = 'Need To Be Check'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public int getLatestCountDiscrepancy() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[tbl_payoutfileT04]  where T04_discripancyreason is not null",
				Integer.class);
	}

	@Override
	public BaseFile gett4Discrepancy(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[tbl_payoutfileT04]  where T04_Remarks =  'Discrepacy' ",
					Integer.class);
			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks='Discrepacy' order by maturitydate Asc",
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

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set [T04_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[tbl_payoutfileT04] where  [T04_assignto] = ? and [T04_flag] = 'Y' and T04_Remarks = 'Need To Be Check')",
				empId);

		return i;
	}

	private static class BaseFileRowMapper implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();

			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custfullname"));
			baseFileModel.setApplicationno(rs.getString("appno"));
			baseFileModel.setT04_AccNo(rs.getString("T04_AccNo"));
			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setT04_onersaccno(rs.getString("T04_onersaccno"));
			baseFileModel.setT04_sheet_BeneName(rs.getString("T04_sheet_BeneName"));
			baseFileModel.setT04_onersifsc(rs.getString("T04_onersifsc"));
			baseFileModel.setT04_bank_status(rs.getString("T04_bank_status"));
			baseFileModel.setT04_bank_remark(rs.getString("T04_bank_remark"));
			baseFileModel.setMicrcode(rs.getString("micrcode"));
			baseFileModel.setMergeifsc(rs.getString("mergeifsc"));
			baseFileModel.setBankname(rs.getString("bankname"));
			// baseFileModel.setNmcode(rs.getString("nmcode"));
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
			baseFileModel.setT04remark(rs.getString("T04_Remarks"));
			baseFileModel.setBankacc(rs.getString("bankacc"));
			baseFileModel.setDiscripancyreason(rs.getString("T04_discripancyreason"));

			return baseFileModel;
		}
	}

	private static class BaseFileRemarkUpdate implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();

			baseFileModel.setIfsccode(rs.getString("ifsccode"));
			baseFileModel.setVaccountnumber(rs.getString("T04_AccNo"));
			return baseFileModel;
		}
	}

	@Override
	public List<String> discripancytag() {

		return jdbctemplate.queryForList(
				"select distinct [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'",
				String.class);
	}

	@Override
	public BaseFile searchpolicyPartialOk(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks = 'Partial OK' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] where  T04_Remarks = 'Need To Be Check' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyDiscrepancy(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] where  T04_Remarks = 'Discrepancy' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select top(1)reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,T04_onersaccno,T04_sheet_BeneName,T04_onersifsc,T04_bank_status,T04_bank_remark,micrcode,mergeifsc,bankname,bankacc,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,trusteeclientid,trusteename,T04_Remarks,T04_discripancyreason from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU') and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {
				
				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT04] " + "SET mandate_flag = CASE "
						+ "WHEN T04_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
						+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
						+ "END " + "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

				

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? ,  T04_finalRemarks='Discrepancy' , T04_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT04] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='Discrepancy' , T04_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?,[T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? ,  [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ?  , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getReqntype(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else {
				//System.out.println("insert " + coinitiated.getCheckName());

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ?  , [T04_namediscripancy] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , [T04_finalRemarks] = 'OK TO PROCESS ONE RS' , [T04_Remarks] = 'OK TO PROCESS' ,   [current_Status] = 'REONE DONE',Bank_Proof = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getMainPaymentMode(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks='ONE RS NOT DONE' WHERE contractno=? and T04_Remarks = 'Partial OK'",
						coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	// =========Added Coding for 'One Rs Not Done'==========
	public BaseFile insertOneRsNotDone(BaseFile coinitiated, String policyno) {

		BaseFile getdata = null;

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo = ? , ifsccode = ? , T04_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
				 coinitiated.getT04_AccNo(),coinitiated.getIfsccode(),coinitiated.getPolicyno());

//		getdata = jdbctemplate.queryForObject(
//				"select ifsccode,T04_AccNo from tbl_payoutfileT04 where contractno=?",
//				new BaseFileRemarkUpdate(), policyno);

		return getdata;

	}

	// =================================END===================================

	// =======================================================================================================

	private static class accno implements RowMapper<BaseFile> {

		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile bs = new BaseFile();
			bs.setT04_AccNo(rs.getString("T04_AccNo"));

			return bs;
		}

	}

	@Override
	public boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?,  T04_bank_remark=?,T04_bank_status=?,T04_onersaccno=?,T04_onersifsc=?,"
						+ "[T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? ,  T04_finalRemarks='Discrepancy' , T04_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
						coinitiated.getT04_AccNo(), coinitiated.getT04_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT04_onersaccno(), coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT04] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getCheckName().equals("Name matched")) {

				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT04] " + "SET mandate_flag = CASE "
						+ "WHEN T04_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
						+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
						+ "END " + "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getT04_AccNo(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getReqntype(), policyno);

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?,  T04_bank_remark=?,T04_bank_status=?,T04_onersaccno=?,T04_onersifsc=?,"
						+ "T04_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T04_finalRemarks = 'OK TO PROCESS ONE RS',  T04_Flag = 'Y' , [T04_assignto] = ? , [T04_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
						coinitiated.getT04_AccNo(), coinitiated.getT04_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT04_onersaccno(), coinitiated.getT04_onersifsc(),coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Partial Ok")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T04_finalRemarks = 'Partial OK',  T04_Flag = 'Y',"
						+ "T04_AccNo=? ,T04_sheet_BeneName=?,  T04_bank_remark=?,T04_bank_status=?,T04_onersaccno=?,T04_onersifsc=?,"
								+ " [T04_assignto] = ? , [T04_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
						coinitiated.getT04_AccNo(), coinitiated.getT04_sheet_BeneName(), coinitiated.getBankRemarks(),
						coinitiated.getBankStatus(), coinitiated.getT04_onersaccno(), coinitiated.getT04_onersifsc(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Need To Check")) {

				jdbctemplate.update(
						" Update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks ='Need To Be Check' , [current_Status] = 'REONE PENDING' , T04_finalRemarks = 'Need To Be Check',  T04_Flag = 'Y' ,T04_AccNo = ? , T04_sheet_BeneName=?, "
								+ " T04_bank_remark=?,T04_bank_status=?,T04_onersaccno=?,T04_onersifsc=?,[T04_assignto] = ? , [T04_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks in ('DataEntryPool','EMP Call Log','Refer To IPRU')",
								coinitiated.getT04_AccNo(), coinitiated.getT04_sheet_BeneName(), coinitiated.getBankRemarks(),
								coinitiated.getBankStatus(), coinitiated.getT04_onersaccno(), coinitiated.getT04_onersifsc(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
						coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
						coinitiated.getReqntype(), coinitiated.getNrenro(), coinitiated.getPolicyno());

			}

			if (!coinitiated.getAdddiscr().equals("")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?,  T04_bank_remark=?,T04_bank_status=?,T04_onersaccno=?,T04_onersifsc=?,"
						+ " [T04_discripancyreason] = ? , [T04_assignto] = ? , "
								+ "[T04_ProcessDate] = ? ,  T04_Flag = 'D',T04_Remarks = 'Discrepacy',  T04_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
								+ "  where contractno = ? ",
								coinitiated.getT04_AccNo(), coinitiated.getT04_sheet_BeneName(), coinitiated.getBankRemarks(),
								coinitiated.getBankStatus(), coinitiated.getT04_onersaccno(), coinitiated.getT04_onersifsc(),
								coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getPolicyno());

			}

			if (isOneRupeeNotDone) {
				jdbctemplate.update(
						"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
						coinitiated.getPolicyno());
			}

//			} else if (coinitiated.getReason().equals("Refer To Ipru")) {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[tbl_payoutfileT04] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? ,  [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks = 'DataEntryPool'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
//						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
//						coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//			} else {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[tbl_payoutfileT04] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , [T04_finalRemarks] = 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks = 'DataEntryPool'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
//						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
//						coinitiated.getBankproof(), coinitiated.getPolicyno());
//			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertdiscrepancy(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {

		if (coinitiated.getCheckName().equals("Name matched")) {

			String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT04] " + "SET mandate_flag = CASE "
					+ "WHEN T04_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
					+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
					+ "END " + "WHERE contractno = ?";

			jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
					coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, T04_Remarks = 'Ok To Process',[current_Status] = 'REONE DONE',T04_finalRemarks = 'OK TO PROCESS ONE RS',  T04_Flag = 'Y' , [T04_assignto] = ? , [T04_ProcessDate] = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks like '%dis%'",
					coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
					coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getIfsccode(),
					coinitiated.getBankname(), coinitiated.getBranchname(), coinitiated.getNmcode(),
					coinitiated.getMainPaymentMode(), coinitiated.getNrenro(), coinitiated.getPolicyno());

		}

		else if (!coinitiated.getDiscripancytag().equals("")) {

			jdbctemplate.update(

					"Update [payout].[dbo].[tbl_payoutfileT04] set  T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'D',T04_Remarks = 'Discrepacy',  T04_finalRemarks='DISCREPANCY', [current_Status] = 'DISCREPANCY POOL'"
							+ "  where contractno = ? ",
							coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
					coinitiated.getPolicyno());

		} else if (coinitiated.getReason().equals("Refer To Ipru")) {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?,  [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? ,  [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks like '%dis%'",

					coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(), coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
					coinitiated.getBankproof(), coinitiated.getPolicyno());

		} else if (coinitiated.getAdddiscr() != "") {

			jdbctemplate.update(
					"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='Discrepancy',T04_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?   where contractno = ? and T04_Remarks like '%dis%'",

					coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
					coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

		}

		if (isOneRupeeNotDone) {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks='ONE RS NOT DONE' WHERE contractno=? ",
					coinitiated.getPolicyno());
		}

		return false;
	}

	// =======================================================================================================

	@Override
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {
				
				String updateQuery = "UPDATE [payout].[dbo].[tbl_payoutfileT04] " + "SET mandate_flag = CASE "
						+ "WHEN T04_AccNo <> ? THEN 'Y' " + "WHEN ifsccode <> ? THEN 'Y' "
						+ "WHEN clientnumber <> ? THEN 'Y' " + "WHEN reqntype <> ? THEN 'Y' " + "ELSE mandate_flag "
						+ "END " + "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getAccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getClientid(), coinitiated.getMainPaymentMode(), policyno);


				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?,  [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y', status = ? , T04_finalRemarks='Discrepancy',T04_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ?  where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[tbl_payoutfileT04] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='Discrepancy',T04_Remarks = 'Discrepancy' ,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? ,  [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , T04_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ?, ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getReqntype(),coinitiated.getNrenro(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo=? ,T04_sheet_BeneName=?, T04_onersaccno=?,T04_onersifsc=?, [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'Y' , status = ? , [T04_finalRemarks] = 'OK TO PROCESS ONE RS',[T04_Remarks] = 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? , ifsccode = ? , bankname= ? , branchname=?, nmcode=?,reqntype=?,nrenro = ? where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getT04_AccNo(),coinitiated.getT04_sheet_BeneName(),coinitiated.getT04_onersaccno(),coinitiated.getT04_onersifsc(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(),coinitiated.getIfsccode(),coinitiated.getBankname(),coinitiated.getBranchname(),coinitiated.getNmcode(),coinitiated.getMainPaymentMode(),coinitiated.getNrenro(), coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public List<BaseFileStatus> baseFileStatusT04() {

		List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();

		l = jdbctemplate.query(
				"select type,total,done,pending from [payout].[dbo].[BaseFileStatus] where processName='T-04'",
				new statusRowMapper());

		return l;
	}

	private static class statusRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus baseFileStatus = new BaseFileStatus();
			baseFileStatus.setType(rs.getString("type"));
			baseFileStatus.setTotal_T04(rs.getString("total"));
			baseFileStatus.setDone_T04(rs.getString("done"));
			baseFileStatus.setPending_T04(rs.getString("pending"));
			return baseFileStatus;
		}
	}

	@Override
	public List<BaseFileStatus> countOfT04() {

		List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();

		l = jdbctemplate.query(
				"select total,partialOk,needToBeCheck from [payout].[dbo].[BaseFileStatus] where processName='countOfT04'",
				new mainCountRowMapper());

		return l;
	}

	private static class mainCountRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus mainCount = new BaseFileStatus();
			mainCount.setTotalCount_T04(rs.getString("total"));
			mainCount.setTotalPartialOk_T04(rs.getString("partialOk"));
			mainCount.setTotalNeedToBeCheck_T04(rs.getString("needToBeCheck"));
			return mainCount;
		}
	}

	@Override
	public BaseFile getOneRsDetails(String vaccNo) {

		BaseFile getdata = null;

		
		getdata = jdbctemplate.queryForObject( "SELECT  top(1) Bene_Name, Remarks, CURRENT_STATUS, IFSC_CODE, CREDIT_ACCOUNT_NO  \r\n"
				+ " FROM [SheetKraft].[dbo].[tbl_SamplingOneRs]  \r\n"
				+ " WHERE CREDIT_ACCOUNT_NO = ? \r\n"
				+ " AND formattedDate = ( \r\n"
				+ " SELECT MAX(formattedDate)  \r\n"
				+ " FROM [SheetKraft].[dbo].[tbl_SamplingOneRs] \r\n"
				+ " WHERE CREDIT_ACCOUNT_NO = ?)",
	//	getdata = jdbctemplate.queryForObject( "select Bene_Name,Remarks,CURRENT_STATUS,IFSC_CODE,CREDIT_ACCOUNT_NO from [SheetKraft].[dbo].[tbl_SamplingOneRs] where CREDIT_ACCOUNT_NO = ?",
//				getdata = jdbctemplate.queryForObject( "SELECT Bene_Name, Remarks, CURRENT_STATUS, IFSC_CODE, CREDIT_ACCOUNT_NO \r\n"
//						+ "FROM [SheetKraft].[dbo].[tbl_SamplingOneRs] \r\n"
//						+ "WHERE CREDIT_ACCOUNT_NO = ? \r\n"
//						+ "AND upldate = (\r\n"
//						+ "    SELECT MAX(upldate) \r\n"
//						+ "    FROM [SheetKraft].[dbo].[tbl_SamplingOneRs] \r\n"
//						+ "    WHERE CREDIT_ACCOUNT_NO = ?\r\n"
//						+ ")",
				new OneRsRowMapper(), vaccNo , vaccNo );

		return getdata;
	}

	private static class OneRsRowMapper implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();

			baseFileModel.setT04_sheet_BeneName(rs.getString("Bene_Name"));
			baseFileModel.setT04_bank_remark(rs.getString("Remarks"));
			baseFileModel.setT04_bank_status(rs.getString("CURRENT_STATUS"));
			baseFileModel.setT04_onersifsc(rs.getString("IFSC_CODE"));
			baseFileModel.setT04_onersaccno(rs.getString("CREDIT_ACCOUNT_NO"));

			return baseFileModel;
		}
	}

}
