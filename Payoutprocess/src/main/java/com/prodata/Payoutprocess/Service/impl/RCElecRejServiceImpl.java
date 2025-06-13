package com.prodata.Payoutprocess.Service.impl;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.RCElecRejService;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public class RCElecRejServiceImpl implements RCElecRejService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	@Override
	public String insertRejcLetter(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_RCElecRejLett]");
		String sql = "insert into [payout].[dbo].[tbl_RCElecRejLett] ([SRNO],[DateofPrinting],[PRNNO],[Contract_No],[App_No],[PaymentAmount],[BankAccountNumber],[NameofBank],[PaymentType],[ReasonQuotedByYourbank],[Status],[RejectionReason],[ReleaseDate],[ProductCode],[ProductName],[Payee_Salutation],[PayeeFirstName],[PayeeLastName],[NameofAccountHolder],[Addr1],[Addr2],[Addr3],[Landmark],[Addr4],[Addr5],[Pincode],[MobileNo],[UINNumber],[upl_date],[upl_name]) "
				+ "values(:srNo,:dateOfPrinting,:prnNo,:contractNo,:appNo,:paymentAmount,:bankAccountNumber,:nameOfBank,:paymentType,:reasonQuotedByYourBank,:status,:rejectionReason,:releaseDate,:productCode,:productName,:payeeSalutation,:payeeFirstName,:payeeLastName,:nameOfAccountHolder,:addr1,:addr2,:addr3,:landmark,:addr4,:addr5,:pincode,:mobileNo,:uinNumber ,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertRejcLetter(Double srNo, Date dateOfPrinting, String prnNo, String contractNo, String appNo,
			Double paymentAmount, String bankAccountNumber, String nameOfBank, String paymentType,
			String reasonQuotedByYourBank, String status, String rejectionReason, Date releaseDate,
			String productCode, String productName, String payeeSalutation, String payeeFirstName, String payeeLastName,
			String nameOfAccountHolder, String addr1, String addr2, String addr3, String landmark, String addr4,
			String addr5, String pincode, String mobileNo, String uinNumber, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("srNo", srNo);
		param.addValue("dateOfPrinting", dateOfPrinting);
		param.addValue("prnNo", prnNo);
		param.addValue("contractNo", contractNo);
		param.addValue("appNo", appNo);
		param.addValue("paymentAmount", paymentAmount);
		param.addValue("bankAccountNumber", bankAccountNumber);
		param.addValue("nameOfBank", nameOfBank);
		param.addValue("paymentType", paymentType);
		param.addValue("reasonQuotedByYourBank", reasonQuotedByYourBank);
		param.addValue("status", status);
		param.addValue("rejectionReason", rejectionReason);
		param.addValue("releaseDate", releaseDate);
		param.addValue("productCode", productCode);
		param.addValue("productName", productName);
		param.addValue("payeeSalutation", payeeSalutation);
		param.addValue("payeeFirstName", payeeFirstName);
		param.addValue("payeeLastName", payeeLastName);
		param.addValue("nameOfAccountHolder", nameOfAccountHolder);
		param.addValue("addr1", addr1);
		param.addValue("addr2", addr2);
		param.addValue("addr3", addr3);
		param.addValue("landmark", landmark);
		param.addValue("addr4", addr4);
		param.addValue("addr5", addr5);
		param.addValue("pincode", pincode);
		param.addValue("mobileNo", mobileNo);
		param.addValue("uinNumber", uinNumber);
		paramList.add(param);
	}
	
	//=============================================================================

	@Override
	public String insertPayoutNEFT(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_RCPayoutNEFT]");
		String sql = "insert into [payout].[dbo].[tbl_RCPayoutNEFT] ( [Payty],[PayTyp],[Polno],[EMAIL_ADD],[SENTDATE],[Transaction_id],[Bounce],[STATUS],[REMARKS],[upl_date],[upl_name],[upl_date],[upl_name]) "
				+ "values(:payty,:payTyp,:polno,:emailAdd,:sentDate,:transactionId,:bounce,:status,:remarks ,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertPayoutNEFT(String payty, String payTyp, String polno, String emailAdd, String sentDate,
			String transactionId, String bounce, String status, String remarks, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payty", payty);
		param.addValue("payTyp", payTyp);
		param.addValue("polno", polno);
		param.addValue("emailAdd", emailAdd);
		param.addValue("sentDate", sentDate);
		param.addValue("transactionId", transactionId);
		param.addValue("bounce", bounce);
		param.addValue("status", status);
		param.addValue("remarks", remarks);
		paramList.add(param);
	}

}
