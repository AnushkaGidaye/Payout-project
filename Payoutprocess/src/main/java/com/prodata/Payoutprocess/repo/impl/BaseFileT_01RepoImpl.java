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
	public int getLatestCountPartial(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where [T01_assignto]=? and [T01_ProcessDate]=? and T01_Remarks = 'Partial OK'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and [T01_Remarks] = 'Partial OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and [T01_Remarks] = 'Partial OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where (T01_assignto is null or T01_assignto = '') and T01_flag = 'Y' and [T01_Remarks] = 'Partial OK' order by maturitydate asc",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[payoutfile] where ([T01_assignto] is null or [T01_assignto] = '') and T01_flag='Y' and [T01_Remarks] = 'Partial OK')",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y' and [T01_Remarks] = 'Partial OK'");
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

	private static class BaseFileRowMapperT1 implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();

			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custname"));
			baseFileModel.setApplicationno(rs.getString("appno"));
			baseFileModel.setEpmCallDesc(rs.getString("epmac"));
			baseFileModel.setVaccountnumber(rs.getString("bankacc"));
			baseFileModel.setIfsccode(rs.getString("ifsccode"));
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
			baseFileModel.setEpmCallDesc(rs.getString("calldesc"));
			baseFileModel.setEpmRecevDate(rs.getString("recvd"));
			baseFileModel.setEpmAccNumber(rs.getString("epmac"));
			baseFileModel.setOnersaccno(rs.getString("onersaccno"));
			return baseFileModel;
		}
	}

	
	@Override
	public int updateUserPartial(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [T01_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T01_assignto] = ? and [T01_flag] = 'Y' and T01_Remarks = 'Partial OK')",
				empId);

		return i;
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where T01_assignto=? and [T01_ProcessDate]=? and T01_Remarks = 'Need To Be Check'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {

		BaseFile getData = null;

		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and [T01_Remarks] = 'Need To Be Check'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and [T01_Remarks] = 'Need To Be Check'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) reqntype,remark,contractno,clientnumber,custname,appno,bankaccno,ifsccode,bankacc,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,onersaccno from [payout].[dbo].[payoutfile] where ([T01_assignto] is null or [T01_assignto] = '') and T01_flag = 'Y' and [T01_Remarks] = 'Need To Be Check' order by maturitydate asc",
						new BaseFileRowMapperT1());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set [T01_assignto]=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[payoutfile] where ([T01_assignto] is null or [T01_assignto] = '') and T01_flag='Y' and [T01_Remarks] = 'Need To Be Check')",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y' and [T01_Remarks] = 'Need To Be Check'");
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
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where T01_flag = 'Y' and [contractno] =  ? and [T01_Remarks]='Partial OK'",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}
	
	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custname,appno,epmac,ifsccode,bankacc,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,onersaccno from [payout].[dbo].[payoutfile] where T01_flag = 'Y' and [contractno] =  ? and ([T01_Remarks]!='Ok To Process' or T01_Remarks is null)",
				new BaseFileRowMapperT1(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custname,appno,epmac,bankacc,ifsccode,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,onersaccno from [payout].[dbo].[payoutfile] where T01_flag = 'Y' and [contractno] =  ? and [T01_Remarks]='Need To Be Check'",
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
	public boolean insertpartialok(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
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
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getAdddiscr(), coinitiated.getBankproof(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ?  , [T01_namediscripancy] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks] = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Partial OK'",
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
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),coinitiated.getBankStatus(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Need To Be Check'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ?  , [T01_namediscripancy] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks] = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Need To Be Check'",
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
	public boolean insertDataEntry(BaseFile coinitiated, String policyno, String Vaccountnumber, String ifsccode) {

		try {
			if(coinitiated.getPolicyno() != null) {
				
				jdbctemplate.update("update [payout].[dbo].[payoutfile] set [T01_Remarks]='ONE RS NOT DONE', [bankacc] = ?,[ifsccode]=? where contractno=?",Vaccountnumber,ifsccode,policyno);
				
			}
		else if(coinitiated.getAccountnumber() == coinitiated.getOnersaccno() && coinitiated.getCustomername() == coinitiated.getOnersname()) {
				jdbctemplate.update("update [payout].[dbo].[payoutfile] set [T01_Remarks] = 'Ok To Process' , [current_Status] = 'REONE DONE' ,[T01_finalRemarks] = 'OK TO PROCESS ONE RS' , T01_Flag='Y' , [T01_assignto] = 'System Done',[bankacc] = ?,[ifsccode]=? where contractno=?",Vaccountnumber,ifsccode,policyno);
				System.out.println("ifsc"+ifsccode);
			}
			
			else if(coinitiated.getOnersname()=="NA" || coinitiated.getCustName() != coinitiated.getOnersname()){
				
				jdbctemplate.update("update [payout].[dbo].[payoutfile] set T01_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T01_Flag='Y',[bankacc] = ?,[ifsccode]=? where contractno=?",Vaccountnumber,ifsccode,policyno);
				
			}else {
				jdbctemplate.update("update [payout].[dbo].[payoutfile] set T01_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or SUBSTRING(onersname,0,LEN(onersname)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark='Data Entry',[bankacc] = ?,[ifsccode]=? and contractno=?",Vaccountnumber,ifsccode,policyno);
			}
//
//			if (coinitiated.getDiscripancytag() != "") {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
//						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
//						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
//					jdbctemplate.update(
//							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
//							policyno);
//
//				}
//
//			} else if (coinitiated.getAdddiscr() != "") {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? , [T01_discripancyreason] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]=?,[current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
//						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
//						coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//			} else if (coinitiated.getReason().equals("Refer To Ipru")) {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ? , [T01_namediscripancy] = ? ,  [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks]='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
//						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
//						coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//			} else {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[payoutfile] set [T01_KYCName] = ? , [T01_bankProof_Name] = ?  , [T01_namediscripancy] = ? , [T01_assignto] = ? , [T01_ProcessDate] = ? ,  [T01_Flag] = 'N' , status = ? , [T01_finalRemarks] = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and [T01_Remarks]='Data Entry'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
//						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
//						coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//			}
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

		//return jdbctemplate.queryForObject("select count(*) from  [payout].[dbo].[payoutfile] where [T01_assignto]=? and [T01_ProcessDate]=? and T01_Remarks = 'Partial OK'",Integer.class, empId, currentdate);
		return jdbctemplate.queryForObject("select count(*) from  [payout].[dbo].[payoutfile] where T01_Flag='Y' and ([T01_Remarks] != 'Ok To Process' or T01_Remarks is null)",Integer.class);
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
			int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and  T01_Remarks is null",Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and  T01_Remarks is null");

			if (count > 0) {
				//getData = jdbctemplate.queryForObject("select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where (T01_assignto is null or T01_assignto = '') and T01_flag = 'Y' and [T01_Remarks] = 'Data Entry' order by maturitydate asc",new BaseFileRowMapper());
				getData = jdbctemplate.queryForObject("select top(1) reqntype,remark,contractno,clientnumber,custname,appno,epmac,ifsccode,bankacc,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,onersaccno from [payout].[dbo].[payoutfile] where (T01_assignto is null or T01_assignto = '') and T01_flag = 'Y' and T01_Remarks is null order by maturitydate asc",new BaseFileRowMapperT1());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[payoutfile] where ([T01_assignto] is null or [T01_assignto] = '') and T01_flag='Y' and  T01_Remarks is null)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y' and  T01_Remarks is null");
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
			//int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and ([T01_Remarks] not in ('Ok To Process','Need To Be Check','Partial Ok') or T01_Remarks is null)",Integer.class);
			int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and  T01_Remarks is null",Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y'select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and  T01_Remarks is null");

			if (count > 0) {
				//getData = jdbctemplate.queryForObject("select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where (T01_assignto is null or T01_assignto = '') and T01_flag = 'Y' and [T01_Remarks] = 'Data Entry' order by maturitydate asc",new BaseFileRowMapper());
				getData = jdbctemplate.queryForObject("select top(1) reqntype,remark,contractno,clientnumber,custname,appno,epmac,ifsccode,bankacc,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,onersaccno from [payout].[dbo].[payoutfile] where (T01_assignto is null or T01_assignto = '') and T01_flag = 'Y' and T01_Remarks is null order by maturitydate asc",new BaseFileRowMapperT1());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set assignto=?,appLockedDate=GETDATE() where contractno=(SELECT TOP (1) contractno FROM [payout].[dbo].[payoutfile] where ([T01_assignto] is null or [T01_assignto] = '') and T01_flag='Y' and  T01_Remarks is null)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,[T01_assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and T01_flag='Y' and  T01_Remarks is null");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	@Override
	public int updateUserdiscrepany(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [T01_assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [T01_assignto] = ? and [T01_flag] = 'Y' and ([T01_Remarks] != 'Ok To Process' or T01_Remarks is null))",empId);

		return i;
	}

	

}
