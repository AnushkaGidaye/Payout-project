package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.SourceTargetDetails;
import com.prodata.Payoutprocess.model.TargetDetailsModel;
import com.prodata.Payoutprocess.model.Tof_model;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.TOFRepo;

@Component
public class TOF_repoimpl implements TOFRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource dataSource;

	@Override
	public int tofcasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='Name Mismatch'and Name_Mismatch_Flag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> tofcaselist() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='NAME MISMATCH' and Name_Mismatch_Flag='Y' and TOFDoneUser is NULL order by subtype asc",
				new tofcaserowmapper());

		return list;
	}

	private static class tofcaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public List<Tof_model> serach(String policyno, String callid, String subtype, String nameRemark) {

		if (!subtype.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where Mapp_Flag = 'Mapped' and current_Status='NAME MISMATCH' and Name_Mismatch_Flag='Y' and subtype = '"
							+ subtype + "'",
					new tofsearchrecord());

			return list;

		} else if (!policyno.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='NAME MISMATCH' and Name_Mismatch_Flag='Y' and policyno = '"
							+ policyno + "'",
					new tofsearchrecord());

			return list;

		} else {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='NAME MISMATCH' and Name_Mismatch_Flag='Y' and  callid ='"
							+ callid + "'",
					new tofsearchrecord());

			return list;

		}

	}

	private static class tofsearchrecord implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Received_Date"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));

			return tofcase;
		}
	}

	@Override
	public List<Tof_model> display(String policyno, String callid, String nameRemark, String username) {

		List<Tof_model> list = jdbctemplate.query(
				"select top(1) Policyno, Callid,Calltype,Subtype,Assignee,ClientId,Target_Clientid,Location1,Calldesc,[Hold Flag],[HoldReason],[HoldCallid],[HoldOwnership],[HoldDepartmentName],Hold_Discription,[Name_Match_Status],Applicationno,LPPS_Amount,Policy_Status,Approver,[Approver 2],[Approver DNP Renewal],current_Status, Created_By,Created_Date,Approver1,Approver2,State_Head_Approver,DNP_Approver,GL_Code,[Source of Business],[Assignee Tag],[Targe_GL_Code],[Source_PolicyHolderName],[Target contract no1],[Target application no1],[Amount for transfer1],[Target_PolicyHolderName],[Target contract no2],[Target application no2],[Amount for transfer2],[Target contract no3],[Target application no3],[Amount for transfer3] from [payout].[dbo].[TI Report] where Policyno = ? and Callid = ? and ([Name_Match_Status]=?  oR Name_Match_Status is null)",
				new tofdisplayrecord(), policyno, callid, nameRemark);

		return list;
	}

	private static class tofdisplayrecord implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("Policyno"));
			tofcase.setCallid(rs.getString("Callid"));
			tofcase.setCalltype(rs.getString("Calltype"));
			tofcase.setSubtype(rs.getString("Subtype"));
			tofcase.setAssignee(rs.getString("Assignee"));
			tofcase.setClientid(rs.getString("ClientId"));
			tofcase.setTargetclientid(rs.getString("Target_Clientid"));
			tofcase.setLocation(rs.getString("Location1"));
			tofcase.setCalldecision(rs.getString("Calldesc"));
			tofcase.setHoldflag(rs.getString("Hold Flag"));
			tofcase.setHoldreason(rs.getString("HoldReason"));
			tofcase.setHoldcallid(rs.getString("HoldCallid"));
			tofcase.setHoldownership(rs.getString("HoldOwnership"));
			tofcase.setHolddeptname(rs.getString("HoldDepartmentName"));
			tofcase.setHolddesc(rs.getString("Hold_Discription"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			tofcase.setSourceapplicationno(rs.getString("Applicationno"));
			tofcase.setLppsamt(rs.getString("LPPS_Amount"));
			tofcase.setPolicyStatus(rs.getString("Policy_Status"));
			tofcase.setApproverti1(rs.getString("Approver"));
			tofcase.setApproverti2(rs.getString("Approver 2"));
			tofcase.setDnpApprover(rs.getString("Approver DNP Renewal"));
			tofcase.setCurrentstatus(rs.getString("current_Status"));
			tofcase.setCreatedBy(rs.getString("Created_By"));
			tofcase.setCreatedDate(rs.getString("Created_Date"));
			tofcase.setApproval1(rs.getString("Approver1"));
			tofcase.setApprovaltwo(rs.getString("Approver2"));
			tofcase.setStateheadapproval(rs.getString("State_Head_Approver"));
			tofcase.setDnpapproval1(rs.getString("DNP_Approver"));
			tofcase.setGlcode(rs.getString("GL_Code"));
			tofcase.setSourceofbusiness(rs.getString("Source of Business"));
			tofcase.setAssigneetag(rs.getString("Assignee Tag"));
			tofcase.setTargetglcode(rs.getString("Targe_GL_Code"));

			// tofcase.setSourceamount(rs.getString("Source_Amount"));
			tofcase.setSourcepolicyholdername(rs.getString("Source_PolicyHolderName"));
			tofcase.setTargetpolicyholdername(rs.getString("Target_PolicyHolderName"));

			SourceTargetDetails source = new SourceTargetDetails();

			source.setSourcepolicyno(rs.getString("Policyno"));
			source.setSourceapplicationno(rs.getString("Applicationno"));
			source.setSourceamoutfortof(rs.getString("LPPS_Amount"));
			source.setSourcepolicyholdername(rs.getString("Source_PolicyHolderName"));
			tofcase.getSourcelist().add(source);

			TargetDetailsModel target1 = new TargetDetailsModel();

			target1.setTargetContractNo1(rs.getString("Target contract no1"));
			target1.setTargetApplicatioNo1(rs.getString("Target application no1"));
			target1.setAmountForTof1(rs.getString("Amount for transfer1"));
			target1.setPolicyHolderName(rs.getString("Target_PolicyHolderName"));
			double amount = Double.parseDouble(
					rs.getString("Amount for transfer1") != null ? rs.getString("Amount for transfer1") : "0");
			if (amount > 0 || target1.getTargetContractNo1() != null || target1.getTargetApplicatioNo1() != null) {

				tofcase.getTargetlist().add(target1);

			}

			TargetDetailsModel target2 = new TargetDetailsModel();

			target2.setTargetContractNo1(rs.getString("Target contract no2"));
			target2.setTargetApplicatioNo1(rs.getString("Target application no2"));
			target2.setAmountForTof1(rs.getString("Amount for transfer2"));
			target2.setPolicyHolderName(rs.getString("Target_PolicyHolderName"));

			amount = Double.parseDouble(
					rs.getString("Amount for transfer2") != null ? rs.getString("Amount for transfer2") : "0");

			if (amount > 0) {
				tofcase.getTargetlist().add(target2);

			}

			TargetDetailsModel target3 = new TargetDetailsModel();

			target3.setTargetContractNo1(rs.getString("Target contract no3"));
			target3.setTargetApplicatioNo1(rs.getString("Target application no3"));
			target3.setAmountForTof1(rs.getString("Amount for transfer3"));
			target3.setPolicyHolderName(rs.getString("Target_PolicyHolderName"));

			amount = Double.parseDouble(
					rs.getString("Amount for transfer3") != null ? rs.getString("Amount for transfer3") : "0");

			if (amount > 0) {
				tofcase.getTargetlist().add(target3);

			}

			return tofcase;
		}
	}

	@Override
	public List<String> stateheadname() {
		return jdbctemplate.queryForList(
				"select distinct(StateHeadName) from State_Head_File order by StateHeadName ASC", String.class);
	}

	@Override
	public List<String> tofsubtypelist() {
		return jdbctemplate.queryForList("select distinct(Subtype) from [payout].[dbo].[TI Report] where Subtype != ''",
				String.class);
	}

	@Override
	public int getCncCount() {
//		return jdbctemplate.queryForObject(
//				"select count(*) from [payout].[dbo].[cncfile] where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag='Mapped'",
//				Integer.class);
		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cncfile] where upl_date = convert(varchar, getdate(), 23) and calltype='Transfer of Funds'",
				Integer.class);

	}

	@Override
	public int getTioReportCount() {
		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag='Mapped'",
				Integer.class);

	}

	@Override
	public int getBoCount() {
		return jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[BoTof]", Integer.class);

	}

	@Override
	public int getNastieCount() {
		return jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[Nastie_Output]", Integer.class);

	}

	@Override
	public List<String> approver1List() {
		return jdbctemplate.queryForList("select distinct([Name]) from [payout].[dbo].[Approver1] order by [Name] ASC",
				String.class);

	}

	@Override
	public List<Tof_model> getDip(String callid) {

		List<Tof_model> b = new ArrayList<>();
		b = jdbctemplate.query(
				"select top (1) [Approver DNP Renewal]  from [payout].[dbo].[TI Report] where  Callid=? ",
				new reversalRowMapper(), callid);
		// //System.out.println("b...." + b);
		return b;
	}

	private static class reversalRowMapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofmodel = new Tof_model();

			tofmodel.setDnpApprover(rs.getString(1));

			return tofmodel;
		}
	}

	@Override
	public List<String> approver2List() {
		return jdbctemplate.queryForList("select distinct([Name]) from [payout].[dbo].[Approver2] order by [Name] ASC",
				String.class);

	}

	@Override
	public List<String> dnpapproverList() {
		return jdbctemplate.queryForList(
				"select distinct([Name]) from [payout].[dbo].[DNP_Approver] order by [Name] ASC", String.class);

	}

	@Override
	public boolean insertTofData(Tof_model tofmodel, SourceTargetDetails sourcedetails, String policyno, String callid,
			String status, HttpSession s) {
		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
			String d1 = formatter2.format(date);

			//System.out.println("tofmodel1 - " + tofmodel);

			//System.out.println("sourcedetails - " + sourcedetails);

			if (status.equalsIgnoreCase("NAME MISMATCH")) {
				if (tofmodel.getNamecheck().equalsIgnoreCase("Name Mismatch")
						|| tofmodel.getApprovalcheck().equalsIgnoreCase("Approval Required")
						|| (tofmodel.getDiscrepancydrop().equalsIgnoreCase("No Money"))) {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set Name_Mismatch_Reason=?,[Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , LPPS_Amount=?,current_Status = ?,discrepancyflag=?,Name_Mismatch_Flag=?, [TOFDoneDate]=?,[TOFDoneUser]=? ,[User_Selected_GLCode]=?, Transaction_No = ?,PRN_No=?, Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNameMismatchReason(), tofmodel.getNamecheck(), tofmodel.getApprovalcheck(),
							tofmodel.getCreatedBy(), tofmodel.getCreatedDate(), tofmodel.getLppsamt(), "DISCREPANCY",
							"Y", "N", d1, username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

				} else {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set [Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , Source_Amount=?,current_Status=?,oktoprocessflag=?,Name_Mismatch_Flag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=?,Transaction_No=?,PRN_No=?,Discrepancy=?,Namecheckuser=? where Policyno=? and Callid=?",
							tofmodel.getNamecheck(), tofmodel.getApprovalcheck(), tofmodel.getCreatedBy(),
							tofmodel.getCreatedDate(), tofmodel.getSourceamount(), "OK TO PROCESS", "Y", "N", d1,
							username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag = 'Y', Name_Mismatch_Flag='N' , managerqueue_status = 'GL Code Mismatch' where GL_Code != User_Selected_GLCode and Policyno=? and Callid=?",
							tofmodel.getPolicyno(), tofmodel.getCallid());

				}
			}

			else if (status.equalsIgnoreCase("APPROVAL CHECKING")) {
				if (tofmodel.getNamecheck().equalsIgnoreCase("Name Mismatch")
						|| tofmodel.getApprovalcheck().equalsIgnoreCase("Approval Required")
						|| (tofmodel.getDiscrepancydrop().equalsIgnoreCase("No Money"))) {

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set Name_Mismatch_Reason=?,[Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? ,Source_Amount=?,current_Status = ?,discrepancyflag=?,approval_Flag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=?,Transaction_No=? ,PRN_No = ?,Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNameMismatchReason(), tofmodel.getNamecheck(), tofmodel.getApprovalcheck(),
							tofmodel.getCreatedBy(), tofmodel.getCreatedDate(), tofmodel.getSourceamount(),
							"DISCREPANCY", "Y", "N", d1, username, tofmodel.getUserselectedglcode(),
							tofmodel.getTransactionno(), tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username,
							tofmodel.getPolicyno(), tofmodel.getCallid());

				} else {

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set [Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? ,Source_Amount=?,current_Status=?,oktoprocessflag=?,approval_Flag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=?,Transaction_No=?,PRN_No=?,Discrepancy=?,Approvercheckuser=? where Policyno=? and Callid=?",
							tofmodel.getNamecheck(), tofmodel.getApprovalcheck(), tofmodel.getCreatedBy(),
							tofmodel.getCreatedDate(), tofmodel.getSourceamount(), "OK TO PROCESS", "Y", "N", d1,
							username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag = 'Y', approval_Flag='N', managerqueue_status = 'GL Code Mismatch' where GL_Code != User_Selected_GLCode and Policyno=? and Callid=?",
							tofmodel.getPolicyno(), tofmodel.getCallid());

				}
			}

			else if (status.equalsIgnoreCase("DISCREPANCY")
					|| (!tofmodel.getDiscrepancydrop().equalsIgnoreCase("select"))) {

				if (tofmodel.getNamecheck().equalsIgnoreCase("Name Mismatch")
						|| tofmodel.getApprovalcheck().equalsIgnoreCase("Approval Required")) {

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set Name_Mismatch_Reason=?,[Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? ,Source_Amount=?,current_Status = ?,discrepancyflag=?,approval_Flag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=? ,Transaction_No=?,PRN_No=?,Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNameMismatchReason(), tofmodel.getNamecheck(), tofmodel.getApprovalcheck(),
							tofmodel.getCreatedBy(), tofmodel.getCreatedDate(), tofmodel.getSourceamount(),
							"DISCREPANCY", "Y", "N", d1, username, tofmodel.getUserselectedglcode(),
							tofmodel.getTransactionno(), tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username,
							tofmodel.getPolicyno(), tofmodel.getCallid());

				} else {

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set [Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? ,Source_Amount=?,current_Status=?,oktoprocessflag=?,discrepancyflag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=? ,Transaction_No=?,PRN_No=? ,Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNamecheck(), tofmodel.getApprovalcheck(), tofmodel.getCreatedBy(),
							tofmodel.getCreatedDate(), tofmodel.getSourceamount(), "OK TO PROCESS", "Y", "N", d1,
							username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

				}
			}

			else if (status.equalsIgnoreCase("ASSIGNEE")) {
				if (tofmodel.getNamecheck().equalsIgnoreCase("Name Mismatch")
						|| tofmodel.getApprovalcheck().equalsIgnoreCase("Approval Required")
						|| (tofmodel.getDiscrepancydrop().equalsIgnoreCase("No Money"))) {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set Name_Mismatch_Reason=?,[Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , LPPS_Amount=?,current_Status = ?,discrepancyflag=?,assigneflag=?, [TOFDoneDate]=?,[TOFDoneUser]=? ,[User_Selected_GLCode]=?, Transaction_No = ?,PRN_No=?, Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNameMismatchReason(), tofmodel.getNamecheck(), tofmodel.getApprovalcheck(),
							tofmodel.getCreatedBy(), tofmodel.getCreatedDate(), tofmodel.getLppsamt(), "DISCREPANCY",
							"Y", "N", d1, username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

				} else {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set [Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , Source_Amount=?,current_Status=?,oktoprocessflag=?,assigneflag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=?,Transaction_No=?,PRN_No=?,Discrepancy=? ,Assigneeuser=? where Policyno=? and Callid=?",
							tofmodel.getNamecheck(), tofmodel.getApprovalcheck(), tofmodel.getCreatedBy(),
							tofmodel.getCreatedDate(), tofmodel.getSourceamount(), "OK TO PROCESS", "Y", "N", d1,
							username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag = 'Y', Name_Mismatch_Flag='N' , managerqueue_status = 'GL Code Mismatch' where GL_Code != User_Selected_GLCode and Policyno=? and Callid=?",
							tofmodel.getPolicyno(), tofmodel.getCallid());

				}
			}

			else if (status.equalsIgnoreCase("MWPA")) {
				if (tofmodel.getNamecheck().equalsIgnoreCase("Name Mismatch")
						|| tofmodel.getApprovalcheck().equalsIgnoreCase("Approval Required")
						|| (tofmodel.getDiscrepancydrop().equalsIgnoreCase("No Money"))) {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set Name_Mismatch_Reason=?,[Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , LPPS_Amount=?,current_Status = ?,discrepancyflag=?,assigneflag=?, [TOFDoneDate]=?,[TOFDoneUser]=? ,[User_Selected_GLCode]=?, Transaction_No = ?,PRN_No=?, Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNameMismatchReason(), tofmodel.getNamecheck(), tofmodel.getApprovalcheck(),
							tofmodel.getCreatedBy(), tofmodel.getCreatedDate(), tofmodel.getLppsamt(), "DISCREPANCY",
							"Y", "N", d1, username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

				} else {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set [Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , Source_Amount=?,current_Status=?,oktoprocessflag=?,assigneflag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=?,Transaction_No=?,PRN_No=?,Discrepancy=? ,mwpauser=? where Policyno=? and Callid=?",
							tofmodel.getNamecheck(), tofmodel.getApprovalcheck(), tofmodel.getCreatedBy(),
							tofmodel.getCreatedDate(), tofmodel.getSourceamount(), "OK TO PROCESS", "Y", "N", d1,
							username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag = 'Y', Name_Mismatch_Flag='N' , managerqueue_status = 'GL Code Mismatch' where GL_Code != User_Selected_GLCode and Policyno=? and Callid=?",
							tofmodel.getPolicyno(), tofmodel.getCallid());

				}
			}

			else if (status.equalsIgnoreCase("MANAGER QUEUE")) {
				if (tofmodel.getNamecheck().equalsIgnoreCase("Name Mismatch")
						|| tofmodel.getApprovalcheck().equalsIgnoreCase("Approval Required")
						|| (tofmodel.getDiscrepancydrop().equalsIgnoreCase("No Money"))) {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set Name_Mismatch_Reason=?,[Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , LPPS_Amount=?,current_Status = ?,discrepancyflag=?,assigneflag=?, [TOFDoneDate]=?,[TOFDoneUser]=? ,[User_Selected_GLCode]=?, Transaction_No = ?,PRN_No=?, Discrepancy=?,Discuser=? where Policyno=? and Callid=?",
							tofmodel.getNameMismatchReason(), tofmodel.getNamecheck(), tofmodel.getApprovalcheck(),
							tofmodel.getCreatedBy(), tofmodel.getCreatedDate(), tofmodel.getLppsamt(), "DISCREPANCY",
							"Y", "N", d1, username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

				} else {

					//System.out.println("sourceamt " + tofmodel.getSourceamount());
					//System.out.println("Transactionno " + tofmodel.getTransactionno());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set [Name_Match_Status]=?,Approval_Check_Status=?, Created_By = ?, Created_Date = ? , Source_Amount=?,current_Status=?,oktoprocessflag=?,assigneflag=?, [TOFDoneDate]=?,[TOFDoneUser]=?,[User_Selected_GLCode]=?,Transaction_No=?,PRN_No=?,Discrepancy=? ,managerqueueuser=? where Policyno=? and Callid=?",
							tofmodel.getNamecheck(), tofmodel.getApprovalcheck(), tofmodel.getCreatedBy(),
							tofmodel.getCreatedDate(), tofmodel.getSourceamount(), "OK TO PROCESS", "Y", "N", d1,
							username, tofmodel.getUserselectedglcode(), tofmodel.getTransactionno(),
							tofmodel.getPrnno(), tofmodel.getDiscrepancydrop(), username, tofmodel.getPolicyno(),
							tofmodel.getCallid());

					jdbctemplate.update(
							"update [payout].[dbo].[TI Report] set current_Status='MANAGER QUEUE' , managerqueueflag = 'Y', Name_Mismatch_Flag='N' , managerqueue_status = 'GL Code Mismatch' where GL_Code != User_Selected_GLCode and Policyno=? and Callid=?",
							tofmodel.getPolicyno(), tofmodel.getCallid());

				}
			}
		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	@Override
	public List<Tof_model> getNamecheck(String policyno) {

		List<Tof_model> b = new ArrayList<>();
		b = jdbctemplate.query("select top (1) [Name_Match_Status]  from [payout].[dbo].[TI Report] where  Policyno=?",
				new NameCheckRowMapper(), policyno);
		//System.out.println("list" + b);
		return b;
	}

	private static class NameCheckRowMapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofmodel = new Tof_model();

			tofmodel.setNamecheck(rs.getString(1));

			return tofmodel;
		}
	}

	@Override
	public int insertApproverChecking(String approval1, String stateheadapproval, String approval2, String dnpapproval1,
			String approvaldiscreason, String username, String date, String policyno, String callid) {
		try {

			jdbctemplate.update(
					"update [payout].[dbo].[TI Report] set Approver1=?,State_Head_Approver=?, [Approver2]=?, DNP_Approver=?, Approval_Required_Reason=?,Approver_Checked_User=?,Approver_Checked_Date=? where Policyno=? and Callid=?",
					approval1, stateheadapproval, approval2, dnpapproval1, approvaldiscreason, username, date, policyno,
					callid);

			//System.out.println(username + ' ' + date + ' ' + policyno + ' ' + approvaldiscreason);
			return 1;
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public List<Tof_model> tofapprovalcaselist() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='APPROVAL CHECKING'and approval_Flag='Y'and TOFDoneUser is NULL order by subtype asc",
				new tofapprovalcaserowmapper());

		return list;
	}

	private static class tofapprovalcaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public int tofapprovalcasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='APPROVAL CHECKING'and approval_Flag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> serachapprover(String policyno, String callid, String subtype, String nameRemark) {

		if (!subtype.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where Mapp_Flag = 'Mapped' and current_Status='APPROVAL CHECKING' and approval_Flag='Y' and subtype = '"
							+ subtype + "'",
					new tofapprovalsearchrecord());

			return list;

		} else if (!policyno.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='APPROVAL CHECKING' and approval_Flag='Y' and policyno = '"
							+ policyno + "'",
					new tofapprovalsearchrecord());

			return list;

		} else {

			//System.out.println("callid " + callid);
			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='APPROVAL CHECKING' and approval_Flag='Y' and callid ='"
							+ callid + "'",
					new tofapprovalsearchrecord());

			return list;

		}

	}

	private static class tofapprovalsearchrecord implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Received_Date"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));

			return tofcase;
		}

	}

	@Override
	public List<Tof_model> getapp(String callid) {

		List<Tof_model> b = new ArrayList<>();
		b = jdbctemplate.query("select top (1) Approver  from [payout].[dbo].[TI Report] where  Callid=? ",
				new approwmapper(), callid);
		// //System.out.println("b...." + b);
		return b;
	}

	private static class approwmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofmodel = new Tof_model();

			tofmodel.setApproverti1(rs.getString(1));

			return tofmodel;
		}
	}

	@Override
	public int insertremarkdata(String discremark) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {
			jdbcTemplate.update("insert into Discepancy_Remark(Remark) values(?)", discremark);

			return 1;
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public List<String> discremark() {

		return jdbctemplate.queryForList("select Remark from Discepancy_Remark", String.class);

	}

	@Override
	public List<Tof_model> toffilescount() {

		List<Tof_model> list = jdbctemplate.query("select * from Tof_FileUpload_Summary", new toffilecountrowmapper());

		return list;
	}

	private static class toffilecountrowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setFilename(rs.getString("File_Name"));
			tofcase.setTotalcount(rs.getString("Total_Count"));
			tofcase.setMatchcount(rs.getString("Matched_Count"));
			tofcase.setUnmatchcount(rs.getString("Unmatched_Count"));

			return tofcase;
		}
	}

	@Override
	public int deleteremarkdata(String dltdiscrepancymark) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {
			jdbcTemplate.update("delete FROM Discepancy_Remark where Remark = ?", dltdiscrepancymark);

			return 1;
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public List<String> toffilename() {
		return jdbctemplate.queryForList("select FileName from TOF_FileName where flag='Y'", String.class);

	}

	@Override
	public boolean tofreupload() {

		jdbctemplate.update("update TOF_FileName set flag='Y'");

		return false;
	}

	@Override
	public int getTargetBoCount() {
		return jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[TargetBoTof]", Integer.class);
	}

	@Override
	public int getLppsCount() {
		return jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[lpps_queryfile]", Integer.class);

	}

	@Override
	public List<Tof_model> tofdisccaselist() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='DISCREPANCY'and discrepancyflag='Y' and TOFDoneUser is NULL order by subtype asc",
				new tofdisccaserowmapper());

		return list;
	}

	private static class tofdisccaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public int tofdisccasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='DISCREPANCY'and discrepancyflag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> serachdisc(String policyno, String callid, String subtype, String nameRemark) {

		if (!subtype.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where Mapp_Flag = 'Mapped' and current_Status='DISCREPANCY' and discrepancyflag='Y' and subtype = '"
							+ subtype + "'",
					new tofdiscsearchrecord());

			return list;

		} else if (!policyno.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='DISCREPANCY' and discrepancyflag='Y' and policyno = '"
							+ policyno + "'",
					new tofdiscsearchrecord());

			return list;

		} else {

			//System.out.println("callid " + callid);
			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='DISCREPANCY' and discrepancyflag='Y' and callid ='"
							+ callid + "'",
					new tofdiscsearchrecord());

			return list;

		}

	}

	private static class tofdiscsearchrecord implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Received_Date"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));

			return tofcase;
		}

	}

	@Override
	public List<String> getGlcode() {
		return jdbctemplate.queryForList("select distinct GLCode from GL_Code", String.class);

	}

	@Override
	public int tofmanagerqueuecasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='MANAGER QUEUE' and managerqueueflag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> tofmanagerqueuelist() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='MANAGER QUEUE' and managerqueueflag='Y' and TOFDoneUser is NULL order by subtype asc",
				new tofmanagerqueuecaserowmapper());

		return list;
	}

	private static class tofmanagerqueuecaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public List<Tof_model> serachmanagerqueue(String policyno, String callid, String subtype, String nameRemark) {

		if (!subtype.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where Mapp_Flag = 'Mapped' and current_Status='MANAGER QUEUE' and managerqueueflag='Y' and subtype = '"
							+ subtype + "'",
					new tofmanagersearchrecord());

			return list;

		} else if (!policyno.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='MANAGER QUEUE' and managerqueueflag='Y' and policyno = '"
							+ policyno + "'",
					new tofmanagersearchrecord());

			return list;

		} else {

			//System.out.println("callid " + callid);
			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='MANAGER QUEUE' and managerqueueflag='Y' and callid ='"
							+ callid + "'",
					new tofmanagersearchrecord());

			return list;

		}

	}

	private static class tofmanagersearchrecord implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Received_Date"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));

			return tofcase;
		}

	}

	@Override
	public int tofassigneecasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> tofassignee() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE'and assigneflag='Y' and TOFDoneUser is NULL order by subtype asc",
				new tofassigneecaserowmapper());

		return list;
	}

	private static class tofassigneecaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public List<Tof_model> serachassignee(String policyno, String callid, String subtype, String nameRemark) {

		if (!subtype.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y' and subtype = '"
							+ subtype + "'",
					new tofsearchserachassignee());

			return list;

		} else if (!policyno.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y' and policyno = '"
							+ policyno + "'",
					new tofsearchserachassignee());

			return list;

		} else {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y' and  callid ='"
							+ callid + "'",
					new tofsearchserachassignee());

			return list;

		}

	}

	private static class tofsearchserachassignee implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Received_Date"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));

			return tofcase;
		}
	}

	@Override
	public int tofmwpacasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='MWPA' and mwpaflag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> tofmwpa() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='MWPA'and mwpaflag='Y' and TOFDoneUser is NULL order by subtype asc",
				new tofmwpacaserowmapper());

		return list;
	}

	private static class tofmwpacaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public int tofscwfcasecount() {

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='SCWF' and scwfflag='Y'",
				Integer.class);

		return count;
	}

	@Override
	public List<Tof_model> tofscwf() {

		List<Tof_model> list = jdbctemplate.query(
				"select policyno,callid,calltype,subtype,Recvddate,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='SCWF'and scwfflag='Y' order by subtype asc",
				new tofscwfcaserowmapper());

		return list;
	}

	private static class tofscwfcaserowmapper implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Recvddate"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));
			return tofcase;
		}
	}

	@Override
	public List<Tof_model> serachmwpa(String policyno, String callid, String subtype, String nameRemark) {

		if (!subtype.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y' and subtype = '"
							+ subtype + "'",
					new tofsearchserachmwpa());

			return list;

		} else if (!policyno.equals("NULL")) {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y' and policyno = '"
							+ policyno + "'",
					new tofsearchserachmwpa());

			return list;

		} else {

			List<Tof_model> list = jdbctemplate.query(
					"select policyno,callid,calltype,subtype,Received_Date,mainageing,[Name_Match_Status] from [payout].[dbo].[TI Report] where subtype in ('Direct Policy Transfer','Freelook Refund - Salvage','Payout chq towards IssuancePayout chq towards Lapse Reinstatement','Payout Chq towards Reinvestment','Payout chq towards Renewal','Payout chq towards Top-up','Refund Cheque Resubmitted') and Mapp_Flag = 'Mapped' and current_Status='ASSIGNEE' and assigneflag='Y' and  callid ='"
							+ callid + "'",
					new tofsearchserachmwpa());

			return list;

		}

	}

	private static class tofsearchserachmwpa implements RowMapper<Tof_model> {
		@Override
		public Tof_model mapRow(ResultSet rs, int rowNum) throws SQLException {
			Tof_model tofcase = new Tof_model();
			tofcase.setPolicyno(rs.getString("policyno"));
			tofcase.setCallid(rs.getString("callid"));
			tofcase.setCalltype(rs.getString("calltype"));
			tofcase.setSubtype(rs.getString("subtype"));
			tofcase.setRecevieddate(rs.getString("Received_Date"));
			tofcase.setAgeing(rs.getString("mainageing"));
			tofcase.setNamecheck(rs.getString("Name_Match_Status"));

			return tofcase;
		}
	}

	@Override
	public String updateuser(String policyno, String callid, String nameRemark, String username) {
		jdbctemplate.update(
				"update [payout].[dbo].[TI Report] set TOFDoneUser = ? where Policyno = ? and Callid = ? and [Name_Match_Status]=?",
				username, policyno, callid, nameRemark);

		return null;
	}

	@Override
	public String gettofuser(String policyno, String callid, String nameRemark, String username) {

		String u = null;

		u = jdbctemplate.queryForObject(
				"select TOFDoneUser from [TI Report]  where Policyno = ? and Callid = ? and [Name_Match_Status]=?",
				String.class, policyno, callid, nameRemark);
		return u;
	}

	@Override
	public Object updatequery() {
		jdbctemplate.update(
				"update [TI Report] set TOFDoneUser=NULL where current_Status='NAME MISMATCH' and Name_Mismatch_Flag='Y'");

		jdbctemplate.update(
				"update [TI Report] set TOFDoneUser=NULL where current_Status='APPROVAL CHECKING' and approval_Flag='Y'");

		jdbctemplate.update(
				"update [TI Report] set TOFDoneUser=NULL where current_Status='DISCREPANCY' and discrepancyflag='Y'");

		jdbctemplate
				.update("update [TI Report] set TOFDoneUser=NULL where current_Status='ASSIGNEE' and assigneflag='Y'");

		jdbctemplate.update("update [TI Report] set TOFDoneUser=NULL where current_Status='MWPA' and mwpaflag='Y'");

		jdbctemplate.update(
				"update [TI Report] set TOFDoneUser=NULL where current_Status='MANAGER QUEUE' and managerqueueflag='Y'");

		return null;
	}

	@Override
	public boolean executquery() {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_TofMaster]");
	
		jdbctemplate.update("INSERT INTO [payout].[dbo].[Tbl_TofMaster] (Callid, DateAssign, SubType, CallSource, PolicyNo, AdvisorName,upl_date,upl_name,[Target application no1],[Target application no2],[Target application no3],[Amount for transfer1],[Amount for transfer2],[Amount for transfer3],[Target contract no1],[Target contract no2],[Target contract no3])\r\n"
				+ "SELECT Callid, DateAssign, SubType, CallSource, PolicyNo, AdvisorName,upl_date,upl_name,[Target application no1],[Target application no2],[Target application no3],[Amount for transfer1],[Amount for transfer2],[Amount for transfer3],[Target contract no1],[Target contract no2],[Target contract no3]\r\n"
				+ "FROM [payout].[dbo].[Ti Report Upload]  as t\r\n"
				+ "WHERE NOT EXISTS (SELECT 1 FROM [payout].[dbo].[Tbl_TofMaster] m WHERE m.Callid = t.Callid);");
		
//		jdbctemplate.update("update a set  a.CallId2=b.[call id],a.source=b.[source] from [payout].[dbo].[Tbl_TofMaster] a ,[payout].[dbo].[holdfile] b where a.PolicyNo=b.[contract no] and  (b.calltype!='Transfer of Funds' or b.calltype is null) and (b.source!='SPL_RET' or  b.source is null) and b.department!='Branch'");
		
		jdbctemplate.update("UPDATE Tbl_TofMaster\r\n"
				+ "SET TargetNoDPTFresh =\r\n"
				+ "    LTRIM(RTRIM(\r\n"
				+ "        CONCAT(\r\n"
				+ "            ISNULL([Target application no1], ''),\r\n"
				+ "            CASE WHEN [Target application no2] IS NOT NULL AND [Target application no2] <> '' \r\n"
				+ "                THEN '/' + [Target application no2] \r\n"
				+ "                ELSE '' END,\r\n"
				+ "            CASE WHEN [Target application no3] IS NOT NULL AND [Target application no3] <> '' \r\n"
				+ "                THEN '/' + [Target application no3] \r\n"
				+ "                ELSE '' END\r\n"
				+ "        )\r\n"
				+ "    ));\r\n"
				+ "");

		
		jdbctemplate.update("UPDATE Tbl_TofMaster\r\n"
				+ "SET MergeTargetPol =\r\n"
				+ "    LTRIM(RTRIM(\r\n"
				+ "        CONCAT(\r\n"
				+ "            ISNULL([Target contract no1], ''),\r\n"
				+ "            CASE WHEN [Target contract no2] IS NOT NULL AND [Target contract no2] <> '' \r\n"
				+ "                THEN '/' + [Target contract no2] \r\n"
				+ "                ELSE '' END,\r\n"
				+ "            CASE WHEN [Target contract no3] IS NOT NULL AND [Target contract no3] <> '' \r\n"
				+ "                THEN '/' + [Target contract no3] \r\n"
				+ "                ELSE '' END\r\n"
				+ "        )\r\n"
				+ "    ));\r\n"
				+ "");
		
//		jdbctemplate.update("UPDATE Tbl_TofMaster\r\n"
//				+ "SET Amt =\r\n"
//				+ "    LTRIM(RTRIM(\r\n"
//				+ "        CONCAT(\r\n"
//				+ "            CASE WHEN [Amount for transfer1] IS NOT NULL \r\n"
//				+ "                  AND [Amount for transfer1] <> '' \r\n"
//				+ "                  AND [Amount for transfer1] <> '0.0'\r\n"
//				+ "                THEN [Amount for transfer1] \r\n"
//				+ "                ELSE '' END,\r\n"
//				+ "            CASE WHEN [Amount for transfer2] IS NOT NULL \r\n"
//				+ "                  AND [Amount for transfer2] <> '' \r\n"
//				+ "                  AND [Amount for transfer2] <> '0.0'\r\n"
//				+ "                THEN \r\n"
//				+ "                    CASE WHEN [Amount for transfer1] <> '' AND [Amount for transfer1] <> '0.0'\r\n"
//				+ "                        THEN '/' + [Amount for transfer2]\r\n"
//				+ "                        ELSE [Amount for transfer2]\r\n"
//				+ "                    END\r\n"
//				+ "                ELSE '' END,\r\n"
//				+ "            CASE WHEN [Amount for transfer3] IS NOT NULL \r\n"
//				+ "                  AND [Amount for transfer3] <> '' \r\n"
//				+ "                  AND [Amount for transfer3] <> '0.0'\r\n"
//				+ "                THEN \r\n"
//				+ "                    CASE \r\n"
//				+ "                        WHEN \r\n"
//				+ "                            ([Amount for transfer1] <> '' AND [Amount for transfer1] <> '0.0')\r\n"
//				+ "                            OR\r\n"
//				+ "                            ([Amount for transfer2] <> '' AND [Amount for transfer2] <> '0.0')\r\n"
//				+ "                        THEN '/' + [Amount for transfer3]\r\n"
//				+ "                        ELSE [Amount for transfer3]\r\n"
//				+ "                    END\r\n"
//				+ "                ELSE '' END\r\n"
//				+ "        )\r\n"
//				+ "    ));\r\n"
//				+ "");
		
		

		jdbctemplate.update("UPDATE Tbl_TofMaster\r\n"
				+ "SET  \r\n"
				+ "    [Amount for transfer1] = CASE WHEN [Amount for transfer1] = '0.0' THEN NULL ELSE [Amount for transfer1] END,\r\n"
				+ "    [Amount for transfer2] = CASE WHEN [Amount for transfer2] = '0.0' THEN NULL ELSE [Amount for transfer2] END,\r\n"
				+ "    [Amount for transfer3] = CASE WHEN [Amount for transfer3] = '0.0' THEN NULL ELSE [Amount for transfer3] END\r\n"
				+ "WHERE\r\n"
				+ "    [Amount for transfer1] = '0.0'\r\n"
				+ "    OR [Amount for transfer2] = '0.0'\r\n"
				+ "    OR [Amount for transfer3] = '0.0';\r\n"
				+ "");
		
		
		
//		jdbctemplate.update("UPDATE Tbl_TofMaster\r\n"
//				+ "SET Amt = \r\n"
//				+ "    LTRIM(RTRIM(\r\n"
//				+ "        STUFF(\r\n"
//				+ "            CONCAT(\r\n"
//				+ "                CASE WHEN [Amount for transfer1] IS NOT NULL AND [Amount for transfer1] <> '0.0' AND [Amount for transfer1] <> '' \r\n"
//				+ "                     THEN '/' + [Amount for transfer1] ELSE '' END,\r\n"
//				+ "                CASE WHEN [Amount for transfer2] IS NOT NULL AND [Amount for transfer2] <> '0.0' AND [Amount for transfer2] <> '' \r\n"
//				+ "                     THEN '/' + [Amount for transfer2] ELSE '' END,\r\n"
//				+ "                CASE WHEN [Amount for transfer3] IS NOT NULL AND [Amount for transfer3] <> '0.0' AND [Amount for transfer3] <> '' \r\n"
//				+ "                     THEN '/' + [Amount for transfer3] ELSE '' END\r\n"
//				+ "            ), \r\n"
//				+ "        1, 1, '' )  \r\n"
//				+ "    ));\r\n"
//				+ "");

		
		



		
//		jdbctemplate.update("UPDATE Tbl_TofMaster\r\n"
//				+ "SET Amt =\r\n"
//				+ "    LTRIM(RTRIM(\r\n"
//				+ "        CONCAT(\r\n"
//				+ "            ISNULL([Amount for transfer1], ''),\r\n"
//				+ "            CASE WHEN [Amount for transfer2] IS NOT NULL AND [Amount for transfer2] <> '' \r\n"
//				+ "                THEN '/' + [Amount for transfer2] \r\n"
//				+ "                ELSE '' END,\r\n"
//				+ "            CASE WHEN [Amount for transfer3] IS NOT NULL AND [Amount for transfer3] <> '' \r\n"
//				+ "                THEN '/' + [Amount for transfer3] \r\n"
//				+ "                ELSE '' END\r\n"
//				+ "        )\r\n"
//				+ "    ));\r\n"
//				+ "");
		
		
	    jdbctemplate.update("update [payout].[dbo].[Tbl_TofMaster] set [Amount for transfer2]='0'  where [Target contract no2] is not null and  [Target contract no2]!='' and  [Amount for transfer2] is null");
		
		jdbctemplate.update("update [payout].[dbo].[Tbl_TofMaster] set [Amount for transfer3]='0'  where [Target contract no3] is not null and  [Target contract no3]!='' and  [Amount for transfer3] is null");
		
		jdbctemplate.update("UPDATE [payout].[dbo].[Tbl_TofMaster]\r\n"
				+ "SET Amt = \r\n"
				+ "    COALESCE(CAST([Amount for transfer1] AS VARCHAR(20)), '') \r\n"
				+ "  + CASE WHEN [Amount for transfer2] IS NOT NULL THEN '+' + CAST([Amount for transfer2] AS VARCHAR(20)) ELSE '' END\r\n"
				+ "  + CASE WHEN [Amount for transfer3] IS NOT NULL THEN '+' + CAST([Amount for transfer3] AS VARCHAR(20)) ELSE '' END");
		
		jdbctemplate.update("update a set a.SuspenseAmt=b.Sacscurbal from [payout].[dbo].[Tbl_TofMaster] a ,[payout].[dbo].[tbl_TOFLPPS] b where a.PolicyNo=b.Contract_Number");

		jdbctemplate.update("UPDATE [payout].[dbo].[Tbl_TofMaster] SET SuspenseAmt = REPLACE(SuspenseAmt, '-', '' ) WHERE SuspenseAmt LIKE '%-%'");

		jdbctemplate.update("UPDATE [payout].[dbo].[Tbl_TofMaster] SET AC='LPPS' WHERE SuspenseAmt  is not null");
	
       	jdbctemplate.update("truncate table [payout].[dbo].[Tbl_TofHold] ");
		
		
         jdbctemplate.update("insert into [payout].[dbo].[Tbl_TofHold] (CONTRACT_NO,CALL_ID,Hold_Date,Till_Date,Ageing,SOURCE,CALLTYPE,SUBTYPE,RECVDBY,CALLDESC,\r\n"
				+ "Ownership,Department,upldate,uplname) select [contract no],[call id],[hold date],[till date],Ageing,source,calltype,subtype,recvdby,calldesc,\r\n"
				+ "ownership,department,upl_date,upl_name  from [payout].[dbo].[holdfile]");
		
		jdbctemplate.update("delete from [payout].[dbo].[Tbl_TofHold] where CALLTYPE='Transfer of Funds'");
		
		jdbctemplate.update("delete from [payout].[dbo].[Tbl_TofHold] where  SOURCE='SPL_RET'");
		
		jdbctemplate.update("delete from [payout].[dbo].[Tbl_TofHold] where department='Branch'");
		
//		jdbctemplate.update("update a set a.TOF_Call_ID=b.Callid from [payout].[dbo].[Tbl_TofHold] a ,[payout].[dbo].[Ti Report Upload] b where  a.CONTRACT_NO=b.Policyno");
		
	
		
		jdbctemplate.update("update  a set a.CallId2=b.CALL_ID,a.SOURCE=b.SOURCE from [payout].[dbo].[Tbl_TofMaster] a , [payout].[dbo].[Tbl_TofHold] b where a.PolicyNo=b.CONTRACT_NO");
	
		jdbctemplate.update("update a set a.CustId=b.custid from [payout].[dbo].[Tbl_TofMaster] a,cncfile b where a.Callid=b.callid");
		
		jdbctemplate.update("update a set a.SuspenseAmt=b.suspenseamt,a.Status=b.policystatus,a.ProdCode=b.productCode from [payout].[dbo].[Tbl_TofMaster] a,[payout].[dbo].[BoTof] b where a.PolicyNo=b.contractno and (a.Subtype like '%Rein%')");
		
		jdbctemplate.update("update a set a.Status=b.policystatus,a.ProdCode=b.productCode from [payout].[dbo].[Tbl_TofMaster] a,[payout].[dbo].[BoTof] b where a.PolicyNo=b.contractno");
		
		jdbctemplate.update("");
		
		jdbctemplate.update("");
		
		jdbctemplate.update("");
		
		return false;
	}

}
