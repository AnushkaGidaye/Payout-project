package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Component
public class ChequeRepoImpl implements ChequeRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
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

		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where callsource in ('Branch','Call Center','CSU-Corres','IT')",
				Integer.class);
		return count;
	}
	// ============================================//cheque Reconcile// count//=========================================

	
	@Override
	public int chequeReconcileCount(HttpSession s) {  
		int count = jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where ReconStatus!='Open' and chequeNo is not null",
				Integer.class);
		return count;
	}
	
	
	

	@Override
	public int chequePrnPullcount(HttpSession s) {  // chequePrn pull count
         int count=jdbctemplate.queryForObject("select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where trueFalse='False'", Integer.class);
		return count;
	}

	
	
	
	@Override
	public int chequeMwpaPullcount(HttpSession s) { // chequeMwpacount
		int count=jdbctemplate.queryForObject("select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] where Indicator='MWPA' and (ClntnumMWPA!=clientNumber or [customer fullname] is null)", Integer.class);
		return count;
	}
	
	// ============================================//count//=========================================

	
	@Override
	public List<Cheque> chequePrnPullCases(HttpSession s) {
		
		List<Cheque> k=jdbctemplate.query("select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation]  where trueFalse='False'", 
				new chequePrnPullCaseRowMapper());
		return k;
		
	}
	
	private static class chequePrnPullCaseRowMapper implements RowMapper<Cheque>{

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
		Cheque cheque=new Cheque();
		cheque.setSrno(rs.getString("srno"));
		cheque.setPolicyno(rs.getString("policyno"));
		cheque.setCallid(rs.getString("callid"));
			return cheque;
		}
		
	}
	
	@Override
	public List<Cheque> chequeCaseList(HttpSession s) { // list ahe jo destop la show hote

		List<Cheque> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,callsource from [payout].[dbo].[cheque_reprocessing_revalidation]  where callsource in ('Branch','Call Center','CSU-Corres','IT')",
				new chequeCaseRowMapper());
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
	public List<Cheque> chequeReconcileCases(HttpSession s) {// this is list which show in reconconcile page 
      List<Cheque> l=jdbctemplate.query("select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,oldPrnRecon,ReconStatus from [payout].[dbo].[cheque_reprocessing_revalidation]  where ReconStatus!='Open' and chequeNo is not null", 
    		  new chequeReconcileRowMapper());
      return l;
	}
	
	
	private static class chequeReconcileRowMapper implements RowMapper<Cheque>{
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
	public List<Cheque> chequeMwpaPullCases(HttpSession s) {
		List<Cheque>l= jdbctemplate.query("select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[cheque_reprocessing_revalidation] where Indicator='MWPA' and (ClntnumMWPA!=clientNumber or [customer fullname] is null)", new chequeMwpaPullRowMapper());
		return l;
	}

	private static class chequeMwpaPullRowMapper implements RowMapper<Cheque>{

		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			
			Cheque cheque=new Cheque();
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
	public List<Cheque> fetchSruPolicy(String policyNo, HttpSession s, String callId) {

//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();

		List<Cheque> l = jdbctemplate.query(
				"select callid,policyno from [payout].[dbo].[cheque_reprocessing_revalidation] where policyno = ? and callid = ? and countif='1' ",
				new ToDoListintenalRowMapper1(), policyNo, callId);
		return l;
	}

	private static class ToDoListintenalRowMapper1 implements RowMapper<Cheque> {
		@Override
		public Cheque mapRow(ResultSet rs, int rowNum) throws SQLException {
			Cheque cheque = new Cheque();
			cheque.setCallid(rs.getString("callid"));
			cheque.setPolicyno(rs.getString("policyno"));
//			assignment.setMailredate(rs.getString("mailrecdate"));
//			assignment.setAssignby(rs.getString("assignedby"));
//			assignment.setClientid(rs.getString("clientid"));
//			assignment.setCustname(rs.getString("clientname"));
//			assignment.setApplicationno(rs.getString("applicationno"));
//			assignment.setNotesbyassignor(rs.getString("notesbyassignor"));
//			assignment.setSubtype(rs.getString("subtype"));
//			assignment.setPolicystatus(rs.getString("policystatus"));
//			assignment.setSuspenseamt(rs.getString("suspenseamount"));
//			assignment.setRemark(rs.getString("remarks"));
//			assignment.setReason(rs.getString("reason"));
//			assignment.setAccountnumber(rs.getString("bankaccno"));
//			assignment.setIfsccode(rs.getString("ifsc"));
//			assignment.setMicrcode(rs.getString("micrcode"));
//			assignment.setMergeifsc(rs.getString("mergeifsc"));
//			assignment.setBankname(rs.getString("bankname"));
//			assignment.setNmcode(rs.getString("nmcode"));
//			assignment.setBranchname(rs.getString("branchname"));
//			assignment.setFinalamt(rs.getString("finalamt"));
//			assignment.setProductcode(rs.getString("productcode"));
//			assignment.setPaymentreason(rs.getString("paymentreason"));
//			assignment.setPaymenttype(rs.getString("paymentype"));
//			assignment.setPrn(rs.getString("prn"));
//			assignment.setHoldCallId(rs.getString("Hold_callId"));
//			assignment.setHoldPolicyNo(rs.getString("Hold_contractNo"));
//			assignment.setHoldSource(rs.getString("Hold_Source"));
//			assignment.setHoldSubtype(rs.getString("Hold_Subtype"));
//			assignment.setHoldOwnerShip(rs.getString("Hold_ownership"));
//			assignment.setHoldDepartment(rs.getString("Hold_Department"));
//			assignment.setId(rs.getString("ID"));

			return cheque;
		}
	}

//	@Override
//	public List<ChequeReprocessingModel> Scwf5kfile(String startdate, String enddate) {
//
////		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  CONVERT (date ,upl_date,105) between '"+ startdate + "' and '" + enddate + "'";
//
//		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  upl_date=(SELECT CAST( GETDATE() AS Date ))";
//
//		System.out.println(" "+query);
//		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
//			@Override
//			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
//				while (rs.next()) {
//					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2), rs.getString(3),
//							rs.getString(4), rs.getString(5),rs.getString(6));
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//	}
//	

//	@Override
//	public List<ChequeReprocessingModel> unclaimReinstatementfile(String startdate, String enddate) {
//
////		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  CONVERT (date ,upl_date,105) between '"+ startdate + "' and '" + enddate + "'";
//
//		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  upl_date=(SELECT CAST( GETDATE() AS Date ))";
//
//		System.out.println(" "+query);
//		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
//			@Override
//			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
//				while (rs.next()) {
//					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2), rs.getString(3),
//							rs.getString(4), rs.getString(5),rs.getString(6),rs.getString(7), rs.getString(8),rs.getString(9),
//							rs.getString(10), rs.getString(11),rs.getString(12));
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//	}

	@Override
	public List<ChequeReprocessingModel> rsAuthenticationfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> paymentAuthorizationfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> paymentCreationfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> staleReversalfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> sCWFReversalfile(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> deathCasefile(String startdate, String enddate) {

//		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  CONVERT (date ,upl_date,105) between '"+ startdate + "' and '" + enddate + "'";

		final String query = "select policyno,clientNumber,[customer fullname],dateOfdeath from [payout].[dbo].[cheque_reprocessing_revalidation] where dateOfdeath != '' and dateOfdeath is not null and currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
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
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChequeReprocessingModel> Scwf5kfile(String startdate, String enddate) {

//		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  CONVERT (date ,upl_date,105) between '"+ startdate + "' and '" + enddate + "'";

		final String query = "select callid, policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation]  where Amount>5000 and currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ChequeReprocessingModel> assigneeAttachedfile(String startdate, String enddate) {

//		final String query = "select callid,policyno,callsource,location1,state,days from [payout].[dbo].[cheque_reprocessing_revalidation] where  CONVERT (date ,upl_date,105) between '"+ startdate + "' and '" + enddate + "'";

		final String query = "select policyno,[assign id],[assign name] from [payout].[dbo].[cheque_reprocessing_revalidation] where  [assign id] is not null and [assign id]!='' and [assign id]!='00161187' and currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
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
		final String query = "select policyno,callid,Ownershhip,status,Reason,Status2,ageing from [payout].[dbo].[cheque_reprocessing_revalidation] where currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> callClosefile(String startdate, String enddate) {
		final String query = "select callid,policyno,callsource,days,ageing,Ownershhip,status,Reason,prn from [payout].[dbo].[cheque_reprocessing_revalidation] where currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> reconTeamfile(String startdate, String enddate) {
		final String query = "select currentdate,callid,prn,chequeDate,'','','','','', from [payout].[dbo].[cheque_reprocessing_revalidation] where procind='Recon' where currentdate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ChequeReprocessingModel>>() {
			@Override
			public List<ChequeReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ChequeReprocessingModel> studentList = new ArrayList<ChequeReprocessingModel>();
				while (rs.next()) {
					ChequeReprocessingModel student = new ChequeReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ChequeReprocessingModel> chequeMisfile(String startdate, String enddate) {

		final String query = "select currentdate,recvddatedateformat,subtype,callcategory,callid,policyno,callsource,policystatusBO,location1,state,calldesc,days,ageing,tatstatus,\r\n"
				+ "recvdby,callsourceref,prodcode,Ownershhip,status,Reason,BasePrn,AccountNo,IFSCCode,NMCode,Mode,clientNumber,[customer fullname],[assign name],\r\n"
				+ "[assign id],prn,chequeNo,chequeDate,Amount,Status2,paymentreason,RepatAlert,OneRsCreditRemark,OneRsCheckingName,Indicator,holdReason,\r\n"
				+ "HoldCallId,calldesc,department from [payout].[dbo].[cheque_reprocessing_revalidation]  where currentdate between '"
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
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	


}
