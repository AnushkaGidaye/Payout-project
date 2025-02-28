package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.SurrenderUploadRepo;

@Service
public class SurrenderUploadRepoImpl implements SurrenderUploadRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	private DataSource dataSource;

	@Override
	public String insertcordysreport(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertthirdpartypayment(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertsparrcAssignment(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayoutcontract(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayoutcollection(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertassignmentmaster(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertassignmentcoluser(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertassignmentcreation(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertbulkcallclosure(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSumAssured(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMedicalTriggerCase(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMedicalFixFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterchequelist(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertcordysreportprn(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSurrenderOneRs(String sql, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayoutcontractCL(String sql, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertRepatStatus(String sql, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
		return null;
	}

	@Override
	public String insert_payoutContractLevel(String sql, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
		return null;
	}

	@Override
	public String insertclientID(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return null;
	}

	@Override
	public String insertPRNUpload(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return null;
	}

	@Override
	public String insertassigntome(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return null;
	}

	@Override
	public String insertlppsfile(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return null;
	}

	@Override
	public String insertspparchAssignmentbo(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return null;
	}

	@Override
	public boolean upldisbSpool(String string) {
		try(Connection con = dataSource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[SP_SurrenderDisbursaSpool](?) }");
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
//	public boolean uplDisbursalSpoolfile(String string) {
//		// TODO Auto-generated method stub
//		return false;
//	}

}
