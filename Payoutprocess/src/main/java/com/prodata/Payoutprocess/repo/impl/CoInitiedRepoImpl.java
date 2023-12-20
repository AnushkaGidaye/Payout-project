package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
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
		// TODO Auto-generated method stub
		return false;
	}

}
