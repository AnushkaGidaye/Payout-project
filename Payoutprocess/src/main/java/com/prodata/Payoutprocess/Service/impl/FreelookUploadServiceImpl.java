package com.prodata.Payoutprocess.Service.impl;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookUploadRepo;

@Service
public class FreelookUploadServiceImpl implements FreelookUploadService {

	@Autowired
	FreelookUploadRepo freelookUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	@Override
	public void insertcordysreportRE(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String bankName, String bankAccountNo, String micrCode, String ifscCode, String sacsCode, String sacsType,
			String payoutType, String payoutAmount, String receivedDate, String processedDate, String clientId,
			String customerName, String payType, String allocationDate, String modifiedBy, String cntrlMStatus,
			String cntrlMPrnNo, String cntrlMMandateNo, String assigneeName, String assigneeNo, String instructions,
			String medical, String stampDuty, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("callId", callId);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandateNumber", mandateNumber);
		param.addValue("prnNumber", prnNumber);
		param.addValue("spaarcStatus", spaarcStatus);
		param.addValue("spaarcRemarks", spaarcRemarks);
		param.addValue("bankName", bankName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("micrCode", micrCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("sacsCode", sacsCode);
		param.addValue("sacsType", sacsType);
		param.addValue("payoutType", payoutType);
		param.addValue("payoutAmount", payoutAmount);
		param.addValue("receivedDate", receivedDate);
		param.addValue("processedDate", processedDate);
		param.addValue("clientId", clientId);
		param.addValue("customerName", customerName);
		param.addValue("payType", payType);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);
		param.addValue("assigneeName", assigneeName);
		param.addValue("assigneeNo", assigneeNo);
		param.addValue("instructions", instructions);
		param.addValue("medical", medical);
		param.addValue("stampDuty", stampDuty);
		paramList.add(param);

	}

	@Override
	public String insertcordysreportRE(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Case_Status_Report_freelook]");
		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_freelook] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[BANK_NAME],[BANK_ACCOUNT_NO],[MICR_CODE],[IFSC_CODE],[SACS_CODE],[SACS_TYPE],[PAYOUT_TYPE],[PAYOUT_AMOUNT],[RECVDDATE],[PROCESSED_DATE],[CLIENT_ID],[CUSTOMER_NAME],[PAY_TYPE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[ASSIGNEE_NAME],[ASSIGNEE_NO],[INSTRUCTIONS],[MEDICAL],[STAMP_DUTY],[upl_date],[upl_name]) values (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:bankName,:bankAccountNo,:micrCode,:ifscCode,:sacsCode,:sacsType,:payoutType,:payoutAmount,:receivedDate,:processedDate,:clientId,:customerName,:payType,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,:assigneeName,:assigneeNo,:instructions,:medical,:stampDuty,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID],a.[recvddatedateformat]=b.[RECVDDATE], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], a.[CordysStatus]=b.[STATUS] \r\n"
						+ " , a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], a.[SPAARCSTATUS]=b.[SPAARC_STATUS],  \r\n"
						+ " a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE],  \r\n"
						+ " a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], a.[PayoutType]=b.[PAYOUT_TYPE],  \r\n"
						+ " a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID], a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE],  \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO],  \r\n"
						+ " a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO], a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],  \r\n"
						+ " a.[STAMP_DUTY]=b.[STAMP_DUTY],a.[upl_date]=b.[upl_date], a.[upl_name]=b.[upl_name],a.Mapp_Flag='CordysY' , a.Current_Status='Allocation Pending'\r\n"
						+ "	from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Cordys_Case_Status_Report_freelook] b\r\n"
						+ "	where a.policyno=b.CONTRACT_NO  and Mapp_Flag in ('AssigneeToMe', 'Pending')");

		jdbctemplate.update(
				"update a set a.Current_Status='PAYMENT PROCESS DONE', Mapp_Flag='PaymentDone'  from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Cordys_Case_Status_Report_freelook] b where b.STATUS like '%DONE%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending' , Mapp_Flag='Payment_Y' from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Cordys_Case_Status_Report_freelook] b where b.STATUS like '%FAILED%' and a.Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y'  from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Cordys_Case_Status_Report_freelook] b where b.STATUS like '%Case on Hold, Cannot generate PRN%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership from  [payout].[dbo].[tbl_freelook] a, holdfile b where a.policyno = b.[contract no]");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='RE1_PENDING', Mapp_Flag='RE1_PENDING' where  (BANK_ACCOUNT_NO is not null and BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO !='0') and (SPAARCREMARKS is null or SPAARCREMARKS ='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook]  set Mapp_Flag='DataEntryY', Current_Status='DATA ENTRY POOL' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_freelook] set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Transaction not triggered' , Current_Status='Transaction not triggered' where ContractSuspence_amount is null ");

		return freelookUploadRepo.insertcordysreport(sql, paramList);
	}

	// =======================================================================================================================

	@Override
	public String insertcordysreport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Case_Status_Report_freelook]");
		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_freelook] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[BANK_NAME],[BANK_ACCOUNT_NO],[MICR_CODE],[IFSC_CODE],[SACS_CODE],[SACS_TYPE],[PAYOUT_TYPE],[PAYOUT_AMOUNT],[RECVDDATE],[PROCESSED_DATE],[CLIENT_ID],[CUSTOMER_NAME],[PAY_TYPE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[ASSIGNEE_NAME],[ASSIGNEE_NO],[INSTRUCTIONS],[MEDICAL],[STAMP_DUTY],[upl_date],[upl_name]) values (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:bankName,:bankAccountNo,:micrCode,:ifscCode,:sacsCode,:sacsType,:payoutType,:payoutAmount,:receivedDate,:processedDate,:clientId,:customerName,:payType,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,:assigneeName,:assigneeNo,:instructions,:medical,:stampDuty,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertcordysreport(sql, paramList);
	}

	@Override
	public void insertcordysreport(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String bankName, String bankAccountNo, String micrCode, String ifscCode, String sacsCode, String sacsType,
			String payoutType, String payoutAmount, String receivedDate, String processedDate, String clientId,
			String customerName, String payType, String allocationDate, String modifiedBy, String cntrlMStatus,
			String cntrlMPrnNo, String cntrlMMandateNo, String assigneeName, String assigneeNo, String instructions,
			String medical, String stampDuty, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("callId", callId);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandateNumber", mandateNumber);
		param.addValue("prnNumber", prnNumber);
		param.addValue("spaarcStatus", spaarcStatus);
		param.addValue("spaarcRemarks", spaarcRemarks);
		param.addValue("bankName", bankName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("micrCode", micrCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("sacsCode", sacsCode);
		param.addValue("sacsType", sacsType);
		param.addValue("payoutType", payoutType);
		param.addValue("payoutAmount", payoutAmount);
		param.addValue("receivedDate", receivedDate);
		param.addValue("processedDate", processedDate);
		param.addValue("clientId", clientId);
		param.addValue("customerName", customerName);
		param.addValue("payType", payType);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);
		param.addValue("assigneeName", assigneeName);
		param.addValue("assigneeNo", assigneeNo);
		param.addValue("instructions", instructions);
		param.addValue("medical", medical);
		param.addValue("stampDuty", stampDuty);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertcordysreportprnRE(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook]");

		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[LE_ERROR],[RECVDDATE],[PROCESSED_DATE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[upl_date],[upl_name]) values"
				+ " (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:leerror,:receivedDate,:processedDate,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID],a.[recvddatedateformat]=b.[RECVDDATE], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE],  \r\n"
						+ " a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],   \r\n"
						+ " a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE],  \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],  \r\n"
						+ " a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[upl_date]=b.[upl_date],  \r\n"
						+ " a.[upl_name]=b.[upl_name],a.Mapp_Flag = 'Cordys_PRN_Y' \r\n"
						+ " from [payout].[dbo].[tbl_freelook]  a,[payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] b  \r\n"
						+ " where a.callid=b.CALL_ID a.Mapp_Flag in ('AssigneeToMe', 'Pending') and a.Mapp_Flag != 'IBankCases'");

		jdbctemplate.update("update a set a.Current_Status='PAYMENT PROCESS DONE', Mapp_Flag='PaymentDone'  \r\n"
				+ " from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] b \r\n"
				+ " where b.STATUS like '%DONE%' and Mapp_Flag='Cordys_PRN_Y'");
		jdbctemplate.update(" update a set a.Current_Status='Payment Creation pending' , Mapp_Flag='Payment_Y'\r\n"
				+ " from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] b where b.STATUS like '%FAILED%'  and\r\n"
				+ " a.Mapp_Flag='Cordys_PRN_Y'");
		jdbctemplate.update("update a set a.Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y'\r\n"
				+ " from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] b where\r\n"
				+ " b.STATUS like '%Case on Hold, Cannot generate PRN%' and Mapp_Flag='Cordys_PRN_Y'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook]  set Current_Status='PAYMENT PROCESS DONE', Mapp_Flag='PaymentDone'\r\n"
						+ " where Mapp_Flag='Cordys_PRN_Y' and CordysStatus like '%Done%' and (PRN_NUMBER is not null or PRN_NUMBER !='')");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' \r\n"
						+ " where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus like '%FAILED%'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y'\r\n"
						+ " where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='Case on Hold, Cannot generate PRN'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y'\r\n"
						+ " where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='CLIENT MANDATE CREATION DONE'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='Allocation pending', Mapp_Flag='Pending'\r\n"
						+ " where CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2','ASSIGN TO MANAGER') and Mapp_Flag='Cordys_PRN_Y'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Transaction not triggered' , Current_Status='Transaction not triggered'\r\n"
						+ " where ContractSuspence_amount is null ");

		return freelookUploadRepo.insertcordysreportprn(sql, paramList);
	}

	@Override
	public void insertcordysreportprnRE(String contractNo, String callId, String callType, String subType,
			String status, String vendor, String mandateNumber, String prnNumber, String spaarcStatus,
			String spaarcRemarks, String leerror, String receivedDate, String processedDate, String allocationDate,
			String modifiedBy, String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractNo", contractNo);
		param.addValue("callId", callId);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandateNumber", mandateNumber);
		param.addValue("prnNumber", prnNumber);
		param.addValue("spaarcStatus", spaarcStatus);
		param.addValue("spaarcRemarks", spaarcRemarks);
		param.addValue("leerror", leerror);
		param.addValue("receivedDate", receivedDate);
		param.addValue("processedDate", processedDate);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);

		paramList.add(param);

	}

	// ===============================================================================================================================================================================================================

	@Override
	public String insertcordysreportprn(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[LE_ERROR],[RECVDDATE],[PROCESSED_DATE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[upl_date],[upl_name]) values"
				+ " (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:leerror,:receivedDate,:processedDate,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return freelookUploadRepo.insertcordysreportprn(sql, paramList);
	}

	@Override
	public void insertcordysreportprn(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String leerror, String receivedDate, String processedDate, String allocationDate, String modifiedBy,
			String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractNo", contractNo);
		param.addValue("callId", callId);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandateNumber", mandateNumber);
		param.addValue("prnNumber", prnNumber);
		param.addValue("spaarcStatus", spaarcStatus);
		param.addValue("spaarcRemarks", spaarcRemarks);
		param.addValue("leerror", leerror);
		param.addValue("receivedDate", receivedDate);
		param.addValue("processedDate", processedDate);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);

		paramList.add(param);

	}

	// ===================================================================================================================================================================================================
	@Override
	public String insertthirdpartypayment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[Third_Party_Payment_Data_freelook]");
		String sql = "insert into [payout].[dbo].[Third_Party_Payment_Data_freelook] ([Application_Number],[Contract_number],[Third_party_name],[Genders],[Birthdate],[Nation],[Addrs01],[Addrs02],[Addrs03],[Pin_code],[City_Name],[State],[Rescountry],[Pep],[Recipt_number],[Pancard],[Ckycnumber],[Datime],[upl_date],[upl_name]) values (:applicationNumber,:contractNumber,:thirdPartyName,:genders,:birthdate,:nation,:addressLine1,:addressLine2,"
				+ ":addressLine3,:pinCode,:cityName,:state,:resCountry,:pep,:receiptNumber,:panCard,:ckycNumber,:dateTime,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

//	
//	@Override
//	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
//			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
//			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
//			String receiptNumber, String panCard, String ckycNumber, String dateTime,
//			List<MapSqlParameterSource> list) {
//		// TODO Auto-generated method stub
//		
//	}

//	@Override
//	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
//			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
//			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
//			String receiptNumber, String panCard, String ckycNumber, String dateTime,
//			List<MapSqlParameterSource> list) {
//		// TODO Auto-generated method stub
//		
//	}
//	
//	
	@Override
	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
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

	// ========================================================================================================================

	@Override
	public String insertATSBOUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "insert into [payout].[dbo].[ATSBO_freelook] "
				+ "([contract_number],[application_number],[customer_client_number],"
				+ "[customer_first_name],[customer_last_name],[loan_account_number],"
				+ "[base_sum_assurance],[upl_date],[upl_name]) "
				+ "values (:applicationNumber,:contractNumber,:customerClientNumber,"
				+ ":customerFirstName,:customerLastName,:loanAccountNumber,"
				+ ":baseSumAssurance,(SELECT CAST(GETDATE() AS Date)),('" + username + "'))";

		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

	@Override
	public void insertATSBOUpload(String applicationNumber, String contractNumber, String customerClientNumber,
			String customerFirstName, String customerLastName, String loanAccountNumber, String baseSumAssurance,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractNumber", applicationNumber);
		param.addValue("applicationNumber", contractNumber);
		param.addValue("customerClientNumber", customerClientNumber);
		param.addValue("customerFirstName", customerFirstName);
		param.addValue("customerLastName", customerLastName);
		param.addValue("loanAccountNumber", loanAccountNumber);
		param.addValue("baseSumAssurance", baseSumAssurance);

		paramList.add(param);
	}

	@Override
	public String insertHoldReleaseUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		if (user != null) {
			String username = user.getEmpid();
		} else {
			System.out.println("User is null");
		}

		String username = null;
		String sql = "insert into [payout].[dbo].[HoldRelease_freelook] " + "([policy],[upl_date],[upl_name]) "
				+ "values (:policy,(SELECT CAST(GETDATE() AS Date)),('" + username + "'))";

		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

	@Override
	public void insertHoldReleaseUpload(String policy, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("policy", policy);

		paramList.add(param);
	}

	@Override
	public String insertIBankCNCUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "insert into [payout].[dbo].[IBankCNC_freelook] "
				+ "([recv_date],[call_type],[sub_type],[call_category],[call_id],[policy_no],[owner_new],"
				+ "[call_source],[location1],[state],[call_desc],[cust_id],[application_no],[call_status],"
				+ "[expected_closer_date],[todays_date],[commit_tat],[days],[aging],[esc_age],[tat_status],"
				+ "[recvd_by],[call_source_ref],[prod_code],[nri],[recvd_time],[call_alerts],[mode_of_dispatch],"
				+ "[policy_status],[express_payout],[zmastrcd],[long_desc],[lan],[channel_description],[green_channel_tagging],"
				+ "[upl_date],[upl_name]) "
				+ "values (:recvDate,:callType,:subType,:callCategory,:callId,:policyNo,:ownerNew,"
				+ ":callSource,:location1,:state,:callDesc,:custId,:applicationNo,:callStatus,"
				+ ":expectedCloserDate,:todaysDate,:commitTat,:days,:aging,:escAge,:tatStatus,"
				+ ":recvdBy,:callSourceRef,:prodCode,:nri,:recvdTime,:callAlerts,:modeOfDispatch,"
				+ ":policyStatus,:expressPayout,:zmastrcd,:longDesc,:lan,:channelDescription,:greenChannelTagging,"
				+ "(SELECT CAST(GETDATE() AS Date)),('" + username + "'))";

		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

	@Override
	public void insertIBankCNCUpload(String recvDate, String callType, String subType, String callCategory,
			String callId, String policyNo, String ownerNew, String callSource, String location1, String state,
			String callDesc, String custId, String applicationNo, String callStatus, String expectedCloserDate,
			String todaysDate, String commitTat, String days, String aging, String escAge, String tatStatus,
			String recvdBy, String callSourceRef, String prodCode, String nri, String recvdTime, String callAlerts,
			String modeOfDispatch, String policyStatus, String expressPayout, String zmastrcd, String longDesc,
			String lan, String channelDescription, String greenChannelTagging, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("recvDate", recvDate);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("callCategory", callCategory);
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("ownerNew", ownerNew);
		param.addValue("callSource", callSource);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("callDesc", callDesc);
		param.addValue("custId", custId);
		param.addValue("applicationNo", applicationNo);
		param.addValue("callStatus", callStatus);
		param.addValue("expectedCloserDate", expectedCloserDate);
		param.addValue("todaysDate", todaysDate);
		param.addValue("commitTat", commitTat);
		param.addValue("days", days);
		param.addValue("aging", aging);
		param.addValue("escAge", escAge);
		param.addValue("tatStatus", tatStatus);
		param.addValue("recvdBy", recvdBy);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("recvdTime", recvdTime);
		param.addValue("callAlerts", callAlerts);
		param.addValue("modeOfDispatch", modeOfDispatch);
		param.addValue("policyStatus", policyStatus);
		param.addValue("expressPayout", expressPayout);
		param.addValue("zmastrcd", zmastrcd);
		param.addValue("longDesc", longDesc);
		param.addValue("lan", lan);
		param.addValue("channelDescription", channelDescription);
		param.addValue("greenChannelTagging", greenChannelTagging);

		paramList.add(param);
	}

	@Override
	public String insertcallclosedupload(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = null;

		if (user != null) {
			username = user.getEmpid();
		} else {
			System.out.println("User is NULL");
		}

		String sql = "INSERT INTO [payout].[dbo].[CallClosed]"
				+ "([CallID],[CallType],[Tracker],[CallStatus],[ClosedBy],[ClosedDate],[RecvdBy],[SubType],"
				+ "[CommitTAT],[OriginalTat],[CloseReason],[Location1],[OWNER],[Defect_Reason],[CallCategory],"
				+ "[CustID],[CustType],[ApplicationNo],[PolicyNo],[HNI],[STATUS],[PruCustID],[AgentType],"
				+ "[ClientType],[DocPin],[CallSourceRef],[ClosureType],[AreaCode],[TATDate],[strField2],"
				+ "[ClosedTime],[AllotedId],[RecvdTime],[ReOpenedBy],[ReOpenedDateTime],"
				+ "[ReOpenedClosedBy],[ReOpenedClosedDateTime],[SentDt],[RecdDt],[upl_date],[upl_name]) "

				+ "VALUES (:callID,:callType,:tracker,:callStatus,:closedBy,:closedDate,:recvdBy,:subType,"
				+ ":commitTAT,:originalTat,:closeReason,:location1,:owner,:defectReason,:callCategory,"
				+ ":custID,:custType,:applicationNo,:policyNo,:hni,:status,:pruCustID,:agentType,"
				+ ":clientType,:docPin,:callSourceRef,:closureType,:areaCode,:tatDate,:strField2,"
				+ ":closedTime,:allotedId,:recvdTime,:reOpenedBy,:reOpenedDateTime,"
				+ ":reOpenedClosedBy,:reOpenedClosedDateTime,:sentDt,:recdDt," + "(SELECT CAST(GETDATE() AS DATE)),('"
				+ username + "'))";

		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

	@Override
	public void insertcallclosedupload(String callID, String callType, String tracker, String callStatus,
			String closedBy, String closedDate, String recvdBy, String subType, String commitTAT, String originalTat,
			String closeReason, String location1, String owner, String defectReason, String callCategory, String custID,
			String custType, String applicationNo, String policyNo, String hni, String status, String pruCustID,
			String agentType, String clientType, String docPin, String callSourceRef, String closureType,
			String areaCode, String tatDate, String strField2, String closedTime, String allotedId, String recvdTime,
			String reOpenedBy, String reOpenedDateTime, String reOpenedClosedBy, String reOpenedClosedDateTime,
			String sentDt, String recdDt, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("callID", callID);
		param.addValue("callType", callType);
		param.addValue("tracker", tracker);
		param.addValue("callStatus", callStatus);
		param.addValue("closedBy", closedBy);
		param.addValue("closedDate", closedDate);
		param.addValue("recvdBy", recvdBy);
		param.addValue("subType", subType);
		param.addValue("commitTAT", commitTAT);
		param.addValue("originalTat", originalTat);
		param.addValue("closeReason", closeReason);
		param.addValue("location1", location1);
		param.addValue("owner", owner);
		param.addValue("defectReason", defectReason);
		param.addValue("callCategory", callCategory);
		param.addValue("custID", custID);
		param.addValue("custType", custType);
		param.addValue("applicationNo", applicationNo);
		param.addValue("policyNo", policyNo);
		param.addValue("hni", hni);
		param.addValue("status", status);
		param.addValue("pruCustID", pruCustID);
		param.addValue("agentType", agentType);
		param.addValue("clientType", clientType);
		param.addValue("docPin", docPin);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("closureType", closureType);
		param.addValue("areaCode", areaCode);
		param.addValue("tatDate", tatDate);
		param.addValue("strField2", strField2);
		param.addValue("closedTime", closedTime);
		param.addValue("allotedId", allotedId);
		param.addValue("recvdTime", recvdTime);
		param.addValue("reOpenedBy", reOpenedBy);
		param.addValue("reOpenedDateTime", reOpenedDateTime);
		param.addValue("reOpenedClosedBy", reOpenedClosedBy);
		param.addValue("reOpenedClosedDateTime", reOpenedClosedDateTime);
		param.addValue("sentDt", sentDt);
		param.addValue("recdDt", recdDt);

		paramList.add(param);
	}

	@Override
	public String insertPolicyCharges(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "insert into [payout].[dbo].[StampDutyMedicalCharge] "
				+ "([policy_no],[stamp_duty],[medical],[upl_date],[upl_name]) "
				+ "values (:policyNo,:stampDuty,:medical," + "(SELECT CAST(GETDATE() AS Date)),('" + username + "'))";

		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

	@Override
	public void insertPolicyCharges(String policyNo, String stampDuty, String medical,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("policyNo", policyNo);
		param.addValue("stampDuty", stampDuty);
		param.addValue("medical", medical);

		paramList.add(param);
	}

	@Override
	public String insertEFT(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "insert into [payout].[dbo].[EFTSample] "
				+ "([subtype],[call_id],[policy_no],[cust_id],[application_no],[owner_name],"
				+ "[lps],[stamp_duty],[medical],[final_amount],[coll_amt],[x],[authcode],"
				+ "[cheque_type],[nmcode],[remark],[prn],[upl_date],[upl_name]) "
				+ "values (:subtype,:callId,:policyNo,:custId,:applicationNo,:ownerName,"
				+ ":lps,:stampDuty,:medical,:finalAmount,:collAmt,:x,:authCode," + ":chequeType,:nmCode,:remark,:prn,"
				+ "(SELECT CAST(GETDATE() AS Date)),('" + username + "'))";

		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

	@Override
	public void insertEFT(String subtype, String callId, String policyNo, String custId, String applicationNo,
			String ownerName, String lps, String stampDuty, String medical, String finalAmount, String collAmt,
			String x, String authCode, String chequeType, String nmCode, String remark, String prn,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("subtype", subtype);
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("custId", custId);
		param.addValue("applicationNo", applicationNo);
		param.addValue("ownerName", ownerName);
		param.addValue("lps", lps);
		param.addValue("stampDuty", stampDuty);
		param.addValue("medical", medical);
		param.addValue("finalAmount", finalAmount);
		param.addValue("collAmt", collAmt);
		param.addValue("x", x);
		param.addValue("authCode", authCode);
		param.addValue("chequeType", chequeType);
		param.addValue("nmCode", nmCode);
		param.addValue("remark", remark);
		param.addValue("prn", prn);

		paramList.add(param);
	}

	@Override
	public String insertsparrcassignmentRE(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook]");
		String sql = "insert into [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				" update a set a.subtype=b.subtype, Mapp_Flag='AssigneeToMe', Current_Status='Assignement Resolved' \r\n"
//				+ " from  [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b\r\n"
//				+ " where a.policyno = b.policyno and a.callid=b.callid and Current_Status in\r\n"
//				+ " ('DISCREPANCY POOL', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC')");

		jdbctemplate.update(
				" update a set a.subtype=b.subtype, Mapp_Flag='Assignment_Resolve', Current_Status='Assignement Resolved' \r\n"
						+ " from  [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b\r\n"
						+ " where a.policyno = b.policyno and a.callid=b.callid and Current_Status in\r\n"
						+ " ('DISCREPANCY POOL', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC')");

		return freelookUploadRepo.insertsparrcAssignment(sql, paramList);
	}

	@Override
	public void insertsparrcassignmentRE(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList) {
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

	// ================================================================================================================================================================================================

	@Override
	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook]");
		String sql = "insert into [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertsparrcAssignment(sql, paramList);
	}

	@Override
	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList) {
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

	// ================================================================================================================================================================================================

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.[assign id]=b.assigneeid, a.[assign name]=b.assigneename from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[payout contract level BO]  b where a.policyno=b.contractno");

		jdbctemplate.update(
				"update a set a.policyno=b.contractno,a.[assign id]=b.assigneeid,a.[assign name]=b.assigneename,a.contractClient_Number=b.clientnumber, \r\n"
						+ " a.ContractPolicy_status=b.policystatus,a.ContractSuspence_amount=b.suspenseamount,a.[customer fullname]=b.custfullname, \r\n"
						+ " a.ContractCust_indicator=b.custindicator,a.ContractDate_of_death=b.dateofdeath,a.prodcode=b.ProductCode, \r\n"
						+ " a.ContractStat_Code=b.StatCod,a.Mapp_Flag='DataEntryY' , a.Current_Status='DATA ENTRY POOL' from  [payout].[dbo].[tbl_freelook] a,  [payout contract level BO] b  \r\n"
						+ " where a.policyno = b.contractno and b.policystatus in ('FL','CF') and Mapp_Flag !='IBankCases'");

		return freelookUploadRepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, Double suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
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
	// ================================================================================================================================================================================================

	@Override
	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		if (user != null) {
			String username = user.getEmpid();
		} else {
			System.out.println("User is null");
		}

		jdbctemplate.update("truncate table [payout].[dbo].[Payout_Collection_Prompt_freelook]");
		String username = null;
		String sql = "insert into [payout].[dbo].[Payout_Collection_Prompt_freelook] ([Contract_Number],[Receipt_Number],[Cust_Full_Name],[Pay_Type],[Receipt_Date],[Orig_Amount],[Cheque_Number],[Cheque_Date],[Cheque_Type],[Bank_Code],[Money_Realization_Date],[Reverse_Rept],[upl_date],[upl_name]) values  (:contractNumber,:receiptNumber,:custFullName,:payType,:receiptDate,:origAmount,:chequeNumber,:chequeDate,:chequeType,:bankCode,:moneyRealizationDate,:reverseRept,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

//		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
//
//		jdbctemplate.update(
//				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
//						+ " , a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,  \r\n"
//						+ " a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept, a.[upl_date]=b.[upl_date], a.[upl_name]=b.[upl_name], \r\n"
//						+ " a.Mapp_Flag='Web-Eft' from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].Payout_Collection_Prompt_freelook b where a.policyno=b.Contract_Number and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date > FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd') and a.Mapp_Flag!='IBankCases' ");
//
//		jdbctemplate.update(
//				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
//						+ ", a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,  \r\n"
//						+ "a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept, a.[upl_date]=b.[upl_date], a.[upl_name]=b.[upl_name],  \r\n"
//						+ "a.Remark='Receipt Date <150 days' from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].Payout_Collection_Prompt_freelook b where a.policyno=b.Contract_Number and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date < FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd') and a.Mapp_Flag!='IBankCases' ");
//		
//		jdbctemplate.update("update [payout].[dbo].[tbl_freelook] set CollectionReceipt_Date = CONCAT(FORMAT(CONVERT(DATE, CollectionReceipt_Date, 23), 'yyyy'), UPPER(FORMAT(CONVERT(DATE, CollectionReceipt_Date, 23), 'MMM')), FORMAT(CONVERT(DATE, CollectionReceipt_Date, 23), 'dd'))");
//		 	
		return freelookUploadRepo.insertpayoutcollection(sql, paramList);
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

// ================================================================================================================================================================================================

	@Override
	public String insertAssignmentMasterFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Assignment_Master_File_freelook]");
		String sql = "insert into [payout].[dbo].[Assignment_Master_File_freelook] ([LOCATION],[Groupname],[Subgroup],[Assignee],[upl_date],[upl_name]) values (:location,:groupName,:subGroup,:assignee,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertassignmentmaster(sql, paramList);
	}

	@Override
	public void insertAssignmentMasterFile(String location, String groupName, String subGroup, String assignee,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("location", location);
		param.addValue("groupName", groupName);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		paramList.add(param);

	}
	// =================================================================================================================================

	@Override
	public String insertBulkAssignmentClosure(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Bulk_Assignment_Closure_format_freelook]");
		String sql = "insert into [payout].[dbo].[Bulk_Assignment_Closure_format_freelook] ([CallID],[AssigneeGroup],[SubGroup],[Assignee],[NotesByAssignee],[DocumentReceived],[upl_date],[upl_name]) values (:callID,:assigneeGroup,:subGroup,:assignee,:notesByAssignee,:documentReceived,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertassignmentmaster(sql, paramList);
	}

	@Override
	public void insertBulkAssignmentClosure(String callID, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignee, String documentReceived, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("assigneeGroup", assigneeGroup);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		param.addValue("notesByAssignee", notesByAssignee);
		param.addValue("documentReceived", documentReceived);
		paramList.add(param);

	}
	// ===============================================================================================================================================================================================================================================================

	@Override
	public String insertBulkAssignmentCreation(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Bulk_Assignment_Creation_format_freelook]");
		String sql = "insert into [payout].[dbo].[Bulk_Assignment_Creation_format_freelook] ([CallID],[AssigneeGroup],[SubGroup],[Assignee],[NotesByAssignor],[Decision],[upl_date],[upl_name]) values "
				+ "(:callID,:assigneeGroup,:subGroup,:assignee,:notesByAssignor,:decision,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertassignmentcreation(sql, paramList);
	}

	@Override
	public void insertBulkAssignmentCreation(String callID, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignor, String decision, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("assigneeGroup", assigneeGroup);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		param.addValue("notesByAssignor", notesByAssignor);
		param.addValue("decision", decision);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertNewMedicalCharges(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[New_Medical_Charges_updatedV2_freelook]");
		String sql = "insert into [payout].[dbo].[New_Medical_Charges_updatedV2_freelook] ([Medical_Descrepancies_Code_in_LA],[Medical_Code_Description],[UHC_Alinea],[HA],[HI],[Gowelnext],[CML],[Visit_Health],[Dummy_Code],[upl_date],[upl_name]) values"
				+ " (:medicalDescrepanciescode,:MedicalCodeDescription,:UHC,:HA,:HI,:Gowelnext,:CML,:visitHealth,:dummyCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertassignmentcreation(sql, paramList);
	}

	@Override
	public void insertNewMedicalCharges(String medicalDescrepanciescode, String MedicalCodeDescription, String UHC,
			String HA, String HI, String Gowelnext, String CML, String visitHealth, String dummyCode,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("medicalDescrepanciescode", medicalDescrepanciescode);
		param.addValue("MedicalCodeDescription", MedicalCodeDescription);
		param.addValue("UHC", UHC);
		param.addValue("HA", HA);
		param.addValue("HI", HI);
		param.addValue("Gowelnext", Gowelnext);
		param.addValue("CML", CML);
		param.addValue("visitHealth", visitHealth);
		param.addValue("dummyCode", dummyCode);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertBulkcallclosureformat(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Bulk_Call_Closure_format_freelook]");
		String sql = "insert into [payout].[dbo].[Bulk_Call_Closure_format_freelook] ([CallID],[CloseDesc],[Closuretype],[DefectReason],[upl_date],[upl_name]) values "
				+ "(:callID,:closeDesc,:closureType,:defectReason,(SELECT CAST( GETDATE() AS Date )),('" + username
				+ "'))";
		return freelookUploadRepo.insertassignmentcreation(sql, paramList);
	}

	@Override
	public void insertBulkcallclosureformat(String callID, String closeDesc, String closureType, String defectReason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("closeDesc", closeDesc);
		param.addValue("closureType", closureType);
		param.addValue("defectReason", defectReason);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertSumAssured(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Sum_Assured_freelook]");
		String sql = "insert into [payout].[dbo].[Sum_Assured_freelook] ([ContractNumber],[TotalSumInsured],[upl_date],[upl_name]) values "
				+ "(:contractNumber,:totalSumInsured,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
		return freelookUploadRepo.insertSumAssured(sql, paramList);
	}

	@Override
	public void insertSumAssured(String contractNumber, BigInteger totalSumInsured,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("totalSumInsured", totalSumInsured);
		paramList.add(param);

	}

//------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public String insertMedicalTrigger(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		// jdbctemplate.update("truncate table
		// [payout].[dbo].[Medical_Trigger_Cases_freelook]");
		String sql = "insert into [payout].[dbo].[Medical_Trigger_Cases_freelook] ([ContractNumber],[TransactionCode],[MedRecdAtBranchDt],[ZdoctorCode],[TotalSumInsured],[Call_ID],[upl_date],[upl_name]) values "
				+ "(:contractNumber,:transactionCode,:medRecdBranch,:zdoctorCode,:totalSumInsured,:callID,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertMedicalTriggerCase(sql, paramList);
	}

	@Override
	public void insertMedicalTrigger(String contractNumber, String transactionCode, String medRecdBranch,
			String zdoctorCode, BigInteger totalSumInsured, String callID, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("transactionCode", transactionCode);
		param.addValue("medRecdBranch", medRecdBranch);
		param.addValue("zdoctorCode", zdoctorCode);
		param.addValue("totalSumInsured", totalSumInsured);
		param.addValue("callID", callID);
		paramList.add(param);

	}

	@Override
	public void insertPRNFile(String policyno, String prn, String callid, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("prn", prn != null && prn.length() > 50 ? prn.substring(0, 50) : prn);		
		param.addValue("callid", callid);
		paramList.add(param);
	}

//	@Override
//	public String insertPRNFile(List<MapSqlParameterSource> paramList, HttpSession s) {
//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();
//		
//		
//		Date date = Calendar.getInstance().getTime();
//		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
//		String today = Formatter.format(date);
//
//		
//		jdbctemplate
//		.update(" insert into  [payout].[dbo].[PRN_Upload_Freelook_bckup] Select * from [payout].[dbo].[PRNFile]");
//
//		jdbctemplate.update("truncate table [payout].[dbo].[PRNFile]");
//		String sql = "insert into [payout].[dbo].[PRNFile] ( [policyno],[prn],[callid],[amount],[upl_date],[upl_name]) values "
//				+ "(:policyno,:prn,:callid,:amount,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
//	
//		
//		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
//
//		jdbctemplate.update(
//				"update [payout].[dbo].[PRNFile] set [upl_date] = CONVERT(nvarchar(10),GETDATE(),120) where [upl_date] is null");
//
//		jdbctemplate.update(" update  [payout].[dbo].[PRNFile] set [upl_name] = ? where [upl_name] is null ", username);
//
//		jdbctemplate.update(
//				"update a set a.Mapp_Flag='PaymentDone', a.Current_Status='Payment Process done-Disbursal Pending',\r\n"
//				+ " a.PRN_NUMBER=b.prn, upl_date = CONVERT(varchar, GETDATE(), 127) from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[PRNFile] b\r\n"
//				+ " where a.policyno=b.policyno");
//
//		
//		return freelookUploadRepo.insertPRNFile(sql, paramList);
//		
//	}

	@Override
	public String insertPRNFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		// ✅ Step 1: Backup insert (amount removed)
		jdbctemplate.update("INSERT INTO [payout].[dbo].[PRN_Upload_Freelook_bckup] "
				+ "([callid],[policyno],[prn],[upl_date],[upl_name]) "
				+ "SELECT [callid], [policyno],[prn],[upl_date],[upl_name] " + "FROM [payout].[dbo].[PRNFile]");

		// ✅ Step 2: Truncate table
		jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[PRNFile]");

		// ✅ Step 3: Insert new data (amount removed)
		String sql = "INSERT INTO [payout].[dbo].[PRNFile] " + "([callid], [policyno],[prn],[upl_date],[upl_name]) "
				+ "VALUES (:callid, :policyno,:prn,CAST(GETDATE() AS DATE),:username)";

		// 🔥 username add karo har param me
		for (MapSqlParameterSource param : paramList) {
			param.addValue("username", username);
		}

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		// ✅ Step 4: Update freelook table
		jdbctemplate.update("UPDATE a SET " + "a.Mapp_Flag='PaymentDone', "
				+ "a.Current_Status='Payment Process done-Disbursal Pending', " + "a.PRN_NUMBER=b.prn, "
				+ "a.upl_date = CONVERT(varchar, GETDATE(), 127) " + "FROM [payout].[dbo].[tbl_freelook] a "
				+ "INNER JOIN [payout].[dbo].[PRNFile] b " + "ON a.policyno = b.policyno");

		return "Inserted Successfully: " + rowAff.length;
	}

	@Override
	public String insertMedicalFixFile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[DrcodeFreelookCharges]");
		String sql = "insert into [payout].[dbo].[DrcodeFreelookCharges] ( [DoctorCode],[test],[charges],[upl_date],[upl_name]) values "
				+ "(:doctorcode,:test,:charges,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
		return freelookUploadRepo.insertMedicalFixFile(sql, paramList);
	}

	@Override
	public void insertMedicalFixFile(String doctorcode, String test, String charges,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("doctorcode", doctorcode);
		param.addValue("test", test);
		param.addValue("charges", charges);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertFreelookOneRs(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update(
				" INSERT INTO [payout].[dbo].[tbl_FreelookOneRs_backup] SELECT * FROM [payout].[dbo].[tbl_FreelookOneRs] ");

		jdbctemplate.update(" truncate table [payout].[dbo].[tbl_FreelookOneRs]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_FreelookOneRs] ([PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL], [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [IFSC], [BANKKEY], [BANKDESC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], [RECDATE], [AUTHCODE], [COLLAMT], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [DESCR], [TDSTOT], [GROSS], [Discrepancy_Reason], [Sampler_Name], [Discrepancy_Reason1], [File_Name], [Vendor_Name], [A_c_No], [Mail_Lot], [ipru_Remark], [StatusChq], [OutputChq], [ShiftChq], [TimeChq], [auditChq], [Audit_Reason], [Final_Remark], [Cross_Ref_Policy_No], [Remark], [Reason], [Customer_Name], [Spool_Name], [AccountNo], [IFSC_Code], [RS1_Name], [oStatus], [RemarkOners], [odate], [T_F_acno], [T_F_ifsccode], [True_False], [FinalRemarkOners], [OriginalNameRS1], [Remark2], [Checker_Name], [upl_date], [upl_name])\r\n"
				+ "VALUES (:payDate, :authDate, :clntnum, :reqnno, :cheqno, :payAmt, :reqnType, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypeDes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossPrem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forAttOf, :netAmt, :bankAccKey, :ifsc, :bankKey, :bankDesc, :branchDesc, :bankAccDsc, :remitType, :recDate, :authCode, :collAmt, :statCode, :cownNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, :chdrstcd_e, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zisolName, :descr, :tdstot, :gross, :discrepancyReason, :samplerName, :discrepancyReason1, :fileName, :vendorName, :acNo, :mailLot, :ipruRemark, :status, :output, :shift, :time, :audit, :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :ifscCode, :rs1Name, :oStatus, :remarkOners, :odate, :tfAcNo, :tfIfscCode, :trueFalse, :finalRemarkOners, :originalNameRS1, :remark2,:checkerName,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update("update a set a.OneRsRemark=b.Remark2, a.Mapp_Flag='OneRs_Done', a.OneRupeeFlag='Y'\r\n"
				+ "from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[tbl_FreelookOneRs] b \r\n"
				+ "where a.policyno=b.CHDRNUM and a.BANK_ACCOUNT_NO=b.BANKACCKEY");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Mapp_Flag='DiscrepancyY' , Current_Status='OneRs Dicrepancy'\r\n"
						+ "where OneRsRemark not in ('Ok To Process OneRS','OK TO PROCESS') and  OneRsRemark is not null");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Mapp_Flag='Payment_Y' , Current_Status='Payment Creation pending' \r\n"
						+ "where OneRsRemark in ('Ok To Process OneRS','OK TO PROCESS')");

		jdbctemplate.update(
				" update [payout].[dbo].[tbl_freelook] set Remark='Name Mismatch' , Current_Status='Name Mismatch' \r\n"
						+ "where OneRsRemark not in ('OK TO PROCESS', 'Ok To Process OneRS')");

		return freelookUploadRepo.insertFreelookOneRs(sql, paramList);

	}

	@Override
	public void insertFreelookOneRs(String payDate, String authDate, String clntnum, String reqnno, String cheqno,
			String payAmt, String reqnType, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypeDes, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, String grossPrem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref, String rstaflag,
			String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey, String bankDesc,
			String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode, String collAmt,
			String statCode, String cownNum, String asgnNum, String bnyClt, String prmDetails, String mlResInd,
			String chdrstcd_e, String noteLine01, String noteLine02, String noteLine03, String noteLine04,
			String noteLine05, String zisolName, String descr, String tdstot, String gross, String discrepancyReason,
			String samplerName, String discrepancyReason1, String fileName, String vendorName, String acNo,
			String mailLot, String ipruRemark, String status, String output, String shift, String time, String audit,
			String auditReason, String finalRemark, String crossRefPolicyNo, String remark, String reason,
			String customerName, String spoolName, String accountNo, String ifscCode, String rs1Name, String oStatus,
			String remarkOners, String odate, String tfAcNo, String tfIfscCode, String trueFalse,
			String finalRemarkOners, String originalNameRS1, String remark2, String checkerName,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payAmt", payAmt);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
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
		param.addValue("ctypeDes", ctypeDes);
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
		param.addValue("grossPrem", grossPrem);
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
		param.addValue("forAttOf", forAttOf);
		param.addValue("netAmt", netAmt);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankKey", bankKey);
		param.addValue("bankDesc", bankDesc);
		param.addValue("branchDesc", branchDesc);
		param.addValue("bankAccDsc", bankAccDsc);
		param.addValue("remitType", remitType);
		param.addValue("recDate", recDate);
		param.addValue("authCode", authCode);
		param.addValue("collAmt", collAmt);
		param.addValue("statCode", statCode);
		param.addValue("cownNum", cownNum);
		param.addValue("asgnNum", asgnNum);
		param.addValue("bnyClt", bnyClt);
		param.addValue("prmDetails", prmDetails);
		param.addValue("mlResInd", mlResInd);
		param.addValue("chdrstcd_e", chdrstcd_e);
		param.addValue("noteLine01", noteLine01);
		param.addValue("noteLine02", noteLine02);
		param.addValue("noteLine03", noteLine03);
		param.addValue("noteLine04", noteLine04);
		param.addValue("noteLine05", noteLine05);
		param.addValue("zisolName", zisolName);
		param.addValue("descr", descr);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("discrepancyReason", discrepancyReason);
		param.addValue("samplerName", samplerName);
		param.addValue("discrepancyReason1", discrepancyReason1);
		param.addValue("fileName", fileName);
		param.addValue("vendorName", vendorName);
		param.addValue("acNo", acNo);
		param.addValue("mailLot", mailLot);
		param.addValue("ipruRemark", ipruRemark);
		param.addValue("status", status);
		param.addValue("output", output);
		param.addValue("shift", shift);
		param.addValue("time", time);
		param.addValue("audit", audit);
		param.addValue("auditReason", auditReason);
		param.addValue("finalRemark", finalRemark);
		param.addValue("crossRefPolicyNo", crossRefPolicyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("customerName", customerName);
		param.addValue("spoolName", spoolName);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("rs1Name", rs1Name);
		param.addValue("oStatus", oStatus);
		param.addValue("remarkOners", remarkOners);
		param.addValue("odate", odate);
		param.addValue("tfAcNo", tfAcNo);
		param.addValue("tfIfscCode", tfIfscCode);
		param.addValue("trueFalse", trueFalse);
		param.addValue("finalRemarkOners", finalRemarkOners);
		param.addValue("originalNameRS1", originalNameRS1);
		param.addValue("remark2", remark2);
		param.addValue("checkerName", checkerName);
		paramList.add(param);
	}

	// =============================================================================================================================================================
	@Override
	public String insertMasterchequelist(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[AssignmentMasterChequeList]");
		String sql = "insert into [payout].[dbo].[AssignmentMasterChequeList]([master_code],[product_code],[application_no],[master_policy_no],[source_code],[assignee_code],[master_name],[bank_account_no],[bank_name],[nm_code],[ifsc_code],[call_log_policy_status],[Call_log_RefundPremiums],[call_log_new_business_refund],[Freelook_RefundPremium_LoanCancellation],[new_business_refund],[excess_refund],[Surrender],[noc_given_by_master],[upl_date],[upl_name]) values "
				+ "(:masterCode,:productCode,:applicationNo,:masterPolicyNo,:sourceCode,:assigneeCode,:masterName,"
				+ ":bankAccNo,:bankName,:nMCode,:ifscCode,:callLogPolicyStatusFreelook,:underRefundPremiums,:underNewBusinessRefund,"
				+ ":loanCancellation,:newBusinessRefund,:excessRefund,:surrender,:nocGivenByMaster,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertMasterchequelist(sql, paramList);
	}

	@Override
	public void insertMasterchequelist(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccNo,
			String bankName, String nMCode, String ifscCode, String callLogPolicyStatusFreelook,
			String underRefundPremiums, String underNewBusinessRefund, String loanCancellation,
			String newBusinessRefund, String excessRefund, String surrender, String nocGivenByMaster,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("masterCode", masterCode);
		param.addValue("productCode", productCode);
		param.addValue("applicationNo", applicationNo);
		param.addValue("masterPolicyNo", masterPolicyNo);
		param.addValue("sourceCode", sourceCode);
		param.addValue("assigneeCode", assigneeCode);
		param.addValue("masterName", masterName);
		param.addValue("bankAccNo", bankAccNo);
		param.addValue("bankName", bankName);
		param.addValue("nMCode", nMCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("callLogPolicyStatusFreelook", callLogPolicyStatusFreelook);
		param.addValue("underRefundPremiums", underRefundPremiums);
		param.addValue("underNewBusinessRefund", underNewBusinessRefund);
		param.addValue("loanCancellation", loanCancellation);
		param.addValue("newBusinessRefund", newBusinessRefund);
		param.addValue("excessRefund", excessRefund);
		param.addValue("surrender", surrender);
		param.addValue("nocGivenByMaster", nocGivenByMaster);
		paramList.add(param);

	}

	@Override
	public void insertHoldRelease(String policyno, String callid, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		paramList.add(param);

	}

	@Override
	public String insertHoldRelease(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("insert into  [payout].[dbo].[HoldReleaseBKP] Select * from [payout].[dbo].[HoldRelease]");

		jdbctemplate.update("truncate table [payout].[dbo].[HoldRelease]");
		String sql = "insert into [payout].[dbo].[HoldRelease] ( [policyno],[callid],[upl_date],[upl_name]) values "
				+ "(:policyno,:callid,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update [payout].[dbo].[HoldRelease] set [upl_date] = CONVERT(nvarchar(10),GETDATE(),120) where [upl_date] is null");

		jdbctemplate.update(" update  [payout].[dbo].[HoldRelease] set [upl_name] = ? where [upl_name] is null",
				username);

		jdbctemplate.update(
				"update a set a.Remark = 'WIP', a.holdcallid = null,a.holdDate = null,a.holdflag = null,a.holdowner = null,a.holdReason = null,a.holdsubtype = null from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[HoldRelease] b\r\n"
						+ "where a.policyno != b.policyno and a.Remark='Policy on Hold'");

		return freelookUploadRepo.insertHoldRelease(sql, paramList);

	}

	@Override
	public void insertPBCases(String policyno, String callid, String recvddatetime, String currentdate, String days,
			String calltype, String contactedby, String subtype, String callcategory, String owner, String source,
			String calldesc, String custid, String applicationno, String callstatus, String tat,
			String expectedclosuredate, String recvdby, String recvdtime, String reference, String prodcode, String nri,
			String agentid, String advisorname, String policystatus, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("recvddatetime", recvddatetime);
		param.addValue("currentdate", currentdate);
		param.addValue("days", days);
		param.addValue("calltype", calltype);
		param.addValue("contactedby", contactedby);
		param.addValue("subtype", subtype);
		param.addValue("callcategory", callcategory);
		param.addValue("policyno", policyno);
		param.addValue("owner", owner);
		param.addValue("source", source);
		param.addValue("calldesc", calldesc);
		param.addValue("custid", custid);
		param.addValue("applicationno", applicationno);
		param.addValue("callstatus", callstatus);
		param.addValue("tat", tat);
		param.addValue("expectedclosuredate", expectedclosuredate);
		param.addValue("recvdby", recvdby);
		param.addValue("recvdtime", recvdtime);
		param.addValue("reference", reference);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("agentid", agentid);
		param.addValue("advisorname", advisorname);
		param.addValue("policystatus", policystatus);

		paramList.add(param);

	}

	@Override
	public String insertPBCases(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate
				.update("insert into  [payout].[dbo].[tbl_PB_CasesBKP] Select * from [payout].[dbo].[tbl_PB_CasesBKP]");

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_PB_Cases]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_PB_Cases] ("
				+ "[callid], [recvddatetime], [currentdate], [days], [calltype], [contactedby], "
				+ "[subtype], [callcategory], [policyno], [owner], [source], [calldesc], [custid], "
				+ "[applicationno], [callstatus], [tat], [expectedclosuredate], [recvdby], [recvdtime], "
				+ "[reference], [prodcode], [nri], [agentid], [advisorname], [policystatus], [upl_date], [upl_name]) "
				+ "VALUES (:callid, :recvddatetime, :currentdate, :days, :calltype, :contactedby, "
				+ ":subtype, :callcategory, :policyno, :owner, :source, :calldesc, :custid, "
				+ ":applicationno, :callstatus, :tat, :expectedclosuredate, :recvdby, :recvdtime, "
				+ ":reference, :prodcode, :nri, :agentid, :advisorname, :policystatus, "
				+ "(SELECT CAST(GETDATE() AS Date)), ('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				"update [payout].[dbo].[HoldRelease] set [upl_date] = CONVERT(nvarchar(10),GETDATE(),120) where [upl_date] is null");
//
//		jdbctemplate.update(" update  [payout].[dbo].[HoldRelease] set [upl_name] = ? where [upl_name] is null", username);
//
//		jdbctemplate.update(
//				"update a set a.Remark = 'WIP', a.holdcallid = null,a.holdDate = null,a.holdflag = null,a.holdowner = null,a.holdReason = null,a.holdsubtype = null from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[HoldRelease] b\r\n"
//				+ "where a.policyno != b.policyno and a.Remark='Policy on Hold'");
//
//		
		return freelookUploadRepo.insertPBCases(sql, paramList);

	}

	@Override
	public void insertElePaymentData(String payDate, String authDate, String clntNum, String reqnNo, String cheqNo,
			String payAmt, String reqnType, String chdrNum, String ttmprcNo, String salutl, String lGivName,
			String lSurName, String cltAddr01, String cltAddr02, String cltAddr03, String cltAddr04, String cltAddr05,
			String landmark, String cltPCode, String rmblPhone, String stdHome01, String stdHome02, String homePh01,
			String homePh02, String description, String cntType, String cTypeDes, String agntNum, String agGivName,
			String agSurName, String agntAd01, String agntAd02, String agntAd03, String agntAd04, String agntAd05,
			String lndMark, String pCode, String grossPrem, String pMiscChg, String sDuty, String asgnInd,
			String cpDate, String sInstAmt, String ptDate, String splIndic, String mBnkRef, String rStaFlag,
			String rInternet, String emailOff, String agStdHom01, String agStdHom02, String agHomePh01,
			String agHomePh02, String agEmailOff, String pymtSurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey, String bankDesc,
			String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode, String collAmt,
			String statCode, String cOwnNum, String asgnNum, String bnyClt, String prmDetails, String mlResInd,
			String chdrStcdE, String noteLine01, String noteLine02, String noteLine03, String noteLine04,
			String noteLine05, String zIsolName, String descr, String tdsTot, String gross, String agClntNum,
			String zMastrCd, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("reqnNo", reqnNo);
		param.addValue("cheqNo", cheqNo);
		param.addValue("payAmt", payAmt);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("ttmprcNo", ttmprcNo);
		param.addValue("salutl", salutl);
		param.addValue("lGivName", lGivName);
		param.addValue("lSurName", lSurName);
		param.addValue("cltAddr01", cltAddr01);
		param.addValue("cltAddr02", cltAddr02);
		param.addValue("cltAddr03", cltAddr03);
		param.addValue("cltAddr04", cltAddr04);
		param.addValue("cltAddr05", cltAddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltPCode", cltPCode);
		param.addValue("rmblPhone", rmblPhone);
		param.addValue("stdHome01", stdHome01);
		param.addValue("stdHome02", stdHome02);
		param.addValue("homePh01", homePh01);
		param.addValue("homePh02", homePh02);
		param.addValue("description", description);
		param.addValue("cntType", cntType);
		param.addValue("cTypeDes", cTypeDes);
		param.addValue("agntNum", agntNum);
		param.addValue("agGivName", agGivName);
		param.addValue("agSurName", agSurName);
		param.addValue("agntAd01", agntAd01);
		param.addValue("agntAd02", agntAd02);
		param.addValue("agntAd03", agntAd03);
		param.addValue("agntAd04", agntAd04);
		param.addValue("agntAd05", agntAd05);
		param.addValue("lndMark", lndMark);
		param.addValue("pCode", pCode);
		param.addValue("grossPrem", grossPrem);
		param.addValue("pMiscChg", pMiscChg);
		param.addValue("sDuty", sDuty);
		param.addValue("asgnInd", asgnInd);
		param.addValue("cpDate", cpDate);
		param.addValue("sInstAmt", sInstAmt);
		param.addValue("ptDate", ptDate);
		param.addValue("splIndic", splIndic);
		param.addValue("mBnkRef", mBnkRef);
		param.addValue("rStaFlag", rStaFlag);
		param.addValue("rInternet", rInternet);
		param.addValue("emailOff", emailOff);
		param.addValue("agStdHom01", agStdHom01);
		param.addValue("agStdHom02", agStdHom02);
		param.addValue("agHomePh01", agHomePh01);
		param.addValue("agHomePh02", agHomePh02);
		param.addValue("agEmailOff", agEmailOff);
		param.addValue("pymtSurc", pymtSurc);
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
		param.addValue("forAttOf", forAttOf);
		param.addValue("netAmt", netAmt);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankKey", bankKey);
		param.addValue("bankDesc", bankDesc);
		param.addValue("branchDesc", branchDesc);
		param.addValue("bankAccDsc", bankAccDsc);
		param.addValue("remitType", remitType);
		param.addValue("recDate", recDate);
		param.addValue("authCode", authCode);
		param.addValue("collAmt", collAmt);
		param.addValue("statCode", statCode);
		param.addValue("cOwnNum", cOwnNum);
		param.addValue("asgnNum", asgnNum);
		param.addValue("bnyClt", bnyClt);
		param.addValue("prmDetails", prmDetails);
		param.addValue("mlResInd", mlResInd);
		param.addValue("chdrStcdE", chdrStcdE);
		param.addValue("noteLine01", noteLine01);
		param.addValue("noteLine02", noteLine02);
		param.addValue("noteLine03", noteLine03);
		param.addValue("noteLine04", noteLine04);
		param.addValue("noteLine05", noteLine05);
		param.addValue("zIsolName", zIsolName);
		param.addValue("descr", descr);
		param.addValue("tdsTot", tdsTot);
		param.addValue("gross", gross);
		param.addValue("agClntNum", agClntNum);
		param.addValue("zMastrCd", zMastrCd);

		paramList.add(param);

	}

	@Override
	public String insertElePaymentData(List<MapSqlParameterSource> paramList, HttpSession s) {

		SimpleDateFormat format1 = new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat format2 = new SimpleDateFormat("dd-MMM-yy");

		jdbctemplate.update("truncate table [SheetKraft].[dbo].[tbl_ConsoSpoolMaster]");

		String sql = "INSERT INTO [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] (\r\n"
				+ "    [PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL],\r\n"
				+ "    [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], \r\n"
				+ "    [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], \r\n"
				+ "    [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], \r\n"
				+ "    [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], \r\n"
				+ "    [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], \r\n"
				+ "    [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], \r\n"
				+ "    [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [IFSC], [BANKKEY], [BANKDESC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], \r\n"
				+ "    [RECDATE], [AUTHCODE], [COLLAMT], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], \r\n"
				+ "    [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [DESCR], \r\n"
				+ "    [TDSTOT], [GROSS], [AGCLNTNUM], [ZMASTRCD]\r\n" + ") VALUES (\r\n"
				+ "    :payDate, :authDate, :clntNum, :reqnNo, :cheqNo, :payAmt, :reqnType, :chdrNum, :ttmprcNo, :salutl,\r\n"
				+ "    :lGivName, :lSurName, :cltAddr01, :cltAddr02, :cltAddr03, :cltAddr04, :cltAddr05, :landmark, :cltPCode, \r\n"
				+ "    :rmblPhone, :stdHome01, :stdHome02, :homePh01, :homePh02, :description, :cntType, :cTypeDes, :agntNum, \r\n"
				+ "    :agGivName, :agSurName, :agntAd01, :agntAd02, :agntAd03, :agntAd04, :agntAd05, :lndMark, :pCode, \r\n"
				+ "    :grossPrem, :pMiscChg, :sDuty, :asgnInd, :cpDate, :sInstAmt, :ptDate, :splIndic, :mBnkRef, :rStaFlag, \r\n"
				+ "    :rInternet, :emailOff, :agStdHom01, :agStdHom02, :agHomePh01, :agHomePh02, :agEmailOff, :pymtSurc, \r\n"
				+ "    :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, \r\n"
				+ "    :forAttOf, :netAmt, :bankAccKey, :ifsc, :bankKey, :bankDesc, :branchDesc, :bankAccDsc, :remitType, \r\n"
				+ "    :recDate, :authCode, :collAmt, :statCode, :cOwnNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, \r\n"
				+ "    :chdrStcdE, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zIsolName, :descr, \r\n"
				+ "    :tdsTot, :gross, :agClntNum, :zMastrCd\r\n" + ");\r\n" + "";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='I' where REQNTYPE='5'");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='ECS' where REQNTYPE='9'");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='T' where REQNTYPE='G'");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='F' where REQNTYPE='F'");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='A' where REQNTYPE='A'");
		jdbctemplate
				.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='Credit Card' where REQNTYPE='8'");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='Aadhar' where REQNTYPE='E'");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='N' where REQNTYPE='B' and [PAYAMT] < '200000'");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='R' where REQNTYPE='B' and [PAYAMT] >= '200000'");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET Mode='M' where DESCR like '%IMPS%' and DESCR IS NOT NULL");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET PYMTSURC='SB' where PYMTSURC='EO'");
		jdbctemplate
				.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET PYMTSURC='IN_SB' where PYMTSURC='IN_EO'");
		jdbctemplate.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET PYMTSURC='AM' where PYMTSURC='MU'");
		jdbctemplate
				.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET PYMTSURC='RP_SB' where PYMTSURC='RP_EO'");
		jdbctemplate
				.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET PYMTSURC='IN_AM' where PYMTSURC='IN_MU'");
		jdbctemplate
				.update("UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET PYMTSURC='RP_AM' where PYMTSURC='RP_MU'");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),LGIVNAME)+ ' ' + CONVERT(VARCHAR(255),LSURNAME) where SALUTL IS NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),SALUTL)+ ' ' + CONVERT(VARCHAR(255),LSURNAME) where LGIVNAME IS NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),SALUTL)+ ' ' + CONVERT(VARCHAR(255),LGIVNAME) where LSURNAME IS NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = LSURNAME where SALUTL IS NULL and LGIVNAME IS NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = LGIVNAME where SALUTL IS NULL and LSURNAME IS NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = SALUTL where LGIVNAME IS NULL and LSURNAME IS NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),SALUTL)+ ' ' + CONVERT(VARCHAR(255),LGIVNAME)+ ' ' + CONVERT(VARCHAR(255),LSURNAME) where SALUTL IS NOT NULL and LGIVNAME IS NOT NULL and LSURNAME IS NOT NULL");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),LGIVNAME)+ ' ' + CONVERT(VARCHAR(255),LSURNAME) where SALUTL = ''");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),SALUTL)+ ' ' + CONVERT(VARCHAR(255),LSURNAME) where LGIVNAME = ''");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),SALUTL)+ ' ' + CONVERT(VARCHAR(255),LGIVNAME) where LSURNAME = ''");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET [Customer Name] = CONVERT(VARCHAR(255),SALUTL)+ ' ' + CONVERT(VARCHAR(255),LGIVNAME) where LSURNAME = ''");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET paydatenew = FORMAT(CONVERT(DATE, CAST(PAYDATE AS CHAR(8)), 112), 'dd-MMM-yy') WHERE ISDATE(PAYDATE) = 1");
		jdbctemplate.update(
				"UPDATE [SheetKraft].[dbo].[tbl_ConsoSpoolMaster] SET authdatenew = FORMAT(CONVERT(DATE, CAST(AUTHDATE AS CHAR(8)), 112), 'dd-MMM-yy') WHERE ISDATE(AUTHDATE) = 1 ");

		return freelookUploadRepo.insertElePaymentData(sql, paramList);
	}

	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================

}