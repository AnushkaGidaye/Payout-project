package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.FinopsPayoutMisModel;
import com.prodata.Payoutprocess.repo.FinopsMisRepo;

@Component
@Service
public class FinopsMISRepoImpl implements FinopsMisRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [filename] from [payout].[dbo].[FinopsMISUpload] where flag='Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFile() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[FinopsMISExportFilename] where flag='Y'", String.class);

	}

	@Override
	public boolean executquery() {
//		jdbctemplate.update(
//				"INSERT INTO [payout].[dbo].[tbl_FinopsMISBaseFile] (Callid, RecvdDate, CallType, Subtype, Callcategory, Policyno, Owner,\r\n"
//						+ "    Callsource, Location1, State, Calldesc, Custid, Applicationno, Callstatus, ExpectedCloserDate,\r\n"
//						+ "     Recvdby, Prodcode,upl_name,upl_date)\r\n"
//						+ "SELECT c.callid, c.recvddatedateformat, c.calltype, c.subtype, c.callcategory,c.policyno, c.owner, c.callsource, c.location1, c.state, c.calldesc, c.custid, c.applicationno,\r\n"
//						+ "c.callstatus, c.expectedclosuredatetime, c.recvdby, c.prodcode,c.upl_name, c.upl_date\r\n"
//						+ "FROM [payout].[dbo].[cncfile] c WHERE  \r\n" + "    c.subtype NOT LIKE 'Hold%'\r\n"
//						+ "    AND c.owner = 'Finops - Payouts' AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[tbl_FinopsMISBaseFile] f WHERE f.Callid = c.callid )");
	
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsMISBaseFile]");

//		jdbctemplate.update(
//				"INSERT INTO [payout].[dbo].[tbl_FinopsMISBaseFile] (Callid, RecvdDate, CallType, Subtype, Callcategory, Policyno, Owner,\r\n"
//						+ "    Callsource, Location1, State, Calldesc, Custid, Applicationno, Callstatus, ExpectedCloserDate,\r\n"
//						+ "     Recvdby, Prodcode,upl_name,upl_date)\r\n"
//						+ "SELECT c.callid, c.recvddatedateformat, c.calltype, c.subtype, c.callcategory,c.policyno, c.owner, c.callsource, c.location1, c.state, c.calldesc, c.custid, c.applicationno,\r\n"
//						+ "c.callstatus, c.expectedclosuredatetime, c.recvdby, c.prodcode,c.upl_name, c.upl_date\r\n"
//						+ "FROM [payout].[dbo].[cncfile] c WHERE  \r\n" + "    c.subtype NOT LIKE 'Hold%' And subtype NOT LIKE '%Savings Wallet%' \r\n"
//								+ "   And  subtype NOT LIKE '%client level payout%'\r\n"
//						+ "    AND c.owner = 'Finops - Payouts'");

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[tbl_FinopsMISBaseFile] (Callid, RecvdDate, CallType, Subtype, Callcategory, Policyno, Owner,\r\n"
						+ "    Callsource, Location1, State, Calldesc, Custid, Applicationno, Callstatus, ExpectedCloserDate,\r\n"
						+ "     Recvdby, Prodcode,upl_name,upl_date)\r\n"
						+ "SELECT c.callid, c.recvddatedateformat, c.calltype, c.subtype, c.callcategory,c.policyno, c.owner, c.callsource, c.location1, c.state, c.calldesc, c.custid, c.applicationno,\r\n"
						+ "c.callstatus, c.expectedclosuredatetime, c.recvdby, c.prodcode,c.upl_name, c.upl_date\r\n"
						+ "FROM [payout].[dbo].[cncfile] c WHERE  \r\n" + "    c.subtype NOT LIKE 'Hold%' And c.subtype NOT LIKE '%Savings Wallet%' \r\n"
								+ "   And  c.subtype NOT LIKE '%client level payout%' and  c.subtype Not like '%Surrender related%'  and c.subtype Not like '%Policy related%' and c.subtype Not like '%Fraud Refund%'\r\n"
						+ "    AND c.owner = 'Finops - Payouts'");
		
		jdbctemplate.update("DELETE a FROM [payout].[dbo].[tbl_FinopsMISBaseFile] a JOIN [payout].[dbo].[tbl_FinRemovalSubtype] b ON a.Subtype = b.Subtype");
		
		jdbctemplate.update(
				"update  a set a.HOLD=b.source ,a.HOLDReason=b.subtype   from  [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[holdfile] b \r\n"
						+ "where a.Policyno=b.[contract no] and ( b.calltype!='Transfer of Funds' OR b.calltype is null) ");
		jdbctemplate.update(
				"update  a set a.ChannelDescription=b.[Channel description_9]   from  [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[IBankCNC] b \r\n"
						+ "where a.callid=b.callid");
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set ChannelDescription='ICICI Channel'  where ChannelDescription is not null");
		jdbctemplate.update(
				"update a set a.subgrpAssigneeByFinops=b.subgroup,a.Reason=b.[notes by assignor],a.DateAssign=b.dateassign  from [payout].[dbo].[tbl_FinopsMISBaseFile] a ,[payout].[dbo].[tbl_assigneeByFinopsMIS] b where a.callid=b.callid");
		jdbctemplate.update(
				"update a set a.callidSparc=b.CallID  from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_SpaarcAssignmentFinops] b where a.Callid=b.CallID");
		
//		jdbctemplate.update( new changes
//				"update a set a.callidSparc=b.CallID  from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_SpaarcAssignmentFinops] b where a.Callid=b.CallID");
//	
		
		jdbctemplate.update(
				"update a set a.callstatusCallClose=b.CallStatus from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_FinopsMisCallClose] b where a.Callid=b.CallID");
		jdbctemplate.update(
				"update a set a.allCordysVendor=b.VENDOR   from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_CordysFinopsMIs] b where  a.Callid=b.Callid"); 
		
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_FinopsMISBaseFile] SET TodaysDate = CONVERT(varchar, GETDATE(), 105) WHERE TodaysDate IS NULL");
		
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set days=DATEDIFF(day, CONVERT(DATE, RecvdDate, 103), CONVERT(DATE, GETDATE(), 103))");
		
		jdbctemplate.update("UPDATE [payout].[dbo].[tbl_FinopsMISBaseFile] SET DaysAssignAgeing = DATEDIFF(day, CAST(DateAssign AS DATE), GETDATE()) WHERE DateAssign IS NOT NULL AND DateAssign != '';");

		jdbctemplate.update(
				"update a set a.AssignAging=b.Ageing from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsAging] b where a.DaysAssignAgeing=b.Days");
		
		jdbctemplate.update(
				"update a set a.Ageing=b.Ageing,a.bodAging=b.BodAgeing from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsAging] b where a.Days=b.Days");
		
		
		jdbctemplate.update("WITH MaxAuthDateCTE AS (\r\n"
				+ "    SELECT \r\n"
				+ "        ContractNo, \r\n"
				+ "        MAX(authdate) AS MaxAuthDate\r\n"
				+ "    FROM \r\n"
				+ "        [tbl_TotElectronic]\r\n"
				+ "    GROUP BY \r\n"
				+ "        ContractNo\r\n"
				+ "),\r\n"
				+ "FilteredTotElectronic AS (\r\n"
				+ "    SELECT \r\n"
				+ "        te.prn, \r\n"
				+ "        te.ContractNo, \r\n"
				+ "        te.Remarks\r\n"
				+ "    FROM \r\n"
				+ "        [tbl_TotElectronic] te\r\n"
				+ "    INNER JOIN \r\n"
				+ "        MaxAuthDateCTE mad ON te.ContractNo = mad.ContractNo AND te.authdate = mad.MaxAuthDate\r\n"
				+ ")\r\n"
				+ "UPDATE \r\n"
				+ "    [payout].[dbo].[tbl_FinopsMISBaseFile]\r\n"
				+ "SET \r\n"
				+ "    PRN = tot.prn,\r\n"
				+ "    ELETOTSTATUS = tot.Remarks,\r\n"
				+ "    Remarks = tot.Remarks\r\n"
				+ "FROM \r\n"
				+ "    FilteredTotElectronic AS tot\r\n"
				+ "WHERE \r\n"
				+ "    [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo\r\n"
				+ "    AND [payout].[dbo].[tbl_FinopsMISBaseFile].days IN (0, 1)");
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] \r\n" + "	set PRN = tot.prn,\r\n"
//				+ "	ELETOTSTATUS=tot.Remarks, Remarks = tot.Remarks\r\n" + "    from (select max(prn) prn,ContractNo,Remarks\r\n"
//				+ "				from [tbl_TotElectronic] group by ContractNo,ContractNo, Remarks,Remarks) tot\r\n"
//				+ "	where [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo  AND [payout].[dbo].[tbl_FinopsMISBaseFile].days IN (0, 1)");
//		
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] \r\n" + "	set PRN = tot.PRNNo,\r\n"
//				+ "	 CPD_SPOOL=tot.StandardRemarks,Remarks = tot.StandardRemarks\r\n"
//				+ "    from ( select max(PRNNo) PRNNo,ContractNo,StandardRemarks\r\n"
//				+ "				from [tbl_totcheque] group by ContractNo, StandardRemarks) tot\r\n" 
//				+ "	where [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo  AND [payout].[dbo].[tbl_FinopsMISBaseFile].days IN (0, 1)");
//		
		// tbl change in live uncomment query 
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] \r\n" + "	set PRN = tot.PRNNo,\r\n"
//				+ "	 Remarks = tot.StandardRemarks\r\n"
//				+ "    from ( select max(PRNNo) PRNNo,ContractNo,StandardRemarks\r\n"
//				+ "				from [tbl_Livetotcheque] group by ContractNo, StandardRemarks) tot\r\n" 
//				+ "	where [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo");
		
		jdbctemplate.update("WITH MaxAuthDateCTE AS (SELECT ContractNo, MAX(authdate) AS MaxAuthDate FROM [tbl_totcheque] GROUP BY  ContractNo),\r\n"
				+ "FilteredTotElectronic AS (SELECT te.PRNNo, te.ContractNo, te.StandardRemarks FROM [tbl_totcheque] te INNER JOIN MaxAuthDateCTE mad \r\n"
				+ "ON te.ContractNo = mad.ContractNo AND te.authdate = mad.MaxAuthDate)\r\n"
				+ "UPDATE [payout].[dbo].[tbl_FinopsMISBaseFile] SET PRN = tot.PRNNo,CPD_SPOOL = tot.StandardRemarks,Remarks = tot.StandardRemarks\r\n"
				+ "FROM FilteredTotElectronic AS tot WHERE  [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo AND \r\n"
				+ "[payout].[dbo].[tbl_FinopsMISBaseFile].days IN (0, 1)");
		
		jdbctemplate.update(
				"update a set a.PrnSpool=b.REQNNO from [payout].[dbo].[tbl_FinopsMISBaseFile]  a, [payout].[dbo].[tbl_disbursalspool] b where a.Policyno=b.CHDRNUM");
	jdbctemplate.update("update a set a.StopCallID=b.CallId,a.STOPPAYMENTSTATUS=b.PRNNo from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_StopPaymentFinops] b where a.Callid=b.CallId");
//		jdbctemplate.update(
//				"UPDATE [payout].[dbo].[tbl_FinopsMISBaseFile] SET TodaysDate = CONVERT(varchar, GETDATE(), 105) WHERE TodaysDate IS NULL");
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set days=DATEDIFF(day, CONVERT(DATE, RecvdDate, 103), CONVERT(DATE, GETDATE(), 103))");
//		jdbctemplate.update(
//				"update a set a.Ageing=b.Ageing from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsAging] b where a.Days=b.Days");
		jdbctemplate.update(
				"update a set a.OwnerWiseSubtypes=b.OwnerwiseSubtypes,a.OWNERSHIP=b.OWNERSHIP,a.PD_OWNERSHIP=b.PDOWNERSHIP from [payout].[dbo].[tbl_FinopsMISBaseFile] a, [payout].[dbo].[tbl_FinopsOwnership] b  where a.subtype=b.subtype");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes=Subtype  where OwnerwiseSubtypes is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Excess Refund' where Subtype like '%Excess Refund%'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='OTHER' where Subtype='Release Non Serviceable Hold'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal' where Subtype='SU / PW Reversal'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes = CONCAT(OwnerWiseSubtypes, ' (LEGAL)') ,PD_OWNERSHIP='Akshata Labde',OWNERSHIP='PRODATA - MUMBAI'  where Callsource='legal'");
		
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set Subtype='Groups - Excess Refund',OwnerWiseSubtypes='Excess Refund (GL)'  where Subtype='Erroneous Payment' and Prodcode like 'G%'");
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal (GL)',PD_OWNERSHIP='Dinesh Rajbhar',OWNERSHIP='CAMS - MUMBAI' where Prodcode like 'G%'   and OwnerWiseSubtypes='Surrender & Partial Withdrawal'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Freelook & Refund of Premium (GL)',PD_OWNERSHIP='Dinesh Rajbhar',OWNERSHIP='CAMS - MUMBAI' where Prodcode like 'G%'   and OwnerWiseSubtypes='Freelook & Refund of Premium'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='New Business Refund (GL)',PD_OWNERSHIP='Dinesh Rajbhar',OWNERSHIP='CAMS - MUMBAI' where Prodcode like 'G%'  and OwnerWiseSubtypes='New Business Refund'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Excess Refund (GL)',PD_OWNERSHIP='Dinesh Rajbhar',OWNERSHIP='CAMS - MUMBAI' where Prodcode like 'G%'   and OwnerWiseSubtypes='Excess Refund'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set PD_OWNERSHIP='Mangesh G' , OWNERSHIP='IPRU',RegulatoryTAT='Non Regulatory'where  OwnerWiseSubtypes='Cheque Reprocessing' and Callcategory='InternalTrackin' and Callsource='Finops- Annuity'");
	
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set PD_OWNERSHIP='Ankesh Shigvan' , OWNERSHIP='IPRU' where  OwnerWiseSubtypes='Cheque Reprocessing' and Callcategory='InternalTrackin' and Callsource='SPC'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set PD_OWNERSHIP='Vilas Gad', OWNERSHIP='IPRU',RegulatoryTAT='Non Regulatory' where  OwnerWiseSubtypes='Cheque Reprocessing' and Callcategory='InternalTrackin' and Callsource='Finops'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set RegulatoryTAT='Regulatory'  where Callcategory='Request'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set RegulatoryTAT='Regulatory'  where OwnerWiseSubtypes='Co Initiated Payouts' and Callcategory='InternalTrackin'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set RegulatoryTAT='Non Regulatory' where  RegulatoryTAT is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal (CAMS)',PD_OWNERSHIP='CAMS - CHENNAI' ,OWNERSHIP='CAMS - CHENNAI' where allCordysVendor='CAMS' and OwnerWiseSubtypes='Surrender & Partial Withdrawal'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal (DATAMATICS)',PD_OWNERSHIP='DATAMATICS' ,OWNERSHIP='DATAMATICS' where allCordysVendor='DATAMATICS' and OwnerWiseSubtypes='Surrender & Partial Withdrawal'");
		
		
		//new Query 
		
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Excess Refund(GL)' where Subtype in ( 'Group - Excess Refund' ,'Groups - Excess Refund')");
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal(GL)' where Subtype in ('Group-Surrender & Partial Withdrawal','Groups-Surrender & Partial Withdrawal')");
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Freelook & Refund of Premium(GL)' where Subtype in ('Group-Freelook & Refund of Premium','Groups-Freelook & Refund of Premium')");
//		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='New Business Refund(GL)' where Subtype in ('Groups - New Business Refund','Groups-New Business Refund')");
//		
		

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal (PD)',PD_OWNERSHIP='Akshata Labde',OWNERSHIP='PRODATA - MUMBAI' where OwnerWiseSubtypes='Surrender & Partial Withdrawal'");
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Call Closed',FinalREMARK='Call Closed' where callstatusCallClose='CLOSED'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Policy on hold',FinalREMARK='Policy on hold' where HOLD is not  null and STANDARDREMARK is null");
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Payment Processed / Disbursal Pending',FinalREMARK='Payments pending for disbursal' WHERE ( Remarks LIKE '%Hold%' OR Remarks LIKE '%Pending%' OR Remarks like '%Process%' or Remarks like '%Dispatched%'  or  Remarks like '%DISBURSAL_ELIGIBLE%') and   STANDARDREMARK is null ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Payment Processed / Disbursal Pending',FinalREMARK='Payments pending for disbursal' where PrnSpool is not null and  STANDARDREMARK is null ");
//		

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Branch' ,FinalREMARK='Pending with Branch' where subgrpAssigneeByFinops in ('Branch','Rural','Spoke','Priority Cycle') and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to CSU Resolution',FinalREMARK='Pending with CSU Resolution' where subgrpAssigneeByFinops='CSU-Corres' and  STANDARDREMARK is null ");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to SPC',FinalREMARK='Pending with SPC'  where subgrpAssigneeByFinops='SPC' and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to SRU',FinalREMARK='Pending with SRU' where subgrpAssigneeByFinops='SRU' and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to COPS',FinalREMARK='Pending with COPS' where subgrpAssigneeByFinops in ('COPS','COPS New Business') and  STANDARDREMARK is null");
		
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Group Annuity',FinalREMARK='Pending with Group Annuity'  where subgrpAssigneeByFinops='Group Annuity' and  STANDARDREMARK is null");
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Group Ops',FinalREMARK='Pending with Group Ops'  where subgrpAssigneeByFinops='Group Ops' and  STANDARDREMARK is null");
	
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Group Claims',FinalREMARK='Pending with Group Claims'  where subgrpAssigneeByFinops='Group Claims' and  STANDARDREMARK is null");
	
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Legal',FinalREMARK='Pending with Legal'  where subgrpAssigneeByFinops='Legal' and  STANDARDREMARK is null");
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Central Misselling',FinalREMARK='Pending with Central Misselling'  where subgrpAssigneeByFinops='Central Misselling' and  STANDARDREMARK is null");
	
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Fresh Cases Received' ,FinalREMARK='WIP' where STANDARDREMARK is  null and Days  between 0 and 1");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Under Processing - Reversal Reprocess' ,FinalREMARK='WIP' where Remarks like '%REVERSED%' and STANDARDREMARK='Fresh Cases Received'");
		
		
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Payment Processed / Disbursal Pending',FinalREMARK='Payments pending for disbursal' WHERE ( Remarks LIKE '%Hold%' OR Remarks LIKE '%Pending%' OR Remarks like '%Process%' or Remarks like '%Dispatched%'  or  Remarks like '%DISBURSAL_ELIGIBLE%') and STANDARDREMARK='Fresh Cases Received'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Payment Processed / Disbursal Pending',FinalREMARK='Payments pending for disbursal' where PrnSpool is not null and  STANDARDREMARK='Fresh Cases Received'");
	
		
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Under Processing - Payment Creation' ,FinalREMARK='WIP' where STANDARDREMARK is null");
		
	    jdbctemplate.update("update [tbl_FinopsMISBaseFile] set STANDARDREMARK='Send to Stop Payment/Unclaimed',FinalREMARK='WIP'  where STANDARDREMARK in ('Under Processing - Payment Creation','Payment Processed / Disbursal Pending') and StopCallID is not null");

		
	    
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile]  set ChannelDescription='Other Channel' where ChannelDescription is null");
	   
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Under Processing-Hold Release Today' ,FinalREMARK='WIP',HOLD=null,HOLDReason='null' where HOLD like 'spl%' and (Days not in ('0','1','2','3') or Prodcode like 'G%' or ChannelDescription='ICICI Channel')");
		
		
		
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal (CAMS)',PD_OWNERSHIP='CAMS - CHENNAI', OWNERSHIP='CAMS - CHENNAI'  where UNCLAIMSTATUS='Belong to CAMS'");
		
		//new query
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Under processing-Resolution Received'  where callidSparc is not null and STANDARDREMARK='Under Processing - Payment Creation'");

		jdbctemplate.update(
				"update a set a.PayoutSpoc=b.PayoutSpoc from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsMisSPOCRegICICI] b where a.OwnerWiseSubtypes=b.RegulatorySubType and a.RegulatoryTAT='Regulatory' and a.ChannelDescription='ICICI Channel'");

		jdbctemplate.update(
				"update a set a.PayoutSpoc=b.PayoutSpoc from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsMisSPOCRegOther] b where a.OwnerWiseSubtypes=b.RegulatorySubType and a.RegulatoryTAT='Regulatory' and a.ChannelDescription='Other Channel'");

		jdbctemplate.update(
				"update a set a.PayoutSpoc=b.PayoutSpoc from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsMisSPOCNonRegICICI] b where a.OwnerWiseSubtypes=b.RegulatorySubType and a.RegulatoryTAT='Non Regulatory' and a.ChannelDescription='ICICI Channel'");

		jdbctemplate.update(
				"update a set a.PayoutSpoc=b.PayoutSpoc from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsMisSPOCNonRegOther] b where a.OwnerWiseSubtypes=b.RegulatorySubType and a.RegulatoryTAT='Non Regulatory' and a.ChannelDescription='Other Channel'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set PD_OWNERSHIP='Dinesh Rajbhar' ,OWNERSHIP='CAMS - MUMBAI',OwnerWiseSubtypes=CONCAT (OwnerWiseSubtypes,' (GL)')  "
				+ "where PD_OWNERSHIP='Priya P' and ChannelDescription='ICICI Channel' and OwnerWiseSubtypes in ('New Business Refund','Freelook & Refund of Premium')");
	
		
	    jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set PayoutSpoc='Dinesh Rajbhar' where  OwnerWiseSubtypes in ('New Business Refund (GL)','Freelook & Refund of Premium (GL)')");
	    
		jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_FinopsMISBaseFileCallClose] SELECT * FROM [payout].[dbo].[tbl_FinopsMISBaseFile]   where FinalREMARK='Call Closed' or OwnerWiseSubtypes='Co Initiated Payouts (LEGAL)'");
		
		
		jdbctemplate.update("delete [payout].[dbo].[tbl_FinopsMISBaseFile] where FinalREMARK='Call Closed' or OwnerWiseSubtypes='Co Initiated Payouts (LEGAL)'");
		
		jdbctemplate.update("delete [payout].[dbo].[tbl_FinopsMISBaseFile] where Subtype   in ('Return to Origin','Ibank Partial Withdrawal','Release Non Serviceable Hold','Client Level Payout','Payout Not Received','Claim Intimation')");

		return false;
	}

	@Override
	public List<FinopsPayoutMisModel> finopsMis() {

	
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");


		
		final String query = "select RecvdDate,CallType,Subtype,OwnerWiseSubtypes,Callcategory,RegulatoryTAT,Callid,Policyno,Owner,Callsource,Location1\r\n"
				+ ",State,Calldesc,Custid,Applicationno,Callstatus,TodaysDate,Recvdby,Prodcode,PD_OWNERSHIP,OWNERSHIP,\r\n"
				+ "STANDARDREMARK,Reason,DateAssign,CAMSREMARK,FinalREMARK,Days,\r\n"
				+ "Ageing,HOLD,HOLDReason,ChannelDescription from [payout].[dbo].[tbl_FinopsMISBaseFile] where Subtype not  in ('Return to Origin','Ibank Partial Withdrawal','Release Non Serviceable Hold','Client Level Payout','Payout Not Received','Claim Intimation')";
		
//		final String query = "select RecvdDate,CallType,Subtype,OwnerWiseSubtypes,Callcategory,RegulatoryTAT,Callid,Policyno,Owner,Callsource,Location1\r\n"
//				+ ",State,Calldesc,Custid,Applicationno,Callstatus,TodaysDate,Recvdby,Prodcode,PD_OWNERSHIP,OWNERSHIP,\r\n"
//				+ "STANDARDREMARK,Reason,DateAssign,CAMSREMARK,FinalREMARK,Days,\r\n"
//				+ "Ageing,HOLD,HOLDReason,ChannelDescription from [payout].[dbo].[tbl_FinopsMISBaseFile]";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<FinopsPayoutMisModel>>() {
			@Override
			public List<FinopsPayoutMisModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FinopsPayoutMisModel> studentList = new ArrayList<FinopsPayoutMisModel>();
				while (rs.next()) {
					FinopsPayoutMisModel student = new FinopsPayoutMisModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31));
//							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
//							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
//							rs.getString(43), rs.getString(44));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
	
	@Override
	public List<FinopsPayoutMisModel> finopsBodMis() {

	
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "select RecvdDate,CallType,Subtype,OwnerWiseSubtypes,Callcategory,RegulatoryTAT,Callid,Policyno,Owner,Callsource,Location1\r\n"
				+ ",State,Calldesc,Custid,Applicationno,Callstatus,TodaysDate,Recvdby,Prodcode,PD_OWNERSHIP,OWNERSHIP,\r\n"
				+ "STANDARDREMARK,Reason,DateAssign,CAMSREMARK,FinalREMARK,Days,\r\n"
				+ "Ageing,HOLD,HOLDReason,ChannelDescription from [payout].[dbo].[tbl_FinopsMISBaseFile] where OWNERSHIP in ('PRODATA - CHENNAI','PRODATA - MUMBAI') and Days>6 ";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<FinopsPayoutMisModel>>() {
			@Override
			public List<FinopsPayoutMisModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FinopsPayoutMisModel> studentList = new ArrayList<FinopsPayoutMisModel>();
				while (rs.next()) {
					FinopsPayoutMisModel student = new FinopsPayoutMisModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	
	@Override
	public List<FinopsPayoutMisModel> finopsSPCMis() {

	
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "select RecvdDate,DateAssign,CallType,Subtype,OwnerWiseSubtypes,Callcategory,RegulatoryTAT,Callid,Policyno,\r\n"
				+ "Owner,Callsource,Location1,State,Calldesc,Custid,Applicationno,Callstatus,TodaysDate,Recvdby,Prodcode,PD_OWNERSHIP,\r\n"
				+ "OWNERSHIP,STANDARDREMARK,FinalREMARK,Days,Ageing,DaysAssignAgeing,AssignAging,Reason from [payout].[dbo].[tbl_FinopsMISBaseFile] \r\n"
				+ "where FinalREMARK='Pending with SPC'  and DateAssign is not null ";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<FinopsPayoutMisModel>>() {
			@Override
			public List<FinopsPayoutMisModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FinopsPayoutMisModel> studentList = new ArrayList<FinopsPayoutMisModel>();
				while (rs.next()) {
					FinopsPayoutMisModel student = new FinopsPayoutMisModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	
	@Override
	public List<FinopsPayoutMisModel> finopsCSUMis() {

	
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] set RecvdDate = FORMAT(cast(RecvdDate as date),'dd-MMM-yyyy')");

		final String query = "select RecvdDate,DateAssign,CallType,Subtype,OwnerWiseSubtypes,Callcategory,RegulatoryTAT,Callid,Policyno,\r\n"
				+ "Owner,Callsource,Location1,State,Calldesc,Custid,Applicationno,Callstatus,TodaysDate,Recvdby,Prodcode,PD_OWNERSHIP,\r\n"
				+ "OWNERSHIP,STANDARDREMARK,FinalREMARK,Days,Ageing,DaysAssignAgeing,AssignAging,Reason from \r\n"
				+ "[payout].[dbo].[tbl_FinopsMISBaseFile] where FinalREMARK='Pending with CSU Resolution'";

	
		return jdbctemplate.query(query, new ResultSetExtractor<List<FinopsPayoutMisModel>>() {
			@Override
			public List<FinopsPayoutMisModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FinopsPayoutMisModel> studentList = new ArrayList<FinopsPayoutMisModel>();
				while (rs.next()) {
					FinopsPayoutMisModel student = new FinopsPayoutMisModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	

	@Override
	public List<FinopsPayoutMisModel> finopsCallClose() {

	
		
		final String query = "select RecvdDate,CallType,Subtype,OwnerWiseSubtypes,Callcategory,RegulatoryTAT,Callid,Policyno,Owner,Callsource,Location1\r\n"
				+ ",State,Calldesc,Custid,Applicationno,Callstatus,TodaysDate,Recvdby,Prodcode,PD_OWNERSHIP,OWNERSHIP,\r\n"
				+ "STANDARDREMARK,Reason,DateAssign,CAMSREMARK,FinalREMARK,Days,\r\n"
				+ "Ageing,HOLD,HOLDReason,ChannelDescription from [payout].[dbo].[tbl_FinopsMISBaseFileCallClose] where FinalREMARK='Call Closed'";

		//System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FinopsPayoutMisModel>>() {
			@Override
			public List<FinopsPayoutMisModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FinopsPayoutMisModel> studentList = new ArrayList<FinopsPayoutMisModel>();
				while (rs.next()) {
					FinopsPayoutMisModel student = new FinopsPayoutMisModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31));
//						
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
	
	
	
	

	//===========================Pivot ============================

	@Override
	public List<FinopsPayoutMisModel> MisPivotIcIp(String regulatoryTAT) {
		
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, OwnerWiseSubtypes,payoutSpoc,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  group by RegulatoryTAT,OwnerWiseSubtypes,payoutSpoc,\r\n"
				+ "Ageing order by RegulatoryTAT, OwnerWiseSubtypes, payoutSpoc,Ageing",
		new FinopsCaseRowMapper(),regulatoryTAT);
		
		return l;
	
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegIc(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, OwnerWiseSubtypes,payoutSpoc,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  group by RegulatoryTAT,OwnerWiseSubtypes,payoutSpoc,\r\n"
				+ "Ageing order by RegulatoryTAT, OwnerWiseSubtypes, payoutSpoc,Ageing",
		new FinopsCaseRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	private static class FinopsCaseRowMapper implements RowMapper<FinopsPayoutMisModel> {
		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FinopsPayoutMisModel finops = new FinopsPayoutMisModel();
			finops.setRegulatoryTAT(rs.getString("RegulatoryTAT"));
			finops.setOwnerWiseSubtypes(rs.getString("OwnerWiseSubtypes"));
			finops.setPayoutSpoc(rs.getString("payoutSpoc"));
			finops.setAgeing(rs.getString("Ageing"));
			finops.setCount(rs.getInt("count"));

			return finops;
		}
	}

	@Override
	public List<FinopsPayoutMisModel> MisPivotRegOth(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, OwnerWiseSubtypes,payoutSpoc,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  group by RegulatoryTAT,OwnerWiseSubtypes,payoutSpoc,\r\n"
				+ "Ageing order by RegulatoryTAT, OwnerWiseSubtypes, payoutSpoc,Ageing",
		new FinopsCaseRowMapper(),regulatoryTAT);
		
		return l;
	}

	


	@Override
	public List<FinopsPayoutMisModel> MisRegOthCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
			+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  group by RegulatoryTAT,\r\n"
			+ "Ageing order by RegulatoryTAT,Ageing",
	new FinopsCaseCountRowMapper(),regulatoryTAT);
    return l;
	
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisRegIciCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  group by RegulatoryTAT,\r\n"
				+ "Ageing order by RegulatoryTAT,Ageing",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
		
		}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcPDMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='PRODATA - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcPDMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='PRODATA - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}



	
	

	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthPDMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='PRODATA - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	

	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthPDMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='PRODATA - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcCAMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and  OWNERSHIP='CAMS - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcCAMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and  OWNERSHIP='CAMS - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcCACHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='CAMS - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcCACHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='CAMS - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthCACHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='CAMS - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	



	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthCAMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='CAMS - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	
	
	
	
	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthCAMUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='CAMS - MUMBAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthIPRUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='IPRU' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthDaCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='DATAMATICS' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthIPRUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='IPRU' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthDaCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='DATAMATICS' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcIPRUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='IPRU' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcDaCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='DATAMATICS' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcPDCHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='PRODATA - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	


	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcPDCHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='PRODATA - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthPDCHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='PRODATA - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthPDCHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='PRODATA - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	
	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcDGCLCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='DGSL' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}



	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
		
		
	}


	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
		
		
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcDaList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	


	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcIPRUCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='IPRU' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemIcDaCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='DATAMATICS' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenReasonIcDGCLCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='DGSL' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}



	@Override
	public List<FinopsPayoutMisModel> MisRegPenRemOthDGCLCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='DGSL' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}
	
	
	

	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthDGCLCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='DGSL' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthCACHCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel' and  OWNERSHIP='CAMS - CHENNAI' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	
	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegiciCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  group by RegulatoryTAT,\r\n"
				+ "Ageing order by RegulatoryTAT,Ageing",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
		
		}

	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegOthCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  group by RegulatoryTAT,\r\n"
				+ "Ageing order by RegulatoryTAT,Ageing",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
		
		}

	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegOthList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, OwnerWiseSubtypes,payoutSpoc,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  group by RegulatoryTAT,OwnerWiseSubtypes,payoutSpoc,\r\n"
				+ "Ageing order by RegulatoryTAT, OwnerWiseSubtypes, payoutSpoc,Ageing",
		new FinopsCaseRowMapper(),regulatoryTAT);
		
		return l;
	}


	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	

	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}




	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthPDMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthPDMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}




	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}





	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
		
		
	}
	

	




	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
		
		
	}
	


	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthDaList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	

	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthDaList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	
	
	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcDaList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	

	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	

	@Override
	public List<FinopsPayoutMisModel> MisNonPivotRegPenRemOthCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA  Chennai'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	

	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemIcDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	


	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenRemOthDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemOthDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	


	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, FinalREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,FinalREMARK,Ageing order by RegulatoryTAT, FinalREMARK,Ageing",
		new FinopsCaseOpenCallRemarkSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}



	


	
	private static class FinopsCaseOpenCallRemarkSubtypeRowMapper implements RowMapper<FinopsPayoutMisModel> {
	@Override
	public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
		FinopsPayoutMisModel finops = new FinopsPayoutMisModel();
		finops.setRegulatoryTAT(rs.getString("RegulatoryTAT"));
		finops.setFinalRemark(rs.getString("FinalREMARK"));
		finops.setAgeing(rs.getString("Ageing"));
		finops.setCount(rs.getInt("count"));

		return finops;
	}

}

	private static class FinopsCaseCountRowMapper implements RowMapper<FinopsPayoutMisModel> {
		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FinopsPayoutMisModel finops = new FinopsPayoutMisModel();
			finops.setRegulatoryTAT(rs.getString("RegulatoryTAT"));
			finops.setAgeing(rs.getString("Ageing"));
			finops.setCount(rs.getInt("count"));

			return finops;
		}

}

	
	@Override
	public List<FinopsPayoutMisModel> MisPivotReasonPenRemIcList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	

	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenResIcCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
		
		
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenResIcIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenReasIcList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	

	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA  Chennai'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenReasonIcPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='PRODATA - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcDataList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonIcDAList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenReasonIcDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthPDMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthPDCHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='PRODATA - Chennai'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthDGCLList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='DGSL'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}


	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthCAMUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='CAMS - MUMBAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	
	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthIPRUList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='IPRU'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	

	@Override
	public List<FinopsPayoutMisModel> MisPivotRegPenReasonOthDaList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='Other Channel'  and OWNERSHIP='DATAMATICS'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	@Override
	public List<FinopsPayoutMisModel> MisPivotNonRegPenReasonIcCACHList(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT, STANDARDREMARK,Ageing,count(*) as count from tbl_FinopsMISBaseFile\r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel'  and OWNERSHIP='CAMS - CHENNAI'\r\n"
				+ "group by RegulatoryTAT,STANDARDREMARK,Ageing order by RegulatoryTAT, STANDARDREMARK,Ageing",
		new FinopsCaseReasonSubtypeRowMapper(),regulatoryTAT);
		
		return l;
	}

	
	
	
	private static class FinopsCaseReasonSubtypeRowMapper implements RowMapper<FinopsPayoutMisModel> {
	@Override
	public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
		FinopsPayoutMisModel finops = new FinopsPayoutMisModel();
		finops.setRegulatoryTAT(rs.getString("RegulatoryTAT"));
		finops.setStandardRemark(rs.getString("STANDARDREMARK"));
		finops.setAgeing(rs.getString("Ageing"));
		finops.setCount(rs.getInt("count"));

		return finops;
	}

	}


	@Override
	public List<FinopsPayoutMisModel> MisNonRegPenRemIcDGCLCount(String regulatoryTAT) {
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select RegulatoryTAT,Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
				+ "where RegulatoryTAT=? and ChannelDescription='ICICI Channel' and  OWNERSHIP='DGSL' group by RegulatoryTAT,\r\n"
				+ "Ageing ,OWNERSHIP order by RegulatoryTAT,Ageing,OWNERSHIP",
		new FinopsCaseCountRowMapper(),regulatoryTAT);
	    return l;
	}

	@Override
	public List<FinopsPayoutMisModel> holdIcCount() {
     List<FinopsPayoutMisModel> l=jdbctemplate.query("select Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
     		+ "where ChannelDescription='ICICI Channel' and HOLD is not null  group by  Ageing order by Ageing", new FinopsHoldRowMapper());
     
		return l;
	}


	@Override
	public List<FinopsPayoutMisModel> holdOthCount() {
	     List<FinopsPayoutMisModel> l=jdbctemplate.query("select Ageing,count(*) as count from tbl_FinopsMISBaseFile \r\n"
	      		+ "where ChannelDescription='Other Channel' and HOLD is not null  group by  Ageing order by Ageing", new FinopsHoldRowMapper());
	      
	 		return l;
	}
	
	private static class FinopsHoldRowMapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
              FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
              finops.setAgeing(rs.getString("Ageing"));
              finops.setCount(rs.getInt("count"));
              
			return finops;
		}
		
	}
	


	@Override
	public List<FinopsPayoutMisModel> holdIcList() {
    
	List<FinopsPayoutMisModel> l=jdbctemplate.query("select [HOLD],Ageing ,COUNT(*) as count from tbl_FinopsMISBaseFile where ChannelDescription='ICICI Channel'\r\n"
			+ " and [HOLD] is not null group by [HOLD],Ageing order by [HOLD],Ageing",new FinopsHoldListRowMapper());
	
		return l;
	}

	@Override
	public List<FinopsPayoutMisModel> holdOthList() {
	    
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select [HOLD],Ageing ,COUNT(*) as count from tbl_FinopsMISBaseFile where ChannelDescription='Other Channel'\r\n"
				+ " and [HOLD] is not null group by [HOLD],Ageing order by [HOLD],Ageing",new FinopsHoldListRowMapper());
		
			return l;
	}
	
	private static class FinopsHoldListRowMapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
			finops.setHold(rs.getString("HOLD"));
			finops.setAgeing(rs.getNString("Ageing"));
			finops.setCount(rs.getInt("count"));
			return finops;
		}
		
	}

	
	@Override
	public List<FinopsPayoutMisModel> bodMisPdmuCount() {
	
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP='PRODATA - MUMBAI' and Days>6\r\n"
				+ "group by bodAging order by bodAging", new BodMIsCountRowMapper());
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> bodMisPdcCount() {
	
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP='PRODATA - CHENNAI' and Days>6\r\n"
				+ "group by bodAging order by bodAging", new BodMIsCountRowMapper());
		return l;
	}

	private static class BodMIsCountRowMapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
			finops.setBodAging(rs.getString("bodAging"));
			finops.setCount(rs.getInt("count"));
			
			return finops;
		}
		
	}

	
	

	@Override
	public List<FinopsPayoutMisModel> bodMisPdmuList() {
		
    List<FinopsPayoutMisModel> l=jdbctemplate.query("select PD_OWNERSHIP,bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP='PRODATA - MUMBAI' and Days>6\r\n"
		+ "group by PD_OWNERSHIP,bodAging order by PD_OWNERSHIP,bodAging",new  BodMisListRowMapper());
		return l;
	}
	
	@Override
	public List<FinopsPayoutMisModel> bodMisPdcList() {
		
	    List<FinopsPayoutMisModel> l=jdbctemplate.query("select PD_OWNERSHIP,bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP='PRODATA - CHENNAI' and Days>6\r\n"
			+ "group by PD_OWNERSHIP,bodAging order by PD_OWNERSHIP,bodAging",new  BodMisListRowMapper());
			return l;
		}
	

	private static class BodMisListRowMapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
            FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
            finops.setPdOwnership(rs.getString("PD_OWNERSHIP"));
			finops.setBodAging(rs.getString("bodAging"));
			finops.setCount(rs.getInt("count"));
			return finops;
		}
		
	}

	@Override
	public List<FinopsPayoutMisModel> bodMisPdMUSubRem() {

		List<FinopsPayoutMisModel> l=jdbctemplate.query("select STANDARDREMARK,bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP='PRODATA - CHENNAI' and Days>6\r\n"
				+ "group by STANDARDREMARK,bodAging order by STANDARDREMARK,bodAging", new BodMisSubRemRowMapper());
				
		return l;
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> bodMisPdCheSubRem() {

		List<FinopsPayoutMisModel> l=jdbctemplate.query("select STANDARDREMARK,bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP='PRODATA - MUMBAI' and Days>6\r\n"
				+ "group by STANDARDREMARK,bodAging order by STANDARDREMARK,bodAging", new BodMisSubRemRowMapper());
				
		return l;
	}
	


	private static class BodMisSubRemRowMapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
			finops.setStandardRemark(rs.getString("STANDARDREMARK"));
			finops.setBodAging(rs.getString("bodAging"));
			finops.setCount(rs.getInt("count"));
			return finops;
		}
		
		
	}

	@Override
	public List<FinopsPayoutMisModel> bodMisAllOwnerSubtype() {

		List<FinopsPayoutMisModel> l=jdbctemplate.query("select OwnerWiseSubtypes,PD_OWNERSHIP,bodAging,COUNT(*) as count from tbl_FinopsMISBaseFile where OWNERSHIP in ('PRODATA - CHENNAI','PRODATA - MUMBAI') and Days>6\r\n"
				+ "group by OwnerWiseSubtypes,PD_OWNERSHIP,bodAging order by OwnerWiseSubtypes,PD_OWNERSHIP,bodAging", new BodMisOwnerSubRemRowMapper());
		return l;
	}

	
	private static class BodMisOwnerSubRemRowMapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
			finops.setOwnerWiseSubtypes(rs.getString("OwnerWiseSubtypes"));
			finops.setPdOwnership(rs.getString("PD_OWNERSHIP"));
			finops.setBodAging(rs.getString("bodAging"));
			finops.setCount(rs.getInt("count"));
			
			return finops;
		}
		
		
		
	}
	
	

	@Override
	public List<FinopsPayoutMisModel> bodSPCMisSub() {
		
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select Subtype,AssignAging,COUNT(*) as count from tbl_FinopsMISBaseFile where FinalREMARK='Pending with SPC'  and DateAssign is not null \r\n"
				+ "group by Subtype ,AssignAging order by Subtype ,AssignAging", new SPCMisRowmapper());
		return l;
	}
	
	
	@Override
	public List<FinopsPayoutMisModel> csuMisSub() {
	
		List<FinopsPayoutMisModel> l=jdbctemplate.query("select Subtype,AssignAging,COUNT(*) as count from tbl_FinopsMISBaseFile where FinalREMARK='Pending with CSU Resolution'  and DateAssign is not null \r\n"
				+ "group by Subtype ,AssignAging order by Subtype ,AssignAging", new SPCMisRowmapper());
		return l;
	
	}



	
	private static class SPCMisRowmapper implements RowMapper<FinopsPayoutMisModel>{

		@Override
		public FinopsPayoutMisModel mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		
		FinopsPayoutMisModel finops=new FinopsPayoutMisModel();
		finops.setSubtype(rs.getString("Subtype"));
		finops.setAssignAging(rs.getString("AssignAging"));
		finops.setCount(rs.getInt("count"));
			return finops;
		}
	
	}

	
}
	


	
	

	

	

	


