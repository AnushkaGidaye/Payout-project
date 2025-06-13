package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface AutoSamplingService {

	
	public String insertMrngSpoolFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMrngSpoolFile(String prnNo, String x1, String x2, String x3, String policyNo,
			String samplingStatus, String autoSamplingRemarks, String lifeAsiaName, String bankBeneName,
			String beneficiaryName, String cordysMatchedPercentage, String lifeAsiaBeneficiaryPercentage,
			String lifeAsiaBenePercentage, String nameMatched, String dateOfBirth, String vendorName,
			String bankPaymentStatus, String vendorRemarks, String ipruManagerRemarks, String discrepancyRemarks,
			String verificationName, String bankDocumentsVerified, String levelOfMismatch, String otherDocuments,
			String callId, String finalDecision, String paymentAmount, String productCode, String paymentReason,
			List<MapSqlParameterSource> list);
	
	// ===================================================================================================
	public String insertEvngSpoolFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertEvngSpoolFile(String prnNo, String x1, String x2, String x3, String policyNo,
			String samplingStatus, String autoSamplingRemarks, String lifeAsiaName, String bankBeneName,
			String beneficiaryName, String cordysMatchedPercentage, String lifeAsiaBeneficiaryPercentage,
			String lifeAsiaBenePercentage, String nameMatched, String dateOfBirth, String vendorName,
			String bankPaymentStatus, String vendorRemarks, String ipruManagerRemarks, String discrepancyRemarks,
			String verificationName, String bankDocumentsVerified, String levelOfMismatch, String otherDocuments,
			String callId, String finalDecision, String paymentAmount, String productCode, String paymentReason,
			List<MapSqlParameterSource> list);
	

}
