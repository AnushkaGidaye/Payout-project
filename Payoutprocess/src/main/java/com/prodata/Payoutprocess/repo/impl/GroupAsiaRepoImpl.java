package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaRepoImpl  implements GroupAsiaRepo{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate jdbctemplate;


	@Override
	public List<String> fetchFileName() {
		
		return jdbcTemplate.queryForList("select [fileName] from [payout].[dbo].[tbl_GropAsiaUploadFileName] where flag='Y'",String.class);
	}

	@Override
	public List<String> exportFileName() {
		return jdbcTemplate.queryForList("select [fileName] from [payout].[dbo].[tbl_GropAsiaExportFileName] where flag='Y'", String.class);
	}
//================================================================================================================================
	@Override
	public String insertBoMaster(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSpool(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertDiscrpancy(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertReOne(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterCode(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMasterChecklist(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertIpl(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertSpoolG(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbctemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
//================================================================================================================================

	@Override
	public boolean executequery() {
		// TODO Auto-generated method stub
		return false;
	}

	
//================================================================================================================================


}
