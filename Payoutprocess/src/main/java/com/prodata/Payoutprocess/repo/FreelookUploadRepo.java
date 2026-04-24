package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface FreelookUploadRepo {

	public String insertcordysreport(String query, List<MapSqlParameterSource> params);

	public String insertthirdpartypayment(String query, List<MapSqlParameterSource> params);

	public String insertsparrcAssignment(String query, List<MapSqlParameterSource> params);

	public String insertpayoutcontract(String query, List<MapSqlParameterSource> params);

	public String insertpayoutcollection(String query, List<MapSqlParameterSource> params);

	
	public String insertassignmentmaster(String query, List<MapSqlParameterSource> params);
	
	public String insertassignmentcoluser(String query, List<MapSqlParameterSource> params);

	public String insertassignmentcreation(String query, List<MapSqlParameterSource> params);

	public String insertbulkcallclosure(String query, List<MapSqlParameterSource> params);
	
	public String insertSumAssured(String query, List<MapSqlParameterSource> params);

	
	public String insertMedicalTriggerCase(String query, List<MapSqlParameterSource> params);

	public String insertMedicalFixFile(String query, List<MapSqlParameterSource> params);

	public String insertMasterchequelist(String query, List<MapSqlParameterSource> params);

	public String insertcordysreportprn(String query, List<MapSqlParameterSource> params);

	public String insertPRNFile(String sql, List<MapSqlParameterSource> paramList);

	public String insertFreelookOneRs(String sql, List<MapSqlParameterSource> paramList);

	public String insertHoldRelease(String sql, List<MapSqlParameterSource> paramList);

	public String insertPBCases(String sql, List<MapSqlParameterSource> paramList);

	public String insertElePaymentData(String sql, List<MapSqlParameterSource> paramList);

	public String insertcallclosedupload(String query, List<MapSqlParameterSource> params);
	

	
}
