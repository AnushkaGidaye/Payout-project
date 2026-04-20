package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

@Component
public interface BoUploadRepo {

	public String insertpayoutcontract(String query, List<MapSqlParameterSource> params);

	public String insertprnreqiure(String query, List<MapSqlParameterSource> params);

	public String insertscwf(String query, List<MapSqlParameterSource> params);

	public String insertstale(String query, List<MapSqlParameterSource> params);

	public String insertunclaimboscreencapture(String query, List<MapSqlParameterSource> params);

	public String insertmwpaqueryOne(String query, List<MapSqlParameterSource> params);

	public String insertmwpaquery(String query, List<MapSqlParameterSource> params);

	public String insertmwpaReport5query(String query, List<MapSqlParameterSource> params);

	public String insertmwpaReport6query(String query, List<MapSqlParameterSource> params);

	public String insertsparcdetails(String query, List<MapSqlParameterSource> params);

	public String insertNameValidation(String query, List<MapSqlParameterSource> params);

	public String insertStaleReversal(String query, List<MapSqlParameterSource> params);

	public String insertunclaimReversal(String query, List<MapSqlParameterSource> params);

	public String insertunclaim(String query, List<MapSqlParameterSource> params);

	public String insertStopPaymentConfirmation(String query, List<MapSqlParameterSource> params);

	public String insertSCWFConfirmationRevrsal(String query, List<MapSqlParameterSource> params);

	public String insertIPRUNameConfirmation(String query, List<MapSqlParameterSource> params);

	public String insertReconTeamReply(String query, List<MapSqlParameterSource> params);

	public String insertChequeOneRs(String query, List<MapSqlParameterSource> params);

	public String insertSCWFConfirmation(String query, List<MapSqlParameterSource> params);

	public String insertRepatStatus(String query, List<MapSqlParameterSource> params);
	
	public String insertStopPaymentResponce(String query, List<MapSqlParameterSource> params);
	
	public String insertGokur(String query, List<MapSqlParameterSource> params);
	
	public String insertPrnUpload(String query, List<MapSqlParameterSource> params);


	public String insertAssignToMefile(String query, List<MapSqlParameterSource> params);

	public String insertPayoutAgingfile(String query, List<MapSqlParameterSource> params);

	public String insertRiskDeclineChq(String query, List<MapSqlParameterSource> params);

	public String insertAssignmentResolveChq(String query, List<MapSqlParameterSource> params);

    public String insertFCPDBo(String query, List<MapSqlParameterSource> params);

	public String insertcheqAssignResolve(String query, List<MapSqlParameterSource> params);
	
	public String insertSps(String query, List<MapSqlParameterSource> params);


}
