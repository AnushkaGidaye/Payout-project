package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;
import com.prodata.Payoutprocess.repo.AnnuityRepo;

@Service
public class AnnuityServicesImpl implements AnnuityServices {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AnnuityRepo annuityRepo;

	@Override
	public boolean exeQuery() {
	
		jdbcTemplate.update(
				"insert into Annity_File (chdrNum,repNum,applicationNo,nextPayDate,regPay)  select chdrunm,repNum,applicationNo,nextPayDate,regPayRef from AnnuityBaseFile c where  not exists (select 1 from [payout].[dbo].[Annity_File] s where s.chdrNum=c.chdrunm)");
		
		jdbcTemplate.update(
				"update a set a.callDesc = b.calldesc , a.recvDate = b.recvdate from  [payout].[dbo].[Annuity_emp] b,[payout].[dbo].[Annity_File] a  where a.chdrNum=b.policyno");
		
		jdbcTemplate.update(
				"update a set a.mandateRefNo = b.mandateRefNo , a.reqType = b.reqntype ,a.effectiveDate = b.effectiveDate ,a.nmCode = b.bankAcc ,a.bankAccNo = b.bankAccNo ,a.mandateStatus = b.mandateStatus from  [payout].[dbo].[IA_Payout_Query] b , [payout].[dbo].[Annity_File] a  where a.chdrNum = b.contractno");
		
		jdbcTemplate.update(
				"update a set a.ifsc_code = b.ifscCode from [payout].[dbo].[Annity_File] a,[payout].[dbo].[NM_Code_List] b where a.nmCode=b.NM_Code");


		jdbcTemplate.update(
				"update a set a.ifsc_code = b.ifscCode from [payout].[dbo].[Annity_File] a,[payout].[dbo].[NM_Code_List] b where a.nmCode=b.NM_Code");

		jdbcTemplate.update(
				"update a set a.nmcode = b.NM_Code from [payout].[dbo].[Annity_File] a,[payout].[dbo].[NM_Code_List] b where a.ifsc_code=b.ifscCode");

		
		jdbcTemplate.update(
				"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[Annity_File] a,[payout].[dbo].[AnnuityglregqueryR4] b where a.chdrNum=b.chdrnum");
		
		jdbcTemplate.update(
				"update a set a.trusteename = b.custfullname from [payout].[dbo].[Annity_File] a,[payout].[dbo].[AnnuityglregqueryR5] b where a.trusteeclientid=b.clientnumber");

		jdbcTemplate.update(
				"update a set a.deathDate = b.deathdate from [payout].[dbo].[Annity_File] a,[payout].[dbo].[AnnuityglregqueryR1] b where a.chdrNum=b.contractno");

		jdbcTemplate.update(
				"update a set a.clientNumber = b.customerclientno , a.custFullName = b.custfullname   from [payout].[dbo].[Annity_File] a,[payout].[dbo].[Annuity_basic_d] b where a.chdrNum=b.contractno");

		return annuityRepo.exeQuery();
	}

	@Override
	public List<Export_AnnuityFile> annuityFile(String startdate, String enddate) {
		return annuityRepo.annuityFile(startdate, enddate);
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		return annuityRepo.getLatestCountPartial(empId, currentdate);
	}

	@Override
	public AnnuityFile getappDetailsPartial(String empId) {
		return annuityRepo.getappDetailsPartial(empId);
	}

	@Override
	public int updateUserPartial(String empId) {
		return annuityRepo.updateUserPartial(empId);
	}

	@Override
	public List<String> discripancytag() {
		return annuityRepo.discripancytag();
	}

	@Override
	public int getLatestCountNTBC(String empId, String currentdate) {
		return annuityRepo.getLatestCountNTBC(empId, currentdate);
	}

	@Override
	public AnnuityFile getappDetailsNTBC(String empId) {
		return annuityRepo.getappDetailsNTBC(empId);
	}

	@Override
	public int updateUserNTBC(String empId) {
		return annuityRepo.updateUserNTBC(empId);
	}

	@Override
	public boolean insertpartialok(AnnuityFile annuity, String policyno) {
		return annuityRepo.insertpartialok(annuity, policyno);
	}

	@Override
	public boolean insertneedtobecheck(AnnuityFile annuity, String policyno) {
		return annuityRepo.insertneedtobecheck(annuity, policyno);
	}

	@Override
	public AnnuityFile searchpolicyPartialOk(String policyData) {
		return annuityRepo.searchpolicyPartialOk(policyData);
	}

	@Override
	public AnnuityFile searchpolicyNeedToBeCheck(String policyData) {
		return annuityRepo.searchpolicyNeedToBeCheck(policyData);
	}

}
