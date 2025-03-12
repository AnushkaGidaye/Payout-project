package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ReconModel;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Service
public class ReconRepoimpl implements ReconRepo {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate2;
	
	
	@Autowired
	private DataSource datasource;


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
		
		jdbcTemplate.update("INSERT INTO [payout].[dbo].[tbl_ReconWorkingBaseFile] (PolicyNo, Type, DueDate,upl_date) SELECT policy_no, TYPE, PAYOUT_DATE,upl_date\r\n"
				+ "FROM tbl_ReconBaseFile rb WHERE NOT EXISTS (SELECT 1 FROM [payout].[dbo].[tbl_ReconWorkingBaseFile] rwb WHERE rwb.PolicyNo = rb.policy_no)");

		
       jdbcTemplate.update("");
       jdbcTemplate.update("");
       jdbcTemplate.update("");
       jdbcTemplate.update("");
       jdbcTemplate.update("");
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

	@Override
	public String insertGlRegisterFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate2.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
	
	@Override
	public boolean uplDisSpoolfile(String string) {
		try(Connection con = datasource.getConnection()) {
			CallableStatement cs = con.prepareCall("{ call [dbo].[tbl_ReconSpoolFileConso](?) }");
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
	
//===================================================Export=======================================================================================================================================
	
	@Override
	public List<ReconModel> reconbaseExportfile(String startdate, String enddate) {

		final String query = "select Source,PolicyNo,DueDate,Type,ProductCode,Statcode,PRN,AuthDate,CLNTNUM,PAYAMT,Mode,AppNo,CustomerName\r\n"
				+ ",ProductCode2,Type2,AccountNo,IFSC,DisbursalDate,Remark,FinalRemarks,Ageing,TAT,DelayReason,UTRNAirwayBillNo,HoldReason from [payout].[dbo].[tbl_ReconWorkingBaseFile]  where upl_date between '"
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

	@Override
	public List<ReconModel> reconBofile(String startdate, String enddate) {

		final String query = "select PolicyNo from [payout].[dbo].[tbl_ReconWorkingBaseFile]  where upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReconModel>>() {
			@Override
			public List<ReconModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReconModel> studentList = new ArrayList<ReconModel>();
				while (rs.next()) {
					ReconModel student = new ReconModel(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}


	//===================================================Export=======================================================================================================================================

	

}
