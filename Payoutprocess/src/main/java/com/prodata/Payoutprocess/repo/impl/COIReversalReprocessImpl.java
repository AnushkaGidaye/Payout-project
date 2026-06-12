package com.prodata.Payoutprocess.repo.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.COIReprocessReversalRepo;

@Component
@Service
public class COIReversalReprocessImpl  implements COIReprocessReversalRepo{

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_COIReversalReprocessInput] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFetchFile() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_COIReversalReprocessExport] where flag='Y'", String.class);
	}

	@Override
	public boolean executquery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		
		return false;
	}

	@Override
	public String insertbasicd_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertemp_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR1(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR2(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR3(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR4(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR5(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSpool(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	

}
