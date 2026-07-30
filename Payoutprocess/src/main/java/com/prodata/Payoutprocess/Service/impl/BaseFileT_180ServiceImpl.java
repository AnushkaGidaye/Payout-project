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

		String T_180Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Basic D'",
				String.class);
		String T_04Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-04'",
				String.class);
		String T_30Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-30'",
				String.class);
		String T_01Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-01'",
				String.class);
		String T_90Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-90'",
				String.class);

		if (T_180Flag.equals("N")) {

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set [maturitydate] =
			// FORMAT(cast([maturitydate] as date),'dd-MM-yyyy') where appno is NULL");

			jdbctemplate.update(
					"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname  from [payout].[dbo].[payoutfile] a,[payout].[dbo].[basic_d] b where a.contractno=b.contractno");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
			// -------------add call id in query on 22-10-2024 ------------------
			jdbctemplate.update("update a set a.callid =b.callid , a.calldesc = b.calldesc,a.recvd = b.recvdate  \r\n"
					+ "from [payout].[dbo].[payoutfile] a,[payout].[dbo].[emp] b \r\n"
					+ " where a.contractno=b.policyno and b.flag='Y'");
			// ---------------------------------------------------------------------

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set [epmac] = (select
			// case when CHARINDEX('Account NO:',calldesc)> 0 then
			// REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA'
			// end from [payout].[dbo].[payoutfile] acc where payoutfile.contractno =
			// acc.contractno)");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[payoutfile] SET [epmac] = (SELECT TOP 1 CASE WHEN CHARINDEX('Account NO:', calldesc) > 0 THEN REVERSE(LEFT(REVERSE(calldesc), CHARINDEX(':', REVERSE(calldesc)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[payoutfile] acc WHERE payoutfile.contractno = acc.contractno)");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			// =============================Query created
			// 18.12.2023===========================================
			// jdbctemplate.update("update a set
			// a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.bankaccno=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus,a.nmcode=b.bankacc
			// from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b
			// where a.contractno=b.contractno and b.flag='Y'");

			jdbctemplate.update(
					"update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.bankaccno=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and b.flag='Y'");

			// ===================================================================================================
			jdbctemplate.update(
					"update a set a.mandaterefno = b.mandateref from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.mandaterefno is null");
			jdbctemplate.update(
					"update a set a.effectivedate = b.effdate from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.effectivedate is null");

//			jdbctemplate.update("UPDATE a\r\n"
//					+ "SET a.effectivedate = b.max_effdate\r\n"
//					+ "FROM [payout].[dbo].[payoutfile] a\r\n"
//					+ "JOIN (\r\n"
//					+ "    SELECT \r\n"
//					+ "        chdrnum, \r\n"
//					+ "        MAX(CONVERT(DATE, effdate, 112)) AS max_effdate\r\n"
//					+ "    FROM [payout].[dbo].[payinpayoutdetailsR2]\r\n"
//					+ "    GROUP BY chdrnum\r\n"
//					+ ") b ON a.contractno = b.chdrnum\r\n"
//					+ "WHERE a.effectivedate IS NULL");
			jdbctemplate.update(
					"update a set a.bankacc = b.bankkey from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.bankacc is null");
			jdbctemplate.update(
					"update a set a.bankaccno = b.modify_banckAccNo from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.bankaccno is null");
			jdbctemplate.update(
					"update a set a.mandatestatus = b.mandatestatus from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b where a.contractno=b.chdrnum and a.mandatestatus is null");

			// ----------------------query added fr ifsc from payin-payoutdetailsR2 on
			// 22-10-2024------------------
			jdbctemplate.update("update a set a.ifsccode = b.ifsc\r\n"
					+ " from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR2] b \r\n"
					+ " where a.contractno=b.chdrnum and a.ifsccode is null");

			// ---------------------------------------------------------------------------------------------

			// jdbctemplate.update("update [payout].[dbo].payoutfile set effectivedate =
			// FORMAT(cast(effectivedate as date),'dd-MM-yyyy')");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'True' where epmac=bankaccno");
			jdbctemplate.update("update [payout].[dbo].[payoutfile] set truefasle = 'False' where epmac!=bankaccno");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark] = 'Epm Acc' where truefasle = 'True'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark]='No Mandate',remark='No Mandate' where (bankaccno is null or bankaccno='')");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set [accno remark] = 'Mandate Acc' where [accno remark] is null");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			// ---------------------------27.12.2023------------------------------------
			// jdbctemplate.update("update a set
			// a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno
			// from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where
			// a.[bankaccno]=b.accountno and a.[accno remark] != 'No Mandate'");
			// jdbctemplate.update("update a set
			// a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno
			// from [payout].[dbo].[payoutfile] a,[payout].[dbo].[onersconso] b where
			// a.[bankaccno]=b.accountno and a.[accno remark] != 'No Mandate'");

			// ------------------------------end---------------------------------------

			///// ================================NM Code List file Start on
			///// 22-10-2024========================================

			// jdbctemplate.update(
			// "update a set a.ifsccode = b.ifscCode from [payout].[dbo].[payoutfile]
			// a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code and a.[accno
			// remark] != 'No Mandate'");

			jdbctemplate.update("UPDATE a\r\n" + "SET \r\n" + "    a.ifsccode = b.ifscCode,\r\n"
					+ "    a.Tagging = \r\n" + "        CASE\r\n"
					+ "            WHEN a.ifsccode <> b.ifscCode THEN 'IFSC Updated as per NM Code List: Old IFSC = ' + a.ifsccode + ', New IFSC = ' + b.ifscCode\r\n"
					+ "            ELSE a.Tagging\r\n" + "        END\r\n" + "FROM \r\n"
					+ "    [payout].[dbo].[payoutfile] a\r\n" + "JOIN \r\n" + "    [payout].[dbo].[NM_Code_List] b\r\n"
					+ "ON \r\n" + "    a.bankacc = b.NM_Code\r\n" + "WHERE \r\n"
					+ "    a.[accno remark] != 'No Mandate';\r\n" + "");

			///// ================================NM Code List file End
			///// ========================================

			// --------------------------------------------------Query Created
			// 18.12.2023------------------------------

			// jdbctemplate.update("update a set a.nmcode = b.NM_Code from
			// [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where
			// a.ifsccode=b.ifscCode and a.[accno remark] != 'No Mandate' and b.NM_Code like
			// '%nm%'");

			// --------------------------------------------------------------------------------------------------------------------------

			///// ================================Bank Credential List file on
			///// 22-10-2024========================================
			jdbctemplate.update(
					"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[payoutfile] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code] and a.[accno remark] != 'No Mandate'");

			jdbctemplate.update("UPDATE a\r\n" + "SET \r\n" + "    a.ifsccode = b.[Ifsc Code],\r\n"
					+ "    a.bankname = b.[Bank Name],\r\n" + "    a.branchname = b.[branch name],\r\n"
					+ "    a.micrcode = b.[Micr Code],\r\n" + "    a.Tagging = \r\n" + "        CASE\r\n"
					+ "            WHEN a.ifsccode <> b.[Ifsc Code] \r\n"
					+ "                 OR a.bankname <> b.[Bank Name]\r\n"
					+ "                 OR a.branchname <> b.[branch name]\r\n"
					+ "                 OR a.micrcode <> b.[Micr Code]\r\n"
					+ "            THEN 'IFSC updated: Old IFSC = ' + a.ifsccode + \r\n"
					+ "                 ', New IFSC = ' + b.[Ifsc Code] +\r\n"
					+ "                 ', Old Bank Name = ' + a.bankname + \r\n"
					+ "                 ', New Bank Name = ' + b.[Bank Name] +\r\n"
					+ "                 ', Old Branch Name = ' + a.branchname + \r\n"
					+ "                 ', New Branch Name = ' + b.[branch name] +\r\n"
					+ "                 ', Old MICR Code = ' + a.micrcode + \r\n"
					+ "                 ', New MICR Code = ' + b.[Micr Code]\r\n" + "            ELSE a.Tagging\r\n"
					+ "        END\r\n" + "FROM \r\n" + "    [payout].[dbo].[payoutfile] a\r\n" + "JOIN \r\n"
					+ "    [payout].[dbo].[BankCredentials] b\r\n" + "ON \r\n" + "    a.bankacc = b.[Nm Code]\r\n"
					+ "WHERE \r\n" + "    a.[accno remark] != 'No Mandate'\r\n" + "");

			///// ================================Bank Credential List file End
			///// ========================================

			// ========================================Query Added
			// 18.12.2023==============================
			// jdbctemplate.update("update a set a.newifsc =
			// b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname
			// from [payout].[dbo].[payoutfile] a,[payout].[dbo].[mergeifsc_nm_bankname] b
			// where a.ifsccode=b.[oldifsc] and [accno remark]!='No Mandate'");

			// ==============================query is added for Merger List Start on
			// 22-10-2024============================================//////////////////////////
			// jdbctemplate.update(" update a set a.newifsc =
			// b.newifsc,a.mergeifsc=b.newifsc,a.bankname=b.bankname,a.branchname=b.branchname,a.discripancyreason
			// = 'System_Modified' from [payout].[dbo].[payoutfile]
			// a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and
			// [accno remark]!='No Mandate'");

//			jdbctemplate.update("UPDATE a\r\n"
//					+ "SET \r\n"
//					+ "    a.newifsc = b.newifsc,\r\n"
//					+ "    a.mergeifsc = b.newifsc,\r\n"
//					+ "    a.bankname = b.bankname,\r\n"
//					+ "    a.branchname = b.branchname,\r\n"
//					+ "    a.discripancyreason = 'System_Modified',\r\n"
//					+ "    a.Tagging = \r\n"
//					+ "        CASE\r\n"
//					+ "            WHEN a.mergeifsc <> b.newifsc \r\n"
//					+ "                 OR a.bankname <> b.bankname\r\n"
//					+ "                 OR a.branchname <> b.branchname\r\n"
//					+ "            THEN 'Updated Details As Per Merger List: Old Merge IFSC = ' + a.mergeifsc + \r\n"
//					+ "                 ', New Merge IFSC = ' + b.newifsc +\r\n"
//					+ "                 ', Old Bank Name = ' + a.bankname + \r\n"
//					+ "                 ', New Bank Name = ' + b.bankname +\r\n"
//					+ "                 ', Old Branch Name = ' + a.branchname + \r\n"
//					+ "                 ', New Branch Name = ' + b.branchname\r\n"
//					+ "            ELSE a.Tagging\r\n"
//					+ "        END\r\n"
//					+ "FROM \r\n"
//					+ "    [payout].[dbo].[payoutfile] a\r\n"
//					+ "JOIN \r\n"
//					+ "    [payout].[dbo].[mergeifsc_nm_bankname] b \r\n"
//					+ "ON \r\n"
//					+ "    a.ifsccode = b.[oldifsc]\r\n"
//					+ "WHERE \r\n"
//					+ "    a.[accno remark] != 'No Mandate';\r\n"
//					+ "");

			jdbctemplate.update("UPDATE a\r\n" + "SET \r\n" + "    a.newifsc = b.newifsc,\r\n"
					+ "    a.mergeifsc = b.newifsc,\r\n" + "    a.bankname = b.bankname,\r\n"
					+ "    a.branchname = b.branchname,\r\n" + "    a.Tagging = \r\n" + "        CASE\r\n"
					+ "            WHEN a.mergeifsc <> b.newifsc \r\n"
					+ "                 OR a.bankname <> b.bankname\r\n"
					+ "                 OR a.branchname <> b.branchname\r\n"
					+ "            THEN 'Updated Details As Per Merger List: Old Merge IFSC = ' + a.mergeifsc + \r\n"
					+ "                 ', New Merge IFSC = ' + b.newifsc +\r\n"
					+ "                 ', Old Bank Name = ' + a.bankname + \r\n"
					+ "                 ', New Bank Name = ' + b.bankname +\r\n"
					+ "                 ', Old Branch Name = ' + a.branchname + \r\n"
					+ "                 ', New Branch Name = ' + b.branchname\r\n" + "            ELSE a.Tagging\r\n"
					+ "        END\r\n" + "FROM \r\n" + "    [payout].[dbo].[payoutfile] a\r\n" + "JOIN \r\n"
					+ "    [payout].[dbo].[mergeifsc_nm_bankname] b \r\n" + "ON \r\n"
					+ "    a.ifsccode = b.[oldifsc]\r\n" + "WHERE \r\n" + "    a.[accno remark] != 'No Mandate';\r\n"
					+ "");

			/////// ============Ask NAVNEET SIR ABOUT THIS TWO QUERIES REGARDING TAGGING on
			/////// 22-10-2024=======
			// ============================================Query Added
			// 18.12.2023=====================================
			jdbctemplate.update(
					"update a set a.nmcode=b.nmCode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[tbl_nm] b where a.ifsccode=b.ifsc");
			// ===================================================================================================

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set ifsccode = newifsc  where newifsc is not null and [accno remark] != 'No Mandate'");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			/////// ============Ask NAVNEET SIR ABOUT THIS TWO QUERIES
			/////// ENDDD==============================

			// changes in GL Query for adding new column Contract status on 22-10-2024
			// Death Case changes in 22-10-2024
			jdbctemplate.update(
					"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus,a.productcode = b.productcode,a.statcode=b.statcode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR1] b where a.contractno=b.contractno");

			jdbctemplate.update(
					"update payoutfile set Contract_Status = 'Death Case' where deathdate not in ('-','99999999')");

			// Death Case changes END in 22-10-2024
			// ====================================================================

			// MWPA Case changes in 22-10-2024

//			jdbctemplate.update(
//					"update a set a.trusteeclientid = b.clntnum ,  a.Contract_Status = 'MWPA Case' from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR4] b where a.contractno=b.chdrnum");
//			
			jdbctemplate.update( // New changes 09-07-2025
					"update a set   a.Contract_Status = 'MWPA Case' from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR1] b where a.contractno=b.contractno and b.srcebus='MW'");

			// MWPA Case changes END in 22-10-2024

			// ===========================================================================
//			jdbctemplate.update( close 09-07-2025
//					"update a set a.trusteename = b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR5] b where a.trusteeclientid=b.clientnumber");

			// Assignee Case changes in 22-10-2024
			jdbctemplate.update(
					"update a set a.assigneeid = b.clntnum, a.Contract_Status = 'Assignee Case' from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR2] b where a.contractno=b.contractno");
			// Assignee Case changes End in 22-10-2024
			// ===========================================================================

			jdbctemplate.update(
					"update a set a.assigneename = b.custfullname from [payout].[dbo].[payoutfile] a,[payout].[dbo].[glregqueryR3] b where a.assigneeid=b.clientnumber");

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] SET custname = custfullname , onersname = rs1name where custname is NULL and onersname is NULL");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = LOWER(custname) , onersname = LOWER(onersname) where custname is NOT NULL and onersname is NOT NULL");
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs
			// Not Found' where onersname is NULL");

			// =============================query added
			// 30.11.2023===================================
			// jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name FROM
			// [payout].[dbo].[payoutfile] a INNER JOIN
			// [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO");

			// jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name,
			// a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks
			// FROM [payout].[dbo].[payoutfile] a INNER JOIN
			// [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO");

			jdbctemplate.update(
					"update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");

			jdbctemplate.update(
					"UPDATE a SET a.SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[payoutfile] a");

			// ====================================Change in it as per
			// 22-10-2024==========================================

			jdbctemplate.update(
					"UPDATE a SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and  a.ifsccode COLLATE SQL_Latin1_General_CP1_CI_AS = b.IFSC_CODE  and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");

			jdbctemplate.update(
					" UPDATE a SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO  and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate and a.ifsccode like 'ICIC%'");

//			jdbctemplate.update("  UPDATE a \r\n"
//					+ "  SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,\r\n"
//					+ "  a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks \r\n"
//					+ "  FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b \r\n"
//					+ "  ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO \r\n"
//					+ "  and a.onersifsc COLLATE SQL_Latin1_General_CP1_CI_AS = b.IFSC_CODE\r\n"
//					+ "  and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");

			// ====================================Change in it as per 22-10-2024 END
			// ==========================================

			// =============================================================================================================

			// ==============================Query added
			// 06.12.2023=============================
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status =
			// 'DISCREPANCY POOL',flag='D',remark='Wrong Mode' where reqntype in
			// ('1','9','A')");
			// ==============================End================================
			// =================================Query added
			// 06.12.2023=======================
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs
			// Not Found' where sheet_BeneName is null and remark is null");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where sheet_BeneName is null and remark is null and  [accno remark]!='No Mandate'");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where onersifsc!=ifsccode and ifsccode not like 'ICIC%' and remark is null and  [accno remark]!='No Mandate'");

			// =============================End=================================

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set custname =
			// replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname,
			// '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*',
			// ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''),
			// ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''),
			// '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custname
			// is NOT NULL");

			// ====================================Query added
			// 16.12.2023=======================
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''),'(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') ,'-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', ''),' ','') where custname is NOT NULL");
			// =============================================================================
			// below query has been removed because of we dont need to remove spaces from
			// name new query as per rohan sir on 26-09-2024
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
			// =============================New query
			// added(29.11.2023)===========================================
			jdbctemplate.update("update payoutfile set rs1name=sheet_BeneName where rs1name is null");
			// ---------------------------------------------------------------------------------------------------
			// jdbctemplate.update("UPDATE a SET a.finalRemark = 'OK TO PROCESS ONE RS',
			// a.remark = 'Ok To Process', a.[current_Status] = 'REONE DONE', a.flag = 'N',
			// a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN
			// [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND a.custname COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.Bene_Name and a.remark is null;");

			// ------------------------------------Query added
			// 18.12.2023------------------------------

			// ====================query is changed added where condition for IFSC code also
			// on 22-10-2024 ======================

			// old query jdbctemplate.update("UPDATE a SET a.finalRemark = 'OK TO PROCESS
			// ONE RS', a.remark = 'Ok To Process',a.[current_Status] = 'REONE DONE', a.flag
			// = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER
			// JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND a.custname COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.Bene_Name and a.SheetUplDate COLLATE
			// SQL_Latin1_General_CP1_CI_AS = b.formattedDate and a.remark is null");

			jdbctemplate.update("  UPDATE a \r\n"
					+ "  SET a.finalRemark = 'OK TO PROCESS',a.CheckCaseRemark = 'OK TO PROCESS ONE RS', a.remark = 'Ok To Process',a.[current_Status] = 'REONE DONE', a.flag = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN\r\n"
					+ " [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON\r\n"
					+ " a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and\r\n"
					+ " a.ifsccode COLLATE SQL_Latin1_General_CP1_CI_AS = b.IFSC_CODE\r\n" + " AND a.custname\r\n"
					+ " COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name \r\n"
					+ " and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate\r\n"
					+ " and a.remark = 'One Rs Not Found' ");

			jdbctemplate.update(
					"UPDATE a  SET a.finalRemark = 'OK TO PROCESS',a.CheckCaseRemark = 'OK TO PROCESS ONE RS', a.remark = 'Ok To Process',a.[current_Status] = 'REONE DONE', a.flag = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN\r\n"
							+ " [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON\r\n"
							+ " a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO \r\n"
							+ " AND a.custname\r\n" + " COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name\r\n"
							+ "	 and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate\r\n"
							+ " and a.ifsccode like 'ICIC%' and a.remark = 'One Rs Not Found' ");

			// ====================query is changed added where condition for IFSC code also
			// on 22-10-2024 END ======================

			// ------------------------------------------------------------------------------------------

			// ==================query added NEED TO BE CHECK on 22-10-2024
			// Start======================================

			// jdbctemplate.update(
			// "update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' where
			// sheet_BeneName='NA' and remark is null");

			jdbctemplate.update(
					" update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' where sheet_BeneName in ('UNREGISTERED', 'NA')  and remark is null");

			jdbctemplate.update(
					" update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' where sheet_BeneName like 'XX%' and remark is null");

			// ==================query added NEED TO BE CHECK on 22-10-2024
			// END======================================

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(sheet_BeneName,LEN(sheet_BeneName)-5,LEN(sheet_BeneName)) or SUBSTRING(custname,0,7) = SUBSTRING(sheet_BeneName,0,7) or SUBSTRING(sheet_BeneName,0,LEN(sheet_BeneName)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is null");

			// ------------------------------------Query added by deepak
			// 26-09-2024------------------------------
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set remark ='Partial OK',[current_Status] = 'REONE PENDING' \r\n"
//					+ "	WHERE (sheet_BeneName like '%'+PARSENAME(replace(custfullname, ' ', '.'), 1)+'%'\r\n"
//					+ "	and sheet_BeneName like '%'+PARSENAME(replace(custfullname, ' ', '.'), 2)+'%')\r\n"
//					+ "	remark is null");
			// ------------------------------------Query end
			// 26-09-2024------------------------------

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check', [current_Status] = 'REONE PENDING' where custname != sheet_BeneName and remark is null");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'Ok To Process' , [current_Status] = 'REONE DONE'  , finalRemark = 'OK TO PROCESS',CheckCaseRemark = 'OK TO PROCESS ONE RS', flag='N' , assignto = 'System Done' where custname = sheet_BeneName and bankaccno = onersaccno and ifsccode = onersifsc");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'Ok To Process' , [current_Status] = 'REONE DONE'  , finalRemark = 'OK TO PROCESS',CheckCaseRemark = 'OK TO PROCESS ONE RS', flag='N' , assignto = 'System Done' where custname = sheet_BeneName and bankaccno = onersaccno and ifsccode like 'ICIC%'");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where onersname = 'NA'");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING'  WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or SUBSTRING(onersname,0,LEN(onersname)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' , [current_Status] = 'REONE PENDING' where remark is NULL and [accno remark] != 'No Mandate'");

			// ----------------------------------------end-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

			// ========NEED TO ASK NAVNEET SIR Start
			// ================================================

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

			// ========NEED TO ASK NAVNEET SIR
			// END================================================

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid IFSC Code',flag='D',remark='Discrepancy',finalRemark=null where len_IfscCode <> '11' and [accno remark] != 'No Mandate'");

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status =
			// 'DISCREPANCY POOL',discripancyreason='Wrong Ifsc
			// Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode !=
			// onersifsc and [accno remark] != 'No Mandate'");
			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status =
			// 'DISCREPANCY POOL',discripancyreason='Wrong Ifsc
			// Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode !=
			// onersifsc and ifsccode not like 'ICIC%' and [accno remark] != 'No Mandate'");

			// ===========this query is stopped as discuss with navneet sir further if any
			// occur happen we will add it
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Wrong Ifsc Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode != onersifsc and ifsccode not like 'ICIC%' and onersaccno!=bankaccno and [accno remark] != 'No Mandate'");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='ACCOUNT NUMBER LESS THAN 5 DIGIT',flag='D',remark='Discrepancy',finalRemark=null where len_AccNo <= '5' and [accno remark] != 'No Mandate'");

			jdbctemplate.update(
					"update a set a.current_Status = 'DISCREPANCY POOL',a.finalRemark= null, a.discripancyreason='ACCOUNT NUMBER LESS THAN 5 DIGIT EFT CASE', a.flag='D', remark='Discrepancy' from [payout].[dbo].[payoutfile] a, [payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.reqntype in ('A') and LEN(a.bankaccno) <= 5 and   [accno remark] != 'No Mandate'");

			jdbctemplate.update(
					" update payoutfile set discripancyreason='Wrong Mode' , current_Status = 'DISCREPANCY POOL', finalRemark= null,  flag='D', remark='Discrepancy' where reqntype in ('A')  and remark != 'Discrepancy' ");

			// =================Query is removed Start by navneet
			// 24-10-2024=============================

//   		jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='IFSC Code Not Found',flag='D',remark='Discrepancy',finalRemark=null where ifsccode is null and [accno remark] != 'No Mandate'");

			// =================END24-10-2024=============================

			// jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid Account Number',flag='D',remark='Discrepancy',finalRemark=null where ifsccode like 'ICIC%' and len_AccNo <> '12' and  [accno remark] != 'No Mandate'");

			// ==============================change in discrepancy case on 22-10-2024
			// ==============================

			/*
			 * jdbctemplate.update(
			 * " update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL', \r\n"
			 * + " finalRemark= null, discripancyreason='ACCOUNT NUMBER MISMATCH.', \r\n" +
			 * " flag='D', remark='Discrepancy'\r\n" +
			 * " where  bankAccNo LIKE '[a-zA-Z]%'");
			 */

			// ==============================change in discrepancy case on 22-10-2024 END
			// ==============================

			// =======Need to ask navneet sir on
			// 22-10-2024=====================================================

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DISCREPANCY POOL',discripancyreason='Invalid Ifsc Code',flag='D',remark='Discrepancy',finalRemark=null where ifsccode like 'PMC%' and [accno remark] != 'No Mandate'");

			// =======Need to ask navneet sir on 22-10-2024 END
			// =====================================================

//			jdbctemplate.update(
//					"update a set a.current_Status = 'DISCREPANCY POOL',a.discripancyreason='Wrong Mode',a.flag='D',remark='Discrepancy',finalRemark=null from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.reqntype in ('1','8','A','9') and [accno remark] != 'No Mandate'");

////=========================already used but changes after UAT testing ======================

//			jdbctemplate.update(
// 				"update a set a.current_Status = 'DATA ENTRY POOL',a.discripancyreason= null ,a.flag='Y',remark='DataEntryPool',finalRemark=null from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.reqntype in ('1','8','A','9') and  a.ifscCode not like '%ICIC%' and a.bankacc != '000229000'  and [accno remark] != 'No Mandate'");

			jdbctemplate.update(
					"update a set a.current_Status = 'DATA ENTRY POOL',a.discripancyreason= null ,a.flag='Y',remark='DataEntryPool',finalRemark=null from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.reqntype in ('1','8','9') and  a.ifscCode is null and [accno remark] != 'No Mandate'");

			// ============================change in query on
			// 22-10-2024===============================================
// 			jdbctemplate.update(
//				"update  [payout].[dbo].[payoutfile]  set current_Status = 'DATA ENTRY POOL', discripancyreason= null , flag='Y', remark='DataEntryPool',finalRemark=null from [payout].[dbo].[payoutfile] where   ifscCode is null and LEN(bankaccno) > 5 and [accno remark] != 'No Mandate'");
			jdbctemplate.update(
					" update a set a.current_Status = 'DATA ENTRY POOL',a.discripancyreason= null ,a.flag='Y',remark='DataEntryPool',finalRemark=null from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.ifscCode is null and LEN(a.bankaccno) > 5 and a.bankaccno not LIKE '%[a-zA-Z]%' and [accno remark] != 'No Mandate'");

			jdbctemplate.update("update [payout].[dbo].[payoutfile] set reqntype = '5' , nrenro ='NRO'\r\n"
					+ "WHERE LEFT(ifsccode, 4) = 'ICIC' \r\n" + "AND bankacc = '000229000' and LEN(bankaccno) = 12");

			jdbctemplate.update("update [payout].[dbo].[payoutfile] set reqntype = '5' , nrenro ='NRO'\r\n"
					+ "WHERE LEFT(ifsccode, 4) = 'ICIC' \r\n" + "AND bankacc = '000229000' and LEN(bankaccno) = 12");

//			jdbctemplate.update(
//					"update a set a.current_Status = 'DATA ENTRY POOL',a.discripancyreason= null ,a.flag='Y',remark='DataEntryPool',finalRemark=null from [payout].[dbo].[payoutfile] a,[payout].[dbo].[payinpayoutdetailsR1] b where a.contractno=b.contractno and a.reqntype in ('1','8','A','9') and [accno remark] != 'No Mandate'");
// 			

//======================================================================================================================			

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set nrenro='NRE' where reqntype='F' and ifsccode like '%ICIC%' ");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set nrenro='NRO' where reqntype='5' and ifsccode like '%ICIC%'");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set nrenro='NRE' where reqntype='G' and ifsccode not like '%ICIC%' ");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set nrenro='NRO' where reqntype='B' and ifsccode not like '%ICIC%' and bankaccno not LIKE '%[a-zA-Z]%'");

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set
			// nrenro='NRE',reqntype='F' where ifsccode like '%ICIC%' and reqntype is
			// null");
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set nrenro='NRO',reqntype='5' where ifsccode like '%ICIC%' and reqntype is null ");
//			jdbctemplate.update("update payoutfile set  nrenro='NRO', reqntype='5' where reqntype = '9' and ifsccode like'ICIC%' ");
//			jdbctemplate.update("update payoutfile set nrenro='NRO', reqntype='5' where reqntype = 'B' and ifsccode like'ICIC%' ");
//			jdbctemplate.update("update payoutfile set nrenro='NRO', reqntype='F' where reqntype = 'G' and ifsccode like'ICIC%' ");
//			jdbctemplate.update("update payoutfile set nrenro='NRO', reqntype='B' where reqntype = '9' and ifsccode not like'ICIC%'");

			jdbctemplate.update("UPDATE payoutfile\r\n" + "SET \r\n"
					+ "    Tagging = 'Mode Updated old Mode = ' + reqntype + ' new mode = 5',\r\n"
					+ "    nrenro = 'NRO',\r\n" + "    reqntype = '5'\r\n" + "WHERE \r\n" + "    reqntype = '9' \r\n"
					+ "    AND ifsccode LIKE 'ICIC%';\r\n" + "");

			jdbctemplate.update("UPDATE payoutfile\r\n" + "SET \r\n"
					+ "    Tagging = 'Mode Updated old Mode = ' + reqntype + ' new mode = 5',\r\n"
					+ "    nrenro = 'NRO',\r\n" + "    reqntype = '5'\r\n" + "WHERE \r\n" + "    reqntype = 'B' \r\n"
					+ "    AND ifsccode LIKE 'ICIC%';\r\n" + "");

			jdbctemplate.update("UPDATE payoutfile\r\n" + "SET \r\n"
					+ "    Tagging = 'Mode Updated old Mode = ' + reqntype + ' new mode = F',\r\n"
					+ "    nrenro = 'NRO',\r\n" + "    reqntype = 'F'\r\n" + "WHERE \r\n" + "    reqntype = 'G' \r\n"
					+ "    AND ifsccode LIKE 'ICIC%';\r\n" + "");
			jdbctemplate.update("UPDATE payoutfile\r\n" + "SET \r\n"
					+ "    Tagging = 'Mode Updated old Mode = ' + reqntype + ' new mode = B',\r\n"
					+ "    nrenro = 'NRO',\r\n" + "    reqntype = 'B'\r\n" + "WHERE \r\n" + "    reqntype = '9' \r\n"
					+ "    AND ifsccode NOT LIKE 'ICIC%';\r\n" + "");
			jdbctemplate.update("UPDATE [payout].[dbo].[payoutfile]\r\n" + "SET \r\n"
					+ "    Tagging = 'Mode Updated old Mode = ' + ISNULL(reqntype, 'NULL') + ' new mode = B',\r\n"
					+ "    nrenro = 'NRO',\r\n" + "    reqntype = 'B'\r\n" + "WHERE \r\n"
					+ "    ifsccode NOT LIKE '%ICIC%' \r\n" + "    AND reqntype IS NULL\r\n"
					+ "    AND bankaccno NOT LIKE '%[a-zA-Z]%';\r\n" + "");

			// jdbctemplate.update("update [payout].[dbo].[payoutfile] set
			// nrenro='NRE',reqntype='G' where ifsccode not like '%ICIC%' and reqntype is
			// null");
//			jdbctemplate.update("update [payout].[dbo].[payoutfile] set nrenro='NRO',reqntype='B' where ifsccode not like '%ICIC%' and reqntype is null and  bankaccno not LIKE '%[a-zA-Z]%'");

			// ===============NEED TO ASK NAVNEET SIR ABOUT INVALID IFSC CODE
			// QUERY==========================

			jdbctemplate.update(
					"update payoutfile set current_Status = 'DATA ENTRY POOL',  flag='Y',discripancyreason='IFSC Code Not Found',\r\n"
							+ "	remark='DataEntryPool',finalRemark = null WHERE  ifsccode is null and bankaccno not LIKE '[A-Za-z]%' and remark !='No Mandate'");

			jdbctemplate.update(
					"update payoutfile set current_Status = 'DATA ENTRY POOL',  flag='Y',discripancyreason='IFSC Code Mismatched',\r\n"
							+ "	remark='DataEntryPool',finalRemark=null WHERE reqntype = 'B' \r\n"
							+ "and ifsccode is not null AND LEFT(ifsccode, 4) not LIKE '[A-Za-z]%'");

			// ===============NEED TO ASK NAVNEET SIR ABOUT INVALID IFSC CODE
			// QUERY==========================

			jdbctemplate.update("UPDATE [payout].[dbo].[payoutfile]\r\n" + "SET \r\n" + "    mandate_flag = \r\n"
					+ "        CASE \r\n" + "            WHEN reqntype <> '5' OR nrenro <> 'NRO' THEN \r\n"
					+ "                CONCAT('reqntype was = ', reqntype, ' and nrenro = ', nrenro)\r\n"
					+ "            ELSE mandate_flag\r\n" + "        END,\r\n" + "    reqntype = '5',\r\n"
					+ "    nrenro = 'NRO'\r\n" + "WHERE \r\n" + "	LEFT(ifsccode, 4) = 'ICIC' \r\n"
					+ "    AND bankacc = '000229000' \r\n" + "    AND LEN(bankaccno) = 12;");

			jdbctemplate.update("UPDATE [payout].[dbo].[payoutfile]\r\n" + "     SET  \r\n" + "	 mandate_flag = \r\n"
					+ "     CASE \r\n" + "     WHEN reqntype <> 'B' OR nrenro <> 'NRO' THEN \r\n"
					+ "     CONCAT('reqntype was = ', reqntype, ' and nrenro = ', nrenro)\r\n"
					+ "     ELSE mandate_flag\r\n" + "	 END,\r\n" + "	 reqntype = 'B',\r\n"
					+ "     nrenro = 'NRO'\r\n" + "WHERE\r\n" + "	 LEFT(ifsccode, 4) != 'ICIC' \r\n"
					+ "	 AND bankacc != '000229000' and  bankaccno not LIKE '%[a-zA-Z]%'");

			jdbctemplate.update("update [payout].[dbo].[payoutfile] \r\n"
					+ "set current_Status = 'DISCREPANCY POOL',discripancyreason='Incorrect Account Number',\r\n"
					+ " flag='D',remark='Discrepancy', finalRemark = null\r\n"
					+ " where  reqntype = 'A' AND bankaccno LIKE '%[a-zA-Z]%'\r\n"
					+ " AND [accno remark] != 'No Mandate' and [accno remark] != 'No Mandate'");

			jdbctemplate.update("update [payout].[dbo].[payoutfile]\r\n"
					+ " set current_Status = 'DISCREPANCY POOL',discripancyreason='Incorrect Account Number',flag='D',remark='Discrepancy',finalRemark=null \r\n"
					+ " where ifsccode like 'ICIC%' and len_AccNo not in ('12','15') and  [accno remark] != 'No Mandate'");

			// new Query
			jdbctemplate.update("update [payout].[dbo].[payoutfile]\r\n"
					+ " set current_Status = 'DISCREPANCY POOL',discripancyreason='Incomplete Account Number',flag='D',remark='Discrepancy',finalRemark='Discrepancy' \r\n"
					+ " WHERE LEN(bankaccno) < 8 and finalRemark not in ('No Mandate','Other than COI')");

			jdbctemplate.update("update [payout].[dbo].[payoutfile]\r\n"
					+ " set current_Status = 'DISCREPANCY POOL',discripancyreason='Incorrect Account Number',flag='D',remark='Discrepancy',finalRemark='Discrepancy' \r\n"
					+ " WHERE bankaccno LIKE '%[A-Za-z]%' and finalRemark not in ('No Mandate','Other than COI')");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set current_Status = 'DATA ENTRY POOL',  flag='Y',discripancyreason='IFSC Code Not Found',remark='DataEntryPool',finalRemark = 'DataEntryPool' WHERE  ifsccode is null and finalRemark not in ('No Mandate','Other than COI')");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set finalRemark = 'Discrepancy' where remark='Discrepancy'");

			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set remark = 'No Action' , finalRemark = 'Other than COI', discripancyreason = 'Invalid Policy Status' where statcode in ('SU','DH','CF','NV','FL','RD','DR','SO','WD')");

			
			
			
			
			
			
			// ==================New Data entry spool query added on
			// 22-10-2024======================================

			jdbctemplate.update(
					"update payoutfile set current_Status = 'DATA ENTRY POOL',  flag='Y', remark='DataEntryPool',finalRemark=null where Contract_Status in ('MWPA Case' , 'Death Case')  and remark not in('No Action','No Mandate')");

			// ==================New Data entry spool query added on 22-10-2024
			// END======================================

		}

		// ==========================================================================================================================
		// ============================================= T90 cases
		// ============================================================
		// ==========================================================================================================================

		if (T_30Flag.equals("N")) {

			jdbctemplate.update(
					"update a set a.baseNonBase=b.fileName from [payout].[dbo].[payoutfile] a, [payout].[dbo].[ClientMergerRawData] b where a.contractno=b.policyNo and a.maturitydate=b.payoutdate");

//			jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_payoutfileT30] \r\n"
//					+ "([contractno], [maturitydate], [type], [appno], [truefasle], [mandaterefno], [reqntype], [effectivedate], [bankacc], [bankaccno], [mandatestatus], [ifsccode], [newifsc], [type1], [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], [trusteename], [assigneeid], [assigneename], [clientnumber], [custfullname], [rs1name], [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], [mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], [source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], [recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], [RepatFlag],[remark], [namediscripancy], [discripancyreason], [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], [upl_name], [len_IfscCode], [Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], [sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], [finaldisreason], [updateflag], [PayinPayoutRemark])\r\n"
//					+ "SELECT \r\n"
//					+ " [contractno], [maturitydate], [type], [appno],[truefasle], [mandaterefno], [reqntype], [effectivedate], [bankacc], [bankaccno], [mandatestatus], [ifsccode], [newifsc], [type1], [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], [trusteename], [assigneeid], [assigneename], [clientnumber], [custfullname], [rs1name], [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], [mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], [source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], [recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], [RepatFlag],[remark], [namediscripancy], [discripancyreason], [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], [upl_name], [len_IfscCode], [Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], [sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], [finaldisreason], [updateflag], [PayinPayoutRemark] \r\n"
//					+ "FROM \r\n" + "    [payout].[dbo].[payoutfile] c \r\n" + "WHERE \r\n" + "    NOT EXISTS (\r\n"
//					+ "        SELECT 1 \r\n" + "        FROM [payout].[dbo].[tbl_payoutfileT30] s \r\n"
//					+ "        WHERE s.contractno = c.contractno \r\n"
//					+ "        AND TRY_CONVERT(date,maturitydate,105) != '" + DateT01 + "'\r\n" + "    ) \r\n"
//					+ " and (c.baseNonBase IS NULL OR baseNonBase = 'Base file') AND \r\n"
//					+ "    TRY_CONVERT(date,maturitydate,105) ='" + DateT01 + "'");

//			have to add it after Mail Conformation on The issue has been temporarily resolved mail.  

			jdbctemplate.update(

					"INSERT INTO [payout].[dbo].[tbl_payoutfileT30] "
							+ "([contractno], [maturitydate], [type], [appno], [truefasle], [mandaterefno], "
							+ "[reqntype], [effectivedate], [bankacc], [bankaccno], [mandatestatus], [ifsccode], "
							+ "[newifsc], [type1], [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], "
							+ "[trusteename], [assigneeid], [assigneename], [clientnumber], [custfullname], "
							+ "[rs1name], [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], "
							+ "[mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], "
							+ "[source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], "
							+ "[recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], [kyc_name], "
							+ "[bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], [RepatFlag], "
							+ "[remark], [namediscripancy], [discripancyreason], [status], [finalRemark], "
							+ "[assignto], [flag], [processdate], [upl_date], [upl_name], [len_IfscCode], "
							+ "[Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], "
							+ "[sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], "
							+ "[finaldisreason], [updateflag], [PayinPayoutRemark]) "

							+ "SELECT " + "[contractno], [maturitydate], [type], [appno], [truefasle], [mandaterefno], "
							+ "[reqntype], [effectivedate], [bankacc], [bankaccno], [mandatestatus], [ifsccode], "
							+ "[newifsc], [type1], [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], "
							+ "[trusteename], [assigneeid], [assigneename], [clientnumber], [custfullname], "
							+ "[rs1name], [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], "
							+ "[mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], "
							+ "[source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], "
							+ "[recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], [kyc_name], "
							+ "[bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], [RepatFlag], "
							+ "[remark], [namediscripancy], [discripancyreason], [status], [finalRemark], "
							+ "[assignto], [flag], [processdate], [upl_date], [upl_name], [len_IfscCode], "
							+ "[Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], "
							+ "[sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], "
							+ "[finaldisreason], [updateflag], [PayinPayoutRemark] "

							+ "FROM [payout].[dbo].[payoutfile] c "

							+ "WHERE NOT EXISTS ( " + "    SELECT 1 " + "    FROM [payout].[dbo].[tbl_payoutfileT30] s "
							+ "    WHERE s.contractno = c.contractno "
							+ "    AND TRY_CONVERT(date, s.maturitydate, 105) "
							+ "        = TRY_CONVERT(date, c.maturitydate, 105) " + ") "

							+ "AND (c.baseNonBase IS NULL OR c.baseNonBase = 'Base file') "

							+ "AND TRY_CONVERT(date, c.maturitydate, 105) = '" + DateT01 + "'"

			);

//			System.out.println("date "+DateT01);

//			have to add it after Mail Conformation on The issue has been temporarily resolved mail.  

//			jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_payoutfileT30] (\r\n"
//					+ "    [contractno], [maturitydate], [type], [appno], [calldesc], [recvd], [epmac], \r\n"
//					+ "    [truefasle], [mandaterefno], [reqntype], [effectivedate], [bankacc], [bankaccno], \r\n"
//					+ "    [mandatestatus], [ifsccode], [newifsc], [type1], [mode], [nmcode], [deathdate], \r\n"
//					+ "    [srcebus], [trusteeclientid], [trusteename], [assigneeid], [assigneename], \r\n"
//					+ "    [clientnumber], [custfullname], [rs1name], [onersifsc], [onersaccno], \r\n"
//					+ "    [bank_status], [bank_remark], [micrcode], [mergeifsc], [bankname], [branchname], \r\n"
//					+ "    [custname], [onersname], [callid], [source], [subtype], [Hold_Date], [Till_Date], \r\n"
//					+ "    [Hold_Ageing], [Calltype], [recvdby], [Hold_Calldesc], [ownership], [Department], \r\n"
//					+ "    [Holdflag], [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], \r\n"
//					+ "    [current_Status], [RepatFlag], [remark], [namediscripancy], [discripancyreason], \r\n"
//					+ "    [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], [upl_name], \r\n"
//					+ "    [len_IfscCode], [Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], \r\n"
//					+ "    [sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], [finaldisreason], \r\n"
//					+ "    [updateflag], [PayinPayoutRemark]\r\n"
//					+ ")\r\n"
//					+ "SELECT \r\n"
//					+ "    c.[contractno], c.[maturitydate], c.[type], c.[appno], c.[calldesc], c.[recvd], c.[epmac], \r\n"
//					+ "    c.[truefasle], c.[mandaterefno], c.[reqntype], c.[effectivedate], c.[bankacc], c.[bankaccno], \r\n"
//					+ "    c.[mandatestatus], c.[ifsccode], c.[newifsc], c.[type1], c.[mode], c.[nmcode], c.[deathdate], \r\n"
//					+ "    c.[srcebus], c.[trusteeclientid], c.[trusteename], c.[assigneeid], c.[assigneename], \r\n"
//					+ "    c.[clientnumber], c.[custfullname], c.[rs1name], c.[onersifsc], c.[onersaccno], \r\n"
//					+ "    c.[bank_status], c.[bank_remark], c.[micrcode], c.[mergeifsc], c.[bankname], c.[branchname], \r\n"
//					+ "    c.[custname], c.[onersname], c.[callid], c.[source], c.[subtype], c.[Hold_Date], c.[Till_Date], \r\n"
//					+ "    c.[Hold_Ageing], c.[Calltype], c.[recvdby], c.[Hold_Calldesc], c.[ownership], c.[Department], \r\n"
//					+ "    c.[Holdflag], c.[kyc_name], c.[bankProof_Name], c.[appLockedDate], c.[len_AccNo], \r\n"
//					+ "    c.[current_Status], c.[RepatFlag], c.[remark], c.[namediscripancy], c.[discripancyreason], \r\n"
//					+ "    c.[status], c.[finalRemark], c.[assignto], c.[flag], c.[processdate], c.[upl_date], c.[upl_name], \r\n"
//					+ "    c.[len_IfscCode], c.[Bank_Proof], c.[count], c.[dateflag], c.[epmCustnameT1], c.[ClientNo], \r\n"
//					+ "    c.[sheet_BeneName], c.[setdiscrepancy], c.[nrenro], c.[SheetUplDate], c.[finaldisreason], \r\n"
//					+ "    c.[updateflag], c.[PayinPayoutRemark]\r\n"
//					+ "FROM [payout].[dbo].[payoutfileDuplicate] c\r\n"
//					+ "WHERE NOT EXISTS (\r\n"
//					+ "    SELECT 1 \r\n"
//					+ "    FROM [payout].[dbo].[tbl_payoutfileT30] s \r\n"
//					+ "    WHERE s.[contractno] = c.[contractno] \r\n"
//					+ "    AND TRY_CONVERT(date,maturitydate,105) != '"+ DateT01 + "'"
//					+ ")\r\n"
//					+ "AND TRY_CONVERT(date,maturitydate,105) ='"+ DateT01 +"'");
//		

			jdbctemplate.update(
					"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[basic_dT30] b where a.contractno=b.contractno");

			jdbctemplate.update(
					"update a set a.calldesc30 = b.calldesc,a.recvd30 = b.recvdate from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[epmt30] b where b.flag='Y' and a.contractno=b.policyno");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set [epmac] = (select TOP 1 CASE when CHARINDEX('Account NO:',calldesc30)> 0 then REVERSE(LEFT(REVERSE(calldesc30),CHARINDEX(':',REVERSE(calldesc30))-1)) else 'NA' end from [payout].[dbo].[tbl_payoutfileT30] acc where tbl_payoutfileT30.contractno = acc.contractno)");

			jdbctemplate.update(
					"UPDATE pf SET pf.[epmac] = CASE WHEN CHARINDEX('Account NO:', acc.calldesc30) > 0 THEN REVERSE(LEFT(REVERSE(acc.calldesc30), CHARINDEX(':', REVERSE(acc.calldesc30)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[tbl_payoutfileT30] pf INNER JOIN [payout].[dbo].[tbl_payoutfileT30] acc ON pf.contractno = acc.contractno WHERE pf.epmac IS NULL");

			jdbctemplate.update(// tmod30
					"update a set a.mandaterefno30=b.mandateref,a.reqntype30=b.reqntype,a.effectivedate30=b.effdate,a.bankacc30=b.bankacc,a.T30_AccNo=b.modify_banckAccNo,a.mandatestatus30=b.mandatestatus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR1T30] b where a.contractno=b.contractno");

//			jdbctemplate.update(
//					"update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.T30_AccNo=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR1T30] b where a.contractno=b.contractno");

//	jdbctemplate.update(  //changes done
//			"update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.T30_AccNo=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR1T30] b where a.contractno=b.contractno and b.flag='Y'");

			jdbctemplate.update( // modT30
					"update a set a.ifsccode30 = b.ifsc from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum");

			jdbctemplate.update(
					" update a set a.mandaterefno = b.mandateref from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.mandaterefno is null");

//			jdbctemplate.update(
//					"update a set a.effectivedate30 = b.effdate from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.effectivedate is null");
//
//			jdbctemplate.update(
//					"update a set a.bankacc = b.bankkey from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.bankacc is null");

			// changes 10-01-2026
			jdbctemplate.update(
					"update a set a.effectivedate30 = b.effdate from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.effectivedate30 is null");

			jdbctemplate.update(
					"update a set a.bankacc30 = b.bankkey from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.bankacc30 is null");

			jdbctemplate.update(
					"update a set a.T30_AccNo = b.modify_banckAccNo from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.T30_AccNo is null");

			jdbctemplate.update(
					"update a set a.mandatestatus30 = b.mandatestatus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.mandatestatus30 is null");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo = replace(T30_AccNo,' ', '') where T30_AccNo is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([T30_AccNo], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T30_AccNo is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set [accno remark] = 'Epm Acc' where truefasle = 'True'");

			jdbctemplate.update(
					"update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[onersconso] b where a.T30_AccNo=b.accountno and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code and  convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");

			jdbctemplate.update( // TMode30
					"update a set a.ifsccode30 = b.ifscCode from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[NM_Code_List] b where a.bankacc30=b.NM_Code and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.nmcode30 = b.NM_Code from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode30=b.ifscCode and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code] and  convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");

			jdbctemplate.update( // Tmod30
					"update a set a.ifsccode30 = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[BankCredentials] b where a.bankacc30=b.[Nm Code] and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set ifsccode = newifsc  where newifsc is not null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//	jdbctemplate.update(
//			"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR1T30] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '" + DateT01 +"'");
// 	

			jdbctemplate.update(// changes done 08-07-2025
					"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus,a.statcode=b.statcode from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR1T30] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(// changes done 09-07-2025
					"update a set a.Contract_Status='MWPA Case' from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR1T30] b where a.contractno=b.contractno and  b.srcebus='MW' and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// jdbctemplate.update( //query close by 08-07-2025
//			"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR4T30] b where a.contractno=b.chdrnum and  convert(date,maturitydate,105) = '" + DateT01 + "'");

//	jdbctemplate.update( //query close by 08-07-2025
//			"update a set a.trusteename = b.custfullname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR5T30] b where a.trusteeclientid=b.clientnumber and  convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update(
					"update a set a.assigneeid = b.clntnum from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR2T30] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.assigneename = b.custfullname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR3T30] b where a.assigneeid=b.clientnumber and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// ================================================== sheetkraft
			// ================================

			jdbctemplate.update(
					"update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");

			jdbctemplate.update(
					"UPDATE a SET a.T30_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT30] a");

			jdbctemplate.update(
					"UPDATE a SET a.T30_sheet_BeneName = b.Bene_Name, a.T30_onersaccno=b.CREDIT_ACCOUNT_NO,a.T30_onersifsc=b.IFSC_CODE,a.T30_bank_status=b.CURRENT_STATUS,a.T30_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT30] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T30_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");

			// =====================================================================

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname= replace(custfullname,' ', '') , T30_sheet_BeneName = replace(T30_sheet_BeneName,' ', '') where custfullname is NOT NULL and T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] SET custfullname = custname  where custfullname is NULL  and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(T30_sheet_BeneName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = SUBSTRING(T30_sheet_BeneName,4,LEN(T30_sheet_BeneName)-1) where (T30_sheet_BeneName like 'mrs%') and T30_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = SUBSTRING(T30_sheet_BeneName,3,LEN(T30_sheet_BeneName)-1) where (T30_sheet_BeneName like 'mr%' OR T30_sheet_BeneName like 'ms%') and T30_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,3,LEN(custfullname)-1) where (custfullname like 'mr%' OR custfullname like 'ms%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = SUBSTRING(T30_sheet_BeneName,5,LEN(T30_sheet_BeneName)-1) where (T30_sheet_BeneName like 'miss%') and T30_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,5,LEN(custfullname)-1) where (custfullname like 'miss%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname= replace(custfullname,' ', '') , T30_sheet_BeneName = replace(T30_sheet_BeneName,' ', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname= replace(custfullname,' ', '') , T30_sheet_BeneName = replace(T30_sheet_BeneName,' ', '') where T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = LOWER(custfullname)  where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = LOWER(T30_sheet_BeneName) where T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='No Mandate' , T30_Flag = 'Y' where  T30_AccNo is null and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// cahnge requried T30_AccNo =bankaccno= emp ac no also match
			jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT30] \r\n"
					+ " SET T30_Remarks = 'OK TO PROCESS',\r\n" // change remark
					+ " [current_Status] = 'REONE DONE',\r\n" + " T30_finalRemarks = 'OK TO PROCESS ONE RS',\r\n"
					+ " T30_Flag = 'N',\r\n" + " T30_assignto = 'System Done'\r\n" + " WHERE\r\n"
					+ " T30_AccNo = bankaccno \r\n" + " AND remark = 'OK TO PROCESS'\r\n"
					+ " AND (recvd30 != '' OR recvd30 IS NOT NULL)\r\n"
					+ " AND (maturitydate != '' OR maturitydate IS NOT NULL)\r\n"
					+ " AND DATEDIFF(DAY, CONVERT(date, recvd30, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 30\r\n"
					+ " AND CONVERT(DATE, maturitydate, 105) = '" + DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30]  SET T30_Remarks = 'OK TO PROCESS',  T30_finalRemarks = 'OK TO PROCESS ONE RS' , T30_assignto = 'System Done' where T30_AccNo = epmac and custfullname =  T30_sheet_BeneName and T30_bank_remark = 'Transaction Success'  and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'OK TO PROCESS' , [current_Status] = 'REONE DONE'  , T30_finalRemarks = 'OK TO PROCESS ONE RS' , T30_Flag='N' , T30_assignto = 'System Done' where T30_AccNo = bankaccno and remark = 'OK TO PROCESS' and recvd30 is null  and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30]  SET T30_Remarks = 'OK TO PROCESS',T30_Flag='N' ,  T30_finalRemarks = 'OK TO PROCESS ONE RS' , T30_assignto = 'System Done' where custfullname =  T30_sheet_BeneName and T30_bank_remark = 'Transaction Success' and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'One Rs Not Found' , T30_Flag='N' , T30_assignto = 'System Done' where T30_sheet_BeneName IS NULL and T30_AccNo is not null and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate
					.update("update [payout].[dbo].[tbl_payoutfileT30] set truefasle = 'True' where epmac=T30_AccNo");

			jdbctemplate
					.update("update [payout].[dbo].[tbl_payoutfileT30] set truefasle = 'False' where epmac!=T30_AccNo");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'One Rs Not Found' where T30_sheet_BeneName is NULL and T30_Remarks is null  and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T30_Flag='N'  where T30_sheet_BeneName='NA' and T30_Remarks is null  and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='OK TO PROCESS',current_Status='REONE DONE',T30_finalRemarks = 'OK TO PROCESS ONE RS',T30_Flag='N'  WHERE  LTRIM(RTRIM(custfullname)) = LTRIM(RTRIM(T30_sheet_BeneName)) and  T30_Remarks is null and recvd30  is null and T30_Flag2='Y' and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='Need To Be Check',current_Status='REONE PENDING',T30_Flag='N'  WHERE  LTRIM(RTRIM(custfullname)) != LTRIM(RTRIM(T30_sheet_BeneName)) and  T30_Remarks is null and recvd30  is null and T30_Flag2='Y' and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T30_Flag='N'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T30_sheet_BeneName,LEN(T30_sheet_BeneName)-5,LEN(T30_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T30_sheet_BeneName,0,7) or SUBSTRING(T30_sheet_BeneName,0,LEN(T30_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T30_Remarks is null and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(" update [payout].[dbo].[tbl_payoutfileT30] set\r\n"
					+ " T30_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T30_finalRemarks = 'DATA ENTRY POOL' , T30_Flag='N'\r\n"
					+ " where LTRIM(RTRIM(custfullname)) = LTRIM(RTRIM(T30_sheet_BeneName))  and T30_Remarks='Partial OK' and remark='DataEntryPool'\r\n"
					+ " and convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Need To Be Check' , T30_Flag='N'  , [current_Status] = 'REONE PENDING' where custfullname != LOWER(T30_sheet_BeneName) and T30_Remarks is null and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			// ===========================new query need to check
			// 12-02-2024====================================

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Need To Be Check' , T30_Flag='N'  , [current_Status] = 'REONE PENDING' where LEFT(custfullname, 1) != LEFT(T30_sheet_BeneName, 1) and custfullname != LOWER(T30_sheet_BeneName) and T30_Remarks != 'Ok To Process' and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

//	jdbctemplate.update( // close by 09-07-2025
//			"update [payout].[dbo].[tbl_payoutfileT30] set clientnumber = trusteeclientid where trusteeclientid is not null");

//		jdbctemplate.update( // close by 09-07-2025
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = trusteename where trusteename is not null and convert(date,maturitydate,105) = '" + DateT01 +"'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set deathdate='-' where deathdate='99999999' and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET reqntype='5'  where ifsccode like '%ICIC%' and LEN(T30_AccNo)='12' and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,  T30_finalRemarks = 'DATA ENTRY POOL', T30_Flag='N'  where  T30_Remarks != 'Ok To Process'  and reqntype in ('A','9','1') and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set \r\n"
					+ " T30_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T30_finalRemarks = 'DATA ENTRY POOL', T30_Flag='N'\r\n"
					+ " where epmac != T30_AccNo and truefasle = 'False'AND (recvd30 != '' OR recvd30 IS NOT NULL)\r\n"
					+ " AND (maturitydate != '' OR maturitydate IS NOT NULL) and DATEDIFF(DAY, CONVERT(date, recvd30, 105), \r\n"
					+ " CONVERT(date,CONVERT(date, maturitydate, 105), 23)) < 30  and convert(date,maturitydate,105)='"
					+ DateT01 + "'");

			// no mandate cases moved to data entry cases as per epmac na after oners issuse
			// wrong case on 23-08-2024 amit palta

			jdbctemplate.update(" update [payout].[dbo].[tbl_payoutfileT30] set\r\n"
					+ " T30_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T30_finalRemarks = 'DATA ENTRY POOL' , T30_Flag='N'\r\n"
					+ " where T30_AccNo is null and epmac is not null AND (recvd30 != '' OR recvd30 IS NOT NULL)  and DATEDIFF(DAY, CONVERT(date, recvd30, 105),\r\n"
					+ " CONVERT(date,CONVERT(date, maturitydate, 105), 23)) < 30\r\n"
					+ " and convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update( // change
					" UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'OK TO PROCESS',  T30_finalRemarks = 'OK TO PROCESS ONE RS', T30_Flag = 'Y' ,T30_assignto = 'System Done' WHERE  bankaccno = T30_AccNo and T30_AccNo = epmac and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update( // Change
					"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'OK TO PROCESS',  T30_finalRemarks = 'OK TO PROCESS ONE RS', T30_Flag = 'Y',T30_assignto = 'System Done' WHERE\r\n"
							+ " (bankaccno IS NOT NULL AND bankaccno != '') \r\n"
							+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL) \r\n"
							+ " AND (bankaccno = T30_AccNo)\r\n"
							+ " AND (recvd30 = '' OR recvd30 IS NULL) and remark='OK TO PROCESS'\r\n"
							+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepancy' ,\r\n"
					+ " [current_Status] = 'DISCREPANCY POOL'  , T30_finalRemarks = 'Discrepancy' , \r\n"
					+ " T30_Flag='N' , T30_assignto = 'System Done'\r\n" + " WHERE finalRemark like '%Dis%' and \r\n"
					+ " T30_AccNo = bankaccno and \r\n"
					+ " DATEDIFF(DAY, CONVERT(date, recvd30, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 30\r\n"
					+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)\r\n"
					+ " AND (bankaccno != '' AND bankaccno IS NOT NULL) \r\n" + " AND (bankaccno = T30_AccNo)\r\n"
					+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");
			// System.out.println("flag-----49");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepancy' , [current_Status] = 'DISCREPANCY POOL'  , T30_finalRemarks = 'Discrepancy' , T30_Flag='N' , T30_assignto = 'System Done'\r\n"
							+ " WHERE (finalRemark like '%Dis%' or remark like '%Dis%' )and (bankaccno IS NOT NULL AND bankaccno != '') \r\n"
							+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL) \r\n"
							+ " AND (bankaccno != '' AND bankaccno IS NOT NULL) \r\n"
							+ " AND (bankaccno = T30_AccNo) \r\n" + " AND (recvd30 = '' OR recvd30 IS NULL)\r\n"
							+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");
			// System.out.println("flag-----49");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'OK TO PROCESS',  T30_finalRemarks = 'OK TO PROCESS ONE RS',  T30_Flag = 'N' ,T30_assignto = 'System Done'  WHERE  (T30_AccNo = bankaccno)\r\n"
							+ " AND (T30_AccNo = epmac) AND (bankaccno = epmac) and (remark='Ok To Process' or finalRemark='OK TO PROCESS ONE RS') AND  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'OK TO PROCESS',  T30_finalRemarks = 'OK TO PROCESS ONE RS',  T30_Flag = 'N' ,T30_assignto = 'System Done' where (T30_AccNo = bankaccno)\r\n"
							+ " and (remark='Ok To Process' or finalRemark='OK TO PROCESS') and T30_bank_remark = 'Transaction Success' AND  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepancy' ,\r\n"
					+ " [current_Status] = 'DISCREPANCY POOL'  , T30_finalRemarks = 'Discrepancy' ,\r\n"
					+ " T30_Flag='N' , T30_assignto = 'System Done'\r\n" + " WHERE remark like '%Dis%' and \r\n"
					+ " T30_AccNo = bankaccno and remark = 'Discrepacy'\r\n"
					+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)\r\n"
					+ " AND (bankaccno != '' AND bankaccno IS NOT NULL)\r\n" + " AND (bankaccno = T30_AccNo) \r\n"
					+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'One Rs Not Found' where T30_sheet_BeneName is NULL and T30_AccNo is not null and reqntype not in ('A','9','1') and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT30] set T30_discripancyreason = discripancyreason where T30_Remarks like 'Dis%' and  convert(date,maturitydate,105) = '" + DateT01 + "'");
			// Mod30

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET [ifsccode30] = 'ICIC000' + LEFT([T30_AccNo], 4) WHERE [ifsccode30] LIKE '%ICIC%' AND [reqntype30] = '5' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks=finalRemark where finalRemark='Other than COI' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='Refer To IPRU',T30_discripancyreason='Ac No Details Mismatched' where calldesc30 is null and recvd30 is null and finalRemark='No Mandate' and [T30_AccNo] is not null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='Refer To IPRU',T30_discripancyreason='Ac No Details Mismatched' where calldesc30 is null and recvd30 is null and finalRemark='OK TO PROCESS' and [T30_AccNo]!=bankaccno  and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update("update  [payout].[dbo].[tbl_payoutfileT30] set  T30_Remarks='OK TO PROCESS' where  calldesc30 is null and recvd is null and [T30_AccNo]=bankaccno and [ifsccode30]=ifsccode and T30_onersaccno=[T30_AccNo] and onersaccno=[T30_AccNo] and  finalRemark='OK TO PROCESS' and  convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update(
					"update  [payout].[dbo].[tbl_payoutfileT30] set  T30_Remarks='OK TO PROCESS' where  calldesc30 is null and recvd30 is null and [T30_AccNo]=bankaccno and T30_onersaccno=[T30_AccNo] and onersaccno=[T30_AccNo] and  finalRemark='OK TO PROCESS' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks=finalRemark,T30_discripancyreason = discripancyreason where finalRemark like 'Dis%' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update  [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='EMP Call Log' where [recvd30] is not null and [calldesc30] is not  null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// change 03-11-2025
//			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30]  set T30_Remarks='No Mandate',[newifsc]=null where finalRemark='Discrepancy' and recvd30 is null and calldesc30 is null and [T30_AccNo] is null  and ifsccode30 is null and  convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30]  set T30_Remarks='No Mandate',[newifsc]=null where recvd30 is null and calldesc30 is null and [T30_AccNo] is null  and ifsccode30 is null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_discripancyreason=null where T30_Remarks='No Mandate' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepancy',[current_Status] = 'DISCREPANCY POOL',T30_finalRemarks = 'Discrepancy', T30_discripancyreason='Incorrect Account Number' where T30_AccNo LIKE '%[A-Za-z]%' and [recvd30] is  null and calldesc30 is null  and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update("");
		}
		// ==========================================================================================================================
		// ============================================= T30 cases
		// ============================================================
		// ==========================================================================================================================

//	else if (T_30Flag.equals("N")) {
//		
//		
////		jdbctemplate.update("insert into [payout].[dbo].[tbl_payoutfileT30]([contractno],[maturitydate],[type],[appno],[calldesc], \r\n"
////				+ " [recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[bankaccno],[mandatestatus], \r\n"
////				+ " [ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename], \r\n"
////				+ " [assigneeid],[assigneename],[clientnumber],[custfullname],[rs1name],[onersifsc],[onersaccno],[bank_status], \r\n"
////				+ " [bank_remark],[micrcode],[mergeifsc],[bankname],[branchname],[custname],[onersname],[callid],[source], \r\n"
////				+ " [subtype],[Hold_Date],[Till_Date],[Hold_Ageing],[Calltype],[recvdby],[Hold_Calldesc],[ownership], \r\n"
////				+ " [Department],[Holdflag],[kyc_name],[bankProof_Name],[appLockedDate],[len_AccNo],[current_Status], \r\n"
////				+ " [RepatFlag],[accno remark],[remark],[namediscripancy],[discripancyreason],[status],[finalRemark], \r\n"
////				+ " [assignto],[flag],[processdate],[upl_date],[upl_name], [len_IfscCode],[Bank_Proof], \r\n"
////				+ " [count], [dateflag],[epmCustnameT1],[ClientNo],[sheet_BeneName],[setdiscrepancy], \r\n"
////				+ " [nrenro],[SheetUplDate],[finaldisreason],[updateflag],[PayinPayoutRemark])\r\n"
////				+ " SELECT [contractno],[maturitydate],[type],[appno],[calldesc], \r\n"
////				+ " [recvd],[epmac],[truefasle],[mandaterefno],[reqntype],[effectivedate],[bankacc],[bankaccno],[mandatestatus], \r\n"
////				+ " [ifsccode],[newifsc],[type1],[mode],[nmcode],[deathdate],[srcebus],[trusteeclientid],[trusteename], \r\n"
////				+ " [assigneeid],[assigneename],[clientnumber],[custfullname],[rs1name],[onersifsc],[onersaccno],[bank_status], \r\n"
////				+ " [bank_remark],[micrcode],[mergeifsc],[bankname],[branchname],[custname],[onersname],[callid],[source], \r\n"
////				+ " [subtype],[Hold_Date],[Till_Date],[Hold_Ageing],[Calltype],[recvdby],[Hold_Calldesc],[ownership], \r\n"
////				+ " [Department],[Holdflag],[kyc_name],[bankProof_Name],[appLockedDate],[len_AccNo],[current_Status], \r\n"
////				+ " [RepatFlag],[accno remark],[remark],[namediscripancy],[discripancyreason],[status],[finalRemark],[assignto], \r\n"
////				+ " [flag],[processdate],[upl_date],[upl_name],[len_IfscCode],[Bank_Proof], [count],[dateflag],[epmCustnameT1],[ClientNo],[sheet_BeneName],[setdiscrepancy], \r\n"
////				+ " [nrenro],[SheetUplDate],[finaldisreason],[updateflag],[PayinPayoutRemark] FROM [payout].[dbo].[payoutfileDuplicate] \r\n"
////				+ " where convert(date,maturitydate,105)='"+ DateT01 +"'");
//		
//		jdbctemplate.update("INSERT INTO  [payout].[dbo].[tbl_payoutfileT30] (\r\n"
//				+ "    contractno, maturitydate, type, appno, calldesc, recvd, epmac, truefasle, mandaterefno, \r\n"
//				+ "    reqntype, effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1, \r\n"
//				+ "    mode, nmcode, deathdate, srcebus, trusteeclientid, trusteename, assigneeid, assigneename, \r\n"
//				+ "    clientnumber, custfullname, rs1name, onersifsc, onersaccno, bank_status, bank_remark, \r\n"
//				+ "    micrcode, mergeifsc, bankname, branchname, custname, onersname, callid, source, subtype, \r\n"
//				+ "    Hold_Date, Till_Date, Hold_Ageing, Calltype, recvdby, Hold_Calldesc, ownership, Department, \r\n"
//				+ "    Holdflag, kyc_name, bankProof_Name, appLockedDate, len_AccNo, current_Status, RepatFlag, \r\n"
//				+ "    remark, namediscripancy, discripancyreason, status, finalRemark, assignto, \r\n"
//				+ "    flag, processdate, upl_date, upl_name, T04_finalRemarks, T04_ProcessDate, T04_Flag, \r\n"
//				+ "    T04_assignto, len_IfscCode, Bank_Proof, T04_DueDate, T04_Remarks, T01_finalRemarks, \r\n"
//				+ "    T01_ProcessDate, T01_Flag, T01_assignto, T01_Remarks, T04_discripancyreason, \r\n"
//				+ "    T01_discripancyreason, T04_KYCName, T04_bankProof_Name, T04_namediscripancy, T01_KYCName, \r\n"
//				+ "    T01_bankProof_Name, T01_namediscripancy, T04_AccNo, count, T01_AccNo, dateflag, \r\n"
//				+ "    epmCustnameT1, ClientNo, sheet_BeneName, setdiscrepancy, nrenro, SheetUplDate, \r\n"
//				+ "    finaldisreason, updateflag, PayinPayoutRemark, T04_sheet_BeneName, T04_onersaccno, \r\n"
//				+ "    T04_bank_status, T04_bank_remark, T04_SheetUplDate, T04_onersifsc, mandate_flag, \r\n"
//				+ "    cpdEleFlag, T90_AccNo, T90_assignto, T90_bank_remark, T90_bank_status, T90_bankProof_Name, \r\n"
//				+ "    T90_discripancyreason, T90_DueDate, T90_finalRemarks, T90_Flag, T90_KYCName, \r\n"
//				+ "    T90_namediscripancy, T90_onersaccno, T90_onersifsc, T90_ProcessDate, T90_Remarks, \r\n"
//				+ "    T90_sheet_BeneName, T90_SheetUplDate, detachment_status, detachment_done_flag, \r\n"
//				+ "    MakerCheckerStatus, checkername, Tagging, Contract_Status, productcode, statcode, \r\n"
//				+ "    bank_details_remark_Mandate, jobDate, attachDetachStatus\r\n"
//				+ ")\r\n"
//				+ "SELECT \r\n"
//				+ "    contractno, maturitydate, type, appno, calldesc, recvd, epmac, truefasle, mandaterefno, \r\n"
//				+ "    reqntype, effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1, \r\n"
//				+ "    mode, nmcode, deathdate, srcebus, trusteeclientid, trusteename, assigneeid, assigneename, \r\n"
//				+ "    clientnumber, custfullname, rs1name, onersifsc, onersaccno, bank_status, bank_remark, \r\n"
//				+ "    micrcode, mergeifsc, bankname, branchname, custname, onersname, callid, source, subtype, \r\n"
//				+ "    Hold_Date, Till_Date, Hold_Ageing, Calltype, recvdby, Hold_Calldesc, ownership, Department, \r\n"
//				+ "    Holdflag, kyc_name, bankProof_Name, appLockedDate, len_AccNo, current_Status, RepatFlag, \r\n"
//				+ "     remark, namediscripancy, discripancyreason, status, finalRemark, assignto, \r\n"
//				+ "    flag, processdate, upl_date, upl_name, T04_finalRemarks, T04_ProcessDate, T04_Flag, \r\n"
//				+ "    T04_assignto, len_IfscCode, Bank_Proof, T04_DueDate, T04_Remarks, T01_finalRemarks, \r\n"
//				+ "    T01_ProcessDate, T01_Flag, T01_assignto, T01_Remarks, T04_discripancyreason, \r\n"
//				+ "    T01_discripancyreason, T04_KYCName, T04_bankProof_Name, T04_namediscripancy, T01_KYCName, \r\n"
//				+ "    T01_bankProof_Name, T01_namediscripancy, T04_AccNo, count, T01_AccNo, dateflag, \r\n"
//				+ "    epmCustnameT1, ClientNo, sheet_BeneName, setdiscrepancy, nrenro, SheetUplDate, \r\n"
//				+ "    finaldisreason, updateflag, PayinPayoutRemark, T04_sheet_BeneName, T04_onersaccno, \r\n"
//				+ "    T04_bank_status, T04_bank_remark, T04_SheetUplDate, T04_onersifsc, mandate_flag, \r\n"
//				+ "    cpdEleFlag, T90_AccNo, T90_assignto, T90_bank_remark, T90_bank_status, T90_bankProof_Name, \r\n"
//				+ "    T90_discripancyreason, T90_DueDate, T90_finalRemarks, T90_Flag, T90_KYCName, \r\n"
//				+ "    T90_namediscripancy, T90_onersaccno, T90_onersifsc, T90_ProcessDate, T90_Remarks, \r\n"
//				+ "    T90_sheet_BeneName, T90_SheetUplDate, detachment_status, detachment_done_flag, \r\n"
//				+ "    MakerCheckerStatus, checkername, Tagging, Contract_Status, productcode, statcode, \r\n"
//				+ "    bank_details_remark_Mandate, jobDate, attachDetachStatus\r\n"
//				+ "    FROM  [payout].[dbo].[tbl_payoutfileT90] where convert(date,maturitydate,105)='"+ DateT01 +"'");
//
//		
//		
//		jdbctemplate.update(
//			"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[basic_dT30] b where a.contractno=b.contractno");
//
//	
//	jdbctemplate.update(
//			"update a set a.calldesc = b.calldesc,a.recvd = b.recvdate from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[EPMT30] b where b.flag='Y' and a.contractno=b.policyno");
//	
//	
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set [epmac] = (select TOP 1 CASE when CHARINDEX('Account NO:',calldesc)> 0 then REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA' end from [payout].[dbo].[tbl_payoutfileT30] acc where tbl_payoutfileT30.contractno = acc.contractno) ");
//	
//	jdbctemplate.update(
//			"UPDATE pf SET pf.[epmac] = CASE WHEN CHARINDEX('Account NO:', acc.calldesc) > 0 THEN REVERSE(LEFT(REVERSE(acc.calldesc), CHARINDEX(':', REVERSE(acc.calldesc)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[tbl_payoutfileT30] pf INNER JOIN [payout].[dbo].[tbl_payoutfileT30] acc ON pf.contractno = acc.contractno WHERE pf.epmac IS NULL");
//
//	jdbctemplate.update(
//			"update a set a.mandaterefno=b.mandateref,a.reqntype=b.reqntype,a.effectivedate=b.effdate,a.bankacc=b.bankacc,a.T30_AccNo=b.modify_banckAccNo,a.mandatestatus=b.mandatestatus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR1T30] b where a.contractno=b.contractno and b.flag='Y'");
//
//	jdbctemplate.update(
//			"update a set a.mandaterefno = b.mandateref from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.mandaterefno is null");
//	
//	jdbctemplate.update(
//			"update a set a.effectivedate = b.effdate from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.effectivedate is null");
//	
//	jdbctemplate.update(
//			"update a set a.bankacc = b.bankkey from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.bankacc is null");
//	
//	jdbctemplate.update(
//			"update a set a.T30_AccNo = b.modify_banckAccNo from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.T30_AccNo is null");
//	
//	jdbctemplate.update(
//			"update a set a.mandatestatus = b.mandatestatus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[payinpayoutdetailsR2T30] b where a.contractno=b.chdrnum and a.mandatestatus is null");
//
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo = replace(T30_AccNo,' ', '') where T30_AccNo is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_AccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([T30_AccNo], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T30_AccNo is NOT NULL");
//
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set [accno remark] = 'Epm Acc' where truefasle = 'True'");
//
//	jdbctemplate.update(
//			"update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[onersconso] b where a.T30_AccNo=b.accountno and  convert(date,maturitydate,105) = '" +DateT01 +"'");
//	
//	jdbctemplate.update(
//			"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code and  convert(date,maturitydate,105) = '" + DateT01 + "'");
//	
//	
//	jdbctemplate.update(
//			"update a set a.nmcode = b.NM_Code from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode=b.ifscCode and  convert(date,maturitydate,105) = '" + DateT01 +"'");
//	
//	jdbctemplate.update(
//			"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code] and  convert(date,maturitydate,105) = '" + DateT01 +"'");
//
//	
//	jdbctemplate.update(
//			"update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and  convert(date,maturitydate,105) = '"+ DateT01 +"'");
//	
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set ifsccode = newifsc  where newifsc is not null and  convert(date,maturitydate,105) = '"+ DateT01 + "'");
//	
//	jdbctemplate.update(
//			"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR1T30] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '" + DateT01 +"'");
// 	
//	jdbctemplate.update(
//			"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR4T30] b where a.contractno=b.chdrnum and  convert(date,maturitydate,105) = '" + DateT01 + "'");
//	
//	jdbctemplate.update(
//			"update a set a.trusteename = b.custfullname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR5T30] b where a.trusteeclientid=b.clientnumber and  convert(date,maturitydate,105) = '" + DateT01 + "'");
//	
//	jdbctemplate.update(
//			"update a set a.assigneeid = b.clntnum from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR2T30] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '"+DateT01 +"'");
//	
//	
//	jdbctemplate.update(
//			"update a set a.assigneename = b.custfullname from [payout].[dbo].[tbl_payoutfileT30] a,[payout].[dbo].[glregqueryR3T30] b where a.assigneeid=b.clientnumber and  convert(date,maturitydate,105) = '" +DateT01 +"'");
//
//	//================================================== sheetkraft ================================
//	
//	jdbctemplate.update("update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");
//	
//	
//	jdbctemplate.update(
//			"UPDATE a SET a.T30_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT30] a");
//
//	jdbctemplate.update(
//			"UPDATE a SET a.T30_sheet_BeneName = b.Bene_Name, a.T30_onersaccno=b.CREDIT_ACCOUNT_NO,a.T30_onersifsc=b.IFSC_CODE,a.T30_bank_status=b.CURRENT_STATUS,a.T30_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT30] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T30_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T30_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");
//	
//	//=====================================================================
//
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname= replace(custfullname,' ', '') , T30_sheet_BeneName = replace(T30_sheet_BeneName,' ', '') where custfullname is NOT NULL and T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" +  DateT01 +"'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 +"'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] SET custfullname = custname  where custfullname is NULL  and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 + "'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 + "'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(T30_sheet_BeneName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 + "'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = SUBSTRING(T30_sheet_BeneName,4,LEN(T30_sheet_BeneName)-1) where (T30_sheet_BeneName like 'mrs%') and T30_sheet_BeneName is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = SUBSTRING(T30_sheet_BeneName,3,LEN(T30_sheet_BeneName)-1) where (T30_sheet_BeneName like 'mr%' OR T30_sheet_BeneName like 'ms%') and T30_sheet_BeneName is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,3,LEN(custfullname)-1) where (custfullname like 'mr%' OR custfullname like 'ms%') and custfullname is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = SUBSTRING(T30_sheet_BeneName,5,LEN(T30_sheet_BeneName)-1) where (T30_sheet_BeneName like 'miss%') and T30_sheet_BeneName is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = SUBSTRING(custfullname,5,LEN(custfullname)-1) where (custfullname like 'miss%') and custfullname is NOT NULL");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname= replace(custfullname,' ', '') , T30_sheet_BeneName = replace(T30_sheet_BeneName,' ', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" +  DateT01 +"'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname= replace(custfullname,' ', '') , T30_sheet_BeneName = replace(T30_sheet_BeneName,' ', '') where T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" +  DateT01 +"'");		
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = LOWER(custfullname)  where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"+ DateT01 +"'");
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_sheet_BeneName = LOWER(T30_sheet_BeneName) where T30_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"+ DateT01 +"'");
//			
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks='No Mandate Found' ,T30_finalRemarks='No Mandate Found' , T30_Flag = 'Y' where  T30_AccNo is null and convert(date,maturitydate,105) = '"+ DateT01 +"'");
//	
//	jdbctemplate.update(
//			"UPDATE [payout].[dbo].[tbl_payoutfileT30] \r\n"
//			+ "SET T30_Remarks = 'Ok To Process',\r\n"
//			+ "[current_Status] = 'REONE DONE',\r\n"
//			+ "T30_finalRemarks = 'OK TO PROCESS ONE RS',\r\n"
//			+ "T30_Flag = 'N',\r\n"
//			+ "T30_assignto = 'System Done'\r\n"
//			+ "WHERE\r\n"
//			+ "T30_AccNo = bankaccno \r\n"
//			+ "AND remark = 'OK TO PROCESS'\r\n"
//			+ "AND (recvd != '' OR recvd IS NOT NULL)\r\n"
//			+ "AND (maturitydate != '' OR maturitydate IS NOT NULL)\r\n"
//			+ "AND DATEDIFF(DAY, CONVERT(date, recvd, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 90\r\n"
//			+ "AND CONVERT(DATE, maturitydate, 105) = '"+ DateT01 +"'");
//
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30]  SET T30_Remarks = 'Ok To Process',  T30_finalRemarks = 'OK TO PROCESS ONE RS' , T30_assignto = 'System Done' where T30_AccNo = epmac and custfullname =  T30_sheet_BeneName and T30_bank_remark = 'Transaction Success'  and  convert(date,maturitydate,105)='"+ DateT01 +"'");
//	
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Ok To Process' , [current_Status] = 'REONE DONE'  , T30_finalRemarks = 'OK TO PROCESS ONE RS' , T30_Flag='N' , T30_assignto = 'System Done' where T30_AccNo = bankaccno and remark = 'OK TO PROCESS' and recvd is null  and convert(date,maturitydate,105)='"+ DateT01 +"'");
//
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30]  SET T30_Remarks = 'Ok To Process',T30_Flag='N' ,  T30_finalRemarks = 'OK TO PROCESS ONE RS' , T30_assignto = 'System Done' where custfullname =  T30_sheet_BeneName and T30_bank_remark = 'Transaction Success' and  convert(date,maturitydate,105)='"+ DateT01 +"'");
//
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks= 'One Rs Not Found' , T30_Remarks = 'One Rs Not Found' , T30_Flag='N' , T30_assignto = 'System Done' where T30_sheet_BeneName IS NULL and T30_AccNo is not null and  convert(date,maturitydate,105)='"+ DateT01 +"'");
//
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set truefasle = 'True' where epmac=T30_AccNo");
//
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set truefasle = 'False' where epmac!=T30_AccNo");
//
//	
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks= 'One Rs Not Found' ,T30_Remarks = 'One Rs Not Found' where T30_sheet_BeneName is NULL and T30_Remarks is null  and convert(date,maturitydate,105) = '"
//					+ DateT01 + "'");
//
//		
//	 
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks= 'Need To Be Check', T30_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T30_Flag='N'  where T30_sheet_BeneName='NA' and T30_Remarks is null  and convert(date,maturitydate,105)='"
//					+ DateT01 + "'");
//		
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks= 'Partial OK' , T30_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T30_Flag='N'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T30_sheet_BeneName,LEN(T30_sheet_BeneName)-5,LEN(T30_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T30_sheet_BeneName,0,7) or SUBSTRING(T30_sheet_BeneName,0,LEN(T30_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T30_Remarks is null and convert(date,maturitydate,105)='"+ DateT01 + "'");
//	
//		jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks= 'Need To Be Check', T30_Remarks = 'Need To Be Check' , T30_Flag='N'  , [current_Status] = 'REONE PENDING' where custfullname != LOWER(T30_sheet_BeneName) and T30_Remarks is null and convert(date,maturitydate,105)='"+ DateT01 + "'");
//
//		//===========================new query need to check 12-02-2024====================================
//		
//		jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks= 'Need To Be Check', T30_Remarks = 'Need To Be Check' , T30_Flag='N'  , [current_Status] = 'REONE PENDING' where LEFT(custfullname, 1) != LEFT(T30_sheet_BeneName, 1) and custfullname != LOWER(T30_sheet_BeneName) and T30_Remarks != 'Ok To Process' and  convert(date,maturitydate,105)='"+ DateT01 + "'");
//
//		
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set clientnumber = trusteeclientid where trusteeclientid is not null");
//		
//		jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set custfullname = trusteename where trusteename is not null and convert(date,maturitydate,105) = '" + DateT01 +"'");
//	
//		
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set deathdate='-' where deathdate='99999999' and convert(date,maturitydate,105) = '" + DateT01 +"'");
//
//
//	jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT30] SET reqntype='5'  where ifsccode like '%ICIC%' and LEN(T30_AccNo)='12' and convert(date,maturitydate,105) = '"+ DateT01 +"'");
//
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set  T30_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,  T30_finalRemarks = 'DATA ENTRY POOL', T30_Flag='N'  where  T30_Remarks != 'Ok To Process'  and reqntype in ('A','9','1') and convert(date,maturitydate,105)='"+ DateT01 +"'");
//
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set \r\n"
//			+ "T30_Remarks = 'DataEntryPool' ,  current_Status = 'DATA ENTRY POOL' ,\r\n"
//			+ "T30_finalRemarks = 'DATA ENTRY POOL', T30_Flag='N'\r\n"
//			+ "where epmac != T30_AccNo and truefasle = 'False'AND (recvd != '' OR recvd IS NOT NULL) \r\n"
//			+ "AND (maturitydate != '' OR maturitydate IS NOT NULL) and DATEDIFF(DAY, CONVERT(date, recvd, 105), \r\n"
//			+ "CONVERT(date,CONVERT(date, maturitydate, 105), 23)) < 90  and convert(date,maturitydate,105)='"+ DateT01 +"'");
//	
//	// no mandate cases moved to data entry cases as per epmac na after oners issuse wrong case on 23-08-2024 amit palta
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set\r\n"
//			+ "T30_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
//			+ "T30_finalRemarks = 'DATA ENTRY POOL' , T30_Flag='N'\r\n"
//			+ "where T30_AccNo is null and epmac is not null AND (recvd != '' OR recvd IS NOT NULL)  and DATEDIFF(DAY, CONVERT(date, recvd, 105),\r\n"
//			+ "CONVERT(date,CONVERT(date, maturitydate, 105), 23)) < 90\r\n"
//			+ "and convert(date,maturitydate,105)='"+ DateT01 +"'");
//
//	jdbctemplate.update(
//			"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'Ok To Process',  T30_finalRemarks = 'OK TO PROCESS ONE RS', T30_Flag = 'Y' ,T30_assignto = 'System Done' WHERE  bankaccno = T30_AccNo and T30_AccNo = epmac and convert(date,maturitydate,105) = '"+ DateT01 + "'");
//	
//	jdbctemplate.update(
//			"UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'Ok To Process',  T30_finalRemarks = 'OK TO PROCESS ONE RS', T30_Flag = 'Y',T30_assignto = 'System Done' WHERE\r\n"
//			+ "(bankaccno IS NOT NULL AND bankaccno != '') \r\n"
//			+ "AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL) \r\n"
//			+ "AND (bankaccno = T30_AccNo)\r\n"
//			+ "AND (recvd = '' OR recvd IS NULL)\r\n"
//			+ "AND convert(date,maturitydate,105) = '"+ DateT01 + "'");
//	
//		jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepacy' ,\r\n"
//				+ "[current_Status] = 'DISCREPANCY POOL'  , T30_finalRemarks = 'Discrepacy' , \r\n"
//				+ "T30_Flag='N' , T30_assignto = 'System Done' \r\n"
//				+ "WHERE finalRemark like '%Dis%' and \r\n"
//				+ "T30_AccNo = bankaccno and \r\n"
//				+ "DATEDIFF(DAY, CONVERT(date, recvd, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 90\r\n"
//				+ "AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)\r\n"
//				+ "AND (bankaccno != '' AND bankaccno IS NOT NULL) \r\n"
//				+ "AND (bankaccno = T30_AccNo)\r\n"
//				+ "AND convert(date,maturitydate,105) = '"+ DateT01 +"'"); 
//	//System.out.println("flag-----49");
//	
//	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepacy' , [current_Status] = 'DISCREPANCY POOL'  , T30_finalRemarks = 'Discrepacy' , T30_Flag='N' , T30_assignto = 'System Done' \r\n"
//			+ "WHERE (finalRemark like '%Dis%' or remark like '%Dis%' )and (bankaccno IS NOT NULL AND bankaccno != '') \r\n"
//			+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)  \r\n"
//			+ " AND (bankaccno != '' AND bankaccno IS NOT NULL)  \r\n"
//			+ " AND (bankaccno = T30_AccNo) \r\n"
//			+ " AND (recvd = '' OR recvd IS NULL)\r\n"
//			+ " AND convert(date,maturitydate,105) = '"+ DateT01 +"'"); 
//	//System.out.println("flag-----49");
//	
//	jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'Ok To Process',  T30_finalRemarks = 'OK TO PROCESS ONE RS',  T30_Flag = 'N' ,T30_assignto = 'System Done'  WHERE  (T30_AccNo = bankaccno)\r\n"
//				+ "AND (T30_AccNo = epmac) AND (bankaccno = epmac) and (remark='Ok To Process' or finalRemark='OK TO PROCESS ONE RS') AND  convert(date,maturitydate,105)='"+ DateT01 + "'");
//	
//	jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT30] SET T30_Remarks = 'Ok To Process',  T30_finalRemarks = 'OK TO PROCESS ONE RS',  T30_Flag = 'N' ,T30_assignto = 'System Done' where (T30_AccNo = bankaccno) \r\n"
//				+ " and (remark='Ok To Process' or finalRemark='OK TO PROCESS') and T30_bank_remark = 'Transaction Success' AND  convert(date,maturitydate,105)='"+ DateT01 + "'");
//	
// 	jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT30] set T30_Remarks = 'Discrepacy' , \r\n"
// 			+ "[current_Status] = 'DISCREPANCY POOL'  , T30_finalRemarks = 'Discrepacy' ,\r\n"
// 			+ "T30_Flag='N' , T30_assignto = 'System Done'\r\n"
// 			+ "WHERE remark like '%Dis%' and \r\n"
// 			+ "T30_AccNo = bankaccno and remark = 'Discrepacy' \r\n"
// 			+ "AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)\r\n"
// 			+ "AND (bankaccno != '' AND bankaccno IS NOT NULL) \r\n"
// 			+ "AND (bankaccno = T30_AccNo) \r\n"
// 			+ "AND convert(date,maturitydate,105) = '"+ DateT01 +"'"); 
//	
//	jdbctemplate.update(
//			"update [payout].[dbo].[tbl_payoutfileT30] set T30_finalRemarks = 'One Rs Not Found' , T30_Remarks = 'One Rs Not Found' where T30_sheet_BeneName is NULL and T30_AccNo is not null and reqntype not in ('A','9','1') and convert(date,maturitydate,105) = '"
//					+ DateT01 + "'");
// 	 
//	} 

//==========================================================================================================================		
//=============================================		T30 cases END	============================================================
//==========================================================================================================================		

//==========================================================================================================================		
//=============================================		T04 cases 	============================================================
//==========================================================================================================================		

		else if (T_04Flag.equals("N")) {


//			jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_payoutfileT04] (\r\n"
//					+ "    contractno, maturitydate,ifsccode30, type, appno, calldesc, recvd, epmac, truefasle, mandaterefno,\r\n"
//					+ "    reqntype, effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1,\r\n"
//					+ "    mode, nmcode, deathdate, srcebus, trusteeclientid, trusteename, assigneeid, assigneename,\r\n"
//					+ "    clientnumber, custfullname, rs1name, onersifsc, onersaccno, bank_status, bank_remark,\r\n"
//					+ "    micrcode, mergeifsc, bankname, branchname, custname, onersname, callid, source, subtype,\r\n"
//					+ "    Hold_Date, Till_Date, Hold_Ageing, Calltype, recvdby, Hold_Calldesc, ownership, Department,\r\n"
//					+ "    Holdflag, kyc_name, bankProof_Name, appLockedDate, len_AccNo, current_Status, RepatFlag,\r\n"
//					+ "    remark, namediscripancy, discripancyreason, status, finalRemark, assignto,\r\n"
//					+ "    flag, processdate, upl_date, upl_name, T04_finalRemarks, T04_ProcessDate, T04_Flag,\r\n"
//					+ "    T04_assignto, len_IfscCode, Bank_Proof, T04_DueDate, T04_Remarks, T01_finalRemarks,\r\n"
//					+ "    T01_ProcessDate, T01_Flag, T01_assignto, T01_Remarks, T04_discripancyreason,\r\n"
//					+ "    T01_discripancyreason, T04_KYCName, T04_bankProof_Name, T04_namediscripancy, T01_KYCName,\r\n"
//					+ "    T01_bankProof_Name, T01_namediscripancy, T04_AccNo, count, T01_AccNo, dateflag,\r\n"
//					+ "    epmCustnameT1, ClientNo, sheet_BeneName, setdiscrepancy, nrenro, SheetUplDate,\r\n"
//					+ "    finaldisreason, updateflag, PayinPayoutRemark, T04_sheet_BeneName, T04_onersaccno,\r\n"
//					+ "    T04_bank_status, T04_bank_remark, T04_SheetUplDate, T04_onersifsc, mandate_flag,\r\n"
//					+ "    cpdEleFlag, T90_AccNo, T90_assignto, T90_bank_remark, T90_bank_status, T90_bankProof_Name,\r\n"
//					+ "    T90_discripancyreason, T90_DueDate, T90_finalRemarks, T90_Flag, T90_KYCName,\r\n"
//					+ "    T90_namediscripancy, T90_onersaccno, T90_onersifsc, T90_ProcessDate, T90_Remarks,\r\n"
//					+ "    T90_sheet_BeneName, T90_SheetUplDate, T30_AccNo, T30_assignto, T30_bank_remark, T30_bank_status, \r\n"
//					+ "    T30_bankProof_Name, T30_discripancyreason, T30_DueDate, T30_finalRemarks, T30_Flag, \r\n"
//					+ "    T30_KYCName, T30_namediscripancy, T30_onersaccno, T30_onersifsc, T30_ProcessDate, T30_Remarks,\r\n"
//					+ "    T30_sheet_BeneName, T30_SheetUplDate, detachment_status, detachment_done_flag,\r\n"
//					+ "    MakerCheckerStatus, checkername, Tagging, Contract_Status, productcode, statcode,\r\n"
//					+ "    bank_details_remark_Mandate, jobDate, attachDetachStatus,calldesc30,recvd30\r\n" + ")\r\n"
//					+ "SELECT \r\n"
//					+ "    contractno, maturitydate,ifsccode30,type, appno, calldesc, recvd, epmac, truefasle, mandaterefno,\r\n"
//					+ "    reqntype, effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1,\r\n"
//					+ "    mode, nmcode, deathdate, srcebus, trusteeclientid, trusteename, assigneeid, assigneename,\r\n"
//					+ "    clientnumber, custfullname, rs1name, onersifsc, onersaccno, bank_status, bank_remark,\r\n"
//					+ "    micrcode, mergeifsc, bankname, branchname, custname, onersname, callid, source, subtype,\r\n"
//					+ "    Hold_Date, Till_Date, Hold_Ageing, Calltype, recvdby, Hold_Calldesc, ownership, Department,\r\n"
//					+ "    Holdflag, kyc_name, bankProof_Name, appLockedDate, len_AccNo, current_Status, RepatFlag,\r\n"
//					+ "    remark, namediscripancy, discripancyreason, status, finalRemark, assignto,\r\n"
//					+ "    flag, processdate, upl_date, upl_name, T04_finalRemarks, T04_ProcessDate, T04_Flag,\r\n"
//					+ "    T04_assignto, len_IfscCode, Bank_Proof, T04_DueDate, T04_Remarks, T01_finalRemarks,\r\n"
//					+ "    T01_ProcessDate, T01_Flag, T01_assignto, T01_Remarks, T04_discripancyreason,\r\n"
//					+ "    T01_discripancyreason, T04_KYCName, T04_bankProof_Name, T04_namediscripancy, T01_KYCName,\r\n"
//					+ "    T01_bankProof_Name, T01_namediscripancy, T04_AccNo, count, T01_AccNo, dateflag,\r\n"
//					+ "    epmCustnameT1, ClientNo, sheet_BeneName, setdiscrepancy, nrenro, SheetUplDate,\r\n"
//					+ "    finaldisreason, updateflag, PayinPayoutRemark, T04_sheet_BeneName, T04_onersaccno,\r\n"
//					+ "    T04_bank_status, T04_bank_remark, T04_SheetUplDate, T04_onersifsc, mandate_flag,\r\n"
//					+ "    cpdEleFlag, T90_AccNo, T90_assignto, T90_bank_remark, T90_bank_status, T90_bankProof_Name,\r\n"
//					+ "    T90_discripancyreason, T90_DueDate, T90_finalRemarks, T90_Flag, T90_KYCName,\r\n"
//					+ "    T90_namediscripancy, T90_onersaccno, T90_onersifsc, T90_ProcessDate, T90_Remarks,\r\n"
//					+ "    T90_sheet_BeneName, T90_SheetUplDate, T30_AccNo, T30_assignto, T30_bank_remark, T30_bank_status, \r\n"
//					+ "    T30_bankProof_Name, T30_discripancyreason, T30_DueDate, T30_finalRemarks, T30_Flag, \r\n"
//					+ "    T30_KYCName, T30_namediscripancy, T30_onersaccno, T30_onersifsc, T30_ProcessDate, T30_Remarks,\r\n"
//					+ "    T30_sheet_BeneName, T30_SheetUplDate, detachment_status, detachment_done_flag,\r\n"
//					+ "    MakerCheckerStatus, checkername, Tagging, Contract_Status, productcode, statcode,\r\n"
//					+ "    bank_details_remark_Mandate, jobDate, attachDetachStatus,calldesc30,recvd30\r\n"
//					+ "FROM [payout].[dbo].[tbl_payoutfileT30] c\r\n" + "WHERE NOT EXISTS (\r\n" + "SELECT 1 \r\n"
//					+ "FROM [payout].[dbo].[tbl_payoutfileT04] s \r\n" + "WHERE s.contractno = c.contractno \r\n"
//					+ "AND TRY_CONVERT(date,maturitydate,105) != '" + DateT01 + "'  ) \r\n" + "and\r\n"
//					+ "TRY_CONVERT(DATE, maturitydate, 105) = '" + DateT01 + "'");
//			
//			

			
			jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_payoutfileT04] (\r\n"
					+ "    contractno, maturitydate,ifsccode30, type, appno, calldesc, recvd, epmac, truefasle, mandaterefno,\r\n"
					+ "    reqntype, effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1,\r\n"
					+ "    mode, nmcode, deathdate, srcebus, trusteeclientid, trusteename, assigneeid, assigneename,\r\n"
					+ "    clientnumber, custfullname, rs1name, onersifsc, onersaccno, bank_status, bank_remark,\r\n"
					+ "    micrcode, mergeifsc, bankname, branchname, custname, onersname, callid, source, subtype,\r\n"
					+ "    Hold_Date, Till_Date, Hold_Ageing, Calltype, recvdby, Hold_Calldesc, ownership, Department,\r\n"
					+ "    Holdflag, kyc_name, bankProof_Name, appLockedDate, len_AccNo, current_Status, RepatFlag,\r\n"
					+ "    remark, namediscripancy, discripancyreason, status, finalRemark, assignto,\r\n"
					+ "    flag, processdate, upl_date, upl_name, T04_finalRemarks, T04_ProcessDate, T04_Flag,\r\n"
					+ "    T04_assignto, len_IfscCode, Bank_Proof, T04_DueDate, T04_Remarks, T01_finalRemarks,\r\n"
					+ "    T01_ProcessDate, T01_Flag, T01_assignto, T01_Remarks, T04_discripancyreason,\r\n"
					+ "    T01_discripancyreason, T04_KYCName, T04_bankProof_Name, T04_namediscripancy, T01_KYCName,\r\n"
					+ "    T01_bankProof_Name, T01_namediscripancy, T04_AccNo, count, T01_AccNo, dateflag,\r\n"
					+ "    epmCustnameT1, ClientNo, sheet_BeneName, setdiscrepancy, nrenro, SheetUplDate,\r\n"
					+ "    finaldisreason, updateflag, PayinPayoutRemark, T04_sheet_BeneName, T04_onersaccno,\r\n"
					+ "    T04_bank_status, T04_bank_remark, T04_SheetUplDate, T04_onersifsc, mandate_flag,\r\n"
					+ "    cpdEleFlag, T90_AccNo, T90_assignto, T90_bank_remark, T90_bank_status, T90_bankProof_Name,\r\n"
					+ "    T90_discripancyreason, T90_DueDate, T90_finalRemarks, T90_Flag, T90_KYCName,\r\n"
					+ "    T90_namediscripancy, T90_onersaccno, T90_onersifsc, T90_ProcessDate, T90_Remarks,\r\n"
					+ "    T90_sheet_BeneName, T90_SheetUplDate, T30_AccNo, T30_assignto, T30_bank_remark, T30_bank_status, \r\n"
					+ "    T30_bankProof_Name, T30_discripancyreason, T30_DueDate, T30_finalRemarks, T30_Flag, \r\n"
					+ "    T30_KYCName, T30_namediscripancy, T30_onersaccno, T30_onersifsc, T30_ProcessDate, T30_Remarks,\r\n"
					+ "    T30_sheet_BeneName, T30_SheetUplDate, detachment_status, detachment_done_flag,\r\n"
					+ "    MakerCheckerStatus, checkername, Tagging, Contract_Status, productcode, statcode,\r\n"
					+ "    bank_details_remark_Mandate, jobDate, attachDetachStatus,calldesc30,recvd30\r\n" + ")\r\n"
					+ "SELECT \r\n"
					+ "    contractno, maturitydate,ifsccode30,type, appno, calldesc, recvd, epmac, truefasle, mandaterefno,\r\n"
					+ "    reqntype, effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1,\r\n"
					+ "    mode, nmcode, deathdate, srcebus, trusteeclientid, trusteename, assigneeid, assigneename,\r\n"
					+ "    clientnumber, custfullname, rs1name, onersifsc, onersaccno, bank_status, bank_remark,\r\n"
					+ "    micrcode, mergeifsc, bankname, branchname, custname, onersname, callid, source, subtype,\r\n"
					+ "    Hold_Date, Till_Date, Hold_Ageing, Calltype, recvdby, Hold_Calldesc, ownership, Department,\r\n"
					+ "    Holdflag, kyc_name, bankProof_Name, appLockedDate, len_AccNo, current_Status, RepatFlag,\r\n"
					+ "    remark, namediscripancy, discripancyreason, status, finalRemark, assignto,\r\n"
					+ "    flag, processdate, upl_date, upl_name, T04_finalRemarks, T04_ProcessDate, T04_Flag,\r\n"
					+ "    T04_assignto, len_IfscCode, Bank_Proof, T04_DueDate, T04_Remarks, T01_finalRemarks,\r\n"
					+ "    T01_ProcessDate, T01_Flag, T01_assignto, T01_Remarks, T04_discripancyreason,\r\n"
					+ "    T01_discripancyreason, T04_KYCName, T04_bankProof_Name, T04_namediscripancy, T01_KYCName,\r\n"
					+ "    T01_bankProof_Name, T01_namediscripancy, T04_AccNo, count, T01_AccNo, dateflag,\r\n"
					+ "    epmCustnameT1, ClientNo, sheet_BeneName, setdiscrepancy, nrenro, SheetUplDate,\r\n"
					+ "    finaldisreason, updateflag, PayinPayoutRemark, T04_sheet_BeneName, T04_onersaccno,\r\n"
					+ "    T04_bank_status, T04_bank_remark, T04_SheetUplDate, T04_onersifsc, mandate_flag,\r\n"
					+ "    cpdEleFlag, T90_AccNo, T90_assignto, T90_bank_remark, T90_bank_status, T90_bankProof_Name,\r\n"
					+ "    T90_discripancyreason, T90_DueDate, T90_finalRemarks, T90_Flag, T90_KYCName,\r\n"
					+ "    T90_namediscripancy, T90_onersaccno, T90_onersifsc, T90_ProcessDate, T90_Remarks,\r\n"
					+ "    T90_sheet_BeneName, T90_SheetUplDate, T30_AccNo, T30_assignto, T30_bank_remark, T30_bank_status, \r\n"
					+ "    T30_bankProof_Name, T30_discripancyreason, T30_DueDate, T30_finalRemarks, T30_Flag, \r\n"
					+ "    T30_KYCName, T30_namediscripancy, T30_onersaccno, T30_onersifsc, T30_ProcessDate, T30_Remarks,\r\n"
					+ "    T30_sheet_BeneName, T30_SheetUplDate, detachment_status, detachment_done_flag,\r\n"
					+ "    MakerCheckerStatus, checkername, Tagging, Contract_Status, productcode, statcode,\r\n"
					+ "    bank_details_remark_Mandate, jobDate, attachDetachStatus,calldesc30,recvd30\r\n"
					+ "FROM [payout].[dbo].[tbl_payoutfileT30] c \r\n"
					+ "WHERE NOT EXISTS ( \r\n"
					+ "    SELECT 1 \r\n"
					+ "    FROM [payout].[dbo].[tbl_payoutfileT04] s \r\n"
					+ "    WHERE s.contractno = c.contractno \r\n"
					+ "    AND TRY_CONVERT(DATE, s.maturitydate, 105) \r\n"
					+ "        = TRY_CONVERT(DATE, c.maturitydate, 105) \r\n"
					+ ") \r\n"
					+ "AND TRY_CONVERT(DATE, c.maturitydate, 105) = '" + DateT01 + "'");
			
			
			
//			jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_payoutfileT30] \r\n"
//					+ "([contractno], [maturitydate], [type], [appno], [truefasle], [mandaterefno], [reqntype], [effectivedate], [bankacc], [bankaccno], [mandatestatus], [ifsccode], [newifsc], [type1], [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], [trusteename], [assigneeid], [assigneename], [clientnumber], [custfullname], [rs1name], [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], [mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], [source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], [recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], [RepatFlag],[remark], [namediscripancy], [discripancyreason], [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], [upl_name], [len_IfscCode], [Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], [sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], [finaldisreason], [updateflag], [PayinPayoutRemark])\r\n"
//					+ "SELECT \r\n"
//					+ " [contractno], [maturitydate], [type], [appno],[truefasle], [mandaterefno], [reqntype], [effectivedate], [bankacc], [bankaccno], [mandatestatus], [ifsccode], [newifsc], [type1], [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], [trusteename], [assigneeid], [assigneename], [clientnumber], [custfullname], [rs1name], [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], [mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], [source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], [recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], [RepatFlag],[remark], [namediscripancy], [discripancyreason], [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], [upl_name], [len_IfscCode], [Bank_Proof], [count], [dateflag], [epmCustnameT1], [ClientNo], [sheet_BeneName], [setdiscrepancy], [nrenro], [SheetUplDate], [finaldisreason], [updateflag], [PayinPayoutRemark] \r\n"
//					+ "FROM \r\n" + "    [payout].[dbo].[payoutfile] c \r\n" + "WHERE \r\n" + "    NOT EXISTS (\r\n"
//					+ "        SELECT 1 \r\n" + "        FROM [payout].[dbo].[tbl_payoutfileT30] s \r\n"
//					+ "        WHERE s.contractno = c.contractno \r\n"
//					+ "        AND TRY_CONVERT(date,maturitydate,105) != '" + DateT01 + "'\r\n" + "    ) \r\n"
//					+ " and (c.baseNonBase IS NULL OR baseNonBase = 'Base file') AND \r\n"
//					+ "    TRY_CONVERT(date,maturitydate,105) ='" + DateT01 + "'");

			jdbctemplate.update(
					"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[basic_d04] b where a.contractno=b.contractno");

			jdbctemplate.update(
					"update a set a.calldesc04 = b.calldesc,a.recvd04 = b.recvdate  from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[EPMT04] b where b.flag='Y' and a.contractno=b.policyno");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set [epmac] = (select TOP 1 CASE when CHARINDEX('Account NO:',calldesc04)> 0 then REVERSE(LEFT(REVERSE(calldesc04),CHARINDEX(':',REVERSE(calldesc04))-1)) else 'NA' end from [payout].[dbo].[tbl_payoutfileT04] acc where tbl_payoutfileT04.contractno = acc.contractno) ");

			jdbctemplate.update(
					"UPDATE pf SET pf.[epmac] = CASE WHEN CHARINDEX('Account NO:', acc.calldesc04) > 0 THEN REVERSE(LEFT(REVERSE(acc.calldesc04), CHARINDEX(':', REVERSE(acc.calldesc04)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[tbl_payoutfileT04] pf INNER JOIN [payout].[dbo].[tbl_payoutfileT04] acc ON pf.contractno = acc.contractno WHERE pf.epmac IS NULL");

			jdbctemplate.update(
					"update a set a.mandaterefno=b.mandateref,a.reqntype04=b.reqntype,a.effectivedate04=b.effdate,a.bankacc04=b.bankacc,a.T04_AccNo=b.modify_banckAccNo,a.mandatestatus04=b.mandatestatus from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR1T04] b where a.contractno=b.contractno and b.flag='Y'");

			jdbctemplate.update(
					"update a set a.ifsccode04 = b.ifsc from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR2T04] b where a.contractno=b.chdrnum");

			jdbctemplate.update(
					"update a set a.mandaterefno = b.mandateref from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR2T04] b where a.contractno=b.chdrnum and a.mandaterefno is null");

			jdbctemplate.update(
					"update a set a.effectivedate04 = b.effdate from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR2T04] b where a.contractno=b.chdrnum and a.effectivedate04 is null");

			jdbctemplate.update(
					"update a set a.bankacc04 = b.bankkey from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR2T04] b where a.contractno=b.chdrnum and a.bankacc04 is null");

			jdbctemplate.update(
					"update a set a.T04_AccNo = b.modify_banckAccNo from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR2T04] b where a.contractno=b.chdrnum and a.T04_AccNo is null");

			jdbctemplate.update(
					"update a set a.mandatestatus04 = b.mandatestatus from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[payinpayoutdetailsR2T04] b where a.contractno=b.chdrnum and a.mandatestatus04 is null");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo = replace(T04_AccNo,' ', '') where T04_AccNo is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_AccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([T04_AccNo], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T04_AccNo is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set [accno remark] = 'Epm Acc' where truefasle = 'True'");

			jdbctemplate.update(
					"update a set a.rs1name=b.bankbenname,a.bank_remark=b.bankremarks,a.[bank_status]=b.bankstatus,a.onersifsc=b.ifsccode,a.onersaccno=b.accountno from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[onersconso] b where a.T04_AccNo=b.accountno and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code and  convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.ifsccode04 = b.ifscCode from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[NM_Code_List] b where a.bankacc04=b.NM_Code and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.nmcode04 = b.NM_Code from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode04=b.ifscCode and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update a set a.ifsccode = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[BankCredentials] b where a.bankacc=b.[Nm Code] and  convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.ifsccode04 = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[BankCredentials] b where a.bankacc04=b.[Nm Code] and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set ifsccode04 = newifsc  where newifsc is not null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus,a.statcode=b.statcode from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[glregqueryR1T04] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// add query 17-09-2025
			jdbctemplate.update(
					"update a set a.Contract_Status='MWPA Case'  from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[glregqueryR1T04] b where a.contractno=b.contractno  and  b.srcebus='MW' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update( //query close by 17-09-2025
//					"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[glregqueryR4] b where a.contractno=b.chdrnum and  convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");
//
//			jdbctemplate.update( //query close by 17-09-2025
//					"update a set a.trusteename = b.custfullname from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[glregqueryR5] b where a.trusteeclientid=b.clientnumber and  convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.assigneeid = b.clntnum from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[glregqueryR2T04] b where a.contractno=b.contractno and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.assigneename = b.custfullname from [payout].[dbo].[tbl_payoutfileT04] a,[payout].[dbo].[glregqueryR3T04] b where a.assigneeid=b.clientnumber and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] SET custname = custfullname , onersname = rs1name where custname is NULL and onersname is NULL and  convert(date,maturitydate,105) = '" + DateT01 + "'");
//	 
//		
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set custname = LOWER(custname) , onersname = LOWER(onersname) where custname is NOT NULL and onersname is NOT NULL and  convert(date,maturitydate,105) = '"+ DateT01 +"'");
//	  	
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custname is NOT NULL and  convert(date,maturitydate,105) = ' " + DateT01 +"'");
//	 
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set custname= replace(custname,' ', '') , onersname= replace(onersname,' ', '') where custname is NOT NULL and onersname is NOT NULL and  convert(date,maturitydate,105) = '" +  DateT01 +"'");
//	 	
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where onersname is NOT NULL and  convert(date,maturitydate,105) = '" + DateT01 + "'");
//		 
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL");
//	  	
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL");
//		 
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_payoutfileT04] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL");
//	

			// ================================================== sheetkraft
			// ================================

			jdbctemplate.update(
					"update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");

			jdbctemplate.update(
					"UPDATE a SET a.T04_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T04_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT04] a");

			jdbctemplate.update(
					"UPDATE a SET a.T04_sheet_BeneName = b.Bene_Name, a.T04_onersaccno=b.CREDIT_ACCOUNT_NO,a.T04_onersifsc=b.IFSC_CODE,a.T04_bank_status=b.CURRENT_STATUS,a.T04_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT04] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T04_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T04_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");

			// =====================================================================

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname= replace(custfullname,' ', '')  where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set  T04_sheet_BeneName = replace(T04_sheet_BeneName,' ', '') where  T04_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] SET custfullname = custname  where custfullname is NULL  and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_sheet_BeneName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(T04_sheet_BeneName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T04_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_sheet_BeneName = SUBSTRING(T04_sheet_BeneName,4,LEN(T04_sheet_BeneName)-1) where (T04_sheet_BeneName like 'mrs%') and T04_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,4,LEN(custfullname)-1) where (custfullname like 'mrs%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_sheet_BeneName = SUBSTRING(T04_sheet_BeneName,3,LEN(T04_sheet_BeneName)-1) where (T04_sheet_BeneName like 'mr%' OR T04_sheet_BeneName like 'ms%') and T04_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,3,LEN(custfullname)-1) where (custfullname like 'mr%' OR custfullname like 'ms%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_sheet_BeneName = SUBSTRING(T04_sheet_BeneName,5,LEN(T04_sheet_BeneName)-1) where (T04_sheet_BeneName like 'miss%') and T04_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = SUBSTRING(custfullname,5,LEN(custfullname)-1) where (custfullname like 'miss%') and custfullname is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname= replace(custfullname,' ', '') , T04_sheet_BeneName = replace(T04_sheet_BeneName,' ', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname= replace(custfullname,' ', '') , T04_sheet_BeneName = replace(T04_sheet_BeneName,' ', '') where T04_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = LOWER(custfullname)  where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set  T04_sheet_BeneName = LOWER(T04_sheet_BeneName) where T04_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks='No Mandate' , T04_Flag = 'Y' where  T04_AccNo is null and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT04] \r\n" + "SET  \r\n"
//					+ " T04_Remarks = 'Ok To Process',\r\n" + " [current_Status] = 'REONE DONE', \r\n"
//					+ " T04_finalRemarks = 'OK TO PROCESS ONE RS',\r\n" + " T04_Flag = 'N',\r\n"
//					+ " T04_assignto = 'System Done'\r\n" + " WHERE \r\n" + " T04_AccNo = T30_AccNo \r\n"
//					+ " AND T30_finalRemarks = 'OK TO PROCESS' \r\n" + " AND (recvd != '' OR recvd IS NOT NULL) \r\n"
//					+ " AND (maturitydate != '' OR maturitydate IS NOT NULL)\r\n"
//					+ " AND DATEDIFF(DAY, CONVERT(date, recvd, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 90 \r\n"
//					+ " AND CONVERT(DATE, maturitydate, 105) = '" + DateT01 + "'");

			// changes
			jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT04] \r\n" + "SET  \r\n"
					+ " T04_Remarks = 'Ok To Process',\r\n" + " [current_Status] = 'REONE DONE', \r\n"
					+ " T04_finalRemarks = 'OK TO PROCESS ONE RS',\r\n" + " T04_Flag = 'N',\r\n"
					+ " T04_assignto = 'System Done'\r\n" + " WHERE \r\n" + " T04_AccNo = T30_AccNo \r\n"
					+ " AND T30_Remarks = 'OK TO PROCESS' \r\n" + " AND (recvd04 != '' OR recvd04 IS NOT NULL) \r\n"
					+ " AND (maturitydate != '' OR maturitydate IS NOT NULL)\r\n"
					+ " AND DATEDIFF(DAY, CONVERT(date, recvd04, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 90 \r\n"
					+ " AND CONVERT(DATE, maturitydate, 105) = '" + DateT01 + "'");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_payoutfileT04]  SET T04_Remarks = 'Ok To Process',  T04_finalRemarks = 'OK TO PROCESS ONE RS' , T04_assignto = 'System Done' where T04_AccNo = epmac and custfullname =  T04_sheet_BeneName and T04_bank_remark = 'Transaction Success'  and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Ok To Process' , [current_Status] = 'REONE DONE'  , T04_finalRemarks = 'OK TO PROCESS ONE RS' , T04_Flag='N' , T04_assignto = 'System Done' where T04_AccNo = T30_AccNo and T30_Remarks = 'OK TO PROCESS' and recvd04 is null  and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_payoutfileT04]  SET T04_Remarks = 'Ok To Process',T04_Flag='N' ,  T04_finalRemarks = 'OK TO PROCESS ONE RS' , T04_assignto = 'System Done' where custfullname =  T04_sheet_BeneName and T04_bank_remark = 'Transaction Success'   and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'One Rs Not Found' , T04_Flag='N' , T04_assignto = 'System Done' where T04_sheet_BeneName IS NULL and T04_AccNo is not null and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate
					.update("update [payout].[dbo].[tbl_payoutfileT04] set truefasle = 'True' where epmac=T04_AccNo");

			jdbctemplate
					.update("update [payout].[dbo].[tbl_payoutfileT04] set truefasle = 'False' where epmac!=T04_AccNo");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'One Rs Not Found' where T04_sheet_BeneName is NULL and T04_Remarks is null  and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update( // close query 19-09-2025
//					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T04_Flag='N'  where T04_sheet_BeneName='NA' and T04_Remarks is null  and convert(date,maturitydate,105)='"
//							+ DateT01 + "'");
//
//			jdbctemplate.update( // close query 19-09-2025
//					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T04_Flag='N'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T04_sheet_BeneName,LEN(T04_sheet_BeneName)-5,LEN(T04_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T04_sheet_BeneName,0,7) or SUBSTRING(T04_sheet_BeneName,0,LEN(T04_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T04_Remarks is null and convert(date,maturitydate,105)='"
//							+ DateT01 + "'");
//
//			jdbctemplate.update( // close query 19-09-2025
//					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Need To Be Check' , T04_Flag='N'  , [current_Status] = 'REONE PENDING' where custfullname != LOWER(T04_sheet_BeneName) and T04_Remarks is null and convert(date,maturitydate,105)='"
//							+ DateT01 + "'");

			// ===========================new query need to check
			// 12-02-2024====================================

//			jdbctemplate.update(// close query 19-09-2025
//					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Need To Be Check' , T04_Flag='N'  , [current_Status] = 'REONE PENDING' where LEFT(custfullname, 1) != LEFT(T04_sheet_BeneName, 1) and custfullname != LOWER(T04_sheet_BeneName) and T04_Remarks != 'Ok To Process' and  convert(date,maturitydate,105)='"
//							+ DateT01 + "'");

//			jdbctemplate.update(  //close by 17-09-2025
//					"update [payout].[dbo].[tbl_payoutfileT04] set clientnumber = trusteeclientid where trusteeclientid is not null");

//			jdbctemplate.update( //close by 17-09-2025
//					"update [payout].[dbo].[tbl_payoutfileT04] set custfullname = trusteename where trusteename is not null and convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");
//
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set deathdate='-' where deathdate='99999999' and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT04] SET reqntype04='5'  where ifsccode like '%ICIC%' and LEN(T04_AccNo)='12' and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//		jdbctemplate.update("update payoutfile set T04_Remarks = 'Ok To Process' , [current_Status] = 'REONE DONE'  , T04_finalRemarks = 'OK TO PROCESS ONE RS' , T04_Flag='N' , T04_assignto = 'System Done' where  recvd != '' and recvd  is not null AND maturitydate != '' and maturitydate is not null AND T30_finalRemarks = T04_AccNo  and T30_finalRemarks = 'OK TO PROCESS' and  DATEDIFF(DAY, CONVERT(DATETIME, recvd, 105), maturitydate) > 90 and convert(date,maturitydate,105)='"+ DateT01 +"'"); 
//		//System.out.println("flag-----48");
//		

//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' ,T04_Flag='Y'  where  recvd != '' and recvd  is not null and T04_Remarks is null  and (T04_Remarks != 'Ok To Process' and T04_Remarks != 'One Rs Not Found' and T04_Remarks != 'No Mandate Found') AND maturitydate != '' and maturitydate is not null AND T04_AccNo != epmac \r\n"
//				+ "  and  DATEDIFF(DAY, CONVERT(DATETIME, recvd, 105), maturitydate) > 90    \r\n"
//				+ "  and sheet_BeneName = 'NA'\r\n"
//				+ "   and convert(date,maturitydate,105)='" + DateT01 + "'");

//		jdbctemplate.update(
//				"update payoutfile set T04_Remarks='No Mandate Found' , T04_Flag = 'Y' where mandaterefno is null and (T04_Remarks='Partial OK')  and convert(date,maturitydate,105) = '" +DateT01 +"'");
//			
//
//		jdbctemplate.update(
//				"update payoutfile set T04_Remarks='No Mandate Found',T04_Flag = 'Y' where T04_Remarks='One Rs Not Found' and T04_AccNo is null and ifsccode is null and convert(date,maturitydate,105) = '"+ DateT01 +"'");
//
//		
//	 
//			jdbctemplate.update(
//				"UPDATE payoutfile SET T04_Remarks='No Mandate Found' ,T04_Flag = 'Y' where T04_Remarks='Ok To Process' and (T04_AccNo IS NULL OR T04_AccNo='')  and convert(date,maturitydate,105) = '"+ DateT01 +"'");

//		jdbctemplate.update(
//				"update payoutfile set truefasle = 'False' where T30_finalRemarks != T04_AccNo AND recvd != '' and recvd  is not null  AND maturitydate != '' and maturitydate is not null and DATEDIFF(DAY, CONVERT(DATETIME, recvd, 103), maturitydate) < 90 and convert(date,maturitydate,105)='"+ DateT01 +"'");

//		jdbctemplate.update(
//				"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check' , [current_Status] = 'REONE PENDING' ,T04_Flag='Y' where sheet_BeneName='NA' and  truefasle = 'True' and T04_Remarks is null  and (T04_Remarks != 'Ok To Process' and T04_Remarks != 'One Rs Not Found' and T04_Remarks != 'No Mandate Found')  and convert(date,maturitydate,105)='"
//						+ DateT01 + "'");
//		

//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check', T04_Flag = 'Y' , [current_Status] = 'REONE PENDING' where UPPER(custname) != UPPER(sheet_BeneName) and T04_Remarks is null  and (T04_Remarks != 'Ok To Process' and T04_Remarks != 'One Rs Not Found' and T04_Remarks != 'No Mandate Found') and T04_AccNo != '' and convert(date,maturitydate,105)='"+ DateT01 + "'");
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check', T04_Flag = 'Y' , [current_Status] = 'REONE PENDING' where UPPER(custname) != UPPER(sheet_BeneName) and T04_Remarks is null  and (T04_Remarks != 'Ok To Process' and T04_Remarks != 'One Rs Not Found' and T04_Remarks != 'No Mandate Found') and T04_AccNo != '' and truefasle = 'True' and convert(date,maturitydate,105)='"+ DateT01 + "'");

//		jdbctemplate.update("UPDATE [payout].[dbo].[payoutfile] \r\n"
//				+ "SET T04_Remarks = 'Partial OK',\r\n"
//				+ "    [current_Status] = 'REONE PENDING',\r\n"
//				+ "    T04_Flag = 'Y' WHERE ( SUBSTRING(custname, LEN(custname) - 5, LEN(custname)) = SUBSTRING(sheet_BeneName, LEN(sheet_BeneName) - 5, LEN(sheet_BeneName))\r\n"
//				+ " OR SUBSTRING(custname, 0, 7) = SUBSTRING(sheet_BeneName, 0, 7) \r\n"
//				+ " OR SUBSTRING(sheet_BeneName, 0, LEN(sheet_BeneName) / 2) = SUBSTRING(custname, 0, LEN(custname) / 2)\r\n"
//				+ "    ) AND epmac = T04_AccNo and T04_Remarks is null    and (T04_Remarks != 'Ok To Process' and T04_Remarks != 'One Rs Not Found' and T04_Remarks != 'No Mandate Found')  \r\n"
//				+ "    AND CONVERT(DATE, maturitydate, 105) = '" + DateT01 + "'");
//		

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set  T04_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,  T04_finalRemarks = 'DATA ENTRY POOL', T04_Flag='N'  where  T04_Remarks != 'Ok To Process'  and reqntype in ('A','9','1') and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04] set \r\n"
					+ " T04_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T04_finalRemarks = 'DATA ENTRY POOL' , T04_Flag='N'  \r\n"
					+ " where   epmac != T04_AccNo and truefasle = 'False'AND (recvd04 != '' OR recvd04 IS NOT NULL) \r\n"
					+ " AND (maturitydate != '' OR maturitydate IS NOT NULL) and DATEDIFF(DAY, CONVERT(date, recvd04, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) < 90 \r\n"
					+ " and convert(date,maturitydate,105)='" + DateT01 + "'");

			// no mandate cases moved to data entry cases as per epmac na after oners issuse
			// wrong case on 23-08-2024 amit palta

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04] set \r\n"
					+ " T04_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T04_finalRemarks = 'DATA ENTRY POOL' , T04_Flag='N'  \r\n"
					+ " where T04_AccNo is null and epmac is not null AND (recvd04 != '' OR recvd04 IS NOT NULL)  and DATEDIFF(DAY, CONVERT(date, recvd04, 105),\r\n"
					+ "CONVERT(date,CONVERT(date, maturitydate, 105), 23)) < 90 \r\n"
					+ "and convert(date,maturitydate,105)='" + DateT01 + "'");

//		jdbctemplate.update(
//				"update [payout].[dbo].[payoutfile] set T04_Remarks = 'Need To Be Check', T04_Flag = 'Y' , [current_Status] = 'REONE PENDING' where UPPER(custname) != UPPER(sheet_BeneName) and truefasle = 'false' and epmac != T04_AccNo and T04_Remarks = 'DataEntryPool' and T04_Remarks != 'Ok To Process' and convert(date,maturitydate,105)='"+ DateT01 + "'");

//		jdbctemplate.update(
//				"update [payout].[dbo].[payoutfile] set T04_Remarks = 'One Rs Not Found' where sheet_BeneName is NULL and T04_Remarks != 'Ok To Process'  and convert(date,maturitydate,105) = '"
//						+ DateT01 + "'");
//	 

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT04] SET T04_Remarks = 'Ok To Process',  T04_finalRemarks = 'OK TO PROCESS ONE RS', T04_Flag = 'Y', T04_assignto = 'System Done' WHERE  T30_AccNo = T04_AccNo and T04_AccNo = epmac and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(// change
					"UPDATE [payout].[dbo].[tbl_payoutfileT04] SET T04_Remarks = 'Ok To Process',  T04_finalRemarks = 'OK TO PROCESS ONE RS', T04_Flag = 'Y',T04_assignto = 'System Done' WHERE  \r\n"
							+ " (T30_AccNo IS NOT NULL AND T30_AccNo != '')  \r\n"
							+ " AND (T04_AccNo != '' AND T04_AccNo IS NOT NULL)  \r\n"
							+ " AND (T30_AccNo = T04_AccNo)  \r\n" + " AND (recvd04 = '' OR recvd04 IS NULL) \r\n"
							+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");

			// ask 90?
			jdbctemplate.update(" update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Discrepancy' , \r\n"
					+ " [current_Status] = 'DISCREPANCY POOL'  , T04_finalRemarks = 'Discrepancy' ,  \r\n"
					+ " T04_Flag='N' , T04_assignto = 'System Done' \r\n"
					+ " WHERE T30_finalRemarks like '%Dis%' and \r\n" + " T04_AccNo = T30_AccNo and \r\n"
					+ " DATEDIFF(DAY, CONVERT(date, recvd04, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 90\r\n"
					+ " AND (T04_AccNo != '' AND T04_AccNo IS NOT NULL)  \r\n"
					+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)   \r\n" + " AND (T30_AccNo = T04_AccNo)   \r\n"
					+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");
			// System.out.println("flag-----49");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Discrepancy' , [current_Status] = 'DISCREPANCY POOL'  , T04_finalRemarks = 'Discrepancy' , T04_Flag='N' , T04_assignto = 'System Done' WHERE T30_Remarks like '%Dis%' and  \r\n"
							+ " (T30_AccNo IS NOT NULL AND T30_AccNo != '')  \r\n"
							+ " AND (T04_AccNo != '' AND T04_AccNo IS NOT NULL)  \r\n"
							+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL)  \r\n"
							+ " AND (T30_AccNo = T04_AccNo)  \r\n" + " AND (recvd04 = '' OR recvd04 IS NULL) \r\n"
							+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");
			// System.out.println("flag-----49");

			jdbctemplate.update(
					" UPDATE [payout].[dbo].[tbl_payoutfileT04] SET T04_Remarks = 'Ok To Process',  T04_finalRemarks = 'OK TO PROCESS ONE RS',  T04_Flag = 'N' ,T04_assignto = 'System Done' WHERE  (T04_AccNo = T30_AccNo)  \r\n"
							+ " AND (T04_AccNo = epmac)  \r\n"
							+ " AND (T30_AccNo = epmac) and (T30_finalRemarks='Ok To Process' or finalRemark='OK TO PROCESS ONE RS')\r\n"
							+ " AND  convert(date,maturitydate,105)='" + DateT01 + "'");

//		jdbctemplate.update(
//				"UPDATE [payout].[dbo].[tbl_payoutfileT04] SET T04_Remarks = 'Ok To Process',  T04_finalRemarks = 'OK TO PROCESS ONE RS', T04_Flag = 'Y' WHERE \r\n"
//				+ " (T30_finalRemarks IS NOT NULL AND T30_finalRemarks != '') \r\n"
//				+ " AND (T04_AccNo != '' AND T04_AccNo IS NOT NULL) \r\n"
//				+ " AND (T30_finalRemarks = T04_AccNo) \r\n"
//				+ " AND (recvd = '' OR recvd IS NULL) \r\n"
//				+ " AND convert(date,maturitydate,105) = '"+ DateT01 + "'");

//		jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Discrepacy' ,\r\n"
//				+ "[current_Status] = 'DISCREPANCY POOL'  , T04_finalRemarks = 'Discrepacy' , \r\n"
//				+ "T04_Flag='N' , T04_assignto = 'System Done'\r\n"
//				+ "WHERE T30_finalRemarks = 'Discrepacy' and  \r\n"
//				+ "T04_AccNo = T30_finalRemarks and T30_finalRemarks = 'Discrepacy' and \r\n"
//				+ "DATEDIFF(DAY, CONVERT(date, recvd, 105), CONVERT(date,CONVERT(date, maturitydate, 105), 23)) > 90\r\n"
//				+ "AND (T04_AccNo != '' AND T04_AccNo IS NOT NULL)  \r\n"
//				+ "AND (T30_finalRemarks != '' AND T30_finalRemarks IS NOT NULL)  \r\n"
//				+ "AND (T30_finalRemarks = T04_AccNo)  \r\n"
//				+ "AND convert(date,maturitydate,105) = '"+ DateT01 +"'"); 

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'Discrepancy' , \r\n"
					+ " [current_Status] = 'DISCREPANCY POOL'  , T04_finalRemarks = 'Discrepancy' ,   \r\n"
					+ " T04_Flag='N' , T04_assignto = 'System Done' \r\n"
					+ " WHERE T30_finalRemarks like '%Dis%' and   \r\n"
					+ " T04_AccNo = T30_AccNo and T30_finalRemarks = 'Discrepancy' \r\n"
					+ " AND (T04_AccNo != '' AND T04_AccNo IS NOT NULL)   \r\n"
					+ " AND (T30_AccNo != '' AND T30_AccNo IS NOT NULL) \r\n" + " AND (T30_AccNo = T04_AccNo)   \r\n"
					+ " AND convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks = 'One Rs Not Found' where T04_sheet_BeneName is NULL and T04_AccNo is not null and reqntype not in ('A','9','1') and convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// T04 MOD

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT04] SET [ifsccode04] = 'ICIC000' + LEFT([T04_AccNo], 4) WHERE [ifsccode04] LIKE '%ICIC%' AND [reqntype04] = '5' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_Remarks='Other than COI',T04_finalRemarks='Other than COI' where T30_Remarks='Other than COI' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_finalRemarks='Refer To IPRU',T04_Remarks='Refer To IPRU',T04_discripancyreason='Ac No Details Mismatched' where calldesc04 is null and recvd04 is null and T30_Remarks='No Mandate' and [T04_AccNo] is not null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_finalRemarks='Refer To IPRU',T04_Remarks='Refer To IPRU',T04_discripancyreason='Ac No Details Mismatched' where calldesc04 is null and recvd04 is null and T30_Remarks='OK TO PROCESS' and [T04_AccNo]!=T30_AccNo  and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update  [payout].[dbo].[tbl_payoutfileT04] set  T04_finalRemarks='OK TO PROCESS',T04_Remarks='OK TO PROCESS' where  calldesc04 is null and recvd04 is null and  [T04_AccNo]=[T30_AccNo] and [ifsccode30]=ifsccode04 and T04_onersaccno=T04_AccNo  and  T30_Remarks='OK TO PROCESS' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_finalRemarks=T30_Remarks,T04_Remarks=T30_Remarks,T04_discripancyreason=T30_discripancyreason where T30_Remarks like 'Dis%' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update  [payout].[dbo].[tbl_payoutfileT04] set T04_finalRemarks='EMP Call Log',T04_Remarks='EMP Call Log' where [recvd04] is not null and [calldesc04] is not  null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// changes query for 11-12-2025
			jdbctemplate.update(
					"update  [payout].[dbo].[tbl_payoutfileT04] set T04_finalRemarks=T30_Remarks,T04_Remarks=T30_Remarks where [recvd04]=recvd30 and [calldesc04]=calldesc30  and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04]  set T04_finalRemarks='EMP Call Log',T04_Remarks='EMP Call Log' where [recvd04]=recvd30 and [calldesc04]=calldesc30 and T30_Remarks like 'Dis%' and  convert(date,maturitydate,105) = '" + DateT01 + "'");

//			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04]  set T04_finalRemarks='No Mandate',T04_Remarks='No Mandate' where T30_finalRemarks='Discrepancy' and recvd is null and calldesc is null and [T04_AccNo] is null and  convert(date,maturitydate,105) = '" + DateT01 + "'");

//			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT04]  set T04_finalRemarks='No Mandate',T04_Remarks='No Mandate' where recvd is null and calldesc is null and [T04_AccNo] is null and  convert(date,maturitydate,105) = '" + DateT01 + "'");
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04]  set T04_finalRemarks='No Mandate',T04_Remarks='No Mandate',ifsccode04=null where T30_Remarks in ('Discrepancy','No Mandate') and recvd04 is null and calldesc04 is null and [T04_AccNo] is null  and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT04] set T04_discripancyreason=null where T04_Remarks='No Mandate' and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [tbl_payoutfileT04] set T04_Remarks='OK TO PROCESS',T04_finalRemarks='OK TO PROCESS ONE RS' where T30_Remarks='Refer To IPRU' and [custfullname]=T04_sheet_BeneName and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [tbl_payoutfileT04] set T04_Remarks='DataEntryPool',T04_finalRemarks='Data Entry Pool' where T30_Remarks='Refer To IPRU' and [custfullname]!=T04_sheet_BeneName and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [tbl_payoutfileT04] set T04_Remarks='OK TO PROCESS' ,T04_finalRemarks='OK TO PROCESS' where T30_Remarks='OK TO PROCESS' and finalRemark='OK TO PROCESS' and calldesc04 is null and  recvd04 is null and  convert(date,maturitydate,105) = '"
							+ DateT01 + "'");

//		jdbctemplate.update(
//				"update payoutfile set  T04_Flag  = 'Y' where T04_Flag = 'N'  and (T04_Remarks != 'Ok To Process' and T04_Remarks != 'One Rs Not Found' and T04_Remarks != 'No Mandate Found') and convert(date,maturitydate,105)='"+ DateT01 +"'");

		}

		// ==========================================================================================================================
		// ============================================= T01 cases
		// ============================================================
		// ==========================================================================================================================

		else if (T_01Flag.equals("N")) {
			// jdbctemplate.update("update [payout].[dbo].[emp] set Dateflag='Y' where
			// TRY_CONVERT(DATETIME2, recvdate, 121) >= DATEADD(MONTH, -3, GETDATE())");
			// jdbctemplate.update("update a set T01_Remarks='Data Entry' from
			// [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[emp] b where
			// a.contractno=b.policyno and b.flag='Y'");

			jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_payoutfileT01] (\r\n"
					+ "    [contractno], [maturitydate], [type], [appno], [calldesc], \r\n"
					+ "    [recvd], [recvd04],[epmac], [truefasle], [mandaterefno], [reqntype], [effectivedate], \r\n"
					+ "    [bankacc], [bankaccno], [mandatestatus], [ifsccode], [newifsc], [type1], \r\n"
					+ "    [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], [trusteename], \r\n"
					+ "    [assigneeid], [assigneename], [clientnumber], [custfullname], [rs1name], \r\n"
					+ "    [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], \r\n"
					+ "    [mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], \r\n"
					+ "    [source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], \r\n"
					+ "    [recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], \r\n"
					+ "    [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], \r\n"
					+ "    [RepatFlag], [accno remark], [T30_AccNo], [remark], [namediscripancy], [discripancyreason], \r\n"
					+ "    [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], \r\n"
					+ "    [upl_name], [T04_finalRemarks], [T04_ProcessDate], [T04_Flag], [T04_assignto], \r\n"
					+ "    [len_IfscCode], [Bank_Proof], [T04_DueDate], [T04_Remarks], [T01_finalRemarks], \r\n"
					+ "    [T01_ProcessDate], [T01_Flag], [T01_assignto], [T01_Remarks], \r\n"
					+ "    [T04_discripancyreason], [T01_discripancyreason], [T04_KYCName], \r\n"
					+ "    [T04_bankProof_Name], [T04_namediscripancy], [T01_KYCName], [T01_bankProof_Name], \r\n"
					+ "    [T01_namediscripancy], [T04_AccNo], [count], [T01_AccNo], [dateflag], \r\n"
					+ "    [epmCustnameT1], [ClientNo], [sheet_BeneName], [setdiscrepancy], \r\n"
					+ "    [nrenro], [SheetUplDate], [finaldisreason], [updateflag], [PayinPayoutRemark], \r\n"
					+ "    [T04_sheet_BeneName], [T04_onersaccno], [T04_bank_status], [T04_bank_remark], \r\n"
					+ "    [T04_SheetUplDate], [T04_onersifsc]\r\n" + ")  \r\n" + "SELECT \r\n"
					+ "    [contractno], CONVERT(VARCHAR, TRY_CONVERT(DATE, [maturitydate], 105), 105), [type], [appno], [calldesc], \r\n"
					+ "    [recvd],[recvd04], [epmac], [truefasle], [mandaterefno], [reqntype], [effectivedate], \r\n"
					+ "    [bankacc], [bankaccno], [mandatestatus], [ifsccode], [newifsc], [type1], \r\n"
					+ "    [mode], [nmcode], [deathdate], [srcebus], [trusteeclientid], [trusteename], \r\n"
					+ "    [assigneeid], [assigneename], [clientnumber], [custfullname], [rs1name], \r\n"
					+ "    [onersifsc], [onersaccno], [bank_status], [bank_remark], [micrcode], \r\n"
					+ "    [mergeifsc], [bankname], [branchname], [custname], [onersname], [callid], \r\n"
					+ "    [source], [subtype], [Hold_Date], [Till_Date], [Hold_Ageing], [Calltype], \r\n"
					+ "    [recvdby], [Hold_Calldesc], [ownership], [Department], [Holdflag], \r\n"
					+ "    [kyc_name], [bankProof_Name], [appLockedDate], [len_AccNo], [current_Status], \r\n"
					+ "    [RepatFlag], [accno remark],  [T30_AccNo] , [remark], [namediscripancy], [discripancyreason], \r\n"
					+ "    [status], [finalRemark], [assignto], [flag], [processdate], [upl_date], \r\n"
					+ "    [upl_name], [T04_finalRemarks], [T04_ProcessDate], [T04_Flag], [T04_assignto], \r\n"
					+ "    [len_IfscCode], [Bank_Proof], [T04_DueDate], [T04_Remarks], [T01_finalRemarks], \r\n"
					+ "    [T01_ProcessDate], [T01_Flag], [T01_assignto], [T01_Remarks], \r\n"
					+ "    [T04_discripancyreason], [T01_discripancyreason], [T04_KYCName], \r\n"
					+ "    [T04_bankProof_Name], [T04_namediscripancy], [T01_KYCName], [T01_bankProof_Name], \r\n"
					+ "    [T01_namediscripancy], [T04_AccNo], [count], [T01_AccNo], [dateflag], \r\n"
					+ "    [epmCustnameT1], [ClientNo], [sheet_BeneName], [setdiscrepancy], \r\n"
					+ "    [nrenro], [SheetUplDate], [finaldisreason], [updateflag], [PayinPayoutRemark], \r\n"
					+ "    [T04_sheet_BeneName], [T04_onersaccno], [T04_bank_status], [T04_bank_remark], \r\n"
					+ "    [T04_SheetUplDate], [T04_onersifsc]  \r\n"
					+ "FROM [payout].[dbo].[tbl_payoutfileT04] c  \r\n" + "WHERE NOT EXISTS (  \r\n"
					+ "    SELECT 1 FROM [payout].[dbo].[tbl_payoutfileT01] s WHERE s.contractno = c.contractno  \r\n"
					+ ")  \r\n" + "AND CONVERT(DATE, [maturitydate], 105) = '" + DateT01 + "'");

			jdbctemplate.update(
					" WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY contractno ORDER BY contractno) AS seq,countif FROM  [payout].[dbo].[tbl_payoutfileT01] ) \r\n"
							+ " UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

			jdbctemplate.update("delete from [payout].[dbo].[tbl_payoutfileT01] where countif!='1'");

			jdbctemplate.update(
					"update a set a.appno = b.applicationno,a.clientnumber = b.customerclientno,a.custfullname=b.custfullname  from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[tbl_BasicDepm] b where a.contractno=b.contractno");

			// System.out.println("Dateflag");
			jdbctemplate.update("update [payout].[dbo].[emp] set conDate=recvdate where recvdate is not null");
			jdbctemplate.update(
					"update [payout].[dbo].[emp] set conDate= REPLACE(conDate, '/', '-') where  recvdate is not null");
			jdbctemplate.update(
					"update  [payout].[dbo].[emp] set ThreeMonthsAgoDate=CONVERT(NVARCHAR(10), DATEADD(MONTH, -3, GETDATE()), 105) where  recvdate is not null");
			jdbctemplate.update(
					"update [payout].[dbo].[emp] set Dateflag='Y' where   CONVERT(date,conDate,105)>=CONVERT(date,ThreeMonthsAgoDate,105)");

			jdbctemplate.update(
					"update a set a.T01_Flag='Y' from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[emp] b WHERE a.contractno=b.policyno and b.Dateflag='Y'");

			jdbctemplate.update(
					"update a set a.calldesc = b.calldesc,a.recvd = b.recvdate  from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[emp] b where a.T01_Flag='Y' and b.Dateflag = 'Y' and a.contractno=b.policyno");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set [epmac] = (select case when CHARINDEX('Account NO:',calldesc)> 0 then REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA' end from [payout].[dbo].[tbl_payoutfileT01] acc  where tbl_payoutfileT01.contractno = acc.contractno)");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set [epmac] = (select TOP 1 CASE when CHARINDEX('Account NO:',calldesc)> 0 then REVERSE(LEFT(REVERSE(calldesc),CHARINDEX(':',REVERSE(calldesc))-1)) else 'NA' end from [payout].[dbo].[tbl_payoutfileT01] acc where tbl_payoutfileT01.contractno = acc.contractno) ");

			jdbctemplate.update(
					"UPDATE pf SET pf.[epmac] = CASE WHEN CHARINDEX('Account NO:', acc.calldesc) > 0 THEN REVERSE(LEFT(REVERSE(acc.calldesc), CHARINDEX(':', REVERSE(acc.calldesc)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[tbl_payoutfileT01] pf INNER JOIN [payout].[dbo].[tbl_payoutfileT01] acc ON pf.contractno = acc.contractno WHERE pf.epmac IS NULL");

			jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT01]  \r\n" + "	 SET [epmac] = ( \r\n"
					+ "	 SELECT TOP 1 CASE  \r\n" + "	 WHEN CHARINDEX('Account NO:', calldesc) > 0  \r\n"
					+ "	 THEN REVERSE(LEFT(REVERSE(calldesc), CHARINDEX(':', REVERSE(calldesc)) - 1))  \r\n"
					+ "	 ELSE 'NA'  \r\n" + "	 END  \r\n" + " FROM [payout].[dbo].[tbl_payoutfileT01] acc \r\n"
					+ " WHERE tbl_payoutfileT01.contractno = acc.contractno  \r\n" + "AND T01_Flag = 'Y')");

			jdbctemplate.update(
					"UPDATE pf SET pf.[epmac] = CASE WHEN CHARINDEX('Account NO:', acc.calldesc) > 0 THEN REVERSE(LEFT(REVERSE(acc.calldesc), CHARINDEX(':', REVERSE(acc.calldesc)) - 1)) ELSE 'NA' END FROM [payout].[dbo].[tbl_payoutfileT01] pf INNER JOIN [payout].[dbo].[tbl_payoutfileT01] acc ON pf.contractno = acc.contractno WHERE pf.epmac IS NULL");

			jdbctemplate.update(
					"update a set a.mandaterefno01=b.mandateref,a.reqntype01=b.reqntype,a.effectivedate01=b.effdate,a.bankacc01=b.bankacc,a.T01_AccNo=b.modify_banckAccNo,a.mandatestatus01=b.mandatestatus from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR1T01] b where a.contractno=b.contractno and a.T01_Flag='Y'");

			// new Query add when need
//			jdbctemplate.update(  
//					"update a set a.ifsccode01 = b.ifsc from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR2T01] b where a.contractno=b.chdrnum");

			jdbctemplate.update(
					"update a set a.mandaterefno01 = b.mandateref from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR2T01] b where a.contractno=b.chdrnum and a.mandaterefno01 is null");

			jdbctemplate.update(
					"update a set a.effectivedate01 = b.effdate from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR2T01] b where a.contractno=b.chdrnum and a.effectivedate01 is null");

			jdbctemplate.update(
					"update a set a.bankacc01 = b.bankkey from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR2T01] b where a.contractno=b.chdrnum and a.bankacc01 is null");

			jdbctemplate.update(
					"update a set a.T01_AccNo = b.modify_banckAccNo from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR2T01] b where a.contractno=b.chdrnum and a.T01_AccNo is null");

			jdbctemplate.update(
					"update a set a.mandatestatus01 = b.mandatestatus from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[payinpayoutdetailsR2T01] b where a.contractno=b.chdrnum and a.mandatestatus01 is null");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo = replace(T01_AccNo,' ', '') where T01_AccNo is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_AccNo = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([T01_AccNo], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T01_AccNo is NOT NULL");

///////////////////////////////////////////////////////////////////////////////////////////////////////////////
			/////////////////////////////////////////////////////////////////////////////////////////////////

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set [accno remark] = 'Epm Acc' where truefasle = 'True'");

			jdbctemplate.update(
					"update a set a.rs1name=b.bankbenname,a.T01_bank_remark=b.bankremarks,a.T01_bank_status=b.bankstatus,a.T01_onersifsc=b.ifsccode,a.T01_onersaccno=b.accountno from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[onersconso] b where a.T01_Flag='Y' and a.T01_AccNo=b.accountno and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.ifsccode01 = b.ifscCode from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[NM_Code_List] b where a.bankacc01=b.NM_Code and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.nmcode01 = b.NM_Code from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode=b.ifscCode and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.ifsccode01 = b.[Ifsc Code],a.bankname=b.[Bank Name],a.branchname=b.[branch name],a.micrcode=b.[Micr Code] from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[BankCredentials] b where a.bankacc01=b.[Nm Code] and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.newifsc = b.newifsc,a.mergeifsc=b.newifsc,a.nmcode=b.newnmcode,a.bankname=b.bankname,a.branchname=b.branchname from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[mergeifsc_nm_bankname] b where a.ifsccode=b.[oldifsc] and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set ifsccode01 = newifsc  where newifsc is not null and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.deathdate = b.deathdate,a.srcebus=b.srcebus,a.statcode=b.statcode from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[glregqueryR1T01] b where a.T01_Flag='Y' and a.contractno=b.contractno and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			// query close by 31-01-2026
//			jdbctemplate.update(
//					"update a set a.trusteeclientid = b.clntnum from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[glregqueryR4] b where a.T01_Flag='Y' and a.contractno=b.chdrnum and  TRY_CONVERT(date,maturitydate,105) = '"
//							+ DateT01 + "'");
//
//			jdbctemplate.update(
//					"update a set a.trusteename = b.custfullname from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[glregqueryR5] b where a.T01_Flag='Y' and a.trusteeclientid=b.clientnumber and  TRY_CONVERT(date,maturitydate,105) = '"
//							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update a set a.assigneeid = b.clntnum from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[glregqueryR2T01] b where a.T01_Flag='Y' and  a.contractno=b.contractno and  TRY_CONVERT(date,maturitydate,105) = '"
//							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.assigneeid = b.clntnum from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[glregqueryR2T01] b where a.contractno=b.contractno and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update a set a.assigneename = b.custfullname from [payout].[dbo].[tbl_payoutfileT01] a,[payout].[dbo].[glregqueryR3T01] b where a.assigneeid=b.clientnumber and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] SET custfullname = custname , onersname = rs1name where custfullname is NULL and onersname is NULL and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 + "'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set custfullname = LOWER(custfullname) , onersname = LOWER(onersname) where custfullname is NOT NULL and T01_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"+ DateT01 +"'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 +"'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where onersname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '" + DateT01 + "'");
// 			
//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL");
//		  	
//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL");
//			 
//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL");

//			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set [T01_Remarks] = 'Ok To Process' , [current_Status] = 'REONE DONE' , [T01_finalRemarks] = 'OK TO PROCESS ONE RS' , T01_Flag='N' , [T01_assignto] = 'System Done' where custname = onersname and maturitydate = '"+ DateT01 + "'");

			// ==================================SHEETKRAFT ONE RS NAME FOR T01
			// CASES======================================

			jdbctemplate.update(
					"update [SheetKraft].[dbo].[tbl_SamplingOneRs] set formattedDate = CAST(RIGHT(upldate , 4 ) + SUBSTRING(upldate , 3 , 2 ) + LEFT (upldate , 2 ) as Date ) where formattedDate is null");

			jdbctemplate.update(
					"UPDATE a SET a.T01_SheetUplDate = (select max(formattedDate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.T01_Flag='Y' and a.T01_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[tbl_payoutfileT01] a");

			jdbctemplate.update(
					"UPDATE a SET a.T01_sheet_BeneName = b.Bene_Name, a.T01_onersaccno=b.CREDIT_ACCOUNT_NO,a.T01_onersifsc=b.IFSC_CODE,a.T01_bank_status=b.CURRENT_STATUS,a.T01_bank_remark=b.Remarks FROM [payout].[dbo].[tbl_payoutfileT01] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.T01_AccNo COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.T01_SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.formattedDate");

			// ==================================SHEETHRAFT END
			// ============================================================

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set custfullname= replace(custfullname,' ', '') , T01_sheet_BeneName= replace(T01_sheet_BeneName,' ', '') where custfullname is NOT NULL and T01_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set custfullname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custfullname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where custfullname is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] SET custfullname = custname  where custfullname is NULL  and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_sheet_BeneName = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(T01_sheet_BeneName, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where T01_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_sheet_BeneName = SUBSTRING(T01_sheet_BeneName,4,LEN(T01_sheet_BeneName)-1) where (T01_sheet_BeneName like 'mrs%') and T01_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_sheet_BeneName = SUBSTRING(T01_sheet_BeneName,3,LEN(T01_sheet_BeneName)-1) where (T01_sheet_BeneName like 'mr%' OR T01_sheet_BeneName like 'ms%') and T01_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_sheet_BeneName = SUBSTRING(T01_sheet_BeneName,5,LEN(T01_sheet_BeneName)-1) where (T01_sheet_BeneName like 'miss%') and T01_sheet_BeneName is NOT NULL");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set custfullname = LOWER(custfullname) , T01_sheet_BeneName = LOWER(T01_sheet_BeneName) where custfullname is NOT NULL and T01_sheet_BeneName is NOT NULL and  TRY_CONVERT(date,maturitydate,105) = '"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks='No Mandate Found'  where  T01_AccNo is null and T01_Flag = 'Y'  and TRY_CONVERT(date, maturitydate, 105) = '"
							+ DateT01 + "'");

			jdbctemplate.update("UPDATE [payout].[dbo].[tbl_payoutfileT01]  \r\n" + " SET\r\n"
					+ " T01_Remarks = 'Ok To Process', \r\n" + " T01_current_Status = 'REONE DONE', \r\n"
					+ "  T01_finalRemarks = 'OK TO PROCESS ONE RS',\r\n" + " T01_assignto = 'System Done' WHERE  \r\n"
					+ " T01_AccNo = T04_AccNo  \r\n" + " AND T04_Remarks like '%Ok To Process%'  \r\n"
					+ " AND (recvd != '' OR recvd IS NOT NULL) AND T01_Flag = 'Y'  \r\n"
					+ " AND (maturitydate != '' OR maturitydate IS NOT NULL) \r\n"
					+ " AND TRY_CONVERT(DATE, maturitydate, 105) = '" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'Discrepancy' , \r\n"
					+ " [current_Status] = 'DISCREPANCY POOL'  , T01_finalRemarks = 'Discrepancy' ,  T01_assignto = 'System Done' \r\n"
					+ " WHERE T04_Remarks like '%dis%'  \r\n" + " AND convert(date,maturitydate,105) = '" + DateT01
					+ "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'One Rs Not Found' , T04_assignto = 'System Done' where T01_sheet_BeneName IS NULL and T01_Flag = 'Y'  and T01_AccNo is not null  and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"UPDATE [payout].[dbo].[tbl_payoutfileT01] SET T01_Remarks = 'Ok To Process',  T01_finalRemarks = 'OK TO PROCESS ONE RS' ,  T01_assignto = 'System Done'  WHERE  (T01_AccNo = T04_AccNo)  \r\n"
							+ " AND (T01_AccNo = epmac) \r\n"
							+ " and (T04_Remarks='Ok To Process' or T04_finalRemarks ='OK TO PROCESS ONE RS')  and T01_Flag = 'Y'\r\n"
							+ " AND  convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set\r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL' \r\n" + "   WHERE  (T01_AccNo != T04_AccNo)  \r\n"
					+ " AND (T01_AccNo != epmac) and T01_Flag = 'Y'\r\n" + " AND  convert(date,maturitydate,105)='"
					+ DateT01 + "'");
			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set \r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' , \r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL'  \r\n"
					+ " WHERE   T01_Remarks='No Mandate Found' and T01_Flag = 'Y' \r\n"
					+ " AND  convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set  \r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL'  where T01_Flag = 'Y' and  reqntype = '' or reqntype is null\r\n"
					+ " AND  convert(date,maturitydate,105)='" + DateT01 + "'");
//			
//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set  \r\n"
//					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
//					+ " T01_finalRemarks = 'DATA ENTRY POOL'  where T01_Flag = 'Y' and  reqntype = '' or reqntype is null\r\n"
//					+ " AND  convert(date,maturitydate,105)='"+ DateT01 +"'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'Need To Be Check' ,  [current_Status] = 'REONE PENDING' where T01_AccNo=T04_AccNo and T01_AccNo = epmac and T04_Remarks = 'Need To Be Check' and T01_Flag = 'Y' and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'Need To Be Check' ,  [current_Status] = 'REONE PENDING' where T01_Remarks is null and T01_Flag = 'Y' and custfullname != T01_sheet_BeneName and T01_sheet_BeneName is not null  and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_Flag='N'  WHERE (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T01_sheet_BeneName,LEN(T01_sheet_BeneName)-5,LEN(T01_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T01_sheet_BeneName,0,7) or SUBSTRING(T01_sheet_BeneName,0,LEN(T01_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2))  and T04_Remarks  = 'Partial OK'  and T01_flag = 'Y'  and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_Flag='N'  WHERE T01_flag = 'Y' and T01_Remarks is null and (SUBSTRING(custfullname,LEN(custfullname)-5,LEN(custfullname)) = SUBSTRING(T01_sheet_BeneName,LEN(T01_sheet_BeneName)-5,LEN(T01_sheet_BeneName)) or SUBSTRING(custfullname,0,7) = SUBSTRING(T01_sheet_BeneName,0,7) or SUBSTRING(T01_sheet_BeneName,0,LEN(T01_sheet_BeneName)/2) = SUBSTRING(custfullname,0,LEN(custfullname)/2)) and convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_payoutfileT01]  SET T01_Remarks = 'Ok To Process',  T01_finalRemarks = 'OK TO PROCESS ONE RS' , T01_assignto = 'System Done' where custfullname = T01_sheet_BeneName and T01_bank_remark = 'Transaction Success'  and T04_Remarks not like 'Disc%' and T01_Flag = 'Y' and T01_Remarks is null and  convert(date,maturitydate,105)='"
							+ DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set  \r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' , \r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL'   where  T01_Flag = 'Y' and  \r\n"
					+ " T01_AccNo != epmac  and convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set  \r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL'  where T01_Flag = 'Y' and  epmac = 'NA' AND "
					+ " convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'One Rs Not Found' \r\n"
					+ " where T01_sheet_BeneName is NULL and T01_AccNo is not null\r\n"
					+ " and T01_Flag = 'Y' and epmac != 'NA' and  convert(date,maturitydate,105) = '" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set  \r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL'  where T01_Flag = 'Y' and  [recvd04]!=[recvd] and [recvd] is not null  AND "
					+ " convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set  \r\n"
					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' ,\r\n"
					+ " T01_finalRemarks = 'DATA ENTRY POOL'  where T01_Flag = 'Y' and  [recvd04] is  null  and [recvd] is not null  AND "
					+ " convert(date,maturitydate,105)='" + DateT01 + "'");

			jdbctemplate.update(
					"update [tbl_payoutfileT01] set T01_finalRemarks=T04_finalRemarks,T01_Remarks=T04_Remarks where [recvd04]=[recvd] and T04_finalRemarks like '%OK TO PROCESS%'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set   \r\n"
//					+ " T01_Remarks = 'DataEntryPool' , current_Status = 'DATA ENTRY POOL' , \r\n"
//					+ " T01_finalRemarks = 'DATA ENTRY POOL'   where T01_Flag = 'Y' and \r\n"
//					+ " T01_AccNo != epmac \r\n"
//					+ " and T01_Remarks != '%dis%' and convert(date,maturitydate,105)='"+ DateT01 +"'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set T01_Remarks = 'One Rs Not Found' where T01_sheet_BeneName is NULL and T01_Flag = 'Y' and convert(date,maturitydate,105) = '"
//							+ DateT01 + "'");

//			jdbctemplate.update(
//					"update [payout].[dbo].[tbl_payoutfileT01] set [T01_Remarks] = 'Ok To Process' , [current_Status] = 'REONE DONE' , [T01_finalRemarks] = 'OK TO PROCESS ONE RS' , [T01_assignto] = 'System Done' where custname = onersname and maturitydate = '"
//							+ DateT01 + "'");	
			// jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set
			// T01_Remarks =
			// 'Need To Be Check' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' where
			// onersname = 'NA' and maturitydate ='"+ DatelT01 + "'");
			// jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set
			// T01_Remarks
			// ='Partial OK' , [current_Status] = 'REONE PENDING' , T01_Flag='Y' WHERE
			// (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) =
			// SUBSTRING(onersname,LEN(onersname)-5,LEN(onersname)) or
			// SUBSTRING(custname,0,7) = SUBSTRING(onersname,0,7) or
			// SUBSTRING(onersname,0,LEN(onersname)/2) =
			// SUBSTRING(custname,0,LEN(custname)/2)) and remark is NULL and maturitydate =
			// '"+ DateT01 + "'");
			// jdbctemplate.update("update [payout].[dbo].[tbl_payoutfileT01] set
			// T01_Remarks =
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
	public boolean exepayinfileT30() {
		return companyinitiatedrepo.exepayinfileT30();
	}

	@Override
	public boolean exepayoutfileT30() {
		return companyinitiatedrepo.exepayoutfileT30();
	}

	@Override
	public boolean exepayoutfileT01() {
		return companyinitiatedrepo.exepayoutfileT01();

	}

	@Override
	public boolean exepayinfileT01() {
		return companyinitiatedrepo.exepayinfileT01();
	}

	@Override
	public boolean exepayoutfileT04() {
		return companyinitiatedrepo.exepayoutfileT04();
	}

	@Override
	public boolean exepayinfileT04() {
		return companyinitiatedrepo.exepayinfileT04();
	}

	@Override
	public List<String> discripancytag() {
		return companyinitiatedrepo.discripancytag();
	}

	@Override
	public boolean insertDataEntry(BaseFile coinitiated, String policyno) {
		return companyinitiatedrepo.insertDataEntry(coinitiated, policyno);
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
	public int getLatestCountDataEntry(String empId, String currentdate) {
		return companyinitiatedrepo.getLatestCountDataEntry(empId, currentdate);
	}

	@Override
	public int updateDataEntry(String userName) {
		return companyinitiatedrepo.updateDataEntry(userName);
	}

	@Override
	public BaseFile getappDetailsDataEntry(String userName) {
		return companyinitiatedrepo.getappDetailsDataEntry(userName);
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
	public BaseFile getappDetailsDiscrepancy(String userName) {
		return companyinitiatedrepo.getappDetailsDiscrepancy(userName);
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

	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {
		return companyinitiatedrepo.searchpolicyDataEntry(policyData);
	}

	@Override
	public boolean exequeryAnnuityEpm() {
		return companyinitiatedrepo.exequeryAnnuityEpm();
	}

	@Override
	public BaseFile oneRsNotDoneT180(BaseFile coinitiated, String policyno) {
		return companyinitiatedrepo.insertoneRsNotDoneT180(coinitiated, policyno);
	}

	@Override
	public boolean exeQueryEmpT_3() {
		return companyinitiatedrepo.exeQueryEmpT_03();
	}

	@Override
	public boolean exeQueryEmpT_90() {
		return companyinitiatedrepo.exeQueryEmpT_90();
	}

}