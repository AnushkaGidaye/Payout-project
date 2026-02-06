package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.FreelookModel;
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
//				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where processName is not null",
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag_SRU]", String.class);
	}

	@Override
	public List<String> paymentmode() {
		return jdbctemplate.queryForList("select paymentreason from paymentreason_SRU", String.class);
	}

	@Override
	public String insertSplitPayment(SruModel assignment, HttpSession s) {

		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

			int count = jdbctemplate.queryForObject("select count(*) from sru_masterfile where policyno=? and callid=?",
					Integer.class, assignment.getSplitPolicyNO(), assignment.getSplitCallId());

			if (count >= 2) {

				return "AlreadyInserted";

			} else {

				if (assignment.getSplitPaymentMode().equals("A")) {

					jdbctemplate.update(
							"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
									+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Web Payment','OK TO PROCESS','D','Process','"
									+ username + "','" + today + "','webPayment')",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId(),
							assignment.getSplitPaymentMode(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),
							assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(),
							assignment.getSplitMergeIfsc(), assignment.getSplitBankName(), assignment.getSplitNmCode(),
							assignment.getSplitBranchName(), assignment.getSplitProductCode(),
							assignment.getSplitPaymentReason(), assignment.getSplitPaymentType(),
							assignment.getSplitRemarks(), assignment.getSplitBankProof());

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId());

				} else if (assignment.getSplitadddiscr() != "") {

					jdbctemplate.update(
							"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,reason,location1,assigneegroup,assigne,subgroup,splitpayment,flag,assignto,processdate,CurrentStatus,status,onersstatus) "
									+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Split','N','" + username
									+ "','" + today + "','DISCREPANCY POOL','Process','Re1 Pending')",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId(),
							assignment.getSplitPaymentMode(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),
							assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(),
							assignment.getSplitMergeIfsc(), assignment.getSplitBankName(), assignment.getSplitNmCode(),
							assignment.getSplitBranchName(), assignment.getSplitProductCode(),
							assignment.getSplitPaymentReason(), assignment.getSplitPaymentType(),
							assignment.getSplitRemarks(), assignment.getSplitBankProof(), assignment.getSplitadddiscr(),
							assignment.getSplitlocation(), assignment.getSplitgroupname(),
							assignment.getSplitassignee(), assignment.getSplitsubgroup());

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ? and ID = ?",
							assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

				}

				else if (assignment.getSplitdiscripancytag() != "") {

					jdbctemplate.update(
							"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,reason,location1,assigneegroup,assigne,subgroup,splitpayment,flag,assignto,processdate,CurrentStatus,status,onersstatus) "
									+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Split','N','" + username
									+ "','" + today + "','DISCREPANCY POOL','Process','Re1 Pending')",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId(),
							assignment.getSplitPaymentMode(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),
							assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(),
							assignment.getSplitMergeIfsc(), assignment.getSplitBankName(), assignment.getSplitNmCode(),
							assignment.getSplitBranchName(), assignment.getSplitProductCode(),
							assignment.getSplitPaymentReason(), assignment.getSplitPaymentType(),
							assignment.getSplitRemarks(), assignment.getSplitBankProof(),
							assignment.getSplitdiscripancytag(), assignment.getSplitlocation(),
							assignment.getSplitgroupname(), assignment.getSplitassignee(),
							assignment.getSplitsubgroup());

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId());

				}

				else if (assignment.getSplitRemarks().equals("splitotherRemarks")) {

					jdbctemplate.update(
							"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,reason,location1,assigneegroup,assigne,subgroup,splitpayment,flag,assignto,processdate,CurrentStatus,status,onersstatus) "
									+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Split','N','" + username
									+ "','" + today + "','ReOne POOL','Process','Re1 Pending')",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId(),
							assignment.getSplitPaymentMode(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),
							assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(),
							assignment.getSplitMergeIfsc(), assignment.getSplitBankName(), assignment.getSplitNmCode(),
							assignment.getSplitBranchName(), assignment.getSplitProductCode(),
							assignment.getSplitPaymentReason(), assignment.getSplitPaymentType(),
							assignment.getSplitotherRemarks(), assignment.getSplitBankProof(),
							assignment.getSplitdiscripancytag(), assignment.getSplitlocation(),
							assignment.getSplitgroupname(), assignment.getSplitassignee(),
							assignment.getSplitsubgroup());

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId());

				}

				else {

					jdbctemplate.update(
							"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,prn,transactio_No,splitpayment,flag,assignto,processdate,CurrentStatus,status,onersstatus) "
									+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Split','N','" + username + "','"
									+ today + "','ReOne POOL','Process','Re1 Pending')",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId(),
							assignment.getSplitPaymentMode(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),
							assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(),
							assignment.getSplitMergeIfsc(), assignment.getSplitBankName(), assignment.getSplitNmCode(),
							assignment.getSplitBranchName(), assignment.getSplitProductCode(),
							assignment.getSplitPaymentReason(), assignment.getSplitPaymentType(),
							assignment.getSplitRemarks(), assignment.getSplitBankProof(), assignment.getSplitPrnNO(),
							assignment.getSplitTransactionNo());

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
							assignment.getSplitPolicyNO(), assignment.getSplitCallId());

					jdbctemplate.update(
							"update a set a.onersname=b.beneficiaryName,a.onersaccno=b.accountno,a.onersifsc=b.ifsccode,a.bankstatus=b.bankstatus,a.bankremarks=b.bankremarks FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[onersconso] b where b.policyno=? and b.accountno=? and b.ifsccode=? and a.policyno=?",
							assignment.getSplitPolicyNO(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),
							assignment.getSplitPolicyNO());

					if (assignment.getSplitRemarks().equals("Stop Payment")) {

						jdbctemplate.update(
								"update a set a.cheq_Amt=b.Net_Amt,a.cheq_Date=b.Dispatch_Date,a.cheq_Number=b.Cheque_No FROM payout.[dbo].sru_masterfile a,[payout].[dbo].[Cheque_TOT] b where b.PRN=? and a.policyno=? and a.callid=? and a.prn is not null",
								assignment.getSplitPrnNO(), assignment.getSplitPolicyNO(), assignment.getSplitCallId());

					} else if (assignment.getSplitRemarks().equals("Unclaim")) {

						jdbctemplate.update(
								"update [payout].[dbo].[sru_masterfile] set transactio_No = ? where policyno = ? and callid = ? and transactio_No is not null",
								assignment.getSplitTransactionNo(), assignment.getSplitPolicyNO(),
								assignment.getSplitCallId());

					}

				}

				return "AddedRecord";

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;
	}

	@Override
	public boolean insertSruData(SruModel assignment, String policyno) {

		try {

			if (!assignment.getAdddiscr().isEmpty()) {
				// Update the sru_masterfile with discrepancy details
				jdbctemplate.update("UPDATE [payout].[dbo].[sru_masterfile] SET "
						+ "[mailrecdate] = ?, [policystatus] = ?, suspenseamount = ?, [nro_nre] = ?, "
						+ "[paymentmode] = ?, [bankaccno] = ?, [ifsc] = ?,[ChequeType] = ?,  [micrcode] = ?, [mergeifsc] = ?, "
						+ "[bankname] = ?, [nmcode] = ?, [branchname] = ?, [assigneid] = ?, [assignename] = ?, "
						+ "[finalamt] = ?, [productcode] = ?, [paymentreason] = ?, [paymentype] = ?, [prn] = ?, "
						+ "[instructions] = ?, [bankproof] = ?, [reason] = ?, location1 = ?, assignegroup = ?, "
						+ "assigne = ?, subgroup = ?, remarks = ?, [assignto] = ?, [processdate] = ?, CurrentStatus = ?, "
						+ "flag = ?, status = ?, clientid = ?, clientname = ? "
						+ "WHERE policyno = ? AND callid = ? AND ID = ?", assignment.getMailredate(),
						assignment.getPolicystatus(), assignment.getSuspenseamt(), assignment.getNrenroind(),
						assignment.getPaymentmode(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getChequeType(),  assignment.getMicrcode(), assignment.getMergeifsc(), assignment.getBankname(),
						assignment.getNmcode(), assignment.getBranchname(), assignment.getAssigneeId(),
						assignment.getAssignname(), assignment.getFinalamt(), assignment.getProductcode(),
						assignment.getPaymentreason(), assignment.getPaymenttype(), assignment.getPrnno(),
						"SRU CALL ID - " + assignment.getCallid(), assignment.getBankproof(), assignment.getAdddiscr(),
						assignment.getLocation(), assignment.getGroupname(), assignment.getAssignee(),
						assignment.getSubgroup(), assignment.getRemarks(), assignment.getRemarkby(),
						assignment.getRemarkdate(), "DISCREPANCY POOL", "N", assignment.getRemarkstatus(),
						assignment.getClientid(), assignment.getCustname(), assignment.getPolicyno(),
						assignment.getCallid(), assignment.getId());

				jdbctemplate.update("UPDATE [payout].[dbo].[sru_masterfile] SET "
						+ "[mailrecdate] = ?, [policystatus] = ?, [assigneid] = ?, [assignename] = ?,[instructions] = ?, location1 = ?, assignegroup = ?, "
						+ "assigne = ?, subtype = ?, clientid = ?, clientname = ?, applicationno=?,  assignedby=? WHERE policyno = ? AND callid = ? AND splitpayment is not null",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getAssigneeId(),
						assignment.getAssignname(), "SRU CALL ID - " + assignment.getCallid(), assignment.getLocation(),
						assignment.getGroupname(), assignment.getAssignee(), assignment.getSubtype(),
						assignment.getClientid(), assignment.getCustname(), assignment.getApplicationno(),
						assignment.getAssignby(), assignment.getPolicyno(), assignment.getCallid());

				// Update sastype and sascode
				jdbctemplate.update(
						"UPDATE [payout].[dbo].[sru_masterfile] SET " + "sastype = SUBSTRING(paymentype, 3, 6), "
								+ "sascode = SUBSTRING(paymentype, 1, 2) "
								+ "WHERE policyno = ? AND callid = ? AND ID = ?",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

			} else if (assignment.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ?, [policystatus] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? ,[ChequeType]= ?, "
								+ "[micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ? , [reason] = ? , location1 = ? ,"
								+ " assignegroup = ? , assigne = ? , subgroup = ? ,remarks = ? , [assignto] = ? ,  [processdate] = ? , CurrentStatus= ?, flag = ? , status = ?, clientid = ?, clientname = ?"
								+ " where policyno = ? and callid = ? and ID = ?",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getSuspenseamt(),
						assignment.getNrenroind(), assignment.getPaymentmode(), assignment.getAccountnumber(),
						assignment.getIfsccode(),assignment.getChequeType(),  assignment.getMicrcode(), assignment.getMergeifsc(),
						assignment.getBankname(), assignment.getNmcode(), assignment.getBranchname(),
						assignment.getAssigneeId(), assignment.getAssignname(), assignment.getFinalamt(),
						assignment.getProductcode(), assignment.getPaymentreason(), assignment.getPaymenttype(),
						assignment.getPrnno(), "SRU CALL ID - " + assignment.getCallid() + "",
						assignment.getBankproof(), assignment.getDiscripancytag(), assignment.getLocation(),
						assignment.getGroupname(), assignment.getAssignee(), assignment.getSubgroup(),
						assignment.getRemarks(), assignment.getRemarkby(), assignment.getRemarkdate(),
						"DISCREPANCY POOL", "N", assignment.getRemarkstatus(), assignment.getClientid(),
						assignment.getCustname(), assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

				jdbctemplate.update("UPDATE [payout].[dbo].[sru_masterfile] SET "
						+ "[mailrecdate] = ?, [policystatus] = ?, [assigneid] = ?, [assignename] = ?,[instructions] = ?, location1 = ?, assignegroup = ?, "
						+ "assigne = ?, subtype = ?, clientid = ?, clientname = ?, applicationno=?,  assignedby=? WHERE policyno = ? AND callid = ? AND splitpayment is not null",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getAssigneeId(),
						assignment.getAssignname(), "SRU CALL ID - " + assignment.getCallid(), assignment.getLocation(),
						assignment.getGroupname(), assignment.getAssignee(), assignment.getSubtype(),
						assignment.getClientid(), assignment.getCustname(), assignment.getApplicationno(),
						assignment.getAssignby(), assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ? and ID = ?",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

			}

			else if (assignment.getPaymentmode().equals("A")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ?, [policystatus] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? ,[ChequeType] = ?,"
								+ " [micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ?, [assignto] = ? , "
								+ " [processdate] = ? ,remarks = ? ,onersstatus = 'Web Payment',CurrentStatus='OK TO PROCESS',  flag = 'D' , status = ?, clientid = ?, clientname = ?  where policyno = ? and callid = ? and ID = ?",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getSuspenseamt(),
						assignment.getNrenroind(), assignment.getPaymentmode(), assignment.getAccountnumber(),
						assignment.getIfsccode(),assignment.getChequeType(),assignment.getMicrcode(), assignment.getMergeifsc(),
						assignment.getBankname(), assignment.getNmcode(), assignment.getBranchname(),
						assignment.getAssigneeId(), assignment.getAssignname(), assignment.getFinalamt(),
						assignment.getProductcode(), assignment.getPaymentreason(), assignment.getPaymenttype(),
						assignment.getPrnno(), "SRU CALL ID - " + assignment.getCallid() + "",
						assignment.getBankproof(), assignment.getRemarkby(), assignment.getRemarkdate(),
						assignment.getRemarks(), assignment.getRemarkstatus(), assignment.getClientid(),
						assignment.getCustname(), assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

				jdbctemplate.update("UPDATE [payout].[dbo].[sru_masterfile] SET "
						+ "[mailrecdate] = ?, [policystatus] = ?, [assigneid] = ?, [assignename] = ?,[instructions] = ?, location1 = ?, assignegroup = ?, "
						+ "assigne = ?, subtype = ?, clientid = ?, clientname = ?, applicationno=?,  assignedby=? WHERE policyno = ? AND callid = ? AND splitpayment is not null",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getAssigneeId(),
						assignment.getAssignname(), "SRU CALL ID - " + assignment.getCallid(), assignment.getLocation(),
						assignment.getGroupname(), assignment.getAssignee(), assignment.getSubtype(),
						assignment.getClientid(), assignment.getCustname(), assignment.getApplicationno(),
						assignment.getAssignby(), assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ? and ID = ?",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

			}

			else if (assignment.getRemarks().equals("otherRemarks")) {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ? , [policystatus] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? ,[ChequeType] = ?,"
								+ " [micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ?, [assignto] = ? , "
								+ " [processdate] = ? ,remarks = ? ,CurrentStatus='ReOne Pending', onersstatus = 'Re1 Pending' , flag = 'N' , status = ?,clientid = ?, clientname = ?   where policyno = ? and callid = ? and ID = ?",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getSuspenseamt(),
						assignment.getNrenroind(), assignment.getPaymentmode(), assignment.getAccountnumber(),
						assignment.getIfsccode(),assignment.getChequeType(), assignment.getMicrcode(), assignment.getMergeifsc(),
						assignment.getBankname(), assignment.getNmcode(), assignment.getBranchname(),
						assignment.getAssigneeId(), assignment.getAssignname(), assignment.getFinalamt(),
						assignment.getProductcode(), assignment.getPaymentreason(), assignment.getPaymenttype(),
						assignment.getPrnno(), "SRU CALL ID - " + assignment.getCallid() + "",
						assignment.getBankproof(), assignment.getRemarkby(), assignment.getRemarkdate(),
						assignment.getOtherRemarks(), assignment.getRemarkstatus(), assignment.getClientid(),
						assignment.getCustname(), assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

				jdbctemplate.update("UPDATE [payout].[dbo].[sru_masterfile] SET "
						+ "[mailrecdate] = ?, [policystatus] = ?, [assigneid] = ?, [assignename] = ?,[instructions] = ?, location1 = ?, assignegroup = ?, "
						+ "assigne = ?, subtype = ?, clientid = ?, clientname = ?, applicationno=?,  assignedby=? WHERE policyno = ? AND callid = ? AND splitpayment is not null",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getAssigneeId(),
						assignment.getAssignname(), "SRU CALL ID - " + assignment.getCallid(), assignment.getLocation(),
						assignment.getGroupname(), assignment.getAssignee(), assignment.getSubtype(),
						assignment.getClientid(), assignment.getCustname(), assignment.getApplicationno(),
						assignment.getAssignby(), assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ? and ID = ?",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

			}

			else {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set [mailrecdate] = ? , [policystatus] = ? , suspenseamount = ? , [nro_nre] = ? , [paymentmode] = ? , [bankaccno] = ? , [ifsc] = ? ,[ChequeType] = ?,"
								+ " [micrcode] = ? , [mergeifsc] = ? , [bankname] = ? , [nmcode] = ? , [branchname] = ?  , [assigneid] = ? , [assignename] = ?   ,[finalamt] = ? , "
								+ " [productcode] = ? , [paymentreason] = ? , [paymentype] = ? ,  [prn] = ? ,  [instructions] = ? ,  [bankproof] = ?, [assignto] = ? , "
								+ " [processdate] = ? ,remarks = ? ,CurrentStatus='ReOne Pending',onersstatus = 'Re1 Pending' ,  flag = 'N' , status = ?,clientid = ?, clientname = ?  where policyno = ? and callid = ? ",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getSuspenseamt(),
						assignment.getNrenroind(), assignment.getPaymentmode(), assignment.getAccountnumber(),
						assignment.getIfsccode(),assignment.getChequeType(),assignment.getMergeifsc(), assignment.getMicrcode(), 
						assignment.getBankname(), assignment.getNmcode(), assignment.getBranchname(),
						assignment.getAssigneeId(), assignment.getAssignname(), assignment.getFinalamt(),
						assignment.getProductcode(), assignment.getPaymentreason(), assignment.getPaymenttype(),
						assignment.getPrnno(), "SRU CALL ID - " + assignment.getCallid() + "",
						assignment.getBankproof(), assignment.getRemarkby(), assignment.getRemarkdate(),
						assignment.getRemarks(), assignment.getRemarkstatus(), assignment.getClientid(),
						assignment.getCustname(), assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update("UPDATE [payout].[dbo].[sru_masterfile] SET "
						+ "[mailrecdate] = ?, [policystatus] = ?, [assigneid] = ?, [assignename] = ?,[instructions] = ?, location1 = ?, assignegroup = ?, "
						+ "assigne = ?, subtype = ?, clientid = ?, clientname = ?, applicationno=?,  assignedby=? WHERE policyno = ? AND callid = ? AND splitpayment is not null",
						assignment.getMailredate(), assignment.getPolicystatus(), assignment.getAssigneeId(),
						assignment.getAssignname(), "SRU CALL ID - " + assignment.getCallid(), assignment.getLocation(),
						assignment.getGroupname(), assignment.getAssignee(), assignment.getSubtype(),
						assignment.getClientid(), assignment.getCustname(), assignment.getApplicationno(),
						assignment.getAssignby(), assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
						assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update a set a.onersname=b.beneficiaryName,a.onersaccno=b.accountno,a.onersifsc=b.ifsccode,a.bankstatus=b.bankstatus,a.bankremarks=b.bankremarks FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[onersconso] b where b.policyno=? and b.accountno=? and b.ifsccode=? and a.policyno=? ",
						assignment.getPolicyno(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getPolicyno());

				if (assignment.getRemarks().equals("Stop Payment")) {

					jdbctemplate.update(
							"update a set a.cheq_Amt=b.Net_Amt,a.cheq_Date=b.Dispatch_Date,a.cheq_Number=b.Cheque_No FROM payout.[dbo].sru_masterfile a,[payout].[dbo].[Cheque_TOT] b where b.PRN=? and a.policyno=? and a.callid=? ",
							assignment.getPrnno(), assignment.getPolicyno(), assignment.getCallid());

				} else if (assignment.getRemarks().equals("Unclaim")) {

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set transactio_No = ? where policyno = ? and callid = ? ",
							assignment.getTransactionno(), assignment.getPolicyno(), assignment.getCallid());

				}

			}	

		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	@Override
	public boolean insertSruDataSplit(SruModel assignment, String policyno, String callId, HttpSession s) {

		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);
			
			if (assignment.getSplitadddiscr() != null && !assignment.getSplitadddiscr().equals("")) {
				// Update the sru_masterfile with discrepancy details
				jdbctemplate.update(
						"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,[nro_nre],paymentmode,bankaccno,ifsc,ChequeType,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
								+ "paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
								+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Web Payment','DISCREPANCY POOL','D','Process','"
								+ username + "','" + today + "','webPayment')",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getNrenroind(),
						assignment.getSplitPaymentMode(), assignment.getSplitAccNo(), assignment.getSplitIfscCode(),assignment.getChequeType(),
						assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(), assignment.getSplitMergeIfsc(),
						assignment.getSplitBankName(), assignment.getSplitNmCode(), assignment.getSplitBranchName(),
						assignment.getSplitProductCode(), assignment.getSplitPaymentReason(),
						assignment.getSplitPaymentType(), assignment.getSplitRemarks(), assignment.getSplitBankProof());

				String count = jdbctemplate.queryForObject(
						"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
						String.class, assignment.getPolicyno(), assignment.getCallid(), assignment.getAccountnumber());

//				jdbctemplate.update("update sru_masterfile set upl_date = processdate where processdate is not null");
				jdbctemplate.update(
					    "update sru_masterfile set upl_date = processdate where policyno = ? and callid = ? and ID = ?",
					    assignment.getPolicyno(),
					    assignment.getCallid(),
					    assignment.getId()
					);

			} else if (assignment.getSplitdiscripancytag() != null && !assignment.getSplitdiscripancytag().equals("")) {

				jdbctemplate.update(
						"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,[nro_nre],paymentmode,bankaccno,ifsc,ChequeType,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
								+ "paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
								+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Web Payment','DISCREPANCY POOL','D','Process','"
								+ username + "','" + today + "','webPayment')",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getNrenroind(),
						assignment.getSplitPaymentMode(), assignment.getAccountnumber(), assignment.getSplitIfscCode(),assignment.getChequeType(),
						assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(), assignment.getSplitMergeIfsc(),
						assignment.getSplitBankName(), assignment.getSplitNmCode(), assignment.getSplitBranchName(),
						assignment.getSplitProductCode(), assignment.getSplitPaymentReason(),
						assignment.getSplitPaymentType(), assignment.getSplitRemarks(), assignment.getSplitBankProof());

				String count = jdbctemplate.queryForObject(
						"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
						String.class, assignment.getPolicyno(), assignment.getCallid(), assignment.getAccountnumber());

//				jdbctemplate.update("update sru_masterfile set upl_date = processdate where processdate is not null");
				jdbctemplate.update(
					    "update sru_masterfile set upl_date = processdate where policyno = ? and callid = ? and ID = ?",
					    assignment.getPolicyno(),
					    assignment.getCallid(),
					    assignment.getId()
					);

			}

			else if (assignment.getSplitPaymentMode().equals("A")) {

				jdbctemplate.update(
						"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,[nro_nre],paymentmode,bankaccno,ifsc,ChequeType,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
								+ "paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
								+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Web Payment','OK TO PROCESS','D','Process','"
								+ username + "','" + today + "','webPayment')",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getNrenroind(),
						assignment.getSplitPaymentMode(), assignment.getAccountnumber(), assignment.getSplitIfscCode(),assignment.getChequeType(),
						assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(), assignment.getSplitMergeIfsc(),
						assignment.getSplitBankName(), assignment.getSplitNmCode(), assignment.getSplitBranchName(),
						assignment.getSplitProductCode(), assignment.getSplitPaymentReason(),
						assignment.getSplitPaymentType(), assignment.getSplitRemarks(), assignment.getSplitBankProof());

				String count = jdbctemplate.queryForObject(
						"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
						String.class, assignment.getPolicyno(), assignment.getCallid(), assignment.getAccountnumber());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ? and ID = ?",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

//				jdbctemplate.update("update sru_masterfile set upl_date = processdate where processdate is not null");
				
				jdbctemplate.update(
					    "update sru_masterfile set upl_date = processdate where policyno = ? and callid = ? and ID = ?",
					    assignment.getPolicyno(),
					    assignment.getCallid(),
					    assignment.getId()
					);

			}

			else if (assignment.getSplitRemarks().equals("splitotherRemarks")) {

				jdbctemplate.update(
						"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,[nro_nre],paymentmode,bankaccno,ifsc,ChequeType,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
								+ "paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
								+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Re1 Pending','ReOne POOL','N','Process','"
								+ username + "','" + today + "','Re1 Pending')",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getNrenroind(),
						assignment.getSplitPaymentMode(), assignment.getAccountnumber(), assignment.getSplitIfscCode(),assignment.getChequeType(),
						assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(), assignment.getSplitMergeIfsc(),
						assignment.getSplitBankName(), assignment.getSplitNmCode(), assignment.getSplitBranchName(),
						assignment.getSplitProductCode(), assignment.getSplitPaymentReason(),
						assignment.getSplitPaymentType(), assignment.getSplitRemarks(), assignment.getSplitBankProof());

				String count = jdbctemplate.queryForObject(
						"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
						String.class, assignment.getPolicyno(), assignment.getCallid(), assignment.getAccountnumber());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ? and ID = ?",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getId());

//				jdbctemplate.update("update sru_masterfile set upl_date = processdate where processdate is not null");
				
				jdbctemplate.update(
					    "update sru_masterfile set upl_date = processdate where policyno = ? and callid = ? and ID = ?",
					    assignment.getPolicyno(),
					    assignment.getCallid(),
					    assignment.getId()
					);

			}

			else {

				jdbctemplate.update(
						"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,[nro_nre],paymentmode,bankaccno,ifsc,ChequeType,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
								+ "paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
								+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Re1 Pending','ReOne POOL','N','Process','"
								+ username + "','" + today + "','Re1 Pending')",
						assignment.getPolicyno(), assignment.getCallid(), assignment.getNrenroind(),
						assignment.getSplitPaymentMode(), assignment.getAccountnumber(), assignment.getSplitIfscCode(),assignment.getChequeType(),
						assignment.getSplitFinalAmt(), assignment.getSplitMicrCode(), assignment.getSplitMergeIfsc(),
						assignment.getSplitBankName(), assignment.getSplitNmCode(), assignment.getSplitBranchName(),
						assignment.getSplitProductCode(), assignment.getSplitPaymentReason(),
						assignment.getSplitPaymentType(), assignment.getSplitRemarks(), assignment.getSplitBankProof());

				String count = jdbctemplate.queryForObject(
						"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
						String.class, assignment.getPolicyno(), assignment.getCallid(), assignment.getAccountnumber());

				jdbctemplate.update(
						"update [payout].[dbo].[sru_masterfile] set sastype = (SUBSTRING (paymentype, 3, 6)) , sascode = (SUBSTRING (paymentype, 1, 2)) where policyno = ? and callid = ?",
						assignment.getPolicyno(), assignment.getCallid());

				jdbctemplate.update(
						"update a set a.onersname=b.beneficiaryName,a.onersaccno=b.accountno,a.onersifsc=b.ifsccode,a.bankstatus=b.bankstatus,a.bankremarks=b.bankremarks FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[onersconso] b where b.policyno=? and b.accountno=? and b.ifsccode=? and a.policyno=? ",
						assignment.getPolicyno(), assignment.getAccountnumber(), assignment.getIfsccode(),
						assignment.getPolicyno());

				if (assignment.getSplitRemarks().equals("Stop Payment")) {

					jdbctemplate.update(
							"update a set a.cheq_Amt=b.Net_Amt,a.cheq_Date=b.Dispatch_Date,a.cheq_Number=b.Cheque_No FROM payout.[dbo].sru_masterfile a,[payout].[dbo].[Cheque_TOT] b where b.PRN=? and a.policyno=? and a.callid=? ",
							assignment.getPrnno(), assignment.getPolicyno(), assignment.getCallid());

				} else if (assignment.getSplitRemarks().equals("Unclaim")) {

					jdbctemplate.update(
							"update [payout].[dbo].[sru_masterfile] set transactio_No = ? where policyno = ? and callid = ? ",
							assignment.getTransactionno(), assignment.getPolicyno(), assignment.getCallid());

				}

//				jdbctemplate.update("update sru_masterfile set upl_date = processdate where processdate is not null");
				jdbctemplate.update(
					    "update sru_masterfile set upl_date = processdate where policyno = ? and callid = ? and ID = ?",
					    assignment.getPolicyno(),
					    assignment.getCallid(),
					    assignment.getId()
					);

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	@Override
	public boolean insertNameChecking(SruModel assignment, String policyno) {

		try {

			if (assignment.getCheckName().equals("Name Match")) {

				if (assignment.getRemarks().equals("Assigne To SRU")) {

					jdbctemplate.update(
							"Update [payout].[dbo].[sru_masterfile] set remarks=? ,onersstatus = 'One Rs Ok' , status='Process', CurrentStatus='OK TO PROCESS' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'D' where [policyno] = ? and callid = ? ",
							assignment.getRemarks(), assignment.getCheckName(), assignment.getReason(),
							assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getPolicyno(),
							assignment.getCallid());

				} else {

					jdbctemplate.update(
							"Update [payout].[dbo].[sru_masterfile] set remarks=? ,onersstatus = 'One Rs Ok',status='Process', CurrentStatus='OTHERS POOL' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' where [policyno] = ? and callid = ? ",
							assignment.getRemarks(), assignment.getCheckName(), assignment.getReason(),
							assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getPolicyno(),
							assignment.getCallid());

				}

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set remarks=? ,onersstatus = 'Re1 Pending',status='Discrepancy', CurrentStatus='DISCREPANCY POOL' , namediscripancy = ? , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' where [policyno] = ? and callid = ? ",
						assignment.getRemarks(), assignment.getCheckName(), assignment.getReason(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getPolicyno(),
						assignment.getCallid());

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	@Override
	public boolean insertOtherData(SruModel assignment, String policyno) {

		try {

			if (assignment.getDiscripancytag() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set remarks=? ,status=?, CurrentStatus='DISCREPANCY POOL' , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' where [policyno] = ? and callid = ? ",
						assignment.getRemarks(), assignment.getRemarkstatus(), assignment.getDiscripancytag(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getPolicyno(),
						assignment.getCallid());

			} else if (assignment.getAdddiscr() != "") {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set remarks=? ,status=?, CurrentStatus='DISCREPANCY POOL' , reason = ? , assignto = ? , processdate = ? , [flag] = 'N' where [policyno] = ? and callid = ? and ID = ?",
						assignment.getRemarks(), assignment.getRemarkstatus(), assignment.getAdddiscr(),
						assignment.getRemarkby(), assignment.getRemarkdate(), assignment.getPolicyno(),
						assignment.getCallid());

			} else {

				jdbctemplate.update(
						"Update [payout].[dbo].[sru_masterfile] set remarks=? ,status=?, CurrentStatus='OK TO PROCESS' , assignto = ? , processdate = ? , [flag] = 'D' where [policyno] = ? and callid = ? ",
						assignment.getRemarks(), assignment.getRemarkstatus(), assignment.getRemarkby(),
						assignment.getRemarkdate(), assignment.getPolicyno(), assignment.getCallid());

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return false;
	}

	// ================================================================================================================================================================================================================================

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
	public List<SruModel> SruCaseList(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		List<SruModel> l = jdbctemplate.query(
//				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,remarks,splitpayment from [payout].[dbo].[sru_masterfile] where flag = 'Y' and CurrentStatus='DE POOL' and assignto = '"
//						+ username + "'",
		// "select ROW_NUMBER() over(order by [upl_date] desc) as
		// srno,policyno,callid,ID,remarks,splitpayment from
		// [payout].[dbo].[sru_masterfile] where flag = 'Y' and CurrentStatus='DE POOL'
		// and assignto is Null ",

		String sql = "select ROW_NUMBER() over(order by [upl_date] desc) as srno, "
				+ "policyno, callid, ID, remarks, splitpayment " + "from [payout].[dbo].[sru_masterfile] "
				+ "where flag = 'Y' and CurrentStatus = 'DE POOL' " + "and (assignto is null or assignto = ?)";

		// Execute query
		List<SruModel> l = jdbctemplate.query(sql, new srucaseRowMapper(), // ya jo bhi RowMapper use karna hai
				username);

//				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,remarks,splitpayment from [payout].[dbo].[sru_masterfile]  where flag = 'Y' and CurrentStatus='DE POOL' and (assignto is Null or assignto = ? )" , 
//				new srucaseRowMapper());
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
			assignment.setRemarks(rs.getString("remarks"));
			assignment.setSplitPayment(rs.getString("splitpayment"));

			return assignment;
		}
	}

//	@Override
//	public List<SruModel> searchSruCase(HttpSession s, String policyno) {
//
//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();
//
//		List<SruModel> l = jdbctemplate.query(
//			    "select ROW_NUMBER() over(order by [upl_date] desc) as srno, " +
//			    "policyno, callid, ID, remarks " +
//			    "from [payout].[dbo].[sru_masterfile] " +
//			    "where flag = 'Y' and CurrentStatus = 'DE POOL' " +
//			    "and policyno = ? " +
//			    "and (assignto is null or assignto = ?)",
//			    new serachRowMapper(),
//			    policyno,
//			    username
	
	@Override
	public List<SruModel> searchSruCase(HttpSession s, String policyno) {

	    List<SruModel> l = jdbctemplate.query(
	        "select ROW_NUMBER() over(order by [upl_date] desc) as srno, " +
	        "policyno, callid, ID, remarks " +
	        "from [payout].[dbo].[sru_masterfile] " +
	        "where flag = 'Y' " +
	        "and CurrentStatus = 'DE POOL' " +
	        "and policyno = ? " +
	        "and (assignto is null or assignto = '')",
	        new serachRowMapper(),
	        policyno
	    );
			

		
//		List<SruModel> list = jdbctemplate.query(
//		        
//		        new srucaseRowMapper(),
//		        policyno,   // searched policy number
//		        username    // logged-in user
//		);
//		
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
			assignment.setRemarks(rs.getString("remarks"));
			return assignment;
		}
	}

	// ================================================================================================================================================================================================================================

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
	public List<SruModel> SruNameChecking(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,callid,policyno,CurrentStatus,splitpayment,remarks from [payout].[dbo].[sru_masterfile] where flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and assignto = '"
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
			assignment.setRemarks(rs.getString("remarks"));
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

	// ================================================================================================================================================================================================================================

	@Override
	public List<SruModel> fetchSruPolicy(String policyNo, HttpSession s, String callId, String Id, String split) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		if ("Split".equals(split)) {

			List<SruModel> l = jdbctemplate.query(
//					"select callid,policyno,mailrecdate,assignedby,clientid,clientname,applicationno,notesbyassignor,subtype,policystatus,suspenseamount,remarks,reason,bankaccno,ifsc,micrcode,mergeifsc,bankname,nmcode,branchname,finalamt,productcode,paymentreason,paymentype,prn,Hold_callId,Hold_contractNo,Hold_Source,Hold_Subtype,Hold_ownership,Hold_Department,ID from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and ID = ? and splitpayment = 'Split' and assignto= '"
//							+ username + "'",
					"select callid,policyno,mailrecdate,assignedby,clientid,clientname,applicationno,notesbyassignor,subtype,policystatus,suspenseamount,remarks,reason,bankaccno,ifsc,micrcode,mergeifsc,bankname,nmcode,branchname,finalamt,productcode,paymentreason,paymentype,paymentmode,prn,Hold_callId,Hold_contractNo,Hold_Source,Hold_Subtype,Hold_ownership,Hold_Department,ID from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and ID = ? and splitpayment = 'Split' and assignto= '"					
					+ username + "'",
					new ToDoListintenalRowMapper1(), policyNo, callId, Id);
			return l;

		} else {

			List<SruModel> l = jdbctemplate.query(
					"select callid,policyno,mailrecdate,assignedby,clientid,clientname,applicationno,notesbyassignor,subtype,policystatus,suspenseamount,remarks,reason,bankaccno,ifsc,micrcode,mergeifsc,bankname,nmcode,branchname,finalamt,productcode,paymentreason,paymentype,prn,Hold_callId,Hold_contractNo,Hold_Source,Hold_Subtype,Hold_ownership,Hold_Department,ID from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and ID = ?  and splitpayment is NULL",
					new ToDoListintenalRowMapper1(), policyNo, callId, Id);
			String sql = "UPDATE [payout].[dbo].[sru_masterfile] " + "SET assignto = ? " + "WHERE policyno = ? "
					+ "AND callid = ? " + "AND ID = ? " + "AND splitpayment IS NULL";

			int rows = jdbctemplate.update(sql, username, policyNo, callId, Id);

			return l;

		}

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
			assignment.setId(rs.getString("ID"));

			return assignment;
		}
	}

	// ================================================================================================================================================================================================================================

	@Override
	public List<SruModel> fetchNameChecking(String policyNo, HttpSession s, String callId, String split) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		if ("Split".equals(split)) {

			List<SruModel> l = jdbctemplate.query(
					"select callid,policyno,onersifsc,onersaccno,onersname,bankstatus,bankremarks,clientname,remarks,ID from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and splitpayment = 'Split' and assignto = '"
							+ username + "'",
					new fetchnamecheckingpolicy(), policyNo, callId);
			return l;

		} else {

			List<SruModel> l = jdbctemplate.query(
					"select callid,policyno,onersifsc,onersaccno,onersname,bankstatus,bankremarks,clientname,remarks,ID from [payout].[dbo].[sru_masterfile] where policyno = ? and callid = ? and flag = 'N' and paymentmode != 'A' and CurrentStatus in ('NEED TO BE CHECK','PARTIAL OK') and splitpayment is NULL and assignto = '"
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
			assignment.setId(rs.getString("ID"));

			return assignment;
		}
	}

	// ================================================================================================================================================================================================================================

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
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,remarks,splitpayment from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='DISCREPANCY POOL' and assignto = '"
						+ username + "'",
				new srucaseRowMapper());
		return l;
	}

	@Override
	public List<SruModel> searchDiscrepancy(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,remarks from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='DISCREPANCY POOL' and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachRowMapper());
		return l;
	}

	// ================================================================================================================================================================================================================================

	@Override
	public int otherPoolCount(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='OTHERS POOL' and onersstatus = 'One Rs Ok' and assignto = '"
						+ username + "'",
				Integer.class);
		return count;
	}

	@Override
	public List<SruModel> otherPoolList(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,remarks,splitpayment from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='OTHERS POOL' and onersstatus = 'One Rs Ok' and assignto = '"
						+ username + "'",
				new srucaseRowMapper());
		return l;
	}

	@Override
	public List<SruModel> searchOthers(HttpSession s, String policyno) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<SruModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [upl_date] desc) as srno,policyno,callid,ID,remarks from [payout].[dbo].[sru_masterfile] where flag = 'N' and CurrentStatus='OTHERS POOL' and onersstatus = 'One Rs Ok' and [policyno] = '"
						+ policyno + "' and assignto = '" + username + "'",
				new serachRowMapper());
		return l;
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
	public int sruWebEftResolveCount(HttpSession s) {
		int count = jdbctemplate.queryForObject("SELECT count(*)  FROM [payout].[dbo].[sru_masterfile]", Integer.class);
		return count;
	}

	@Override
	public List<SruModel> sruWebEftResolveList(HttpSession s) {
		List<SruModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype from [payout].[dbo].[sru_masterfile]",
				new SruCaseRowMapper1());
		return l;
	}

	private static class SruCaseRowMapper1 implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel sru = new SruModel();
			sru.setSrno(rs.getString("srno"));
			sru.setPolicyno(rs.getString("policyno"));
			sru.setCallid(rs.getString("callid"));
			sru.setSubtype(rs.getString("subtype"));
//			sru.setAgeing(rs.getString("ageing"));

			return sru;
		}
	}

	@Override
	public String updateSplitDiscrepancy(SruModel sru, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update(
//				"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
//				+ "paymentreason,paymentype,remarks,bankproof,reason,location1,assigneegroup,assigne,subgroup,splitpayment,flag,assignto,processdate,CurrentStatus,status,onersstatus) "
//						+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Split','N','" + username + "','" + today
//						+ "','DISCREPANCY POOL','Process','Re1 Pending')",
//				sru.getSplitPolicyNO(), sru.getSplitCallId(), sru.getSplitPaymentMode(), sru.getSplitAccNo(),
//				sru.getSplitIfscCode(), sru.getSplitFinalAmt(), sru.getSplitMicrCode(), sru.getSplitMergeIfsc(),
//				sru.getSplitBankName(), sru.getSplitNmCode(), sru.getSplitBranchName(), sru.getSplitProductCode(),
//				sru.getSplitPaymentReason(), sru.getSplitPaymentType(), sru.getSplitRemarks(), sru.getSplitBankProof(),
//				sru.getSplitdiscripancytag(), sru.getSplitlocation(), sru.getSplitgroupname(), sru.getSplitassignee(),
//				sru.getSplitsubgroup());

		jdbctemplate.update(
				"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,"
						+ "paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
						+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Web Payment','DISCREPANCY POOL','D','Process','"
						+ username + "','" + today + "','webPayment')",
				sru.getPolicyno(), sru.getCallid(), sru.getSplitPaymentMode(), sru.getAccountnumber(),
				sru.getSplitIfscCode(), sru.getSplitFinalAmt(), sru.getSplitMicrCode(), sru.getSplitMergeIfsc(),
				sru.getSplitBankName(), sru.getSplitNmCode(), sru.getSplitBranchName(), sru.getSplitProductCode(),
				sru.getSplitPaymentReason(), sru.getSplitPaymentType(), sru.getSplitRemarks(), sru.getSplitBankProof());

		String count = jdbctemplate.queryForObject(
				"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
				String.class, sru.getPolicyno(), sru.getCallid(), sru.getAccountnumber());

		// System.out.println(count + "count");
		return count;

	}

	@Override
	public String updateSplitPayment(SruModel sru, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"insert into [payout].[dbo].[sru_masterfile] (policyno,callid,paymentmode,bankaccno,ifsc,finalamt,micrcode,mergeifsc,bankname,nmcode,branchname,productcode,paymentreason,paymentype,remarks,bankproof,onersstatus,CurrentStatus,flag,status,assignto,processdate,splitpayment) "
						+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Web Payment','OK TO PROCESS','D','Process','"
						+ username + "','" + today + "','webPayment')",
				sru.getPolicyno(), sru.getCallid(), sru.getSplitPaymentMode(), sru.getAccountnumber(),
				sru.getSplitIfscCode(), sru.getSplitFinalAmt(), sru.getSplitMicrCode(), sru.getSplitMergeIfsc(),
				sru.getSplitBankName(), sru.getSplitNmCode(), sru.getSplitBranchName(), sru.getSplitProductCode(),
				sru.getSplitPaymentReason(), sru.getSplitPaymentType(), sru.getSplitRemarks(), sru.getSplitBankProof());

		String count = jdbctemplate.queryForObject(
				"SELECT ID FROM [payout].[dbo].[sru_masterfile] where policyno=? and callid=? and bankaccno=?",
				String.class, sru.getPolicyno(), sru.getCallid(), sru.getAccountnumber());
		return count;
	}

}
