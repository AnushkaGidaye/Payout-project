package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ChqueUploadRepo;

@Service
public class ChqueUploadRepoImpl implements ChqueUploadRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insert_payoutContractLevel(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[cheque_FileName] where flag='Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFile() {

		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[tbl_ChequeExportFile] where flag='Y'",
				String.class);
	}

}
