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

		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set [deuDate] = [nextPayDate] where callDesc is null");
//		jdbcTemplate.update(
//				"update [payout].[dbo].[Annity_File] set [deuDate] = FORMAT(cast([deuDate] as date),'dd/MM/yyyy') where callDesc is null");

		// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbcTemplate.update(
				"update a set a.callDesc = b.calldesc , a.recvDate = b.recvdate from [payout].[dbo].[Annity_File] a,[payout].[dbo].[emp] b where a.chdrNum=b.policyno and b.flag='Y'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set [epmac] = (select case when CHARINDEX('Account NO:',calldesc)> 0 then REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA' end from [payout].[dbo].[Annity_File] acc  where Annity_File.chdrNum = acc.chdrNum)");
		jdbcTemplate.update(
				"update a set a.mandateRefNo=b.mandateref,a.reqType=b.reqntype,a.effectiveDate=b.effdate,a.nmCode=b.bankacc,a.bankAccNo=b.bankaccno,a.mandateStatus=b.mandatestatus from [payout].[dbo].[Annity_File] a,[payout].[dbo].payinpayoutdetailsR1 b where a.chdrNum=b.contractno and b.flag='Y'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set effectiveDate = FORMAT(cast(effectiveDate as date),'dd-MM-yyyy')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set bankAccNo= replace(bankAccNo,' ', '') where bankAccNo is NOT NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set bankAccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(bankAccNo, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where bankAccNo is NOT NULL");

		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set true_false = 'True' where epmac=bankaccno");
		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set true_false = 'False' where epmac!=bankaccno");

		// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbcTemplate
				.update("update [payout].[dbo].[Annity_File] set [accno remark] = 'Epm Acc' where true_false = 'True'");
		jdbcTemplate
				.update("update [payout].[dbo].[Annity_File] set [accno remark]='No Mandate' where bankaccno is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set [accno remark] = 'Mandate Acc' where [accno remark] is null");

		// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbcTemplate.update(
				"update a set a.oneRsName=b.bankbenname,a.OneRsAccNo=b.accountno,a.OneRsIfscCode=b.ifsccode,a.BankStatus=b.bankstatus,a.BankRemark=b.bankremarks  from [payout].[dbo].[Annity_File] a,[payout].[dbo].[onersconso] b where a.bankAccNo=b.accountno and a.[accno remark] != 'No Mandate'");
		jdbcTemplate.update(
				"update a set a.ifsc_code = b.ifscCode from [payout].[dbo].[Annity_File] a,[payout].[dbo].[NM_Code_List] b where a.bankAccNo=b.NM_Code and a.[accno remark] != 'No Mandate'");
		jdbcTemplate.update(
				"update a set a.nmcode = b.NM_Code from [payout].[dbo].[Annity_File] a,[payout].[dbo].[NM_Code_List] b where a.ifsc_code=b.ifscCode and a.[accno remark] != 'No Mandate'");
		jdbcTemplate.update(
				"update a set a.ifsc_code = b.[Ifsc Code],a.Bank_Name=b.[Bank Name],a.Branch_Name=b.[branch name],a.MICR_Code=b.[Micr Code] from [payout].[dbo].[Annity_File] a,[payout].[dbo].[BankCredentials] b where a.bankAccNo=b.[Nm Code] and a.[accno remark] != 'No Mandate'");
		jdbcTemplate.update(
				"update a set a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.Bank_Name=b.bankname,a.Branch_Name=b.branchname from [payout].[dbo].[Annity_File] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsc_code=b.[oldifsc] and [accno remark]!='No Mandate'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set ifsc_code = mergeIfsc  where mergeIfsc is not null and [accno remark] != 'No Mandate'");

		// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbcTemplate.update(
				"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus from [payout].[dbo].[Annity_File] a,[payout].[dbo].[glregqueryR1] b where a.chdrNum=b.contractno");
		jdbcTemplate.update(
				"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[Annity_File] a,[payout].[dbo].[glregqueryR4] b where a.chdrNum=b.chdrnum");
		jdbcTemplate.update(
				"update a set a.trusteename = b.custfullname from [payout].[dbo].[Annity_File] a,[payout].[dbo].[glregqueryR5] b where a.trusteeclientid=b.clientnumber");
		jdbcTemplate.update(
				"update a set a.assigneeid = b.clntnum from [payout].[dbo].[Annity_File] a,[payout].[dbo].[glregqueryR2] b where a.chdrNum=b.contractno");
		jdbcTemplate.update(
				"update a set a.assigneename = b.custfullname from [payout].[dbo].[Annity_File] a,[payout].[dbo].[glregqueryR3] b where a.assigneeid=b.clientnumber");
		jdbcTemplate.update(
				"update a set a.clientNumber = b.customerclientno,a.custFullName = b.custfullname from [payout].[dbo].[Annity_File] a,[payout].[dbo].basic_d b where a.chdrnum=b.contractno");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set clientnumber = trusteeclientid where trusteeclientid is not null");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custfullname = trusteename where trusteename is not null");
		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set deathDate='-' where deathDate='99999999'");

		// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] SET custname = custfullname , onersname_new = oneRsName where custname is null and onersname_new is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custname = LOWER(custname) , onersname_new = LOWER(onersname_new) where custname is null and onersname_new is null");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark = 'One Rs Not Found' where onersname_new is NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custname is NOT NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custname= replace(custname,' ', '') where custname is NOT NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname_new, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where onersname_new is NOT NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new= replace(onersname,' ', '') where onersname_new is NOT NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new = SUBSTRING(onersname_new,4,LEN(onersname_new)-1) where (onersname_new like 'mrs%')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File]  set onersname_new = SUBSTRING(onersname_new,3,LEN(onersname_new)-1) where (onersname_new like 'mr%' OR onersname_new like 'ms%')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new = SUBSTRING(onersname_new,5,LEN(onersname_new)-1) where (onersname_new like 'miss%')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark = 'Ok To Process' ,[current_Status] = 'REONE DONE'  , finalRemark = 'OK TO PROCESS' , flag='N' where custname = onersname_new");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where onersname_new = 'NA'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark ='Partial OK' , [current_Status] = 'REONE PENDING' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname_new,LEN(onersname_new)-5,LEN(onersname_new)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname_new,0,7) or SUBSTRING(onersname_new,0,LEN(onersname_new)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark = 'Need To Be Check' where remark is NULL and [accno remark] != 'No Mandate'");

		// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbcTemplate.update("update [payout].[dbo].Annity_File set len_AccNo = LEN(bankaccno) where len_AccNo is NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set current_Status = 'DISCREPANCY POOL',discripancyreason='Account Number Less Than Five Digit',flag='D' where len_AccNo <= 5");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set current_Status = 'DISCREPANCY POOL',discripancyreason='IFSC Code is NUll',flag='D' where ifsc_code is null and [accno remark] != 'No Mandate'");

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
