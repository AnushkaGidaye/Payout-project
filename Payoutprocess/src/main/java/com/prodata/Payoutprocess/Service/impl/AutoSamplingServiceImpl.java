package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.AutoSamplingService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.AutoSamplingRepo;

@Service
public class AutoSamplingServiceImpl implements AutoSamplingService {

	
	@Autowired
	AutoSamplingRepo autoSamplingRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
//=================================================================================================================
	
	@Override
	public String insertMrngSpoolFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbcTemplate.update("truncate table [payout].[dbo].[tbl_AutoSamplingMRNGSpool]");
		String sql = "insert into [payout].[dbo].[tbl_AutoSamplingMRNGSpool] ([prnNo],[x1],[x2],[x3],[policyNo],[samplingStatus],[autoSamplingRemarks],[lifeAsiaName],[bankBeneName],[beneficiaryName],[cordysMatchedPercentage],[lifeAsiaBeneficiaryPercentage],[lifeAsiaBenePercentage],[nameMatched],[dateOfBirth],[vendorName],[bankPaymentStatus],[vendorRemarks],[ipruManagerRemarks],[discrepancyRemarks],[verificationName],[bankDocumentsVerified],[levelOfMismatch],[otherDocuments],[callId],[finalDecision],[paymentAmount],[productCode],[paymentReason],[upl_date],[upl_name]) values (:prnNo,:x1,:x2,:x3,:policyNo,:samplingStatus,:autoSamplingRemarks,:lifeAsiaName,:bankBeneName,:beneficiaryName,:cordysMatchedPercentage,:lifeAsiaBeneficiaryPercentage,:lifeAsiaBenePercentage,:nameMatched,:dateOfBirth,:vendorName,:bankPaymentStatus,:vendorRemarks,:ipruManagerRemarks,:discrepancyRemarks,:verificationName,:bankDocumentsVerified,:levelOfMismatch,:otherDocuments,:callId,:finalDecision,:paymentAmount,:productCode,:paymentReason,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

//		jdbctemplate.update("Delete from [payout].[dbo].[prn_reqiure] where paytype in ('R','')");
		return autoSamplingRepo.insertMrngSpool(sql, paramList);
	}

	@Override
	public void insertMrngSpoolFile(String prnNo, String x1, String x2, String x3, String policyNo,
			String samplingStatus, String autoSamplingRemarks, String lifeAsiaName, String bankBeneName,
			String beneficiaryName, String cordysMatchedPercentage, String lifeAsiaBeneficiaryPercentage,
			String lifeAsiaBenePercentage, String nameMatched, String dateOfBirth, String vendorName,
			String bankPaymentStatus, String vendorRemarks, String ipruManagerRemarks, String discrepancyRemarks,
			String verificationName, String bankDocumentsVerified, String levelOfMismatch, String otherDocuments,
			String callId, String finalDecision, String paymentAmount, String productCode, String paymentReason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prnNo", prnNo);
		param.addValue("x1", x1);
		param.addValue("x2", x2);
		param.addValue("x3", x3);
		param.addValue("policyNo", policyNo);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("autoSamplingRemarks", autoSamplingRemarks);
		param.addValue("lifeAsiaName", lifeAsiaName);
		param.addValue("bankBeneName", bankBeneName);
		param.addValue("beneficiaryName", beneficiaryName);
		param.addValue("cordysMatchedPercentage", cordysMatchedPercentage);
		param.addValue("lifeAsiaBeneficiaryPercentage", lifeAsiaBeneficiaryPercentage);
		param.addValue("lifeAsiaBenePercentage", lifeAsiaBenePercentage);
		param.addValue("nameMatched", nameMatched);
		param.addValue("dateOfBirth", dateOfBirth);
		param.addValue("vendorName", vendorName);
		param.addValue("bankPaymentStatus", bankPaymentStatus);
		param.addValue("vendorRemarks", vendorRemarks);
		param.addValue("ipruManagerRemarks", ipruManagerRemarks);
		param.addValue("discrepancyRemarks", discrepancyRemarks);
		param.addValue("verificationName", verificationName);
		param.addValue("bankDocumentsVerified", bankDocumentsVerified);
		param.addValue("levelOfMismatch", levelOfMismatch);
		param.addValue("otherDocuments", otherDocuments);
		param.addValue("callId", callId);
		param.addValue("finalDecision", finalDecision);
		param.addValue("paymentAmount", paymentAmount);
		param.addValue("productCode", productCode);
		param.addValue("paymentReason", paymentReason);
		paramList.add(param);		
	}

	//=================================================================================================================

	@Override
	public String insertEvngSpoolFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbcTemplate.update("truncate table [payout].[dbo].[tbl_AutoSamplingEvngSpool]");
		String sql = "insert into [payout].[dbo].[tbl_AutoSamplingEvngSpool] ([prnNo],[x1],[x2],[x3],[policyNo],[samplingStatus],[autoSamplingRemarks],[lifeAsiaName],[bankBeneName],[beneficiaryName],[cordysMatchedPercentage],[lifeAsiaBeneficiaryPercentage],[lifeAsiaBenePercentage],[nameMatched],[dateOfBirth],[vendorName],[bankPaymentStatus],[vendorRemarks],[ipruManagerRemarks],[discrepancyRemarks],[verificationName],[bankDocumentsVerified],[levelOfMismatch],[otherDocuments],[callId],[finalDecision],[paymentAmount],[productCode],[paymentReason],[upl_date],[upl_name]) values (:prnNo,:x1,:x2,:x3,:policyNo,:samplingStatus,:autoSamplingRemarks,:lifeAsiaName,:bankBeneName,:beneficiaryName,:cordysMatchedPercentage,:lifeAsiaBeneficiaryPercentage,:lifeAsiaBenePercentage,:nameMatched,:dateOfBirth,:vendorName,:bankPaymentStatus,:vendorRemarks,:ipruManagerRemarks,:discrepancyRemarks,:verificationName,:bankDocumentsVerified,:levelOfMismatch,:otherDocuments,:callId,:finalDecision,:paymentAmount,:productCode,:paymentReason,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

//		jdbctemplate.update("Delete from [payout].[dbo].[prn_reqiure] where paytype in ('R','')");
		return autoSamplingRepo.insertEvngSpool(sql, paramList);
	}

	@Override
	public void insertEvngSpoolFile(String prnNo, String x1, String x2, String x3, String policyNo,
			String samplingStatus, String autoSamplingRemarks, String lifeAsiaName, String bankBeneName,
			String beneficiaryName, String cordysMatchedPercentage, String lifeAsiaBeneficiaryPercentage,
			String lifeAsiaBenePercentage, String nameMatched, String dateOfBirth, String vendorName,
			String bankPaymentStatus, String vendorRemarks, String ipruManagerRemarks, String discrepancyRemarks,
			String verificationName, String bankDocumentsVerified, String levelOfMismatch, String otherDocuments,
			String callId, String finalDecision, String paymentAmount, String productCode, String paymentReason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prnNo", prnNo);
		param.addValue("x1", x1);
		param.addValue("x2", x2);
		param.addValue("x3", x3);
		param.addValue("policyNo", policyNo);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("autoSamplingRemarks", autoSamplingRemarks);
		param.addValue("lifeAsiaName", lifeAsiaName);
		param.addValue("bankBeneName", bankBeneName);
		param.addValue("beneficiaryName", beneficiaryName);
		param.addValue("cordysMatchedPercentage", cordysMatchedPercentage);
		param.addValue("lifeAsiaBeneficiaryPercentage", lifeAsiaBeneficiaryPercentage);
		param.addValue("lifeAsiaBenePercentage", lifeAsiaBenePercentage);
		param.addValue("nameMatched", nameMatched);
		param.addValue("dateOfBirth", dateOfBirth);
		param.addValue("vendorName", vendorName);
		param.addValue("bankPaymentStatus", bankPaymentStatus);
		param.addValue("vendorRemarks", vendorRemarks);
		param.addValue("ipruManagerRemarks", ipruManagerRemarks);
		param.addValue("discrepancyRemarks", discrepancyRemarks);
		param.addValue("verificationName", verificationName);
		param.addValue("bankDocumentsVerified", bankDocumentsVerified);
		param.addValue("levelOfMismatch", levelOfMismatch);
		param.addValue("otherDocuments", otherDocuments);
		param.addValue("callId", callId);
		param.addValue("finalDecision", finalDecision);
		param.addValue("paymentAmount", paymentAmount);
		param.addValue("productCode", productCode);
		param.addValue("paymentReason", paymentReason);
		paramList.add(param);		
	}
	
	

}
