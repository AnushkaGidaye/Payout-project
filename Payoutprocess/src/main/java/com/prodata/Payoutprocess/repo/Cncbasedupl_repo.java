package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

@Component
public interface Cncbasedupl_repo {

	public String insertcncfile(String query, List<MapSqlParameterSource> params);

	public String insertvendorbifurcation(String query, List<MapSqlParameterSource> params);

	public String insertlppsfile(String query, List<MapSqlParameterSource> params);

	public String insertassigntome(String query, List<MapSqlParameterSource> params);

	public String insertholdfile(String query, List<MapSqlParameterSource> params);

	public String insertassigntofinops(String query, List<MapSqlParameterSource> params);

	public String insertmasterchecklist(String query, List<MapSqlParameterSource> params);

	public String inertelectronictot(String sql, List<MapSqlParameterSource> paramList);

	public String inertchequetot(String sql, List<MapSqlParameterSource> paramList);


	public String inertMergeIfsc(String sql, List<MapSqlParameterSource> paramList);


}
