package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.Tofupl_repo;

@Service
public class Tofupl_repoimpl implements Tofupl_repo {
	
	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertToiReport(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertnastifile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertbofile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertFirstApprover(String query) {
		jdbctemplate.update(query);
		return "";
	}

	@Override
	public List<String> approver1List() {
		
		return jdbctemplate.queryForList("select [Name] from [payout].[dbo].[Approver1]", String.class);

		
	}

	@Override
	public List<String> approver2List() {
		return jdbctemplate.queryForList("select [Name] from  [payout].[dbo].[Approver2]", String.class);

	}

	@Override
	public List<String> dnpApproverList() {
		return jdbctemplate.queryForList("select [Name] from [payout].[dbo].[DNP_Approver]", String.class);

	}

	@Override
	public String insertSecondApprover(String query) {
		jdbctemplate.update(query);
		return "";
	}

	@Override
	public String insertDnpApprover(String query) {
		jdbctemplate.update(query);
		return "";
	}

	@Override
	public String targetBoOutput(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertrecieptno(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertprn(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertCncfile(String sql, List<MapSqlParameterSource> paramList) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}
	
	
}
