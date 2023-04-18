package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SruRepo;

@Service
public class SruRepoImpl implements SruRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchdiscripancytag() {
		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
	}

	@Override
	public boolean insertSplitPayment(SruModel assignment) {

		try {
			
			jdbctemplate.update(
					"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,reason,location1,assigneegroup,assigne,subgroup,splitpayment,flag,assignto,processdate,CurrentStatus,status) "
							+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Split','Y','shubham','18-04-2023','1Rs Authentication Pending','Process')",
					assignment.getSplitPolicyNO(), assignment.getSplitCallId(), assignment.getSplitPaymentMode(),
					assignment.getSplitAccNo(), assignment.getSplitIfscCode(), assignment.getSplitFinalAmt(),
					assignment.getSplitMicrCode(), assignment.getSplitMergeIfsc(), assignment.getSplitBankName(),
					assignment.getSplitNmCode(), assignment.getSplitBranchName(), assignment.getSplitProductCode(),
					assignment.getSplitPaymentReason(), assignment.getSplitPaymentType(), assignment.getSplitRemarks(),
					assignment.getSplitBankProof(), assignment.getSplitdiscripancytag(), assignment.getSplitlocation(),
					assignment.getSplitgroupname(), assignment.getSplitassignee(), assignment.getSplitsubgroup());

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	@Override
	public boolean insertSruData(SruModel assignment, String policyno) {

		try {

			if (assignment.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? , "
								+ "[micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ? , [reason] = ? , location1 = ? ,"
								+ " assignegroup = ? , assigne = ? , subgroup = ? ,remarks = ? , [assignto] = ? ,  [processdate] = ? ,CurrentStatus='DISCREPANCY POOL', flag = 'N' , status = ?"
								+ " where policyno = ? and callid = ?",
						assignment.getMailredate(), assignment.getSuspenseamt(), assignment.getNrenroind(),
						assignment.getPaymentmode(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getMicrcode(), assignment.getMergeifsc(), assignment.getBankname(),
						assignment.getNmcode(), assignment.getBranchname(), assignment.getAssigneeId(),
						assignment.getAssignname(), assignment.getFinalamt(), assignment.getProductcode(),
						assignment.getPaymentreason(), assignment.getPaymenttype(), assignment.getPrnno(),
						"SRU CALL ID - " + assignment.getCallid() + "", assignment.getBankproof(),
						assignment.getAdddiscr(), assignment.getLocation(), assignment.getGroupname(),
						assignment.getAssignee(), assignment.getSubgroup(), assignment.getRemarks(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getRemarkstatus(),
						assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
						assignment.getPolicyno(), assignment.getCallid());

			} else if (assignment.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? , "
								+ "[micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ? , [reason] = ? , location1 = ? ,"
								+ " assignegroup = ? , assigne = ? , subgroup = ? ,remarks = ? , [assignto] = ? ,  [processdate] = ? , CurrentStatus='DISCREPANCY POOL', flag = 'N' , status = ?"
								+ " where policyno = ? and callid = ?",
						assignment.getMailredate(), assignment.getSuspenseamt(), assignment.getNrenroind(),
						assignment.getPaymentmode(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getMicrcode(), assignment.getMergeifsc(), assignment.getBankname(),
						assignment.getNmcode(), assignment.getBranchname(), assignment.getAssigneeId(),
						assignment.getAssignname(), assignment.getFinalamt(), assignment.getProductcode(),
						assignment.getPaymentreason(), assignment.getPaymenttype(), assignment.getPrnno(),
						"SRU CALL ID - " + assignment.getCallid() + "", assignment.getBankproof(),
						assignment.getDiscripancytag(), assignment.getLocation(), assignment.getGroupname(),
						assignment.getAssignee(), assignment.getSubgroup(), assignment.getRemarks(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getRemarkstatus(),
						assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
						assignment.getPolicyno(), assignment.getCallid());

			}

			else if (assignment.getPaymentmode().equals("A")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? ,"
								+ " [micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ?, [assignto] = ? , "
								+ " [processdate] = ? ,remarks = 'Web Payment' ,onersstatus = 'One Rs Ok',CurrentStatus='OK TO PROCESS',  flag = 'D' , status = ?  where policyno = ? and callid = ?",
						assignment.getMailredate(), assignment.getSuspenseamt(), assignment.getNrenroind(),
						assignment.getPaymentmode(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getMicrcode(), assignment.getMergeifsc(), assignment.getBankname(),
						assignment.getNmcode(), assignment.getBranchname(), assignment.getAssigneeId(),
						assignment.getAssignname(), assignment.getFinalamt(), assignment.getProductcode(),
						assignment.getPaymentreason(), assignment.getPaymenttype(), assignment.getPrn(),
						"SRU CALL ID - " + assignment.getCallid() + "", assignment.getBankproof(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getRemarks(),
						assignment.getRemarkstatus(), assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
						assignment.getPolicyno(), assignment.getCallid());

			}

			else {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? ,"
								+ " [micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ?, [assignto] = ? , "
								+ " [processdate] = ? ,remarks = '1RS Authentication Pending' ,CurrentStatus='ReOne POOL',  flag = 'N' , status = ?  where policyno = ? and callid = ?",
						assignment.getMailredate(), assignment.getSuspenseamt(), assignment.getNrenroind(),
						assignment.getPaymentmode(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getMicrcode(), assignment.getMergeifsc(), assignment.getBankname(),
						assignment.getNmcode(), assignment.getBranchname(), assignment.getAssigneeId(),
						assignment.getAssignname(), assignment.getFinalamt(), assignment.getProductcode(),
						assignment.getPaymentreason(), assignment.getPaymenttype(), assignment.getPrn(),
						"SRU CALL ID - " + assignment.getCallid() + "", assignment.getBankproof(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getRemarkstatus(),
						assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
						assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update a set a.onersname=b.beneficiaryName,a.onersaccno=b.accountno,a.onersifsc=b.ifsccode,a.bankstatus=b.bankstatus,a.bankremarks=b.bankremarks FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[onersconso] b where a.policyno=b.policyno and a.bankaccno=b.accountno and a.ifsc=b.ifsccode and a.policyno=?",
						assignment.getPolicyno());

				if (assignment.getRemarks().equals("Stop Payment")) {

					jdbctemplate.update(
							"update a set a.cheq_Amt=b.Net_Amt,a.cheq_Date=b.Dispatch_Date,a.cheq_Number=b.Cheque_No FROM payout.[dbo].sru_masterfile a,[payout].[dbo].[Cheque_TOT] b where a.prn=b.PRN and a.policyno=? and a.callid=?",
							assignment.getPolicyno(), assignment.getCallid());

				}

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	@Override
	public boolean insertStopUnclaim(SruModel assignment, String policyno) {

		jdbctemplate.update(
				"Update [payout].[dbo].[sru_masterfile] set remarks='Name Checking Done' ,onersstatus = 'One Rs Ok', CurrentStatus = ? , [assignto] = ? ,  [processdate] = ? , flag = 'D' , status = ?"
						+ " where policyno = ? and callid = ?",
				assignment.getRemarks(), assignment.getRemarkby(), assignment.getRemarkdate(),
				assignment.getRemarkstatus(), assignment.getPolicyno(), assignment.getCallid());

		return false;
	}

	@Override
	public boolean insertNameChecking(SruModel assignment, String policyno) {

		try {

			if (assignment.getCheckName().equals("Name Match")) {

				if (assignment.getRemarks().equals("Unclaim Pool")) {

					jdbctemplate.update(
							"Update [payout].[dbo].[sru_masterfile] set remarks='Unclaim Payment' ,status='Process', CurrentStatus='UNCLAIM PAYMENT POOL' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' , reassignCase = NULL where [policyno] = ? and callid = ?",
							assignment.getCheckName(), assignment.getReason(), assignment.getRemarkby(),
							assignment.getRemarkdate(), assignment.getPolicyno(), assignment.getCallid());

				} else if (assignment.getRemarks().equals("Stop Payment")) {

					jdbctemplate.update(
							"Update [payout].[dbo].[sru_masterfile] set remarks='Stop Payment' ,status='Process', CurrentStatus='STOP PAYMENT POOL' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' , reassignCase = NULL where [policyno] = ? and callid = ?",
							assignment.getCheckName(), assignment.getReason(), assignment.getRemarkby(),
							assignment.getRemarkdate(), assignment.getPolicyno(), assignment.getCallid());

				} else {
					jdbctemplate.update(
							"Update [payout].[dbo].[sru_masterfile] set remarks='Assigned to SRU' ,onersstatus = 'One Rs Ok' , status='Process', CurrentStatus='OK TO PROCESS' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'D' , reassignCase = NULL where [policyno] = ? and callid = ?",
							assignment.getCheckName(), assignment.getReason(), assignment.getRemarkby(),
							assignment.getRemarkdate(), assignment.getPolicyno(), assignment.getCallid());
				}

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set remarks='Assigned to SRU' ,status='Discrepancy', CurrentStatus='DISCREPANCY POOL' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' , reassignCase = NULL where [policyno] = ? and callid = ?",
						assignment.getCheckName(), assignment.getReason(), assignment.getRemarkby(),
						assignment.getRemarkdate(), assignment.getPolicyno(), assignment.getCallid());

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	@Override
	public int sruCount(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where flag = 'Y' and CurrentStatus='DE POOL' and assignto = '"
						+ username + "'",
				Integer.class);
		return count;
	}

	@Override
	public int sruNameCheckingCount(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and assignto = '"
						+ username + "'",
				Integer.class);
		return count;
	}

	@Override
	public List<SruModel> SruCaseList(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,applicationno,remarks from [payout].[dbo].[sru_masterfile] where flag = 'Y' and CurrentStatus='DE POOL' and assignto = '"
						+ username + "'",
				new srucaseRowMapper());
		return l;
	}

	private static class srucaseRowMapper implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel assignment = new SruModel();
			assignment.setSrno(rs.getString("srno"));
			assignment.setCallid(rs.getString("callid"));
			assignment.setPolicyno(rs.getString("policyno"));
			assignment.setId(rs.getString("ID"));
			assignment.setApplicationno(rs.getString("applicationno"));
			assignment.setRemarks(rs.getString("remarks"));

			return assignment;
		}
	}

	@Override
	public List<SruModel> SruNameChecking(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,callid,policyno,CurrentStatus,splitpayment from [payout].[dbo].[sru_masterfile] where flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and assignto = '"
						+ username + "'",
				new Srunamechecking());
		return l;
	}

	private static class Srunamechecking implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel assignment = new SruModel();
			assignment.setSrno(rs.getString("srno"));
			assignment.setCallid(rs.getString("callid"));
			assignment.setPolicyno(rs.getString("policyno"));
			assignment.setCurrentStatus(rs.getString("CurrentStatus"));
			assignment.setSplitPayment(rs.getString("splitpayment"));
			return assignment;
		}
	}

	@Override
	public List<SruModel> fetchSruPolicy(String policyNo, HttpSession s, String callId, String Id) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select callid,policyno,mailrecdate,assignedby,clientid,clientname,applicationno,notesbyassignor,subtype,policystatus,suspenseamount,remarks,reason,bankaccno,ifsc,micrcode,mergeifsc,bankname,nmcode,branchname,finalamt,productcode,paymentreason,paymentype,prn,Hold_callId,Hold_contractNo,Hold_Source,Hold_Subtype,Hold_ownership,Hold_Department from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and ID = ? and assignto = '"
						+ username + "'",
				new ToDoListintenalRowMapper1(), policyNo, callId, Id);
		return l;
	}

	private static class ToDoListintenalRowMapper1 implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel assignment = new SruModel();
			assignment.setCallid(rs.getString("callid"));
			assignment.setPolicyno(rs.getString("policyno"));
			assignment.setMailredate(rs.getString("mailrecdate"));
			assignment.setAssignby(rs.getString("assignedby"));
			assignment.setClientid(rs.getString("clientid"));
			assignment.setCustname(rs.getString("clientname"));
			assignment.setApplicationno(rs.getString("applicationno"));
			assignment.setNotesbyassignor(rs.getString("notesbyassignor"));
			assignment.setSubtype(rs.getString("subtype"));
			assignment.setPolicystatus(rs.getString("policystatus"));
			assignment.setSuspenseamt(rs.getString("suspenseamount"));
			assignment.setRemark(rs.getString("remarks"));
			assignment.setReason(rs.getString("reason"));
			assignment.setAccountnumber(rs.getString("bankaccno"));
			assignment.setIfsccode(rs.getString("ifsc"));
			assignment.setMicrcode(rs.getString("micrcode"));
			assignment.setMergeifsc(rs.getString("mergeifsc"));
			assignment.setBankname(rs.getString("bankname"));
			assignment.setNmcode(rs.getString("nmcode"));
			assignment.setBranchname(rs.getString("branchname"));
			assignment.setFinalamt(rs.getString("finalamt"));
			assignment.setProductcode(rs.getString("productcode"));
			assignment.setPaymentreason(rs.getString("paymentreason"));
			assignment.setPaymenttype(rs.getString("paymentype"));
			assignment.setPrn(rs.getString("prn"));
			assignment.setHoldCallId(rs.getString("Hold_callId"));
			assignment.setHoldPolicyNo(rs.getString("Hold_contractNo"));
			assignment.setHoldSource(rs.getString("Hold_Source"));
			assignment.setHoldSubtype(rs.getString("Hold_Subtype"));
			assignment.setHoldOwnerShip(rs.getString("Hold_ownership"));
			assignment.setHoldDepartment(rs.getString("Hold_Department"));

			return assignment;
		}
	}

	@Override
	public List<SruModel> fetchNameChecking(String policyNo, HttpSession s, String callId, String split) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		if ("Split".equals(split)) {

			List<SruModel> l = jdbctemplate.query(
					"select callid,policyno,onersifsc,onersaccno,onersname,bankstatus,bankremarks,clientname,remarks from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and splitpayment = 'Split' and assignto = '"
							+ username + "'",
					new fetchnamecheckingpolicy(), policyNo, callId);
			return l;

		} else {

			List<SruModel> l = jdbctemplate.query(
					"select callid,policyno,onersifsc,onersaccno,onersname,bankstatus,bankremarks,clientname,remarks from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and splitpayment is NULL and assignto = '"
							+ username + "'",
					new fetchnamecheckingpolicy(), policyNo, callId);
			return l;

		}

	}

	private static class fetchnamecheckingpolicy implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel assignment = new SruModel();
			assignment.setCallid(rs.getString("callid"));
			assignment.setPolicyno(rs.getString("policyno"));
			assignment.setOnersifsc(rs.getString("onersifsc"));
			assignment.setOnersaccno(rs.getString("onersaccno"));
			assignment.setOnersname(rs.getString("onersname"));
			assignment.setBankStatus(rs.getString("bankstatus"));
			assignment.setBankRemarks(rs.getString("bankremarks"));
			assignment.setCustname(rs.getString("clientname"));
			assignment.setRemarks(rs.getString("remarks"));

			return assignment;
		}
	}

	@Override
	public List<SruModel> searchSruCase(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'Y' and CurrentStatus='DE POOL' and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachRowMapper());
		return l;
	}

	private static class serachRowMapper implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel assignment = new SruModel();
			assignment.setSrno(rs.getString("srno"));
			assignment.setPolicyno(rs.getString("policyno"));
			assignment.setCallid(rs.getString("callid"));
			assignment.setId(rs.getString("ID"));
			return assignment;
		}
	}

	@Override
	public List<SruModel> searchNameChecking(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid from [payout].[dbo].[sru_masterfile] where flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachnamechecking());
		return l;
	}

	private static class serachnamechecking implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel assignment = new SruModel();
			assignment.setSrno(rs.getString("srno"));
			assignment.setPolicyno(rs.getString("policyno"));
			assignment.setCallid(rs.getString("callid"));
			return assignment;
		}
	}

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {

		UserModel loginuser1 = (UserModel) s.getAttribute("user");
		String username = loginuser1.getEmpid();

		List<UserModel> l = jdbctemplate.query("select [emp id] FROM [payout].[dbo].[tbl_user] where [emp id] != '"
				+ username + "' and processName = 'SRU' ", new showlistofvalidationuser());
		return l;
	}

	private static class showlistofvalidationuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;

		}
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {

		UserModel loginuser1 = (UserModel) s.getAttribute("user");
		String username = loginuser1.getEmpid();

		List<UserModel> l = jdbctemplate.query(
				"select [emp id] FROM [payout].[dbo].[tbl_user] where [emp id] = '" + username + "' ",
				new showlistofloginuser());
		return l;
	}

	private static class showlistofloginuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;
		}
	}

	@Override
	public boolean allocationsrucase(String employee, String allocationemployee, int noofcase) {
		try {

			jdbctemplate.update(
					"update [payout].[dbo].[sru_masterfile] set [assignto] = ? where [callid] in (select top(?) [callid] from [payout].[dbo].[sru_masterfile] where [assignto] = ?)",
					allocationemployee, noofcase, employee);
			return true;

		} catch (Exception e) {

			e.printStackTrace();

		}
		return false;
	}

	@Override
	public int stopPayemntCount(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='STOP PAYMENT POOL' and assignto = '"
						+ username + "'",
				Integer.class);
		return count;
	}

	@Override
	public List<SruModel> stopPaymentList(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='STOP PAYMENT POOL' and assignto = '"
						+ username + "'",
				new srucaseRowMapper());
		return l;
	}

	@Override
	public int unclaimCount(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='UNCLAIM PAYMENT POOL' and assignto = '"
						+ username + "'",
				Integer.class);
		return count;
	}

	@Override
	public List<SruModel> unclaimList(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='UNCLAIM PAYMENT POOL' and assignto = '"
						+ username + "'",
				new srucaseRowMapper());
		return l;
	}

	@Override
	public int discrepancyCount(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='DISCREPANCY POOL' and assignto = '"
						+ username + "'",
				Integer.class);
		return count;
	}

	@Override
	public List<SruModel> discrepancyList(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='DISCREPANCY POOL' and assignto = '"
						+ username + "'",
				new srucaseRowMapper());
		return l;
	}

	@Override
	public List<SruModel> searchDiscrepancy(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='DISCREPANCY POOL' and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachRowMapper());
		return l;
	}

	@Override
	public List<SruModel> searchStopPayment(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='STOP PAYMENT POOL' and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachRowMapper());
		return l;
	}

	@Override
	public List<SruModel> searchUnclaim(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='UNCLAIM PAYMENT POOL' and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachRowMapper());
		return l;
	}

}
