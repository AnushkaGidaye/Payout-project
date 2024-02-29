package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.NbrUploadRepo;


@Service
public class NbrUploadServiceImpl implements NbrUploadService {

	
	@Autowired
	NbrUploadRepo nberUploadRepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;
	
	
	@Override
	public void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("assigneeId", assigneeId);
		param.addValue("assigneeName", assigneeName);
		param.addValue("clientNumber", clientNumber);
		param.addValue("policyStatus", policyStatus);
		param.addValue("suspenseAmount", suspenseAmount);
		param.addValue("custFullName", custFullName);
		param.addValue("custIndicator", custIndicator);
		param.addValue("dateOfDeath", dateOfDeath);
		param.addValue("productCode", productCode);
		param.addValue("statCode", statCode);
		paramList.add(param);
		
	}

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Nbr_payout_contract_level_BO]");
		String sql = "insert into [payout].[dbo].[Nbr_payout_contract_level_BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
	 
		return nberUploadRepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertpayoutcollection(String contractNumber, String receiptNumber, String custFullName, String payType,
			String receiptDate, String origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("receiptNumber", receiptNumber);
		param.addValue("custFullName", custFullName);
		param.addValue("payType", payType);
		param.addValue("receiptDate", receiptDate);
		param.addValue("origAmount", origAmount);
		param.addValue("chequeNumber", chequeNumber);
		param.addValue("chequeDate", chequeDate);
		param.addValue("chequeType", chequeType);
		param.addValue("bankCode", bankCode);
		param.addValue("moneyRealizationDate", moneyRealizationDate);
		param.addValue("reverseRept", reverseRept);
		paramList.add(param);
	}

	@Override
	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook]");
		String sql = "insert into [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] ([Contract_Number],[Receipt_Number],[Cust_Full_Name],[Pay_Type],[Receipt_Date],[Orig_Amount],[Cheque_Number],[Cheque_Date],[Cheque_Type],[Bank_Code],[Money_Realization_Date],[Reverse_Rept],[upl_date],[upl_name]) values  (:contractNumber,:receiptNumber,:custFullName,:payType,:receiptDate,:origAmount,:chequeNumber,:chequeDate,:chequeType,:bankCode,:moneyRealizationDate,:reverseRept,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
	 		 	
		return nberUploadRepo.insertpayoutcollection(sql, paramList);
	}

	@Override
	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode,
			String nri, String applicationNo, String policyNo, String channelDescription9,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("custType", custType);
		param.addValue("recvdDate", recvdDate);
		param.addValue("recvdTime", recvdTime);
		param.addValue("dateAssign", dateAssign);
		param.addValue("timeAssign", timeAssign);
		param.addValue("assignedBy", assignedBy);
		param.addValue("callCategory", callCategory);
		param.addValue("masterCallType", masterCallType);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("owner", owner);
		param.addValue("commitTAT", commitTAT);
		param.addValue("escDate", escDate);
		param.addValue("tracker", tracker);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("agingHHMM", agingHHMM);
		param.addValue("hni", hni);
		param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("applicationNo", applicationNo);
		param.addValue("policyNo", policyNo);
		param.addValue("channelDescription9", channelDescription9);
		paramList.add(param);

	}

	@Override
	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr]");
		String sql = "insert into [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return nberUploadRepo.insertsparrcAssignment(sql, paramList);
	}

	@Override
	public void insertthirdpartypaymentNbr(String applicationNumber, String contractNumber, String thirdPartyName,
			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
			String receiptNumber, String panCard, String ckycNumber, String dateTime,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("applicationNumber", applicationNumber);
		param.addValue("contractNumber", contractNumber);
		param.addValue("thirdPartyName", thirdPartyName);
		param.addValue("genders", genders);
		param.addValue("birthdate", birthdate);
		param.addValue("nation", nation);
		param.addValue("addressLine1", addressLine1);
		param.addValue("addressLine2", addressLine2);
		param.addValue("addressLine3", addressLine3);
		param.addValue("pinCode", pinCode);
		param.addValue("cityName", cityName);
		param.addValue("state", state);
		param.addValue("resCountry", resCountry);
		param.addValue("pep", pep);
		param.addValue("receiptNumber", receiptNumber);
		param.addValue("panCard", panCard);
		param.addValue("ckycNumber", ckycNumber);
		param.addValue("dateTime", dateTime);
		paramList.add(param);

	}

	@Override
	public String insertthirdpartypaymentNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

 		String sql = "insert into [payout].[dbo].[Third_Party_Payment_Data_Nbr] ([Application_Number],[Contract_number],[Third_party_name],[Genders],[Birthdate],[Nation],[Addrs01],[Addrs02],[Addrs03],[Pin_code],[City_Name],[State],[Rescountry],[Pep],[Recipt_number],[Pancard],[Ckycnumber],[Datime],[upl_date],[upl_name]) values (:applicationNumber,:contractNumber,:thirdPartyName,:genders,:birthdate,:nation,:addressLine1,:addressLine2,"
				+ ":addressLine3,:pinCode,:cityName,:state,:resCountry,:pep,:receiptNumber,:panCard,:ckycNumber,:dateTime,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return nberUploadRepo.insertthirdpartypaymentnbr(sql, paramList);
	}

}
