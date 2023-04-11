package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.ExportAnnuityFile;
import com.prodata.Payoutprocess.repo.AnnuityRepo;

@Service
public class AnnuityServicesImpl implements AnnuityServices {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AnnuityRepo annuityRepo;

	@Override
	public boolean exeQuery() {

		/*
		 * emp file lookup
		 */
		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set [deuDate] = [nextPayDate]");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set [deuDate] = FORMAT(cast([deuDate] as date),'dd/MM/yyyy')");
		jdbcTemplate.update(
				"update a set a.callDesc = b.calldesc , a.recvDate = b.recvdate from [payout].[dbo].[Annity_File] a,[payout].[dbo].[emp] b where a.chdrNum=b.policyno and b.flag='Y'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set recvDate = FORMAT(cast(recvDate as date),'dd-MM-yyyy')");

		/*
		 * Payout file lookup
		 */
		jdbcTemplate.update(
				"update a set a.mandateRefNo=b.mandateref,a.reqType=b.reqntype,a.effectiveDate=b.effdate,a.nmCode=b.bankacc,a.bankAccNo=b.bankaccno,a.mandateStatus=b.mandatestatus from [payout].[dbo].[Annity_File] a,[payout].[dbo].payinpayoutdetailsR1 b where a.chdrNum=b.contractno and b.flag='Y'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set effectiveDate = FORMAT(cast(effectiveDate as date),'dd-MM-yyyy')");

		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set bankAccNo= replace(bankAccNo,' ', '') where bankAccNo is NOT NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set bankAccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(bankAccNo, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where bankAccNo is NOT NULL");

		/*
		 * bank creadential data
		 */
		jdbcTemplate.update(
				"update a set a.ifsc_code = b.[Ifsc Code] from [payout].[dbo].[Annity_File] a,[payout].[dbo].[BankCredentials] b where a.nmCode=b.[Nm Code]");
		jdbcTemplate.update(
				"update a set a.mergeIfsc = b.newifsc  from [payout].[dbo].[Annity_File] a,[payout].[dbo].mergeifsc_nm_bankname b where a.ifsc_code=b.oldifsc");
		jdbcTemplate
				.update("update [payout].[dbo].[Annity_File] set ifsc_code = mergeIfsc where mergeIfsc is NOT NULL");

		jdbcTemplate.update(
				"update a set a.deathdate = b.deathdate from [payout].[dbo].[Annity_File] a,[payout].[dbo].glregqueryR1 b where a.chdrnum=b.contractno");
		jdbcTemplate.update(
				"update a set a.clientNumber = b.customerclientno,a.custFullName = b.custfullname from [payout].[dbo].[Annity_File] a,[payout].[dbo].basic_d b where a.chdrnum=b.contractno");
		jdbcTemplate.update(
				"update a set a.oneRsName = b.bankbenname , a.[oneRsStatus] = b.bankremarks  from [payout].[dbo].[Annity_File] a,[payout].[dbo].[onersconso] b where a.bankAccNo=b.accountno");

		jdbcTemplate
				.update("update [payout].[dbo].[Annity_File] SET custname = custfullname , onersname_new = oneRsName");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custname = LOWER(custname) , onersname	_new = LOWER(onersname_new)");

		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark = 'One Rs Not Found' where onersname_new is NULL");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '')");
		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set custname= replace(custname,' ', '')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname_new, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '')");
		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set onersname_new= replace(onersname,' ', '')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new = SUBSTRING(onersname_new,4,LEN(onersname_new)-1) where (onersname_new like 'mrs%')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File]  set onersname_new = SUBSTRING(onersname_new,3,LEN(onersname_new)-1) where (onersname_new like 'mr%' OR onersname_new like 'ms%')");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set onersname_new = SUBSTRING(onersname_new,5,LEN(onersname_new)-1) where (onersname_new like 'miss%')");
		jdbcTemplate
				.update("update [payout].[dbo].[Annity_File] set remark = 'One Rs Ok' where custname = onersname_new");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark = 'Need To Be Check' where onersname_new = 'NA'");
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark ='Partial OK' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname_new,LEN(onersname_new)-5,LEN(onersname_new)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname_new,0,7) or SUBSTRING(onersname_new,0,LEN(onersname_new)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL");

		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set deathDate='-' where deathDate='99999999'");

		return annuityRepo.exeQuery();
	}

	@Override
	public List<ExportAnnuityFile> annuityFile(String startdate, String enddate) {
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

}
