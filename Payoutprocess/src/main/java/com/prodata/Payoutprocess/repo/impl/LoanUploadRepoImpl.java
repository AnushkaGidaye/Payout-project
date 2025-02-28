package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.LoanReportModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Service
public class LoanUploadRepoImpl implements LoanRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertLoansparrcAssignment(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertLoanContractBo(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<String> LoanfetchFileName() {
		return jdbctemplate.queryForList("select [LoanFileName] from [payout].[dbo].[tbl_LoanFileName] where flag='Y'",
				String.class);
	}

	@Override
	public List<String> LoanfetchDownloadFileName() {
		return jdbctemplate.queryForList("select [FilesName] from [payout].[dbo].[tbl_LoanExportfile] where flag='Y'",
				String.class);
	}

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);
	}

	@Override
	public String updateOneRupee(LoanReprocessingModel loan) {

		String sql = "update [payout].[dbo].[LoanMasterFile] set dataEntryDate=convert(varchar, getdate(), 23),DataEntryFlag='Y',NmCode=?,accountNo=?,ifsc=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,discrepancyRemark=?,nrenro=?,instruction=? where policyno=?";
		jdbctemplate.update(sql, loan.getnMCode(), loan.getAccountNo(), loan.getIfsc(), loan.getDiscrepancyRaised(),
				loan.getRemarks(), loan.getRemarksBY(), loan.getRemarkDate(), loan.getChequeCopy(), loan.getPassbook(),
				loan.getBankStatement(), loan.getDiscrepancyRemark(), loan.getNreNroIndication(),
				loan.getInstructions(), loan.getPolicyno());

		jdbctemplate.update(
				"update [payout].[dbo].[LoanMasterFile] set ifsc='ICIC0000001' where NmCode='000229000' and (ifsc is null or ifsc='')");

		return sql;
	}

	@Override
	public String saveDis(LoanReprocessingModel loande) {

		String sql = "update [payout].[dbo].[LoanMasterFile] set dataEntryDate=convert(varchar, getdate(), 23),DataEntryFlag='Y',accountNo=?,ifsc=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,discrepancyRemark=?,NmCode=?,nrenro=?,instruction=? where policyno=?";
		jdbctemplate.update(sql, loande.getAccountNo(), loande.getIfsc(), loande.getDiscrepancyRaised(),
				loande.getRemarks(), loande.getRemarksBY(), loande.getRemarkDate(), loande.getChequeCopy(),
				loande.getPassbook(), loande.getBankStatement(), loande.getDiscrepancyRemark(), loande.getnMCode(),
				loande.getNreNroIndication(), loande.getInstructions(), loande.getPolicyno());

		jdbctemplate.update(
				"update [payout].[dbo].[LoanMasterFile] set ifsc='ICIC0000001' where NmCode='000229000' and (ifsc is null or ifsc='')");

		return sql;
	}

	@Override
	public List<LoanReprocessingModel> assignmentClosure(String startdate, String enddate) {

		final String query = "select callid,'COPS','Finops - Payouts','Finops - Payouts','','PDR',policyno,[customer fullname] from LoanMasterFile where upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<LoanReprocessingModel> LoanMisFinal(String startdate, String enddate) {

		jdbctemplate
				.update("update [payout].[dbo].[LoanMasterFile] set finalRemark='Assigned to SPC' where OneRsflag='Y'");
		jdbctemplate.update(
				"update [payout].[dbo].[LoanMasterFile] set finalRemark='Awaiting for 1 RS Authentication' where dataEntryflag='Y' and NameCheckingflag is null");
		jdbctemplate.update(
				"update [payout].[dbo].[LoanMasterFile] set finalRemark='Policy On hold' where OneRsflag is null and dataEntryflag='Y' and finalRemark is null");

		final String query = "select upl_date,policyno,callid,amount,custid,[customer fullname],mode,NmCode,ifsc,accountNo,PRN,finalRemark,discrepancyRemark,* from [payout].[dbo].[LoanMasterFile] where upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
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
	public List<LoanReprocessingModel> payMandateAttPayment(String startdate, String enddate) {

		jdbctemplate.update(
				"update a set a.amount=b.Amt from [payout].[dbo].[LoanMasterFile] a,[payout].[dbo].[tbl_LoanAmount] b where a.policyno=b.policyno");
		jdbctemplate.update(
				"update a set a.NameCheckingflag='Y' from [payout].[dbo].[tbl_LoanNameCheckingStatus] a,[payout].[dbo].[LoanMasterFile] b where a.BANKACCKEY=b.accountNo and (a.Remark_DU='Ok To Process OneRS' or a.Remark_DU='Ok To Process')");
		jdbctemplate.update(
				"update a set a.NameCheckingflag='N' from [payout].[dbo].[LoanMasterFile] a,[payout].[dbo].[tbl_SpaarcAssignmentReportDaily] b where (a.discrepancyRaised=null or a.discrepancyRaised='') and a.NameCheckingflag='Y' and a.callid=b.CallID");
		jdbctemplate.update(
				"update a set a.amount=b.Amt from [payout].[dbo].[tbl_LoanNameCheckingStatus] a,[payout].[dbo].[tbl_LoanAmount] b where a.CHDRNUM=b.policyno and a.amount is null");
		// jdbctemplate.update("update a set a.callid=b.CallID from
		// tbl_LoanNameCheckingStatus a,tbl_SpaarcAssignmentReportDaily b where
		// a.CHDRNUM=b.PolicyNo");
		jdbctemplate.update(
				"update a set a.callid=b.callid from tbl_LoanNameCheckingStatus a,LoanMasterFile b where a.CHDRNUM=b.PolicyNo");

		final String query = "select CHDRNUM,REQNTYPE,'01',BANKKEY,'',BANKACCKEY,'S',BRANCHDESC,amount,'LN','COURIER','',concat('CALL ID-',callid),'00000000','LP','LT',CLNTNUM,'' from tbl_LoanNameCheckingStatus where NameCheckingflag='Y' and amount is not null and uplDate between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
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
	public List<LoanReprocessingModel> PaymentAuthorizationSE06(String startdate, String enddate) {

		final String query = "select recvddatedateformat,ReinstReqstdate,callid,policyno,trn_No1,Amt1,trn_No2,Amt2,trn_No3,Amt3,trn_No4,Amt4,trn_No5,Amt5,upl_name,'','','','','Only send for unclaimed Reinstatment' from [payout].[dbo].[cheque_reprocessing_revalidation] WHERE UnclaimFlag = 'Y' AND Amt1 != '' and holdflag='N'and OneRupeeFlag='Y' AND ((Amount >= 25000 AND days > 4) OR Amount < 25000)  and convert(date,currentdate,105)  between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<LoanReprocessingModel> Re1UploadSampleFile(String startdate, String enddate) {

		final String query = "select policyno,[customer fullname],accountNo,ifsc,custid,concat('Loan_PRODATA_',dataEntryDate) from [payout].[dbo].[LoanMasterFile] where DataEntryFlag is not null and (discrepancyRemark is null or discrepancyRemark='') and dataEntryDate between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<LoanReprocessingModel> SpcAssignment(String startdate, String enddate) {

		final String query = "select callid,'CustomerService','SPC','SPC',discrepancyRemark,'',policyno from [LoanMasterFile] where disremarks='Discrepancy' and upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public String insertLoanOneRs(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertLoanAmount(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertPrnupload(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public boolean executquery() {

		//System.out.println("inn query");
//		jdbctemplate.update("update a set a.Loanflag='Y' from [payout].[dbo].[cncfile] a,[tbl_SpaarcAssignmentReportDaily] b where a.callid=b.CallID and  a.subtype='Loan Issuance'");
		jdbctemplate.update("update [payout].[dbo].[cncfile] set Loanflag='Y' where subtype='Loan Issuance'");
		// jdbctemplate.update("insert into [payout].[dbo].[LoanMasterFile]
		// ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name],[customer
		// fullname],[assign id],[assign name],[Mapp_Flag],[ContactedBy]) (select
		// [callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name],[customer
		// fullname],[assign id],[assign name],[Mapp_Flag],[ContactedBy] from
		// [payout].[dbo].[cncfile] where subtype='Loan Issuance' and Loanflag='Y')");

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[LoanMasterFile] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode], [nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag],[ContactedBy]) SELECT [callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date], [upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag],[ContactedBy] FROM [payout].[dbo].[cncfile] c WHERE c.subtype = 'Loan Issuance' AND c.Loanflag = 'Y' AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[LoanMasterFile] lmf WHERE lmf.callid = c.callid);");
		
		jdbctemplate.update("INSERT INTO [LoanMasterFile] ([callid], [recvddatedateformat], [calltype], [subtype], [callcategory],[policyno], [owner], [applicationno], [committat], [ageing], [callsourceref], [prodcode], [nri], [recvdtime],[upl_date], [upl_name], [customer fullname]) SELECT [CallID], [RecvdDate], [CallType], [SubType], [CallCategory], [PolicyNo], [Owner],[ApplicationNo], [CommitTAT], [AGING], [CallSourceRef], [ProdCode], [NRI], [RecvdTime], [upl_date], [upl_name],[ChannelDescription9] FROM tbl_SpaarcAssignmentReportDaily AS source WHERE [SubType] = 'Loan Issuance' AND NOT EXISTS (SELECT 1 FROM [LoanMasterFile] AS lmf WHERE lmf.[callid] = source.[CallID] and source.SubType='Loan Issuance')");

		jdbctemplate.update(
				"update a set a.[customer fullname]=b.custfullname from [payout].[dbo].[LoanMasterFile] a, [payout].[dbo].[tbl_payoutContractLevelBO] b where a.policyno=b.contractno");
		jdbctemplate.update(
				"update [payout].[dbo].[LoanMasterFile] set assignTo='15051018' where assignTo is null and dataEntryflag is null");

		return false;
	}

	@Override
	public List<LoanReprocessingModel> loanDataEntryExport(String startdate, String enddate) {

		jdbctemplate.update(
				"update LoanMasterFile set Modeupdate='5'  where nrenro='NRO' and Modeupdate is null and ifsc like '%ICIC%'");
		jdbctemplate.update(
				"update LoanMasterFile set Modeupdate='B'  where nrenro='NRO' and Modeupdate is null and ifsc not like '%ICIC%'");
		jdbctemplate.update(
				"update LoanMasterFile set Modeupdate='F'  where nrenro='NRE' and Modeupdate is null and ifsc like '%ICIC%'");
		jdbctemplate.update(
				"update LoanMasterFile set Modeupdate='G'  where nrenro='NRE' and Modeupdate is null and ifsc not like '%ICIC%'");
		jdbctemplate.update(
				"update a set a.clientNumber=b.clientnumber from [payout].[dbo].[LoanMasterFile] a,[payout].[dbo].[tbl_payoutContractLevelBO] b where a.policyno=b.contractno and a.clientNumber is null");

		jdbctemplate.update(
				"update LoanMasterFile set disremarks='Discrepancy' where (discrepancyRemark is not null and discrepancyRemark !='')");

		jdbctemplate.update(
				"update a set a.RemarksBY=b.username from [payout].[dbo].[LoanMasterFile] a,[payout].[dbo].[tbl_user] b where a.RemarksBY=b.[emp id] and a.dataEntryflag is not null");

		jdbctemplate
				.update("update [payout].[dbo].[LoanMasterFile] set Modeupdate='#N/A' where disremarks='Discrepancy'");

		final String query = "select policyno,Modeupdate,'01',NmCode,ifsc,accountNo,'S',[customer fullname],'','','',instruction,callid,'','',clientNumber,'',dataEntryDate,discrepancyRemark,disremarks,'','Loan',RemarksBY,'','','','','',ChequeCopy,Passbook,BankStatement,'' from LoanMasterFile where dataEntryflag='Y' and dataEntryDate between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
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
	public List<UserModel> LoanfetchUserName() {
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
	public List<LoanReprocessingModel> rsAuthenticationfile(String startdate, String enddate) {

		final String query = "select FORMAT(CONVERT(DATE, upl_date), 'yyyyMMdd'),FORMAT(CONVERT(DATE, upl_date), 'yyyyMMdd'),clientNumber,'000000000','','0',Modeupdate,policyno,'','',[customer fullname],'','','','','','','','000000','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','LOAN','','','','','','','','','','','','',AccountNo,ifsc,NMCode,'',[customer fullname],'','','','0.000000000000000','005','','','','','','','','','','','','','','','','','','','' from [payout].[dbo].[LoanMasterFile] where  DataEntryFlag='Y' and (discrepancyRemark is null or discrepancyRemark='') and dataEntryDate between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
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
	public List<UserModel> getUserData() {
		List<UserModel> li = jdbcTemplate.query(
				"select [employeeId],[userName] from [UserManagement].[dbo].[ManageUser] where processName='Sampling'",
				new UserDataRowMapper());
		return li;
	}

	private static class UserDataRowMapper implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("employeeId"));
			user.setUsername(rs.getString("username"));

			return user;
		}
	}

	@Override
	public List<LoanReportModel> getReport(String sdate, String edate, String employee) {

		/*
		 * double countAllocatedTask = jdbctemplate.queryForObject(
		 * "select count(*) as count from LoanMasterFile where dataEntryDate between ? AND ? and assignTo = ?"
		 * , Integer.class, sdate, edate, employee);
		 * 
		 * double countPendingTask = jdbctemplate.queryForObject(
		 * "select count(*) as count from LoanMasterFile where dataEntryDate between ? AND ? and assignTo = ? and dataEntryflag != 'Y'"
		 * , Integer.class, sdate, edate, employee);
		 * 
		 * double completedTask = jdbctemplate.queryForObject(
		 * "select count(*) as count from LoanMasterFile where dataEntryDate between ? AND ? and assignTo = ? and dataEntryflag = 'Y'"
		 * , Integer.class, sdate, edate, employee);
		 */

		//return jdbctemplate.query("select distinct (select count(*) as count from LoanMasterFile where upl_date between ? AND ? and assignTo = ?) as completedTask,(select count(*) as count from LoanMasterFile where upl_date between ? AND ? and assignTo = ? and (dataEntryflag is null or dataEntryflag='')) as pendingtask,(select count(*) as count from LoanMasterFile where upl_date between ? AND ? and assignTo = ? and dataEntryflag='Y') as completedTask,(select distinct assignTo from LoanMasterFile where upl_date BETWEEN ? AND ? and assignTo=?) as username",new reportRowMapper(), sdate, edate, employee, sdate, edate, employee, sdate, edate, employee, sdate, edate, employee);
		return jdbctemplate.query("select distinct (select count(*) as count from LoanMasterFile where upl_date between ? AND ? and assignTo = ?) as completedTask,(select count(*) as count from LoanMasterFile where upl_date between ? AND ? and assignTo = ? and (dataEntryflag is null or dataEntryflag='')) as pendingtask,(select count(*) as count from LoanMasterFile where upl_date between ? AND ? and assignTo = ? and dataEntryflag='Y') as completedTask,(select distinct userName from LoanMasterFile lm inner join [UserManagement].[dbo].[ManageUser] master on lm.assignTo=master.employeeId where upl_date BETWEEN ? AND ? and assignTo=?) as username",new reportRowMapper(), sdate, edate, employee, sdate, edate, employee, sdate, edate, employee, sdate, edate, employee);

//		//System.out.println("getReport" + employee);
//		return jdbcTemplate.query(
//				"select distinct (select count(*) as count from tbl_samplingInput where date BETWEEN ? AND ? and assign_to=? and flag='Y' and FinalRemarkOners='Partial Ok') as partialpending,(select count(*) as count from tbl_samplingInput where date BETWEEN ? AND ? and assign_to=? and flag='Y' and FinalRemarkOners='Need To Check') as needtobecheckpending,(select count(*) as count from tbl_samplingInput where date BETWEEN ? AND ? and assign_to=? and flag='N' and FinalRemarkOners='Partial Ok') as partialDone,(select count(*) as count from tbl_samplingInput where date BETWEEN ? AND ? and assign_to=? and flag='N' and FinalRemarkOners='Need To Check') as needtobecheckdone,(select distinct assign_to from tbl_samplingInput where date BETWEEN ? AND ? and assign_to=?) as username,"
//						+ addtotalcount + " from tbl_samplingInput",
//				new reportRowMapper(), sdate, edate, employee, sdate, edate, employee, sdate, edate, employee, sdate,
//				edate, employee, sdate, edate, employee);

	}

	private static class reportRowMapper implements RowMapper<LoanReportModel> {
		@Override
		public LoanReportModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			LoanReportModel pd = new LoanReportModel();

			pd.setAllocateTask(rs.getString(1));
			pd.setPendingTask(rs.getString(2));
			pd.setCompletedTask(rs.getString(3));
			pd.setUsername(rs.getString(4));


			//System.out.println("productivity report:get report" + pd);
			return pd;
		}
	}

}
