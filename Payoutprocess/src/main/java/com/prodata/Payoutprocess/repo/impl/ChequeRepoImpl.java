package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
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
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
@Component
public class ChequeRepoImpl implements ChequeRepo {

	@Autowired
	private DataSource dataSource;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
	}

	@Override
	public List<String> fetchReconsiletag() {
		return jdbctemplate.queryForList(
				"select ReconsileStatus from [payout].[dbo].[ChequeReconsileUIStatus] where Remark='Reconsile'",
				String.class);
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

//============================================
	@Override
	public int chequeCount(HttpSession s) {
		UserModel loginuser1 = (UserModel) s.getAttribute("user");

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource in ('CSU-Fin Tran','Branch','Call Center','CSU-Corres','IT') and DataEntryFlag is null",
				Integer.class);

//		int count = jdbctemplate.queryForObject(
//				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource in ('CSU-Fin Tran','Branch','Call Center','CSU-Corres','IT','Finops') and DataEntryFlag is null  and assignTo=?",
//				Integer.class,loginuser1.getEmpid());
		return count;
	}
	// ============================================//cheque Reconcile//
	// count//=========================================

	@Override
	public int uncalimPullcount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where UnclaimFlag = 'Y'  AND   UnclaimPullFlag is null  and Amt1 != '' and holdflag='N'and OneRupeeFlag='Y' AND ((Amount >= 25000 AND days > 4) OR Amount < 25000) ",
				Integer.class);
		return count;
	}

	@Override
	public int chequeReconcileCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where ReconStatus!='Open' and chequeNo is not null and ChequeReconcileflag is null",
				Integer.class);
		return count;
	}

	@Override
	public int chequePrnPullcount(HttpSession s) { // chequePrn pull count
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where trueFalse='False' and ChequePRNflag is null",
				Integer.class);
		return count;
	}

	@Override
	public int cheqMultipleTransCount(HttpSession s) {
//		int count=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[cheque_reprocessing_revalidation] where MultiTransFlag='Y' and (ScwfFlag='Y' and (UnclaimFlag='Y' or StaleFlag='Y'))", 
		int count = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[cheque_reprocessing_revalidation] where MultiTransFlag='Y'",
				Integer.class);
		return count;
	}

	@Override
	public int chequeMwpaPullcount(HttpSession s) { // chequeMwpacount
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where Indicator='MWPA' and (ClntnumMWPA!=clientNumber or [customer fullname] is null) and chequeMWPAflag  is null",
				Integer.class);
		return count;
	}

	@Override
	public int chequeRepatCount(HttpSession s) { // chequeRepatcount
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where RepatRemark='Ok For Repat/Split Payment' and ChequeRepatFlag  is null",
				Integer.class);
		return count;
	}

	@Override
	public int chequeDiscrpancyCount(HttpSession s) { // cheque discrpancy
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where Discflag='Y' or repatdisc='Y'",
				Integer.class);
		return count;
	}

	@Override
	public int chequeReversalTotCount(HttpSession s) { // cheque ReversalTot
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int chequeAssigneeResolvedcount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where AssignmentResolveFlag='Y'",
				Integer.class);
		return count;
	}

	@Override
	public int chequeDEReserveCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where DEReserveFlag='Y'",
				Integer.class);
		return count;
	}

	@Override
	public int chequeOneRsCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where Remarks='Process'",
				Integer.class);
		return count;
	}

	@Override
	public int chequeNeedCheck(HttpSession s) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int chequePartialCases(HttpSession s) {
		// TODO Auto-generated method stub
		return 0;
	}

	// ============================================//count//=========================================

	@Override
	public List<Cheque> chequeDiscrpancyCases(HttpSession s) { // this is list which show in discrpancy pull

		List<Cheque> p = jdbctemplate.query(
				"select ROW_NUMBER() over (order by [policyno] ) as srno, policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where Discflag='Y' or repatdisc='Y'",
				new DiscrepancyPullCaseRowMapper());
		return p;
	}

	private static class DiscrepancyPullCaseRowMapper implements RowMapper<Cheque> {

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			return cheque;
		}

	}

	@Override
	public List<Cheque> chequeDEReserveList(HttpSession s) { // this is list which show in DEReserve pull

		List<Cheque> p = jdbctemplate.query(
				"select ROW_NUMBER() over (order by [policyno] ) as srno, policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where DEReserveFlag='Y'",
				new reserveDataEntry());
		return p;
	}

	private static class reserveDataEntry implements RowMapper<Cheque> {

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			return cheque;
		}
	}

	@Override
	public List<Cheque> chequeAsigneeResolvedCases(HttpSession s) { // this is list which show in Assignee Resolved pull
		List<Cheque> p = jdbctemplate.query(
				"select ROW_NUMBER() over (order by [policyno] ) as srno, policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where AssignmentResolveFlag='Y'",
				new AssigneeResolvePullCaseRowMapper());
		return p;
	}

	private static class AssigneeResolvePullCaseRowMapper implements RowMapper<Cheque> {

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			return cheque;
		}

	}

	@Override
	public List<Cheque> chequePrnPullCases(HttpSession s) { // this is list which show in prn pull

		List<Cheque> k = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation]  where trueFalse='False' and ChequePRNflag is null",
				new chequeCaseRowMapper());
		return k;

	}

	@Override
	public List<Cheque> chequeCaseList(HttpSession s) { // list ahe jo destop la data entry la show hote

		UserModel loginuser1 = (UserModel) s.getAttribute("user");

		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation] where  callsource in ('CSU-Fin Tran','Branch','Call Center','CSU-Corres','IT') and DataEntryFlag is  null and assignTo=?",
				new chequeCaseRowMapper(), loginuser1.getEmpid());
		return l;
	}

	private static class chequeCaseRowMapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			cheque.setCallsource(rs.getString("callsource"));
			return cheque;
		}
	}

	@Override
	public List<Cheque> chequeReconcileCases(HttpSession s) { // this is list which show in reconconcile page
		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,oldPrnRecon,ReconStatus from [payout].[dbo].[cheque_reprocessing_revalidation]  where ReconStatus!='Open' and chequeNo is not null and  ChequeReconcileflag is null",
				new chequeReconcileRowMapper());
		return l;
	}

	private static class chequeReconcileRowMapper implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {

			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			cheque.setOldPrnRecon(rs.getString("oldPrnRecon"));
			cheque.setReconStatus(rs.getString("reconStatus"));
			return cheque;
		}

	}

	@Override
	public List<Cheque> chequeMwpaPullCases(HttpSession s) {// this is list which show in MWPA page
		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where Indicator='MWPA' and (ClntnumMWPA!=clientNumber or [customer fullname] is null) and chequeMWPAflag  is null",
				new chequeMwpaPullRowMapper());
		return l;
	}

	@Override
	public List<Cheque> chequeReversalTotPullCases(HttpSession s) { // this is list which show in Tot Reversal page
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Cheque> chequeUnclaimCases(HttpSession s) { // this is list which show in unclaim cases
		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where UnclaimFlag = 'Y' AND  UnclaimPullFlag is null and  Amt1 != '' and holdflag='N'and OneRupeeFlag='Y' AND ((Amount >= 25000 AND days > 4) OR Amount < 25000)",
				new chequeMwpaPullRowMapper());
		return l;
	}

	private static class chequeMwpaPullRowMapper implements RowMapper<Cheque> {

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {

			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			return cheque;
		}

	}

//=============================================================================

	@Override
	public List<Cheque> chequeOneRsPullCases(HttpSession s) {// this is list which show in OneRs Authentication
		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where Remarks='Process'",
				new chequeOneRsPullRowMapper());
		return l;
	}

	@Override
	public List<Cheque> chequeMultiTransCases(HttpSession s) { // list ahe jo Multiple transection la la show hote
		List<Cheque> p = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation] where MultiTransFlag='Y'",
				new chequeCaseRowMapper());
		return p;
	}

	private static class chequeOneRsPullRowMapper implements RowMapper<Cheque> {

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {

			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setCallid(rs.getString("callid"));
			return cheque;
		}

	}

//=============================================================================
	@Override
	public List<Cheque> searchCase(HttpSession s, String policyno) {

		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource not in ('Finops','Legal') and policyno = ?",
				new chequeCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<Cheque> searchCaseDataEntry(HttpSession s, String policyno) {
		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource in ('CSU-Fin Tran','Branch','Call Center','CSU-Corres','IT','Finops') and DataEntryFlag is null and policyno = ?",
				new chequeCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<ChequeDataEntryModel> fetchChequePolicy(String policyNo, HttpSession s, String callId) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<ChequeDataEntryModel> l = jdbctemplate.query(
//				"select * from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and countif='1' ",
				"select * from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",

				new ToDoListintenalRowMapper1(), policyNo, callId);
		return l;
	}

	private static class ToDoListintenalRowMapper1 implements RowMapper<ChequeDataEntryModel> {
		@Override
		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeDataEntryModel cheque = new ChequeDataEntryModel();
			cheque.setCallid(rs.getString("callid"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setApplicationno(rs.getString("applicationno"));
			cheque.setSubtype(rs.getString("subtype"));
			cheque.setCustomerFullName(rs.getString("customer fullname"));
			cheque.setCustid(rs.getString("custid"));
			cheque.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			cheque.setHoldcallid(rs.getString("HoldCallId"));
			cheque.setHoldflag(rs.getString("holdflag"));
			cheque.setHoldDate(rs.getString("holdDate"));
			cheque.setHoldsubtype(rs.getString("holdsubtype"));
			cheque.setHoldowner(rs.getString("holdowner"));
			cheque.setLocation1(rs.getString("location1"));
			cheque.setHoldReason(rs.getString("holdReason"));
			cheque.setCallsource(rs.getString("callsource"));
			cheque.setSumAssured(rs.getString("sumAssured"));
			cheque.setStampDuty(rs.getString("stampDuty"));
			cheque.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			cheque.setTest(rs.getString("test"));
			cheque.setCharges(rs.getString("charges"));
			cheque.setDrcode(rs.getString("drcode"));
			cheque.setMasterBankAccount(rs.getString("masterBankAccount"));
			cheque.setMasterIFSC(rs.getString("masterIFSC"));
			cheque.setMasterNmCode(rs.getString("masterNmCode"));
			cheque.setAssigneeId(rs.getString("assign id"));
			cheque.setAssigneeName(rs.getString("assign name"));

			return cheque;
		}
	}

	// ==========================Search autofetch
	// listcheq====================================================

	@Override
	public List<ChequeDataEntryModel> fetchSearchDEPoliy(String policyNo, HttpSession s, String callId) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<ChequeDataEntryModel> p = jdbctemplate.query(
				"select * from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",

				new serchRowMapper1(), policyNo, callId);
		return p;
	}

	private static class serchRowMapper1 implements RowMapper<ChequeDataEntryModel> {

		@Override
		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeDataEntryModel cheque = new ChequeDataEntryModel();
			cheque.setCallid(rs.getString("callid"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setAmount(rs.getString("Amount"));
			cheque.setHoldflag(rs.getString("holdflag"));
			cheque.setOneRupeeFlag(rs.getString("OneRupeeFlag"));
			cheque.setStatus(rs.getString("status"));
			cheque.setStatus2(rs.getString("Status2"));
			cheque.setBasePrn(rs.getString("BasePrn"));
			cheque.setOldPrn(rs.getString("oldPrnRecon"));
			cheque.setDiscrepancyTag(rs.getString("DiscrepancyTag"));
			cheque.setAgeing(rs.getString("ageing"));
			cheque.setLocation1(rs.getString("location1"));
			cheque.setAccountNo(rs.getString("AccountNo"));
			cheque.setIfscCode(rs.getString("IFSCCode"));
			cheque.setMode(rs.getString("Mode"));
			cheque.setClientNumber(rs.getString("clientNumber"));
			cheque.setCustomerFullName(rs.getString("customer fullname"));
			cheque.setAssigneeName(rs.getString("assign name"));
			cheque.setCallsource(rs.getString("callsource"));
			return cheque;
		}

	}

	// ==========================Discrepancy autofetch list

	@Override
	public List<ChequeDataEntryModel> fetchChequeDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId) {

		List<ChequeDataEntryModel> p = jdbctemplate.query(
//				"select policyno,callid,callsource,location1,days,AccountNo,IFSCCode,NMCode,clientNumber,[customer fullname],[assign name],Indicator,DiscrepancyTag from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and DERemark='Discrepancy'",
				"select *  from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and Discflag='Y' or repatdisc='Y'",

				new Discrpancy(), policyNo, callId);
		return p;
	}

	private static class Discrpancy implements RowMapper<ChequeDataEntryModel> {

		@Override
		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeDataEntryModel cheque = new ChequeDataEntryModel();
			cheque.setPolicyno(rs.getString("policyNo"));
			cheque.setCallid(rs.getString("callId"));
			cheque.setApplicationno(rs.getString("applicationno"));
			cheque.setSubtype(rs.getString("subtype"));
			cheque.setCustomerFullName(rs.getString("customer fullname"));
			cheque.setCustid(rs.getString("custid"));
			cheque.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			cheque.setHoldcallid(rs.getString("HoldCallId"));
			cheque.setHoldflag(rs.getString("holdflag"));
			cheque.setHoldDate(rs.getString("holdDate"));
			cheque.setHoldsubtype(rs.getString("holdsubtype"));
			cheque.setHoldowner(rs.getString("holdowner"));
			cheque.setHoldReason(rs.getString("holdReason"));
			cheque.setSumAssured(rs.getString("sumAssured"));
			cheque.setStampDuty(rs.getString("stampDuty"));
			cheque.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			cheque.setTest(rs.getString("test"));
			cheque.setCharges(rs.getString("charges"));
			cheque.setDrcode(rs.getString("drcode"));
			cheque.setMasterBankAccount(rs.getString("masterBankAccount"));
			cheque.setMasterIFSC(rs.getString("masterIFSC"));
			cheque.setMasterNmCode(rs.getString("masterNmCode"));
			cheque.setAssigneeId(rs.getString("assign id"));
			cheque.setAssigneeName(rs.getString("assign name"));
			cheque.setCallsource(rs.getString("callSource"));
			cheque.setLocation1(rs.getString("location1"));
//			cheque.setDays(rs.getString("days"));
			cheque.setBankName(rs.getString("BankName"));
			cheque.setAccountNo(rs.getString("accountNo"));
			cheque.setVaccount(rs.getString("Vaccount"));
			cheque.setIfscCode(rs.getString("ifscCode"));
			cheque.setnMCode(rs.getString("NMCode"));
			cheque.setClientNumber(rs.getString("clientNumber"));
			cheque.setCustFullName(rs.getString("customer fullname"));
			cheque.setAssigneeName(rs.getString("assign name"));
			cheque.setIndicator(rs.getString("indicator"));
			cheque.setDiscrepancyTag(rs.getString("discrepancyTag"));
			cheque.setPaymentMode(rs.getString("paymentMode"));
			cheque.setChequeCopy(rs.getString("ChequeCopy"));
			cheque.setPassbook(rs.getString("Passbook"));
			cheque.setBankStatement(rs.getString("BankStatement"));
			cheque.setvPolicyNo(rs.getString("Vpolicyno"));
			cheque.setDiscrepancyRaised(rs.getString("DiscrepancyRaised"));
			cheque.setNreNroIndication(rs.getString("NreNroIndication"));
			cheque.setMergeIfsc(rs.getString("MergeIfsc"));
			return cheque;
		}

	}

//	@Override
//	public List<ChequeReprocessingModel> fetchChequeDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId) {
//
//		List<ChequeReprocessingModel> p = jdbctemplate.query(
////				"select policyno,callid,callsource,location1,days,AccountNo,IFSCCode,NMCode,clientNumber,[customer fullname],[assign name],Indicator,DiscrepancyTag from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and DERemark='Discrepancy'",
//				"select policyno,callid,callsource,location1,days,AccountNo,IFSCCode,NMCode,clientNumber,[customer fullname],[assign name],Indicator,DiscrepancyTag from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and Discflag='Y' or repatdisc='Y'",
//
//				new Discrpancy(), policyNo, callId);
//		return p;
//	}
//
//	private static class Discrpancy implements RowMapper<ChequeReprocessingModel> {
//
//		@Override
//		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
//			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
//			cheque.setPolicyNo(rs.getString("policyNo"));
//			cheque.setCallId(rs.getString("callId"));
//			cheque.setCallSource(rs.getString("callSource"));
//			cheque.setLocation1(rs.getString("location1"));
//			cheque.setDays(rs.getString("days"));
//			cheque.setAccountNo(rs.getString("accountNo"));
//			cheque.setIfscCode(rs.getString("ifscCode"));
//			cheque.setnMCode(rs.getString("nMCode"));
//			cheque.setClientNumber(rs.getString("clientNumber"));
//			cheque.setCustFullName(rs.getString("customer fullname"));
//			cheque.setAssigneeName(rs.getString("assign name"));
//			cheque.setIndicator(rs.getString("indicator"));
//			cheque.setDiscrepancyTag(rs.getString("discrepancyTag"));
//			return cheque;
//		}
//
//	}

	// ========================== Assignee Resolve de page list
	@Override
	public List<ChequeDataEntryModel> fetchChequeAssigneeResolvedDEPolicy(String policyNo, HttpSession s,
			String callId) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<ChequeDataEntryModel> p = jdbctemplate.query(
				"select * from [payout].[dbo].[cheque_reprocessing_revalidation] where  policyno = ? and callid = ?",
				new Assignee(), policyNo, callId);
		return p;
	}

	private static class Assignee implements RowMapper<ChequeDataEntryModel> {

		@Override
		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeDataEntryModel cheque = new ChequeDataEntryModel();
			cheque.setCallid(rs.getString("callid"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setApplicationno(rs.getString("applicationno"));
			cheque.setSubtype(rs.getString("subtype"));
			cheque.setCustomerFullName(rs.getString("customer fullname"));
			cheque.setCustid(rs.getString("custid"));
			cheque.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			cheque.setHoldcallid(rs.getString("HoldCallId"));
			cheque.setHoldflag(rs.getString("holdflag"));
			cheque.setHoldDate(rs.getString("holdDate"));
			cheque.setHoldsubtype(rs.getString("holdsubtype"));
			cheque.setHoldowner(rs.getString("holdowner"));
			cheque.setLocation1(rs.getString("location1"));
			cheque.setHoldReason(rs.getString("holdReason"));
			cheque.setCallsource(rs.getString("callsource"));
			cheque.setSumAssured(rs.getString("sumAssured"));
			cheque.setStampDuty(rs.getString("stampDuty"));
			cheque.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			cheque.setTest(rs.getString("test"));
			cheque.setCharges(rs.getString("charges"));
			cheque.setDrcode(rs.getString("drcode"));
			cheque.setMasterBankAccount(rs.getString("masterBankAccount"));
			cheque.setMasterIFSC(rs.getString("masterIFSC"));
			cheque.setMasterNmCode(rs.getString("masterNmCode"));
			cheque.setAssigneeId(rs.getString("assign id"));
			cheque.setAssigneeName(rs.getString("assign name"));
			cheque.setPaymentMode(rs.getString("paymentMode"));
			cheque.setBankName(rs.getString("bankName"));
			cheque.setvPolicyNo(rs.getString("vPolicyNo"));
			cheque.setAccountNo(rs.getString("accountNo"));
			cheque.setVaccount(rs.getString("vaccount"));
			cheque.setIfscCode(rs.getString("ifscCode"));
			cheque.setnMCode(rs.getString("nMCode"));
			cheque.setMergeIfsc(rs.getString("mergeIfsc"));
			cheque.setDiscrepancyTag(rs.getString("DiscrepancyTag"));
			cheque.setDiscrepancyRaised(rs.getString("DiscrepancyRaised"));

			return cheque;

		}

	}

	// ========================== Repat de page list

	@Override
	public List<ChequeDataEntryModel> fetchChequeRepatDEPolicy(String policyNo, HttpSession s, String callId) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		List<ChequeDataEntryModel> p = jdbctemplate.query(
				"select * from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and countif='1' ",
				new repattintenalRowMapper(), policyNo, callId);
		return p;
	}

	private static class repattintenalRowMapper implements RowMapper<ChequeDataEntryModel> {

		@Override
		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeDataEntryModel cheque = new ChequeDataEntryModel();
			cheque.setCallid(rs.getString("callid"));
			cheque.setPolicyno(rs.getString("policyno"));
			cheque.setApplicationno(rs.getString("applicationno"));
			cheque.setSubtype(rs.getString("subtype"));
			cheque.setCustomerFullName(rs.getString("customer fullname"));
			cheque.setCustid(rs.getString("custid"));
			cheque.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			cheque.setHoldcallid(rs.getString("HoldCallId"));
			cheque.setHoldflag(rs.getString("holdflag"));
			cheque.setHoldDate(rs.getString("holdDate"));
			cheque.setHoldsubtype(rs.getString("holdsubtype"));
			cheque.setHoldowner(rs.getString("holdowner"));
			cheque.setLocation1(rs.getString("location1"));
			cheque.setHoldReason(rs.getString("holdReason"));
			cheque.setCallsource(rs.getString("callsource"));
			cheque.setSumAssured(rs.getString("sumAssured"));
			cheque.setStampDuty(rs.getString("stampDuty"));
			cheque.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			cheque.setTest(rs.getString("test"));
			cheque.setCharges(rs.getString("charges"));
			cheque.setDrcode(rs.getString("drcode"));
			cheque.setMasterBankAccount(rs.getString("masterBankAccount"));
			cheque.setMasterIFSC(rs.getString("masterIFSC"));
			cheque.setMasterNmCode(rs.getString("masterNmCode"));
			cheque.setAssigneeId(rs.getString("assign id"));
			cheque.setAssigneeName(rs.getString("assign name"));

			return cheque;
		}

	}

	// ========================== Reconsile de page list
	@Override
	public List<ChequeReprocessingModel> fetchChequeReconcileDEPolicy(String policyNo, HttpSession s, String callId) {
		List<ChequeReprocessingModel> l = jdbctemplate.query(
				"select policyno,callid,prn,ReconStatus,status from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",
				new Reconsile(), policyNo, callId);
		return l;
	}

	private static class Reconsile implements RowMapper<ChequeReprocessingModel> {

		@Override
		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
			cheque.setPolicyNo(rs.getString("policyNo"));
			cheque.setCallId(rs.getString("callId"));
			cheque.setPrn(rs.getString("prn"));
			cheque.setReconStatus(rs.getString("reconStatus"));
			cheque.setStatus(rs.getString("status"));
			return cheque;
		}

	}

//================================================================
	@Override
	public List<ChequeReprocessingModel> fetchChequeOneRsDEPolicy(String policyNo, HttpSession s, String callId) {
		List<ChequeReprocessingModel> l = jdbctemplate.query(
				"select policyno,callid,[customer fullname] from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and countif='1' ",
				new OneRs(), policyNo, callId);
		return l;
	}

	private static class OneRs implements RowMapper<ChequeReprocessingModel> {

		@Override
		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
			cheque.setPolicyNo(rs.getString("policyNo"));
			cheque.setCallId(rs.getString("callId"));
			cheque.setCustFullName(rs.getString("customer fullname"));

//			cheque.setPrn(rs.getString("prn"));
//			cheque.setReconStatus(rs.getString("reconStatus"));
			return cheque;
		}

	}
	// ========================== mwpa de page list

	@Override
	public List<ChequeReprocessingModel> fetchChequeMwpaDEPolicy(String policyNo, HttpSession s, String callId) {
		List<ChequeReprocessingModel> l = jdbctemplate.query(
				"select policyno,callid,[customer fullname],ClntnumMWPA,clientNumber,MWPAName from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",
				new Mwpa(), policyNo, callId);
		return l;
	}

	private static class Mwpa implements RowMapper<ChequeReprocessingModel> {

		@Override
		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
			cheque.setPolicyNo(rs.getString("policyNo"));
			cheque.setCallId(rs.getString("callId"));
			cheque.setCustFullName(rs.getString("customer fullname"));
			cheque.setClientNumber(rs.getString("clientNumber"));
			cheque.setMWPAName(rs.getString("MWPAName"));
			cheque.setClntnumMWPA(rs.getString("ClntnumMWPA"));

			return cheque;
		}

	}
	// ========================== Repat page list

	@Override
	public List<Cheque> chequeRepatPullCases(HttpSession s) {
		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where RepatRemark='Ok For Repat/Split Payment'",
				new Repat());
		return l;
	}

	private static class Repat implements RowMapper<Cheque> {

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setSrno(rs.getString("srno"));
			cheque.setPolicyno(rs.getString("policyNo"));
			cheque.setCallid(rs.getString("callId"));
			return cheque;
		}

	}

	// ==========================prn autofetch list
	@Override
	public List<ChequeReprocessingModel> fetchChequePRNDEPolicy(String policyNo, HttpSession s, String callId) {

		List<ChequeReprocessingModel> l = jdbctemplate.query(
				"select policyno,callid,Status2,status,prn,sparcPrn from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",
				new Prn(), policyNo, callId);
		return l;

	}

	private static class Prn implements RowMapper<ChequeReprocessingModel> {

		@Override
		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
			cheque.setPolicyNo(rs.getString("policyNo"));
			cheque.setCallId(rs.getString("callId"));
			cheque.setStatus2(rs.getString("Status2"));
			cheque.setStatus(rs.getString("status"));
			cheque.setPrn(rs.getString("prn"));
			cheque.setSparcPrn(rs.getString("sparcPrn"));

			return cheque;
		}

	}

	@Override
	public List<ChequeReprocessingModel> fetchChequeMultiTransDEPolicy(String policyNo, HttpSession s, String callId) {
		List<ChequeReprocessingModel> l = jdbctemplate.query(
				"select policyno,callid,Status2,status,prn,sparcPrn from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",
				new multiTrans(), policyNo, callId);
		return l;
	}

	private static class multiTrans implements RowMapper<ChequeReprocessingModel> {

		@Override
		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
			cheque.setPolicyNo(rs.getString("policyNo"));
			cheque.setCallId(rs.getString("callId"));
			cheque.setStatus2(rs.getString("Status2"));
			cheque.setStatus(rs.getString("status"));
			cheque.setPrn(rs.getString("prn"));
			cheque.setSparcPrn(rs.getString("sparcPrn"));

			return cheque;
		}

	}

	@Override
	public List<ChequeReprocessingModel> fetchChequeUnclaimDEPolicy(String policyNo, HttpSession s, String callId) {
		List<ChequeReprocessingModel> l = jdbctemplate.query(
				"select policyno,callid,Amount,holdflag,Indicator,[assign id],BasePrn,paymentreason from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ?",
				new unclaim(), policyNo, callId);
		return l;
	}

	private static class unclaim implements RowMapper<ChequeReprocessingModel> {

		@Override
		public ChequeReprocessingModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeReprocessingModel cheque = new ChequeReprocessingModel();
			cheque.setPolicyNo(rs.getString("policyNo"));
			cheque.setCallId(rs.getString("callId"));
			cheque.setAmount(rs.getString("Amount"));
			cheque.setHoldFlag(rs.getString("holdflag"));
			cheque.setIndicator(rs.getString("Indicator"));
			cheque.setAssigneeId(rs.getString("assign id"));
			cheque.setBasePrn(rs.getString("BasePrn"));
			cheque.setPaymentReason(rs.getString("paymentreason"));
			return cheque;
		}

	}

	// ==========================IFSC autofetch list

//	@Override
//	public List<ChequeDataEntryModel> fetchvalue(String ifscCode) {
//		int i = jdbctemplate.queryForObject(
//				"select COUNT(*) from NewBankMergeList where [OldIFSC] = ?", Integer.class);
//		//System.out.println("ifsc count " + i);
//	
//			List<ChequeDataEntryModel> l = new ArrayList<>();
//			l = jdbctemplate.query(
//					"select [NewIFSCCode],[NewNM] from NewBankMergeList where [OldIFSC] = ?",
//					new ReportRowMapper1(),ifscCode);
//			return l;
//		
//	}
//
//	private static class ReportRowMapper1 implements RowMapper<ChequeDataEntryModel> {
//		@Override
//		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
//			ChequeDataEntryModel tracker = new ChequeDataEntryModel();
//			tracker.setNewIFSCCode(rs.getString("NewIFSCCode"));
//			tracker.setNewNM(rs.getString("NewNM"));
//			return tracker;
//		}
//	}
//	

//	@Override
//	public Cheque getifsccode(String ifscCode) {
//		int i = jdbctemplate.queryForObject(
//				"select count(*) from [payout].[dbo].[NewBankMergeList] where [OldIFSC] = ?", Integer.class,
//				ifscCode);
//		
//			Cheque cheque1 = jdbctemplate.queryForObject(
//					"select newifsc,newnmcode,bankname,branchname from [payout].[dbo].[NewBankMergeList] where [oldifsc] = ?",
//					new ifsc(), ifscCode);
//			return cheque1;
//		
//		}
//	private static class ifscRowMapper1 implements RowMapper<Cheque> {
//		@Override
//		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
//			Cheque cnc = new Cheque();
//			cnc.setMergeifsc(rs.getString("newifsc"));
//			cnc.setNmcode(rs.getString("newnmcode"));
//			cnc.setBankname(rs.getString("bankname"));
//			cnc.setBranchname(rs.getString("branchname"));
//			return cnc;
//		}

	@Override
	public ChequeDataEntryModel getifsccode(String ifscCode) {
//		ChequeDataEntryModel i = jdbctemplate.queryForObject(
//				"select [NewIFSCCode],[NewNM] from [payout].[dbo].[NewBankMergeList] where [OldIFSC] = ?", new ifsc(),
//				ifscCode);

		ChequeDataEntryModel i = jdbctemplate.queryForObject(
				"select [nmCode],[bankName] from [payout].[dbo].[tbl_nm] where [ifsc] = ?", new ifsc(), ifscCode);

//		if(i== null)
//		{
//			return null;
//		}
//		else
//		{
//			return i.get(0);
//		}

		return i;
	}

	private static class ifsc implements RowMapper<ChequeDataEntryModel> {

		@Override
		public ChequeDataEntryModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			ChequeDataEntryModel cnc = new ChequeDataEntryModel();
			cnc.setNewNM(rs.getString("nmCode"));
			cnc.setBankName(rs.getString("bankName"));
			return cnc;
		}

	}

//	@Override
//	public ChequeDataEntryModel getifsccode(String ifscCode) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//

	@Override
	public List<ChequeReprocessingModel> rsAuthenticationfile(String startdate, String enddate) {

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET upl_date = FORMAT(CAST(upl_date AS DATE), 'yyyyMMdd')");

		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET \r\n"
				+ "  Mode = \r\n" + "    CASE \r\n"
				+ "      WHEN DERemark = 'Process' AND paymentMode = 'Direct Credit' THEN '5'\r\n"
				+ "      WHEN DERemark = 'Process' AND paymentMode = 'NEFT' THEN 'B'\r\n"
				+ "      WHEN DERemark = 'Process' AND paymentMode = 'Direct Credit-NRE' THEN 'F'\r\n"
				+ "      WHEN DERemark = 'Process' AND paymentMode = 'NEFT-NRE' THEN 'G'\r\n"
				+ "      WHEN DERemark = 'Process' AND paymentMode = 'Cheque' THEN '1'\r\n" + "      ELSE Mode \r\n"
				+ "    END\r\n" + "WHERE DataEntryFlag = 'Y'");

		final String query = "select upl_date,upl_date,clientNumber,'000000000','','0',Mode,policyno,'','',[customer fullname],\r\n"
				+ "'','','','','','','','000000','','','','','','','','','','','','','','','','','','','','','','','','','','','','',\r\n"
				+ "'','','','','','','','CHQREP','','','','','','','','','','','','',AccountNo,IFSCCode,NMCode,'',[customer fullname],\r\n"
				+ "'','','','0.000000000000000','005','','','','','','','','','','','','','','','','','','','' from [payout].[dbo].[cheque_reprocessing_revalidation] where  DataEntryFlag='Y' and Discflag='N' and  convert(date,RemarkDate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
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
							rs.getString(53), rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57),
							rs.getString(58), rs.getString(59), rs.getString(60), rs.getString(61), rs.getString(62),
							rs.getString(63), rs.getString(64), rs.getString(65), rs.getString(66), rs.getString(67),
							rs.getString(68), rs.getString(69), rs.getString(70), rs.getString(71), rs.getString(72),
							rs.getString(73), rs.getString(74), rs.getString(75), rs.getString(76), rs.getString(77),
							rs.getString(78), rs.getString(79), rs.getString(80), rs.getString(81), rs.getString(82),
							rs.getString(83), rs.getString(84), rs.getString(85), rs.getString(86), rs.getString(87),
							rs.getString(88), rs.getString(89), rs.getString(90), rs.getString(91), rs.getString(92),
							rs.getString(93), rs.getString(94), rs.getString(95));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> paymentAuthorizationfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> paymentCreationfile(String startdate, String enddate) {

		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET Reqntype = \r\n"
				+ "  CASE \r\n" + "    WHEN paymentMode = 'Direct Credit' THEN '5'\r\n"
				+ "    WHEN paymentMode = 'NEFT' THEN 'B'\r\n"
				+ "    WHEN paymentMode = 'Direct Credit-NRE' THEN 'F'\r\n"
				+ "    WHEN paymentMode = 'NEFT-NRE' THEN 'G'\r\n" + "    WHEN paymentMode = 'Cheque' THEN '1' END");

		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET paymentreason =\r\n"
				+ "  CASE \r\n" + "    WHEN paymentreason LIKE '%CL' THEN 'RP_CL'\r\n"
				+ "    WHEN paymentreason LIKE '%MU' THEN 'RP_MU'\r\n"
				+ "    WHEN paymentreason LIKE '%EX' THEN 'RP_EX'\r\n"
				+ "    WHEN paymentreason LIKE '%SB' THEN 'RP_SB'\r\n"
				+ "    WHEN paymentreason LIKE '%FLCFI' THEN 'RP_FLCFI'\r\n"
				+ "    WHEN paymentreason LIKE '%PR' THEN 'RP_PR'\r\n"
				+ "    WHEN paymentreason LIKE '%PL' THEN 'RP_PL'\r\n"
				+ "    WHEN paymentreason LIKE '%FRU' OR paymentreason LIKE '%FRULIP' THEN 'RP_FRU'\r\n"
				+ "    WHEN paymentreason LIKE '%CN' THEN 'RP_CN'\r\n"
				+ "    WHEN paymentreason LIKE '%AN' THEN 'RP_AN'\r\n"
				+ "    WHEN paymentreason LIKE '%IA' THEN 'RP_IA'\r\n"
				+ "    WHEN paymentreason LIKE '%DECLNE' THEN 'RP_DECLNE'\r\n"
				+ "    WHEN paymentreason LIKE '%SU' THEN 'RP_SU'\r\n"
				+ "    WHEN paymentreason LIKE '%EO' THEN 'RP_EO'\r\n"
				+ "    WHEN paymentreason LIKE '%ISFC' THEN 'RP_ISFC'\r\n"
				+ "    WHEN paymentreason LIKE '%GCB' THEN 'RP_GCB'\r\n"
				+ "    WHEN paymentreason LIKE '%POSTPN' THEN 'RP_POSTPN'\r\n" + "    ELSE paymentreason END");

		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET\r\n"
				+ "    SAScode = \r\n" + "        CASE\r\n"
				+ "            WHEN paymentreason IN ('RP_GCB','RP_EO','RB_SB') THEN 'LP'\r\n"
				+ "            WHEN paymentreason = 'RP_MU' THEN 'LP'\r\n"
				+ "            WHEN paymentreason = 'RP_FRU' THEN 'LP'\r\n"
				+ "            WHEN paymentreason = 'RP_IA' THEN 'LE'\r\n"
				+ "            WHEN paymentreason IN ('RP_SU','RP_PW') THEN 'LP'\r\n"
				+ "            WHEN paymentreason = 'RP_PL' THEN 'LP'\r\n"
				+ "            WHEN paymentreason IN ('RP_EX','RP_NG','AN','RP_CN','RP_CR','RP_DECLNE','RP_FLCFI','POSTPN','RP_PR') THEN 'LP'\r\n"
				+ "            ELSE SAScode\r\n" + "        END,\r\n" + "    SAStype = \r\n" + "        CASE\r\n"
				+ "            WHEN paymentreason IN ('RP_GCB','RP_EO','RB_SB') THEN 'EO'\r\n"
				+ "            WHEN paymentreason = 'RP_MU' THEN 'MU'\r\n"
				+ "            WHEN paymentreason = 'RP_FRU' THEN 'FRU'\r\n"
				+ "            WHEN paymentreason = 'RP_IA' THEN 'BR'\r\n"
				+ "            WHEN paymentreason IN ('RP_SU','RP_PW') THEN 'PS'\r\n"
				+ "            WHEN paymentreason = 'RP_PL' THEN 'PL'\r\n"
				+ "            WHEN paymentreason IN ('RP_EX','RP_NG','AN','RP_CN','RP_CR','RP_DECLNE','RP_FLCFI','POSTPN','RP_PR') THEN 'S'\r\n"
				+ "            ELSE SAStype\r\n" + "        END\r\n" + "WHERE\r\n"
				+ "    paymentreason IN ('RP_GCB','RP_EO','RB_SB','RP_MU','RP_FRU','RP_IA','RP_SU','RP_PW','RP_PL','RP_EX','RP_NG','AN','RP_CN','RP_CR','RP_DECLNE','RP_FLCFI','POSTPN','RP_PR')");

		final String query = "select policyno,Reqntype,'01',NMCode,IFSCCode,AccountNo,'S',[customer fullname],Amount,paymentreason,'CHQREP','',CONCAT('CHQ',' ','RPS',' ','CALL',' ','ID',' ',callid),'00000000',SAScode,SAStype,clientNumber,prn from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE paymentreason not in ('RC','RP_RC','RP_CL','CL')  and status like 'To be send Stop Payment%' and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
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
	public List<ChequeReprocessingModel> staleReversalfile(String startdate, String enddate) {

		final String query = "select callid, policyno,trn_No1 from [payout].[dbo].[cheque_reprocessing_revalidation]  where  OneRupeeFlag='Y' and StaleFlag='Y' and trn_No1 is not null and trn_no1!=''  and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> sCWFReversalfile(String startdate, String enddate) {

		final String query = "select callid, policyno,trn_No1 from [payout].[dbo].[cheque_reprocessing_revalidation] where OneRupeeFlag='Y' and ScwfFlag='Y' and trn_No1 is not null and trn_no1!='' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> deathCasefile(String startdate, String enddate) {

//		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  CONVERT (date ,upl_date,105) between '"+ startdate + "' and '" + enddate + "'";

		final String query = "select policyno,clientNumber,[customer fullname],dateOfdeath from [payout].[dbo].[cheque_reprocessing_revalidation] where dateOfdeath != '' and dateOfdeath is not null and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> unclaimReinstatementfile(String startdate, String enddate) {

//		jdbctemplate.update(  hi query chalt nahi 
//				"update [payout].[dbo].[cheque_reprocessing_revalidation] set recvddatedateformat = FORMAT(cast(recvddatedateformat as date),'dd-MMM-yy')");
		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] set ReinstReqstdate=currentdate");
//		jdbctemplate.update(
//				"update [payout].[dbo].[cheque_reprocessing_revalidation] set ReinstReqstdate = FORMAT(cast(ReinstReqstdate as date),'dd-MMM-yy')");

		final String query = "select recvddatedateformat,ReinstReqstdate,callid,policyno,trn_No1,Amt1,trn_No2,Amt2,trn_No3,Amt3,trn_No4,Amt4,trn_No5,Amt5,upl_name,'','','','','Only send for unclaimed Reinstatment' from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE UnclaimFlag = 'Y' AND Amt1 != '' and holdflag='N'and OneRupeeFlag='Y' AND ((Amount >= 25000 AND days > 4) OR Amount < 25000)  and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> Scwf5kfile(String startdate, String enddate) {

		final String query = "select callid, policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation]  where ScwfFlag='Y'  and Amount>5000  and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "");

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> assigneeAttachedfile(String startdate, String enddate) {

		final String query = "select policyno,[assign id],[assign name] from [payout].[dbo].[cheque_reprocessing_revalidation] where  [assign id] is not null and [assign id]!='' and [assign id]!='00161187' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> holdReleasefile(String startdate, String enddate) {
		final String query = "select policyno,callid,Ownershhip,status,Reason,Status2,days from [payout].[dbo].[cheque_reprocessing_revalidation] where convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), "", "",
							"", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

//	@Override
//	public List<ChequeReprocessingModel> holdReleasefile(String startdate, String enddate) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public List<ChequeReprocessingModel> callClosefile(String startdate, String enddate) {

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET status = REPLACE(status, ',', '') WHERE status LIKE '%,%'");

		final String query = "select callid,policyno,callsource,days,ageing,Ownership,status,Reason,prn from [payout].[dbo].[ChequeReprocessingCallClose] where convert(date,InwardDate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> reconTeamfile(String startdate, String enddate) {
		final String query = "select currentdate,callid,prn,paymentdate,'','','','','','' from [payout].[dbo].[cheque_reprocessing_revalidation] where procind='Recon' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> stopPayment01072023file(String startdate, String enddate) {
		final String query = "select 'C',chequeNo,'000405133635',Amount,'',prn, CONCAT('Stop Payment Request_', callid) from [payout].[dbo].[cheque_reprocessing_revalidation] Where Status2='Open' and holdflag='N' and OneRupeeFlag='Y' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),"");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> assignToBranchfile(String startdate, String enddate) {
		final String query = "select callid,groupname,subgroup,assignee,DiscrepancyTag,'J2' from [payout].[dbo].[cheque_reprocessing_revalidation] Where Discflag='Y' and callsource='Branch' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> assignToCSU(String startdate, String enddate) {

//		final String query = "select callid,'CustomerService','CSU-Corres','Team Email',DiscrepancyTag,'J2' from [payout].[dbo].[cheque_reprocessing_revalidation] Where Discflag='Y' and callsource='CSU-Corres' and convert(date,currentdate,105) between '" + startdate + "' and '" + enddate + "'";

		final String query = "SELECT callid,'CustomerService' AS AssigneeGroup,'CSU-Corres' AS SubGroup,'Team Email' AS Assignee,\r\n"
				+ "    CASE WHEN Discflag = 'Y' AND callsource = 'CSU-Corres' THEN DiscrepancyTag\r\n"
				+ "        WHEN status = 'Call Closed' AND callsource = 'CSU-Corres' THEN CONCAT('Payment processed with PRN - ', baseprn, ' through ', '', paymentMode, '', ' mode and same has been successfully processed ', currentdate)\r\n"
				+ "    END AS Message,'J2' AS Decision\r\n"
				+ "FROM  [payout].[dbo].[cheque_reprocessing_revalidation]\r\n"
				+ "WHERE (Discflag = 'Y' AND callsource = 'CSU-Corres') OR (status = 'Call Closed' AND callsource = 'CSU-Corres') AND convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> assignToSPC(String startdate, String enddate) {

		final String query = "select callid,'CustomerService','SPC','SPC',DiscrepancyTag,'J2' from [payout].[dbo].[cheque_reprocessing_revalidation]  Where Discflag='Y' and DiscrepancyTag like 'Kindly Created Client ID%' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> bulkAssignmentCreation(String startdate, String enddate) {

		final String query = "SELECT callid, CASE WHEN callsource = 'SPC' THEN 'CustomerService' WHEN callsource IN ('CSU-Corres', 'IT','Branch') THEN 'CustomerService' WHEN callsource = 'SRU' THEN 'CustomerService' WHEN callsource = 'CLAIMS' THEN 'Claims' WHEN callsource = 'Central Misselling' THEN 'CustomerService' END AS AssigneeGroup, CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup, CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee, DiscrepancyTag, CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision,policyno FROM [payout].[dbo].[cheque_reprocessing_revalidation] WHERE  Discflag='Y' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set Remarks='Assigned to Branch' , current_status='Assigned to Branch' where Discflag='Y' and callsource='Branch'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Remarks='Assigned to CSU' , current_status='Assigned to CSU' where Discflag='Y' and callsource in ('IT', 'CSU-Corres','CSU')");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Remarks='Assigned to SPC' , current_status='Assigned to SPC' where Discflag='Y' and callsource in ('SPC')");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET Assignement_date = CONVERT(varchar, GETDATE(), 127) WHERE Assignement_date IS NULL and  Discflag='Y'");

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> bulkAssignmentClosure(String startdate, String enddate) {

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET DiscrepancyTag = REPLACE(DiscrepancyTag, ',', '') WHERE DiscrepancyTag LIKE '%,%'");

		final String query = "select callid,'COPS','Finops - Payouts','Finops - Payouts',DiscrepancyTag,'PDR' from [payout].[dbo].[cheque_reprocessing_revalidation] Where Discflag='Y' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> bulkAssignmentCallClosure(String startdate, String enddate) {
		final String query = "select callid,CallCloseDesc,CallClosuretype,'' from [payout].[dbo].[cheque_reprocessing_revalidation] Where  callsource!='CSU-Corres' and status='Call Closed' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), "", "", "", "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> stopPayment01072023JCRfile(String startdate, String enddate) {
		final String query = "select 'C',chequeNo,'000405133635',Amount,'',prn,'SELF DECLERATION',callid from [payout].[dbo].[cheque_reprocessing_revalidation] Where Status2='Open' and holdflag='N' and OneRupeeFlag='Y' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> ScreenCapturefile(String startdate, String enddate) {
		final String query = "select policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] Where mapflag='CNC' and  convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> ReOneUpload(String startdate, String enddate) {

		final String query = "select policyno,[customer fullname],AccountNo,IFSCCode,clientNumber,concat('CHQ Prodata_',currentdate) from [payout].[dbo].[cheque_reprocessing_revalidation] "
				+ "where DataEntryFlag='Y' and Discflag='N'  and convert(date,RemarkDate,105)  between '" + startdate
				+ "' and '" + enddate + "'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), "", "", "", "", "", "",
							"", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> riskDeclinedExport() {

		jdbctemplate.update( // this query does not work
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set recvddatedateformat = FORMAT(cast(recvddatedateformat as date),'dd-MMM-yy')");

		final String query = "select currentdate,recvddatedateformat,callid,policyno,callsource,holdReason,HoldCallId,HoldCallDesc,department from [payout].[dbo].[cheque_reprocessing_revalidation]  where holdReason='Risk decline hold'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), "", "", "", "");
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

//	@Override
//	public List<ChequeReprocessingModel> chequeMisfile(String startdate, String enddate) {
//
//		final String query = "select currentdate,recvddatedateformat,subtype,callcategory,callid,policyno,callsource,policystatusBO,location1,state,calldesc,days,ageing,tatstatus,\r\n"
//				+ "recvdby,callsourceref,prodcode,Ownershhip,status,DiscrepancyTag,BasePrn,AccountNo,IFSCCode,NMCode,Mode,clientNumber,[customer fullname],[assign name],\r\n"
//				+ "[assign id],oldPrnRecon,chequeNo,chequeDate,Amount,Status2,paymentreason,RepatAlert,OneRsCreditRemark,OneRsCheckingName,Indicator,holdReason,\r\n"
//				+ "HoldCallId,calldesc,department from [payout].[dbo].[cheque_reprocessing_revalidation]  where  convert(date,currentdate,105)  between '"
//				+ startdate + "' and '" + enddate + "'";
//
//		//System.out.println(" " + query);
//
//		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
//			@Override
//			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
//				while (rs.next()) {
//					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
//							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
//							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
//							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
//							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
//							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
//							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
//							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
//							rs.getString(43));
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//
//	}

	@Override
	public List<ChequeReprocessingModel> chequeMisfile() {

//		final String query = "select currentdate,recvddatedateformat,subtype,callcategory,callid,policyno,callsource,policystatusBO,location1,state,calldesc,days,ageing,tatstatus,\r\n"
//				+ "recvdby,callsourceref,prodcode,Ownershhip,status,DiscrepancyTag,BasePrn,AccountNo,IFSCCode,NMCode,Mode,clientNumber,[customer fullname],[assign name],\r\n"
//				+ "[assign id],oldPrnRecon,chequeNo,chequeDate,Amount,Status2,paymentreason,RepatAlert,OneRsCreditRemark,OneRsCheckingName,Indicator,holdReason,\r\n"
//				+ "HoldCallId,calldesc,department from [payout].[dbo].[cheque_reprocessing_revalidation]";

		final String query = "select currentdate,recvddatedateformat,subtype,callcategory,callid,policyno,callsource,policystatusBO,location1,state,calldesc,days,ageing,tatstatus,\r\n"
				+ "recvdby,callsourceref,prodcode,Ownershhip,status,DiscrepancyTag,BasePrn,AccountNo,IFSCCode,NMCode,Mode,clientNumber,[customer fullname],[assign name],\r\n"
				+ "[assign id],prn,chequeNo,paymentdate,origamount,procind,paymentreason,HoldRealeaseDate,HoldDisc,RepatAlert,OneRsCreditRemark,OneRsCheckingName,OvdDocument,Indicator,AuthDate,holdReason,\r\n"
				+ "HoldCallId,HoldCallDesc,department from [payout].[dbo].[cheque_reprocessing_revalidation]";

		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
	@Override
	public List<ChequeReprocessingModel> chqCallClosureExport(String startdate, String enddate) {


		final String query = "SELECT callid,policyno,'',callsource,policystatusBO,location1,state,calldesc,days,ageing,tatstatus,recvdby,callsourceref,prodcode,Ownershhip,status,DiscrepancyTag FROM [payout].[dbo].[cheque_reprocessing_revalidation] where status in ('Assigned to CSU','Policy on hold') and   days>=7 and  convert(date,currentdate,105) between '"
		+ startdate + "' and '" + enddate + "'";
		
		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),"","");
					studentList.add(student);
				}
				return studentList;
			}
		});

	}


	@Override
	public List<ChequeReprocessingModel> assignmentCheckingResolved(String startdate, String enddate) {

		final String query = "select callid,policyno,callsource,location1,state,calldesc,days,AccountNo,IFSCCode,NMCode,Mode,clientNumber ,\r\n"
				+ "[customer fullname],[assign name],[assign id],Indicator,OneRsRemark from [payout].[dbo].[cheque_reprocessing_revalidation] where OneRsRemark not like '%OK%' and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> dataEntryDone(String startdate, String enddate) {

		jdbctemplate.update(
				"update  a set a.userName=b.userName  from [payout].[dbo].[cheque_reprocessing_revalidation] a,[UserManagement].[dbo].[ManageUser] b where a.RemarksBY=b.[employeeId]");

		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET\r\n" + "  Mode =\r\n"
				+ "    CASE\r\n" + "    \r\n" + "      WHEN paymentMode = 'Direct Credit' THEN '5'\r\n"
				+ "      WHEN  paymentMode = 'NEFT' THEN 'B'\r\n"
				+ "      WHEN paymentMode = 'Direct Credit-NRE' THEN 'F'\r\n"
				+ "      WHEN  paymentMode = 'NEFT-NRE' THEN 'G'\r\n"
				+ "      WHEN  paymentMode = 'Cheque' THEN '1'\r\n" + "      ELSE Mode\r\n" + "    END\r\n"
				+ "WHERE DataEntryFlag = 'Y';");
//		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET \r\n"
//				+ "  Mode = \r\n" + "    CASE \r\n" + "      WHEN DERemark = 'Discrepancy' THEN NULL\r\n"
//				+ "      WHEN DERemark = 'Process' AND paymentMode = 'Direct Credit' THEN '5'\r\n"
//				+ "      WHEN DERemark = 'Process' AND paymentMode = 'NEFT' THEN 'B'\r\n"
//				+ "      WHEN DERemark = 'Process' AND paymentMode = 'Direct Credit-NRE' THEN 'F'\r\n"
//				+ "      WHEN DERemark = 'Process' AND paymentMode = 'NEFT-NRE' THEN 'G'\r\n"
//				+ "      WHEN DERemark = 'Process' AND paymentMode = 'Cheque' THEN '1'\r\n" + "      ELSE Mode \r\n"
//				+ "    END\r\n" + "WHERE DataEntryFlag = 'Y'; \r\n" + "");

		final String query = "select policyno,Mode,'NULL',LTRIM(RTRIM(NMCode)),IFSCCode,AccountNo,'NULL',[customer fullname],'NULL','NULL','NULL',Instructions,callid,SAScode,SAStype,clientNumber,prn,currentdate,DiscrepancyTag,Remarks,'NULL','CHQ',userName,'NULL',\r\n"
				+ " 'NULL','NULL','NULL','NULL',ChequeCopy,Passbook,BankStatement,BranchName from [payout].[dbo].[cheque_reprocessing_revalidation] where DataEntryFlag='Y'  and  convert(date,RemarkDate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public boolean executquery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update(
//				"delete from [cheque_reprocessing_revalidation] where currentdate =convert(varchar, getdate(), 23)");

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[cheque_reprocessing_revalidation] ([callid], [recvddatedateformat], [calltype], [subtype], [callcategory], [policyno], [owner], [callsource], [location1], [state], [calldesc], [custid], [applicationno],\r\n"
						+ "    [callstatus], [tatdate], [expectedclosuredatetime], [todadate], [committat], [days], [ageing], [escage], [tatstatus], [recvdby], [callsourceref], [prodcode], [nri], [recvdtime], [callalerts], [modeofdispatch], [expresspayout], [agentid], [advisorname],\r\n"
						+ "    [affinitynonaffinity], [upl_name], [upl_date])\r\n"
						+ "SELECT [callid], [recvddatedateformat], [calltype], [subtype], [callcategory], [policyno], [owner], [callsource], [location1], [state], [calldesc], [custid], [applicationno], [callstatus], [tatdate], [expectedclosuredatetime],\r\n"
						+ "    [todadate], [committat], [days], [ageing], [escage], [tatstatus], [recvdby], [callsourceref], [prodcode], [nri], [recvdtime], [callalerts], [modeofdispatch], [expresspayout], [agentid], [advisorname], [affinitynonaffinity], [upl_name], [upl_date]\r\n"
						+ "FROM [payout].[dbo].[cncfile] c\r\n"
						+ "WHERE  c.subtype = 'Cheque Reprocessing/Revalidation' \r\n"
						+ "       AND c.owner = 'Finops - Payouts' \r\n"
						+ "       AND c.callsource IN ('CSU-Fin Tran', 'Branch', 'CSU-Corres', 'IT', 'Call Center', 'Claims', 'Cops NB','Cops','Finops')\r\n"
						+ "       AND NOT EXISTS (\r\n" + "           SELECT 1\r\n"
						+ "           FROM [payout].[dbo].[cheque_reprocessing_revalidation] cr\r\n"
						+ "           WHERE cr.callid = c.callid \r\n" + "       );\r\n" + "");

		jdbctemplate.update(
				"delete from [payout].[dbo].[cheque_reprocessing_revalidation] where callcategory='InternalTrackin' and callsource='Finops' and recvdby like '%IPRU%'");

		jdbctemplate.update(
				"UPDATE [cheque_reprocessing_revalidation] SET recvddatedateformat =FORMAT( CONVERT(datetime, recvddatedateformat, 100),'dd-MM-yyyy') WHERE TRY_CONVERT(datetime, recvddatedateformat, 100) IS NOT NULL");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set dataEntryflag='Y' where callsource IN ('Claims', 'Cops NB' ,'Cops','Finops')");

		jdbctemplate.update(
				"delete from [payout].[dbo].[cheque_reprocessing_revalidation] where callcategory='InternalTrackin' and callsource='Finops' and recvdby like '%IPRU%'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set assignTo='15051018' where assignTo is null and dataEntryflag is null");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET currentdate = CONVERT(varchar, GETDATE(), 105) WHERE currentdate IS NULL");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set days=DATEDIFF(day, CONVERT(DATE, recvddatedateformat, 103), CONVERT(DATE, GETDATE(), 103))");
		jdbctemplate.update(
				"update a set a.[ageing] = b.AgeingTat from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[ChequeAgeing] b where a.days=b.Ageing");

		jdbctemplate.update("update [payout].[dbo].[cheque_reprocessing_revalidation] set ageing='>10' where days>10");

		jdbctemplate.update(
				"update a set  a.mapflag='CNC' from [payout].[dbo].[cheque_reprocessing_revalidation] a, [payout].[dbo].[cncfile] b where a.policyno=b.policyno and a.mapflag is null");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Ownershhip='PRODATA',Status =concat('Fresh Case WIP_',currentdate ) where callsource in ('CSU-Fin Tran','Branch','Call Center','CSU-Corres','IT','Finops') and DataEntryFlag is null");

		jdbctemplate.update(
				"update  a set  a.holdflag='N'  from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[holdfile] b  \r\n"
						+ "where a.policyno!=b.[contract no]");

		jdbctemplate.update(
				"update a set a.holdflag='Y', a.HoldCallId=b.[call id],a.HoldCallDesc=b.calldesc,a.holdReason=b.source,\r\n"
						+ "a.holdowner=b.ownership,a.department=b.department from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[holdfile] b  where a.policyno=b.[contract no]");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set holdReason='Risk decline hold' where HoldCallDesc like 'Risk decline%'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='EVC hold' where department='Annuity'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='DOR hold' where department='Bank Recon'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Branch hold' where department='Branch'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='hold' where department='Cops NB'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Hold' where department='CUSTOMER SERVICE & OPS SC'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Risk Declined hold' ,calldesc='Risk Declined hence unclaimed Risk declined call log done' where department='Payout'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='TOF hold' ,calldesc='Other' where department='Payout'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Retention hold' where department='Retention'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Risk hold' where department='Risk Team'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Drisk hold' where department='SERVICE SC'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='Hold' where department='Shared Services'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set holdReason='SPC hold' where department='SPC'");

		jdbctemplate.update(
				"update a set a.[assign id]=b.assigneeid,a.[assign name]=b.assigneename,a.policystatusBO=b.policystatus,a.clientNumber=b.clientnumber,a.[customer fullname]=b.custfullname, a.dateofdeath=b.dateofdeath from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout contract level BO] b where a.policyno=b.contractno");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Indicator='DeathCase'  where dateofdeath is not null and dateofdeath!=''");

//		jdbctemplate.update(
//				"update a set a.prn=b.prn,a.origamount=b.origamount,a.procind=b.procind,a.paymentreason=b.paymentreason, a.paymentdate=b.paymentdate from  [payout].[dbo].[cheque_reprocessing_revalidation]  a ,[payout].[dbo].[prn_reqiure] b  \r\n"
//						+ "where a.policyno=b.contractnumber and  b.procind='PR' and b.paytype='1'");

		jdbctemplate.update("UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]\r\n" + "SET\r\n"
				+ "    prn = tot.prn,\r\n" + "    origamount = tot.origamount,\r\n" + "    procind = tot.procind,\r\n"
				+ "    paymentreason = tot.paymentreason,\r\n" + "    paymentdate = tot.paymentdate\r\n" + "FROM\r\n"
				+ "    (\r\n" + "        SELECT\r\n" + "            MAX(prn) AS prn,\r\n"
				+ "            contractnumber,\r\n" + "            origamount,\r\n" + "            procind,\r\n"
				+ "            paymentreason,\r\n" + "            paymentdate\r\n" + "        FROM\r\n"
				+ "            prn_reqiure\r\n" + "        WHERE\r\n" + "            procind = 'PR' AND\r\n"
				+ "            paytype = '1' AND\r\n"
				+ "			paymentdate > FORMAT(DATEADD(DAY,-90,GETDATE()),'yyyyMMdd')\r\n" + "        GROUP BY\r\n"
				+ "            contractnumber,\r\n" + "            origamount,\r\n" + "            procind,\r\n"
				+ "            paymentreason,\r\n" + "            paymentdate\r\n" + "    ) tot\r\n" + "WHERE\r\n"
				+ "    [payout].[dbo].[cheque_reprocessing_revalidation].policyno = tot.contractnumber;");

//		jdbctemplate.update(
//				"update a set a.prn=b.prn,a.origamount=b.origamount,a.procind=b.procind,a.paymentreason=b.paymentreason, a.paymentdate=b.paymentdate,a.SAScode=b.sacscode,a.SAStype=b.sacstype from  [payout].[dbo].[cheque_reprocessing_revalidation]  a ,[payout].[dbo].[prn_reqiure] b  \r\n"
//						+ "where a.policyno=b.contractnumber and a.procind is null and  b.procind='RC'");

		jdbctemplate.update(
				"update a set a.prn=b.prn,a.origamount=b.origamount,a.procind=b.procind,a.paymentreason=b.paymentreason, a.paymentdate=b.paymentdate,a.SAScode=b.sacscode,a.SAStype=b.sacstype from  [payout].[dbo].[cheque_reprocessing_revalidation]  a ,[payout].[dbo].[prn_reqiure] b  \r\n"
						+ "where a.policyno=b.contractnumber");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set procind='Recon' where  procind='PR'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set procind='Unclaim' where  procind='RC'");
		jdbctemplate.update(
				"update a set a.chequeNo=b.ChequeNo,a.ReconStatus=b.ReconStatus,a.oldPrnRecon=b.PaymentRequestNoPRN from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_ReconTeamReplyCheque] b where \r\n"
						+ "a.callid=b.callId");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set chequeNo=Null  where chequeNo='#N/A'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set Status2='Open' where ReconStatus='Open' and chequeNo is not null ");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='ReconsilePull' where ReconStatus!='Open' and chequeNo is not null and ChequeReconcileflag is null");
		jdbctemplate.update(
				"update a set a.sparcPrn=b.PRNNo from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[tbl_SparcCheque] b where a.policyno=b.POLICYNO");
		jdbctemplate.update(
				"update  a set a.trueFalse='False' ,a.status='PRN Pullout',a.current_status='PRN Pullout' from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_SparcCheque] b where a.policyno=b.POLICYNO and a.prn!=b.PRNNo and b.PRNNo not in ('NULL')");
		jdbctemplate.update(
				"update a set a.trueFalse='True' from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_SparcCheque] b where a.policyno=b.POLICYNO and a.prn=b.PRNNo");
		jdbctemplate.update(
				"update a set a.Srcebus=b.Srcebus   from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_MwpaQuery2] b where a.policyno=b.Contract");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set Indicator='MWPA' where Srcebus='MW'");
		jdbctemplate.update(
				"update a set a.ClntnumMWPA=b.Clntnum from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_MWPAReport5] b where a.Indicator='MWPA'  and a.policyno=b.Chdrnum");
		jdbctemplate.update(
				"update a  set a.[MWPAName]=b.CustFullName from [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_MWPAReport6] b where a.ClntnumMWPA=b.ClientNumber");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]   set status='MWPA Pull' ,current_status='MWPA Pull'  where  Indicator='MWPA' and (ClntnumMWPA!=clientNumber or [customer fullname] is null) and chequeMWPAflag  is null");
		jdbctemplate.update(
				"update a set a.trnvalue1=b.trnvalue1,a.[trnvalue2]=b.trnvalue2,a.trnvalue3=b.trnvalue3,a.trnvalue4=b.trnvalue4,a.trnvalue5=b.trnvalue5,a.trn_No1=b.trn_no1,a.trn_No2=b.trn_no2,\r\n"
						+ "a.trn_No3=b.trn_no3,a.trn_No4=b.trn_no4,a.trn_No5=b.trn_no5,a.Amt1=b.amt1,a.Amt2=b.amt2,a.Amt3=b.amt3,a.Amt4=b.amt4,a.Amt5=b.amt5,a.ScwfFlag='Y',a.Status2='SCWF' \r\n"
						+ "from  [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_scwf] b  where a.policyno=b.Contract and (b.trn_No1 is not null and b.trn_no1!='') ");
		jdbctemplate.update(
				"update a set a.trnvalue1=b.trnvalue1,a.[trnvalue2]=b.trnvalue2,a.trnvalue3=b.trnvalue3,a.trnvalue4=b.trnvalue4,a.trnvalue5=b.trnvalue5,a.trn_No1=b.trn_no1,a.trn_No2=b.trn_no2,\r\n"
						+ "a.trn_No3=b.trn_no3,a.trn_No4=b.trn_no4,a.trn_No5=b.trn_no5,a.Amt1=b.amt1,a.Amt2=b.amt2,a.Amt3=b.amt3,a.Amt4=b.amt4,a.Amt5=b.amt5,a.StaleFlag='Y',Status2='STALE'\r\n"
						+ "from  [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_stale] b  where a.policyno=b.Contract and (b.trn_No1 is not null and b.trn_no1!='')");

		jdbctemplate.update(
				"update a set a.trnvalue1=b.trnvalue1,a.[trnvalue2]=b.trnvalue2,a.trnvalue3=b.trnvalue3,a.trnvalue4=b.trnvalue4,a.trnvalue5=b.trnvalue5,a.trn_No1=b.trn_no1,a.trn_No2=b.trn_no2,\r\n"
						+ "a.trn_No3=b.trn_no3,a.trn_No4=b.trn_no4,a.trn_No5=b.trn_no5,a.Amt1=b.amt1,a.Amt2=b.amt2,a.Amt3=b.amt3,a.Amt4=b.amt4,a.Amt5=b.amt5,a.UnclaimFlag='Y',Status2='UNCLAIM'\r\n"
						+ "from  [payout].[dbo].[cheque_reprocessing_revalidation]  a,[payout].[dbo].[tbl_UmclaimCheque] b  where a.policyno=b.Contract and (b.trn_No1 is not null and b.trn_no1!='')");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set MultiTransFlag='Y', current_status='MultiTransPull',status='MultiTransPull' where ScwfFlag='Y' and (UnclaimFlag='Y' or StaleFlag='Y')");

		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation]  set Status2='Stale' where StaleFlag='Y' and (multiTransflag is  null or multiTransflag='N') and Status2 is null");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation]  SET amount = COALESCE(CONVERT(float, amt1), 0) +COALESCE(CONVERT(float, amt2), 0) +COALESCE(CONVERT(float, amt3), 0) +COALESCE(CONVERT(float, amt4), 0) +COALESCE(CONVERT(float, amt5), 0)");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set Status2='SCWF OK',Status='SCWF Rversal',Ownershhip='PRODATA' where   ScwfFlag='Y' and  (multiTransflag is  null or multiTransflag='N')   and Amount<5000 and Amount!='0'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set Status2='SCWF', Status='Irisk Decision Pending',current_status='Irisk Decision Pending' ,Ownershhip='IPRU' where ScwfFlag='Y' and (multiTransflag is  null or multiTransflag='N') and OneRupeeFlag='Y' and holdflag='N' and Amount>=5000 ");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Only send for unclaimed Reinstatment', Status2='Unclaim' where UnclaimFlag='Y' and (multiTransflag is  null or multiTransflag='N')  and Amount <=25000");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Only send for unclaimed Reinstatment', Status2='Unclaim' where UnclaimFlag='Y' and (multiTransflag is  null or multiTransflag='N') and callsource in ('Claims','Cops NB')");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Awaiting drisk decision',Ownershhip='IPRU' ,Status2='Unclaim' where UnclaimFlag='Y' and (multiTransflag is  null or multiTransflag='N')   and trn_No1!='' and Amount >=25000 and days<=4 and holdflag='N' and OneRupeeFlag='Y'");

		
		jdbctemplate.update(
				"update cheque_reprocessing_revalidation set Status2='Stale', status='Awaiting drisk decision',Ownershhip='IPRU' where days<=2 and holdflag='N' and OneRupeeFlag='Y'and StaleFlag='Y' and Amount >=50000");

		jdbctemplate.update(
				"update a set a.chequeNo=b.ChequeNo,a.chequeDate=b.PAYDATE,a.Amount=b.PaymentAmount  from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[tbl_totcheque]  b where a.prn=b.PRNNo");

//		jdbctemplate.update(
//				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Awaiting drisk decision' ,Status2='Unclaim' where UnclaimFlag='Y' and OneRupeeFlag='Y' and  (multiTransflag is  null or multiTransflag='N')  and trn_No1!='' and Amount >=25000 and days<=4");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET status = CONCAT('To be sent to unclaimed_',currentdate),Ownershhip='PRODATA' WHERE UnclaimFlag = 'Y' and (multiTransflag is  null or multiTransflag='N')  AND Amt1 != '' AND Amount < 25000 and holdflag='N' and OneRupeeFlag='Y'");

		// jdbctemplate.update(
//				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET status = CONCAT('To be sent to unclaimed_',currentdate) WHERE UnclaimFlag = 'Y' and (multiTransflag is  null or multiTransflag='N')  AND Amt1 != '' AND ((Amount >= 25000 AND days > 4) OR Amount < 25000) and holdflag='N' and OneRupeeFlag='Y'");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET status = CONCAT('To be sent to unclaimed_',currentdate),Ownershhip='PRODATA' WHERE  callsource='Claims' and calldesc='Unclaimed Amount Reinstatement Required'");
		// jdbctemplate.update(
//				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set status= CONCAT('To be send Stop Payment_',currentdate) where Status2='Open' and holdflag='N' and OneRupeeFlag='Y'");
		jdbctemplate.update(
				"update a set  a.OneRsRemark=b.Remark2 from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[tbl_ChequeOneRs]  b where a.AccountNo=b.BANKACCKEY");

		// new query added

		// jdbctemplate.update(
//				"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Waiting For payment Creation', OneRupeeFlag='Y' ,  OneRsCreditRemark='OK' ,OneRsCheckingName='As per docs_Sarvesh' where OneRsRemark in ('OK TO PROCESS','Ok To Process OneRS','OK TO PROCESS BANK PROOF AND KYC','OK TO PROCESS BANK PROOF AND KYC')");
//		jdbctemplate.update(
//				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Discflag='Y' where OneRsRemark Not in ('Ok To Process OneRS','OK TO PROCESS')");
//		
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Waiting For payment Creation', OneRupeeFlag='Y' ,  OneRsCreditRemark='OK' ,OneRsCheckingName='As per docs_Sarvesh' where OneRsRemark  like '%OK TO PROCESS%'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Discflag='Y' where OneRsRemark Not like '%OK TO PROCESS%'");

		jdbctemplate.update(
				"update [cheque_reprocessing_revalidation]   set Discflag='N',OneRupeeFlag='Y' , OneRsCreditRemark='OK',DiscrepancyTag=''  where OvdDocument like '%ok to proc%'");

		jdbctemplate.update(
				"update a set a.DiscrepancyTag=b.Reason from [cheque_reprocessing_revalidation] a,[payout].[dbo].[tbl_chequeAssignCheckResol] b  where a.policyno=b.PolicyNo\r\n"
						+ " and b.Remark not  like '%ok to proc%'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set status= CONCAT('To be send Stop Payment_',currentdate) , Ownershhip='PRODATA' where Status2='Open' and holdflag='N' and OneRupeeFlag='Y'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status = CONCAT('To be sent to unclaimed_',currentdate),DiscrepancyTag='Only Unclaimed',Ownershhip='PRODATA' where ScwfFlag is null and StaleFlag is null and UnclaimFlag is null and ReconStatus is null and  callsource in ('Claims','Cops NB')");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status= CONCAT('To be send Stop Payment_',currentdate),DiscrepancyTag='Only Stop',Ownershhip='PRODATA'  where ScwfFlag is null and StaleFlag is null and UnclaimFlag is null and ReconStatus='Open'  and callsource in ('Claims','Cops NB')");

		jdbctemplate.update(
				"update a set a.CallCloseDate=b.CallCloseDate,a.KeyNo=b.KeyNo,a.ScwfFlag='Y' from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[ChequeScwfConfirmation] b where a.policyno=b.PolicyNo");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Status2='SCWF' where CallCloseDate='OK To Process'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set status='Call closed' ,Reason= concat('IRisk Discesion decline Refer_',KeyNo) where CallCloseDate='Decline'");
		jdbctemplate.update(
				"update a set a.RepatRemark=b.Remark,a.DiscrepancyTag=b.Reason from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[ChequeRepatStatus] b where a.policyno=b.PolicyNo");

		jdbctemplate.update(
				"update [cheque_reprocessing_revalidation] set RepatAlert=RepatRemark WHERE LTRIM(RTRIM(RepatRemark)) LIKE 'Ok For Repat%'");

		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set  status='Repat Pull',current_status='Repat Pull' where  RepatRemark='Ok For Repat/Split Payment' and ChequeRepatFlag  is null");
		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set status='Unclaim Pull',current_status='Uncalim Pull' where  UnclaimFlag = 'Y' AND Amt1 != '' and holdflag='N'and OneRupeeFlag='Y' AND ((Amount >= 25000 AND days > 4) OR Amount < 25000) ");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set  Discflag='Y',current_status='Discrpancy' where DiscrepancyTag is not null and RepatRemark='Not Ok For Repat'");

		jdbctemplate.update(
				"update a set a.subgroup=b.subgroup,a.assignee=b.assignee,a.groupname=b.groupname  from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[ChequeGokur] b where a.location1=b.location");

		jdbctemplate.update(
				"update a set a.AssignmentResolveFlag='Y',a.Discflag='N'  from [payout].[dbo].[cheque_reprocessing_revalidation] a ,[payout].[dbo].[ChequeAssignToMe] b where a.policyno=b.PolicyNo and a.Discflag='Y'"); // assign
																																																							// to
																																																							// me
		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set status='Waiting For 1rs Output',Ownershhip='PRODATA',current_status='Waiting For 1rs Output' where DataEntryFlag='Y' and Discflag='N' and OneRupeeFlag is null");
		// file

		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set status='Assigned to branch',Ownershhip='IPRU',current_status='Assigned to Branch' where Discflag= 'Y' and callsource='BRANCH'");

		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set status='Assigned to CSU',Ownershhip='IPRU',current_status='Assigned to CSU' where Discflag= 'Y'  and callsource!='BRANCH'");

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] SET status = REPLACE(status, ',', '') WHERE status LIKE '%,%'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Reqntype='5' where paymentMode='Direct Credit'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Reqntype='B' where paymentMode='NEFT'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Reqntype='F' where paymentMode='Direct Credit-NRE'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Reqntype='G' where paymentMode='NEFT-NRE'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set Reqntype='1' where paymentMode='Cheque'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Payment Creation Pending', Ownershhip='PRODATA'  where OneRsCreditRemark='OK' and OneRsCheckingName='As per docs_Sarvesh' and holdflag='N' and Status2='Stale' and  Amount < 50000");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Payment Creation Pending', Ownershhip='PRODATA'  where OneRsCreditRemark='OK' and OneRsCheckingName='As per docs_Sarvesh' and holdflag='N' and Status2='Stale' and  Amount >=50000 and days>2");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Payment Creation Pending', Ownershhip='PRODATA' where DataEntryFlag='Y' and OneRupeeFlag='Y' and  holdflag='N'  and ScwfFlag is null and StaleFlag is null and UnclaimFlag is null and MultiTransFlag='N'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Policy on hold', Ownershhip='IPRU'  where OneRupeeFlag='Y' and holdflag='Y'");
		jdbctemplate.update(
				"update a set a.DisbursalFinalStatus=b.DISBURSAL_FINAL_STATUS from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[ChequeDisbursal] b where a.BasePrn=b.REQNNO");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Call Closed'  where DisbursalFinalStatus='DISBURSED'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set holdReason='Risk decline hold'  where HoldCallDesc like 'Risk decline%'");
//		jdbctemplate.update(
//				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set status='Assigned to CSU Closure',DiscrepancyTag=CONCAT('Risk decision is decline refer call id ',HoldCallId,'hence close the call') where holdReason='Risk decline hold' and callsource='CSU-Corres'");
//		
//		jdbctemplate.update(
//				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set status='Call Closed',DiscrepancyTag=CONCAT('Risk decision is decline refer call id ',HoldCallId,'hence close the call') where holdReason='Risk decline hold' and callsource!='CSU-Corres'");
//	

		jdbctemplate.update(
				"update a set a.status= CONCAT('Payment Process Done_',currentdate),a.BasePrn=b.prn from  [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[chequePRNUpload] b where a.policyno=b.policyno");

		jdbctemplate.update(
				"update  [payout].[dbo].[cheque_reprocessing_revalidation] set DiscrepancyTag=OneRsRemark where OneRsRemark Not like '%Ok To Process%' and discflag='Y'");

		jdbctemplate.update(
				"update a set a.DiscrepancyTag=b.Reason from [cheque_reprocessing_revalidation] a,[payout].[dbo].[tbl_chequeAssignCheckResol] b  where a.policyno=b.PolicyNo\r\n"
						+ " and b.Remark not  like '%ok to proc%'");

		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation] set CallCloseDesc=CONCAT('Payment processed with PRN -',baseprn,'through',paymentMode,'mode and same has been successfully processed',currentdate),CallClosuretype='Query Processed' where status='Call Closed'");
		jdbctemplate.update(
				"update [payout].[dbo].[cheque_reprocessing_revalidation]  set current_status='Call Closed',status='Call Closed' where [payout].[dbo].[cheque_reprocessing_revalidation].callid not in (select callid from cncfile)");

		jdbctemplate.update("INSERT INTO tbl_cheque_reprocessing_revalidationBakup\r\n" + "SELECT * \r\n"
				+ "FROM cheque_reprocessing_revalidation AS source\r\n" + "WHERE NOT EXISTS (\r\n" + "    SELECT 1 \r\n"
				+ "    FROM tbl_cheque_reprocessing_revalidationBakup AS target\r\n"
				+ "    WHERE target.callid = source.callid\r\n" + ");\r\n" + "");

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[ChequeReprocessingCallClose] (InwardDate, RecvdDate, Subtype, Callcategory, CallID,\r\n"
						+ " PolicyNo, CallSource, PolicyStatus, Location1, State, Calldesc, Days, Ageing,TATStatus, Recvdby, Callsourceref, ProductCode, Ownership, Status, Reason,\r\n"
						+ " BasePRN, AccountNo, IFSCCode, NMCode, Mode, ClientNo, Name, AssigneeName,AssigneeID, O_PRN, ChqNo, ChequeDate, PaymentAmount, Status2, PymntReason,\r\n"
						+ " RepatAlert, Rs1CreditRemarks, Rs1CheckingName, Indicator, Hold, HoldCallID,CALLDESC1, Department, current_status,prn) SELECT \r\n"
						+ "  currentdate, recvddatedateformat, subtype, callcategory, callid, policyno,callsource, policystatusBO, location1, state, calldesc, days, ageing,\r\n"
						+ " tatstatus, recvdby, callsourceref, prodcode, Ownershhip, status, DiscrepancyTag,BasePrn, AccountNo, IFSCCode, NMCode, Mode, clientNumber, [customer fullname],\r\n"
						+ " [assign name], [assign id], oldPrnRecon, chequeNo, chequeDate, Amount,Status2, paymentreason, RepatAlert, OneRsCreditRemark, OneRsCheckingName,\r\n"
						+ " Indicator, holdReason, HoldCallId, calldesc, department, current_status,prn FROM [payout].[dbo].[cheque_reprocessing_revalidation] WHERE status = 'Call closed'\r\n"
						+ "  AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[ChequeReprocessingCallClose] WHERE  [payout].[dbo].[ChequeReprocessingCallClose].[CallID] = [payout].[dbo].[cheque_reprocessing_revalidation].[CallID])");

//		jdbctemplate.update(
//				"delete FROM [payout].[dbo].[cheque_reprocessing_revalidation]  WHERE currentdate != CONVERT(varchar, GETDATE(), 105) and  status='Call Closed'");

		jdbctemplate.update(
				"Delete FROM [payout].[dbo].[cheque_reprocessing_revalidation]  WHERE currentdate != CONVERT(varchar, GETDATE(), 105) and  status='Call Closed' and [payout].[dbo].[cheque_reprocessing_revalidation].callid not in (select callid from cncfile)");

//		jdbctemplate.update("");
		return false;

	}

	@Override
	public String saveChequeReconsile(ChequeReprocessingModel chequerepro) {
		// System.out.println(" " + chequerepro.getRemarksBy());
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set ChequeReconcileflag='Y',status=?,oldPrnRecon=?,chequeDate=?,Amount=?,BasePrn=?,ReconsiledRemarkBy=?,Remarks=?,ReconsiledRemarkDate=? where policyno=?";
		jdbctemplate.update(sql, chequerepro.getStatus(), chequerepro.getOldPrnRecon(), chequerepro.getChequeDate(),
				chequerepro.getAmt(), chequerepro.getBasePrn(), chequerepro.getReconsiledRemarkBy(),
				chequerepro.getRemarks(), chequerepro.getReconsiledRemarkDate(), chequerepro.getPolicyNo());
		return sql;
	}

	@Override
	public String saveChequeMwpa(ChequeReprocessingModel chequeMwpa) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set chequeMWPAflag='Y',AccountNo=?,IFSCCode=?,NMCode=?,Mode=?,status=?,Reason=?,Ownershhip=?,MWPARemarkBy=?,MWPARemarkDate=? where policyno=?";
		jdbctemplate.update(sql, chequeMwpa.getAccountNo(), chequeMwpa.getIfscCode(), chequeMwpa.getnMCode(),
				chequeMwpa.getMode(), chequeMwpa.getStatus(), chequeMwpa.getReason(), chequeMwpa.getOwnershhip(),
				chequeMwpa.getmWPARemarkBy(), chequeMwpa.getmWPARemarkDate(), chequeMwpa.getPolicyNo());
		return sql;
	}

	@Override
	public String updateSearchPull(ChequeReprocessingModel chqSearch) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set Amount=?,callSource=?,holdflag=?,OneRupeeFlag=?,status=?,Status2=?,BasePrn=?,oldPrnRecon=?"
				+ ",DiscrepancyTag=?,ageing=?,location1=?,AccountNo=?,IFSCCode=?,Mode=?,[customer fullname]=?,clientNumber=?,[assign name]=?,RemarksBY=?,"
				+ "RemarkDate=? where policyno=? and callid=?";
		jdbctemplate.update(sql, chqSearch.getAmount(), chqSearch.getCallSource(), chqSearch.getHoldFlag(),
				chqSearch.getOneRupeeFlag(), chqSearch.getStatus(), chqSearch.getStatus2(), chqSearch.getBasePrn(),
				chqSearch.getOldPrnRecon(), chqSearch.getDiscrepancyTag(), chqSearch.getAgeing(),
				chqSearch.getLocation1(), chqSearch.getAccountNo(), chqSearch.getIfscCode(), chqSearch.getMode(),
				chqSearch.getCustFullName(), chqSearch.getClientNumber(), chqSearch.getAssigneeName(),
				chqSearch.getRemarksBy(), chqSearch.getRemarkDate(), chqSearch.getPolicyNo(), chqSearch.getCallId());

		return sql;
	}

	@Override
	public String saveChequePrn(ChequeReprocessingModel chequePrn) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation]  set ChequePRNflag='Y',Ownershhip=?,status=?,prn=?,chequeDate=?,Amount=?,paymentreason=?,PrnRemarksBy=?,PrnRemarksDate=? where policyno=?";
		jdbctemplate.update(sql, chequePrn.getOwnershhip(), chequePrn.getStatus(), chequePrn.getPrn(),
				chequePrn.getChequeDate(), chequePrn.getAmount(), chequePrn.getPaymentReason(),
				chequePrn.getPrnRemarksBy(), chequePrn.getPrnRemarksDate(), chequePrn.getPolicyNo());
		return sql;
	}

	@Override
	public String updateMultiTansaction(ChequeReprocessingModel chequemulti) { // save currentstatus also
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation]  set MultiTransFlag='N', Ownershhip=?,status=?,Status2=? ,prn=?,Amount=?,paymentreason=?,MultiTransRemarkBy=?,MultiTransRemarkDate=? where policyno=?";
		jdbctemplate.update(sql, chequemulti.getOwnershhip(), chequemulti.getStatus(), chequemulti.getStatus2(),
				chequemulti.getPrn(), chequemulti.getAmount(), chequemulti.getPaymentReason(),
				chequemulti.getMultiTransRemarkBy(), chequemulti.getMultiTransRemarkDate(), chequemulti.getPolicyNo());
		return sql;
	}

	@Override
	public String updateUnclaim(ChequeReprocessingModel chequeUnclaim) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set status='Payment Creation WIP',Ownershhip='PRODATA',current_status='Payment Creation WIP',UnclaimPullFlag='N',amount=?,Indicator=?,[assign id]=?,paymentreason=?,BasePrn=?, unclaimRemarkBy=?,unclaimRemarkDate=? where policyno=?";
		jdbctemplate.update(sql, chequeUnclaim.getAmount(), chequeUnclaim.getIndicator(), chequeUnclaim.getAssigneeId(),
				chequeUnclaim.getPaymentReason(), chequeUnclaim.getBasePrn(), chequeUnclaim.getUnclaimRemarkBy(),
				chequeUnclaim.getUnclaimRemarkDate(), chequeUnclaim.getPolicyNo());
		return sql;
	}

	@Override
	public String saveDiscrpencyPage(ChequeReprocessingModel Discrp) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation]  set current_status='Discrepancy',Discflag='Y',DataEntryFlag=Y,[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?, NMCode=?,Vaccount=?,BranchName=?,NreNroIndication=?, DiscrepancyRaised=?,clientNumber=?,ChequeCopy=?,Passbook=?,BankStatement=?,Noc=?,LanNo=?,NocDate=?,DiscrpancyRemark=?,DiscrepancyTag=?,discrpancyRemarkby=?,discrpancyRemarkDate=? where policyno=?";
		jdbctemplate.update(sql, Discrp.getCustFullName(), Discrp.getAccountNo(), Discrp.getIfscCode(),
				Discrp.getBankName(), Discrp.getPaymentMode(), Discrp.getnMCode(), Discrp.getVaccount(),
				Discrp.getBranchname(), Discrp.getNreNroIndication(), Discrp.getDiscrepancyRaised(),
				Discrp.getClientNumber(), Discrp.getChequeCopy(), Discrp.getPassbook(), Discrp.getBankStatement(),
				Discrp.getNoc(), Discrp.getLanno(), Discrp.getNocDate(), Discrp.getRemarks(),
				Discrp.getDiscrepancyTag(), Discrp.getDiscrpancyRemarkby(), Discrp.getDiscrpancyRemarkDate(),
				Discrp.getPolicyNo());
		return sql;
	}

	@Override
	public String saveOneRupee(ChequeReprocessingModel Discrp) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation]  set DataEntryFlag='Y', current_status='Re1 Pending',Discflag='N',[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?, NMCode=?,Vaccount=?,BranchName=?,NreNroIndication=?, DiscrepancyRaised=?,clientNumber=?,ChequeCopy=?,Passbook=?,BankStatement=?,Noc=?,LanNo=?,NocDate=?,DiscrpancyRemark=?,DiscrepancyTag=?,discrpancyRemarkby=?,discrpancyRemarkDate=? where policyno=?";
		jdbctemplate.update(sql, Discrp.getCustFullName(), Discrp.getAccountNo(), Discrp.getIfscCode(),
				Discrp.getBankName(), Discrp.getPaymentMode(), Discrp.getnMCode(), Discrp.getVaccount(),
				Discrp.getBranchname(), Discrp.getNreNroIndication(), Discrp.getDiscrepancyRaised(),
				Discrp.getClientNumber(), Discrp.getChequeCopy(), Discrp.getPassbook(), Discrp.getBankStatement(),
				Discrp.getNoc(), Discrp.getLanno(), Discrp.getNocDate(), Discrp.getRemarks(),
				Discrp.getDiscrepancyTag(), Discrp.getDiscrpancyRemarkby(), Discrp.getDiscrpancyRemarkDate(),
				Discrp.getPolicyNo());
		return sql;
	}

	@Override
//	public String saveDis(DiscrepancyModel discrepancy)
	public String saveDis(ChequeReprocessingModel cheque) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y', Discflag='Y',current_status='Discrepancy',Vpolicyno=?,MergeIfsc=?,[customer fullname]=?,AccountNo=?,IFSCCode=?, BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,DiscrepancyTag=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,Noc=?,LanNo=?,NocDate=? where callid=?";
		jdbctemplate.update(sql, cheque.getvPolicyNo(), cheque.getMergeIfsc(), cheque.getCustFullName(),
				cheque.getAccountNo(), cheque.getIfscCode(), cheque.getBankName(), cheque.getPaymentMode(),
				cheque.getnMCode(), cheque.getVaccount(), cheque.getRemarks(), cheque.getDiscrepancyTag(),
				cheque.getBranchname(), cheque.getNreNroIndication(), cheque.getDiscrepancyRaised(),
				cheque.getRemarks(), cheque.getRemarksBy(), cheque.getRemarkDate(), cheque.getChequeCopy(),
				cheque.getPassbook(), cheque.getBankStatement(), cheque.getNoc(), cheque.getLanno(),
				cheque.getNocDate(), cheque.getCallId());
		return sql;
	}

	@Override
	public String saveAssigneeThroughDis(ChequeReprocessingModel cheque) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y', Discflag='Y',AssignmentResolveFlag='N',[customer fullname]=?,AccountNo=?,IFSCCode=?, BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,DiscrepancyTag=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,Noc=?,LanNo=?,NocDate=? where policyno=?";
		jdbctemplate.update(sql, cheque.getCustFullName(), cheque.getAccountNo(), cheque.getIfscCode(),
				cheque.getBankName(), cheque.getPaymentMode(), cheque.getnMCode(), cheque.getVaccount(),
				cheque.getRemarks(), cheque.getDiscrepancyTag(), cheque.getBranchname(), cheque.getNreNroIndication(),
				cheque.getDiscrepancyRaised(), cheque.getRemarks(), cheque.getRemarksBy(), cheque.getRemarkDate(),
				cheque.getChequeCopy(), cheque.getPassbook(), cheque.getBankStatement(), cheque.getNoc(),
				cheque.getLanno(), cheque.getNocDate(), cheque.getPolicyNo());
		return sql;
	}

//	@Override
//	public String saveRepat(ChequeReprocessingModel cheque) {
//		
//		String sql="UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='N', Discflag='Y',RepatSusAmount=?,RepatNREAmount=?,\r\n"
//				+ "RepatNROAmount=?,Vpolicyno=?,NreNroIndication=?,paymentMode=?,AccountNo=?,Vaccount=?,IFSCCode=?,[customer fullname]=?,\r\n"
//				+ "BankName=?,NMCode=?,BranchName=?,DiscrepancyRaised=?,DiscrepancyTag=?,ChequeCopy=?,Passbook=?,BankStatement=?,RemarksBY=?,\r\n"
//				+ "Remarks=?,RemarkDate=? where policyno=?";
//		jdbctemplate.update(sql,cheque.getRepatSusAmount(),cheque.getRepatNREAmount(),cheque.getRepatNROAmount(),cheque.getvPolicyNo(),
//				cheque.getNreNroIndication(),cheque.getPaymentMode(),cheque.getAccountNo(),cheque.getVaccount(),cheque.getIfscCode(),
//				cheque.getCustFullName(),cheque.getBankName(),cheque.getnMCode(),cheque.getBranchname(),cheque.getDiscrepancyRaised(),
//				cheque.getDiscrepancyTag(),cheque.getChequeCopy(),cheque.getPassbook(),cheque.getBankStatement(),cheque.getRemarksBy(),
//				cheque.getRemarks(),cheque.getRemarkDate(),cheque.getPolicyNo());
//		return sql;
//	}

	@Override
	public String updateReserveDe(ChequeReprocessingModel chequede) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',DEReserveFlag='Y',current_status='Reserved Pool',ReservePoolDE=?,Vpolicyno=?,[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=? ,Mode=? ,Noc=?,LanNo=?,NocDate=? where callid=?";
		jdbctemplate.update(sql, chequede.getReservedPool(), chequede.getvPolicyNo(), chequede.getCustFullName(),
				chequede.getAccountNo(), chequede.getIfscCode(), chequede.getBankName(), chequede.getPaymentMode(),
				chequede.getnMCode(), chequede.getVaccount(), chequede.getRemarks(), chequede.getBranchname(),
				chequede.getNreNroIndication(), chequede.getDiscrepancyRaised(), chequede.getRemarks(),
				chequede.getRemarksBy(), chequede.getRemarkDate(), chequede.getChequeCopy(), chequede.getPassbook(),
				chequede.getBankStatement(), chequede.getMode(), chequede.getNoc(), chequede.getLanno(),
				chequede.getNocDate(), chequede.getCallId());
		return sql;
	}

	@Override
	public String updateOneRupee(ChequeReprocessingModel chequede) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',Discflag='N',current_status='Re1 Pending',Instructions=?,Vpolicyno=?,MergeIfsc=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,Noc=?,LanNo=?,NocDate=? where callid=?";
		jdbctemplate.update(sql, chequede.getInstructions(), chequede.getvPolicyNo(), chequede.getMergeIfsc(),
				chequede.getAccountNo(), chequede.getIfscCode(), chequede.getBankName(), chequede.getPaymentMode(),
				chequede.getnMCode(), chequede.getVaccount(), chequede.getRemarks(), chequede.getBranchname(),
				chequede.getNreNroIndication(), chequede.getDiscrepancyRaised(), chequede.getRemarks(),
				chequede.getRemarksBy(), chequede.getRemarkDate(), chequede.getChequeCopy(), chequede.getPassbook(),
				chequede.getBankStatement(), chequede.getNoc(), chequede.getLanno(), chequede.getNocDate(),
				chequede.getCallId());
		return sql;
	}

	@Override
	public String updateRepatOneRuee(ChequeReprocessingModel chequede) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',Discflag='N',ChequeRepatFlag='Y',"
				+ "RepatSusAmount=?,RepatNREAmount=?,RepatNROAmount=?,Noc=?,LanNo=?,NocDate=?,Vpolicyno=?,NreNroIndication=?,"
				+ "paymentMode=?,AccountNo=?,Vaccount=?,IFSCCode=?,[customer fullname]=?,MergeIfsc=?,BankName=?,NMCode=?,"
				+ "BranchName=?,DiscrepancyRaised=?,ChequeCopy=?,Passbook=?,BankStatement=?,DERemark=?,Remarks=?,RemarksBY=?,"
				+ "RemarkDate=? where policyno=?";
//				+ ",NroDeVpolicy=?,DENroNreNroIndication=?,DENropaymentMode=?,DENroAccountNo=?,DENroVaccount=?,DENroIFSCCode=?,DeNroCustomerName=?,"
//				+ "DENroMergeIfsc=?,DENroBankName=?,DENroNMCode=?,DENroBranchName=?,DENroDiscrepancyRaised=?,DENroChequeCopy=?,DENroPassbook=?,DENroBankStatement=?,DeNroRemarks=?, where policyno=?";
//		
		jdbctemplate.update(sql, chequede.getRepatSusAmount(), chequede.getRepatNREAmount(),
				chequede.getRepatNROAmount(), chequede.getNoc(), chequede.getLanno(), chequede.getNocDate(),
				chequede.getvPolicyNo(), chequede.getNreNroIndication(), chequede.getPaymentMode(),
				chequede.getAccountNo(), chequede.getVaccount(), chequede.getIfscCode(), chequede.getCustFullName(),
				chequede.getMergeIfsc(), chequede.getBankName(), chequede.getnMCode(), chequede.getBranchname(),
				chequede.getDiscrepancyRaised(), chequede.getChequeCopy(), chequede.getPassbook(),
				chequede.getBankStatement(), chequede.getdERemark(), chequede.getRemarks(), chequede.getRemarksBy(),
				chequede.getRemarkDate(), chequede.getPolicyNo());
//				chequede.getdENroNreNroIndication(),chequede.getdENropaymentMode(),chequede.getdENroAccountNo(),chequede.getdENroVaccount(),
//				chequede.getdENroIFSCCode(),chequede.getDeNroCustomerName(),chequede.getdENroMergeIfsc(),chequede.getdENroBankName(),chequede.getdENroNMCode(),chequede.getdENroBranchName(),
//				chequede.getdENroDiscrepancyRaised(),chequede.getdENroChequeCopy(),chequede.getdENroPassbook(),chequede.getdENroBankStatement(),
//	            chequede.getDeNroRemarks(),chequede.getPolicyNo(),chequede.getNroDeVpolicy());
//		
		return sql;
	}

	@Override
	public String updateAssigneeResolveOneRuee(ChequeReprocessingModel chequede) {
		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',Discflag='N',AssignmentResolveFlag='N',[customer fullname]=?,AccountNo=?,IFSCCode=?,BankName=?,paymentMode=?,NMCode=?,Vaccount=?,DERemark=?,BranchName=?,NreNroIndication=?,DiscrepancyRaised=?,Remarks=?,AssigneeResolveRemarkBy=?,AssigneeResolveRemarkdate=?,ChequeCopy=?,Passbook=?,BankStatement=?,Mode=? ,Noc=?,LanNo=?,NocDate=? where policyno=?";
		jdbctemplate.update(sql, chequede.getCustFullName(), chequede.getAccountNo(), chequede.getIfscCode(),
				chequede.getBankName(), chequede.getPaymentMode(), chequede.getnMCode(), chequede.getVaccount(),
				chequede.getRemarks(), chequede.getBranchname(), chequede.getNreNroIndication(),
				chequede.getDiscrepancyRaised(), chequede.getRemarks(), chequede.getAssigneeResolveRemarkBy(),
				chequede.getAssigneeResolveRemarkdate(), chequede.getChequeCopy(), chequede.getPassbook(),
				chequede.getBankStatement(), chequede.getMode(), chequede.getNoc(), chequede.getLanno(),
				chequede.getNocDate(), chequede.getPolicyNo());
		return sql;
	}

	@Override
	public String saveRepat(ChequeReprocessingModel cheque) {

		String sql = "UPDATE [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='N', Discflag='Y', ChequeRepatFlag='Y',RepatSusAmount=?,RepatNREAmount=?,"
				+ "RepatNROAmount=?,Vpolicyno=?,NreNroIndication=?,paymentMode=?,AccountNo=?,Vaccount=?,IFSCCode=?,[customer fullname]=?,"
				+ "BankName=?,NMCode=?,BranchName=?,DiscrepancyRaised=?,ChequeCopy=?,Passbook=?,BankStatement=?,RemarksBY=?,"
				+ "Remarks=?,RemarkDate=?,DiscrepancyTag=? where policyno=?";
		jdbctemplate.update(sql, cheque.getRepatSusAmount(), cheque.getRepatNREAmount(), cheque.getRepatNROAmount(),
				cheque.getvPolicyNo(), cheque.getNreNroIndication(), cheque.getPaymentMode(), cheque.getAccountNo(),
				cheque.getVaccount(), cheque.getIfscCode(), cheque.getCustFullName(), cheque.getBankName(),
				cheque.getnMCode(), cheque.getBranchname(), cheque.getDiscrepancyRaised(), cheque.getChequeCopy(),
				cheque.getPassbook(), cheque.getBankStatement(), cheque.getRemarksBy(), cheque.getRemarks(),
				cheque.getRemarkDate(), cheque.getDiscrepancyTag(), cheque.getPolicyNo());
		return sql;
	}

	@Override
	public String updateRepatAddDtailOneRupee(ChequeReprocessingModel chequeaddDetail) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='Y',repatdisc='N',NroDeVpolicy=?,DENroNreNroIndication=?,"
				+ "DENropaymentMode=?,DENroAccountNo=?,DENroVaccount=?,DENroIFSCCode=?,DeNroCustomerName=?,DENroMergeIfsc=?,DENroBankName=?,DENroNMCode=?,"
				+ "DENroBranchName=?,DENroDiscrepancyRaised=?,DENroChequeCopy=?,DENroPassbook=?,DENroBankStatement=?,DeNroRemarks=?,DENroNOc=?,DENroLanNO=?,"
				+ "DENroNocDate=? where policyno=?";
		jdbctemplate.update(sql, chequeaddDetail.getNroDeVpolicy(), chequeaddDetail.getdENroNreNroIndication(),
				chequeaddDetail.getdENropaymentMode(), chequeaddDetail.getdENroAccountNo(),
				chequeaddDetail.getdENroVaccount(), chequeaddDetail.getdENroIFSCCode(),
				chequeaddDetail.getDeNroCustomerName(), chequeaddDetail.getdENroMergeIfsc(),
				chequeaddDetail.getdENroBankName(), chequeaddDetail.getdENroNMCode(),
				chequeaddDetail.getdENroBranchName(), chequeaddDetail.getdENroDiscrepancyRaised(),
				chequeaddDetail.getdENroChequeCopy(), chequeaddDetail.getdENroPassbook(),
				chequeaddDetail.getdENroBankStatement(), chequeaddDetail.getDeNroRemarks(),
				chequeaddDetail.getdENroNOc(), chequeaddDetail.getdENroLanNO(), chequeaddDetail.getdENroNocDate(),
				chequeaddDetail.getPolicyNo());

		return sql;
	}

	@Override
	public String saveRepatNRo(ChequeReprocessingModel cheque) {

		String sql = "update [payout].[dbo].[cheque_reprocessing_revalidation] set DataEntryFlag='N',repatdisc='Y',NroDeVpolicy=?,DENroNreNroIndication=?,\r\n"
				+ " DENropaymentMode=?,DENroAccountNo=?,DENroVaccount=?,DENroIFSCCode=?,DeNroCustomerName=?,DENroBankName=?,DENroNMCode=?,\r\n"
				+ " DENroDiscrepancyRaised=?,DENroDiscrepancyTag=?,DENroChequeCopy=?,DENroPassbook=?,DENroBankStatement=?,DeNroRemarks=? where policyno=?";
		jdbctemplate.update(sql, cheque.getNroDeVpolicy(), cheque.getdENroNreNroIndication(),
				cheque.getdENropaymentMode(), cheque.getdENroAccountNo(), cheque.getdENroVaccount(),
				cheque.getdENroIFSCCode(), cheque.getDeNroCustomerName(), cheque.getdENroBankName(),
				cheque.getdENroNMCode(), cheque.getdENroDiscrepancyRaised(), cheque.getdENroDiscrepancyTag(),
				cheque.getdENroChequeCopy(), cheque.getdENroPassbook(), cheque.getdENroBankStatement(),
				cheque.getDeNroRemarks(), cheque.getPolicyNo());
		return sql;
	}

	@Override
	public List<String> fetchMWPAtag() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeDataEntryModel> fetchvalue(String ifscCode) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean exportUserCount(String fileName) {

		// System.out.println("in exportUserCount...........");
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[DataReport](?) }");
			cs.setString(1, fileName);

			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	@Override
	public List<UserModel> ChequefetchUserName() {
		return jdbctemplate.query(
				"select [employeeId],[userName] from [UserManagement].[dbo].[ManageUser] where processName='Sampling'",
				new ResultSetExtractor<List<UserModel>>() {

					@Override
					public List<UserModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
						List<UserModel> studentList = new ArrayList<UserModel>();
						while (rs.next()) {
							UserModel student = new UserModel(rs.getString(1), null, null, rs.getString(2), null, null);
							studentList.add(student);
						}
						return studentList;
					}

				});
	}

	@Override
	public boolean uploadDisbursalSpool(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ChequeDisbursaSpool](?) }"); // store
																											// procedure
																											// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;

	}


	
	
//	@Override
//	public List<ChequeReprocessingModel> dataEntryDone(String startdate, String enddate) {
//		// TODO Auto-generated method stub
//		return null;
//	}

//	@Override
//	public String updateChequeReconsile(String policyNo) {
//		
//		jdbctemplate.update("");
//		return null;
//	}

}
