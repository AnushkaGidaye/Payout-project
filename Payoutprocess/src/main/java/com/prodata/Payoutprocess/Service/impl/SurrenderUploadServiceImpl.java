package com.prodata.Payoutprocess.Service.impl;

import java.math.BigInteger;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SurrenderUploadRepo;

@Service
public class SurrenderUploadServiceImpl implements SurrenderUploadService {

	@Autowired
	SurrenderUploadRepo surrenderUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	@Autowired
	private DataSource datasource; // connection use

	@Override
	public String insertcordysreport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Case_Status_Report_Surrender]");

		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_Surrender] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[BANK_NAME],[BANK_ACCOUNT_NO],[MICR_CODE],[IFSC_CODE],[SACS_CODE],[SACS_TYPE],[PAYOUT_TYPE],[PAYOUT_AMOUNT],[RECVDDATE],[PROCESSED_DATE],[CLIENT_ID],[CUSTOMER_NAME],[PAY_TYPE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[ASSIGNEE_NAME],[ASSIGNEE_NO],[INSTRUCTIONS],[MEDICAL],[STAMP_DUTY],[upl_date],[upl_name]) values (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:bankName,:bankAccountNo,:micrCode,:ifscCode,:sacsCode,:sacsType,:payoutType,:payoutAmount,:receivedDate,:processedDate,:clientId,:customerName,:payType,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,:assigneeName,:assigneeNo,:instructions,:medical,:stampDuty,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate
//				.update("update Cordys_Case_Status_Report_Surrender set de_flag ='Y' where BANK_ACCOUNT_NO is null");
//		jdbctemplate.update("");
//		jdbctemplate.update("");

		return rowAff.toString();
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

	@Override
	public String insertcordysreportRE(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Case_Status_Report_Surrender]");

		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_Surrender] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[BANK_NAME],[BANK_ACCOUNT_NO],[MICR_CODE],[IFSC_CODE],[SACS_CODE],[SACS_TYPE],[PAYOUT_TYPE],[PAYOUT_AMOUNT],[RECVDDATE],[PROCESSED_DATE],[CLIENT_ID],[CUSTOMER_NAME],[PAY_TYPE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[ASSIGNEE_NAME],[ASSIGNEE_NO],[INSTRUCTIONS],[MEDICAL],[STAMP_DUTY],[upl_date],[upl_name]) values (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:bankName,:bankAccountNo,:micrCode,:ifscCode,:sacsCode,:sacsType,:payoutType,:payoutAmount,:receivedDate,:processedDate,:clientId,:customerName,:payType,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,:assigneeName,:assigneeNo,:instructions,:medical,:stampDuty,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ "a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], \r\n"
						+ "a.[SPAARCSTATUS]=b.[SPAARC_STATUS],	a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], \r\n"
						+ "a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], \r\n"
						+ "a.[PayoutType]=b.[PAYOUT_TYPE],	a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID],\r\n"
						+ "a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], \r\n"
						+ "a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], \r\n"
						+ "a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO],\r\n"
						+ "a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],	a.[STAMP_DUTY]=b.[STAMP_DUTY], a.Vendor=b.VENDOR,a.[upl_date]=b.[upl_date], \r\n"
						+ "a.[upl_name]=b.[upl_name],a.Mapp_Flag='CordysY' , a.Current_Status='Fresh Allocate' from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b\r\n"
						+ "	where a.callid=b.CALL_ID  and a.Mapp_Flag= ('de_flag_Y')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Done - Transaction Not Triggered' , Mapp_Flag='Transaction Not Triggered', Remark='Allocation Done - Transaction Not Triggered'  where Current_Status ='Fresh Allocate' and lpps_amount is null and Vendor is not null  and TOF_Cases !='Transfer of Funds'");

//		jdbctemplate.update(
//				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
//						+ "a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], \r\n"
//						+ "a.[SPAARCSTATUS]=b.[SPAARC_STATUS],	a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], \r\n"
//						+ "a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], \r\n"
//						+ "a.[PayoutType]=b.[PAYOUT_TYPE],	a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID],\r\n"
//						+ "a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], \r\n"
//						+ "a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], \r\n"
//						+ "a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO],\r\n"
//						+ "a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],	a.[STAMP_DUTY]=b.[STAMP_DUTY], a.Vendor=b.VENDOR,a.[upl_date]=b.[upl_date], \r\n"
//						+ "a.[upl_name]=b.[upl_name],a.Mapp_Flag='CordysY' , a.Current_Status='Fresh Allocate' from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b\r\n"
//						+ "	where a.callid=b.CALL_ID  and a.Mapp_Flag='de_flag_Y'");

		jdbctemplate.update(
				"update a set  a.[CordysVendor]=b.[VENDOR], a.Vendor=b.VENDOR from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID  ");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ " a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], \r\n"
						+ "a.[SPAARCSTATUS]=b.[SPAARC_STATUS],	a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], \r\n"
						+ "a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], \r\n"
						+ "a.[PayoutType]=b.[PAYOUT_TYPE],	a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID],\r\n"
						+ "a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], \r\n"
						+ "a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], \r\n"
						+ "a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO],\r\n"
						+ "a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],	a.[STAMP_DUTY]=b.[STAMP_DUTY], a.Vendor=b.VENDOR \r\n"
						+ "from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed') ");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y', Current_Status='Fresh Allocate', Remark='Fresh Allocate', de_flag='Y' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='CordysY' and Vendor !='CAMS' ");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='CordysY' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Payment_done='Y', Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where CordysStatus like '%PAYMENT AUTHORIZATION DONE%' and Mapp_Flag='CordysY' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Payment_pending='Y',  Remark='Payment Creation pending', Mapp_Flag='Payment_Y' , Current_Status='Payment Creation pending' \r\n"
						+ "where Mapp_Flag='CordysY' and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set   Remark='Policy on Hold', Mapp_Flag='Hold_Y' , Current_Status='Policy on Hold' \r\n"
						+ "where  OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "and Current_Status = 'Payment Creation pending' and CordysStatus is not null and Vendor !='CAMS' and holdflag='Y'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set re_pending ='Y', Remark='Waiting for Rs.1 Authentication', Mapp_Flag='RE1 PENDING' , Current_Status='Waiting for Rs.1 Authentication'\r\n"
						+ "where Mapp_Flag='CordysY' and OneRsRemarkFinal is null and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Current_Status='Discrepancy Pool' , Mapp_Flag='DiscrepancyY' , Remark='Discrepancy Pool', Disc_flag='Y' \r\n"
						+ "where Mapp_Flag='CordysY' and OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

		return rowAff.toString();
	}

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

	// ================================================================================================================================================================================================

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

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
	public void insert_Ckyc(String contractno, String clientNumber, String clientRole, String issueauth,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clientNumber", clientNumber);
		param.addValue("clientRole", clientRole);
		param.addValue("issueauth", issueauth);

		paramList.add(param);
	}

	@Override
	public String insert_Ckyc(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[CkycBO_Surrender]");

		String sql = "insert into [payout].[dbo].[CkycBO_Surrender] ([contractno],[clientNumber],[clientRole],[issueauth], upl_date, upl_user) "
				+ "values (:contractno,:clientNumber,:clientRole,:issueauth,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a. Issueauth = b.issueauth from tbl_surrender a , CkycBO_Surrender b where a.policyno = b.contractno and b.clientRole ='OW'");

		return rowAff.toString();
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertAssignmentMasterFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Assignment_Master_File_freelook]");
		String sql = "insert into [payout].[dbo].[Assignment_Master_File_freelook] ([LOCATION],[Groupname],[Subgroup],[Assignee],[upl_date],[upl_name]) values (:location,:groupName,:subGroup,:assignee,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertassignmentmaster(sql, paramList);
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

	// ================================================================================================================================================================================================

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
		return surrenderUploadRepo.insertMasterchequelist(sql, paramList);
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
	public String insertcordysreportprn(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender]");

		String sql = "insert into [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[LE_ERROR],[RECVDDATE],[PROCESSED_DATE], [processedDate], [ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[upl_date],[upl_name]) values"
				+ " (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:leerror,:receivedDate,:processedDate, :processedId, :allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate
//				.update("update Cordys_Status_Allocation_PRN_Surrender set ctm_flag='Y' where status like '%Failed%'");

		return rowAff.toString();
	}

	@Override
	public void insertcordysreportprn(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String leerror, String receivedDate, String processedDate, String processedId, String allocationDate,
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
		param.addValue("processedId", processedId);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);

		paramList.add(param);

	}

	@Override
	public String insertcordysreportprnRE(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender]");

		String sql = "insert into [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[LE_ERROR],[RECVDDATE],[PROCESSED_DATE], processedDate, [ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[upl_date],[upl_name]) values"
				+ " (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:leerror,:receivedDate,:processedDate, :processedId, :allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE],\r\n"
						+ "						 a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ "						 a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ "						 a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],\r\n"
						+ "						 a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[upl_date]=b.[upl_date], \r\n"
						+ "						 a.[upl_name]=b.[upl_name], a.Mapp_Flag='Cordys_PRN_Y' \r\n"
						+ "						 from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b \r\n"
						+ "						 where a.callid=b.CALL_ID and a.Current_Status ='Allocation Pending' and a.Mapp_Flag='Pending'");

		jdbctemplate.update(
				"update a set a.[CordysVendor]=b.[VENDOR],  a.Vendor=b.VENDOR  from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID ");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='de_flag_Y' , Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where Mapp_Flag='Cordys_PRN_Y' and InwardDate is null and (SPAARCREMARKS is null  or SPAARCREMARKS ='') and Vendor in ('PRO DATA','OCR') and Remark ='Allocation Pending' ");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Done - Transaction Not Triggered' , Mapp_Flag='Transaction Not Triggered', Remark='Allocation Done - Transaction Not Triggered'  where Current_Status ='Fresh Allocate' and lpps_amount is null and Vendor is not null  and (TOF_Cases !='Transfer of Funds' OR TOF_Cases is null)");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y'\r\n"
						+ "where  Mapp_Flag='Cordys_PRN_Y' \r\n"
						+ "and Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS') and (SPAARCREMARKS is not null and  SPAARCREMARKS !='') \r\n"
						+ "and Mapp_Flag='Cordys_PRN_Y'  and InwardDate is null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");
		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status not in ('Allocation Pending','Transaction Not Triggered') and Vendor is not null");

		return rowAff.toString();
	}

	@Override
	public void insertcordysreportprnRE(String contractNo, String callId, String callType, String subType,
			String status, String vendor, String mandateNumber, String prnNumber, String spaarcStatus,
			String spaarcRemarks, String leerror, String receivedDate, String processedDate, String processedId,
			String allocationDate, String modifiedBy, String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo,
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
		param.addValue("processedId", processedId);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);

		paramList.add(param);

	}

	@Override
	public void insertcordysreportprnNewRE(String nameOfbankActholder, String bankName, String bankAccountNo,
			String typeOfAccount, String micrCode, String ifscCode, String callId, String payoutAmount, String prnNo,
			String status, String policyNo, String source, String assigneeFlag, String stpFlag, String sacsType,
			String sacsCode, String penny, String payoutType, String payType, String panauthwsFlag, String pan,
			String modifiedOn, String modifiedBy, String kyc, String dataentry, String createdOn, String createdBy,
			String clientId, String branchName, String vendorId, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("nameOfbankActholder", nameOfbankActholder);
		param.addValue("bankName", bankName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("typeOfAccount", typeOfAccount);
		param.addValue("micrCode", micrCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("callId", callId);
		param.addValue("payoutAmount", payoutAmount);
		param.addValue("prnNo", prnNo);
		param.addValue("status", status);
		param.addValue("policyNo", policyNo);
		param.addValue("source", source);
		param.addValue("assigneeFlag", assigneeFlag);
		param.addValue("stpFlag", stpFlag);
		param.addValue("sacsType", sacsType);
		param.addValue("sacsCode", sacsCode);
		param.addValue("penny", penny);
		param.addValue("payoutType", payoutType);
		param.addValue("payType", payType);
		param.addValue("panauthwsFlag", panauthwsFlag);
		param.addValue("pan", pan);
		param.addValue("modifiedOn", modifiedOn);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("kyc", kyc);
		param.addValue("dataentry", dataentry);
		param.addValue("createdOn", createdOn);
		param.addValue("createdBy", createdBy);
		param.addValue("clientId", clientId);
		param.addValue("branchName", branchName);
		param.addValue("vendorId", vendorId);

		paramList.add(param);
	}

	@Override
	public String insertcordysreportprnNewRE(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New]");

		String sql = "INSERT INTO [dbo].[Cordys_Status_Allocation_PRN_Surrender_New] ([nameOfbankActholder],[bankName],[bankAccountNo],[typeOfAccount],[micrCode],[ifscCode],[callId],[payoutAmount],[prnNo],[status],[policyNo],[source],[assigneeFlag],[stpFlag],[sacsType],[sacsCode],[penny],[payoutType],[payType],[panauthwsFlag],[pan],[modifiedOn],[modifiedBy],[kyc],[dataentry],[createdOn],[createdBy],[clientId],[branchName],[vendorId], [upl_date],[upl_name]) values"
				+ " (:nameOfbankActholder,:bankName,:bankAccountNo,:typeOfAccount,:micrCode,:ifscCode,:callId,:payoutAmount,:prnNo,:status,"
				+ ":policyNo,:source,:assigneeFlag, :stpFlag, :sacsType,:sacsCode,:penny,:payoutType,"
				+ ":payType,:panauthwsFlag, :pan, :modifiedOn, :modifiedBy,:kyc, :dataentry, :createdOn, :createdBy, :clientId, :branchName,:vendorId, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"UPDATE a SET a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId, a.[Vendor]=b.vendorId, a.[MODIFIED_BY]=b.modifiedBy FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid=b.callId WHERE a.Current_Status='Allocation Pending' AND a.Mapp_Flag='Pending'");

		jdbctemplate.update(
				"UPDATE a SET a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId, a.[Vendor]=b.vendorId, a.[MODIFIED_BY]=b.modifiedBy FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid=b.callId");

		jdbctemplate.update("update a set a.[callid]=b.callId,  \r\n"
				+ "						[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId, a.[Vendor]=b.vendorId,  a.[PRN_NUMBER]=b.prnNo, \r\n"
				+ "						a.[BankName]=b.bankName, a.[BANK_ACCOUNT_NO]=b.bankAccountNo, \r\n"
				+ "						[MICRCode]=b.micrCode, a.[IFSC_CODE]=b.ifscCode, a.[SACSCode]=b.sacsCode, a.[SacsType]=b.sacsType, \r\n"
				+ "						[PayoutType]=b.payoutType,	a.[PAYOUTAMOUNT]=b.payoutAmount, a.[clientID]=b.clientId,\r\n"
				+ "						[customer fullname]=b.nameOfbankActholder, a.[PAY_TYPE]=b.payType,  \r\n"
				+ "						[MODIFIED_BY]=b.modifiedBy,  \r\n"
				+ "						a.[upl_date]=b.[upl_date], \r\n"
				+ "						[upl_name]=b.[upl_name],a.Mapp_Flag='Cordys_PRNNew_Y' , a.Current_Status='Fresh Allocate' \r\n"
				+ "						from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].Cordys_Status_Allocation_PRN_Surrender_New b\r\n"
				+ "						where a.callid=b.callId and a.Mapp_Flag in  ('de_flag_Y' , 'Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='de_flag_Y' , Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where Mapp_Flag='Cordys_PRNNew_Y' and InwardDate is null and (SPAARCREMARKS is null  or SPAARCREMARKS ='') and Vendor in ('PRO DATA','OCR') and Remark ='Allocation Pending'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Done - Transaction Not Triggered' , Mapp_Flag='Transaction Not Triggered', Remark='Allocation Done - Transaction Not Triggered'  where Current_Status ='Fresh Allocate' and lpps_amount is null and Vendor is not null  and (TOF_Cases !='Transfer of Funds' OR TOF_Cases is null)");

		jdbctemplate.update("update a set a.[callid]=b.callId, \r\n"
				+ "						[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId,  a.[PRN_NUMBER]=b.prnNo, \r\n"
				+ "						a.[BankName]=b.bankName, a.[BANK_ACCOUNT_NO]=b.bankAccountNo, \r\n"
				+ "						[MICRCode]=b.micrCode, a.[IFSC_CODE]=b.ifscCode, a.[SACSCode]=b.sacsCode, a.[SacsType]=b.sacsType, \r\n"
				+ "						[PayoutType]=b.payoutType,	a.[PAYOUTAMOUNT]=b.payoutAmount, a.[clientID]=b.clientId,\r\n"
				+ "						[customer fullname]=b.nameOfbankActholder, a.[PAY_TYPE]=b.payType,  \r\n"
				+ "						[MODIFIED_BY]=b.modifiedBy,  \r\n"
				+ "					    a.Vendor=b.vendorId,a.[upl_date]=b.[upl_date]\r\n"
				+ "						from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].Cordys_Status_Allocation_PRN_Surrender_New b \r\n"
				+ "						where a.callid=b.callId and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y', Current_Status='Fresh Allocate', Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='Cordys_PRNNew_Y' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y'\r\n"
						+ "where  Mapp_Flag='Cordys_PRNNew_Y' \r\n"
						+ "and Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS') and (SPAARCREMARKS is not null and  SPAARCREMARKS !='') \r\n"
						+ "and Mapp_Flag='Cordys_PRNNew_Y'  and InwardDate is null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y' \r\n"
						+ "where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='Cordys_PRNNew_Y' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status not in ('Allocation Pending','Transaction Not Triggered') and Vendor is not null");

		jdbctemplate.update(
				"UPDATE a SET a.PRN_NUMBER = b.prnNo FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid = b.callId WHERE b.status = 'PAYMENT AUTHORIZATION DONE'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Payment_done='Y', Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' \r\n"
						+ "where CordysStatus like '%PAYMENT AUTHORIZATION DONE%' and Mapp_Flag='Cordys_PRNNew_Y' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Payment_pending='Y',  Remark='Payment Creation pending', Mapp_Flag='Payment_Y' , Current_Status='Payment Creation pending' \r\n"
						+ "						where Mapp_Flag='Cordys_PRNNew_Y' and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "						and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set   Remark='Policy on Hold', Mapp_Flag='Hold_Y' , Current_Status='Policy on Hold' \r\n"
						+ "						where  OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "						and Current_Status = 'Payment Creation pending' and CordysStatus is not null and Vendor !='CAMS' and holdflag='Y'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set re_pending ='Y', Remark='Waiting for Rs.1 Authentication', Mapp_Flag='RE1 PENDING' , Current_Status='Waiting for Rs.1 Authentication'\r\n"
						+ "				where Mapp_Flag='Cordys_PRNNew_Y' and OneRsRemarkFinal is null and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Current_Status='Discrepancy Pool' , Mapp_Flag='DiscrepancyY' , Remark='Discrepancy Pool', Disc_flag='Y' \r\n"
						+ "						where Mapp_Flag='Cordys_PRNNew_Y' and OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "						and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"UPDATE a SET a.[CordysStatus]=b.[STATUS], a.[Vendor]=b.vendorId, a.[MODIFIED_BY]=b.modifiedBy FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid=b.callId");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

//		jdbctemplate
//				.update("update Cordys_Status_Allocation_PRN_Surrender set ctm_flag='Y' where status like '%Failed%'");

		return rowAff.toString();
	}

	@Override
	public void insertcordysreportprnNew(String nameOfbankActholder, String bankName, String bankAccountNo,
			String typeOfAccount, String micrCode, String ifscCode, String callId, String payoutAmount, String prnNo,
			String status, String policyNo, String source, String assigneeFlag, String stpFlag, String sacsType,
			String sacsCode, String penny, String payoutType, String payType, String panauthwsFlag, String pan,
			String modifiedOn, String modifiedBy, String kyc, String dataentry, String createdOn, String createdBy,
			String clientId, String branchName, String vendorId, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("nameOfbankActholder", nameOfbankActholder);
		param.addValue("bankName", bankName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("typeOfAccount", typeOfAccount);
		param.addValue("micrCode", micrCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("callId", callId);
		param.addValue("payoutAmount", payoutAmount);
		param.addValue("prnNo", prnNo);
		param.addValue("status", status);
		param.addValue("policyNo", policyNo);
		param.addValue("source", source);
		param.addValue("assigneeFlag", assigneeFlag);
		param.addValue("stpFlag", stpFlag);
		param.addValue("sacsType", sacsType);
		param.addValue("sacsCode", sacsCode);
		param.addValue("penny", penny);
		param.addValue("payoutType", payoutType);
		param.addValue("payType", payType);
		param.addValue("panauthwsFlag", panauthwsFlag);
		param.addValue("pan", pan);
		param.addValue("modifiedOn", modifiedOn);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("kyc", kyc);
		param.addValue("dataentry", dataentry);
		param.addValue("createdOn", createdOn);
		param.addValue("createdBy", createdBy);
		param.addValue("clientId", clientId);
		param.addValue("branchName", branchName);
		param.addValue("vendorId", vendorId);

		paramList.add(param);
	}

	@Override
	public String insertcordysreportprnNew(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New]");

		String sql = "INSERT INTO [dbo].[Cordys_Status_Allocation_PRN_Surrender_New] ([nameOfbankActholder],[bankName],[bankAccountNo],[typeOfAccount],[micrCode],[ifscCode],[callId],[payoutAmount],[prnNo],[status],[policyNo],[source],[assigneeFlag],[stpFlag],[sacsType],[sacsCode],[penny],[payoutType],[payType],[panauthwsFlag],[pan],[modifiedOn],[modifiedBy],[kyc],[dataentry],[createdOn],[createdBy],[clientId],[branchName],[vendorId], [upl_date],[upl_name]) values"
				+ " (:nameOfbankActholder,:bankName,:bankAccountNo,:typeOfAccount,:micrCode,:ifscCode,:callId,:payoutAmount,:prnNo,:status,"
				+ ":policyNo,:source,:assigneeFlag, :stpFlag, :sacsType,:sacsCode,:penny,:payoutType,"
				+ ":payType,:panauthwsFlag, :pan, :modifiedOn, :modifiedBy,:kyc, :dataentry, :createdOn, :createdBy, :clientId, :branchName,:vendorId , (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate
//				.update("update Cordys_Status_Allocation_PRN_Surrender set ctm_flag='Y' where status like '%Failed%'");

		return rowAff.toString();
	}

	@Override
	public void insertpayoutcontractbo(String contractNo, String assigneeId, String assigneeName, String clientNumber,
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
	public String insertpayoutcontractbo(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================

	@Override
	public String insertSurrenderOneRs(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
//		String sql = "insert into [payout].[tbl_ChequeOneRs]([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],[LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03],[NOTELINE04],[NOTELINE05],[ZISOLNAME],[DESCR],[TDSTOT],[GROSS],[Discrepancy_Reason],[Sampler_Name],[Discrepancy_Reason1],[File_Name],[Vendor_Name],[A_c_No],[Mail_Lot],[ipru_Remark],[StatusChq],[OutputChq],[ShiftChq],[TimeChq],[auditChq],[Audit_Reason],[Final_Remark],[Cross_Ref_Policy_No],[Remark],[Reason],[Customer_Name],[Spool_Name],[AccountNo],[IFSC_Code],[RS1_Name],[oStatus],[RemarkOners],[odate],[T_F_acno],[T_F_ifsccode],[True_False],[FinalRemarkOners],[OriginalNameRS1],[Remark2],[Checker_Name],[upl_date],[upl_name]) values (:payDate,:authDate,:clntnum ,: reqnno,: cheqno,: payAmt ,: reqnType ,: chdrnum ,: ttmprcno ,: salutl ,: lgivname ,: lsurname ,: cltaddr01 ,: cltaddr02 ,: cltaddr03 ,: cltaddr04  ,: cltaddr05 ,: landmark ,: cltpcode ,: rmblphone ,: stdhome01 ,: stdhome02 ,: homeph01 ,: homeph02 ,: description ,: cnttype ,: ctypeDes \r\n"
//				+ ": agntnum ,: aggivname ,: agsurname ,: agntad01 ,: agntad02 ,: agntad03 ,: agntad04 ,: agntad05 ,: lndmark ,: pcode ,: grossPrem ,: pmiscchg ,: sduty ,: asgnind ,: cpdate ,: sinstamt ,: ptdate ,: splindic ,: mbnkref ,: rstaflag ,: rinternet ,: emailoff ,: agstdhom01 ,: agstdhom02 ,: aghomeph01 ,: aghomeph02 ,: agemailoff ,: pymtsurc ,: adsc01 ,: adsc02 ,: adsc03 ,: adsc04 ,: adsc05 ,: adsc06 ,: adsc07 ,: adsc08 ,: adsc09 ,: adsc10 ,: forAttOf ,: netAmt ,: bankAccKey ,: ifsc ,: bankKey ,: bankDesc ,: branchDesc ,: bankAccDsc ,: remitType ,: recDate ,: authCode ,: collAmt ,: statCode ,: cownNum ,: asgnNum ,: bnyClt ,: prmDetails ,: mlResInd, \r\n"
//				+ ": chdrstcd_e ,: noteLine01 ,: noteLine02 ,: noteLine03 ,: noteLine04 ,: noteLine05 ,: zisolName ,: descr ,: tdstot ,: gross ,: discrepancyReason ,: samplerName ,: discrepancyReason1 ,: fileName ,: vendorName ,: acNo ,: mailLot ,: ipruRemark ,: status ,: output ,: shift ,: time ,: audit ,: auditReason ,: finalRemark ,: crossRefPolicyNo ,: remark ,: reason ,: customerName ,: spoolName ,: accountNo ,: ifscCode ,: rs1Name ,: oStatus ,: remarkOners ,: odate ,: tfAcNo ,: tfIfscCode ,: trueFalse ,: finalRemarkOners,: originalNameRS1 ,: checkerName , (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		jdbctemplate.update(
				"INSERT INTO [dbo].[tbl_SurrenderOneRsInput_bckup] SELECT * FROM [dbo].[tbl_SurrenderOneRsInput]");

		jdbctemplate.update("truncate table [dbo].[tbl_SurrenderOneRsInput]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_SurrenderOneRsInput] ([PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL], [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [IFSC], [BANKKEY], [BANKDESC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], [RECDATE], [AUTHCODE], [COLLAMT], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [DESCR], [TDSTOT], [GROSS], [Discrepancy_Reason], [Sampler_Name], [Discrepancy_Reason1], [File_Name], [Vendor_Name], [A_c_No], [Mail_Lot], [ipru_Remark], [StatusChq], [OutputChq], [ShiftChq], [TimeChq], [auditChq], [Audit_Reason], [Final_Remark], [Cross_Ref_Policy_No], [Remark], [Reason], [Customer_Name], [Spool_Name], [AccountNo], [IFSC_Code], [RS1_Name], [oStatus], [RemarkOners], [odate], [T_F_acno], [T_F_ifsccode], [True_False], [FinalRemarkOners], [OriginalNameRS1], [Remark2], [Checker_Name], [upl_date], [upl_name])\r\n"
				+ "VALUES (:payDate, :authDate, :clntnum, :reqnno, :cheqno, :payAmt, :reqnType, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypeDes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossPrem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forAttOf, :netAmt, :bankAccKey, :ifsc, :bankKey, :bankDesc, :branchDesc, :bankAccDsc, :remitType, :recDate, :authCode, :collAmt, :statCode, :cownNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, :chdrstcd_e, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zisolName, :descr, :tdstot, :gross, :discrepancyReason, :samplerName, :discrepancyReason1, :fileName, :vendorName, :acNo, :mailLot, :ipruRemark, :status, :output, :shift, :time, :audit, :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :ifscCode, :rs1Name, :oStatus, :remarkOners, :odate, :tfAcNo, :tfIfscCode, :trueFalse, :finalRemarkOners, :originalNameRS1,:remark2, :checkerName, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.OneRsRemarkFinal=b.Remark2, a.oneRs_flag='Y', a.One_Remark=b.RemarkOners, a.one_rsName=b.RS1_Name from tbl_surrender a, tbl_SurrenderOneRsInput b \r\n"
						+ "where a.policyno=b.CHDRNUM and a.BANK_ACCOUNT_NO=b.BANKACCKEY and a.Current_Status not in ('Belong to CAMS','Belong to DATAMATICS')");

		jdbctemplate.update(
				"update a set  a.Mapp_Flag='DiscrepancyY' , a.Current_Status='OneRs Dicrepancy', a.Remark='OneRs Dicrepancy' \r\n"
						+ "from tbl_surrender a, tbl_SurrenderOneRsInput b\r\n"
						+ "where a.policyno=b.CHDRNUM and a.BANK_ACCOUNT_NO=b.BANKACCKEY and a.Current_Status not in ('Belong to CAMS','Belong to DATAMATICS')\r\n"
						+ "and a.OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU') and  \r\n"
						+ "a.OneRsRemarkFinal is not null and a.Current_Status in ('Payment Creation pending', 'Waiting for Rs.1 Authentication', 'Fresh Allocate')");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Payment_Y' , a.Current_Status='Payment Creation pending', a.Remark='Payment Creation pending'  \r\n"
						+ "from tbl_surrender a, tbl_SurrenderOneRsInput b\r\n"
						+ "where a.policyno=b.CHDRNUM and a.BANK_ACCOUNT_NO=b.BANKACCKEY and a.Current_Status not in ('Belong to CAMS','Belong to DATAMATICS') and \r\n"
						+ "OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU') \r\n"
						+ "and Current_Status in ('Payment Creation pending', 'Waiting for Rs.1 Authentication', 'Fresh Allocate')");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Hold_Y' , a.Current_Status='Policy on Hold', a.Remark='Policy on Hold'  \r\n"
						+ "from tbl_surrender a, tbl_SurrenderOneRsInput b\r\n"
						+ "where a.policyno=b.CHDRNUM and a.BANK_ACCOUNT_NO=b.BANKACCKEY and a.Current_Status not in ('Belong to CAMS','Belong to DATAMATICS') and \r\n"
						+ "OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU') \r\n"
						+ "and Current_Status in ('Payment Creation pending', 'Waiting for Rs.1 Authentication', 'Fresh Allocate') and a.holdflag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		return rowAff.toString();

	}

	@Override
	public void insertSurrenderOneRs(String payDate, String authDate, String clntnum, String reqnno, String cheqno,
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

	@Override
	public String insertpayoutcontractCL(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		// System.out.println("Call closed" + username);

		jdbctemplate.update("Truncate table [assignment_CallClosed_Surrender]");

		String sql = "INSERT INTO [assignment_CallClosed_Surrender] ( callid, calltype, tracker, callstatus, closedby,  closeddate, recvdby,"
				+ " subtype, committat, originaltat,  closereason, location1, owner, defect_reason,  callcategory, custid, "
				+ "custtype, applicationno, policyno, hni, status, prucustid, agenttype, clienttype, docpin, callsourceref,"
				+ " closuretype, areacode, tatdate, strfield2, closedtime, allotedid, recvdtime, reopenedby, reopeneddatetime, "
				+ "reopenedclosedby, reopenedcloseddatetime, sentdt, recddt)"
				+ "VALUES ( :callid, :calltype, :tracker, :callstatus, :closedby, :closeddate,"
				+ ":recvdby, :subtype, :committat, :originaltat, :closereason, :location1, :owner, :defectreason,"
				+ ":callcategory, :custid, :custtype, :applicationno, :policyno, :hni, :status, :prucustid,:agenttype, "
				+ ":clienttype, :docpin, :callsourceref, :closuretype, :areacode, :tatdate, :strfield2,:closedtime, "
				+ ":allotedid, :recvdtime, :reopenedby, :reopeneddatetime, :reopenedclosedby, :reopenedcloseddatetime, "
				+ ":sentdt,:recddt)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update("update assignment_CallClosed_Surrender set upldUser = ? where upldUser is null", username);

		jdbctemplate.update(
				"update assignment_CallClosed_Surrender  set UpldDate = CONVERT(nvarchar(10),GETDATE(),120) where [UpldDate] is null");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Call Closed', a.Current_Status='Call Closed', a.owner='Closed', a.Remark='Call Closed', callclosed_flag='Y' from tbl_surrender a, [assignment_CallClosed_Surrender] b where a.callid=b.callid and a.Current_Status not in ('Belong to CAMS','Belong to DATAMATICS')");

		jdbctemplate.update(
				"update a set a.call_CloseDate=CONVERT(nvarchar(10),GETDATE(),120) from tbl_surrender a, [assignment_CallClosed_Surrender] b where a.callid=b.callid and a.Current_Status not in ('Belong to CAMS','Belong to DATAMATICS') and call_CloseDate is null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

//		String sql = "INSERT INTO assignment_CallClosed (callid, calltype, tracker, callstatus, closedby, closeddate, recvdby, subtype, "
//				+ "committat, originaltat, closereason, location1, owner, defectreason, callcategory, custid, custtype, applicationno, "
//				+ "policyno, hni, status, prucustid, agenttype, clienttype, docpin, callsourceref, closuretype, areacode, tatdate, "
//				+ "strfield2, closedtime, allotedid, recvdtime, reopenedby, reopeneddatetime, reopenedclosedby, reopenedcloseddatetime,"
//				+ " sentdt, recddt) " +
//	             "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		return rowAff.toString();

	}

	@Override
	public void insertpayoutcontractCL(String callid, String calltype, String tracker, String callstatus,
			String closedby, BigInteger closeddate, String recvdby, String subtype, BigInteger committat,
			BigInteger originaltat, String closereason, String location1, String owner, String defectreason,
			String callcategory, String custid, String custtype, String applicationno, String policyno, String hni,
			String status, String prucustid, String agenttype, String clienttype, String docpin, String callsourceref,
			String closuretype, String areacode, String tatdate, String strfield2, String closedtime, String allotedid,
			String recvdtime, String reopenedby, String reopeneddatetime, String reopenedclosedby,
			String reopenedcloseddatetime, String sentdt, String recddt, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("tracker", tracker);
		param.addValue("callstatus", callstatus);
		param.addValue("closedby", closedby);
		param.addValue("closeddate", closeddate);
		param.addValue("recvdby", recvdby);
		param.addValue("subtype", subtype);
		param.addValue("committat", committat);
		param.addValue("originaltat", originaltat);
		param.addValue("closereason", closereason);
		param.addValue("location1", location1);
		param.addValue("owner", owner);
		param.addValue("defectreason", defectreason);
		param.addValue("callcategory", callcategory);
		param.addValue("custid", custid);
		param.addValue("custtype", custtype);
		param.addValue("applicationno", applicationno);
		param.addValue("policyno", policyno);
		param.addValue("hni", hni);
		param.addValue("status", status);
		param.addValue("prucustid", prucustid);
		param.addValue("agenttype", agenttype);
		param.addValue("clienttype", clienttype);
		param.addValue("docpin", docpin);
		param.addValue("callsourceref", callsourceref);
		param.addValue("closuretype", closuretype);
		param.addValue("areacode", areacode);
		param.addValue("tatdate", tatdate);
		param.addValue("strfield2", strfield2);
		param.addValue("closedtime", closedtime);
		param.addValue("allotedid", allotedid);
		param.addValue("recvdtime", recvdtime);
		param.addValue("reopenedby", reopenedby);
		param.addValue("reopeneddatetime", reopeneddatetime);
		param.addValue("reopenedclosedby", reopenedclosedby);
		param.addValue("reopenedcloseddatetime", reopenedcloseddatetime);
		param.addValue("sentdt", sentdt);
		param.addValue("recddt", recddt);
		paramList.add(param);
	}

	@Override
	public void insertRepatStatusss(String policyNo, String remark, String reason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		paramList.add(param);
	}

	@Override
	public String insertRepatStatusss(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[SurrenderRepatStatus]");

		String sql = "insert into [payout].[dbo].[SurrenderRepatStatus]([PolicyNo],[Remark],[Reason],[upl_date],[upl_name]) values (:policyNo,:remark,:reason,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.RepatStatus=b.Remark from tbl_surrender a, SurrenderRepatStatus b where a.policyno=b.PolicyNo");

		return rowAff.toString();
	}

	@Override
	public void insert_payoutContractLevel(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assigneId", assigneId);
		param.addValue("assigneName", assigneName);
		param.addValue("clientNumber", clientNumber);
		param.addValue("policyStatus", policyStatus);
		param.addValue("suspensAmt", suspensAmt);
		param.addValue("custFullName", custFullName);
		param.addValue("custIndicator", custIndicator);
		param.addValue("dateOfDeath", dateOfDeath);
		paramList.add(param);
	}

	@Override
	public String insert_payoutContractLevel(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO_Surrender]");

		String sql = "insert into [payout].[dbo].[payout contract level BO_Surrender](contractno,assigneeid,assigneename,clientnumber,policystatus,suspenseamount,custfullname,custindicator,dateofdeath,upl_date,upl_name) values "
				+ "(:contractno,:assigneId,:assigneName,:clientNumber,:policyStatus,:suspensAmt,:custFullName,:custIndicator,:dateOfDeath,'"
				+ today + "',('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insert_payoutCollectLevel(String contractno, String receiptNumber, String custFullName, String payType,
			String receiptDate, Double origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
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
	public String insert_payoutCollectLevel(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[payout collection level BO_Surrender]");

		String sql = "INSERT INTO [dbo].[payout collection level BO_Surrender]([ContractNo] ,[ReceiptNumber] ,[CustFullName] ,[PayType] ,[ReceiptDate] ,[OrigAmount] ,[ChequeNumber] ,[ChequeDate] ,[ChequeType]  ,[BankCode]  ,[MoneyRealizationDate] ,[ReverseRept], upl_date, upl_user) values "
				+ "(:contractno,:receiptNumber,:custFullName,:payType,:receiptDate,:origAmount,:chequeNumber,:chequeDate,:chequeType, :bankCode, :moneyRealizationDate, :reverseRept, '"
				+ today + "',('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertReservedpool(String callID, String policyNo, String Reservedpool,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("policyNo", policyNo);
		param.addValue("Reservedpool", Reservedpool);
		paramList.add(param);
	}

	@Override
	public String insertReservedpool(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].tbl_ReservedPool_Surrender");

		String sql = "insert into tbl_ReservedPool_Surrender (Policy_no, callID, currentStatus ) values (:policyNo, :callID,:Reservedpool)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update tbl_ReservedPool_Surrender  set [upldate] = CONVERT(nvarchar(10),GETDATE(),120) where [upldate] is null");

		jdbctemplate.update("update  tbl_ReservedPool_Surrender set upldUser = ? where upldUser is null", username);

		jdbctemplate.update(
				"update a set a.Mapp_Flag='de_flag_Y', a.Current_Status='DE POOL', a.BANK_ACCOUNT_NO=null from tbl_surrender a, tbl_ReservedPool_Surrender b where a.policyno=b.Policy_no and a.callid=b.callID");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

//		String sql = "insert into [payout].[dbo].[payout contract level BO](contractno,assigneeid,assigneename,clientnumber,policystatus,suspenseamount,custfullname,custindicator,dateofdeath,upl_date,upl_name) values "
//				+ "(:contractno,:assigneId,:assigneName,:clientNumber,:policyStatus,:suspensAmt,:custFullName,:custIndicator,:dateOfDeath,'"
//				+ today + "',('" + username + "'))";
		return rowAff.toString();
	}

	@Override
	public void insertclientID(String date, String callid, String recvddatedateformat, String calltype, String subtype,
			String callcategory, String policyno, String owner, String callsource, String location1, String state,
			String calldesc, String custId, String applicationno, String callstatus, String tatdate,
			String expectedclosuredatetime, String todaysdate, String committat, String days, String ageing,
			String escage, String tatstatus, String recvdby, String callsourceref, String prodcode, String nri,
			String recvdtime, String callalerts, String modeofdispatch, String expresspayout, String agentid,
			String advisorname, String affinityNonaffinity, String a, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("callid", callid);
		param.addValue("recvddatedateformat", recvddatedateformat);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("callcategory", callcategory);
		param.addValue("policyno", policyno);
		param.addValue("owner", owner);
		param.addValue("callsource", callsource);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("calldesc", calldesc);
		param.addValue("custId", custId);
		param.addValue("applicationno", applicationno);
		param.addValue("callstatus", callstatus);
		param.addValue("tatdate", tatdate);
		param.addValue("expectedclosuredatetime", expectedclosuredatetime);
		param.addValue("todaysdate", todaysdate);
		param.addValue("committat", committat);
		param.addValue("days", days);
		param.addValue("ageing", ageing);
		param.addValue("escage", escage);
		param.addValue("tatstatus", tatstatus);
		param.addValue("recvdby", recvdby);
		param.addValue("callsourceref", callsourceref);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("recvdtime", recvdtime);
		param.addValue("callalerts", callalerts);
		param.addValue("modeofdispatch", modeofdispatch);
		param.addValue("expresspayout", expresspayout);
		param.addValue("agentid", agentid);
		param.addValue("advisorname", advisorname);
		param.addValue("affinityNonaffinity", affinityNonaffinity);
		param.addValue("a", a);
		paramList.add(param);
	}

	@Override
	public String insertclientID(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO ClientLevelChangesSurrender ( Date, Callid, RecvdDateDateFormat, Calltype, Subtype, Callcategory, Policyno, Owner, Callsource, Location1, State, Calldesc, Custid, Applicationno, Callstatus, Tatdate, Expectedclosuredatetime, TodaysDate, Committat, Days, Ageing,  EscAge, TATStatus, Recvdby, Callsourceref, Prodcode, Nri, Recvdtime, Callalerts, Modeofdispatch, ExpressPayout, Agentid, Advisorname, AffinityNonAffinity, A)"
				+ " values (:date, :callid, :recvddatedateformat, :calltype, :subtype,:callcategory, :policyno, :owner, :callsource, :location1, :state, :calldesc, :custId, :applicationno, :callstatus, :tatdate, :expectedclosuredatetime, :todaysdate, :committat, :days, :ageing, :escage, :tatstatus, :recvdby, :callsourceref, :prodcode, :nri, :recvdtime, :callalerts, :modeofdispatch, :expresspayout, :agentid, :advisorname, :affinityNonaffinity, :a)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update ClientLevelChangesSurrender  set [upldate] = CONVERT(nvarchar(10),GETDATE(),120) where [upldate] is null");

		jdbctemplate.update("update  ClientLevelChangesSurrender set upldUser = ? where upldUser is null", username);

		return rowAff.toString();
	}

	@Override
	public void insertPRNUpload(String prnNumber, String policyNo, String amount,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prnNumber", prnNumber);
		param.addValue("policyNo", policyNo);
		param.addValue("amount", amount);
//		param.addValue("prn", prn);

		paramList.add(param);
	}

	@Override
	public String insertPRNUpload(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate
				.update("insert into [dbo].[PRN_Upload_Surrender_bckup] Select * from [dbo].[PRN_Upload_Surrender]");

		jdbctemplate.update("truncate table [payout].[dbo].[PRN_Upload_Surrender]");

		String sql = "insert into PRN_Upload_Surrender (PRNnumber, Policy_no, Amount ) values (:prnNumber, :policyNo,:amount)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update PRN_Upload_Surrender  set [uplDate] = CONVERT(nvarchar(10),GETDATE(),120) where [upldate] is null");

		jdbctemplate.update("update  PRN_Upload_Surrender set upld_User = ? where upld_User is null", username);

		jdbctemplate.update(
				"update a set a.Payment_done='Y', a.Mapp_Flag='PaymentDone', a.Current_Status='Payment Process done-Disbursal Pending', a.Remark='Payment Process done-Disbursal Pending', a.PRN_NUMBER=b.PRNnumber, PRN_uplDate = CONVERT(varchar, GETDATE(), 127) from tbl_surrender a, PRN_Upload_Surrender b where a.policyno=b.Policy_no");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");
		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		return rowAff.toString();
	}

	@Override
	public boolean uplclientfile(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[ClientLevelChangesFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	public boolean uplDisbusalSP(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[SP_SurrenderDisbursaSpool](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	public boolean uplholdSU(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplHoldFileSurrender](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	public boolean uplIBankSU(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplIBankCNCFileSurrender](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	public boolean uplAssigntomeSU(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplAssignToMeurrender](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	@Override
	public void insertassigntofinops(String callid, String custtype, String recvddate, String recvdtime, String recvdby,
			String dateassign, String timeassign, String groupname, String assignee, String subgroup, String assignedby,
			String callcategory, String mastercalltype, String calltype, String subtype, String owner, Double committat,
			String escdate, String tracker, String callsourceref, String state, Double aging, String aginghhmm,
			String hni, String prodcode, String nri, String applicationno, String policyno, String notesbyassignor,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("custtype", custtype);
		param.addValue("recvddate", recvddate);
		param.addValue("recvdtime", recvdtime);
		param.addValue("recvdby", recvdby);
		param.addValue("dateassign", dateassign);
		param.addValue("timeassign", timeassign);
		param.addValue("groupname", groupname);
		param.addValue("assignee", assignee);
		param.addValue("subgroup", subgroup);
		param.addValue("assignedby", assignedby);
		param.addValue("callcategory", callcategory);
		param.addValue("mastercalltype", mastercalltype);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("owner", owner);
		param.addValue("committat", committat);
		param.addValue("escdate", escdate);
		param.addValue("tracker", tracker);
		param.addValue("callsourceref", callsourceref);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("aginghhmm", aginghhmm);
		param.addValue("hni", hni);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("applicationno", applicationno);
		param.addValue("policyno", policyno);
		param.addValue("notesbyassignor", notesbyassignor);
		paramList.add(param);
	}

	@Override
	public String insertassigntofinops(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[assignebyfinops_surrender]");
		String sql = "insert into [payout].[dbo].[assignebyfinops_surrender] ([callid],[custtype],[recvddate],[recvdtime],[recvdby],[dateassign],[timeassign],[groupname],[assignee],[subgroup],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[notes by assignor],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:recvdby,:dateassign,:timeassign,:groupname,:assignee,:subgroup,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,:notesbyassignor,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  \r\n"
						+ "a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b\r\n"
						+ "where  a.callid=b.callid and Mapp_Flag is not null and \r\n"
						+ "Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS','Belong to DATAMATICS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending', 'Call Closed')\r\n"
						+ "");

		jdbctemplate.update(
				"update a set a.assignMentDate =b.dateassign from  tbl_surrender a, [assignebyfinops_surrender] b \r\n"
						+ "where  a.callid=b.callid and Mapp_Flag is not null and a.assignMentDate is null and \r\n"
						+ "Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', 'Belong to DATAMATICS', '100% Tof Done', \r\n"
						+ "'Transaction not triggered', 'Allocation pending', 'Call Closed')");

		jdbctemplate.update(
				"update a set a.Remark='Assigned to Branch' , a.Current_Status='Assigned to Branch' from tbl_surrender a, assignebyfinops_surrender b where a.callid=b.callid and b.subgroup='Branch' and a.assignmetRemark is not null and a.Mapp_Flag='DiscrepancyY'");

		jdbctemplate.update(
				"update a set a.Remark='Assigned to CSU' , a.Current_Status='Assigned to CSU' from tbl_surrender a, assignebyfinops_surrender b where a.callid=b.callid and b.subgroup in ('IT', 'CSU-Corres','CSU') and a.assignmetRemark is not null and a.Mapp_Flag='DiscrepancyY'");

		jdbctemplate.update(
				"update a set a.Remark='Assigned to SPC' , a.Current_Status='Assigned to SPC' from tbl_surrender a, assignebyfinops_surrender b where a.callid=b.callid and b.subgroup in ('SPC') and a.assignmetRemark is not null and a.Mapp_Flag='DiscrepancyY'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

		return rowAff.toString();
	}

	@Override
	public void insertassigntome(String callid, String custtype, String recvddate, String recvdtime, String dateassign,
			String timeassign, String assignedby, String callcategory, String mastercalltype, String calltype,
			String subtype, String owner, Double committat, String escdate, String tracker, String callsourceref,
			String state, Double aging, String aginghhmm, String hni, String prodcode, String nri, String applicationno,
			String policyno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("custtype", custtype);
		param.addValue("recvddate", recvddate);
		param.addValue("recvdtime", recvdtime);
		param.addValue("dateassign", dateassign);
		param.addValue("timeassign", timeassign);
		param.addValue("assignedby", assignedby);
		param.addValue("callcategory", callcategory);
		param.addValue("mastercalltype", mastercalltype);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("owner", owner);
		param.addValue("committat", committat);
		param.addValue("escdate", escdate);
		param.addValue("tracker", tracker);
		param.addValue("callsourceref", callsourceref);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("aginghhmm", aginghhmm);
		param.addValue("hni", hni);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("applicationno", applicationno);
		param.addValue("policyno", policyno);
		paramList.add(param);
	}

	@Override
	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[assignebyme_Surrender]");
		String sql = "insert into [payout].[dbo].[assignebyme_Surrender] ([callid],[custtype],[recvddate],[recvdtime],[dateassign],[timeassign],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:dateassign,:timeassign,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.AssignToMeUpload=b.subtype, Mapp_Flag='AssigneeToMe', Current_Status='Assignement Resolved', Remark='Assignement Resolved'  \r\n"
						+ "	from  tbl_surrender a, [assignebyme_Surrender] b where a.policyno = b.policyno and a.callid=b.callid and \r\n"
						+ "	Current_Status in ('Discrepancy Pool', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC', 'Re-assigned by CSU without resolution')");

		jdbctemplate.update(
				"update a set a.Remark='Assignment closed by CSU without resolution', a.Current_Status ='Assignment closed by CSU without resolution' from tbl_surrender a, assignebyme_Surrender b where a.callid =b.callid and b.Notes_By_Assignor like ('%emailoutdone%')");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		return rowAff.toString();
	}

	@Override
	public void lppsfileuplaodSU(String contractnumber, String clientnumber, String sacscode, String sacstyp,
			Double sacscurbal, Double trandate, String productcode, String productname, String jobname,
			String userprofile, String currentdata, Double day, String channeldescription, String Srcebus,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("clientnumber", clientnumber);
		param.addValue("sacscode", sacscode);
		param.addValue("sacstyp", sacstyp);
		param.addValue("sacscurbal", String.valueOf(sacscurbal).replace("-", ""));
		param.addValue("trandate", trandate);
		param.addValue("productcode", productcode);
		param.addValue("productname", productname);
		param.addValue("jobname", jobname);
		param.addValue("userprofile", userprofile);
		param.addValue("currentdata", currentdata);
		param.addValue("day", day);
		param.addValue("channeldescription", channeldescription);
		param.addValue("Srcebus", Srcebus);

		paramList.add(param);
	}

	@Override
	public String lppsfileuplaodSU(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[lpps_queryfile_SU_New]");

//		String sql = "insert into [payout].[dbo].[lpps_queryfile_SU] ([rldgcoy],[sacscode],[rldgpfx],[rldgacct],[origcurr],[sacstyp],[sacscurbal],[user_profile],[job_name],[datime],[statcode],[upl_date],[upl_name]) "
//				+ "values(:rldgcoy,:sacscode,:rldgpfx,:rldgacct,:origcurr,:sacstyp,:sacscurbal,:userprofile,:jobname,:datime,:statcode,(SELECT CAST( GETDATE() AS Date )),('"
//				+ username + "'))";

		String sql = "INSERT INTO [payout].[dbo].[lpps_queryfile_SU_New] (ContractNumber,  ClientNumber,  Sacscode,  Sacstyp,  Sacscurbal,  TranDate,  ProductCode,   ProductName,  "
				+ " JobName,   UserProfile,   [CurrentData],   Day,   ChannelDescription,Srcebus,[upl_date],[upl_name])"
				+ "values(:contractnumber,:clientnumber,:sacscode,:sacstyp,:sacscurbal,:trandate,:productcode,:productname,"
				+ ":jobname,:userprofile,:currentdata,:day,:channeldescription, :Srcebus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update("update tbl_surrender set lpps_amount =null");

		jdbctemplate.update(
				"update a set a.lpps_amount=b.sacscurbal from  tbl_surrender a, lpps_queryfile_SU_New b where a.policyno = b.ContractNumber");

		jdbctemplate.update(
				"update tbl_surrender set PAYOUTAMOUNT = lpps_amount where PAYOUTAMOUNT is null or PAYOUTAMOUNT ='' or PAYOUTAMOUNT='0'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Transaction not Triggered' , Current_Status='Transaction not Triggered', Mapp_Flag='Transaction not Triggered' where lpps_amount is null and Remark in ('Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending', Remark='Allocation Pending'  where Current_Status ='Transaction not triggered' and lpps_amount is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='de_flag_Y', Remark='Fresh Allocate', de_flag='Y'  where Current_Status ='Allocation Pending' and lpps_amount is not null and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Done - Transaction Not Triggered' , Mapp_Flag='Transaction Not Triggered', Remark='Allocation Done - Transaction Not Triggered'  where Current_Status ='Fresh Allocate' and lpps_amount is null and Vendor is not null  and (TOF_Cases !='Transfer of Funds' or TOF_Cases is null)");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='de_flag_Y', Remark='Fresh Allocate', de_flag='Y'  where Current_Status='Allocation Done - Transaction Not Triggered' and lpps_amount is not null and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – Annuity case' , Current_Status='Follow-up with IPRU – Annuity case', Mapp_Flag='Annuitycase' where prodcode in ('U94','U97','U96') and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null) and lpps_amount is null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='de_flag_Y', Remark='Fresh Allocate', de_flag='Y' where Current_Status='100% TOF Done' and lpps_amount is not null and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending', Remark='Allocation Pending' where Current_Status ='100% TOF Done' and lpps_amount is not null and Vendor is null");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status not in ('Allocation Pending','Transaction Not Triggered') ");

		return rowAff.toString();
	}

	@Override
	public void lppsfileuplaodSU2(String rldgacct, Double sacscurbal, String userprofile, String jobname, String datime,
			String day, String policyStatus, String productCode, String channel,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("rldgacct", rldgacct);
		param.addValue("sacscurbal", String.valueOf(sacscurbal).replace("-", ""));
		param.addValue("userprofile", userprofile);
		param.addValue("jobname", jobname);
		param.addValue("datime", datime);
		param.addValue("day", day);
		param.addValue("policyStatus", policyStatus);
		param.addValue("productCode", productCode);
		param.addValue("channel", channel);

		paramList.add(param);
	}

	@Override
	public String lppsfileuplaodSU2(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[lpps_queryfile_SU]");

		String sql = "insert into [payout].[dbo].[lpps_queryfile_SU] (rldgacct],[sacscurbal],[user_profile],[job_name],[datime],[Day],[policyStatus],[productcode],[Channel], [upl_date],[upl_name]) "
				+ "values(:rldgacct,:sacscurbal,:userprofile,:jobname,:datime,:day,:policyStatus,:productCode,:channel,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update("update tbl_surrender set lpps_amount =null");

		jdbctemplate.update(
				"update a set a.lpps_amount=b.sacscurbal from  tbl_surrender a, lpps_queryfile_SU b where a.policyno = b.rldgacct");

		jdbctemplate.update(
				"update tbl_surrender set PAYOUTAMOUNT = lpps_amount where PAYOUTAMOUNT is null or PAYOUTAMOUNT ='' or PAYOUTAMOUNT='0'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Transaction not Triggered' , Current_Status='Transaction not Triggered', Mapp_Flag='Transaction not Triggered' where lpps_amount is null and Remark in ('Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending', Remark='Allocation Pending'  where Current_Status ='Transaction not triggered' and lpps_amount is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='de_flag_Y', Remark='Fresh Allocate', de_flag='Y'  where Current_Status ='Allocation Pending' and lpps_amount is not null and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Done - Transaction Not Triggered' , Mapp_Flag='Transaction Not Triggered', Remark='Allocation Done - Transaction Not Triggered'  where Current_Status ='Fresh Allocate' and lpps_amount is null and Vendor is not null  and (TOF_Cases !='Transfer of Funds' or TOF_Cases is null)");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='de_flag_Y', Remark='Fresh Allocate', de_flag='Y'  where Current_Status='Allocation Done - Transaction Not Triggered' and lpps_amount is not null and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – Annuity case' , Current_Status='Follow-up with IPRU – Annuity case', Mapp_Flag='Annuitycase' where prodcode in ('U94','U97','U96') and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null) and lpps_amount is null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='de_flag_Y', Remark='Fresh Allocate', de_flag='Y' where Current_Status='100% TOF Done' and lpps_amount is not null and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending', Remark='Allocation Pending' where Current_Status ='100% TOF Done' and lpps_amount is not null and Vendor is null");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status not in ('Allocation Pending','Transaction Not Triggered') ");

		return rowAff.toString();
	}

	@Override
	public void insertspparchAssignmentbo(String callid, String recddate, String assignedby, String dateassign,
			String groupname, String assignee, String assigneenotes, String resolution, String dateresolv,
			String comments, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("recddate", recddate);
		param.addValue("assignedby", assignedby);
		param.addValue("dateassign", dateassign);
		param.addValue("groupname", groupname);
		param.addValue("assignee", assignee);
		param.addValue("assigneenotes", assigneenotes);
		param.addValue("resolution", resolution);
		param.addValue("dateresolv", dateresolv);
		param.addValue("comments", comments);
		paramList.add(param);
	}

	@Override
	public String insertspparchAssignmentbo(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[SPAARCAssignmentDetailsSU]");

		String sql = "insert into SPAARCAssignmentDetailsSU (Callid, Recddate, Assignedby, Dateassign, Groupname, Assignee, Assigneenotes,Resolution, Dateresolv, Comments, upl_date, upl_name) values (:callid, :recddate, :assignedby, :dateassign, :groupname, :assignee, :assigneenotes, :resolution, :dateresolv, :comments, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update SPAARCAssignmentDetailsSU set Assigneenotes ='Re-assigned by CSU without resolution' where Assigneenotes like '% By CSU WITHOUT RESOLUTION%'");

		jdbctemplate.update(
				"UPDATE SPAARCAssignmentDetailsSU SET Comment2 = SUBSTRING(Comments, CHARINDEX('req raised on', Comments) + LEN('req raised on'), 11) WHERE Comments LIKE '%req raised on%' and Assigneenotes='Re-assigned by CSU without resolution'");

		jdbctemplate.update(
				"UPDATE SPAARCAssignmentDetailsSU SET Comment2 = SUBSTRING(Comments, CHARINDEX('Email out done on', Comments) + LEN('Email out done on'), 11) WHERE Comments LIKE '%Email out done on%'  and Assigneenotes like '%Re-assigned by CSU without resolution%'");

		jdbctemplate.update(
				"UPDATE SPAARCAssignmentDetailsSU SET flag = 'Y' FROM ( SELECT CallID, MAX(Dateassign) AS LatestDate  \r\n"
						+ "FROM SPAARCAssignmentDetailsSU GROUP BY CallID) AS LatestDates \r\n"
						+ "WHERE SPAARCAssignmentDetailsSU.CallID = LatestDates.CallID   AND SPAARCAssignmentDetailsSU.Dateassign = LatestDates.LatestDate \r\n"
						+ "and Comments like '%req raised on%' and Assigneenotes like '%Re-assigned by CSU without resolution%'");

		jdbctemplate.update(
				"UPDATE SPAARCAssignmentDetailsSU SET flag = 'Y' FROM ( SELECT CallID, MAX(Dateassign) AS LatestDate "
						+ "FROM SPAARCAssignmentDetailsSU GROUP BY CallID) AS LatestDates "
						+ "WHERE SPAARCAssignmentDetailsSU.CallID = LatestDates.CallID   AND SPAARCAssignmentDetailsSU.Dateassign = LatestDates.LatestDate "
						+ "and Comments like '%Email out done on%' and Assigneenotes like '%Re-assigned by CSU without resolution%'");

		jdbctemplate.update(
				"update a set a.emailOutDate=b.Comment2, a.Current_Status='Re-assigned by CSU without resolution',\r\n"
						+ "	a.Remark='Re-assigned by CSU without resolution', a.Mapp_Flag='AssigneeToMe' from SPAARCAssignmentDetailsSU b, \r\n"
						+ "	tbl_surrender a where a.Callid=b.callid and b.Comment2 is not null and b.flag='Y' and \r\n"
						+ "	a.Current_Status not in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Policy on Hold')");

		return rowAff.toString();
	}

	@Override
	public void insertTOFprn(String policyno, String callid, String prnno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("prnno", prnno);
		paramList.add(param);
	}

	@Override
	public String insertTOFprn(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[TOF_PRN_SURRENDER]");

		String sql = "insert into TOF_PRN_SURRENDER (PolicyNo, CallID, PRNNo, upl_date, upl_name) values (:policyno, :callid, :prnno, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.tofPRN=b.PRNNo from TOF_PRN_SURRENDER b, tbl_surrender a where a.policyno=b.PolicyNo");

		jdbctemplate.update(
				"update a set a.Current_Status='100% Tof Done', a.Remark='100% Tof Done', Mapp_Flag='100% Tof Done' from tbl_surrender a where a.PRN_NUMBER =a.tofPRN and a.lpps_amount is null and a.PRN_NUMBER not in ('-')  and a.tofPRN not in ('-')");

		jdbctemplate.update(
				"update a set a.Current_Status='100% Tof Done', a.Remark='100% Tof Done', Mapp_Flag='100% Tof Done' from tbl_surrender a where a.tofPRN is not null  and a.lpps_amount is null and a.tofPRN not in ('-')");

//		jdbctemplate.update(
//				"update a set a.Current_Status='100% Tof Done' from tbl_surrender a where a.PRN_NUMBER =a.tofPRN and a.OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh') and a.oneRs_flag='Y'  and a.lpps_amount is null");

		return rowAff.toString();
	}

	@Override
	public void insertFollowup(String policyno, String callid, String remark, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("remark", remark);
		paramList.add(param);
	}

	@Override
	public String insertFollowup(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[FolloupwithSurrender]");

		String sql = "insert into FolloupwithSurrender (callid, policyno, remark, upl_date, upl_name)"
				+ " values (:callid, :policyno, :remark, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.Current_Status=b.remark from FolloupwithSurrender b, tbl_surrender a where a.policyno=b.policyno and a.callid=b.callid");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

//		jdbctemplate.update("");

		return rowAff.toString();
	}

	@Override
	public void insertApprovalName(String policyno, String callid, String remark,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("remark", remark);
		paramList.add(param);
	}

	@Override
	public String insertApprovalName(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[NameMistchAppSurrender]");

		String sql = "insert into NameMistchAppSurrender (callid, policyno, remark, upl_date, upl_name)"
				+ " values (:callid, :policyno, :remark, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.OneRsRemarkFinal=b.remark from NameMistchAppSurrender b, tbl_surrender a where a.policyno=b.policyno");

		jdbctemplate.update(
				"update a set a.Current_Status='Policy on Hold', a.Mapp_Flag='Hold_Y', a.Remark='Policy on Hold' \r\n"
						+ "from NameMistchAppSurrender b, tbl_surrender a \r\n"
						+ "where a.policyno=b.policyno and holdflag ='Y' and a.OneRsRemarkFinal like '%OK BY IPRU%'");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending', a.Remark='Payment Creation pending' , a.Mapp_Flag='Payment_Y' \r\n"
						+ "from NameMistchAppSurrender b, tbl_surrender a \r\n"
						+ "where a.policyno=b.policyno and holdflag is null and a.OneRsRemarkFinal like '%OK BY IPRU%'");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending', a.Remark='Payment Creation pending' , a.Mapp_Flag='Payment_Y' \r\n"
						+ "from NameMistchAppSurrender b, tbl_surrender a \r\n"
						+ "where a.policyno=b.policyno and holdflag ='Y' and a.OneRsRemarkFinal like '%OK BY IPRU%' and holdsubtype='Retention Hold' \r\n"
						+ "and days not in ('0','1')");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='DiscrepancyY' , a.Current_Status='Discrepancy Pool', a.Remark='Discrepancy Pool' \r\n"
						+ "from NameMistchAppSurrender b, tbl_surrender a \r\n"
						+ "where a.policyno=b.policyno and a.OneRsRemarkFinal like '%DECLINE BY IPRU%'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		return rowAff.toString();
	}

	@Override
	public void insertmwpaqueryOne(String col1, List<MapSqlParameterSource> paramList1) {
		// TODO Auto-generated method stub

	}

	@Override
	public String insertmwpaqueryOne(List<MapSqlParameterSource> paramList1, HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void insertmwpaReport5query(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertmwpaReport5query(List<MapSqlParameterSource> paramList3, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MWPAReport5_Surrnder]");

		String sql = "insert into [payout].[dbo].[tbl_MWPAReport5_Surrnder]([Chdrnum],[Role],[Clntnum],[upl_date],[upl_name]) "
				+ "values (:chdrnum,:role,:clntnum,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql,
				paramList3.toArray(new SqlParameterSource[paramList3.size()]));

		jdbctemplate.update(
				"update a set a.mwpa_client_ID=b.Clntnum from tbl_surrender a,  [dbo].[tbl_MWPAReport5_Surrnder] b where a.policyno=b.[Chdrnum] and a.mwpA_flag='Y'");

		return rowAff.toString();
	}

	@Override
	public void insertmwpaReport6query(String clientNumber, String custFullName,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientNumber", clientNumber);
		param.addValue("custFullName", custFullName);
		paramList4.add(param);
	}

	@Override
	public String insertmwpaReport6query(List<MapSqlParameterSource> paramList4, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MWPAReport6_Surrender]");

		String sql = "insert into [payout].[dbo].[tbl_MWPAReport6_Surrender]([ClientNumber],[CustFullName],[upl_date],[upl_name]) "
				+ "values (:clientNumber,:custFullName,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql,
				paramList4.toArray(new SqlParameterSource[paramList4.size()]));

		jdbctemplate.update(
				"update a set a.mwpa_Name=b.CustFullName from tbl_surrender a,  [dbo].[tbl_MWPAReport6_Surrender] b where a.mwpa_client_ID=b.ClientNumber and a.mwpA_flag='Y'");

		return rowAff.toString();
	}

	@Override
	public void insertmwpaquery(String contract, String productCode, String statCode, String custIndicator,
			BigInteger deathDate, String srcebus, List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contract", contract);
		param.addValue("productCode", productCode);
		param.addValue("statCode", statCode);
		param.addValue("custIndicator", custIndicator);
		param.addValue("deathDate", deathDate);
		param.addValue("srcebus", srcebus);
		paramList2.add(param);
	}

	@Override
	public String insertmwpaquery(List<MapSqlParameterSource> paramList2, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MwpaQuery2_Surrender]");

		String sql = " insert into [payout].[dbo].[tbl_MwpaQuery2_Surrender]([Contract],[ProductCode],[Statcode],[CustIndicator],[DeathDate],[Srcebus],[upl_date],[upl_name]) values (:contract,:productCode,:statCode,:custIndicator,:deathDate,:srcebus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql,
				paramList2.toArray(new SqlParameterSource[paramList2.size()]));

//		jdbctemplate.update(
//				"update a set a.mwpa='MWPA', a.mwpA_flag='Y' from tbl_surrender a,  [dbo].[tbl_MwpaQuery2_Surrender] b where a.policyno=b.[Contract] and b.[Srcebus]='MW' and a.Current_Status not in ('Payment Process done-Disbursal Pending','100% TOF Done','Payment Disbursed','Payment Process Done - Policy on Hold','Belong to CAMS')");

		jdbctemplate.update(
				"update a set a.mwpa='MWPA', a.mwpA_flag='Y' from tbl_surrender a,  [dbo].[tbl_MwpaQuery2_Surrender] b where a.policyno=b.[Contract] and b.[Srcebus]='MW' ");

		return rowAff.toString();
	}

	@Override
	public void insertAssignmentbyTeam(String callid, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignor, String decision, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("assigneeGroup", assigneeGroup);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		param.addValue("notesByAssignor", notesByAssignor);
		param.addValue("decision", decision);
		paramList.add(param);
	}

	@Override
	public String insertAssignmentbyTeam(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[AssignmentDoneByTeamSU]");

		String sql = "insert into [payout].[dbo].[AssignmentDoneByTeamSU](CallID,AssigneeGroup,SubGroup,Assignee,NotesByAssignor,Decision,[upldate],[upluser]) "
				+ "values (:callid,:assigneeGroup,:subGroup,:assignee,:notesByAssignor,:decision,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update AssignmentDoneByTeamSU set Current_status ='Assigned to CSU' where SubGroup in ('CSU-Corres','IT','CSU')");

		jdbctemplate.update(
				"update AssignmentDoneByTeamSU set Current_status ='Assigned to Branch' where SubGroup='Branch'");

		jdbctemplate.update("update AssignmentDoneByTeamSU set Current_status ='Assigned to SPC' where SubGroup='SPC'");

		jdbctemplate.update(
				"update a set a.Current_Status=b.Current_status, a.Mapp_Flag='DiscrepancyY' from tbl_surrender a, AssignmentDoneByTeamSU b where a.callid=b.CallID");

		return rowAff.toString();
	}

	@Override
	public void SuReistMIS(Date RecvdDate, String Subtype, String Callid, String Policyno, String Remark,
			String SubRemark, String Owner, String callsource, String location1, String calldesc,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("RecvdDate", RecvdDate);
		param.addValue("Subtype", Subtype);
		param.addValue("Callid", Callid);
		param.addValue("Policyno", Policyno);
		param.addValue("Remark", Remark);
		param.addValue("SubRemark", SubRemark);
		param.addValue("Owner", Owner);
		param.addValue("callsource", callsource);
		param.addValue("location1", callsource);
		param.addValue("calldesc", calldesc);
		paramList.add(param);
	}

	@Override
	public String SuReistMIS(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].SurrenderReinstatementMIS_SU");

		String sql = "insert into [payout].[dbo].SurrenderReinstatementMIS_SU (RecvdDate,Subtype,Callid,Policyno,Remark,SubRemark,Owner,Callsource,Location1,Calldesc,upl_date, upl_user) "
				+ "values (:RecvdDate,:Subtype,:Callid,:Policyno,:Remark,:SubRemark,:Owner ,:callsource ,:callsource, :calldesc ,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.Current_Status='Surrender Reinstatement Triggered', a.Remark='Surrender Reinstatement Triggered',a.Mapp_Flag='Call Closed',  Call_closed_reason='Surrender Reinstatement Triggered'  from [dbo].[SurrenderReinstatementMIS_SU] b, [dbo].[tbl_surrender] a where a.policyno=b.Policyno and b.Remark='Call Closed' and b.SubRemark='Surrender Reinstatement Triggered'");

		return rowAff.toString();
	}

	@Override
	public void SuReistApproval(String recvdDate, String srCallID, String callid, String policyno, String callSource,
			String remark, String subRemark, int days, Date assignedtoCSUdATE, String emailOutDone,
			Date sentforReinstate, String requirementReasons, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("recvdDate", recvdDate);
		param.addValue("srCallID", srCallID);
		param.addValue("callid", callid);
		param.addValue("policyno", policyno);
		param.addValue("callSource", callSource);
		param.addValue("remark", remark);
		param.addValue("subRemark", subRemark);
		param.addValue("days", days);
		param.addValue("assignedtoCSUdATE", assignedtoCSUdATE);
		param.addValue("emailOutDone", emailOutDone);
		param.addValue("sentforReinstate", sentforReinstate);
		param.addValue("requirementReasons", requirementReasons);
		paramList.add(param);
	}

	@Override
	public String SuReistApproval(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].SurrenderReinstaApproval_SU");

		String sql = "insert into [payout].[dbo].SurrenderReinstaApproval_SU (RecvdDate,srCallID,Callid,Policyno,callSource,Remark, SubRemark,days,assignedtoCSUdATE,emailOutDone,SentforReinstate,requirementReasons,upl_date, upl_user) "
				+ "values (:recvdDate,:srCallID,:callid,:policyno,:callSource,:remark,:subRemark ,:days ,:assignedtoCSUdATE, :emailOutDone, :sentforReinstate, :requirementReasons ,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update a set a.Current_Status='Call Closed', a.Remark='Call Closed', a.Mapp_Flag='Call Closed', Call_closed_reason='Surrender Reinstatement Triggered' from [dbo].[tbl_surrender] a, [dbo].[SurrenderReinstaApproval_SU] b where a.policyno=b.Policyno and b.Remark='Call Closed' and b.SubRemark='Surrender Reinstatement Triggered'");

		return rowAff.toString();
	}

	@Override
	public void insertSpecialRet(String contractno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		paramList.add(param);
	}

	@Override
	public String insertSpecialRet(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].SpecialRetentionRelSurrender");

		String sql = "insert into [payout].[dbo].SpecialRetentionRelSurrender (PolicyNo,UploadDate, UploadUser) "
				+ "values (:contractno,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				" update a set a.holdsubtype=null, holdDate = null   from tbl_surrender a, SpecialRetentionRelSurrender b  where a.policyno = b.PolicyNo and a.holdReason = 'Retention Hold'");

		return rowAff.toString();
	}

}
