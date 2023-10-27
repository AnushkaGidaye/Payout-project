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

		String sql = "update [payout].[dbo].[LoanMasterFile] set DataEntryFlag='Y',NmCode=?,accountNo=?,ifsc=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,discrepancyRemark=? where policyno=?";
		jdbctemplate.update(sql,loan.getnMCode(), loan.getAccountNo(), loan.getIfsc(), loan.getDiscrepancyRaised(), loan.getRemarks(),
				loan.getRemarksBY(), loan.getRemarkDate(), loan.getChequeCopy(), loan.getPassbook(),
				loan.getBankStatement(), loan.getDiscrepancyRemark(), loan.getPolicyno());
		return sql;
	}

	@Override
	public String saveDis(LoanReprocessingModel loande) {

		String sql = "update [payout].[dbo].[LoanMasterFile] set DataEntryFlag='Y',accountNo=?,ifsc=?,DiscrepancyRaised=?,Remarks=?,RemarksBY=?,RemarkDate=?,ChequeCopy=?,Passbook=?,BankStatement=?,discrepancyRemark=?,NmCode=? where policyno=?";
		jdbctemplate.update(sql, loande.getAccountNo(), loande.getIfsc(), loande.getDiscrepancyRaised(),
				loande.getRemarks(), loande.getRemarksBY(), loande.getRemarkDate(), loande.getChequeCopy(),
				loande.getPassbook(), loande.getBankStatement(), loande.getDiscrepancyRemark(), loande.getnMCode(),
				loande.getPolicyno());
		return sql;
	}

	@Override
	public List<LoanReprocessingModel> assignmentClosure(String startdate, String enddate) {

//		final String query = "select recvddatedateformat,currentdate,callid,policyno,trn_No1,Amt1,upl_name,'','','','',Remarks from [payout].[dbo].[cheque_reprocessing_revalidation] where mapflag='Unclaim' and Amount <=25000  and currentdate between '"
//				+ startdate + "' and '" + enddate + "'";
		

		final String query = "select callid,'COPS','Finops - Payouts','Finops - Payouts','','PDR' from LoanMasterFile where convert(date,currentdate,105)  between '"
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
	public List<LoanReprocessingModel> LoanMisFinal(String startdate, String enddate) {

//		final String query = "select recvddatedateformat,currentdate,callid,policyno,trn_No1,Amt1,upl_name,'','','','',Remarks from [payout].[dbo].[cheque_reprocessing_revalidation] where mapflag='Unclaim' and Amount <=25000  and currentdate between '"
//				+ startdate + "' and '" + enddate + "'";
		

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
	public List<LoanReprocessingModel> payMandateAttPayment(String startdate, String enddate) {

//		final String query = "select recvddatedateformat,currentdate,callid,policyno,trn_No1,Amt1,upl_name,'','','','',Remarks from [payout].[dbo].[cheque_reprocessing_revalidation] where mapflag='Unclaim' and Amount <=25000  and currentdate between '"
//				+ startdate + "' and '" + enddate + "'";
		

		final String query = "select CHDRNUM,REQNTYPE,'01',BANKKEY,'',BANKACCKEY,'S',BRANCHDESC,'','LN','COURIER','','','00000000','LP','LT',CLNTNUM,'' from tbl_LoanNameCheckingStatus where NameCheckingflag='Y'";
		
		System.out.println(" " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<LoanReprocessingModel>>() {
			@Override
			public List<LoanReprocessingModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<LoanReprocessingModel> studentList = new ArrayList<LoanReprocessingModel>();
				while (rs.next()) {
					LoanReprocessingModel student = new LoanReprocessingModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),rs.getString(13), rs.getString(14),
							rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18));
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

//		final String query = "select recvddatedateformat,currentdate,callid,policyno,trn_No1,Amt1,upl_name,'','','','',Remarks from [payout].[dbo].[cheque_reprocessing_revalidation] where mapflag='Unclaim' and Amount <=25000  and currentdate between '"
//				+ startdate + "' and '" + enddate + "'";
		

		final String query = "select policyno,[customer fullname],accountNo,ifsc,custid,'Loan' from [payout].[dbo].[LoanMasterFile] where DataEntryFlag is not null and convert(date,RemarkDate,105) between '"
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

//		final String query = "select recvddatedateformat,currentdate,callid,policyno,trn_No1,Amt1,upl_name,'','','','',Remarks from [payout].[dbo].[cheque_reprocessing_revalidation] where mapflag='Unclaim' and Amount <=25000  and currentdate between '"
//				+ startdate + "' and '" + enddate + "'";
		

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
	public String insertLoanOneRs(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertLoanAmount(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	

	

}
