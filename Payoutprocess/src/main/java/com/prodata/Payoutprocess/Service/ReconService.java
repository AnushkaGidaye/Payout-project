package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ReconService {
	
public String insertBaseUploadFile(List<MapSqlParameterSource> paramList,HttpSession s);

	
public void insertBaseUploadFile(String policyNo,String type ,String payoutDate ,List<MapSqlParameterSource> list);

//==================================================================================================================================================




public String insertConsoRegisterFile(List<MapSqlParameterSource> paramList,HttpSession s);


public void insertConsoRegisterFile(String policyNo,String applicationNumber ,String productCode ,String sacsType ,String sacsCurBal ,String userProfile,String dateTime,String todayDate,String ageing,String ageingBucket,String mode ,String prn,String payDate,String authDate ,String remark,String reason ,String holdData ,String callDesc,String ownership ,String department ,String callId ,String baseNonBase ,String ownershipDetails,List<MapSqlParameterSource> list);


//==================================================================================================================================================



public String insertGlRegisterFile(List<MapSqlParameterSource> paramList,HttpSession s);


public void insertGlRegisterFile(String contract,String productCode ,String statcode ,String custIndicator ,String deathDate ,String srcebus,List<MapSqlParameterSource> list);

//==================================================================================================================================================


}
