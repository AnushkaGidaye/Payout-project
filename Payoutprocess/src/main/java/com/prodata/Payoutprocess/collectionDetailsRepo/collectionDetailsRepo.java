package com.prodata.Payoutprocess.collectionDetailsRepo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface collectionDetailsRepo {
	
	public String upl_CollectionDetailsFiles(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesCitrus(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesImobile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesIciciBankCredit(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesP000000001964Credit(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesPaytmFile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesPvIpruFile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesRibCreditFile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public String upl_CollectionDetailsFilesTpslCreditFile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	
	

}
