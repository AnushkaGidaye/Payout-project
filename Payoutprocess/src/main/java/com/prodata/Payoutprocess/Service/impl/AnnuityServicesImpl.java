package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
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
		
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String Currentdate = formatter.format(date);

 	
		jdbcTemplate.update(
				"insert into [payout].[dbo].[Annity_File] (chdrNum,repNum,applicationNo,nextPayDate,regPay)  select chdrunm,repNum,applicationNo,nextPayDate,regPayRef from AnnuityBaseFile c where  not exists (select 1 from [payout].[dbo].[Annity_File] s where s.chdrNum=c.chdrunm)");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set upl_date = '"+ Currentdate +"' where upl_date is null");
		
		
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

		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set deathDate='-' where deathDate='99999999'");

	
		jdbcTemplate.update(
				"update  [payout].[dbo].[Annity_File]  set bankAccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(bankAccNo, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''),'(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') ,'-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', ''),' ','') where bankAccNo is NOT NULL");

	//================================================== sheetkraft ================================
		
		jdbcTemplate.update("update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");
		
		
		jdbcTemplate.update(
				"UPDATE a SET a.annuity_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.bankAccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[Annity_File] a");

		jdbcTemplate.update(
				"UPDATE a SET a.oneRsName = b.Bene_Name, a.OneRsAccNo=b.CREDIT_ACCOUNT_NO,a.OneRsIfscCode=b.IFSC_CODE,a.BankStatus=b.CURRENT_STATUS,a.BankRemark=b.Remarks FROM [payout].[dbo].[Annity_File] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankAccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.annuity_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");

	
		jdbcTemplate.update( "update [payout].[dbo].[Annity_File] set remark = 'ONE RS NOT DONE' where OneRsAccNo is null and bankAccNo is not null");

		
		//==========================================================================================================================
		
		
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custfullname= replace(custfullname,' ', '') , oneRsName = replace(oneRsName,' ', '') where custfullname is NOT NULL and oneRsName is NOT NULL ");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL ");
	  
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set oneRsName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(oneRsName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where oneRsName is NOT NULL ");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set oneRsName = SUBSTRING(oneRsName,4,LEN(oneRsName)-1) where (oneRsName like 'mrs%') and oneRsName is NOT NULL");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set oneRsName = SUBSTRING(oneRsName ,3,LEN(oneRsName )-1) where (oneRsName  like 'mr%' OR oneRsName  like 'ms%') and oneRsName  is NOT NULL");
		
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set oneRsName = SUBSTRING(oneRsName,5,LEN(oneRsName)-1) where (oneRsName like 'miss%') and oneRsName is NOT NULL");
		
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set custfullname = Upper(custfullname) , oneRsName = Upper(oneRsName) where custfullname is NOT NULL and oneRsName is NOT NULL");
		
		jdbcTemplate.update(
				"update Annity_File set remark = 'OK TO PROCESS', finalRemark = 'OK TO PROCESS REONE DONE', assignto = 'System Done' where custFullName = oneRsName and BankRemark = 'Transaction Success'");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark='No Mandate Found'  where  bankAccNo is null ");
		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark='Need To Be Check' ,current_Status = 'REONE DONE' where oneRsName = 'NA'");


		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark='Need To Be Check' ,current_Status = 'REONE DONE' where oneRsName != custfullname ");

		
		jdbcTemplate.update(
				"update [payout].[dbo].[Annity_File] set remark ='Partial OK' , current_Status = 'REONE PENDING'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(oneRsName,LEN(oneRsName)-5,LEN(oneRsName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(oneRsName,0,7) or SUBSTRING(oneRsName,0,LEN(oneRsName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and remark is null ");
 
//		jdbcTemplate.update(
//				"UPDATE a SET a.latest_Sampling_Date = (select max([DATA TIME]) from [spsv1].[dbo].[tbl_samplingOutput] b\r\n"
//				+ "where a.[chdrNum] COLLATE SQL_Latin1_General_CP1_CI_AS = b.[Policy No.]) FROM [payout].[dbo].[Annity_File] a");
//		
		
		jdbcTemplate.update(
				" update a set a.samplingAccountNo = b.accountNo,\r\n"
				+ " a.originalStatus = b.remarkOneRs , a.originalNameStatus = b.rs1Name , a.sampling = b.remark1 , a.samplingRemark = b.sampling \r\n"
				+ " from [payout].[dbo].[Annity_File] a , [payout].[dbo].[AnnuitySamplingConso] b\r\n"
				+ " where a.bankAccNo = b.accountNo");
		
		jdbcTemplate.update("update [payout].[dbo].[Annity_File] set remark = 'OK TO PROCESS' , finalRemark = 'OK TO PROCESS REONE DONE' where samplingAccountNo = bankAccNo and sampling = 'PROCESS'");
		
//		jdbcTemplate.update("update [payout].[dbo].[Annuity_EPM_FileExport] set Calldesc")
		
		 
//		jdbcTemplate.update(
//			    
//			    "UPDATE E " +
//			    "SET E.Calldesc = C.Calldesc, " +
//			    "E.RecvdDateDateFormat = C.RecvdDateDateFormat " +
//			    "FROM [payout].[dbo].Annuity_CallDetails_Temp E " +
//			    "INNER JOIN [payout].[dbo].[Annuity_EPM_FileExport] C " +
//			    "ON LTRIM(RTRIM(E.Policyno)) = LTRIM(RTRIM(C.CHDRNUM))"
				
				jdbcTemplate.update("update a set a.Calldesc=b.Calldesc,a.RecvdDateDateFormat=b.RecvdDateDateFormat from [payout].[dbo].[Annuity_EPM_FileExport] a,[payout].[dbo].[Annuity_CallDetails_Temp] b where a.CHDRNUM=b.Policyno ");
			    
	
		return annuityRepo.exeQuery();
	}

	@Override
	public List<Export_AnnuityFile> annuityFile(String startdate, String enddate) {
		return annuityRepo.annuityFile(startdate, enddate);
	}
	
	@Override
	public List annuityEPMFile(String startdate, String enddate) {
	    return annuityRepo.annuityEPMFile(startdate, enddate);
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
	
	public int uplAnnuityCallDetails() {

		int flag = 0;

		// File directory = new File("C:\\AnnuityAutomation\\");

		File directory = new File("//192.168.6.211/upload/Annuity/");

		String[] n = directory.list();

		File file = null;

		for (String string : n) {

			if (string.contains("Annuity_CallDetails")) {

				file = new File(directory, string);

				if (file.exists()) {

					try {

						boolean f = annuityRepo.uploadAnnuityCallDetails(string);

						if (f == true) {

							flag = 1;
						}

					}

					catch (Exception e) {

						flag = 0;

						e.printStackTrace();
					}
				}
			}
		}

		return flag;
	}	
	
	
	public int upldischeq() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/AnnuityAutomation/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("CHQ NAME CHKEICNG Status")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = annuityRepo.uploadDisbursalSpool(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}

}
