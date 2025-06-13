package com.prodata.Payoutprocess.Service;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface RCElecRejService {

	public String insertRejcLetter(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertRejcLetter(Double srNo, Date dateOfPrinting, String prnNo, String contractNo, String appNo,

			Double paymentAmount, String bankAccountNumber, String nameOfBank, String paymentType,
			String reasonQuotedByYourBank, String status, String rejectionReason, Date releaseDate,
			String productCode, String productName, String payeeSalutation, String payeeFirstName, String payeeLastName,
			String nameOfAccountHolder, String addr1, String addr2, String addr3, String landmark, String addr4,
			String addr5, String pincode, String mobileNo, String uinNumber, List<MapSqlParameterSource> paramList);

	// ==================================================================================================================
	public String insertPayoutNEFT(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPayoutNEFT(String payty, String payTyp, String polno, String emailAdd, String sentDate,
			String transactionId, String bounce, String status, String remarks, List<MapSqlParameterSource> paramList);
	// ==================================================================================================================

}
