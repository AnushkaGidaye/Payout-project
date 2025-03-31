package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface CoiMisUploadRepo {

	String coiMisRepo(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR1(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR2(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR3(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR4(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR5(String sql, List<MapSqlParameterSource> paramList);

	String insertCoiMisAnnuity(String sql, List<MapSqlParameterSource> paramList);

	String insertCoiMisReversalReprocess(String sql, List<MapSqlParameterSource> paramList);

	String insertCoiMisCordySpool(String sql, List<MapSqlParameterSource> paramList);

}
