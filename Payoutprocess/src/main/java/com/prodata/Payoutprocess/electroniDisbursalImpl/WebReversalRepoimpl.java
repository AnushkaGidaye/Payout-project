package com.prodata.Payoutprocess.electroniDisbursalImpl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.electronicDisbursalRepo.WebReversalRepo;
import com.prodata.Payoutprocess.model.WebReversalExportModel;

@Repository
public class WebReversalRepoimpl implements WebReversalRepo {

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	private DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	
	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[WebReversal_FileName] where flag='Y'",
				String.class);
	}


	@Override
	public String insert_webresvresal(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}


	@Override
	public boolean exportwebreport(String fileName) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[WebReversalDataReport](?) }");
			cs.setString(1, fileName);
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
//	public List<WebReversalExportModel> WebreportExport(String startdate, String enddate) {
//
//		final String query = 
//			    "select PRN, " +
//			    "       case when Remark like '%Done%' then 'Y' end as DISBURSAL_FLAG, " +
//			    "       AuthCode1, " +
//			    "       ChequeType1, " +
//			    "       case when Remark like '%Done%' then 'Done' end as REMARKS " +
//			    "from WebreversalContractLevel " +
//			    "where Remark like '%Done%' " +
//			    "  and Date1 between ? and ? " +
//			    "union all " +
//			    "select PRN, " +
//			    "       case when Remark like '%Reversed%' then 'N' end as DISBURSAL_FLAG, " +
//			    "       AuthCode1, " +
//			    "       ChequeType1, " +
//			    "       case when Remark like '%Reversed%' then REPLACE(Remark,'Reversed_','') end as REMARKS " +
//			    "from WebreversalContractLevel " +
//			    "where Remark like '%Reversed%' " +
//			    "  and Date1 between ? and ?";
//		
//		return jdbctemplate.query(query, new ResultSetExtractor<List<WebReversalExportModel>>() {
//			@Override
//			public List<WebReversalExportModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<WebReversalExportModel> studentList = new ArrayList<WebReversalExportModel>();
//				while (rs.next()) {
//					WebReversalExportModel student = new WebReversalExportModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4), rs.getString(5));
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//
//	}
	
	@Override
	public List<WebReversalExportModel> WebreportExport(String startdate, String enddate) {

		jdbctemplate.update("truncate table Webreversalexports");
		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'Y' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, 'Done' AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Done%' AND Date1 BETWEEN ? AND ?",startdate,enddate);
		jdbctemplate.update("INSERT INTO Webreversalexports (PRN, flag, AuthCode1, ChequeType1, remark) SELECT PRN, 'N' AS DISBURSAL_FLAG, AuthCode1, ChequeType1, REPLACE(Remark,'Reversed_','') AS REMARKS FROM WebreversalContractLevel WHERE Remark LIKE '%Reversed%' AND Date1 BETWEEN ? AND ?",startdate,enddate);
		
	    final String query ="select PRN,flag,AuthCode1,ChequeType1,remark from Webreversalexports";

	    return jdbctemplate.query(query, rs -> {
	        List<WebReversalExportModel> resultList = new ArrayList<>();
	        while (rs.next()) {
	            WebReversalExportModel model = new WebReversalExportModel(
	            		rs.getString("PRN"),
	                    rs.getString("flag"),
	                    rs.getString("AuthCode1"),
	                    rs.getString("ChequeType1"),
	                    rs.getString("remark")
	            );
	            resultList.add(model);
	        }
	        return resultList;
	    }, startdate, enddate, startdate, enddate);
	}


	@Override
	public List<String> exportFetchFile() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_webReversalExport] where flag='Y'", String.class);
	}
	
	
	public int countofdata() {
		int m;
		m = jdbctemplate.queryForObject("select count(*) from Webreversalexports where (flags=null or flags is null)",
				Integer.class);

		return m;
	}

	public int count() {
		int n;
		n = jdbctemplate.queryForObject("select count(*) from Webreversalexports where flags='Y' ", Integer.class);

		return n;
	}
}
