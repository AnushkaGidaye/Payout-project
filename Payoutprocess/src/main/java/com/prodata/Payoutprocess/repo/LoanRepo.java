package com.prodata.Payoutprocess.repo;

import java.util.List;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import com.prodata.Payoutprocess.model.LoanReportModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface LoanRepo {

	public String insertLoansparrcAssignment(String query, List<MapSqlParameterSource> params);

	public String insertLoanContractBo(String query, List<MapSqlParameterSource> params);

	public String insertLoanOneRs(String query, List<MapSqlParameterSource> params);

	public String insertLoanAmount(String query, List<MapSqlParameterSource> params);

	public String insertPrnupload(String query, List<MapSqlParameterSource> params);

	List<String> LoanfetchFileName();
	
	List<UserModel> LoanfetchUserName();

	List<String> LoanfetchDownloadFileName();

	List<String> fetchdiscripancytag();

	String updateOneRupee(LoanReprocessingModel loande);

	String saveDis(LoanReprocessingModel loande);

	List<LoanReprocessingModel> assignmentClosure(String startdate, String enddate);

	List<LoanReprocessingModel> LoanMisFinal(String startdate, String enddate);

//	List<LoanReprocessingModel> namecheckingsamplingstatus(String startdate, String enddate);

	List<LoanReprocessingModel> payMandateAttPayment(String startdate, String enddate);

	List<LoanReprocessingModel> PaymentAuthorizationSE06(String startdate, String enddate);

	List<LoanReprocessingModel> Re1UploadSampleFile(String startdate, String enddate);

	List<LoanReprocessingModel> SpcAssignment(String startdate, String enddate);

	List<LoanReprocessingModel> loanDataEntryExport(String startdate, String enddate);
	
	List<LoanReprocessingModel> rsAuthenticationfile(String startdate, String enddate);

	List<UserModel> getUserData();
	
	public List<LoanReportModel> getReport(String sdate,String edate,String employee);

	
	boolean executquery();

}
