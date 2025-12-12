package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface Tofupl_repo {

	public String insertToiReport(String query, List<MapSqlParameterSource> params);

	public String insertnastifile(String query, List<MapSqlParameterSource> params);

	public String insertbofile(String query, List<MapSqlParameterSource> params);
	
	public String targetBoOutput(String query, List<MapSqlParameterSource> params);
	

	
	String insertFirstApprover(String query);
	
	public List<String> approver1List();

	public List<String> approver2List();
	
	public List<String> dnpApproverList();

	 String insertSecondApprover(String query);

	 String insertDnpApprover(String query);

	public String insertrecieptno(String sql, List<MapSqlParameterSource> paramList);

	public String insertprn(String sql, List<MapSqlParameterSource> paramList);
	
	public String insertCncfile(String sql, List<MapSqlParameterSource> paramList);




}
