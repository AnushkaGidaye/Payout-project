package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.repo.BaseFileT_180Repo;

@Service
public class BaseFileT_180ServiceImpl implements BaseFileT_180Service {

	@Autowired
	BaseFileT_180Repo companyinitiatedrepo;

	@Autowired
	private JdbcTemplate jdbctemplate;

	@Override
	public boolean exequerypayout(String DateT01) {

		String T_180Flag = jdbctemplate
				.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-180'", String.class);
		String T_04Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-04'",
				String.class);
		String T_01Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-01'",
				String.class);

		if (T_180Flag.equals("N")) {

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set [maturitydate] =
			// FORMAT(cast([maturitydate] as date),'dd-MM-yyyy') where appno is NULL");

			jdbctemplate.update(
					"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname  from [payout].[dbo].[payoutfile] a,[payout].[dbo].[basic_d] b where a.contractno=b.contractno");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update a set a.calldesc = b.calldesc,a.recvd = b.recvdate  from [payout].[dbo].[payoutfile] a,[payout].[dbo].[emp] b where a.contractno=b.policyno and b.flag='Y'");

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set [epmac] = (select
			// case when CHARINDEX('Account NO:',calldesc)> 0 then
			// REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA'
			// end from [payout].[dbo].[payoutfile] acc where payoutfile.contractno =
			// acc.contractno)");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[payoutfile] SET [epmac] = (SELECT TOP 1 CASE WHEN CHARINDEX('Account NO:', calldesc) > 0 THEN REVERSE(LEFT(REVERSE(calldesc), CHARINDEX(':', REVERSE(calldesc)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[payoutfile] acc WHERE payoutfile.contractno = acc.contractno)");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			//=============================Query created 18.12.2023===========================================
			//jdbctemplate.update("update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.bankaccno=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus,a.nmcode=b.bankacc from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and b.flag='Y'");
						
			jdbctemplate.update("update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.bankaccno=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and b.flag='Y'");
			
			//===================================================================================================
			jdbctemplate.update(
					"update a set a.mandaterefno = b.mandateref from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.mandaterefno is null");
			jdbctemplate.update(
					"update a set a.effectivedate = b.effdate from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.effectivedate is null");
			jdbctemplate.update(
					"update a set a.bankacc = b.bankkey from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.bankacc is null");
			jdbctemplate.update(
					"update a set a.bankaccno = b.modify_banckAccNo from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.bankaccno is null");
			jdbctemplate.update(
					"update a set a.mandatestatus = b.mandatestatus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.mandatestatus is null");
			// jdbctemplate.update("update [payout].[dbo].payoutfile set effectivedate =
			// FORMAT(cast(effectivedate as date),'dd-MM-yyyy')");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'True' where epmac=bankaccno");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'False' where epmac!=bankaccno");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark] = 'Epm Acc' where truefasle = 'True'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark]='No Mandate',remark='No Mandate' where bankaccno is null");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark] = 'Mandate Acc' where [accno remark] is null");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			//---------------------------27.12.2023------------------------------------
			//jdbctemplate.update("update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where a.[bankaccno]=b.accountno and a.[accno remark] != 'No Mandate'");
			jdbctemplate.update("update a set a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where a.[bankaccno]=b.accountno and a.[accno remark] != 'No Mandate'");
			
			//------------------------------end---------------------------------------
			
			jdbctemplate.update(
					"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code and a.[accno remark] != 'No Mandate'");
			
			//--------------------------------------------------Query Created 18.12.2023------------------------------
			
			//jdbctemplate.update("update a set a.nmcode = b.NM_Code from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode=b.ifscCode and a.[accno remark] != 'No Mandate' and b.NM_Code like '%nm%'");
			
			//--------------------------------------------------------------------------------------------------------------------------
			
			jdbctemplate.update(
					"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[payoutfile] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code] and a.[accno remark] != 'No Mandate'");
			
			//========================================Query Added 18.12.2023==============================
			//jdbctemplate.update("update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and [accno remark]!='No Mandate'");
			jdbctemplate.update("update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and [accno remark]!='No Mandate'");
			
			//============================================================================================
			
			//============================================Query Added 18.12.2023=====================================
			jdbctemplate.update("update a set a.nmcode=b.nmCode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[tbl_nm] b where a.ifsccode=b.ifsc");
			//===================================================================================================
			
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set ifsccode = newifsc  where newifsc is not null and [accno remark] != 'No Mandate'");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR1] b where a.contractno=b.contractno");
			jdbctemplate.update(
					"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR4] b where a.contractno=b.chdrnum");
			jdbctemplate.update(
					"update a set a.trusteename = b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR5] b where a.trusteeclientid=b.clientnumber");
			jdbctemplate.update(
					"update a set a.assigneeid = b.clntnum from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR2] b where a.contractno=b.contractno");
			jdbctemplate.update(
					"update a set a.assigneename = b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR3] b where a.assigneeid=b.clientnumber");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] SET custname = custfullname , onersname = rs1name where custname is NULL and onersname is NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = LOWER(custname) , onersname = LOWER(onersname) where custname is NOT NULL and onersname is NOT NULL");
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where onersname is NULL");

			//=============================query added 30.11.2023===================================
			//jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO");
			
			//jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO");
			
			jdbctemplate.update("UPDATE a SET a.SheetUplDate = (select max(upldate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[payoutfile] a");
			
			jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate");

			//==============================Query added 06.12.2023=============================
			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',flag='D',remark='Wrong Mode' where reqntype in ('1','9','A')");
			//==============================End================================
			//=================================Query added 06.12.2023=======================
			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where sheet_BeneName is null and remark is null");
			
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where sheet_BeneName is null and remark is null and  [accno remark]!='No Mandate'");
			
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where onersifsc!=ifsccode and ifsccode not like 'ICIC%' and remark is null and  [accno remark]!='No Mandate'");
			
			//=============================End=================================

			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custname is NOT NULL");
			
			//====================================Query added 16.12.2023=======================
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''),'(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') ,'-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', ''),' ','') where custname is NOT NULL");
			//=============================================================================
			
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname= replace(custname,' ', '') , onersname= replace(onersname,' ', '') where custname is NOT NULL and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', ''),' ','') where onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL");
			// =============================New query added(29.11.2023)===========================================
			jdbctemplate.update("update payoutfile set rs1name=sheet_BeneName where rs1name is null");
			//---------------------------------------------------------------------------------------------------
			//jdbctemplate.update("UPDATE a SET a.finalRemark = 'OK TO PROCESS ONE RS', a.remark = 'Ok To Process', a.[current_Status] = 'REONE DONE', a.flag = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND a.custname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name and a.remark is null;");
			
			//------------------------------------Query added 18.12.2023------------------------------
			jdbctemplate.update("UPDATE a SET a.finalRemark = 'OK TO PROCESS ONE RS', a.remark = 'Ok To Process',a.[current_Status] = 'REONE DONE', a.flag = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND a.custname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name  and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate and a.remark is null");
			//------------------------------------------------------------------------------------------
			
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' where sheet_BeneName='NA' and remark is null");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(sheet_BeneName,LEN(sheet_BeneName)-5,LEN(sheet_BeneName)) or SUBSTRING(custname,0,7) = SUBSTRING(sheet_BeneName,0,7) or SUBSTRING(sheet_BeneName,0,LEN(sheet_BeneName)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is null");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check', [current_Status] = 'REONE PENDING' where custname != sheet_BeneName and remark is null");

//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Ok To Process' , [current_Status] = 'REONE DONE'  , finalRemark = 'OK TO PROCESS ONE RS' , flag='N' , assignto = 'System Done' where custname = onersname");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where onersname = 'NA'");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING'  WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or SUBSTRING(onersname,0,LEN(onersname)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where remark is NULL and [accno remark] != 'No Mandate'");

			// ----------------------------------------end-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set clientnumber = trusteeclientid where trusteeclientid is not null and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custfullname = trusteename where trusteename is not null and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set deathdate='-' where deathdate='99999999' and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].payoutfile set len_AccNo = LEN(bankaccno) where len_AccNo is NULL and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].payoutfile set len_IfscCode = LEN(ifsccode) where len_IfscCode is NULL and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='IFSC Code is Wrong',flag='D',remark='Discrepancy',finalRemark=null where len_IfscCode <> '11' and [accno remark] != 'No Mandate'");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Wrong Ifsc Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode != onersifsc and [accno remark] != 'No Mandate'");
			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Wrong Ifsc Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode != onersifsc and ifsccode not like 'ICIC%' and [accno remark] != 'No Mandate'");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Wrong Ifsc Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode != onersifsc and ifsccode not like 'ICIC%' and onersaccno!=bankaccno and [accno remark] != 'No Mandate'");
			
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Account Number Less Than Five Digit',flag='D',remark='Discrepancy',finalRemark=null where len_AccNo <= '5' and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='IFSC Code is NUll',flag='D',remark='Discrepancy',finalRemark=null where ifsccode is null and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid Account Number',flag='D',remark='Discrepancy',finalRemark=null where ifsccode like 'ICIC%' and len_AccNo <> '12' and  [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid Ifsc Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode like 'PMC%' and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update a set a.current_Status = 'DISCREPANCY POOL',a.discripancyreason='Wrong Mode',a.flag='D',remark='Discrepancy',finalRemark=null from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.reqntype in ('1','8','A','9') and [accno remark] != 'No Mandate'");
			
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRE' where reqntype='F' and ifsccode like '%ICIC%'");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRO' where reqntype='5' and ifsccode like '%ICIC%'");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRE' where reqntype='G' and ifsccode not like '%ICIC%'");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRO' where reqntype='B' and ifsccode not like '%ICIC%'");


			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRE',reqntype='F' where ifsccode like '%ICIC%' and reqntype is null");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRO',reqntype='5' where ifsccode like '%ICIC%' and reqntype is null");
			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRE',reqntype='G' where ifsccode not like '%ICIC%' and reqntype is null");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRO',reqntype='B' where ifsccode not like '%ICIC%' and reqntype is null");

		} else if (T_04Flag.equals("N")) {

			System.out.println("flag-----n");

//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set maturitydate = FORMAT(cast(maturitydate as date),'dd-MM-yyyy') where type is null");

			jdbctemplate.update("");

			jdbctemplate.update(
					"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[basic_d] b where a.contractno=b.contractno");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update a set a.calldesc = b.calldesc,a.recvd = b.recvdate  from [payout].[dbo].[payoutfile] a,[payout].[dbo].[emp] b where b.flag='Y' and a.contractno=b.policyno");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [epmac] = (select case when CHARINDEX('Account NO:',calldesc)> 0 then REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA' end from [payout].[dbo].[payoutfile] acc  where payoutfile.contractno = acc.contractno)");

			jdbctemplate.update(
					"UPDATE pf SET pf.[epmac] = CASE WHEN CHARINDEX('Account NO:', acc.calldesc) > 0 THEN REVERSE(LEFT(REVERSE(acc.calldesc), CHARINDEX(':', REVERSE(acc.calldesc)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[payoutfile] pf INNER JOIN [payout].[dbo].[payoutfile] acc ON pf.contractno = acc.contractno WHERE pf.epmac IS NULL");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			//
			// jdbctemplate.update("update a set a.T04_Remarks='Ok To Process' , T04_flag =
			// 'N' , T04_assignto='System Done' , [current_Status] = 'REONE DONE' ,
			// T04_finalRemarks='OK TO PROCESS ONE RS' FROM [payout].[dbo].[payoutfile]
			// a,[payout].[dbo].[payoutfile] b where a.epmac = b.bankaccno and a.epmac =
			// a.bankaccno and a.bankaccno = b.bankaccno and a.T04_Flag='Y'");
			//
			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			// jdbctemplate.update("update a set
			// a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.bankaccno=b.bankaccno,a.mandatestatus=b.mandatestatus
			// from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b
			// where a.contractno=b.contractno");

			jdbctemplate.update(
					"update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.T04_AccNo=b.bankaccno,a.mandatestatus=b.mandatestatus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and b.flag='Y'");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_AccNo = replace(T04_AccNo,' ', '') where T04_AccNo is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_AccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([T04_AccNo], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T04_AccNo is NOT NULL");

			jdbctemplate.update(
					"update payoutfile set T04_Remarks='Ok To Process' , T04_flag = 'N' , T04_assignto='System Done' , [current_Status] = 'REONE DONE' ,T04_finalRemarks='OK TO PROCESS ONE RS' where bankaccno=T04_AccNo and (finalRemark='Ok To Process' or finalRemark='OK TO PROCESS ONE RS') and maturitydate='"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update a set a.mandaterefno = b.mandateref from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum");
//			jdbctemplate.update(
//					"update a set a.effectivedate = b.effdate from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum");
//			jdbctemplate.update(
//					"update a set a.bankacc = b.bankkey from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum");
//			jdbctemplate.update(
//					"update a set a.bankaccno = b.bankacckey from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum");
//			jdbctemplate.update(
//					"update a set a.mandatestatus = b.mandatestatus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum");

			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'True' where epmac=T04_AccNo");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'False' where epmac!=T04_AccNo");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark] = 'Epm Acc' where truefasle = 'True'");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where a.T04_AccNo=b.accountno");
			jdbctemplate.update(
					"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code");
			jdbctemplate.update(
					"update a set a.nmcode = b.NM_Code from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode=b.ifscCode");
			jdbctemplate.update(
					"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[payoutfile] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code]");
			jdbctemplate.update(
					"update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc]");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set ifsccode = newifsc  where newifsc is not null");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR1] b where a.contractno=b.contractno");
			jdbctemplate.update(
					"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR4] b where a.contractno=b.chdrnum");
			jdbctemplate.update(
					"update a set a.trusteename = b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR5] b where a.trusteeclientid=b.clientnumber");
			jdbctemplate.update(
					"update a set a.assigneeid = b.clntnum from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR2] b where a.contractno=b.contractno");
			jdbctemplate.update(
					"update a set a.assigneename = b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR3] b where a.assigneeid=b.clientnumber");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] SET custname = custfullname , onersname = rs1name where custname is NULL and onersname is NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = LOWER(custname) , onersname = LOWER(onersname) where custname is NOT NULL and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname= replace(custname,' ', '') , onersname= replace(onersname,' ', '') where custname is NOT NULL and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_Remarks = 'One Rs Not Found' where onersname is NULL and maturitydate = '"
							+ DateT01 + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Ok To Process' , [current_Status] = 'REONE DONE'  , T04_finalRemarks = 'OK TO PROCESS ONE RS' , T04_Flag='N' , T04_assignto = 'System Done' where custname = onersname and T04_Remarks is null and maturitydate='"
							+ DateT01 + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' ,T04_Flag='Y' where onersname = 'NA' and T04_Remarks is null and maturitydate='"
							+ DateT01 + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING',T04_Flag='Y'  WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or SUBSTRING(onersname,0,LEN(onersname)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL and T04_Remarks is null and maturitydate='"
							+ DateT01 + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING',T04_Flag = 'Y' where T04_Remarks is NULL and maturitydate='"
							+ DateT01 + "'");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set clientnumber = trusteeclientid where trusteeclientid is not null");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custfullname = trusteename where trusteename is not null");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set deathdate='-' where deathdate='99999999'");

			jdbctemplate.update(
					"update payoutfile set T04_Remarks='No Mandate Found' where T04_Remarks='One Rs Not Found' and T04_AccNo is null and ifsccode is null");

			jdbctemplate.update(
					"update payoutfile set T04_Remarks='No Mandate Found' where mandaterefno is null and (T04_Remarks='Partial OK' or T04_Remarks='Need To Be Check')");

			jdbctemplate.update(
					"UPDATE payoutfile SET T04_Remarks='No Mandate Found' where T04_Remarks='Ok To Process' and (T04_AccNo IS NULL OR T04_AccNo='')");

			jdbctemplate
					.update("UPDATE payoutfile SET reqntype='5'  where ifsccode like '%ICIC%' and LEN(T04_AccNo)='12'");
			jdbctemplate.update(
					"UPDATE payoutfile SET reqntype='B'  where ifsccode  like '%ICIC%' and LEN(T04_AccNo)>'12'");
			jdbctemplate.update("UPDATE payoutfile SET reqntype='B'  where ifsccode not like '%ICIC%'");

//			jdbctemplate
//					.update("update [payout].[dbo].payoutfile set len_AccNo = LEN(bankaccno) where len_AccNo is NULL");
//			jdbctemplate.update(
//					"update [payout].[dbo].payoutfile set len_IfscCode = LEN(ifsccode) where len_IfscCode is NULL");
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='IFSC Code is Wrong',T04_Flag='D' where len_IfscCode <> '11'");
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Account Number Less Than Five Digit',T04_Flag='D' where len_AccNo <= '5'");
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='IFSC Code is NUll',T04_Flag='D' where ifsccode is null");
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid Account Number',T04_Flag='D' where ifsccode like 'ICIC%' and len_AccNo <> '12'");
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid Ifsc Code',T04_Flag='D' where ifsccode like 'PMC%'");

		} else if (T_01Flag.equals("N")) {
			// jdbctemplate.update("update [payout].[dbo].[emp] set Dateflag='Y' where
			// TRY_CONVERT(DATETIME2, recvdate, 121) >= DATEADD(MONTH, -3, GETDATE())");
			// jdbctemplate.update("update a set T01_Remarks='Data Entry' from
			// [payout].[dbo].[payoutfile] a,[payout].[dbo].[emp] b where
			// a.contractno=b.policyno and b.flag='Y'");
			System.out.println("Dateflag");
			jdbctemplate.update("update [payout].[dbo].[emp] set conDate=recvdate where recvdate is not null");
			jdbctemplate.update(
					"update [payout].[dbo].[emp] set conDate= REPLACE(conDate, '/', '-') where  recvdate is not null");
			jdbctemplate.update(
					"update  [payout].[dbo].[emp] set ThreeMonthsAgoDate=CONVERT(NVARCHAR(10), DATEADD(MONTH, -3, GETDATE()), 105) where  recvdate is not null");
			jdbctemplate.update(
					"update [payout].[dbo].[emp] set Dateflag='Y' where   CONVERT(date,conDate,105)>=CONVERT(date,ThreeMonthsAgoDate,105)");

			jdbctemplate.update(
					"update a set a.T01_Flag='Y' from [payout].[dbo].[payoutfile] a,[payout].[dbo].[emp] b WHERE a.contractno=b.policyno and b.Dateflag='Y'");

			jdbctemplate.update(
					"update a set a.calldesc = b.calldesc,a.recvd = b.recvdate  from [payout].[dbo].[payoutfile] a,[payout].[dbo].[emp] b where b.flag='Y' and a.contractno=b.policyno");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [epmac] = (select case when CHARINDEX('Account NO:',calldesc)> 0 then REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA' end from [payout].[dbo].[payoutfile] acc  where payoutfile.contractno = acc.contractno)");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'True' where epmac=bankaccno");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'False' where epmac!=bankaccno");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark] = 'Epm Acc' where truefasle = 'True'");
			//////////////////////////////////////////////////////////////////////////////////////////
			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where a.[bankaccno]=b.accountno");
			jdbctemplate.update(
					"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code");
			jdbctemplate.update(
					"update a set a.nmcode = b.NM_Code from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode=b.ifscCode");
			jdbctemplate.update(
					"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[payoutfile] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code]");
			jdbctemplate.update(
					"update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc]");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set ifsccode = newifsc  where newifsc is not null");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] SET custname = custfullname , onersname = rs1name where custname is NULL and onersname is NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = LOWER(custname) , onersname = LOWER(onersname) where custname is NOT NULL and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname= replace(custname,' ', '') , onersname= replace(onersname,' ', '') where custname is NOT NULL and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set [T01_Remarks] = 'Ok To Process' , [current_Status] = 'REONE DONE' , [T01_finalRemarks] = 'OK TO PROCESS ONE RS' , T01_Flag='N' , [T01_assignto] = 'System Done' where custname = onersname and maturitydate = '"+ DateT01 + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [T01_Remarks] = 'Ok To Process' , [current_Status] = 'REONE DONE' , [T01_finalRemarks] = 'OK TO PROCESS ONE RS' , [T01_assignto] = 'System Done' where custname = onersname and maturitydate = '"
							+ DateT01 + "'");
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set T01_Remarks =
			// 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' where
			// onersname = 'NA' and maturitydate ='"+ DateT01 + "'");
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set T01_Remarks
			// ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' WHERE
			// (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) =
			// SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or
			// SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or
			// SUBSTRING(onersname,0,LEN(onersname)/2) =
			// SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL and maturitydate =
			// '"+ DateT01 + "'");
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set T01_Remarks =
			// 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' where
			// T04_Remarks is NULL and maturitydate = '"+ DateT01 + "'");

		}

		return companyinitiatedrepo.exequerypayout();
	}

	@Override
	public boolean exequeryemp() {
		return companyinitiatedrepo.exequeryemp();
	}

	@Override
	public boolean onerscanso() {
		return companyinitiatedrepo.onerscanso();
	}

	@Override
	public boolean exepayoutfile() {
		return companyinitiatedrepo.exepayoutfile();
	}

	@Override
	public boolean exepayinfile() {
		return companyinitiatedrepo.exepayinfile();
	}

	@Override
	public List<String> discripancytag() {
		return companyinitiatedrepo.discripancytag();
	}

	@Override
	public boolean insertpartialok(BaseFile coinitiated, String policyno) {
		return companyinitiatedrepo.insertpartialok(coinitiated, policyno);
	}

	@Override
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {
		return companyinitiatedrepo.insertneedtobecheck(coinitiated, policyno);
	}

	@Override
	public boolean exeQueryEmpT_04() {
		return companyinitiatedrepo.exeQueryEmpT_04();
	}

	@Override
	public boolean exeQueryEmpT_01() {
		return companyinitiatedrepo.exeQueryEmpT_01();
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		return companyinitiatedrepo.getLatestCountPartial(empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {
		return companyinitiatedrepo.getappDetailsPartial(empId);
	}

	@Override
	public int updateUserPartial(String empId) {
		return companyinitiatedrepo.updateUserPartial(empId);
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {
		return companyinitiatedrepo.getLatestCountNtbc(empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {
		return companyinitiatedrepo.getappDetailsNtbc(empId);
	}

	@Override
	public int updateUserNtbc(String empId) {
		return companyinitiatedrepo.updateUserNtbc(empId);
	}

	@Override
	public BaseFile searchpolicyPartialOk(String policyData) {
		return companyinitiatedrepo.searchpolicyPartialOk(policyData);
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {
		return companyinitiatedrepo.searchpolicyNeedToBeCheck(policyData);
	}

	@Override
	public List<BaseFileStatus> baseFileStatus() {
		return companyinitiatedrepo.baseFileStatus();
	}

	@Override
	public List<BaseFileStatus> countOfT180() {
		return companyinitiatedrepo.countOfT180();
	}

	@Override
	public int getLatestCountDiscrepancy(String userName, String currentdate) {
		return companyinitiatedrepo.getLatestCountDiscrepancy(userName, currentdate);
	}

	@Override
	public BaseFile getappDetailsDiscrepancy(String empId) {
		return companyinitiatedrepo.getappDetailsDiscrepancy(empId);
	}

	@Override
	public int updateUserDiscrepancy(String empId) {
		return companyinitiatedrepo.updateUserDiscrepancy(empId);
	}

	@Override
	public boolean insertdiscrepancyCase(BaseFile coinitiated, String policyno) {
		return companyinitiatedrepo.insertdiscrepancyCase(coinitiated, policyno);
	}

	@Override
	public boolean exeOneRsUploadQuery() {

		jdbctemplate.update(
				"update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where a.[bankaccno]=b.accountno and a.[accno remark] != 'No Mandate' and a.remark='One Rs Not Found'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] SET onersname = rs1name where remark = 'One Rs Not Found' and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set onersname = LOWER(onersname) where remark = 'One Rs Not Found' and [accno remark] != 'No Mandate'");
		jdbctemplate
				.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where onersname is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where onersname is NOT NULL and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set remark = 'Ok To Process' , [current_Status] = 'REONE DONE'  , finalRemark = 'OK TO PROCESS ONE RS' , flag='N' ,assignto = 'System Done' where remark = 'One Rs Not Found' and custname = onersname and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where remark = 'One Rs Not Found' and [accno remark] != 'No Mandate' and onersname = 'NA'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING'  WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or SUBSTRING(onersname,0,LEN(onersname)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark = 'One Rs Not Found' and [accno remark] != 'No Mandate'");
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where remark is NULL and [accno remark] != 'No Mandate'");

		return false;
	}

	@Override
	public BaseFile searchPolicyDiscrepancy(String policyData) {
		return companyinitiatedrepo.searchPolicyDiscrepancy(policyData);
	}

}
