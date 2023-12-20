package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface CoInitedService {
	
	public String insertCoInibaseUpload(List<MapSqlParameterSource> paramList,HttpSession s);
	
   public void insertCoInibaseUpload(String contractNumber,String date ,String type, List<MapSqlParameterSource> paramList);

//========================================================================================================================

   public String insertCoIniProductUpload(List<MapSqlParameterSource> paramList,HttpSession s);
	
   public void insertCoIniProductUpload(String productCode,String productName , List<MapSqlParameterSource> paramList);

 //========================================================================================================================

   public String insertCpdELeUpload(List<MapSqlParameterSource> paramList,HttpSession s);
	
   public void insertCpdELeUpload(String payDate,String authDate,String clntNum,String reqnNo,String amount,
		   String reqnType,	String chdrNum,String ttmprcNo,
		   String sapName, String cntType ,String pymtSurc,
		   String bankAccKey ,	String ifsc ,  String bankDesc,
		   String bankKey,	String remark ,   List<MapSqlParameterSource> paramList);

   
}


