package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ExceptionAssigneeAllFileRepo {

	public String upl_totElectronicFile(List<MapSqlParameterSource> paraList, HttpSession s);

	public String upl_totChequeFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_MwpaBo(List<MapSqlParameterSource> paraList, HttpSession s);

	public String upl_MwpaBo2(List<MapSqlParameterSource> paraList, HttpSession s);

	public String upl_MwpaBo5(List<MapSqlParameterSource> paraList, HttpSession s);

	public String upl_FinopsPayoutClosureMIS(List<MapSqlParameterSource> paraList, HttpSession s);

	public String upl_AssigneeBO(List<MapSqlParameterSource> paraList, HttpSession s);

	public String upl_DisbursalSpoolCasesFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_BulkSingleExptProcessingPoolCases(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_DisbuursalTot(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_PayoutCollectionPrompt(List<MapSqlParameterSource> paramList, HttpSession s);
  
	public String upl_BoPayType(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_ConfirmationOk(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_ExceptionMasterCheck(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_NatureRefund(List<MapSqlParameterSource> paramList, HttpSession s);
   
	public String upl_policyStatus(List<MapSqlParameterSource> paramList, HttpSession s);

	public String upl_NeedCheckLifeasia(List<MapSqlParameterSource> paramList, HttpSession s);

	
}
