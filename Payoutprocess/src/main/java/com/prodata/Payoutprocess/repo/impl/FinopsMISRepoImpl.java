package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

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
		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[tbl_FinopsMISBaseFile] (Callid, RecvdDate, CallType, Subtype, Callcategory, Policyno, Owner,\r\n"
						+ "    Callsource, Location1, State, Calldesc, Custid, Applicationno, Callstatus, ExpectedCloserDate,\r\n"
						+ "     Recvdby, Prodcode,upl_name,upl_date)\r\n"
						+ "SELECT c.callid, c.recvddatedateformat, c.calltype, c.subtype, c.callcategory,c.policyno, c.owner, c.callsource, c.location1, c.state, c.calldesc, c.custid, c.applicationno,\r\n"
						+ "c.callstatus, c.expectedclosuredatetime, c.recvdby, c.prodcode,c.upl_name, c.upl_date\r\n"
						+ "FROM [payout].[dbo].[cncfile] c WHERE  \r\n" + "    c.subtype NOT LIKE 'Hold%'\r\n"
						+ "    AND c.owner = 'Finops - Payouts' AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[tbl_FinopsMISBaseFile] f WHERE f.Callid = c.callid )");
		jdbctemplate.update(
				"update  a set a.HOLD=b.source ,a.HOLDReason=b.subtype   from  [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[holdfile] b \r\n"
						+ "where a.Policyno=b.[contract no] and b.calltype!='Transfer of Funds'");
		jdbctemplate.update(
				"update  a set a.ChannelDescription=b.[Channel description_9]   from  [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[IBankCNC] b \r\n"
						+ "where a.Policyno=b.Policyno");
		jdbctemplate.update(
				"update a set a.subgrpAssigneeByFinops=b.subgroup,a.Reason=b.[notes by assignor] from [payout].[dbo].[tbl_FinopsMISBaseFile] a ,[payout].[dbo].[tbl_assigneeByFinopsMIS] b where a.callid=b.callid");
		jdbctemplate.update(
				"update a set a.callidSparc=b.CallID   from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_SpaarcAssignmentFinops] b where a.Callid=b.CallID");
		jdbctemplate.update(
				"update a set a.callstatusCallClose=b.CallStatus from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_FinopsMisCallClose] b where a.Callid=b.CallID");
		jdbctemplate.update(
				"update a set a.allCordysVendor=b.Vender   from  [payout].[dbo].[tbl_FinopsMISBaseFile]  a,[payout].[dbo].[tbl_CordysFinopsMIs] b where a.Policyno=b.CHDRNUM");
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] \r\n" + "	set PRN = tot.prn,\r\n"
				+ "	 Remarks = tot.Remarks\r\n" + "    from (select max(prn) prn,ContractNo,Remarks\r\n"
				+ "				from [tbl_TotElectronic] group by ContractNo,ContractNo, Remarks) tot\r\n"
				+ "	where [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo");
		jdbctemplate.update("update [payout].[dbo].[tbl_FinopsMISBaseFile] \r\n" + "	set PRN = tot.PRNNo,\r\n"
				+ "	 Remarks = tot.StandardRemarks\r\n"
				+ "    from ( select max(PRNNo) PRNNo,ContractNo,StandardRemarks\r\n"
				+ "				from [tbl_totcheque] group by ContractNo, StandardRemarks) tot\r\n"
				+ "	where [payout].[dbo].[tbl_FinopsMISBaseFile].Policyno = tot.ContractNo");
		jdbctemplate.update(
				"update a set a.PrnSpool=b.REQNNO from [payout].[dbo].[tbl_FinopsMISBaseFile]  a, [payout].[dbo].[tbl_disbursalspool] b where a.Policyno=b.CHDRNUM");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_FinopsMISBaseFile] SET TodaysDate = CONVERT(varchar, GETDATE(), 105) WHERE TodaysDate IS NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set days=DATEDIFF(day, CONVERT(DATE, RecvdDate, 103), CONVERT(DATE, GETDATE(), 103))");
		jdbctemplate.update(
				"update a set a.Ageing=b.Ageing from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_FinopsAging] b where a.Days=b.Days");
		jdbctemplate.update(
				"update a set a.OwnerWiseSubtypes=b.OwnerwiseSubtypes,a.OWNERSHIP=b.OWNERSHIP,a.PD_OWNERSHIP=b.PDOWNERSHIP from [payout].[dbo].[tbl_FinopsMISBaseFile] a, [payout].[dbo].[tbl_FinopsOwnership] b  where a.subtype=b.subtype");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes=Subtype  where OwnerwiseSubtypes is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Cheque Reprocessing (LEGAL)',PD_OWNERSHIP='Akshata Labde',OWNERSHIP='PRODATA'  where subgrpAssigneeByFinops='legal'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal (GL)',PD_OWNERSHIP='Vasant Chavan',OWNERSHIP='CAMS Mumbai' where Prodcode='G'  and Subtype='Surrender'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Freelook & Refund of Premium (GL)',PD_OWNERSHIP='Vasant Chavan',OWNERSHIP='CAMS Mumbai' where Prodcode='G'  and Subtype='Refund of premiums'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='New Business Refund (GL)',PD_OWNERSHIP='Vasant Chavan',OWNERSHIP='CAMS Mumbai' where Prodcode='G'  and Subtype='Group-New Business Refund'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Excess Refund (GL)',PD_OWNERSHIP='Vasant Chavan',OWNERSHIP='CAMS Mumbai' where Prodcode='G'  and Subtype='Groups - Excess Refund'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set PD_OWNERSHIP='Mangesh G' , OWNERSHIP='IPRU',RegulatoryTAT='Non Regulatory'where  OwnerWiseSubtypes='Cheque Reprocessing' and Callcategory='InternalTrackin' and Callsource='Finops- Annuity'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set PD_OWNERSHIP='Vilas Gad', OWNERSHIP='IPRU',RegulatoryTAT='Non Regulatory' where  OwnerWiseSubtypes='Cheque Reprocessing' and Callcategory='InternalTrackin' and Callsource='Finops'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set RegulatoryTAT='Regulatory'  where Callcategory='Request'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set RegulatoryTAT='Regulatory'  where OwnerWiseSubtypes='Co Initiated Payouts' and Callcategory='InternalTrackin'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set RegulatoryTAT='Non Regulatory' where  RegulatoryTAT is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set OwnerWiseSubtypes='Surrender & Partial Withdrawal(CAMS)',PD_OWNERSHIP='CAMS Chennai' ,OWNERSHIP='CAMS' where allCordysVendor='CAMS'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Call Closed',FinalREMARK='Call Closed' where callstatusCallClose='CLOSED'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Policy on hold',FinalREMARK='Policy on hold' where HOLD is not  null and STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Payment Processed / Disbursal Pending',FinalREMARK='Payments pending for disbursal' WHERE ( Remarks LIKE '%Hold%' OR Remarks LIKE '%Pending%' OR Remarks like '%Process%' or Remarks like '%Dispatched%') and   STANDARDREMARK is null ");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Payment Processed / Disbursal Pending',FinalREMARK='Payments pending for disbursal' where PrnSpool is not null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Branch' ,FinalREMARK='Pending with Branch' where subgrpAssigneeByFinops in ('Branch','Rural','Spoke','Priority Cycle') and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to CSU Resolution',FinalREMARK='Pending with CSU Resolution' where subgrpAssigneeByFinops='CSU-Corres' and  STANDARDREMARK is null ");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to SPC',FinalREMARK='Pending with SPC'  where subgrpAssigneeByFinops='SPC' and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to SRU',FinalREMARK='Pending with SRU' where subgrpAssigneeByFinops='SRU' and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to COPS',FinalREMARK='Pending with COPS' where subgrpAssigneeByFinops='COPS' and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Assigned to Legal',FinalREMARK='Pending with Legal'  where subgrpAssigneeByFinops='Legal' and  STANDARDREMARK is null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Fresh Cases Received' ,FinalREMARK='WIP' where STANDARDREMARK is  null and Days  between 0 and 1");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_FinopsMISBaseFile] set STANDARDREMARK='Under Processing - Reversal Reprocess' ,FinalREMARK='WIP' where Remarks like '%REVERSED%' and STANDARDREMARK is null");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		return false;
	}

}
