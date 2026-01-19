package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.BoDuplicateExport;
import com.prodata.Payoutprocess.model.BulkCallClosure;
import com.prodata.Payoutprocess.model.ExportTOFMainOutput;
import com.prodata.Payoutprocess.model.ExportTOFPaymentAuthorization;
import com.prodata.Payoutprocess.model.ExportTOFPaymentCreation;
import com.prodata.Payoutprocess.model.Export_bulkassigclosure;
import com.prodata.Payoutprocess.model.Export_bulkassigcreation;
import com.prodata.Payoutprocess.model.NameMatchReport;
import com.prodata.Payoutprocess.model.NameMismatchReport;
import com.prodata.Payoutprocess.model.TioReportModel;
import com.prodata.Payoutprocess.model.TofHoldModel;
import com.prodata.Payoutprocess.model.TofModel;
import com.prodata.Payoutprocess.model.TofMwpaExport;
import com.prodata.Payoutprocess.model.TofPaymentReversal;
import com.prodata.Payoutprocess.model.TofRecieptingContractNo;
import com.prodata.Payoutprocess.model.TofRecieptingExport;
import com.prodata.Payoutprocess.model.TofStopPayment;
import com.prodata.Payoutprocess.model.TofUnclaimamtmodel;
import com.prodata.Payoutprocess.repo.TOFExportRepo;

@Repository
public class TOFExportRepoImpl implements TOFExportRepo {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ExportTOFPaymentAuthorization> paymentauthorization(String startdate, String enddate) {
		
		final String query = "select PRN_Number,Policyno,[Amount for transfer1] FROM [payout].[dbo].[TI Report] where current_Status='OK TO PROCESS' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

//		final String query = "select PRN_Number,Policyno,[Amount for transfer1] FROM [payout].[dbo].[TI Report] where current_Status='OK TO PROCESS' and TOFDoneDate between '"
//				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportTOFPaymentAuthorization>>() {
			@Override
			public List<ExportTOFPaymentAuthorization> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ExportTOFPaymentAuthorization> studentList = new ArrayList<ExportTOFPaymentAuthorization>();
				while (rs.next()) {
					ExportTOFPaymentAuthorization student = new ExportTOFPaymentAuthorization(rs.getString(1),
							rs.getString(2), rs.getString(3));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportTOFPaymentCreation> paymentcreation(String startdate, String enddate) {

//		jdbcTemplate.update(
//				"update [TI Report] set Instructions='TOF PROCESS CASE CALL ID_'+Callid where current_Status = 'OK TO PROCESS' and Policy_Status in ('SU','PW') and TOFDoneDate between '"
//						+ startdate + "' and '" + enddate + "'");
//		
		// strat tem to 29-11-2025
//		jdbcTemplate.update(
//				"update [TI Report] set Instructions='TOF PROCESS CASE CALL ID_'+Callid where Policy_Status in ('SU','PW') and TOFDoneDate between '"
//						+ startdate + "' and '" + enddate + "'");
		
		jdbcTemplate.update(
				"update [TI Report] set Instructions='TOF PROCESS CASE CALL ID_'+Callid where [LPPS_Amount] is not null and currentdate between '"
						+ startdate + "' and '" + enddate + "'");
		
		
		jdbcTemplate.update("WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY Policyno ORDER BY Policyno)\r\n"
				+ "AS seq,PolicyCount FROM [payout].[dbo].[TI Report] )\r\n"
				+ "UPDATE p SET PolicyCount = seq");
//		jdbcTemplate.update(
//				"update [TI Report] set current_Status='PAYMENT CREATE FOR TDS CONFIRMATION' where current_Status = 'OK TO PROCESS' and Policy_Status in ('SU','PW') and TOFDoneDate between '"
//						+ startdate + "' and '" + enddate + "'");

//		final String query = "select policyno,'1','01',Bank_BranchCode,IFSC_Code,Account_No,Account_Type,Name,[LPPS_Amount],status,'COURIER',Branch_Name,Instructions,Callid,'LP','PS',clientid,Old_PRN from [payout].[dbo].[TI Report] where current_Status = 'OK TO PROCESS' and Policy_Status in ('SU','PW') and TOFDoneDate between '"
//				+ startdate + "' and '" + enddate + "'";
//		
		
		final String query = "select policyno,'1','','','','','','',[LPPS_Amount],status,'COURIER','',Instructions,Callid,'LP','PS',clientid,'' from [payout].[dbo].[TI Report] where [LPPS_Amount] is not null and PolicyCount=1 and currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportTOFPaymentCreation>>() {
			@Override
			public List<ExportTOFPaymentCreation> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportTOFPaymentCreation> studentList = new ArrayList<ExportTOFPaymentCreation>();
				while (rs.next()) {
					ExportTOFPaymentCreation student = new ExportTOFPaymentCreation(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_bulkassigcreation> blukassignmentcreation(String startdate, String enddate) {

		jdbcTemplate.update(
				"update a set a.AssignmentGroupName=b.groupname,a.AssignmentSubGroup=b.subgroup, a.AssignmentAssignee=b.assignee from [TI Report] a,[payout].[dbo].[branchlocation] b where a.Location1=b.location");

		jdbcTemplate.update(
				"update [TI Report] set Approval_Required_Reason = '' where current_Status='DISCREPANCY' and Approval_Required_Reason='select' or Approval_Required_Reason is null and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"Update [TI Report] set Approval_Required_Reason=Name_Mismatch_Reason where current_Status='DISCREPANCY' and Approval_Required_Reason = '' and Name_Mismatch_Reason !='' ");

		final String query = "select Callid,AssignmentGroupName,AssignmentSubGroup,AssignmentAssignee,Approval_Required_Reason,'J2' from [payout].[dbo].[TI Report] where current_Status='DISCREPANCY' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_bulkassigcreation>>() {
			@Override
			public List<Export_bulkassigcreation> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_bulkassigcreation> studentList = new ArrayList<Export_bulkassigcreation>();
				while (rs.next()) {
					Export_bulkassigcreation student = new Export_bulkassigcreation(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<Export_bulkassigclosure> blukassignmentclosure(String startdate, String enddate) {

		final String query = "select callid,'COPS','Finops - Payouts','Finops - Payouts','','PDR' from [payout].[dbo].[TI Report] where  current_Status='DISCREPANCY' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<Export_bulkassigclosure>>() {
			@Override
			public List<Export_bulkassigclosure> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Export_bulkassigclosure> studentList = new ArrayList<Export_bulkassigclosure>();
				while (rs.next()) {
					Export_bulkassigclosure student = new Export_bulkassigclosure(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ExportTOFMainOutput> tofmainoutput(String startdate, String enddate) {

		final String query = "select Callid,Calltype,Subtype,Callsource,Recvddate,Assignee,Location1,Policyno,Policy_Status, Applicationno,Amount,Source_PolicyHolderName,[ClientId],[Target_Clientid],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],[Target application no3],[Target contract no3],[Amount for transfer3],Target_PolicyHolderName,Approver,[Approver 2],[Approver DNP Renewal],Created_By,Created_Date, Approver1,Approver2,State_Head_Approver,DNP_Approver,Approval_Check_Status,Approval_Required_Reason, Approver_Checked_Date ,Approver_Checked_User, [Hold Flag],HoldReason,HoldCallid,HoldOwnership,HoldDepartmentName,Name_Match_Status,current_Status,Name_Mismatch_Reason, TOFDoneDate,TOFDoneUser,GL_Code,User_Selected_GLCode,managerqueue_status,Discrepancy,Transaction_No,PRN_No,Namecheckuser,Approvercheckuser,Discuser,Assigneeuser,mwpauser,managerqueueuser from [payout].[dbo].[TI Report] where Mapp_Flag='Mapped' and  upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ExportTOFMainOutput>>() {
			@Override
			public List<ExportTOFMainOutput> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExportTOFMainOutput> studentList = new ArrayList<ExportTOFMainOutput>();
				while (rs.next()) {
					ExportTOFMainOutput student = new ExportTOFMainOutput(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47),
							rs.getString(48), rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52),
							rs.getString(53), rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<NameMatchReport> tofnamematchoutput(String startdate, String enddate) {

		final String query = "select Callid,Policyno,Source_PolicyHolderName,[Target application no1],Target_PolicyHolderName,Name_Match_Status,Approver1,Approval_Check_Status  from [payout].[dbo].[TI Report] where Name_Match_Status='NAME MATCH' and upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<NameMatchReport>>() {
			@Override
			public List<NameMatchReport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NameMatchReport> studentList = new ArrayList<NameMatchReport>();
				while (rs.next()) {
					NameMatchReport student = new NameMatchReport(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<NameMismatchReport> tofnamemismatchoutput(String startdate, String enddate) {

		final String query = "select Callid,Policyno,Source_PolicyHolderName,[Target application no1],Target_PolicyHolderName,Name_Match_Status,Approver1,Approval_Check_Status  from [payout].[dbo].[TI Report] where Name_Match_Status='NAME MISMATCH' and upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<NameMismatchReport>>() {
			@Override
			public List<NameMismatchReport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NameMismatchReport> studentList = new ArrayList<NameMismatchReport>();
				while (rs.next()) {
					NameMismatchReport student = new NameMismatchReport(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofRecieptingExport> tofrecipt(String startdate, String enddate) {

		jdbcTemplate.update(
				"update a set a.Approver_Code=b.Approver_Code  from [payout].[dbo].[TI Report] a, ApproverCode b  where a.current_Status='OK TO PROCESS' and a.Approver1=b.Approver_Name or a.Approver2=b.Approver_Name or a.State_Head_Approver=b.Approver_Name or a.DNP_Approver=b.Approver_Name");

		jdbcTemplate.update("truncate table [payout].[dbo].[TOF_Reciepting]");

		jdbcTemplate.update(
				"update [TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag='Y',oktoprocessflag='N', managerqueue_status='Target Policy and Target Application both available' where current_Status='OK TO PROCESS' and  [Target application no1] != '' and [Target contract no1] !='' and [Target application no1] !='0'");

		jdbcTemplate.update(
				"insert  into [payout].[dbo].[TOF_Reciepting] ([Callid],[PolicyNo],[Clientid],[Amount],[ApplicationNo],[ApproverCode],Source_GLCode) select Callid,Policyno,ClientId,[Amount for transfer1],[Target application no1],Approver_Code,Source_GLCode from [TI Report] where current_Status='OK TO PROCESS' and [Target application no1] != '' and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"insert  into [payout].[dbo].[TOF_Reciepting] ([Callid],[PolicyNo],[Clientid],[Amount],[ApplicationNo],[ApproverCode],Source_GLCode) select Callid,Policyno,ClientId,[Amount for transfer2],[Target application no2],Approver_Code,Source_GLCode from [TI Report] where current_Status='OK TO PROCESS' and [Amount for transfer2] not in ( '0.0','0') and [Target application no2] != '' and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"insert  into [payout].[dbo].[TOF_Reciepting] ([Callid],[PolicyNo],[Clientid],[Amount],[ApplicationNo],[ApproverCode],Source_GLCode) select Callid,Policyno,ClientId,[Amount for transfer3],[Target application no3],Approver_Code,Source_GLCode from [TI Report] where current_Status='OK TO PROCESS' and [Amount for transfer3] not in ( '0.0','0') and [Target application no3] != '' and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update("update  [payout].[dbo].[TOF_Reciepting] set Amount = CAST(Amount as money)");

		jdbcTemplate.update("update [payout].[dbo].[TOF_Reciepting] set AmtNegative=[Amount] +'-'");

		final String query = "select '8Q','4',[Clientid],'SC','I',[PolicyNo],[Amount],'LP',Source_GLCode,Applicationno,AmtNegative ,Callid,[ApproverCode] from [payout].[dbo].[TOF_Reciepting]";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofRecieptingExport>>() {
			@Override
			public List<TofRecieptingExport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofRecieptingExport> studentList = new ArrayList<TofRecieptingExport>();
				while (rs.next()) {
					TofRecieptingExport student = new TofRecieptingExport(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<BoDuplicateExport> exportBoDuplicate() {

		final String query = "select contractno,clientno,policystatus,custfullname  from [payout].[dbo].[TargetBoTof] where flag='Y'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<BoDuplicateExport>>() {
			@Override
			public List<BoDuplicateExport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BoDuplicateExport> studentList = new ArrayList<BoDuplicateExport>();
				while (rs.next()) {
					BoDuplicateExport student = new BoDuplicateExport(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofRecieptingContractNo> tofcontractrecipt(String startdate, String enddate) {

		jdbcTemplate.update("truncate table [payout].[dbo].[TOF_Reciepting]");

		jdbcTemplate.update(
				"update [TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag='Y',oktoprocessflag='N', managerqueue_status='Target Policy1 and Target Policy1 is same' where  current_Status='OK TO PROCESS' and  [Target contract no1]=[Target contract no2] and [Target contract no1] !='' and [Target contract no2] !=''");

		jdbcTemplate.update(
				"insert  into [payout].[dbo].[TOF_Reciepting] ([Callid],[PolicyNo],[Clientid],[Amount],TargetContractNo,[ApproverCode],Source_GLCode) select Callid,Policyno,ClientId,[Amount for transfer1],[Target contract no1],Approver_Code,Source_GLCode from [TI Report] where current_Status='OK TO PROCESS' and [Target contract no1] != ''  and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"insert  into [payout].[dbo].[TOF_Reciepting] ([Callid],[PolicyNo],[Clientid],[Amount],TargetContractNo,[ApproverCode],Source_GLCode) select Callid,Policyno,ClientId,[Amount for transfer2],[Target contract no2],Approver_Code,Source_GLCode from [TI Report] where current_Status='OK TO PROCESS' and [Amount for transfer2] not in ( '0.0','0') and [Target contract no2] !='' and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update(
				"insert  into [payout].[dbo].[TOF_Reciepting] ([Callid],[PolicyNo],[Clientid],[Amount],TargetContractNo,[ApproverCode],Source_GLCode) select Callid,Policyno,ClientId,[Amount for transfer3],[Target contract no3],Approver_Code,Source_GLCode from [TI Report] where current_Status='OK TO PROCESS' and [Amount for transfer3] not in ( '0.0','0') and [Target contract no3] !='' and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		jdbcTemplate.update("update  [payout].[dbo].[TOF_Reciepting] set Amount = CAST(Amount as money)");

		jdbcTemplate.update("update [payout].[dbo].[TOF_Reciepting] set AmtNegative=[Amount] +'-'");

		final String query = "select '8Q','4',[Clientid],'LP','S',TargetContractNo,[Amount],'LP',Source_GLCode,PolicyNo,AmtNegative ,Callid,[ApproverCode] from [payout].[dbo].[TOF_Reciepting]";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofRecieptingContractNo>>() {
			@Override
			public List<TofRecieptingContractNo> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofRecieptingContractNo> studentList = new ArrayList<TofRecieptingContractNo>();
				while (rs.next()) {
					TofRecieptingContractNo student = new TofRecieptingContractNo(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<BulkCallClosure> bulkcallclosure(String startdate, String enddate) {

		final String query = "select Callid, 'TOF Done refer Receipt No'+Reciept_No ,'Query Processed', '' from  [TI Report] where current_Status='OK TO PROCESS' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<BulkCallClosure>>() {
			@Override
			public List<BulkCallClosure> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BulkCallClosure> studentList = new ArrayList<BulkCallClosure>();
				while (rs.next()) {
					BulkCallClosure student = new BulkCallClosure(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofStopPayment> stoppayment(String startdate, String enddate) {

		jdbcTemplate.update(
				"update a set a.[ChqAmt]=b.Net_Amt , a.[ChqDate]=b.Printing_Date, a.[NameOfCustomer]=b.Customer_Name, a.[Typed]=b.Payment_Reason  from [payout].[dbo].[TI Report] a ,Cheque_TOT b where a.PRN_No=b.PRN and a.Policyno=b.Contract_No and a.Discrepancy='Stop Payment' and TOFDoneDate between '"
						+ startdate + "' and '" + enddate + "'");

		final String query = "select [Date_StopPayment],'TOF Cases',PRN_No,[ChqAmt],[ChqDate],'','','',[NameOfCustomer],Policyno,[Typed],Callid,'SELF DECLARATION & CHEQUE COPY' from [payout].[dbo].[TI Report] where Discrepancy='Stop Payment' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofStopPayment>>() {
			@Override
			public List<TofStopPayment> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofStopPayment> studentList = new ArrayList<TofStopPayment>();
				while (rs.next()) {
					TofStopPayment student = new TofStopPayment(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofUnclaimamtmodel> uncalimamtof(String startdate, String enddate) {

		final String query = "select Callid,Policyno,Discrepancy,Transaction_No from [TI Report] where Discrepancy = 'Unclaim amount' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofUnclaimamtmodel>>() {
			@Override
			public List<TofUnclaimamtmodel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofUnclaimamtmodel> studentList = new ArrayList<TofUnclaimamtmodel>();
				while (rs.next()) {
					TofUnclaimamtmodel student = new TofUnclaimamtmodel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofUnclaimamtmodel> scwftof(String startdate, String enddate) {

		final String query = "select Callid,Policyno,Discrepancy,Transaction_No from [TI Report] where Discrepancy = 'SCWF' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofUnclaimamtmodel>>() {
			@Override
			public List<TofUnclaimamtmodel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofUnclaimamtmodel> studentList = new ArrayList<TofUnclaimamtmodel>();
				while (rs.next()) {
					TofUnclaimamtmodel student = new TofUnclaimamtmodel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofUnclaimamtmodel> staleprntof(String startdate, String enddate) {

		final String query = "select Callid,Policyno,Discrepancy,Transaction_No from [TI Report] where Discrepancy = 'Stale PRN Entry' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofUnclaimamtmodel>>() {
			@Override
			public List<TofUnclaimamtmodel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofUnclaimamtmodel> studentList = new ArrayList<TofUnclaimamtmodel>();
				while (rs.next()) {
					TofUnclaimamtmodel student = new TofUnclaimamtmodel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofMwpaExport> Mwpa(String startdate, String enddate) {

		final String query = "select Callid,Policyno,[Source of Business] from [TI Report] where [Source of Business]='MW' and current_Status='OK TO PROCESS' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofMwpaExport>>() {
			@Override
			public List<TofMwpaExport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofMwpaExport> studentList = new ArrayList<TofMwpaExport>();
				while (rs.next()) {
					TofMwpaExport student = new TofMwpaExport(rs.getString(1), rs.getString(2), rs.getString(3));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofPaymentReversal> paymentreversal(String startdate, String enddate) {

		final String query = "select Callid,Policyno,Discrepancy,PRN_No from [TI Report] where Discrepancy='Payment Reversal' and TOFDoneDate between '"
				+ startdate + "' and '" + enddate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofPaymentReversal>>() {
			@Override
			public List<TofPaymentReversal> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofPaymentReversal> studentList = new ArrayList<TofPaymentReversal>();
				while (rs.next()) {
					TofPaymentReversal student = new TofPaymentReversal(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofModel> tofMasterExport(String startdate, String enddate) {

		final String query = "select Callid,DateAssign,SubType,CallSource,PolicyNo,AdvisorName,TargetNo,Amt,Remark,Reason,Approval,TOFForm,Name,SuspenseAmt,Status,AC,PRN,TDS,CallId2,Source,Remark2,ProdCode,ReceiptNo,CustId from Tbl_TofMaster where upl_date  between '"+ startdate + "' and '" + enddate + "'";
		
		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofModel>>() {
			@Override
			public List<TofModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofModel> studentList = new ArrayList<TofModel>();
				while (rs.next()) {
					TofModel student = new TofModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TioReportModel> tofTioExport(String startdate, String enddate) {

		final String query = "select Callid,Dateassign,Assignedby,Assignee,Calltype,Subtype,Tracker,Callsource,Callsourceref,Committat,Callcategory,\r\n"
				+ "Received_Date,Owner,[Subset.Hni],Policyno,Applicationno,Closereason,Advisorname,Smname,Calldesc,Location1,Blackliststatus,\r\n"
				+ "Tatdate,Accmgr,Desc1,Groupname,Subgroup,Strfield2,Areacode,Nri,Agenttype,Srcappno,Srccntno,[Target application no1],\r\n"
				+ "[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],\r\n"
				+ "[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],Chqno,Amount,\r\n"
				+ "[Cheque defaced],Agentid,[Prod Desc],[Dbo Custmaster.Hni],Vipindicator,Firstname,Lastname,Status,[Source of Business],\r\n"
				+ "[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],BranchCode,\r\n"
				+ "Channel1,Channel10,Channel9,Channel13,Channel,[Target Channel 10],[Target Channel 10 Final],[Target Channel13],\r\n"
				+ " [Target Channel 13 Final],[Target Structure], [Target Product Category Final],[Sales Zone],[Sales State],Approver,\r\n"
				+ " [Approver 2],[Approver DNP Renewal],FV,SV  from [Ti Report Upload] where upl_date  between '"+ startdate + "' and '" + enddate + "'";
		
//		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TioReportModel>>() {
			@Override
			public List<TioReportModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TioReportModel> studentList = new ArrayList<TioReportModel>();
				while (rs.next()) {
					TioReportModel student = new TioReportModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24),rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
							rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46),
							rs.getString(47), rs.getString(48),rs.getString(49), rs.getString(50),
							rs.getString(51), rs.getString(52), rs.getString(53), rs.getString(54), rs.getString(55),
							rs.getString(56), rs.getString(57), rs.getString(58), rs.getString(59), rs.getString(60),
							rs.getString(61), rs.getString(62), rs.getString(63), rs.getString(64), rs.getString(65),
							rs.getString(66), rs.getString(67), rs.getString(68), rs.getString(69), rs.getString(70),
							rs.getString(71), rs.getString(72),rs.getString(73), rs.getString(74),
							rs.getString(75), rs.getString(76), rs.getString(77), rs.getString(78), rs.getString(79),
							rs.getString(80));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<TofModel> tofDPTExport(String startdate, String enddate) {

//		final String query = "select Callid,Dateassign,Assignedby,Assignee,Calltype,Subtype,Tracker,Callsource,Callsourceref,Committat,Callcategory,\r\n"
//				+ "Received_Date,Owner,[Subset.Hni],Policyno,Applicationno,Closereason,Advisorname,Smname,Calldesc,Location1,Blackliststatus,\r\n"
//				+ "Tatdate,Accmgr,Desc1,Groupname,Subgroup,Strfield2,Areacode,Nri,Agenttype,Srcappno,Srccntno,[Target application no1],\r\n"
//				+ "[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],\r\n"
//				+ "[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],Chqno,Amount,\r\n"
//				+ "[Cheque defaced],Agentid,[Prod Desc],[Dbo Custmaster.Hni],Vipindicator,Firstname,Lastname,Status,[Source of Business],\r\n"
//				+ "[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],BranchCode,\r\n"
//				+ "Channel1,Channel10,Channel9,Channel13,Channel,[Target Channel 10],[Target Channel 10 Final],[Target Channel13],\r\n"
//				+ " [Target Channel 13 Final],[Target Structure], [Target Product Category Final],[Sales Zone],[Sales State],Approver,\r\n"
//				+ " [Approver 2],[Approver DNP Renewal],FV,SV  from [Ti Report Upload] where Subtype='Direct Policy Transfer' and  upl_date  between '"+ startdate + "' and '" + enddate + "'";
//		
//		

		final String query = "select Callid,DateAssign,SubType,CallSource,PolicyNo,AdvisorName,TargetNoDPTFresh,Amt,Remark,Reason,"
				+ "Approval,TOFForm,Name,SuspenseAmt,Status,AC,PRN,TDS,CallId2,Source,Remark2,ProdCode,ReceiptNo,CustId "
				+ "from Tbl_TofMaster where   Subtype='Direct Policy Transfer' and upl_date  between '"+ startdate + "' and '" + enddate + "'";
		
		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofModel>>() {
			@Override
			public List<TofModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofModel> studentList = new ArrayList<TofModel>();
				while (rs.next()) {
					TofModel student = new TofModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24));
					studentList.add(student);
				}
				return studentList;
			}
		});
		
	}
		
	@Override
	public List<TofModel> tofFreshExport(String startdate, String enddate) {

//		final String query = "select Callid,Dateassign,Assignedby,Assignee,Calltype,Subtype,Tracker,Callsource,Callsourceref,Committat,Callcategory,\r\n"
//				+ "Received_Date,Owner,[Subset.Hni],Policyno,Applicationno,Closereason,Advisorname,Smname,Calldesc,Location1,Blackliststatus,\r\n"
//				+ "Tatdate,Accmgr,Desc1,Groupname,Subgroup,Strfield2,Areacode,Nri,Agenttype,Srcappno,Srccntno,[Target application no1],\r\n"
//				+ "[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],\r\n"
//				+ "[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],Chqno,Amount,\r\n"
//				+ "[Cheque defaced],Agentid,[Prod Desc],[Dbo Custmaster.Hni],Vipindicator,Firstname,Lastname,Status,[Source of Business],\r\n"
//				+ "[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],BranchCode,\r\n"
//				+ "Channel1,Channel10,Channel9,Channel13,Channel,[Target Channel 10],[Target Channel 10 Final],[Target Channel13],\r\n"
//				+ " [Target Channel 13 Final],[Target Structure], [Target Product Category Final],[Sales Zone],[Sales State],Approver,\r\n"
//				+ " [Approver 2],[Approver DNP Renewal],FV,SV  from [Ti Report Upload] where  Subtype like '%Reinvestment%' and upl_date  between '"+ startdate + "' and '" + enddate + "'";
//		
//		System.out.println(" "+query);


		final String query = "select Callid,DateAssign,SubType,CallSource,PolicyNo,AdvisorName,TargetNoDPTFresh,Amt,Remark,Reason,"
				+ "Approval,TOFForm,Name,SuspenseAmt,Status,AC,PRN,TDS,CallId2,Source,Remark2,ProdCode,ReceiptNo,CustId "
				+ "from Tbl_TofMaster where   Subtype like '%Rein%' and upl_date  between '"+ startdate + "' and '" + enddate + "'";
		
		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofModel>>() {
			@Override
			public List<TofModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofModel> studentList = new ArrayList<TofModel>();
				while (rs.next()) {
					TofModel student = new TofModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

//	@Override
//	public List<TioReportModel> tofRenvExport(String startdate, String enddate) {
//
//		final String query = "select Callid,Dateassign,Assignedby,Assignee,Calltype,Subtype,Tracker,Callsource,Callsourceref,Committat,Callcategory,\r\n"
//				+ "Received_Date,Owner,[Subset.Hni],Policyno,Applicationno,Closereason,Advisorname,Smname,Calldesc,Location1,Blackliststatus,\r\n"
//				+ "Tatdate,Accmgr,Desc1,Groupname,Subgroup,Strfield2,Areacode,Nri,Agenttype,Srcappno,Srccntno,[Target application no1],\r\n"
//				+ "[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],\r\n"
//				+ "[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],Chqno,Amount,\r\n"
//				+ "[Cheque defaced],Agentid,[Prod Desc],[Dbo Custmaster.Hni],Vipindicator,Firstname,Lastname,Status,[Source of Business],\r\n"
//				+ "[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],BranchCode,\r\n"
//				+ "Channel1,Channel10,Channel9,Channel13,Channel,[Target Channel 10],[Target Channel 10 Final],[Target Channel13],\r\n"
//				+ " [Target Channel 13 Final],[Target Structure], [Target Product Category Final],[Sales Zone],[Sales State],Approver,\r\n"
//				+ " [Approver 2],[Approver DNP Renewal],FV,SV  from [Ti Report Upload] where Subtype like '%Renewal%' and  upl_date  between '"+ startdate + "' and '" + enddate + "'";
//		
////		System.out.println(" "+query);
//
//		return jdbcTemplate.query(query, new ResultSetExtractor<List<TioReportModel>>() {
//			@Override
//			public List<TioReportModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<TioReportModel> studentList = new ArrayList<TioReportModel>();
//				while (rs.next()) {
//					TioReportModel student = new TioReportModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
//							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
//							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
//							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
//							rs.getString(23), rs.getString(24),rs.getString(25), rs.getString(26),
//							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
//							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
//							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
//							rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46),
//							rs.getString(47), rs.getString(48),rs.getString(49), rs.getString(50),
//							rs.getString(51), rs.getString(52), rs.getString(53), rs.getString(54), rs.getString(55),
//							rs.getString(56), rs.getString(57), rs.getString(58), rs.getString(59), rs.getString(60),
//							rs.getString(61), rs.getString(62), rs.getString(63), rs.getString(64), rs.getString(65),
//							rs.getString(66), rs.getString(67), rs.getString(68), rs.getString(69), rs.getString(70),
//							rs.getString(71), rs.getString(72),rs.getString(73), rs.getString(74),
//							rs.getString(75), rs.getString(76), rs.getString(77), rs.getString(78), rs.getString(79),
//							rs.getString(80));
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//	}
	
	
	@Override
	public List<TofModel> tofRenvExport(String startdate, String enddate) {

//		final String query = "select Callid,Dateassign,Assignedby,Assignee,Calltype,Subtype,Tracker,Callsource,Callsourceref,Committat,Callcategory,\r\n"
//				+ "Received_Date,Owner,[Subset.Hni],Policyno,Applicationno,Closereason,Advisorname,Smname,Calldesc,Location1,Blackliststatus,\r\n"
//				+ "Tatdate,Accmgr,Desc1,Groupname,Subgroup,Strfield2,Areacode,Nri,Agenttype,Srcappno,Srccntno,[Target application no1],\r\n"
//				+ "[Target contract no1],[Amount for transfer1],[Target application no2],[Target contract no2],[Amount for transfer2],\r\n"
//				+ "[Target application no3],[Target contract no3],[Amount for transfer3],[Amount for excess refund],Chqno,Amount,\r\n"
//				+ "[Cheque defaced],Agentid,[Prod Desc],[Dbo Custmaster.Hni],Vipindicator,Firstname,Lastname,Status,[Source of Business],\r\n"
//				+ "[Date of Death],[Assignee Tag],[Product 1],[Rainvest Tag],[Product 2],[S2S Propensity],[DNP Indi],BranchCode,\r\n"
//				+ "Channel1,Channel10,Channel9,Channel13,Channel,[Target Channel 10],[Target Channel 10 Final],[Target Channel13],\r\n"
//				+ " [Target Channel 13 Final],[Target Structure], [Target Product Category Final],[Sales Zone],[Sales State],Approver,\r\n"
//				+ " [Approver 2],[Approver DNP Renewal],FV,SV  from [Ti Report Upload] where Subtype like '%Renewal%' and  upl_date  between '"+ startdate + "' and '" + enddate + "'";
//		
//		System.out.println(" "+query);

		final String query = "select Callid,DateAssign,SubType,CallSource,PolicyNo,AdvisorName,MergeTargetPol,Amt,Remark,Reason,"
				+ "Approval,TOFForm,Name,SuspenseAmt,Status,AC,PRN,TDS,CallId2,Source,Remark2,ProdCode,ReceiptNo,CustId "
				+ "from Tbl_TofMaster where SubType not in ('Direct Policy Transfer','Payout Chq Towards Reinvestment','Payout chq towards Lapse Reinstatement') and upl_date  between '"+ startdate + "' and '" + enddate + "'";
		
		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofModel>>() {
			@Override
			public List<TofModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofModel> studentList = new ArrayList<TofModel>();
				while (rs.next()) {
					TofModel student = new TofModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24));
					studentList.add(student);
				}
				return studentList;
			}
		});	}

	@Override
	public List<TofHoldModel> tofHoldDataExport(String startdate, String enddate) {



		final String query = "select CONTRACT_NO,TOF_Call_ID,CALL_ID,Hold_Date,Till_Date,Ageing,SOURCE,CALLTYPE,SUBTYPE,RECVDBY,CALLDESC,Ownership,Department  from [payout].[dbo].[Tbl_TofHold] where TOF_Call_ID is not null and upldate  between '"+ startdate + "' and '" + enddate + "'";
		
//		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofHoldModel>>() {
			@Override
			public List<TofHoldModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofHoldModel> studentList = new ArrayList<TofHoldModel>();
				while (rs.next()) {
					TofHoldModel student = new TofHoldModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});	}

	@Override
	public List<TofHoldModel> tofHoldDORExport(String startdate, String enddate) {

	
		final String query = "select  TOF_Call_ID,CONTRACT_NO,SOURCE,Department,SUBTYPE,CALL_ID,'',''  from [payout].[dbo].[Tbl_TofHold] where TOF_Call_ID is not null and  SOURCE='DOR'  and upldate  between '"+ startdate + "' and '" + enddate + "'";
		
//		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofHoldModel>>() {
			@Override
			public List<TofHoldModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofHoldModel> studentList = new ArrayList<TofHoldModel>();
				while (rs.next()) {
					TofHoldModel student = new TofHoldModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});	}

	@Override
	public List<TofHoldModel> tofHoldHoldExport(String startdate, String enddate) {



		final String query = "select TOF_Call_ID,CONTRACT_NO,SOURCE,Department,SUBTYPE,CALL_ID,'',''  "
				+ "from [payout].[dbo].[Tbl_TofHold] where TOF_Call_ID is not null and  SOURCE!='DOR' and  Subtype not like '%PAN Updation%'  and  Subtype not like '%Surrender Reinstatement%' and upldate  between '"+ startdate + "' and '" + enddate + "'";
		
//		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofHoldModel>>() {
			@Override
			public List<TofHoldModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofHoldModel> studentList = new ArrayList<TofHoldModel>();
				while (rs.next()) {
					TofHoldModel student = new TofHoldModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});	
	
	}

	@Override
	public List<TofHoldModel> tofHoldPanUpdExport(String startdate, String enddate) {



		final String query = "select  TOF_Call_ID,CONTRACT_NO,SOURCE,Department,SUBTYPE,CALL_ID,'','' "
				+ "from [payout].[dbo].[Tbl_TofHold] where TOF_Call_ID is not null and   Subtype like '%PAN Updation%' and upldate  between '"+ startdate + "' and '" + enddate + "'";
		
//		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofHoldModel>>() {
			@Override
			public List<TofHoldModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofHoldModel> studentList = new ArrayList<TofHoldModel>();
				while (rs.next()) {
					TofHoldModel student = new TofHoldModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});	}

	@Override
	public List<TofHoldModel> tofHoldsurrExport(String startdate, String enddate) {



		final String query = "select TOF_Call_ID,CONTRACT_NO,SOURCE,Department,SUBTYPE,CALL_ID,'','' "
				+ "from [payout].[dbo].[Tbl_TofHold] where TOF_Call_ID is not null and   Subtype like '%Surrender Reinstatement%' and upldate  between '"+ startdate + "' and '" + enddate + "'";
		
//		System.out.println(" "+query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<TofHoldModel>>() {
			@Override
			public List<TofHoldModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TofHoldModel> studentList = new ArrayList<TofHoldModel>();
				while (rs.next()) {
					TofHoldModel student = new TofHoldModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});	}


}
