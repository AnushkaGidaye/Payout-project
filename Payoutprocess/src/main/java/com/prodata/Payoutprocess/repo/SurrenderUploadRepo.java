package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface SurrenderUploadRepo {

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

	public String insertcordysreportprn(String sql, List<MapSqlParameterSource> paramList);

	public String insertpayoutcontractCL(String sql, List<MapSqlParameterSource> paramList);

	public String insertRepatStatus(String sql, List<MapSqlParameterSource> paramList);

	public String insert_payoutContractLevel(String sql, List<MapSqlParameterSource> paramList);

	public String insertSurrenderOneRs(String sql, List<MapSqlParameterSource> paramList);

	public String insertclientID(String sql, List<MapSqlParameterSource> paramList);

	public String insertPRNUpload(String sql, List<MapSqlParameterSource> paramList);

	public String insertassigntome(String sql, List<MapSqlParameterSource> paramList);

	public String insertlppsfile(String sql, List<MapSqlParameterSource> paramList);

	public String insertspparchAssignmentbo(String sql, List<MapSqlParameterSource> paramList);

	public boolean upldisbSpool(String string);

}
