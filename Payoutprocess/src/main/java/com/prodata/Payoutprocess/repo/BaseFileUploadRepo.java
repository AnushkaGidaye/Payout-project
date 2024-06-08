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

	public String insertRepatconList(String query, List<MapSqlParameterSource> params);

	
	public String insertDetachmentList(String query, List<MapSqlParameterSource> params);

	List<String> fetchFileName();

	List<UserModel> fetchEmpId();

	public List<BaseFileStatus> getReport(String startDate, String endDate, String empList);

	List<BaseFileStatus> marqueCount();
	
	List<BaseFileStatus> marqueCount04();

	List<BaseFileStatus> marqueCount01();

	List<BaseFileStatus> marqueCountT30();

	public String insertAnnuityemp_file(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1_Annuity(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR2_Annuity(String sql, List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR3_Annuity(String sql, List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR4_Annuity(String sql, List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR5_Annuity(String sql, List<MapSqlParameterSource> paramList4);

	public String insertbasicd_file_Annuity(String sql, List<MapSqlParameterSource> paramList);

	public String insertAnnutiyIApayoutUpl(String sql, List<MapSqlParameterSource> paramList);

	public String insert_Annuity_Basefile(String sql, List<MapSqlParameterSource> paramList);

	public String insertbasicd_fileT30(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1T30(String sql, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR2T30(String sql, List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR3T30(String sql, List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR4T30(String sql, List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR5T30(String sql, List<MapSqlParameterSource> paramList4);

	public String insertpayinpayout_fileR1T30(String sql, List<MapSqlParameterSource> paramList);

	public String insertpayinpayout_fileR2T30(String sql, List<MapSqlParameterSource> paramList1);

	public String insertemp_fileT30(String sql, List<MapSqlParameterSource> paramList);

	public List<String> fetchFileNameT180();

	public List<String> fetchFileNameT30();

	public List<String> fetchFileNameT04();

	public List<String> fetchFileNameT01();

	public String insertnameMisMarchIpru(String sql, List<MapSqlParameterSource> paramList);


}
