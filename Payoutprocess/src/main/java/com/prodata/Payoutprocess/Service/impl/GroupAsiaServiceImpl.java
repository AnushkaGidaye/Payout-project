package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaServiceImpl implements GroupAsiaService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	GroupAsiaRepo groupAsiaRepo;

	@Override
	public String insertBoMaster(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GrpAsiaBoMaster]");
		String sql = "insert into [payout].[dbo].[tbl_GrpAsiaBoMaster](policy,MasterCode,upl_date,upl_name) values "
				+ "(:Policy,:masterCode,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertBoMaster(sql, paramList);
	}

	@Override
	public void insertBoMaster(String Policy, String masterCode, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("Policy", Policy);
		param.addValue("masterCode", masterCode);
		paramList.add(param);
	}

//===================================================================================================================================================================

	@Override
	public String insertspool(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF] ([SEQ_NO],[PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO]"
				+ ",[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],[LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02]"
				+ ",[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01]"
				+ ",[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02]"
				+ ",[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE]"
				+ ",[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02]"
				+ ",[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06]"
				+ ",[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[BANKDESC],[BANKKEY],[IFSC]"
				+ ",[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[FUND_AMOUNT],[MONIES_DATE],[PTRNEFF],"
				+ "[DESCR],[REGISTER],[BRHDESC],[BANKCODE],[AREACDEMV],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],"
				+ "[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03],[NOTELINE04],[NOTELINE05],[ZISOLNAME]"
				+ ",[CREATED_BY],[CREATED_ON],[MODIFIED_BY],[MODIFIED_ON],[AUTOCHECK_STATUS],[SAMPLING_STATUS],[ERROR_DETAILS]"
				+ ",[SAMPLING_USER_REMARKS],[FINAL_USER_REMARKS],[SAMPLING_ERROR_DETAILS],[FLAG1],[CHEQUE_NO],[TDSTOT],[GROSS]"
				+ ",[TOTAL_FUND_VALUE],[BONUS_AMOUNT],[SURRENDER_CHARGE],[SERVICE_TAX],[SURRENDER_VALUE],[TAX_DEDUCTED]"
				+ ",[SURRENDER_VALUE_PAID],[TOF_FLAG],[TOF_VALUE],[VALID_FLAG],[VIP],[CUST_INDICATOR],[ACCNT_BAL_LN_LO],"
				+ "[ACCNT_BAL_LP_TR],[MW_MWP_TAGGING],[EM_TAGGING],[K_TAGGING],[MAX_REC_DATE],[PAY_TYPE],[ACCNT_BAL_LP_S],"
				+ "[ACCNT_BAL_LC_AP],[ACCNT_BAL_LC_CW],[ACCNT_BAL_LC_ON],[ACCNT_BAL_LE_BR],[ACCNT_BAL_LN_LA],[ACCNT_BAL_LP_EO],"
				+ "[ACCNT_BAL_LP_FR],[ACCNT_BAL_LP_PS],[SOB],[PAN_NUMBER],[PAN_FLAG],[PROPOSER_CLIENT_TYPE],[PROPOSER_CLIENT_ID],"
				+ "[ANNUAL_BASE_PREMIUM],[SUM_ASSURED],[TOPUP_SUM_ASSURED],[RCD],[PRODUCT_CODE],[ELC_BENEFIT],[ELC_VALID_TILL_DATE],"
				+ "[ELC_NAME_OF_LIFE_ASSURED],[TOTAL_PAYMENT_RECEIVED],[TOTAL_PREMIUM],[LP_TR_FLAG],[ACCNT_BAL_LE_RB],"
				+ "[ACCNT_BAL_LC_AY],[ACCNT_BAL_LC_AZ],[ACCNT_BAL_LP_PL],[ACCNT_BAL_LE_HA],[ACCNT_BAL_LC_PC],[ACCNT_BAL_LP_HC],"
				+ "[ACCNT_BAL_LP_DC],[ACCNT_BAL_LE_BD],[ACCNT_BAL_LP_MU],[REQNBCDE],[DEPENDENT_NO],[MEMBER_NO],[POLICY_ADMIN_SYSTEM],[upl_date],[upl_name]\r\n"
				+ ") VALUES (:seq_no, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno,"
				+ " :salutl, :lgivname, :lsurename, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark,"
				+ " :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypedesc,"
				+ " :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, "
				+ ":grossprem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, "
				+ ":rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01,"
				+ " :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :for_att_of, :netamt,"
				+ " :bankacckey, :bankdesc, :bankkey, :ifsc, :branchdesc, :bankaccdsc, :remittype, :recdate, :authcode,"
				+ " :collamt, :fund_amount, :monies_date, :ptrneff, :descr, :register, :brhdesc, :bankcode, :areacdemv, "
				+ ":statcode, :cownnum, :asgnnum, :bnyclt, :prmdetails, :mlresind, :chdrstcd_e, :noteline01, :noteline02,"
				+ " :noteline03, :noteline04, :noteline05, :zisolname, :created_by, :created_on, :modified_by, :modified_on, "
				+ ":autocheck_status, :sampling_status, :error_details, :sampling_user_remarks, :final_user_remarks, "
				+ ":sampling_error_details, :flag1, :cheque_no, :tdstot, :gross, :total_fund_value, :bonus_amount, "
				+ ":surrender_charge, :service_tax, :surrender_value, :tax_deducted, :surrender_value_paid, :tof_flag,"
				+ " :tof_value,:valid_flag, :vip, :cust_indicator, :accnt_bal_ln_lo, :accnt_bal_lp_tr, "
				+ ":mw_mwp_tagging, :em_tagging, :k_tagging, :max_rec_date, :pay_type, :accnt_bal_lp_s, "
				+ ":accnt_bal_lc_ap, :accnt_bal_lc_cw, :accnt_bal_lc_on, :accnt_bal_le_br, :accnt_bal_ln_la,"
				+ " :accnt_bal_lp_eo, :accnt_bal_lp_fr, :accnt_bal_lp_ps, :sob, :pan_number, :pan_flag,"
				+ " :proposer_client_type, :proposer_client_id, :annual_base_premium, :sum_assured, :topup_sum_assured,"
				+ " :rcd, :product_code, :elc_benefit, :elc_valid_till_date, :elc_name_of_life_assured, :total_payment_received,"
				+ " :total_premium, :lp_tr_flag, :accnt_bal_le_rb, :accnt_bal_lc_ay, :accnt_bal_lc_az, :accnt_bal_lp_pl,"
				+ " :accnt_bal_le_ha, :accnt_bal_lc_pc, :accnt_bal_lp_hc, :accnt_bal_lp_dc, :accnt_bal_le_bd, :accnt_bal_lp_mu, "
				+ ":reqnbcde, :dependent_no, :member_no, :policy_admin_system, '" + today + "' ,'" + username + "' )";

		return groupAsiaRepo.insertSpoolG(sql, paramList);
	}

	@Override
	public void insertspool(String seq_no, String paydate, String authdate, String clntnum, String reqnno,
			String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl,
			String lgivname, String lsurename, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04,
			String cltaddr05, String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02,
			String homeph01, String homeph02, String description, String cnttype, String ctypedesc, String agntnum,
			String aggivname, String agsurname, String agntad01, String agntad02, String agntad03, String agntad04,
			String agntad05, String lndmark, String pcode, String grossprem, String pmiscchg, String sduty,
			String asgnind, String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,
			String rstaflag, String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String for_att_of, String netamt, String bankacckey, String bankdesc, String bankkey, String ifsc,
			String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode, String collamt,
			String fund_amount, String monies_date, String ptrneff, String descr, String register, String brhdesc,
			String bankcode, String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,
			String prmdetails, String mlresind, String chdrstcd_e, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, String created_by,
			String created_on, String modified_by, String modified_on, String autocheck_status, String sampling_status,
			String error_details, String sampling_user_remarks, String final_user_remarks,
			String sampling_error_details, String flag1, String cheque_no, String tdstot, String gross,
			String total_fund_value, String bonus_amount, String surrender_charge, String service_tax,
			String surrender_value, String tax_deducted, String surrender_value_paid, String tof_flag, String tof_value,
			String valid_flag, String vip, String cust_indicator, String accnt_bal_ln_lo, String accnt_bal_lp_tr,
			String mw_mwp_tagging, String em_tagging, String k_tagging, String max_rec_date, String pay_type,
			String accnt_bal_lp_s, String accnt_bal_lc_ap, String accnt_bal_lc_cw, String accnt_bal_lc_on,
			String accnt_bal_le_br, String accnt_bal_ln_la, String accnt_bal_lp_eo, String accnt_bal_lp_fr,
			String accnt_bal_lp_ps, String sob, String pan_number, String pan_flag, String proposer_client_type,
			String proposer_client_id, String annual_base_premium, String sum_assured, String topup_sum_assured,
			String rcd, String product_code, String elc_benefit, String elc_valid_till_date,
			String elc_name_of_life_assured, String total_payment_received, String total_premium, String lp_tr_flag,
			String accnt_bal_le_rb, String accnt_bal_lc_ay, String accnt_bal_lc_az, String accnt_bal_lp_pl,
			String accnt_bal_le_ha, String accnt_bal_lc_pc, String accnt_bal_lp_hc, String accnt_bal_lp_dc,
			String accnt_bal_le_bd, String accnt_bal_lp_mu, String reqnbcde, String dependent_no, String member_no,
			String policy_admin_system, List<MapSqlParameterSource> paramList) {
//		String policyNo,
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("seq_no", seq_no);
		param.addValue("paydate", paydate);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurename", lsurename);
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);
		param.addValue("description", description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedesc", ctypedesc);
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);
		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);
		param.addValue("grossprem", grossprem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);
		param.addValue("rstaflag", rstaflag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("for_att_of", for_att_of);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("collamt", collamt);
		param.addValue("fund_amount", fund_amount);
		param.addValue("monies_date", monies_date);
		param.addValue("ptrneff", ptrneff);
		param.addValue("descr", descr);
		param.addValue("register", register);
		param.addValue("brhdesc", brhdesc);
		param.addValue("bankcode", bankcode);
		param.addValue("areacdemv", areacdemv);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcd_e", chdrstcd_e);
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);
		param.addValue("created_by", created_by);
		param.addValue("created_on", created_on);
		param.addValue("modified_by", modified_by);
		param.addValue("modified_on", modified_on);
		param.addValue("autocheck_status", autocheck_status);
		param.addValue("sampling_status", sampling_status);
		param.addValue("error_details", error_details);
		param.addValue("sampling_user_remarks", sampling_user_remarks);
		param.addValue("final_user_remarks", final_user_remarks);
		param.addValue("sampling_error_details", sampling_error_details);
		param.addValue("flag1", flag1);
		param.addValue("cheque_no", cheque_no);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("total_fund_value", total_fund_value);
		param.addValue("bonus_amount", bonus_amount);
		param.addValue("surrender_charge", surrender_charge);
		param.addValue("service_tax", service_tax);
		param.addValue("surrender_value", surrender_value);
		param.addValue("tax_deducted", tax_deducted);
		param.addValue("surrender_value_paid", surrender_value_paid);
		param.addValue("tof_flag", tof_flag);
		param.addValue("tof_value", tof_value);
		param.addValue("valid_flag", valid_flag);
		param.addValue("vip", vip);
		param.addValue("cust_indicator", cust_indicator);
		param.addValue("accnt_bal_ln_lo", accnt_bal_ln_lo);
		param.addValue("accnt_bal_lp_tr", accnt_bal_lp_tr);
		param.addValue("mw_mwp_tagging", mw_mwp_tagging);
		param.addValue("em_tagging", em_tagging);
		param.addValue("k_tagging", k_tagging);
		param.addValue("max_rec_date", max_rec_date);
		param.addValue("pay_type", pay_type);
		param.addValue("accnt_bal_lp_s", accnt_bal_lp_s);
		param.addValue("accnt_bal_lc_ap", accnt_bal_lc_ap);
		param.addValue("accnt_bal_lc_cw", accnt_bal_lc_cw);
		param.addValue("accnt_bal_lc_on", accnt_bal_lc_on);
		param.addValue("accnt_bal_le_br", accnt_bal_le_br);
		param.addValue("accnt_bal_ln_la", accnt_bal_ln_la);
		param.addValue("accnt_bal_lp_eo", accnt_bal_lp_eo);
		param.addValue("accnt_bal_lp_fr", accnt_bal_lp_fr);
		param.addValue("accnt_bal_lp_ps", accnt_bal_lp_ps);
		param.addValue("sob", sob);
		param.addValue("pan_number", pan_number);
		param.addValue("pan_flag", pan_flag);
		param.addValue("proposer_client_type", proposer_client_type);
		param.addValue("proposer_client_id", proposer_client_id);
		param.addValue("annual_base_premium", annual_base_premium);
		param.addValue("sum_assured", sum_assured);
		param.addValue("topup_sum_assured", topup_sum_assured);
		param.addValue("rcd", rcd);
		param.addValue("product_code", product_code);
		param.addValue("elc_benefit", elc_benefit);
		param.addValue("elc_valid_till_date", elc_valid_till_date);
		param.addValue("elc_name_of_life_assured", elc_name_of_life_assured);
		param.addValue("total_payment_received", total_payment_received);
		param.addValue("total_premium", total_premium);
		param.addValue("lp_tr_flag", lp_tr_flag);
		param.addValue("accnt_bal_le_rb", accnt_bal_le_rb);
		param.addValue("accnt_bal_lc_ay", accnt_bal_lc_ay);
		param.addValue("accnt_bal_lc_az", accnt_bal_lc_az);
		param.addValue("accnt_bal_lp_pl", accnt_bal_lp_pl);
		param.addValue("accnt_bal_le_ha", accnt_bal_le_ha);
		param.addValue("accnt_bal_lc_pc", accnt_bal_lc_pc);
		param.addValue("accnt_bal_lp_hc", accnt_bal_lp_hc);
		param.addValue("accnt_bal_lp_dc", accnt_bal_lp_dc);
		param.addValue("accnt_bal_le_bd", accnt_bal_le_bd);
		param.addValue("accnt_bal_lp_mu", accnt_bal_lp_mu);
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependent_no", dependent_no);
		param.addValue("member_no", member_no);
		param.addValue("policy_admin_system", policy_admin_system);
		paramList.add(param);

	}
//===================================================================================================================================================================

	@Override
	public String insertDiscrepancy(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_groupAsiaDiscrpancy]");
		String sql = "insert into [payout].[dbo].[tbl_groupAsiaDiscrpancy](PRN,Status,Reason,ConfirmationReceivedBy,upl_date,upl_name) values "
				+ "(:prn,:status,:reason,:confirmationreceivedby,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertDiscrpancy(sql, paramList);
	}

	@Override
	public void insertDiscrepancy(String prn, String status, String reason, String confirmationreceivedby,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prn", prn);
		param.addValue("status", status);
		param.addValue("reason", reason);
		param.addValue("confirmationreceivedby", confirmationreceivedby);
		paramList.add(param);
	}

//===================================================================================================================================================================

	@Override
	public String insertMasterChecklist(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_GroupMasterChecklist]");
		String sql = "insert into [payout].[dbo].[Tbl_GroupMasterChecklist]([MasterCode],[ProductCode],[ApplicationNo],[MasterPolicyNo],"
				+ "[AssigneeCode],[MasterNAME],[BankAccountNo],[BankName],[NMCode],[IFSCcode],[PolicystatusFreelook],"
				+ "[CallLogUnderRefundPremiums],[CallLogNewBusinessRefund],[LoanCancellation],[NewBusinessRefund],[ExcessRefund],"
				+ "[Surrender],[NOCGivenMaster],[AccountAuthenticationStatus],[AccountAuthenticationDate],[NameAsperBank],[NameMatch],"
				+ "[upl_date],[upl_name]) values (:masterCode,:productCode,:applicationNo,:masterPolicyNo,"
				+ ":assigneeCode,:masterName,:bankAccountNo,:bankName,:nmCode,:ifscCode,:callLogPolicyStatusIsFreelook,"
				+ ":callLogUnderRefundOfPremiums,:callLogUnderNewBusinessRefund,:freelookRefundOfPremiumLoanCancellation,:newBusinessRefund,"
				+ ":excessRefund,:surrender,:nocGivenByMasterForSurrenderAndFreelookOnly,:accountAuthenticationStatus,:accountAuthenticationDate"
				+ ",:nameAsPerBank,:nameMatch,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterChecklist(sql, paramList);
	}

	@Override
	public void insertMasterChecklist(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String assigneeCode, String masterName, String bankAccountNo, String bankName,
			String nmCode, String ifscCode, String callLogPolicyStatusIsFreelook, String callLogUnderRefundOfPremiums,
			String callLogUnderNewBusinessRefund, String freelookRefundOfPremiumLoanCancellation,
			String newBusinessRefund, String excessRefund, String surrender,
			String nocGivenByMasterForSurrenderAndFreelookOnly, String accountAuthenticationStatus,
			String accountAuthenticationDate, String nameAsPerBank, String nameMatch,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("masterCode", masterCode);
		param.addValue("productCode", productCode);
		param.addValue("applicationNo", applicationNo);
		param.addValue("masterPolicyNo", masterPolicyNo);
		param.addValue("assigneeCode", assigneeCode);
		param.addValue("masterName", masterName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("bankName", bankName);
		param.addValue("nmCode", nmCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("callLogPolicyStatusIsFreelook", callLogPolicyStatusIsFreelook);
		param.addValue("callLogUnderRefundOfPremiums", callLogUnderRefundOfPremiums);
		param.addValue("callLogUnderNewBusinessRefund", callLogUnderNewBusinessRefund);
		param.addValue("freelookRefundOfPremiumLoanCancellation", freelookRefundOfPremiumLoanCancellation);
		param.addValue("newBusinessRefund", newBusinessRefund);
		param.addValue("excessRefund", excessRefund);
		param.addValue("surrender", surrender);
		param.addValue("nocGivenByMasterForSurrenderAndFreelookOnly", nocGivenByMasterForSurrenderAndFreelookOnly);
		param.addValue("accountAuthenticationStatus", accountAuthenticationStatus);
		param.addValue("accountAuthenticationDate", accountAuthenticationDate);
		param.addValue("nameAsPerBank", nameAsPerBank);
		param.addValue("nameMatch", nameMatch);
		paramList.add(param);
	}

	@Override
	public String insertIcicilist(List<MapSqlParameterSource> paramList2, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_GroupMasterChecklistICICI]");
		String sql = "insert into [payout].[dbo].[Tbl_GroupMasterChecklistICICI]([LANCode],[CollectionDisbursementAccountNo],[Product],[upl_date],[upl_name]) values "
				+ "(:lanCode,:collectionAccountno,:product,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterChecklistICICI(sql, paramList2);

	}

	@Override
	public void insertIcicilist(String lanCode, String collectionAccountno, String product,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("lanCode", lanCode);
		param.addValue("collectionAccountno", collectionAccountno);
		param.addValue("product", product);
		paramList2.add(param);

	}

	// ===================================================================================================================================================================

	@Override
	public String insertMasterChecklistClaims(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GAMasterClaims]");
		String sql = "insert into [payout].[dbo].[tbl_GAMasterClaims]([Master_Code],[Product_Code],[Application_No],[Master_Policy],"
				+ "[Source_Code_Agent_Code],[Assignee_Code],[Master_NAME],[Bank_Account_No],[Bank_Name],[NM_Code],[IFSC_Code],"
				+ "[Remarks],[Account_Authentication_Status],[Account_Authentication_Date],[Name_As_per_Bank],[Name_Match],"
				+ "[SPOC],[upl_date],[upl_name]) values (:masterCode,:productCode,:applicationNo,:masterPolicyNo,:sourceCode,"
				+ ":assigneeCode,:masterName,:bankAccountNo,:bankName,:nmCode,:ifscCode,:remarks,"
				+ ":accountAuthenticationstatus,:accountAuthenticationdate,:nameAsperBank,:nameMatch,:sPOC,'" + today
				+ "',('" + username + "'))";
		return groupAsiaRepo.insertMasterChecklistCliams(sql, paramList);
	}

	@Override
	public void insertMasterChecklistClaims(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccountNo,
			String bankName, String nmCode, String ifscCode, String remarks, String accountAuthenticationstatus,
			String accountAuthenticationdate, String nameAsperBank, String nameMatch, String sPOC,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("masterCode", masterCode);
		param.addValue("productCode", productCode);
		param.addValue("applicationNo", applicationNo);
		param.addValue("masterPolicyNo", masterPolicyNo);
		param.addValue("sourceCode", sourceCode);
		param.addValue("assigneeCode", assigneeCode);
		param.addValue("masterName", masterName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("bankName", bankName);
		param.addValue("nmCode", nmCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("remarks", remarks);
		param.addValue("accountAuthenticationstatus", accountAuthenticationstatus);
		param.addValue("accountAuthenticationdate", accountAuthenticationdate);
		param.addValue("nameAsperBank", nameAsperBank);
		param.addValue("nameMatch", nameMatch);
		param.addValue("sPOC", sPOC);
		paramList.add(param);
	}

	// ===================================================================================================================================================================

	@Override
	public String insertMasterCheckCode(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_gruopAsiaMasterCode]");
		String sql = "insert into [payout].[dbo].[tbl_gruopAsiaMasterCode]([PolicyNo_MBRNO],[PolicyNo],[MBRNO_DPNTNO],[MasterCode],[SubsidaryCode],[upl_date],[upl_name]) values "
				+ "(:policynombrno,:policyno,:mbrno_dpntno,:mastercode,:subsidarycode,'" + today + "',('" + username
				+ "'))";
		return groupAsiaRepo.insertMasterCode(sql, paramList);
	}

	@Override
	public void insertMasterCheckCode(String policynombrno, String policyno, String mbrno_dpntno, String mastercode,
			String subsidarycode, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policynombrno", policynombrno);
		param.addValue("policyno", policyno);
		param.addValue("mbrno_dpntno", mbrno_dpntno);
		param.addValue("mastercode", mastercode);
		param.addValue("subsidarycode", subsidarycode);
		paramList.add(param);

	}
//===================================================================================================================================================================

	@Override
	public String insertReOneRepoMis(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaReOneRepoMis]");
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GAMisOneRs]");

		String sql = "insert into [payout].[dbo].[tbl_GAMisOneRs]([POLICY_NO],[LIFE_ASIA_COMPLETE_NAME],[ACCOUNT_NO],[IFSC_CODE],[PAYMENT_REASON],[UPLOADED_BY],[UPLOADED_ON],[BANK_BENE_NAME],[BANK_STATUS],[BANK_REF_NO],[STATUS_REMARK],[STATUS],[BANKRRN],[NAME_MATCH_PERCENTAGE],[NAME_MATCHED],[upl_date],[upl_name]) values "
				+ "(:policyNo,:lifeAsiaCompleteName,:accountNo,:ifscCode,:paymentReason,:uploadedBy,:uploadedOn,:bankBenName,"
				+ ":bankStatus,:bankRefNo,:statusRemark,:status,:bankrrn,:nameMatchPercentage,:nameMatched,'" + today
				+ "',('" + username + "'))";
		return groupAsiaRepo.insertReOne(sql, paramList);
	}

	@Override
	public void insertReOneRepoMis(String policyNo, String lifeAsiaCompleteName, String accountNo, String ifscCode,
			String paymentReason, String uploadedBy, String uploadedOn, String bankBenName, String bankStatus,
			String bankRefNo, String statusRemark, String status, String bankrrn, String nameMatchPercentage,
			String nameMatched, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("lifeAsiaCompleteName", lifeAsiaCompleteName);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("paymentReason", paymentReason);
		param.addValue("uploadedBy", uploadedBy);
		param.addValue("uploadedOn", uploadedOn);
		param.addValue("bankBenName", bankBenName);
		param.addValue("bankStatus", bankStatus);
		param.addValue("bankRefNo", bankRefNo);
		param.addValue("statusRemark", statusRemark);
		param.addValue("status", status);
		param.addValue("bankrrn", bankrrn);
		param.addValue("nameMatchPercentage", nameMatchPercentage);
		param.addValue("nameMatched", nameMatched);
		paramList.add(param);
	}

//===================================================================================================================================================================

	@Override
	public String insertIplReport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaIPLReport]");
		String sql = "insert into [payout].[dbo].[tbl_GroupAsiaIPLReport]([SerialNo],[Date],[ChequeNo],[ClientNo],[AdvisorNo],[BeneficiaryName],[Amount],[AreaCode],[Branch],[OldChequeNo],[Address1],[Address2],[Address3],[City],[State],[Pincode],[Address4],[Category],[Cycle],[Gross],[TDS],[ServiceTax],[NetAmount],[DebitAccountNo],[CreditAccount],[Date1],[IFSCCode],[UTRNo],[ModeOfPay],[Status],[BatchNo],[PaymentRefNo],[CustRemarks],[UserCreditReference],[CreditNarration],[upl_date],[upl_name]) values "
				+ "(:serialNo,:date,:chequeNo,:clientNo,:advisorNo,:beneficiaryName,:amount,:areaCode,:branch,:oldChequeNo,"
				+ ":address1,:address2,:address3,:city,:state,:pincode,:address4,:category,:cycle,:gross,:tds,"
				+ ":serviceTax,:netAmount,:debitAccountNo,:creditAccount,:date1,:ifscCode,:utrNo,:modeOfPay,"
				+ ":status,:batchNo,:paymentRefNo,:custRemarks,:userCreditReference,:creditNarration,'" + today + "',('"
				+ username + "'))";
		return groupAsiaRepo.insertIpl(sql, paramList);
	}

	@Override
	public void insertIplReport(String serialNo, String date, String chequeNo, String clientNo, String advisorNo,
			String beneficiaryName, String amount, String areaCode, String branch, String oldChequeNo, String address1,
			String address2, String address3, String city, String state, String pincode, String address4,
			String category, String cycle, String gross, String tds, String serviceTax, String netAmount,
			String debitAccountNo, String creditAccount, String date1, String ifscCode, String utrNo, String modeOfPay,
			String status, String batchNo, String paymentRefNo, String custRemarks, String userCreditReference,
			String creditNarration, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("serialNo", serialNo);
		param.addValue("date", date);
		param.addValue("chequeNo", chequeNo);
		param.addValue("clientNo", clientNo);
		param.addValue("advisorNo", advisorNo);
		param.addValue("beneficiaryName", beneficiaryName);
		param.addValue("amount", amount);
		param.addValue("areaCode", areaCode);
		param.addValue("branch", branch);
		param.addValue("oldChequeNo", oldChequeNo);
		param.addValue("address1", address1);
		param.addValue("address2", address2);
		param.addValue("address3", address3);
		param.addValue("city", city);
		param.addValue("state", state);
		param.addValue("pincode", pincode);
		param.addValue("address4", address4);
		param.addValue("category", category);
		param.addValue("cycle", cycle);
		param.addValue("gross", pincode);
		param.addValue("tds", address4);
		param.addValue("serviceTax", category);
		param.addValue("netAmount", netAmount);
		param.addValue("debitAccountNo", debitAccountNo);
		param.addValue("creditAccount", creditAccount);
		param.addValue("date1", date1);
		param.addValue("ifscCode", ifscCode);
		param.addValue("utrNo", utrNo);
		param.addValue("modeOfPay", modeOfPay);
		param.addValue("status", status);
		param.addValue("batchNo", batchNo);
		param.addValue("paymentRefNo", paymentRefNo);
		param.addValue("custRemarks", custRemarks);
		param.addValue("userCreditReference", userCreditReference);
		param.addValue("creditNarration", creditNarration);
		paramList.add(param);

	}

//===================================================================================================================================================================

	@Override
	public String insertPrn(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaFinalRemark]");
		String sql = "insert into [payout].[dbo].[tbl_GroupAsiaFinalRemark]([Prn],[Status],[Reason],[confirmationReceived],[upl_date],[upl_name]) values "
				+ "(:prn,:status,:reason,:confirmationReceived,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertFinalRem(sql, paramList);
	}

	@Override
	public void insertPrn(String prn, String status, String reason, String confirmationReceived,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prn", prn);
		param.addValue("status", status);
		param.addValue("reason", reason);
		param.addValue("confirmationReceived", confirmationReceived);
		paramList.add(param);

	}

	// ===================================================================================================================================================================

	@Override
	public String insertTds(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaIPLReport]");
		String sql = "insert into [payout].[dbo].[tbl_TDS]([Prn],[Status],[upl_date],[upl_name]) values "
				+ "(:prn,:status,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertFinalRem(sql, paramList);
	}

	@Override
	public void insertTds(String prn, String status, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prn", prn);
		param.addValue("status", status);
		paramList.add(param);

	}
//===================================================================================================================================================================

	@Override
	public String insertMasterRequiredFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GAMasterRequiredFile]");
		String sql = "insert into [payout].[dbo].[tbl_GAMasterRequiredFile]([PRN],[CHDRNUM],[DEPENDENT_NO],[MEMBER_NO],[Policy_number],[Master_code],[SUBSNUM],[upl_date],[upl_name]) values "
				+ "(:prn,:chdrnum,:dependentNo,:memberNo,:policyNumber,:masterCode,:subsnum,'" + today + "',('"
				+ username + "'))";
		return groupAsiaRepo.insertMasterRequiredFile(sql, paramList);
	}

	@Override
	public void insertMasterRequiredFile(String prn, String chdrnum, String dependentNo, String memberNo,
			String policyNumber, String masterCode, String subsnum, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prn", prn);
		param.addValue("chdrnum", chdrnum);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyNumber", policyNumber);
		param.addValue("masterCode", masterCode);
		param.addValue("subsnum", subsnum);
		paramList.add(param);

	}

//===================================================================================================================================================================

	@Override
	public String insertDisspoolStatus(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GADisSpoolStatus]");
		String sql = "insert into [payout].[dbo].[tbl_GADisSpoolStatus]([REQNNO],[AUTHDATE],[CLNTNUM],[PAYAMT],[TDSTOT],[GROSS],[REQNTYPE],[CHDRNUM],[LGIVNAME],[LSURNAME],[CNTTYPE],[CTYPEDES],[PYMTSURC],[PAYMENT_REF_NO],[PAYMENT_STATUS],[PAY_TYPE],[SAMPLING_STATUS],[EXCEPTION_STATUS],[TDS_STATUS],[PICKED_FOR_DISBURSAL],[DISBURSAL_DATE],[DMS_BASE_UPLOAD_FLAG],[DMS_DISBURSAL_UPLOAD_FLAG],[DMS_REJECTION_UPLOAD_FLAG],[DMS_REVERSE_UPLOAD_FLAG],[DMS_AIRWAY_UPLOAD_FLAG],[REVERSAL_STATUS],[REVERSAL_PRN],[SPAARC_CALL_STATUS],[BANK_PAYTYPE],[CHEQUE_SORTING_FLAG],[DISBURSAL_FINAL_STATUS],[BANKACCKEY],[REJECTION_REASON],[SEQUENCE_NO],[EXCEPTION_REMARKS],[SAMPLING_REMARK],[REVERSAL_REMARKS],[DEPENDENT_NO],[MEMBER_NO],[POLICY_ADMIN_SYSTEM],[upl_date],[upl_name]) values "
				+ "(:reqnno, :authdate, :clntnum, :payamt, :tdstot, :gross, :reqntype, :chdrnum, :lgivname, :lsurename, :cnttype, :ctypedes, :pymtsurc, :paymentRefNo, :paymentStatus, :payType, :samplingStatus, :exceptionStatus, :tdsStatus, :pickedForDisbursal, :disbursalDate, :dmsBaseUploadFlag, :dmsDisbursalUploadFlag, :dmsRejectionUploadFlag, :dmsReverseUploadFlag, :dmsAirwayUploadFlag, :reversalStatus, :reversalPrn, :spaarcCallStatus, :bankPaytype, :chequeSortingFlag, :disbursalFinalStatus, :bankAccKey, :rejectionReason, :sequenceNo, :exceptionRemarks, :samplingRemark, :reversalRemarks, :dependentNo, :memberNo, :policyAdminSystem,'"
				+ today + "',('" + username + "'))";

		return groupAsiaRepo.insertDisStatusFile(sql, paramList);
	}

	@Override
	public void insertDisspoolStatus(String reqnno, String authdate, String clntnum, String payamt, String tdstot,
			String gross, String reqntype, String chdrnum, String lgivname, String lsurename, String cnttype,
			String ctypedes, String pymtsurc, String paymentRefNo, String paymentStatus, String payType,
			String samplingStatus, String exceptionStatus, String tdsStatus, String pickedForDisbursal,
			String disbursalDate, String dmsBaseUploadFlag, String dmsDisbursalUploadFlag,
			String dmsRejectionUploadFlag, String dmsReverseUploadFlag, String dmsAirwayUploadFlag,
			String reversalStatus, String reversalPrn, String spaarcCallStatus, String bankPaytype,
			String chequeSortingFlag, String disbursalFinalStatus, String bankAccKey, String rejectionReason,
			String sequenceNo, String exceptionRemarks, String samplingRemark, String reversalRemarks,
			String dependentNo, String memberNo, String policyAdminSystem, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("reqnno", reqnno);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("payamt", payamt);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurename", lsurename);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("paymentRefNo", paymentRefNo);
		param.addValue("paymentStatus", paymentStatus);
		param.addValue("payType", payType);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("exceptionStatus", exceptionStatus);
		param.addValue("tdsStatus", tdsStatus);
		param.addValue("pickedForDisbursal", pickedForDisbursal);
		param.addValue("disbursalDate", disbursalDate);
		param.addValue("dmsBaseUploadFlag", dmsBaseUploadFlag);
		param.addValue("dmsDisbursalUploadFlag", dmsDisbursalUploadFlag);
		param.addValue("dmsRejectionUploadFlag", dmsRejectionUploadFlag);
		param.addValue("dmsReverseUploadFlag", dmsReverseUploadFlag);
		param.addValue("dmsAirwayUploadFlag", dmsAirwayUploadFlag);
		param.addValue("reversalStatus", reversalStatus);
		param.addValue("reversalPrn", reversalPrn);
		param.addValue("spaarcCallStatus", spaarcCallStatus);
		param.addValue("bankPaytype", bankPaytype);
		param.addValue("chequeSortingFlag", chequeSortingFlag);
		param.addValue("disbursalFinalStatus", disbursalFinalStatus);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("rejectionReason", rejectionReason);
		param.addValue("sequenceNo", sequenceNo);
		param.addValue("exceptionRemarks", exceptionRemarks);
		param.addValue("samplingRemark", samplingRemark);
		param.addValue("reversalRemarks", reversalRemarks);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);
		paramList.add(param);


	}

	// ===================================================================================================================================================================

	
	@Override
	public String insertMasterFileConso(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[MasterFileConso]");
//		String sql = "insert into [payout].[dbo].[MasterFileConso]([date],[master1rs_ac],[tf1],[master1rs_ifsc],[tf2],[master1rs_name],[tf3],[bank_status],[ibank_upload_time],[final_status],[confirmation_received],[cordys],[cordys_disbursal_date_21],[cordys_reversal_27],[cordys_status_32],[rejection_reason_34],[disbursal_date],[status_decision],[remarks],[status],[utrn],[countif],[customer_name],[paydate],[authdate],[clntnum],[reqnno],[cheqno],[payamt],[reqntype],[chdrnum],[ttmprcno],[salutl],[lgivname],[lsurname],[cnttype],[ctypedes],[agntnum],[lanno],[pymtsurc],[netamt],[bankacckey],[bankdesc],[bankkey],[ifsc],[descr],[cownnum],[tdstot],[gross],[reqnbcde],[dependent_no],[member_no],[policy_number],[master_code],[subsnum],[spool],[upl_date],[upl_name]) values "
//				+ "(:date, :master1rs_ac, :tf1, :master1rs_ifsc, :tf2, :master1rs_name, :tf3, :bank_status, :ibank_upload_time, :final_status, :confirmation_received, :cordys, :cordys_disbursal_date_21, :cordys_reversal_27, :cordys_status_32, :rejection_reason_34, :disbursal_date, :status_decision, :remarks, :status, :utrn, :countif, :customer_name, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cnttype, :ctypedes, :agntnum, :lanno, :pymtsurc, :netamt, :bankacckey, :bankdesc, :bankkey, :ifsc, :descr, :cownnum, :tdstot, :gross, :reqnbcde, :dependent_no, :member_no, :policy_number, :master_code, :subsnum, :spool,'"
//				+ today + "',('" + username + "')) WHERE NOT EXISTS (\r\n"
//						+ "    SELECT 1 \r\n"
//						+ "    FROM [payout].[dbo].[MasterFileConso] \r\n"
//						+ "    WHERE reqnno = :reqnno)";
		
		jdbctemplate.update("truncate table [payout].[dbo].[MasterFileConso]");

//				"([date],[master1rs_ac],[tf1],[master1rs_ifsc],[tf2],[master1rs_name],[tf3],[bank_status],[ibank_upload_time],[final_status],[confirmation_received],[cordys],[cordys_disbursal_date_21],[cordys_reversal_27],[cordys_status_32],[rejection_reason_34],[disbursal_date],[status_decision],[remarks],[status],[utrn],[countif],[customer_name],[paydate],[authdate],[clntnum],[reqnno],[cheqno],[payamt],[reqntype],[chdrnum],[ttmprcno],[salutl],[lgivname],[lsurname],[cnttype],[ctypedes],[agntnum],[lanno],[pymtsurc],[netamt],[bankacckey],[bankdesc],[bankkey],[ifsc],[descr],[cownnum],[tdstot],[gross],[reqnbcde],[dependent_no],[member_no],[policy_number],[master_code],[subsnum],[spool],[upl_date],[upl_name]) " +
//
//				"SELECT :date, :master1rs_ac, :tf1, :master1rs_ifsc, :tf2, :master1rs_name, :tf3, :bank_status, :ibank_upload_time, :final_status, :confirmation_received, :cordys, :cordys_disbursal_date_21, :cordys_reversal_27, :cordys_status_32, :rejection_reason_34, :disbursal_date, :status_decision, :remarks, :status, :utrn, :countif, :customer_name, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cnttype, :ctypedes, :agntnum, :lanno, :pymtsurc, :netamt, :bankacckey, :bankdesc, :bankkey, :ifsc, :descr, :cownnum, :tdstot, :gross, :reqnbcde, :dependent_no, :member_no, :policy_number, :master_code, :subsnum, :spool, '" + today +"', ('" + username + "') " +
//
//				"WHERE NOT EXISTS (SELECT 1 FROM [payout].[dbo].[MasterFileConso] WHERE reqnno = :reqnno)";
		
		
//		String sql = "insert into [payout].[dbo].[tbl_GADisSpoolStatus]([REQNNO],[AUTHDATE],[CLNTNUM],[PAYAMT],[TDSTOT],[GROSS],[REQNTYPE],[CHDRNUM],[LGIVNAME],[LSURNAME],[CNTTYPE],[CTYPEDES],[PYMTSURC],[PAYMENT_REF_NO],[PAYMENT_STATUS],[PAY_TYPE],[SAMPLING_STATUS],[EXCEPTION_STATUS],[TDS_STATUS],[PICKED_FOR_DISBURSAL],[DISBURSAL_DATE],[DMS_BASE_UPLOAD_FLAG],[DMS_DISBURSAL_UPLOAD_FLAG],[DMS_REJECTION_UPLOAD_FLAG],[DMS_REVERSE_UPLOAD_FLAG],[DMS_AIRWAY_UPLOAD_FLAG],[REVERSAL_STATUS],[REVERSAL_PRN],[SPAARC_CALL_STATUS],[BANK_PAYTYPE],[CHEQUE_SORTING_FLAG],[DISBURSAL_FINAL_STATUS],[BANKACCKEY],[REJECTION_REASON],[SEQUENCE_NO],[EXCEPTION_REMARKS],[SAMPLING_REMARK],[REVERSAL_REMARKS],[DEPENDENT_NO],[MEMBER_NO],[POLICY_ADMIN_SYSTEM],[upl_date],[upl_name]) values "
//				+ "(:reqnno, :authdate, :clntnum, :payamt, :tdstot, :gross, :reqntype, :chdrnum, :lgivname, :lsurename, :cnttype, :ctypedes, :pymtsurc, :paymentRefNo, :paymentStatus, :payType, :samplingStatus, :exceptionStatus, :tdsStatus, :pickedForDisbursal, :disbursalDate, :dmsBaseUploadFlag, :dmsDisbursalUploadFlag, :dmsRejectionUploadFlag, :dmsReverseUploadFlag, :dmsAirwayUploadFlag, :reversalStatus, :reversalPrn, :spaarcCallStatus, :bankPaytype, :chequeSortingFlag, :disbursalFinalStatus, :bankAccKey, :rejectionReason, :sequenceNo, :exceptionRemarks, :samplingRemark, :reversalRemarks, :dependentNo, :memberNo, :policyAdminSystem,'"
//				+ today + "',('" + username + "'))";
		
		String sql = "INSERT INTO [payout].[dbo].[MasterFileConso] " +
				"([date],[master1rs_ac],[tf1],[master1rs_ifsc],[tf2],[master1rs_name],[tf3],[bank_status],[ibank_upload_time],[final_status],[confirmation_received],[cordys],[cordys_disbursal_date_21],[cordys_reversal_27],[cordys_status_32],[rejection_reason_34],[disbursal_date],[status_decision],[remarks],[status],[utrn],[countif],[customer_name],[paydate],[authdate],[clntnum],[reqnno],[cheqno],[payamt],[reqntype],[chdrnum],[ttmprcno],[salutl],[lgivname],[lsurname],[cnttype],[ctypedes],[agntnum],[lanno],[pymtsurc],[netamt],[bankacckey],[bankdesc],[bankkey],[ifsc],[descr],[cownnum],[tdstot],[gross],[reqnbcde],[dependent_no],[member_no],[policy_number],[master_code],[subsnum],[spool],[upl_date],[upl_name]) " +

				"SELECT :date, :master1rs_ac, :tf1, :master1rs_ifsc, :tf2, :master1rs_name, :tf3, :bank_status, :ibank_upload_time, :final_status, :confirmation_received, :cordys, :cordys_disbursal_date_21, :cordys_reversal_27, :cordys_status_32, :rejection_reason_34, :disbursal_date, :status_decision, :remarks, :status, :utrn, :countif, :customer_name, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cnttype, :ctypedes, :agntnum, :lanno, :pymtsurc, :netamt, :bankacckey, :bankdesc, :bankkey, :ifsc, :descr, :cownnum, :tdstot, :gross, :reqnbcde, :dependent_no, :member_no, :policy_number, :master_code, :subsnum, :spool, '" + today +"', '" + username + "'";

		return groupAsiaRepo.insertMasterFileConsoFile(sql, paramList);
	
	}

	@Override
	public void insertMasterFileConso(String date, String master1rs_ac, String tf1, String master1rs_ifsc, String tf2,
			String master1rs_name, String tf3, String bank_status, String ibank_upload_time, String final_status,
			String confirmation_received, String cordys, String cordys_disbursal_date_21, String cordys_reversal_27,
			String cordys_status_32, String rejection_reason_34, String disbursal_date, String status_decision,
			String remarks, String status, String utrn, String countif, String customer_name, String paydate,
			String authdate, String clntnum, String reqnno, String cheqno, String payamt, String reqntype,
			String chdrnum, String ttmprcno, String salutl, String lgivname, String lsurname, String cnttype,
			String ctypedes, String agntnum, String lanno, String pymtsurc, String netamt, String bankacckey,
			String bankdesc, String bankkey, String ifsc, String descr, String cownnum, String tdstot, String gross,
			String reqnbcde, String dependent_no, String member_no, String policy_number, String master_code,
			String subsnum ,String spool  ,List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("date", date);
		param.addValue("master1rs_ac", master1rs_ac);
		param.addValue("tf1", tf1);
		param.addValue("master1rs_ifsc", master1rs_ifsc);
		param.addValue("tf2", tf2);
		param.addValue("master1rs_name", master1rs_name);
		param.addValue("tf3", tf3);
		param.addValue("bank_status", bank_status);
		param.addValue("ibank_upload_time", ibank_upload_time);
		param.addValue("final_status", final_status);
		param.addValue("confirmation_received", confirmation_received);
		param.addValue("cordys", cordys);
		param.addValue("cordys_disbursal_date_21", cordys_disbursal_date_21);
		param.addValue("cordys_reversal_27", cordys_reversal_27);
		param.addValue("cordys_status_32", cordys_status_32);
		param.addValue("rejection_reason_34", rejection_reason_34);
		param.addValue("disbursal_date", disbursal_date);
		param.addValue("status_decision", status_decision);
		param.addValue("remarks", remarks);
		param.addValue("status", status);
		param.addValue("utrn", utrn);
		param.addValue("countif", countif);
		param.addValue("customer_name", customer_name);
		param.addValue("paydate", paydate);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("agntnum", agntnum);
		param.addValue("lanno", lanno);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("descr", descr);
		param.addValue("cownnum", cownnum);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependent_no", dependent_no);
		param.addValue("member_no", member_no);
		param.addValue("policy_number", policy_number);
		param.addValue("master_code", master_code);
		param.addValue("subsnum", subsnum);
		param.addValue("spool", spool);
		paramList.add(param);

	}
// ===================================================================================================================================================================



	

	@Override
	public String insertChequeMasterFileConso(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaChqMasterFileConso]");
		
		
		String sql = "INSERT INTO [payout].[dbo].[tbl_GroupAsiaChqMasterFileConso] " +
				"([date],[master1rs_ac],[tf1],[master1rs_ifsc],[tf2],[master1rs_name],[tf3],[bank_status],[ibank_upload_time],[final_status],[confirmation_received],[cordys],[cordys_disbursal_date_21],[cordys_reversal_27],[cordys_status_32],[rejection_reason_34],[disbursal_date],[status_decision],[remarks],[status],[AWB No],[Dispatch date],[countif],[customer_name],[paydate],[authdate],[clntnum],[reqnno],[cheqno],[payamt],[reqntype],[chdrnum],[ttmprcno],[salutl],[lgivname],[lsurname],[cnttype],[ctypedes],[agntnum],[lanno],[pymtsurc],[netamt],[bankacckey],[bankdesc],[bankkey],[ifsc],[descr],[cownnum],[tdstot],[gross],[reqnbcde],[dependent_no],[member_no],[policy_number],[master_code],[subsnum],[spool],[upl_date],[upl_name]) " +

				"SELECT :date, :master1rs_ac, :tf1, :master1rs_ifsc, :tf2, :master1rs_name, :tf3, :bank_status, :ibank_upload_time, :final_status, :confirmation_received, :cordys, :cordys_disbursal_date_21, :cordys_reversal_27, :cordys_status_32, :rejection_reason_34, :disbursal_date, :status_decision, :remarks, :status, :aWBNo,:dispatchdate, :countif, :customer_name, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cnttype, :ctypedes, :agntnum, :lanno, :pymtsurc, :netamt, :bankacckey, :bankdesc, :bankkey, :ifsc, :descr, :cownnum, :tdstot, :gross, :reqnbcde, :dependent_no, :member_no, :policy_number, :master_code, :subsnum, :spool, '" + today +"', '" + username + "'";

		return groupAsiaRepo.insertChequeMasterFileConsoFile(sql, paramList);

	}

	@Override
	public void insertChequeMasterFileConso(String date, String master1rs_ac, String tf1, String master1rs_ifsc,
			String tf2, String master1rs_name, String tf3, String bank_status, String ibank_upload_time,
			String final_status, String confirmation_received, String cordys, String cordys_disbursal_date_21,
			String cordys_reversal_27, String cordys_status_32, String rejection_reason_34, String disbursal_date,
			String status_decision, String remarks, String status, String aWBNo, String dispatchdate, String countif,
			String customer_name, String paydate, String authdate, String clntnum, String reqnno, String cheqno,
			String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cnttype, String ctypedes, String agntnum, String lanno, String pymtsurc,
			String netamt, String bankacckey, String bankdesc, String bankkey, String ifsc, String descr,
			String cownnum, String tdstot, String gross, String reqnbcde, String dependent_no, String member_no,
			String policy_number, String master_code, String subsnum, String spool, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("date", date);
		param.addValue("master1rs_ac", master1rs_ac);
		param.addValue("tf1", tf1);
		param.addValue("master1rs_ifsc", master1rs_ifsc);
		param.addValue("tf2", tf2);
		param.addValue("master1rs_name", master1rs_name);
		param.addValue("tf3", tf3);
		param.addValue("bank_status", bank_status);
		param.addValue("ibank_upload_time", ibank_upload_time);
		param.addValue("final_status", final_status);
		param.addValue("confirmation_received", confirmation_received);
		param.addValue("cordys", cordys);
		param.addValue("cordys_disbursal_date_21", cordys_disbursal_date_21);
		param.addValue("cordys_reversal_27", cordys_reversal_27);
		param.addValue("cordys_status_32", cordys_status_32);
		param.addValue("rejection_reason_34", rejection_reason_34);
		param.addValue("disbursal_date", disbursal_date);
		param.addValue("status_decision", status_decision);
		param.addValue("remarks", remarks);
		param.addValue("status", status);
		param.addValue("aWBNo", aWBNo);
        param.addValue("dispatchdate", dispatchdate);
        param.addValue("countif", countif);
        param.addValue("customer_name", customer_name);
		param.addValue("paydate", paydate);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("agntnum", agntnum);
		param.addValue("lanno", lanno);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("descr", descr);
		param.addValue("cownnum", cownnum);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependent_no", dependent_no);
		param.addValue("member_no", member_no);
		param.addValue("policy_number", policy_number);
		param.addValue("master_code", master_code);
		param.addValue("subsnum", subsnum);
		param.addValue("spool", spool);
		paramList.add(param);
		
	}

// ===================================================================================================================================================================

	
	public int uplMasterCode() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/GROUP ASIA Disbursal automation/Input");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Master Code")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = groupAsiaRepo.uplMasterFile(string);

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
	
// ===================================================================================================================================================================


}
