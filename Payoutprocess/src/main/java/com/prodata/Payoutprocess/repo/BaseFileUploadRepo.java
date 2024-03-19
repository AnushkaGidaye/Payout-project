package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface BaseFileUploadRepo {

	public String insertbasicd_file(String query, List<MapSqlParameterSource> params);
	
	public String insertbasicdepmfile(String query, List<MapSqlParameterSource> params);

	public String insertemp_file(String query, List<MapSqlParameterSource> params);

	public String insertonersdata(String query, List<MapSqlParameterSource> params);

	public String insertpayout_file(String query, List<MapSqlParameterSource> params);

	public String insertpayinpayout_fileR1(String query, List<MapSqlParameterSource> params);

	public String insertpayinpayout_fileR2(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR1(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR2(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR3(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR4(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR5(String query, List<MapSqlParameterSource> params);

	public String insertAnnuityFile(String query, List<MapSqlParameterSource> params);
	
	public String insertNmCodeList(String query, List<MapSqlParameterSource> params);

	List<String> fetchFileName();

	List<UserModel> fetchEmpId();

	public List<BaseFileStatus> getReport(String startDate, String endDate, String empList);

	List<BaseFileStatus> marqueCount();
	
	List<BaseFileStatus> marqueCount04();

	public List<BaseFileStatus> marqueCount01();

}
