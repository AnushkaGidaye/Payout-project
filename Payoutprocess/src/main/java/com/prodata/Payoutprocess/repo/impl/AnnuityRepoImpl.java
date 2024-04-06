package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;
import com.prodata.Payoutprocess.repo.AnnuityRepo;

@Service
public class AnnuityRepoImpl implements AnnuityRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[AnnuityFileName] where flag='Y'",
				String.class);
	}

	@Override
	public boolean exeQuery() {
		return false;
	}

	@Override
	public List<Export_AnnuityFile> annuityFile(String startdate, String enddate) {

		final String query = "select chdrNum,repNum,applicationNo,regPay,nextPayDate,deuDate,callDesc,recvDate,mandateRefNo,reqType,effectiveDate,nmCode,bankAccNo,mandateStatus,ifsc_code,mergeIfsc,deathDate,clientNumber,custFullName,oneRsName,BankRemark,remark from [payout].[dbo].[Annity_File]";

		return jdbctemplate.query(query, new ResultSetExtractor<List<Export_AnnuityFile>>() {
			@Override
			public List<Export_AnnuityFile> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_AnnuityFile> studentList = new ArrayList<Export_AnnuityFile>();
				while (rs.next()) {
					Export_AnnuityFile student = new Export_AnnuityFile(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[Annity_File] where [assignto]=? and [ProcessDate]=? and flag='N' and remark = 'PARTIAL OK'",
				Integer.class, empId, currentdate);
	}

	@Override
	public AnnuityFile getappDetailsPartial(String empId) {

		AnnuityFile getData = null;

		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[Annity_File] where flag='Y' and remark = 'PARTIAL OK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[Annity_File] set appLockedDate=null,[assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'PARTIAL OK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) [chdrNum],applicationNo,deuDate,deathDate,mandateRefNo,reqType,clientNumber,callDesc,bankAccNo,ifsc_code,MICR_Code,mergeIfsc,Bank_Name,nmCode,Branch_Name,custFullName,oneRsName,OneRsAccNo,OneRsIfscCode,BankStatus,BankRemark  from [payout].[dbo].[Annity_File] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'PARTIAL OK' order by deuDate desc",
						new AnnuityFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [assignto]=?,appLockedDate=GETDATE() where [chdrNum]=(select top(1) [chdrNum] from [payout].[dbo].[Annity_File] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'PARTIAL OK' order by deuDate desc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [appLockedDate]=null,[assignto]=NULL where [appLockedDate] < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'PARTIAL OK'");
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
					"select count(*) from [payout].[dbo].[Annity_File] where flag='Y' and remark = 'NEED TO BE CHECK'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[Annity_File] set appLockedDate=null,[assignto]=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'NEED TO BE CHECK'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) [chdrNum],applicationNo,deuDate,deathDate,mandateRefNo,reqType,clientNumber,callDesc,bankAccNo,ifsc_code,MICR_Code,mergeIfsc,Bank_Name,nmCode,Branch_Name,custFullName,oneRsName,OneRsAccNo,OneRsIfscCode,BankStatus,BankRemark  from [payout].[dbo].[Annity_File] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'NEED TO BE CHECK' order by deuDate desc",
						new AnnuityFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [assignto]=?,appLockedDate=GETDATE() where [chdrNum]=(SELECT TOP (1) [chdrNum] FROM [payout].[dbo].[Annity_File] where (assignto is null or assignto = '') and flag='Y' and remark = 'NEED TO BE CHECK')",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[Annity_File] set [appLockedDate]=null,[assignto]=NULL where [appLockedDate] < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'NEED TO BE CHECK'");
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
				"select count(*) from  [payout].[dbo].[Annity_File] where [assignto]=? and [ProcessDate]=? and flag='N' and remark = 'NEED TO BE CHECK'",
				Integer.class, empId, currentdate);
	}

	@Override
	public int updateUserNTBC(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[Annity_File] set [assignto] = NULL where [chdrNum] =(SELECT TOP (1) [chdrNum] FROM  [payout].[dbo].[Annity_File] where [assignto] = ? and flag = 'Y' and remark = 'NEED TO BE CHECK')",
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
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ? , [Discrepancy_Reason] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? ,final_Remarks = 'DISCREPANCY CASE'  where [chdrNum] = ? and [remark]='NEED TO BE CHECK'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(),
						annuity.getDiscripancytag(), annuity.getRemarkby(), annuity.getRemarkdate(),
						annuity.getRemarks(), annuity.getPolicyNo());

			} else if (annuity.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ? , [Discrepancy_Reason] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'DISCREPANCY CASE'  where [chdrNum] = ? and [remark]='NEED TO BE CHECK'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(),
						annuity.getDiscripancytag(), annuity.getRemarkby(), annuity.getRemarkdate(),
						annuity.getRemarks(), annuity.getPolicyNo());

			} else if (annuity.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [KYC_Name] = ? , [Bank_ProofName] = ? , [Name_Discrepancy] = ?  , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? ,final_Remarks = 'REFER TO IPRU'  where [chdrNum] = ? and [remark]='NEED TO BE CHECK'",
						annuity.getKycName(), annuity.getBankProofName(), annuity.getReason(), annuity.getRemarkby(),
						annuity.getRemarkdate(), annuity.getRemarks(), annuity.getPolicyNo());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[Annity_File] set [Name_Discrepancy] = ? , [assignto] = ? , [ProcessDate] = ? ,  [flag] = 'N' , status = ? , final_Remarks = 'OK TO PROCESS' where [chdrNum] = ? and [remark]='NEED TO BE CHECK'",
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
