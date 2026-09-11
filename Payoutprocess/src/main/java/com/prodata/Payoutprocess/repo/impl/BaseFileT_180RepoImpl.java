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
import com.prodata.Payoutprocess.repo.BaseFileT_180Repo;

@Service
public class BaseFileT_180RepoImpl implements BaseFileT_180Repo {

	@Autowired
	private JdbcTemplate jdbctemplate;

	@Override
	public boolean exequerypayout() {

		String T_180Flag = jdbctemplate
				.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-180'", String.class);
		String T_04Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-04'",
				String.class);
		String T_01Flag = jdbctemplate.queryForObject("select flag from [COI_FileName] where fileName = 'Epm File-01'",
				String.class);

		if (T_180Flag.equals("N")) {

			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='GCB' and flag = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-180' and type='GCB'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='FRU' and flag = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-180' and type='FRU'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='EO' and flag = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-180' and type='EO'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus]  set total = (select count(*) from [payout].[dbo].[payoutfile] where type='MU' and flag = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-180' and type='MU'");

			jdbctemplate
					.update("update [payout].[dbo].[BaseFileStatus] set pending = total where [processName] = 'T-180'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set done = total-pending where processName='T-180'");

			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus]  set total = (select count(*) from [payout].[dbo].[payoutfile] where flag='Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate')  where processName ='countOfT180'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set partialOk = (select count(*) from [payout].[dbo].[payoutfile] where flag='Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate') where processName ='countOfT180'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set needToBeCheck = (select count(*) from [payout].[dbo].[payoutfile] where flag='Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate') where processName ='countOfT180'");

			jdbctemplate.update(
					"update [payout].[dbo].[baseFileSummary] set [countOfBaseFile] = (select count(*) from [payout].[dbo].[payoutfile] where [accno remark] != 'No Mandate') where fileCount = 'T-180'");
			jdbctemplate.update(
					"update [payout].[dbo].[baseFileSummary] set [mandateToBeAttached] = (select count(*) from [payout].[dbo].[payoutfile] where remark='One Rs Ok' and [accno remark] != 'No Mandate') where fileCount = 'T-180'");
			jdbctemplate.update(
					"update [payout].[dbo].[baseFileSummary] set [mandateToBeDetached] = (select count(*) from [payout].[dbo].[payoutfile] where remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where fileCount = 'T-180'");
			jdbctemplate.update(
					"update [payout].[dbo].[baseFileSummary] set [noMandateCount] = (select count(*) from [payout].[dbo].[payoutfile] where [accno remark]='No Mandate') where fileCount = 'T-180'");

		} else if (T_04Flag.equals("N")) {

			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='GCB' and [T04_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-04' and type='GCB'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='FRU' and [T04_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-04' and type='FRU'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='EO' and [T04_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-04' and type='EO'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus]  set total = (select count(*) from [payout].[dbo].[payoutfile] where type='MU' and [T04_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') where processName ='T-04' and type='MU'");
			jdbctemplate
					.update("update [payout].[dbo].[BaseFileStatus] set pending = total where [processName] = 'T-04'");
			jdbctemplate
					.update("update [payout].[dbo].[BaseFileStatus] set done = total-pending where processName='T-04'");
			jdbctemplate.update(
					"update BaseFileStatus set total = (select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='countOfT04'");
			jdbctemplate.update(
					"update BaseFileStatus set partialOk = (select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='countOfT04'");
			jdbctemplate.update(
					"update BaseFileStatus set needToBeCheck = (select count(*) from [payout].[dbo].[payoutfile] where T04_flag='Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='countOfT04'");

		} else if (T_01Flag.equals("N")) {

			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='GCB' and [T01_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='T-01' and type='GCB'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='FRU' and [T01_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='T-01' and type='FRU'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus] set total = (select count(*) from [payout].[dbo].[payoutfile] where type='EO' and [T01_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='T-01' and type='EO'");
			jdbctemplate.update(
					"update [payout].[dbo].[BaseFileStatus]  set total = (select count(*) from [payout].[dbo].[payoutfile] where type='MU' and [T01_flag] = 'Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='T-01' and type='MU'");
			jdbctemplate
					.update("update [payout].[dbo].[BaseFileStatus] set pending = total where [processName] = 'T-01'");
			jdbctemplate
					.update("update [payout].[dbo].[BaseFileStatus] set done = total-pending where processName='T-01'");
			jdbctemplate.update(
					"update BaseFileStatus set total = (select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='countOfT01'");
			jdbctemplate.update(
					"update BaseFileStatus set partialOk = (select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='countOfT01'");
			jdbctemplate.update(
					"update BaseFileStatus set needToBeCheck = (select count(*) from [payout].[dbo].[payoutfile] where T01_flag='Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and [accno remark] != 'Epm Acc') where processName ='countOfT01'");

		}

		return false;
	}

	@Override
	public boolean onerscanso() {

		jdbctemplate.update(
				"insert into [payout].[dbo].[onersconso] (policyno,beneficiaryName,accountno,ifsccode,paymentReason,uploadedBy,uploadedOn,ibankuploadtime,bankbenname,bankstatus,bankrefno,bankremarks,namematchstatus,finalstatus,statusremark,finalStatusBy,upldate,uplName) select policyno,lifeasianame,accountno,ifsccode,paymentreason,uploadedby,uploadedon,ibankuploadtime,bankbenename,bankstatus,bankrefno,bankremark,namematchstatus,finalstatus,statusremarks,finalstatusby,upl_date,upl_name  from [payout].[dbo].[onersdata] where finalstatus != 'FILE_GENERATED' and finalstatus != 'DATA_UPLOADED'");
		jdbctemplate.update(
				"update [payout].[dbo].[onersconso] set [ibankupldate] = ibankuploadtime where [ibankupldate] is NULL");
//		jdbctemplate.update(
//				"update [payout].[dbo].[onersconso] set [ibankupldate] = FORMAT(cast([ibankupldate] as date),'dd/MM/yyyy') where count is NULL");
		jdbctemplate.update(
				"with cte as(select * from [payout].[dbo].[onersconso] t1 where t1.[ibankupldate] = (select max([ibankupldate]) from [payout].[dbo].[onersconso] t2 where t2.bankrefno = t1.bankrefno))update cte set flag='Y'");
		
		jdbctemplate.update("delete from [payout].[dbo].[onersconso] where flag is NULL");
		
		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY bankrefno ORDER BY bankrefno) AS seq,count FROM [payout].[dbo].[onersconso])UPDATE t SET  count = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");
		
		jdbctemplate.update("delete from [payout].[dbo].[onersconso] where count <> '1'");
		
		jdbctemplate.update(
				"update [payout].[dbo].[onersconso]  set policyno= (RIGHT('00000000'+CAST(ISNULL(policyno,0) AS VARCHAR),8))");

		return false;
	}

	@Override
	public boolean exequeryAnnuityEpm() {

		jdbctemplate
				.update("update [payout].[dbo].[Annuity_emp] set [recvdate] = FORMAT(cast([recvdate] as date),'dd/MM/yyyy')");
		jdbctemplate.update("delete from [payout].[dbo].[Annuity_emp] where recvdate is NULL");
		jdbctemplate.update(
				"with cte as(select * from [payout].[dbo].[Annuity_emp] t1 where t1.recvdate = (select max(recvdate) from [payout].[dbo].[Annuity_emp] t2 where t2.policyno = t1.policyno)) update cte set flag='Y'");

		return false;
	}
	@Override
	public boolean exequeryemp() {

		jdbctemplate
				.update("update [payout].[dbo].[emp] set [recvdate] = FORMAT(cast([recvdate] as date),'dd/MM/yyyy')");
		jdbctemplate.update("delete from [payout].[dbo].[emp] where recvdate is NULL");
//		jdbctemplate.update(
//				"with cte as(select * from [payout].[dbo].[emp] t1 where t1.recvdate = (select max(recvdate) from [payout].[dbo].[emp] t2 where t2.policyno = t1.policyno)) update cte set flag='Y'");
//      Changes done by 09-07-2025

		jdbctemplate.update(
				"WITH cte AS (\r\n"
				+ "    SELECT *,\r\n"
				+ "           ROW_NUMBER() OVER (\r\n"
				+ "               PARTITION BY policyno\r\n"
				+ "               ORDER BY recvdate DESC\r\n"
				+ "           ) AS rn\r\n"
				+ "    FROM [payout].[dbo].[emp]\r\n"
				+ ")\r\n"
				+ "UPDATE t\r\n"
				+ "SET flag = 'Y'\r\n"
				+ "FROM [payout].[dbo].[emp] t\r\n"
				+ "JOIN cte ON t.policyno = cte.policyno \r\n"
				+ "WHERE cte.rn = 1;");

		return false;
	}

	@Override
	public boolean exepayoutfile() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1] set bankaccno = RTRIM(bankaccno)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1] set bankaccno = LTRIM(bankaccno)");
	//	jdbctemplate.update("delete from payinpayoutdetailsR1 where reqntype in ('1','A','8')");
//		jdbctemplate.update("with cte as(select * from [payout].[dbo].[payinpayoutdetailsR1] t1 where t1.effdate = (select max(effdate) from [payout].[dbo].[payinpayoutdetailsR1] t2 where t2.contractno = t1.contractno)) update cte set flag='Y'");
      //Query 09-07-2025
		
//		jdbctemplate.update("WITH ranked AS (\r\n"
//        		+ "    SELECT *, \r\n"
//        		+ "           ROW_NUMBER() OVER (\r\n"
//        		+ "               PARTITION BY contractno \r\n"
//        		+ "               ORDER BY CONVERT(DATE, effdate, 103) DESC\r\n"
//        		+ "           ) AS rn\r\n"
//        		+ "    FROM [payout].[dbo].[payinpayoutdetailsR1]\r\n"
//        		+ ")\r\n"
//        		+ "UPDATE ranked\r\n"
//        		+ "SET flag = 'Y'\r\n"
//        		+ "WHERE rn = 1");
		
		jdbctemplate.update("WITH ranked AS (\r\n"
				+ "    SELECT *, \r\n"
				+ "           ROW_NUMBER() OVER (\r\n"
				+ "               PARTITION BY contractno \r\n"
				+ "               ORDER BY TRY_CONVERT(DATE, effdate, 103) DESC\r\n"
				+ "           ) AS rn\r\n"
				+ "    FROM [payout].[dbo].[payinpayoutdetailsR1]\r\n"
				+ ")\r\n"
				+ "UPDATE ranked\r\n"
				+ "SET flag = 'Y'\r\n"
				+ "WHERE rn = 1");
		
		
	
		
		
		
		return false;
	}

	
	
	
	@Override
	public boolean exepayinfile() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2] set bankacckey = RTRIM(bankacckey)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2] set bankacckey = LTRIM(bankacckey)");

		return false;
	}

	@Override
	public boolean exepayoutfileT30() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1T30] set bankaccno = RTRIM(bankaccno)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1T30] set bankaccno = LTRIM(bankaccno)");
	//	jdbctemplate.update("delete from payinpayoutdetailsR1 where reqntype in ('1','A','8')");
//		jdbctemplate.update("with cte as(select * from [payout].[dbo].[payinpayoutdetailsR1] t1 where t1.effdate = (select max(effdate) from [payout].[dbo].[payinpayoutdetailsR1] t2 where t2.contractno = t1.contractno)) update cte set flag='Y'");
      //Query 09-07-2025
		
//		jdbctemplate.update("WITH ranked AS (\r\n"
//        		+ "    SELECT *, \r\n"
//        		+ "           ROW_NUMBER() OVER (\r\n"
//        		+ "               PARTITION BY contractno \r\n"
//        		+ "               ORDER BY CONVERT(DATE, effdate, 103) DESC\r\n"
//        		+ "           ) AS rn\r\n"
//        		+ "    FROM [payout].[dbo].[payinpayoutdetailsR1]\r\n"
//        		+ ")\r\n"
//        		+ "UPDATE ranked\r\n"
//        		+ "SET flag = 'Y'\r\n"
//        		+ "WHERE rn = 1");
		
		jdbctemplate.update("WITH ranked AS (\r\n"
				+ "    SELECT *, \r\n"
				+ "           ROW_NUMBER() OVER (\r\n"
				+ "               PARTITION BY contractno \r\n"
				+ "               ORDER BY TRY_CONVERT(DATE, effdate, 103) DESC\r\n"
				+ "           ) AS rn\r\n"
				+ "    FROM [payout].[dbo].[payinpayoutdetailsR1T30]\r\n"
				+ ")\r\n"
				+ "UPDATE ranked\r\n"
				+ "SET flag = 'Y'\r\n"
				+ "WHERE rn = 1");
		
		
		return false;
	}
	
	@Override
	public boolean exepayinfileT30() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2T30] set bankacckey = RTRIM(bankacckey)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2T30] set bankacckey = LTRIM(bankacckey)");

		return false;
	}

	
	@Override
	public boolean exepayinfileT01() {
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2T01] set bankacckey = RTRIM(bankacckey)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2T01] set bankacckey = LTRIM(bankacckey)");

		return false;
	}

	

	@Override
	public boolean exepayoutfileT01() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1T01] set bankaccno = RTRIM(bankaccno)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1T01] set bankaccno = LTRIM(bankaccno)");
	
		
		jdbctemplate.update("WITH ranked AS (\r\n"
        		+ "    SELECT *, \r\n"
        		+ "           ROW_NUMBER() OVER (\r\n"
        		+ "               PARTITION BY contractno \r\n"
        		+ "               ORDER BY CONVERT(DATE, effdate, 103) DESC\r\n"
        		+ "           ) AS rn\r\n"
        		+ "    FROM [payout].[dbo].[payinpayoutdetailsR1T01]\r\n"
        		+ ")\r\n"
        		+ "UPDATE ranked\r\n"
        		+ "SET flag = 'Y'\r\n"
        		+ "WHERE rn = 1");
		
		return false;
	}

	
	
	
	@Override
	public boolean exepayoutfileT04() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1T04] set bankaccno = RTRIM(bankaccno)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR1T04] set bankaccno = LTRIM(bankaccno)");
	
		
		jdbctemplate.update("WITH ranked AS (\r\n"
        		+ "    SELECT *, \r\n"
        		+ "           ROW_NUMBER() OVER (\r\n"
        		+ "               PARTITION BY contractno \r\n"
        		+ "               ORDER BY CONVERT(DATE, effdate, 103) DESC\r\n"
        		+ "           ) AS rn\r\n"
        		+ "    FROM [payout].[dbo].[payinpayoutdetailsR1T04]\r\n"
        		+ ")\r\n"
        		+ "UPDATE ranked\r\n"
        		+ "SET flag = 'Y'\r\n"
        		+ "WHERE rn = 1");
		
		return false;
	}

	@Override
	public boolean exepayinfileT04() {

		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2T04] set bankacckey = RTRIM(bankacckey)");
		jdbctemplate.update("update [payout].[dbo].[payinpayoutdetailsR2T04] set bankacckey = LTRIM(bankacckey)");

		return false;
	}

	@Override
	public boolean exeQueryEmpT_04() {

		jdbctemplate
				.update("update [payout].[dbo].[EPMT04] set [recvdate] = FORMAT(cast([recvdate] as date),'dd/MM/yyyy')");
		jdbctemplate.update("delete from [payout].[dbo].[EPMT04] where recvdate is NULL");
//		jdbctemplate.update(
//				"with cte as(select * from [payout].[dbo].[emp] t1 where t1.recvdate = (select max(recvdate) from [payout].[dbo].[emp] t2 where t2.policyno = t1.policyno)) update cte set flag='Y'");
//		jdbctemplate.update("WITH cte AS (\r\n"
//				+ "    SELECT * \r\n"
//				+ "    FROM [payout].[dbo].[EPMT04] t1 \r\n"
//				+ "    WHERE CONVERT(DATE, t1.recvdate, 103) = (\r\n"
//				+ "        SELECT MAX(CONVERT(DATE, t2.recvdate, 103))\r\n"
//				+ "        FROM [payout].[dbo].[EPMT04] t2 \r\n"
//				+ "        WHERE t2.policyno = t1.policyno\r\n"
//				+ "    )\r\n"
//				+ ")\r\n"
//				+ "UPDATE cte \r\n"
//				+ "SET flag = 'Y'");
		
		jdbctemplate.update(
				"WITH cte AS (\r\n"
				+ "    SELECT *,\r\n"
				+ "           ROW_NUMBER() OVER (\r\n"
				+ "               PARTITION BY policyno\r\n"
				+ "               ORDER BY recvdate DESC\r\n"
				+ "           ) AS rn\r\n"
				+ "    FROM [payout].[dbo].[EPMT04]\r\n"
				+ ")\r\n"
				+ "UPDATE t\r\n"
				+ "SET flag = 'Y'\r\n"
				+ "FROM [payout].[dbo].[EPMT04] t\r\n"
				+ "JOIN cte ON t.policyno = cte.policyno \r\n"
				+ "WHERE cte.rn = 1;");
		
		return false;
	}

	@Override
	public boolean exeQueryEmpT_01() {

		jdbctemplate.update("update [payout].[dbo].[emp] set [recvdate] = FORMAT(cast([recvdate] as date),'dd/MM/yyyy')");
		jdbctemplate.update("delete from [payout].[dbo].[emp] where recvdate is NULL");
		jdbctemplate.update("with cte as(select * from [payout].[dbo].[emp] t1 where t1.recvdate = (select max(recvdate) from [payout].[dbo].[emp] t2 where t2.policyno = t1.policyno)) update cte set flag='Y'");

		return false;
	}

	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select nrenro,reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason from [payout].[dbo].[payoutfile] where flag = 'Y' and [contractno] =  ? and remark='DataEntryPool' and current_Status = 'DATA ENTRY POOL' and [accno remark] != 'No Mandate'",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	
	@Override
	public BaseFile searchpolicyPartialOk(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac from [payout].[dbo].[payoutfile] where flag = 'Y' and [contractno] =  ? and remark='Partial OK' and current_Status = 'REONE PENDING' and [accno remark] != 'No Mandate'",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select nrenro,reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason from [payout].[dbo].[payoutfile] where flag = 'Y' and [contractno] =  ? and remark='Need To Be Check' and current_Status = 'REONE PENDING' and [accno remark] != 'No Mandate'",
				new BaseFileRowMapper(), policyData);

		return getdata;
	}

	@Override
	public BaseFile searchPolicyDiscrepancy(String policyData) {

		BaseFile getdata = null;

		getdata = jdbctemplate.queryForObject(
				"select reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason,finalRemark from [payout].[dbo].[payoutfile] where [contractno] =  ? and finalRemark = 'Discrepancy Maker' and discripancyreason not in ('NRE BANK ACCOUNT HOLDER','ACC HOLDER NAME MISMATCH')  and [accno remark] != 'No Mandate' ",

				new discrepancyRowMapper(), policyData);

		return getdata;
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where assignto=? and processdate=? and remark = 'Partial OK'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {

		BaseFile getData = null;

		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where flag='Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) nrenro,reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING' order by convert(date,maturitydate,105)",
						new BaseFileRowMapper());
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set assignto=?,appLockedDate=GETDATE() where contractno=(select top(1) contractno from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING' order by maturitydate Asc)",
						empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING'");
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

			baseFileModel.setNrenro(rs.getString("nrenro"));
			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custfullname"));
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
			baseFileModel.setDiscripancyreason(rs.getString("discripancyreason"));
			return baseFileModel;
		}
	}

	@Override
	public int updateUserPartial(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where [assignto] = ? and flag = 'Y' and remark = 'Partial OK' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING')",
				empId);

		return i;
	}
	
	@Override
	public int getLatestCountDataEntry(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where assignto=? and processdate=? and remark = 'DataEntryPool'",
				Integer.class, empId, currentdate);
	}

	@Override
	public int updateDataEntry(String userName) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [assignto] = ? and flag = 'Y' and remark = 'DataEntryPool' and [accno remark] != 'No Mandate' and current_Status = 'DATA ENTRY POOL')",
				userName);

		return i;
	}

	@Override
	public BaseFile getappDetailsDataEntry(String userName) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where flag='Y' and remark = 'DataEntryPool' and [accno remark] != 'No Mandate' and current_Status = 'DATA ENTRY POOL'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'DataEntryPool' and [accno remark] != 'No Mandate' and current_Status = 'DATA ENTRY POOL'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) nrenro,reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'DataEntryPool' and [accno remark] != 'No Mandate' and current_Status = 'DATA ENTRY POOL' order by convert(date,maturitydate,105)",
						new BaseFileRowMapper());
				
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set assignto=?,appLockedDate=GETDATE() where contractno=(select top(1) contractno from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'DataEntryPool' and [accno remark] != 'No Mandate' and current_Status = 'DATA ENTRY POOL' order by maturitydate Asc)",
						userName);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'DataEntryPool' and [accno remark] != 'No Mandate' and current_Status = 'DATA ENTRY POOL'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}
	

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where assignto=? and processdate=? and remark = 'Need To Be Check'",
				Integer.class, empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {

		BaseFile getData = null;

		try {
			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where flag='Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING'",
					Integer.class);
			jdbctemplate.update(
					"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING'");

			if (count > 0) {
				getData = jdbctemplate.queryForObject(
						"select top(1) nrenro,reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and (username is null or username = '')  and flag = 'Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING' order by convert(date,maturitydate,105)",
						new BaseFileRowMapper());
				
				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set assignto=?,username=?,appLockedDate=GETDATE() where contractno=(select top(1) contractno from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and flag = 'Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING' order by maturitydate Asc)",
						empId,empId);

				jdbctemplate.update(
						"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and flag='Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING'");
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
				"update [payout].[dbo].[payoutfile] set [assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [assignto] = ? and flag = 'Y' and remark = 'Need To Be Check' and [accno remark] != 'No Mandate' and current_Status = 'REONE PENDING')",
				empId);

		return i;
	}

	@Override
	public int getLatestCountDiscrepancy(String userName, String currentdate) {

		return jdbctemplate.queryForObject(
				"select count(*) from  [payout].[dbo].[payoutfile] where assignto=? and processdate=? and current_Status='DISCREPANCY POOL'",
				Integer.class, userName, currentdate);
	}

	@Override
	public BaseFile getappDetailsDiscrepancy(String userName) {

		BaseFile getData = null;
 
		try {

			int count = jdbctemplate.queryForObject(
					"select count(*) from [payout].[dbo].[payoutfile] where current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate'",
					Integer.class);
//			jdbctemplate.update(
//					"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate'");
			if (count > 0) {
 
//				getData = jdbctemplate.queryForObject(
//						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason,finalRemark from [payout].[dbo].[payoutfile] where  (assignto is null or assignto = '') and  finalRemark = 'Discrepancy Maker' and discripancyreason not in ('NRE BANK ACCOUNT HOLDER','ACC HOLDER NAME MISMATCH')  and [accno remark] != 'No Mandate' and MakerCheckerStatus!='"+ userName +"' order by convert(date,maturitydate,105)",
//						new discrepancyRowMapper());

				getData = jdbctemplate.queryForObject(
 						"select top(1) reqntype,remark,contractno,clientnumber,custfullname,appno,bankaccno,ifsccode,onersaccno,rs1name,onersifsc,bank_status,bank_remark,micrcode,mergeifsc,bankname,nmcode,branchname,maturitydate,type,assigneeid,assigneename,srcebus,deathdate,calldesc,recvd,epmac,discripancyreason,finalRemark from [payout].[dbo].[payoutfile] where   finalRemark = 'Discrepancy Maker' and discripancyreason not in ('NRE BANK ACCOUNT HOLDER','ACC HOLDER NAME MISMATCH')  and [accno remark] != 'No Mandate' and MakerCheckerStatus!='"+ userName +"' order by convert(date,maturitydate,105)",
 						new discrepancyRowMapper());

				
//				jdbctemplate.update(
//						"update [payout].[dbo].[payoutfile] set assignto=?,appLockedDate=GETDATE() where contractno=(select top(1) contractno from [payout].[dbo].[payoutfile] where (assignto is null or assignto = '') and current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate' order by convert(date,maturitydate,105))",
//						userName);

//				jdbctemplate.update(
//						"update [payout].[dbo].[payoutfile] set appLockedDate=null,assignto=NULL where appLockedDate < dateadd(mi,-15,getdate()) and current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate'");
			}

		} catch (Exception e) {
			getData = null;
			e.printStackTrace();
		}

		return getData;
	}

	private static class discrepancyRowMapper implements RowMapper<BaseFile> {
		@Override
		public BaseFile mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFile baseFileModel = new BaseFile();
			baseFileModel.setMainPaymentMode(rs.getString("reqntype"));
			baseFileModel.setRemarks(rs.getString("remark"));
			baseFileModel.setPolicyno(rs.getString("contractno"));
			baseFileModel.setClientid(rs.getString("clientnumber"));
			baseFileModel.setCustomername(rs.getString("custfullname"));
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
			baseFileModel.setDiscrepancyReason(rs.getString("discripancyreason"));
			baseFileModel.setFinalRemarks(rs.getString("finalRemark"));

			return baseFileModel;
		}
	}

	@Override
	public int updateUserDiscrepancy(String empId) {

		int i = 0;
		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [assignto] = NULL where ContractNo =(SELECT TOP (1) [ContractNo] FROM  [payout].[dbo].[payoutfile] where  [assignto] = ? and current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate')",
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
	public BaseFile insertoneRsNotDoneT180(BaseFile coinitiated, String policyno) {

		BaseFile getdata = null;

		jdbctemplate.update(
				"update [payout].[dbo].[payoutfile] set [bankaccno] = ? , [ifsccode] = ? , finalRemark = 'One Rs Not Found' , remark='One Rs Not Found' , current_Status = 'One Rs Not Found'  WHERE contractno=? ",
				coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),coinitiated.getPolicyno());

//		getdata = jdbctemplate.queryForObject(
//				"select ifsccode,T04_AccNo from tbl_payoutfileT04 where contractno=?",
//				new BaseFileRemarkUpdate(), policyno);

		return getdata;

	}

	
	@Override
	public boolean insertDataEntry(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						" Update [payout].[dbo].[payoutfile] set [bankaccno] = ? , [ifsccode] = ? , [nrenro] = ? , [reqntype] = ? , [onersaccno] = ? , [onersifsc] = ? ,\r\n"
						+ " [bank_status] = ? ,[bank_remark] = ? ,[mergeifsc] = ? ,[bankname] = ? ,[micrcode] = ? ,  [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , \r\n"
						+ " [discripancyreason] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark='Discrepancy Maker', [current_Status] = 'DISCREPANCY POOL',remark = 'Discrepancy' , MakerCheckerStatus = ? ,Bank_Proof = ? where contractno = ?",
						coinitiated.getVaccountnumber(), coinitiated.getIfsccode(), coinitiated.getNrenro(),coinitiated.getMainPaymentMode(),coinitiated.getOnersaccno(),coinitiated.getOnersifsc(),
						coinitiated.getBankStatus(), coinitiated.getBankRemarks(), coinitiated.getMergeifsc(),coinitiated.getBankname(),coinitiated.getMicrcode(),
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getDiscripancytag(),coinitiated.getUsername(), coinitiated.getBankproof(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {
	 				
//				BaseFile checkName = jdbctemplate.queryForObject("select bankaccno,reqntype,ifsccode from payoutfile where contractno = ?",new BaseFileRowMapper(), policyno);
 				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [bankaccno] = ? , [ifsccode] = ? , [nrenro] = ? , [reqntype] = ? , [onersaccno] = ? , [onersifsc] = ? ,"
						+ "[bank_status] = ? ,[bank_remark] = ? ,[mergeifsc] = ? ,[bankname] = ? ,[micrcode] = ? ,"
						+ "[kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ?, [discripancyreason] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark='Discrepancy Maker',[current_Status] = 'DISCREPANCY POOL' ,remark = 'Discrepancy' ,Bank_Proof = ? , MakerCheckerStatus = ?   where contractno = ? ",
						coinitiated.getVaccountnumber(), coinitiated.getIfsccode(), coinitiated.getNrenro(),coinitiated.getMainPaymentMode(),coinitiated.getOnersaccno(),coinitiated.getOnersifsc(),
						coinitiated.getBankStatus(), coinitiated.getBankRemarks(), coinitiated.getMergeifsc(),coinitiated.getBankname(),coinitiated.getMicrcode(),coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getAdddiscr(), coinitiated.getBankproof(),coinitiated.getUsername(),
						coinitiated.getPolicyno());

			} 
			else if (coinitiated.getCheckName().equals("Name matched,")) {
				
				String updateQuery = "UPDATE [payout].[dbo].[payoutfile]\r\n"
						+ "SET mandate_flag = \r\n"
						+ "    CASE   \r\n"
						+ "        WHEN bankaccno <> ? AND ifsccode <> ? AND reqntype <> ? THEN 'Change in account number ' + bankaccno + ', Change in IFSC ' + ifsccode + ', Change in REQN Type ' + reqntype\r\n"
						+ "        WHEN reqntype <> ? AND bankaccno <> ? THEN 'Change in REQN ' + reqntype + ', Change in Account Number ' + bankaccno\r\n"
						+ "        WHEN ifsccode <> ? AND reqntype <> ? THEN 'Change in IFSC ' + ifsccode + ', Change in REQN ' + reqntype\r\n"
						+ "        WHEN bankaccno <> ? AND ifsccode <> ? THEN 'Change in account number ' + bankaccno + ', Change in IFSC ' + ifsccode\r\n"
						+ "        WHEN bankaccno <> ? THEN 'Change in Account Number ' + bankaccno  \r\n"
						+ "        WHEN ifsccode <> ? THEN 'Change In IFSC ' + ifsccode \r\n"
						+ "        WHEN reqntype <> ? THEN 'Change In REQN ' + reqntype \r\n"
						+ "        ELSE mandate_flag  \r\n"
						+ "    END \r\n"
						+ "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getMainPaymentMode(),  coinitiated.getMainPaymentMode(), coinitiated.getVaccountnumber(),
						coinitiated.getIfsccode(),coinitiated.getMainPaymentMode(),coinitiated.getVaccountnumber(),
						coinitiated.getIfsccode(),coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getMainPaymentMode(), policyno);
			
				
				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [bankaccno] = ? , [ifsccode] = ? , [nrenro] = ? , [reqntype] = ? , [onersaccno] = ? , [onersifsc] = ? ,"
						+ "[bank_status] = ? ,[bank_remark] = ? ,[mergeifsc] = ? ,[bankname] = ? ,[micrcode] = ? ,  flag = 'Y' , status = ? ,"
						+ " finalRemark = 'OK TO PROCESS ONE RS',remark = 'Ok To Process', [current_Status] = 'REONE DONE',Bank_Proof = ?, "
						+ "nmcode = ? ,[assignto] = ? , [processdate] = ? ,[discripancyreason] = null where contractno = ?",
						coinitiated.getVaccountnumber(), coinitiated.getIfsccode(), coinitiated.getNrenro(),coinitiated.getMainPaymentMode(),coinitiated.getOnersaccno(),coinitiated.getOnersifsc(),
						coinitiated.getBankStatus(), coinitiated.getBankRemarks(), coinitiated.getMergeifsc(),coinitiated.getBankname(),coinitiated.getMicrcode(),coinitiated.getBankStatus(),
						coinitiated.getBankproof(),coinitiated.getNmcode(), coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getPolicyno());

			}
			else if (coinitiated.getCheckName().equals("Partial Ok")) {
				
				String updateQuery = "UPDATE [payout].[dbo].[payoutfile]\r\n"
						+ "SET mandate_flag = \r\n"
						+ "    CASE   \r\n"
						+ "        WHEN bankaccno <> ? AND ifsccode <> ? AND reqntype <> ? THEN 'Change in account number ' + bankaccno + ', Change in IFSC ' + ifsccode + ', Change in REQN Type ' + reqntype\r\n"
						+ "        WHEN reqntype <> ? AND bankaccno <> ? THEN 'Change in REQN ' + reqntype + ', Change in Account Number ' + bankaccno\r\n"
						+ "        WHEN ifsccode <> ? AND reqntype <> ? THEN 'Change in IFSC ' + ifsccode + ', Change in REQN ' + reqntype\r\n"
						+ "        WHEN bankaccno <> ? AND ifsccode <> ? THEN 'Change in account number ' + bankaccno + ', Change in IFSC ' + ifsccode\r\n"
						+ "        WHEN bankaccno <> ? THEN 'Change in Account Number ' + bankaccno  \r\n"
						+ "        WHEN ifsccode <> ? THEN 'Change In IFSC ' + ifsccode \r\n"
						+ "        WHEN reqntype <> ? THEN 'Change In REQN ' + reqntype \r\n"
						+ "        ELSE mandate_flag  \r\n"
						+ "    END \r\n"
						+ "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getMainPaymentMode(),  coinitiated.getMainPaymentMode(), coinitiated.getVaccountnumber(),
						coinitiated.getIfsccode(),coinitiated.getMainPaymentMode(),coinitiated.getVaccountnumber(),
						coinitiated.getIfsccode(),coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getMainPaymentMode(), policyno);
			
				
				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [bankaccno] = ? , [ifsccode] = ? , [nrenro] = ? , [reqntype] = ? , [onersaccno] = ? , [onersifsc] = ? ,"
						+ "[bank_status] = ? ,[bank_remark] = ? ,[mergeifsc] = ? ,[bankname] = ? ,[micrcode] = ? ,  flag = 'Y' , status = ? , "
						+ "remark = 'Partial OK', [current_Status] = 'REONE DONE',Bank_Proof = ?,nmcode = ? , [assignto] = ? , [processdate] = ?,[discripancyreason] = null where contractno = ?",
						coinitiated.getVaccountnumber(), coinitiated.getIfsccode(), coinitiated.getNrenro(),coinitiated.getMainPaymentMode(),coinitiated.getOnersaccno(),coinitiated.getOnersifsc(),
						coinitiated.getBankStatus(), coinitiated.getBankRemarks(), coinitiated.getMergeifsc(),coinitiated.getBankname(),coinitiated.getMicrcode(),coinitiated.getBankStatus(),
						coinitiated.getBankproof(),coinitiated.getNmcode(), coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getPolicyno());

				
				
			}

			else if (coinitiated.getCheckName().equals("Need To Check")) {
				
				String updateQuery = "UPDATE [payout].[dbo].[payoutfile]\r\n"
						+ "SET mandate_flag = \r\n"
						+ "    CASE   \r\n"
						+ "        WHEN bankaccno <> ? AND ifsccode <> ? AND reqntype <> ? THEN 'Change in account number ' + bankaccno + ', Change in IFSC ' + ifsccode + ', Change in REQN Type ' + reqntype\r\n"
						+ "        WHEN reqntype <> ? AND bankaccno <> ? THEN 'Change in REQN ' + reqntype + ', Change in Account Number ' + bankaccno\r\n"
						+ "        WHEN ifsccode <> ? AND reqntype <> ? THEN 'Change in IFSC ' + ifsccode + ', Change in REQN ' + reqntype\r\n"
						+ "        WHEN bankaccno <> ? AND ifsccode <> ? THEN 'Change in account number ' + bankaccno + ', Change in IFSC ' + ifsccode\r\n"
						+ "        WHEN bankaccno <> ? THEN 'Change in Account Number ' + bankaccno  \r\n"
						+ "        WHEN ifsccode <> ? THEN 'Change In IFSC ' + ifsccode \r\n"
						+ "        WHEN reqntype <> ? THEN 'Change In REQN ' + reqntype \r\n"
						+ "        ELSE mandate_flag  \r\n"
						+ "    END \r\n"
						+ "WHERE contractno = ?";

				jdbctemplate.update(updateQuery, coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getMainPaymentMode(),  coinitiated.getMainPaymentMode(), coinitiated.getVaccountnumber(),
						coinitiated.getIfsccode(),coinitiated.getMainPaymentMode(),coinitiated.getVaccountnumber(),
						coinitiated.getIfsccode(),coinitiated.getVaccountnumber(), coinitiated.getIfsccode(),
						coinitiated.getMainPaymentMode(), policyno);
			
				
				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [bankaccno] = ? , [ifsccode] = ? , [nrenro] = ? , [reqntype] = ? , [onersaccno] = ? , [onersifsc] = ? ,"
						+ "[bank_status] = ? ,[bank_remark] = ? ,[mergeifsc] = ? ,[bankname] = ? ,[micrcode] = ? ,  flag = 'Y' , status = ? , "
						+ "remark = 'Need To Be Check', [current_Status] = 'REONE PENDING',Bank_Proof = ?,nmcode = ?,[assignto] = ? ,"
						+ " [processdate] = ?,[discripancyreason] = null where contractno = ?",
						coinitiated.getVaccountnumber(), coinitiated.getIfsccode(), coinitiated.getNrenro(),coinitiated.getMainPaymentMode(),coinitiated.getOnersaccno(),coinitiated.getOnersifsc(),
						coinitiated.getBankStatus(), coinitiated.getBankRemarks(), coinitiated.getMergeifsc(),coinitiated.getBankname(),coinitiated.getMicrcode(),coinitiated.getBankStatus(),
						coinitiated.getBankproof(), coinitiated.getNmcode(),coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getPolicyno());

				
				
			}
//			else if (coinitiated.getReason().equals("Refer To Ipru")) {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and remark='Partial OK' and [accno remark] != 'No Mandate'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
//						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
//						coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//			} 
//			else {
//
//				jdbctemplate.update(
//						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ?  , [namediscripancy] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and remark='Partial OK' and [accno remark] != 'No Mandate'",
//						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
//						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
//						coinitiated.getBankproof(), coinitiated.getPolicyno());
//
//			}
//
		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertpartialok(BaseFile coinitiated, String policyno) {

		try {

			if (coinitiated.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [discripancyreason] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? ,finalRemark='Discrepancy Maker',[current_Status] = 'DISCREPANCY POOL',Bank_Proof = ?,MakerCheckerStatus = ?  where contractno = ? and remark='Partial OK' and [accno remark] != 'No Mandate'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getDiscripancytag(), coinitiated.getBankproof(), coinitiated.getUsername(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ?, [discripancyreason] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark='Discrepancy Maker',[current_Status] = 'REONE DONE',Bank_Proof = ?,MakerCheckerStatus = ?  where contractno = ? and remark='Partial OK' and [accno remark] != 'No Mandate'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getAdddiscr(), coinitiated.getBankproof(), coinitiated.getUsername(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and remark='Partial OK' and [accno remark] != 'No Mandate'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ?  , [namediscripancy] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark = 'OK TO PROCESS' ,  [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and remark='Partial OK' and [accno remark] != 'No Mandate'",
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
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [discripancyreason] = ? , [assignto] = ? , [processdate] = ? , finalRemark='Discrepancy Maker' ,  flag = 'N',  [current_Status] = 'DISCREPANCY POOL',Bank_Proof = ?,MakerCheckerStatus = ?   where contractno = ? and remark='Need To Be Check' and [accno remark] != 'No Mandate'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getDiscripancytag(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getBankproof(),coinitiated.getUsername(),
						coinitiated.getPolicyno());

				if (coinitiated.getDiscripancytag().equals("NRE BANK ACCOUNT HOLDER")) {
					jdbctemplate.update(
							"update [payout].[dbo].[payoutfile] set RepatFlag = 'Repat Case' where contractno=?",
							policyno);

				}

			} else if (coinitiated.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [discripancyreason] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? ,finalRemark='Discrepancy Maker', [current_Status] = 'REONE DONE',Bank_Proof = ?,MakerCheckerStatus = ?  where contractno = ? and remark='Need To Be Check' and [accno remark] != 'No Mandate'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getAdddiscr(), coinitiated.getUsername(), coinitiated.getRemarkdate(),
						coinitiated.getAdddiscr(), coinitiated.getBankproof(), coinitiated.getUsername(),
						coinitiated.getPolicyno());

			} else if (coinitiated.getReason().equals("Refer To Ipru")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? ,  [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , finalRemark='REFER TO IPRU' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and remark='Need To Be Check' and [accno remark] != 'No Mandate'",
						coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
						coinitiated.getUsername(), coinitiated.getRemarkdate(), coinitiated.getRemarks(),
						coinitiated.getBankproof(), coinitiated.getPolicyno());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [assignto] = ? , [processdate] = ? ,  flag = 'N' , status = ? , [finalRemark] = 'OK TO PROCESS' , [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and remark='Need To Be Check' and [accno remark] != 'No Mandate'",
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
	public boolean insertdiscrepancyCase(BaseFile coinitiated, String policyno) {

		if (coinitiated.getDiscripancytag() != "") {

			jdbctemplate.update(
 					"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [discripancyreason] = ?  ,   flag = 'D', status = ? , finalRemark='Discrepancy' ,[current_Status] = 'DISCREPANCY POOL',Bank_Proof = ?, checkername = ?  where contractno = ? and [accno remark] != 'No Mandate'",
 
					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getDiscripancytag() , coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getUsername(),coinitiated.getPolicyno());

		} else if (coinitiated.getAdddiscr() != "") {

			jdbctemplate.update(
 
					"UPDATE [payout].[dbo].[payoutfile] SET [kyc_name] = ?, [bankProof_Name] = ?,[namediscripancy] = ?, [discripancyreason] = ? , flag = 'D', status = ?, finalRemark = 'Discrepancy', [current_Status] = 'DISCREPANCY POOL', Bank_Proof = ?, checkername = ? WHERE  contractno = ?  AND [accno remark] != 'No Mandate'",

					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getReason(),
					coinitiated.getAdddiscr() , 
					coinitiated.getRemarks(), coinitiated.getBankproof(), coinitiated.getUsername(), coinitiated.getPolicyno());

		} else {

			jdbctemplate.update(
					"Update [payout].[dbo].[payoutfile] set [kyc_name] = ? , [bankProof_Name] = ? , [namediscripancy] = ? , [checkername] = ? ,  flag = 'N' , status = ? , [finalRemark] = 'OK TO PROCESS',setdiscrepancy = 'OK TO PROCESS' ,discripancyreason = null, [current_Status] = 'REONE DONE',Bank_Proof = ? where contractno = ? and finalRemark='Discrepancy Maker' and [accno remark] != 'No Mandate'",
					coinitiated.getKycName(), coinitiated.getBankProofName(), coinitiated.getCheckName(),
					coinitiated.getUsername(), coinitiated.getRemarks(),
					coinitiated.getBankproof(), coinitiated.getPolicyno());

		}

		return false;
	}

	@Override
	public List<BaseFileStatus> baseFileStatus() {

		List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();

		l = jdbctemplate.query(
				"select type,total,done,pending from [payout].[dbo].[BaseFileStatus] where processName='T-180'",
				new statusRowMapper());

		return l;
	}

	private static class statusRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus baseFileStatus = new BaseFileStatus();
			baseFileStatus.setType(rs.getString("type"));
			baseFileStatus.setTotal_T180(rs.getString("total"));
			baseFileStatus.setDone_T180(rs.getString("done"));
			baseFileStatus.setPending_T180(rs.getString("pending"));
			return baseFileStatus;
		}
	}

	@Override
	public List<BaseFileStatus> countOfT180() {

		List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();

		l = jdbctemplate.query(
				"select total,partialOk,needToBeCheck from [payout].[dbo].[BaseFileStatus] where processName='countOfT180'",
				new mainCountRowMapper());

		return l;
	}

	private static class mainCountRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus mainCount = new BaseFileStatus();
			mainCount.setTotalCount_T180(rs.getString("total"));
			mainCount.setTotalPartialOk_T180(rs.getString("partialOk"));
			mainCount.setTotalNeedToBeCheck_T180(rs.getString("needToBeCheck"));
			return mainCount;
		}
	}

	@Override
	public boolean exeQueryEmpT_03() {

		jdbctemplate
				.update("update [payout].[dbo].[EPMT30] set [recvdate] = FORMAT(cast([recvdate] as date),'dd/MM/yyyy')");
		jdbctemplate.update("delete from [payout].[dbo].[EPMT30] where recvdate is NULL");
		//08-07-2025 chnage done
//		jdbctemplate.update(
//				"with cte as(select * from [payout].[dbo].[EPMT30] t1 where t1.recvdate = (select max(recvdate) from [payout].[dbo].[EPMT30] t2 where t2.policyno = t1.policyno)) update cte set flag='Y'");

		jdbctemplate.update(
				"WITH cte AS (\r\n"
				+ "    SELECT *,\r\n"
				+ "           ROW_NUMBER() OVER (\r\n"
				+ "               PARTITION BY policyno\r\n"
				+ "               ORDER BY recvdate DESC\r\n"
				+ "           ) AS rn\r\n"
				+ "    FROM [payout].[dbo].[EPMT30]\r\n"
				+ ")\r\n"
				+ "UPDATE t\r\n"
				+ "SET flag = 'Y'\r\n"
				+ "FROM [payout].[dbo].[EPMT30] t\r\n"
				+ "JOIN cte ON t.policyno = cte.policyno \r\n"
				+ "WHERE cte.rn = 1;");

		return false;
	}

	@Override
	public boolean exeQueryEmpT_90() {

		jdbctemplate
				.update("update [payout].[dbo].[epmt90] set [recvdate] = FORMAT(cast([recvdate] as date),'dd/MM/yyyy')");
		jdbctemplate.update("delete from [payout].[dbo].[epmt90] where recvdate is NULL");
		jdbctemplate.update(
				"with cte as(select * from [payout].[dbo].[epmt90] t1 where t1.recvdate = (select max(recvdate) from [payout].[dbo].[epmt90] t2 where t2.policyno = t1.policyno)) update cte set flag='Y'");

		return false;
	}

	
	


	


	

}
