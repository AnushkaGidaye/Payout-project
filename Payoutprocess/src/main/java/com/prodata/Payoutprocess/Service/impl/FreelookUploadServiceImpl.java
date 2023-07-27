package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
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

	@Override
	public String insertcordysreport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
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
	public String insertthirdpartypayment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertthirdpartypayment(sql, paramList);
	}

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
	// ================================================================================================================================================================================================

	@Override
	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertpayoutcontract(sql, paramList);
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
	// ================================================================================================================================================================================================

	@Override
	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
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

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertSumAssured(sql, paramList);
		}

	@Override
	public void insertSumAssured(String contractNumber, String totalSumInsured, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("totalSumInsured", totalSumInsured);
		param.addValue("totalSumInsured", totalSumInsured);
 		paramList.add(param);

	}
//------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public String insertMedicalTrigger(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return freelookUploadRepo.insertMedicalTriggerCase(sql, paramList);
		}

	@Override
	public void insertMedicalTrigger(String contractNumber, String transactionCode, String medRecdBranch,
			String zdoctorCode, String totalSumInsured, String callID, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("contractNumber", contractNumber);
		param.addValue("transactionCode", transactionCode);
		param.addValue("medRecdBranch", medRecdBranch);
		param.addValue("zdoctorCode", zdoctorCode);
		param.addValue("totalSumInsured", totalSumInsured);
		param.addValue("callID", callID);
 		paramList.add(param);

	}

	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================

}
