package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ReconService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Service
public class ReconServiceImpl implements ReconService{
	
	@Autowired
	ReconRepo reconRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public String insertBaseUploadFile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbcTemplate.update("truncate table [payout].[dbo].[tbl_ReconBaseFile]");
		String sql = "insert into [payout].[dbo].[tbl_ReconBaseFile] ([policy_no],[TYPE],[PAYOUT_DATE],[upl_date],[upl_name]) values (:policyNo,:type,:payoutDate,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return reconRepo.insertBaseFile(sql, paramList);

	}

	@Override
	public void insertBaseUploadFile(String policyNo, String type, String payoutDate,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("type", type);
		param.addValue("payoutDate", payoutDate);
        paramList.add(param);
	}

	//===========================================================================================================================================================

	@Override
	public String insertConsoRegisterFile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbcTemplate.update("truncate table [payout].[dbo].[tbl_ReconConsoRegister]");
		String sql = "insert into [payout].[dbo].[tbl_ReconConsoRegister] ([PolicyNo],[ApplicationNumber],[ProductCode],[SACSTYP],[SACSCURBAL],[USER_PROFILE],[DATIME],[TODAY_DATE],[Ageing],[AgeingBucket],[Mode],[PRN],[PayDate],[AuthDate],[Remark],[Reason],[HoldData],[CallDesc],[Ownership],[Department],[CALL_ID],[BaseNonBase],[OwnershipDetails],[upl_date],[upl_name]) values (:policyNo,:applicationNumber,:productCode,:sacsType,:sacsCurBal,:userProfile,:dateTime,:todayDate,:ageing,:ageingBucket,:mode,:prn,:payDate,:authDate,:remark,:reason,:holdData,:callDesc,:ownership,:department,:callId,:baseNonBase,:ownershipDetails,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return reconRepo.insertConsoRegisterFile(sql, paramList);

	}

	@Override
	public void insertConsoRegisterFile(String policyNo, String applicationNumber, String productCode, String sacsType,
			String sacsCurBal, String userProfile, String dateTime, String todayDate, String ageing,
			String ageingBucket, String mode, String prn, String payDate, String authDate, String remark, String reason,
			String holdData, String callDesc, String ownership, String department, String callId, String baseNonBase,
			String ownershipDetails, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("applicationNumber", applicationNumber);
		param.addValue("productCode", productCode);
		param.addValue("sacsType", sacsType);
		param.addValue("sacsCurBal", sacsCurBal);
		param.addValue("userProfile", userProfile);
		param.addValue("dateTime", dateTime);
		param.addValue("todayDate", todayDate);
		param.addValue("ageing", ageing);
		param.addValue("ageingBucket", ageingBucket);
		param.addValue("mode", mode);
		param.addValue("prn", prn);
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("holdData", holdData);
		param.addValue("callDesc", callDesc);
		param.addValue("ownership", ownership);
		param.addValue("department", department);
		param.addValue("callId", callId);
		param.addValue("baseNonBase", baseNonBase);
		param.addValue("ownershipDetails", ownershipDetails);
       paramList.add(param);
	}
//===========================================================================================================================================================
	
	@Override
	public String insertGlRegisterFile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbcTemplate.update("truncate table [payout].[dbo].[tbl_reconRegisterQuery]");
		String sql = "insert into [payout].[dbo].[tbl_reconRegisterQuery] ([Contract],[ProductCode],[Statcode],[CustIndicator],[DeathDate],[Srcebus],[upl_date],[upl_name]) values (:contract,:productCode,:statcode,:custIndicator,:deathDate,:srcebus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return reconRepo.insertGlRegisterFile(sql, paramList);

	}

	@Override
	public void insertGlRegisterFile(String contract, String productCode, String statcode, String custIndicator,
			String deathDate, String srcebus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contract", contract);
		param.addValue("productCode", productCode);
		param.addValue("statcode", statcode);
		param.addValue("custIndicator", custIndicator);
		param.addValue("deathDate", deathDate);
		param.addValue("srcebus", srcebus);
		paramList.add(param);
	
	}
	
	
	
	
//===========================================================================================================================================================
	
	

	public int uplSpool() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/COI Recon Automation/Input/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Spool file conso")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = reconRepo.uplDisSpoolfile(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}
//===========================================================================================================================================================


	public int uplReconBase() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/COI Recon Automation/Input/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Base file")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = reconRepo.uplReconBasefile(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}
	
//===========================================================================================================================================================

	
	public int uplConsoRegister() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
        File directory = new File("//192.168.6.211/upload/COI Recon Automation/Input/");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Conso_Register")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = reconRepo.uplConsoRegfile(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}

}
