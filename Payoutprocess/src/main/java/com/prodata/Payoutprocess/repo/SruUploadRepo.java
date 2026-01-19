package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.SruModel;

@Service
public interface SruUploadRepo {
	public String insertSruFile(String query, List<MapSqlParameterSource> params);

	public String insertEmailData(String query, List<MapSqlParameterSource> params);

	public String insertsruoners(String query, List<MapSqlParameterSource> params);

	public String insertbo_sap(String query, List<MapSqlParameterSource> params);

	public String insertpaymadate(String query, List<MapSqlParameterSource> params);

	List<String> fetchFileName();

	public List<SruModel> sruFileCount();

	List<SruModel> countOfCurrentStatus();

	List<SruModel> fetchPolicyData(String policyNo);

	public int countOfDePool();

	public int countOfRePool();

	public int countOfDiscrepancy();

	public int countOfOkToProcess();

	public int countOfPartialOk();

	public int countOfNeedToBeCheck();

	public int countOfStopPayment();

	public int countOfUnclaim();

	public int countOfPaymentCreation();

	public String insertpaymentData(String sql, List<MapSqlParameterSource> paramList);

	
	public String insertNMCodeData(String sql, List<MapSqlParameterSource> paramList);
	
	void updateUploadedFlag(String fileName);


}
