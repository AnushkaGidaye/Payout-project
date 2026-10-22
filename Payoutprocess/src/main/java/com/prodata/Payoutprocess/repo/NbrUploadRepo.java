package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface NbrUploadRepo {
	
	public String insertpayoutcontract(String query, List<MapSqlParameterSource> params);

	public String insertpayoutcollection(String query, List<MapSqlParameterSource> params);

	public String  insertsparrcAssignment(String query, List<MapSqlParameterSource> params);

	public String insertthirdpartypaymentnbr(String sql, List<MapSqlParameterSource> params);
	
	public String insertThirdPartyDataNew(String sql, List<MapSqlParameterSource> params);
	
	public String insertcncreportpbcasesNbr(String sql, List<MapSqlParameterSource> params);
	
	public String insertpolicybazaridNbr(String sql, List<MapSqlParameterSource> params);
	
	public String insertCordysStatusNbr(String sql, List<MapSqlParameterSource> params);
	
	public String insertAssignedbyNbr(String sql, List<MapSqlParameterSource> params);
	
	public String insertPRNupload(String sql, List<MapSqlParameterSource> params);
	
	public String insertRemarkupload(String sql, List<MapSqlParameterSource> params);
	
	public String insertCallClosedNbr(String sql, List<MapSqlParameterSource> params);
	
	public String insertDisbursalSpoolCases(String sql, List<MapSqlParameterSource> params);

//	 void insertSingleRow(
//		        String callID, String custType, String recvdDate, String recvdTime,
//		        String dateAssign, String timeAssign, String assignedBy,
//		        String callCategory, String masterCallType, String callType,
//		        String subType, String owner, String commitTAT, String escDate,
//		        String tracker, String callSourceRef, String state, String aging,
//		        String agingHHMM, String hni, String prodCode, String nri,
//		        String applicationNo, String policyNo, String channelDescription9, String username
//		    );
}  