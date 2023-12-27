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

import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Component
@Service
public class CoInitiedRepoImpl  implements CoInitedRepo{
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;
	
	

	
	
	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [Filename] from [payout].[dbo].[CoInitiatedMISUploadFile] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFetchFileName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean executquery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		return false;

	}

	@Override
	public String insertCoInibase(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertCpdELE(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertProCode(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

}
