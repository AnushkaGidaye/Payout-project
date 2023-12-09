package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.LoanService;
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
		UserModel loginuser1 = (UserModel) s.getAttribute("user");

		//int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[LoanMasterFile] where DataEntryFlag is null and assignTo=?", Integer.class);
		int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[LoanMasterFile] where DataEntryFlag is null and assignTo=? ", Integer.class,loginuser1.getEmpid());
		return count;
	}

	@Override
	public List<Loan> loanCaseList(HttpSession s) {
		UserModel loginuser1 = (UserModel) s.getAttribute("user");

		List<Loan> l = jdbctemplate.query(
				"		select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[LoanMasterFile] where DataEntryFlag is null and assignTo=? ",
				new loanCaseRowMapper(), loginuser1.getEmpid());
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
			// loan.setHoldcallid(rs.getString("HoldCallId"));
			// loan.setHoldflag(rs.getString("holdflag"));
			// loan.setHoldDate(rs.getString("holdDate"));
			// loan.setHoldsubtype(rs.getString("holdsubtype"));
			// loan.setHoldowner(rs.getString("holdowner"));
			loan.setLocation1(rs.getString("location1"));
			// loan.setHoldReason(rs.getString("holdReason"));
			loan.setCallsource(rs.getString("callsource"));
			// loan.setSumAssured(rs.getString("sumAssured"));
			// loan.setStampDuty(rs.getString("stampDuty"));
			// loan.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			// loan.setTest(rs.getString("test"));
			// loan.setCharges(rs.getString("charges"));
			// loan.setDrcode(rs.getString("drcode"));
			// loan.setMasterBankAccount(rs.getString("masterBankAccount"));
			// loan.setMasterIFSC(rs.getString("masterIFSC"));
//			//loan.setMasterNmCode(rs.getString("masterNmCode"));

			return loan;
		}
	}

	@Override
	public List<LoanDataEntryModel> fetchLoanPolicy(String policyNo, HttpSession s, String callId) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<LoanDataEntryModel> l = jdbctemplate.query(
				"select * from [LoanMasterFile] where policyno = ? and callid = ?", new ToDoListintenalRowMapper1(),
				policyNo, callId);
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
		//	cnc.setMergeIfsc(rs.getString("NewIFSCCode"));
			cnc.setNewNM(rs.getString("nmCode"));
			cnc.setBankName(rs.getString("bankName"));
			// cnc.setNmCode(rs.getString("NM_Code"));
			return cnc;
		}

	}

	private static class ifscNmCode implements RowMapper<LoanDataEntryModel> {

		@Override
		public LoanDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			LoanDataEntryModel cnc = new LoanDataEntryModel();
			// cnc.setMergeIfsc(rs.getString("ifscCode"));
			cnc.setNewNM(rs.getString("NM_Code"));
			return cnc;
		}

	}

	@Override
	public LoanDataEntryModel getifsccode(String ifscCode) {

//		if (!ifscCode.equals(" ")) {
		LoanDataEntryModel i = null;
		try {
			i = jdbctemplate.queryForObject("select [nmCode],[bankName] from [payout].[dbo].[tbl_nm] where [ifsc] = ?",new ifsc(), ifscCode);
			//i = jdbctemplate.queryForObject("select [NewIFSCCode],[NewNM],[BankName] from [payout].[dbo].[NewBankMergeList] where [OldIFSC] = ?",new ifsc(), ifscCode);
			
			
			// i = jdbctemplate.queryForObject("select [ifscCode],[NM_Code] from [payout].[dbo].[NM_Code_List] where [ifscCode] = ?", new ifsc(),ifscCode);
		} catch (EmptyResultDataAccessException e) {
			i = jdbctemplate.queryForObject(
					"select [NM_Code] from [payout].[dbo].[NM_Code_List] where [ifscCode] = ? and [NM_Code] like '%nm%'",
					new ifscNmCode(), ifscCode);
		}
		return i;
//		}
//		else {
//			LoanDataEntryModel i = jdbctemplate.queryForObject(
//					"select NM_Code from [payout].[dbo].[NM_Code_List] where [ifscCode] = ? and NM_Code like ('NM%')", new ifsc(),
//					ifscCode);
//			return i;
//			
//		}

	}

	@Override
	public int LoanDiscrpancyPullcount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[LoanMasterFile] where Remarks='Discrepancy' and Onersflag is null",
				Integer.class);
		return count;
	}

	@Override
	public List<Loan> LoanDiscrpancyCases(HttpSession s) { // this is list which show in discrpancy pull

		List<Loan> p = jdbctemplate.query(
				"select ROW_NUMBER() over (order by [policyno] ) as srno, policyno,callid from [payout].[dbo].[LoanMasterFile] where Remarks='Discrepancy' and Onersflag is null",
				new DiscrepancyPullCaseRowMapper());
		return p;
	}

	private static class DiscrepancyPullCaseRowMapper implements RowMapper<Loan> {

		@Override
		public Loan mapRow(ResultSet rs, int rowNum) throws SQLException {
			Loan Loan = new Loan();
			Loan.setSrno(rs.getString("srno"));
			Loan.setPolicyno(rs.getString("policyno"));
			Loan.setCallid(rs.getString("callid"));
			return Loan;
		}

	}

	@Override
	public List<LoanReprocessingModel> fetchLoanDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId) {

		List<LoanReprocessingModel> p = jdbctemplate.query(
				"select policyno,callid,callsource,location1,days,accountNo,ifsc,NmCode,clientNumber,[customer fullname],[assign name],indicator,discrepancyRemark,nrenro,custid from [payout].[dbo].[LoanMasterFile] where policyno = ? and callid = ? and Remarks='Discrepancy' and Onersflag is null",
				new Discrpancy(), policyNo, callId);
		return p;
	}

	private static class Discrpancy implements RowMapper<LoanReprocessingModel> {

		@Override
		public LoanReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			LoanReprocessingModel loan = new  LoanReprocessingModel();
			loan.setPolicyno(rs.getString("policyNo"));
			loan.setCallid(rs.getString("callId"));
			loan.setCallsource(rs.getString("callSource"));
			loan.setLocation1(rs.getString("location1"));
			loan.setDays(rs.getString("days"));
			loan.setAccountNo(rs.getString("accountNo"));
			loan.setIfsc(rs.getString("ifsc"));
			loan.setnMCode(rs.getString("nMCode"));
			loan.setClientNumber(rs.getString("clientNumber"));
			loan.setCustomerfullname(rs.getString("customer fullname"));
			loan.setAssignname(rs.getString("assign name"));
			loan.setIndicator(rs.getString("indicator"));
			loan.setDiscrepancyRemark(rs.getString("discrepancyRemark"));
			loan.setNreNroIndication(rs.getString("nrenro"));
			loan.setCustid(rs.getString("custid"));
			return loan;
		}

	}

	@Override
	public String saveDiscrpencyPage(LoanReprocessingModel Discrp) {

		String sql = "update [payout].[dbo].[LoanMasterFile] set Onersflag='Y', accountNo=?,ifsc=? ,NmCode=?,nrenro=?,custid=?,discrepancyRemark=?,remarksOkNotok=? where policyno = ?";
		jdbctemplate.update(sql, Discrp.getAccountNo(), Discrp.getIfsc(), Discrp.getnMCode(),
				Discrp.getNreNroIndication(), Discrp.getCustid(), Discrp.getDiscrepancyRemark(),
				Discrp.getRemarksOkNotok(), Discrp.getPolicyno());
		return sql;

	}

}
