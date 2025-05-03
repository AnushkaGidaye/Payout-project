package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ClientMergerUploadRepo  {

	String insertconsoRawData(String sql, List<MapSqlParameterSource> paramList);

	String insertCMConsoReportUpload(String sql, List<MapSqlParameterSource> paramList);

	String insertCMCopyOfBaseUpload(String sql, List<MapSqlParameterSource> paramList);

	String insertCMGCBConsoUpload(String sql, List<MapSqlParameterSource> paramList);

	String insertCMGCBConsoPayoutUpload(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR2(String sql, List<MapSqlParameterSource> paramList1);

	String insertglquery_fileR1(String sql, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR3(String sql, List<MapSqlParameterSource> paramList2);

	String insertglquery_fileR4(String sql, List<MapSqlParameterSource> paramList3);

	String insertglquery_fileR5(String sql, List<MapSqlParameterSource> paramList4);

	String insertCMEpmFileUpload(String sql, List<MapSqlParameterSource> paramList);

	String insertBaseConsolidateUpload(String sql, List<MapSqlParameterSource> paramList);

	boolean uplDisSpoolFile(String string);


}
