package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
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

		String sql = "update [payout].[dbo].[LoanMasterFile] set dataEntryDate=convert(varchar, getdate(), 23),DataEntryFlag='Y',NmCode=?,accountNo=?,ifsc=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,discrepancyRemark=?,nrenro=? where policyno=?";
		jdbctemplate.update(sql, loan.getnMCode(), loan.getAccountNo(), loan.getIfsc(), loan.getDiscrepancyRaised(),
				loan.getRemarks(), loan.getRemarksBY(), loan.getRemarkDate(), loan.getChequeCopy(), loan.getPassbook(),
				loan.getBankStatement(), loan.getDiscrepancyRemark(), loan.getNreNroIndication(), loan.getPolicyno());
		return sql;
	}

	@Override
	public String saveDis(LoanReprocessingModel loande) {

		String sql = "update [payout].[dbo].[LoanMasterFile] set dataEntryDate=convert(varchar, getdate(), 23),DataEntryFlag='Y',accountNo=?,ifsc=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,discrepancyRemark=?,NmCode=?,nrenro=? where policyno=?";
		jdbctemplate.update(sql, loande.getAccountNo(), loande.getIfsc(), loande.getDiscrepancyRaised(),
				loande.getRemarks(), loande.getRemarksBY(), loande.getRemarkDate(), loande.getChequeCopy(),
				loande.getPassbook(), loande.getBankStatement(), loande.getDiscrepancyRemark(), loande.getnMCode(),
				loande.getNreNroIndication(), loande.getPolicyno());
		return sql;
	}

	@Override
	public List<LoanReprocessingModel> assignmentClosure(String startdate, String enddate) {

		final String query = "select callid,'COPS','Finops - Payouts','Finops - Payouts','','PDR',policyno,[customer fullname] from LoanMasterFile where upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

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

		System.out.println(" " + query);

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

		final String query = "select CHDRNUM,REQNTYPE,'01',BANKKEY,'',BANKACCKEY,'S',BRANCHDESC,'','LN','COURIER','','','00000000','LP','LT',CLNTNUM,'' from tbl_LoanNameCheckingStatus where NameCheckingflag='Y' and uplDate between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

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

		System.out.println(" " + query);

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

		final String query = "select policyno,[customer fullname],accountNo,ifsc,custid,'Loan' from [payout].[dbo].[LoanMasterFile] where DataEntryFlag is not null and upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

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

		final String query = "select callid,'CustomerService','SPC','SPC',discrepancyRemark,'',policyno from [LoanMasterFile] where OneRsflag='Y' and upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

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
		
		System.out.println("inn query");
		jdbctemplate.update("update a set a.Loanflag='Y' from [payout].[dbo].[cncfile] a,[tbl_SpaarcAssignmentReportDaily] b where a.callid=b.CallID and  a.subtype='Loan Issuance'");
		jdbctemplate.update("insert into [payout].[dbo].[LoanMasterFile]  ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag],[ContactedBy]) (select [callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag],[ContactedBy] from [payout].[dbo].[cncfile] where subtype='Loan Issuance' and Loanflag='Y')");
		jdbctemplate.update("update a set a.[customer fullname]=b.custfullname from [payout].[dbo].[LoanMasterFile] a, [payout].[dbo].[tbl_payoutContractLevelBO] b where a.policyno=b.contractno");

		return false;
	}

	@Override
	public List<LoanReprocessingModel> loanDataEntryExport(String startdate, String enddate) {

		final String query = "select policyno,nrenro,'01',NmCode,ifsc,accountNo,'S',[customer fullname],'','','','','','','','',clientNumber,'' from LoanMasterFile where dataEntryflag='Y' and dataEntryDate between '"+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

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

}
