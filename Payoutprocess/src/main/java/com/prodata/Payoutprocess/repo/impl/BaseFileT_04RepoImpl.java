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

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where T04_assignto=? and T04_ProcessDate=? and T04_Remarks = 'Partial OK'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and T04_Remarks = 'Partial OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='Y' and  T04_Remarks = 'Partial OK' select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and T04_Remarks = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where (T04_assignto is null or T04_assignto = '') and T04_flag = 'Y' and  T04_Remarks = 'Partial OK'  order by T04_DueDate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set T04_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[payoutfile] where (T04_assignto is null or T04_assignto = '') and T04_flag = 'Y' and  T04_Remarks = 'Partial OK' order by T04_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set	appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='Y' and T04_Remarks = 'Partial OK'");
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
				"update [payout].[dbo].[payoutfile] set [T04_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T04_assignto] = ? and [T04_flag] = 'Y' and T04_Remarks = 'Partial OK')",
				empId);

		return i;
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where T04_assignto=? and T04_ProcessDate=? and T04_Remarks = 'Need To Be Check'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and T04_Remarks = 'Need To Be Check'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='Y'select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and T04_Remarks = 'Need To Be Check'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where (T04_assignto is null or T04_assignto = '') and T04_flag = 'Y' and T04_Remarks = 'Need To Be Check' order by maturitydate Asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set T04_assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[payoutfile] where (T04_assignto is null or T04_assignto = '') and T04_flag='Y' and T04_Remarks = 'Need To Be Check' order by T04_DueDate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,T04_assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T04_flag='Y' and T04_Remarks = 'Need To Be Check'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}
	
//	@Override
//	public int getLatestCountDiscrepancy() {
//
//		return jdbctemplate.queryForObject ("select count(*) from [payout].[dbo].[payoutfile]  where discripancyreason is not null",Integer.class);
//	}
//
//	
//	@Override
//	public BaseFile gett4Discrepancy(String empId) {
//
//		BaseFile getData = null;
//
//		try {
//			int count = jdbctemplate.queryForObject(
//					"select count(*) from payoutfile where discripancyreason is not null",
//					Integer.class);
//			 if (count > 0) {
//				getData = jdbctemplate.queryForObject(
//						" select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] \r\n"
//						+ " where discripancyreason is not null order by maturitydate Asc",
//						new BaseFileRowMapper());
// 
//			}
//
//		} catch (Exception e) {
//			getData = null;
//			e.printStackTrace();
//		}
//
//		return getData;
//	}

	@Override
	public int updateUserNtbc(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [T04_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T04_assignto] = ? and [T04_flag] = 'Y' and T04_Remarks = 'Need To Be Check')",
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
			baseFileModel.setAccountnumber(rs.getString("T04_AccNo"));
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
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where T04_flag = 'Y'  and T04_Remarks = 'Partial OK' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,T04_AccNo,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where T04_flag = 'Y' and T04_Remarks = 'Need To Be Check' and [contractno] =  ?",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , T04_finalRemarks=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getDiscripancytag(), coinitiated.getBankproof(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , T04_finalRemarks=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getAdddiscr(), coinitiated.getBankproof(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? ,  [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , T04_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {
				System.out.println("insert " + coinitiated.getCheckName());

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ?  , [T04_namediscripancy] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , T04_finalRemarks = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			}
			
			if(isOneRupeeNotDone) {
				jdbctemplate.update("update [payout].[dbo].[payoutfile] set T04_Remarks='ONE RS NOT DONE' WHERE contractno=? and T04_Remarks = 'Partial OK'",coinitiated.getPolicyno());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
	
	// =========Added Coding for 'One Rs Not Done'==========
	public BaseFile insertOneRsNotDone(BaseFile coinitiated, String policyno) {
		
		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select ifsccode,T04_AccNo from payoutfile where contractno=? and T04_Remarks = 'Partial OK'",
				new BaseFileRemarkUpdate(), policyno);

		return getdata ;
		
	}

	// =================================END===================================

	@Override
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N', status = ? , T04_finalRemarks=? ,[current_Status] = 'REONE DONE',Bank_Proof = ?  where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getDiscripancytag(), coinitiated.getBankproof(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_discripancyreason] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , T04_finalRemarks=? , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getAdddiscr(), coinitiated.getBankproof(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? ,  [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , T04_finalRemarks='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T04_KYCName] = ? , [T04_bankProof_Name] = ? , [T04_namediscripancy] = ? , [T04_assignto] = ? , [T04_ProcessDate] = ? ,  T04_Flag = 'N' , status = ? , [T04_finalRemarks] = 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and T04_Remarks='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());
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




	



	

}
