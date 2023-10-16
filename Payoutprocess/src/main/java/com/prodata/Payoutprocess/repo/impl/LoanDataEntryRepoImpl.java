package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.LoanService;
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.Loan;
import com.prodata.Payoutprocess.model.LoanDataEntryModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public class LoanDataEntryRepoImpl implements LoanService {
	
	@Autowired
	JdbcTemplate jdbctemplate;


	
	private static class showlistofvalidationuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;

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
	public int LoanCount(HttpSession s) {

		int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[LoanMasterFile]",Integer.class);
		return count;
	}
	
	@Override
	public List<Loan> loanCaseList(HttpSession s) { // list ahe jo destop la data entry la show hote

		List<Loan> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[LoanMasterFile]",
				new loanCaseRowMapper());
		return l;
	}

	private static class loanCaseRowMapper implements RowMapper<Loan> {
		@Override
		public Loan mapRow(ResultSet rs, int rowNum) throws SQLException {
			Loan loan = new Loan();
			loan.setSrno(rs.getString("srno"));
			loan.setPolicyno(rs.getString("policyno"));
			loan.setCallid(rs.getString("callid"));
			loan.setCallsource(rs.getString("callsource"));
			return loan;
		}
	}
	
	@Override
	public List<Loan> searchCase(HttpSession s, String policyno) {

		List<Loan> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[LoanMasterFile] where policyno = ?",
				new loanCaseRowMapper(), policyno);
		return l;
	}
	
	private static class ToDoListintenalRowMapper1 implements RowMapper<LoanDataEntryModel> {
		@Override
		public LoanDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			LoanDataEntryModel loan = new LoanDataEntryModel();
			loan.setCallid(rs.getString("callid"));
			loan.setPolicyno(rs.getString("policyno"));
			loan.setApplicationno(rs.getString("applicationno"));
			loan.setSubtype(rs.getString("subtype"));
			loan.setCustomerFullName(rs.getString("customer fullname"));
			loan.setCustid(rs.getString("custid"));
			loan.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			//loan.setHoldcallid(rs.getString("HoldCallId"));
			//loan.setHoldflag(rs.getString("holdflag"));
			//loan.setHoldDate(rs.getString("holdDate"));
			//loan.setHoldsubtype(rs.getString("holdsubtype"));
			//loan.setHoldowner(rs.getString("holdowner"));
			loan.setLocation1(rs.getString("location1"));
			//loan.setHoldReason(rs.getString("holdReason"));
			loan.setCallsource(rs.getString("callsource"));
			//loan.setSumAssured(rs.getString("sumAssured"));
			//loan.setStampDuty(rs.getString("stampDuty"));
			//loan.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			//loan.setTest(rs.getString("test"));
			//loan.setCharges(rs.getString("charges"));
			//loan.setDrcode(rs.getString("drcode"));
			//loan.setMasterBankAccount(rs.getString("masterBankAccount"));
			//loan.setMasterIFSC(rs.getString("masterIFSC"));
//			//loan.setMasterNmCode(rs.getString("masterNmCode"));
			

			return loan;
		}
	}

	@Override
	public List<LoanDataEntryModel> fetchLoanPolicy(String policyNo, HttpSession s, String callId) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<LoanDataEntryModel> l = jdbctemplate.query(
				"select * from [LoanMasterFile] where policyno = ? and callid = ?",
				new ToDoListintenalRowMapper1(), policyNo, callId);
		return l;
	}

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
	}
	
	private static class ifsc implements RowMapper<LoanDataEntryModel> {

		@Override
		public LoanDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			LoanDataEntryModel cnc = new LoanDataEntryModel();
			cnc.setMergeIfsc(rs.getString("NewIFSCCode"));
			cnc.setNewNM(rs.getString("NewNM"));
			return cnc;
		}

	}


	@Override
	public LoanDataEntryModel getifsccode(String ifscCode) {
		
		LoanDataEntryModel i = jdbctemplate.queryForObject(
				"select [NewIFSCCode],[NewNM] from [payout].[dbo].[NewBankMergeList] where [OldIFSC] = ?", new ifsc(),
				ifscCode);
		
		return i;
	}
	
//	@Override
//	public String updateOneRupee(LoanReprocessingModel loande) {
//
//		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=? ,Mode=? ,Noc=?,LanNo=?,NocDate=? where policyno=?";
//		jdbctemplate.update(sql, loande.getCustFullName(), loande.getAccountNo(), loande.getIfscCode(),
//				loande.getBankName(), loande.getPaymentMode(), loande.getnMCode(), loande.getVaccount(),
//				loande.getRemarks(), loande.getBranchname(), loande.getNreNroIndication(),
//				loande.getDiscrepancyRaised(), loande.getRemarks(), loande.getRemarksBy(),
//				loande.getRemarkDate(), loande.getChequeCopy(), loande.getPassbook(), loande.getBankStatement(),
//				loande.getMode(),loande.getNoc(),loande.getLanno(),loande.getNocDate(), loande.getPolicyNo());
//		return sql;
//	}
	
	

	}
