package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface RegisterUploadRepo {

	String insertChqRpsMIS(String sql, List<MapSqlParameterSource> paramList);

	String insertbasicd_file(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR1(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR2(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR3(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR4(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR5(String sql, List<MapSqlParameterSource> paramList);

	String insertCoiBaseFile(String sql, List<MapSqlParameterSource> paramList);

	String insertRegisterStatus(String sql, List<MapSqlParameterSource> paramList);

	String insertRegisterLegalMIS(String sql, List<MapSqlParameterSource> paramList);

	String insertRegisterTOF(String sql, List<MapSqlParameterSource> paramList);

	String uplRegisterIPL(String sql, List<MapSqlParameterSource> paramList);

	String insertRegisterMail(String sql, List<MapSqlParameterSource> paramList);
	

}
