package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface NbrUploadService {

	void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> paramList);

	public String  insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcollection(String contractNumber, String receiptNumber, String custFullName, String payType,
			String receiptDate, String origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> list);

	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime, String dateAssign,
			String timeAssign, String assignedBy, String callCategory, String masterCallType, String callType,
			String subType, String owner, String commitTAT, String escDate, String tracker, String callSourceRef,
			String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList);

	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertthirdpartypaymentNbr(String applicationNumber, String contractNumber, String thirdPartyName,
			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
			String receiptNumber, String panCard, String ckycNumber, String dateTime,
			List<MapSqlParameterSource> paramList);

	public String insertthirdpartypaymentNbr(List<MapSqlParameterSource> paramList, HttpSession s);

}
