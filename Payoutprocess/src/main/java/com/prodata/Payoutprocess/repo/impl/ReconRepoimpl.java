package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.ReconModel;
import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Service
public class ReconRepoimpl implements ReconRepo {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate2;

	@Override
	public List<String> fetchFileName() {
		
		
		return jdbcTemplate.queryForList("select [filename] from [payout].[dbo].[ReconInput] where flag='Y'", String.class);
	}

	@Override
	public List<String> exportFetchFile() {
	
		
		return jdbcTemplate.queryForList("select [filename] from [payout].[dbo].[ReconExport] where flag='Y'", String.class);
	}
	
	
	
	//===========================================================================================================================================================================================

	
	//===========================================================================================================================================================================================

	
	@Override
	public boolean executequery() {
		
//		jdbcTemplate.update();
		


		return false;
	}

//===========================================================================================================================================================================================

	@Override
	public String insertBaseFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate2.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertConsoRegisterFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate2.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
//===========================================================================================================================================================================================
	
	@Override
	public List<ReconModel> reconbaseExportfile(String startdate, String enddate) {

		final String query = "select callid, policyno,trn_No1 from [payout].[dbo].[cheque_reprocessing_revalidation]  where  OneRupeeFlag='Y' and StaleFlag='Y' and trn_No1 is not null and trn_no1!=''  and convert(date,currentdate,105) between '"
				+ startdate + "' and '" + enddate + "'";

		//System.out.println(" " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReconModel>>() {
			@Override
			public List<ReconModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReconModel> studentList = new ArrayList<ReconModel>();
				while (rs.next()) {
					ReconModel student = new ReconModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6),rs.getString(7), rs.getString(8),
							rs.getString(9),rs.getString(10), rs.getString(11),
							rs.getString(12),rs.getString(13), rs.getString(14),
							rs.getString(15),rs.getString(16), rs.getString(17),
							rs.getString(18),rs.getString(19), rs.getString(20),
							rs.getString(21),rs.getString(22),rs.getString(23),rs.getString(24),rs.getString(25));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	

}
