package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.SurrenderUploadServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Controller
@RequestMapping("/ReUploadsurrenderFile")
public class SurrenderReUploadController {

	@Autowired
	ApplicationContext context;
	@Autowired
	SurrenderRepo surrenderRepo;

	@Autowired
	SurrenderUploadServiceImpl surrenderUploadServiceImpl;

	@Autowired
	ClientLevelDataFile clientLevelDataFile;

	@Autowired
	JdbcTemplate jdbctemplate;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "Surrender";
	}

	@PostMapping("/uploadFile")
	public String freelookrefundupload(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		if ("Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CordysReportSurrenderReUpload.class);

		}

		else if ("Case Status Details".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AllocationFileReSurrender.class);

		}

		else if ("Case Status Details New".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AllocationFileReSurrenderNew.class);

		}

		else if ("Name Checking Sampling Status".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChqNameChekicngStatusControllerSurrender.class);
		}

		else if ("Assignment Call Closure".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignementCallClosureSurrender.class);
		}

		else if ("Reserved Pool".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ReservedPoolUpload.class);
		}

		else if ("Payment_Authorization_SE06".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PRNUploadController.class);

		}

		else if ("Assigned_By_Finops".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToFinopsUploadSurrender.class);

		}

		else if ("Assign to me".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToMeUploadSurrender.class);

		}

		else if ("LPPS BO admin".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(LppsfileuplSurrender.class);
		}

		else if ("LPPS Mail Nilesh".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(LppsfileuplSurrender2.class);
		}

		else if ("Repat File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RepatUploadSurrender.class);
		}

//		else if ("Disbursal Spool".equalsIgnoreCase(dropdownfiles.trim())) {
//
//			fileProcessor = context.getBean(DisbursalSpoolUplSurrender.class);
//		}

		else if ("SPAARC Assignment Details".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpaarcAssignmetDetailsSurrender.class);
		}

		else if ("Client Level Changes data".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ClientLevelDataFile.class);

		}

		else if ("TOF PRN".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(TOFPRNDataFile.class);

		}

		else if ("Name Mismatch Approval".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NameMismatchFile.class);

		}

		else if ("Follow up File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(FollupwithFileSU.class);

		}

		else if ("GL regster Query".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(MWPAQueryUploadSurrender.class);

		}

		else if ("Bulk Assignement Creation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignmentDoneSurrender.class);

		}

		else if ("Surrender Reinstatement MIS".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SurrenderReinstatementMIS_SU.class);

		}

		else if ("Surrender Reinstatement - Approval".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SurrenderReinstatementApproval.class);

		}

		else if ("CKYC NO".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CkycNoSurrender.class);
		}

		else if ("SPL_RET release".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpecialRetentionRelSurrender.class);
		}

		else {

			model.addAttribute("notvalidationMessage", "Please Check FileName Or Column..!");

			return "Surrender";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("cordysreportsucess")) {

			model.addAttribute("validationMessage", "Cordys Case Status Report Sucessfully Uploaded ...!");

		}

		else if (response.equals("cordysreportsucessprn")) {

			model.addAttribute("validationMessage", "Cordys Case Status Details Sucessfully Uploaded ...!");

		}

		else if (response.equals("cordysreportsucessprnnew")) {

			model.addAttribute("validationMessage", "Cordys Case Status Details New Sucessfully Uploaded ...!");

		}

		else if (response.equals("payoutckyctsucess")) {

			model.addAttribute("validationMessage", "CYKC Bo Sucessfully Uploaded ...!");

		}

		else if (response.equals("payoutsplsucess")) {

			model.addAttribute("validationMessage", "Special Retention Release Sucessfully Uploaded ...!");

		}

		else if (response.equals("ClientLevelDataFileSucess")) {

			model.addAttribute("validationMessage", "Client Level Data File Sucessfully Uploaded ...!");
		}

		else if (response.equals("ChqNameChekicngStatusControllerSurrenderSucess")) {

			model.addAttribute("validationMessage", "Name Checking Sampling Status Sucessfully Uploaded ...!");
		}

		else if (response.equals("payoutcontractsucessCL")) {

			model.addAttribute("validationMessage", "Assignment Call Closure File Sucessfully Uploaded ...!");
		}

		else if (response.equals("Reservedsucess")) {

			model.addAttribute("validationMessage", "Reserved Pool Sucessfully Uploaded ...!");
		}

		else if (response.equals("PRNsucess")) {

			model.addAttribute("validationMessage", "Payment_Authorization_SE06 Sucessfully Uploaded ...!");

		}

		else if (response.equals("assigntofinopssucess")) {

			model.addAttribute("validationMessage", "Assign to Finops Sucessfully Uploaded ...!");

		}

		else if (response.equals("assigntomesucess")) {

			model.addAttribute("validationMessage", "Assign To me Sucessfully Uploaded  ...!");

		}

		else if (response.equals("lpps sucess")) {

			model.addAttribute("validationMessage", "LPPS File Sucessfully Uploaded ...!");

		}

		else if (response.equals("spparcAssignementsuccess")) {

			model.addAttribute("validationMessage", "SPAARC Assignment Details File Sucessfully Uploaded ...!");

		}

		else if (response.equals("RepatSucess")) {

			model.addAttribute("validationMessage", "Repat File Sucessfully Uploaded ...!");
		}

		else if (response.equals("Disbursal sucess")) {

			model.addAttribute("validationMessage", "Repat File Sucessfully Uploaded ...!");
		}

		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "File Not Uploaded ! Please check Filename !");
		}

		else if (response.equals("TOFSuccess")) {
			model.addAttribute("validationMessage", "TOF PRN File Uploaded Sucessfully...!");
		}

		else if (response.equals("ApprovalSuccess")) {
			model.addAttribute("validationMessage", "Name Mismatch Approval File Uploaded Sucessfully...!");
		}

		else if (response.equals("mwpaquerysucess")) {
			model.addAttribute("validationMessage", "MWPA Query File Uploaded Sucessfully...!");
		}

		else if (response.equals("AssignmentSuccess")) {
			model.addAttribute("validationMessage", "Assignment File Uploaded Sucessfully...!");
		}

		else if (response.equals("SUReistSuccess")) {
			model.addAttribute("validationMessage", "Surrender Reinstatement MIS File Uploaded Sucessfully...!");
		}

		else if (response.equals("AppReisSuccess")) {
			model.addAttribute("validationMessage", "Surrender Reinstatement Approval File Uploaded Sucessfully...!");
		}

		List<String> uploadList2 = surrenderRepo.fetchFileNameRE();
		model.addAttribute("uploadList2", uploadList2);

		int decount, disccount, re1count;
		decount = surrenderRepo.getDeCount();
		disccount = surrenderRepo.getDiscCount();
		re1count = surrenderRepo.getRe1Count();

		s.setAttribute("decount", decount);
		s.setAttribute("disccount", disccount);
		s.setAttribute("re1count", re1count);

		return "Surrender";
	}

	@PostMapping("/uplClientLevel")
	public String uplClientLevel(Model m, @RequestParam("btnclientVal") String btnclientVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (btnclientVal.contains("btnclientVal")) {

			int i;
			i = clientLevelDataFile.uplclientLevel();

//			jdbctemplate.update(
//					"update [payout].[dbo].[cncfile] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
//			jdbctemplate.update("update [payout].[dbo].[cncfile] set upl_name = '" + userName + "'");

			jdbctemplate.update(
					"update ClientLevelChangesSurrender  set [upldate] = CONVERT(nvarchar(10),GETDATE(),120) where [upldate] is null");

			jdbctemplate.update("update  ClientLevelChangesSurrender set upldUser = ? where upldUser is null",
					userName);

			jdbctemplate.update("update tbl_surrender set clientChanges=null");

			jdbctemplate.update(
					"update a set a.clientChanges='YES' from tbl_surrender a, ClientLevelChangesSurrender b where a.policyno=b.Policyno");

			if (i == 1) {
				m.addAttribute("validationMessage", "Client Level Changes data uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "Client Level Changes data not uploaded sucessfully");
			}

		}

		return "Surrender";
	}

	@PostMapping("/uplSpoolDisbursal")
	public String uplSpoolDisbursal(Model m, @RequestParam("spoolbtn") String spoolbtn, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (spoolbtn.contains("spoolbtn")) {

			int i;
			i = clientLevelDataFile.uplDisbrSpool();

//			jdbctemplate.update("truncate table SurrenderDisbursalSpool");

			jdbctemplate.update(
					"update SurrenderDisbursalSpool  set upl_date = CONVERT(nvarchar(10),GETDATE(),120) where upl_date is null");

			jdbctemplate.update("update SurrenderDisbursalSpool set upl_name = ? where upl_name is null", userName);

			jdbctemplate.update(
					"update SurrenderDisbursalSpool set AUTHDATE=FORMAT(CONVERT(date,AUTHDATE, 105), 'dd-MMM-yyyy')");

			jdbctemplate.update(
					"with cte as( select * from SurrenderDisbursalSpool  t1 where t1.REQNNO = (select max(REQNNO) from SurrenderDisbursalSpool t2\r\n"
							+ "where t2.CHDRNUM = t1.CHDRNUM and t1.PYMTSURC in ('SU','PW','RP_SU','RP_PW')) )update cte set flag='Y'");

			jdbctemplate.update("update a set flag='Y' from SurrenderDisbursalSpool a, tbl_surrender b \r\n"
					+ "	where a.CHDRNUM=b.policyno and  a.PYMTSURC   in ('SU','PW','RP_SU','RP_PW') and a.DISBURSAL_FINAL_STATUS='DISBURSED' and \r\n"
					+ "	b. Current_Status not in ('Belong to DATAMATICS', 'Belong to CAMS','Transaction not triggered', 'Allocation Pending') and a.flag is null");

			jdbctemplate
					.update("update a set a.PRN_NUMBER=b.REQNNO from tbl_surrender a, SurrenderDisbursalSpool b \r\n"
							+ "where a.policyno=b.CHDRNUM and b.flag='Y' and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending')"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106)");

			jdbctemplate.update(
					"update a set a.paymentDate=b.AUTHDATE, a.Final_decision=b.DISBURSAL_FINAL_STATUS, a.paymentreason=b.PYMTSURC, a.utrn = b.PAYMENT_REF_NO  \r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b \r\n"
							+ "where a.PRN_NUMBER=b.REQNNO and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending') \r\n"
							+ "and b.flag='Y'"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106)");

			jdbctemplate.update("\r\n"
					+ "update a set Mapp_Flag='Processed', a.Current_Status='Payment Disbursed', a.Remark='Payment Disbursed', a.Call_closed_reason='Payment Disbursed'				\r\n"
					+ "from  tbl_surrender a, SurrenderDisbursalSpool b  where a.Final_decision in ('DISBURSED') and a.PRN_NUMBER=b.REQNNO \r\n"
					+ "and a.Current_Status not in ('Belong to DATAMATICS', 'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed')\r\n"
					+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) ");

			jdbctemplate.update(
					"update a set  a.Current_Status='Payment Process done-Disbursal Pending', a.Mapp_Flag='PaymentDone', a.Remark='Payment Process done-Disbursal Pending', a.Payment_done='Y' \r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b \r\n"
							+ "where a.Final_decision in ('DISBURSAL_ELIGIBLE','CONFIRMATION','AUTO_SAMPLING_FAILED', 'MANUAL_CONFIRMATION') and a.PRN_NUMBER=b.REQNNO\r\n"
							+ "and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS', 'Allocation pending', 'Transaction not triggered', 'Call Closed', 'Payment Disbursed')\r\n"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106)");

			jdbctemplate.update(
					"update a set  a.Current_Status='Payment Process done-Disbursal Pending', a.Mapp_Flag='PaymentDone',	a.Remark='Payment Process done-Disbursal Pending', a.Payment_done='Y' \r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b  where a.Final_decision in ('HOLD') and \r\n"
							+ "a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag is null \r\n"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) and a.PRN_NUMBER=b.REQNNO");

			jdbctemplate.update(
					"update a set a.Mapp_Flag='Hold_Y', a.Current_Status='Payment Process Done - Policy on Hold', a.Remark='Payment Process Done - Policy on Hold', a.Payment_done='Y' \r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b   where a.Final_decision in ('HOLD') and \r\n"
							+ "a.Current_Status not in ('Belong to DATAMATICS', 'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call closed')\r\n"
							+ "and a.holdflag='Y' and a.OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) and a.PRN_NUMBER=b.REQNNO\r\n"
							+ "");

			jdbctemplate.update(
					"update a set a.Mapp_Flag='Hold_Y', a.Current_Status='Payment Process Done - Policy on Hold', a.Remark='Payment Process Done - Policy on Hold', a.Payment_done='Y' \r\n"
							+ "							from tbl_surrender a, SurrenderDisbursalSpool b   where a.Final_decision in ('HOLD') and\r\n"
							+ "							a.Current_Status not in ('Belong to DATAMATICS', 'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call closed')\r\n"
							+ "							and a.holdflag='Y' \r\n"
							+ "							AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106)\r\n"
							+ "							and a.PRN_NUMBER=b.REQNNO");

			jdbctemplate.update(
					"update a set a.Current_Status='Payment Process done-Disbursal Pending', a.Mapp_Flag='PaymentDone', a.Remark='Payment Process done-Disbursal Pending', a.Payment_done='Y' \r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b   where a.Final_decision in ('HOLD') and \r\n"
							+ "a.Current_Status not in ('Belong to DATAMATICS', 'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call closed') \r\n"
							+ "and a.holdflag ='Y' and a.holdsubtype='Retention Hold' and days not in ('0','1')\r\n"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) and a.PRN_NUMBER=b.REQNNO");

			jdbctemplate.update(
					"update a set a.Current_Status='Reversed - Policy on hold' , a.Mapp_Flag='Reverse_Y', a.Remark='Reversed', a.reversal_flag='Y'\r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b  where a.Final_decision in ('REVERSED','REVERSAL_FAILED','REVERSAL', 'Cordys Reversed') \r\n"
							+ "and a.Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending','Payment Process Done - Policy on Hold') and a.holdflag='Y'\r\n"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) and a.PRN_NUMBER=b.REQNNO");

			jdbctemplate.update(
					"update a set a.Current_Status='Reversed' , a.Mapp_Flag='Reverse_Y'  , a.Remark='Reversed', a.reversal_flag='Y' \r\n"
							+ "from tbl_surrender a, SurrenderDisbursalSpool b  where a.Final_decision in ('REVERSED','REVERSAL_FAILED','REVERSAL', 'Cordys Reversed') \r\n"
							+ "and a.Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending','Payment Process Done - Policy on Hold') and holdflag is null\r\n"
							+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) and a.PRN_NUMBER=b.REQNNO");

			jdbctemplate.update(
					"update a set a.Reversal_reason=b.SAMPLING_REMARK from tbl_surrender a, SurrenderDisbursalSpool b \r\n"
							+ "where a.PRN_NUMBER=b.REQNNO and Current_Status='Reversed'");

			jdbctemplate.update(
					"update tbl_surrender set Remark='Assigned to CSU - Call Closure' where (utrn is not null and utrn != '0') and Vendor not in ('CAMS', 'DATAMATICS','DIGI') and lpps_amount is null");

			jdbctemplate.update(
					"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

			jdbctemplate.update(
					"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

			jdbctemplate.update(
					"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

			jdbctemplate.update(
					"update a set a.Current_Status='Reversed' , a.Mapp_Flag='Reverse_Y'  , a.Remark='Reversed' \r\n"
							+ "							from tbl_surrender a, SurrenderDisbursalSpool b  where \r\n"
							+ "							b.REVERSAL_STATUS in ('REVERSED','REVERSAL_FAILED','REVERSAL', 'Cordys Reversed', 'TOF Reversed') \r\n"
							+ "							and a.Final_decision='Hold' and a.Reversal_reason='TOF Reversed'\r\n"
							+ "							and a.Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending','Payment Process Done - Policy on Hold') and holdflag is null\r\n"
							+ "							AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.AUTHDATE, '-',''), 106) and a.PRN_NUMBER=b.REQNNO");

			jdbctemplate.update(
					"update tbl_TotElectronic set PayDate=FORMAT(CONVERT(date,PayDate, 105), 'dd-MMM-yyyy') where PaymentReason in ('PW','SU','RP_PW','RP_SU')");

			jdbctemplate.update(
					"update a set a.Current_Status='Reversed' , a.Mapp_Flag='Reverse_Y', a.Remark ='Reversed', a.reversal_flag='Y' from tbl_surrender a, tbl_TotElectronic b where  a.Disbursal_date='PRN REVERSED' and a.Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending', 'Waiting for Rs.1 Authentication') and a.PRN_NUMBER=b.PRN  AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

			jdbctemplate.update(
					"update tbl_TotElectronic set PayDate=FORMAT(CONVERT(date,PayDate, 105), 'dd-MM-yyyy') where PaymentReason in ('PW','SU','RP_PW','RP_SU')");

//			jdbctemplate.update("");

			if (i == 1) {
				m.addAttribute("validationMessage", "Disbursal Spool uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "Disbursal Spool not uploaded sucessfully");
			}

		}

		return "Surrender";
	}

	@PostMapping("/uplHdlFile")
	public String uplhldfile(Model m, @RequestParam("holdbtn") String holdbtn, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (holdbtn.contains("holdbtn")) {

			int i;
			i = clientLevelDataFile.uplhldSU();

			jdbctemplate.update(
					"update [payout].[dbo].[holdfileSurrender] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");

			jdbctemplate.update("update [payout].[dbo].[holdfileSurrender] set upl_name = '" + userName + "'");

			jdbctemplate.update("update tbl_surrender set holdsubtype_old = holdsubtype where holdsubtype is not null");

			jdbctemplate.update("update tbl_surrender set Hold_Status = null");

			jdbctemplate.update(
					"update tbl_surrender set holdsubtype = null, holdcallid = null, holdReason = null, holdflag= null ");

			jdbctemplate.update(
					"update a set a.holdcallid = b.[call id], a.holdReason = b.subtype, a.holdsubtype = b.department, a.Hold_till_date = b.[till date] , a.holdflag='Y' from tbl_surrender a, holdfile b where a.policyno=b.[contract no]");

//			jdbctemplate.update("truncate table [holdfileSurrender_TOF]");
//
//
//			jdbctemplate.update(
//					"insert into [holdfileSurrender_TOF] select * from holdfileSurrender where department like '%Payout%' and calltype ='Transfer of Funds'");
//
//			/////////////////////////// Normal
//			/////////////////////////// Hold//////////////////////////////////////////
//
//			jdbctemplate.update(
//					"update a  set a.holdcallid=null , a.holdsubtype=null, a.holdowner= null, a.holdReason =null, a.Hold_calltype=null, \r\n"
//							+ "Current_Status='Hold Release', Remark='Hold Release', Mapp_Flag='Hold Release', holdflag=null,a.Hold_Status='Hold Release' from tbl_surrender a , [holdfileSurrender] b \r\n"
//							+ "where a.policyno not in (select [contract no] from holdfileSurrender) and a.holdsubtype is not null \r\n"
//							+ "and a.Current_Status in ('Policy on hold')");
//
//			jdbctemplate.update(
//					"update a  set a.holdcallid=null , a.holdsubtype=null, a.holdowner= null, a.holdReason =null, a.Hold_calltype=null,a.Hold_Status='Hold Release', \r\n"
//							+ "	holdflag=null from tbl_surrender a , [holdfileSurrender] b \r\n"
//							+ "	where a.policyno not in (select [contract no] from holdfileSurrender) and a.holdflag='Y' and a.holdsubtype is not null");
//
//			jdbctemplate.update(
//					"delete from [holdfileSurrender] where department like '%Payout%' and calltype ='Transfer of Funds'");
//
//			jdbctemplate.update(
//					"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date],\r\n"
//							+ "	a.Hold_till_date=b.[till date], a.holdflag= 'Y', \r\n"
//							+ "	a.holdowner=b.ownership  from  tbl_surrender a, [holdfileSurrender] b where a.policyno = b.[contract no] \r\n"
//							+ "	and Current_Status not in ('Belong to CAMS','Belong to DATAMATICS')");
//
//			/////////////////////////// TOF
//			/////////////////////////// Hold//////////////////////////////////////////
//
//			jdbctemplate.update("\r\n"
//					+ "update a set a.holdcallid=a.[holdcallid]  + ' / ' + b.[call id], a.holdsubtype= a.holdsubtype + ' / ' + 'Transfer of Funds',\r\n"
//					+ "a.holdReason=a.subtype + ' / ' + b.subtype , a.holdDate = b.[hold date], \r\n"
//					+ "a.Hold_calltype=a.calltype + ' / ' + b.calltype  , a.holdflag='Y', a.Hold_till_date=b.[till date], \r\n"
//					+ "a.holdowner=b.ownership  from  tbl_surrender a, [holdfileSurrender_TOF] b where a.policyno = b.[contract no] \r\n"
//					+ "and Current_Status not in ('Belong to CAMS','Belong to DATAMATICS') and a.holdsubtype is not null and\r\n"
//					+ "b.calltype='Transfer of Funds' and b.department like '%Payout%' and holdsubtype !='TOF Hold'");
//
//			jdbctemplate.update(
//					"update a set a.holdcallid=b.[call id], a.holdsubtype= 'Transfer of Funds', a.holdReason=b.subtype, a.holdDate=b.[hold date], \r\n"
//							+ "a.Hold_calltype=b.calltype , a.holdflag='Y', a.Hold_till_date=b.[till date],\r\n"
//							+ "a.holdowner=b.ownership  from  tbl_surrender a, [holdfileSurrender_TOF] b where a.policyno = b.[contract no] \r\n"
//							+ "and Current_Status not in ('Belong to CAMS','Belong to DATAMATICS') and (a.holdsubtype is null OR holdsubtype='TOF Hold' ) and\r\n"
//							+ "b.calltype='Transfer of Funds' and b.department like '%Payout%'");
//
//			jdbctemplate.update(
//					"update tbl_surrender set holdsubtype='Unclaimed Risk Decline' where holdsubtype like '%Payout%' and holdReason='Unclaimed Risk Decline'");
//
//			jdbctemplate.update(
//					"update tbl_surrender set holdsubtype=holdReason where holdsubtype like '%Payout%' and holdReason like '%Hold refund/cancellation of proposal%'");
//
			jdbctemplate.update("UPDATE tbl_surrender SET holdsubtype =   CASE \r\n"
					+ "   WHEN holdsubtype = 'Bank Recon' THEN 'DOR Hold'\r\n"
					+ "   WHEN holdsubtype = 'SPC' THEN 'SPC Hold'\r\n"
					+ "   WHEN holdsubtype = 'Legal' THEN 'Legal Hold'\r\n"
					+ "   WHEN holdsubtype = 'Payout' THEN 'Surrender reinstatement Hold'\r\n"
					+ "   WHEN holdsubtype = 'Branch' THEN 'Branch Hold'\r\n"
					+ "   WHEN holdsubtype = 'Business Solution Group SC' THEN 'Business Solution Group SC Hold'\r\n"
					+ "   WHEN holdsubtype = 'SERVICE SC' THEN 'Drisk Hold'\r\n"
					+ "   WHEN holdsubtype = 'CUSTOMER SERVICE & OPS SC' THEN 'CUSTOMER SERVICE & OPS SC Hold'\r\n"
					+ "   WHEN holdsubtype = 'Legal Team' THEN 'Legal Team Hold'\r\n"
					+ "   WHEN holdsubtype = 'Retention' THEN 'Retention Hold'\r\n"
					+ "   WHEN holdsubtype = 'Cops NB' THEN 'Client Merger Hold'\r\n"
					+ "   WHEN holdsubtype = 'OMBUDSMAN' THEN 'OMBUDSMAN'\r\n"
					+ "   WHEN holdsubtype = 'Shared Services' THEN 'Shared Services Hold'\r\n"
					+ "   WHEN holdsubtype = 'Audit' THEN 'Audit Hold'\r\n"
					+ "   WHEN holdsubtype = 'MMT' THEN 'MMT Hold'\r\n"
					+ "   WHEN holdsubtype = 'Transfer of Funds' THEN 'TOF Hold' \r\n"
					+ "   WHEN holdsubtype = 'Unclaimed Risk Decline' THEN 'Unclaimed Risk Decline Hold'\r\n"
					+ "   WHEN holdsubtype = 'Annuity' THEN holdReason\r\n"
					+ "   WHEN holdsubtype like '%Hold refund/cancellation of proposal%' THEN holdReason \r\n"
					+ "   WHEN holdsubtype = 'Bank Recon / Transfer of Funds' THEN 'DOR Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'SPC / Transfer of Funds' THEN 'SPC Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Legal / Transfer of Funds' THEN 'Legal Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Payout / Transfer of Funds' THEN 'Surrender reinstatement Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Branch / Transfer of Funds' THEN 'Branch Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Business Solution Group SC / Transfer of Funds' THEN 'Business Solution Group SC Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'SERVICE SC / Transfer of Funds' THEN 'Drisk Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'CUSTOMER SERVICE & OPS SC / Transfer of Funds' THEN 'CUSTOMER SERVICE & OPS SC Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Legal Team / Transfer of Funds' THEN 'Legal Team Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Retention / Transfer of Funds' THEN 'Retention Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Cops NB / Transfer of Funds' THEN 'Client Merger Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'OMBUDSMAN / Transfer of Funds' THEN 'OMBUDSMAN / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Shared Services / Transfer of Funds' THEN 'Shared Services Hold / TOF Hold'\r\n"
					+ "   WHEN holdsubtype = 'Audit / Transfer of Funds' THEN 'Audit Hold / TOF Hold'\r\n"
					+ "	  WHEN holdsubtype = 'MMT / Transfer of Funds' THEN 'MMT Hold / TOF Hold'\r\n"
					+ "	  WHEN holdsubtype = 'Unclaimed Risk Decline / Transfer of Funds' THEN 'Unclaimed Risk Decline Hold / TOF Hold'\r\n"
					+ "	  WHEN holdsubtype like  '%Unclaimed Risk Decline / Transfer of Funds%' THEN 'Unclaimed Risk Decline Hold / TOF Hold'\r\n"
					+ "	  WHEN holdsubtype like  '%Annuity / Transfer of Funds%' THEN holdReason + ' / TOF Hold'\r\n"
					+ "						END;\r\n" + "");

			jdbctemplate.update(
					"update a set  a.holdsubtype = b.department from tbl_surrender a, holdfile b where a.policyno=b.[contract no] and a.holdcallid is not null and  a.holdsubtype is null");
//
//			jdbctemplate.update(
//					"update tbl_surrender set holdsubtype=holdReason where holdflag ='Y' and holdsubtype is null and Current_Status not in ('Belong to CAMS','Belong to DATAMATICS')");
//
//			jdbctemplate.update(
//					"update a set Current_Status='Hold Release', Remark='Hold Release', Mapp_Flag='Hold Release' from tbl_surrender a , [holdfileSurrender] b where a.policyno=b.[contract no] and a.holdsubtype ='Retention Hold' and a.Current_Status='Policy on Hold' and a.days not in ('0','1') and a.OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh')");
//
//			jdbctemplate.update("update tbl_surrender set Hold_Status='Policy on Hold' where holdflag ='Y' ");
//
//			///////////////////////// TOF Cases
//
//			jdbctemplate.update("UPDATE tbl_surrender\r\n"
//					+ "SET Current_Status = '100% TOF Done', Remark='100% TOF Done', Mapp_Flag='TOF Done', Call_closed_reason='100% TOF Done'\r\n"
//					+ "WHERE \r\n" + "   lpps_amount IS NULL AND Vendor IS NOT NULL\r\n"
//					+ "  AND (holdsubtype NOT LIKE '%TOF Hold%' )\r\n"
//					+ "  AND (holdsubtype_old LIKE '% TOF Hold'  OR holdsubtype_old LIKE '%TOF Hold%' OR holdsubtype_old LIKE 'TOF Hold%');");
//
//			jdbctemplate.update("UPDATE tbl_surrender\r\n"
//					+ "  SET Current_Status = '100% TOF Done', Remark='100% TOF Done', Mapp_Flag='TOF Done' , Call_closed_reason='100% TOF Done'\r\n"
//					+ "  WHERE \r\n" + "  lpps_amount IS NULL\r\n" + "  AND Vendor IS NOT NULL\r\n"
//					+ "  AND holdsubtype is null\r\n"
//					+ "  AND (holdsubtype_old LIKE '% TOF Hold'  OR holdsubtype_old LIKE '%TOF Hold%' OR holdsubtype_old LIKE 'TOF Hold%');");
//
//			jdbctemplate.update(
//					"update  [payout].[dbo].[tbl_surrender] set   Remark='Policy on Hold', Mapp_Flag='Hold_Y' , Current_Status='Policy on Hold' \r\n"
//							+ "where OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
//							+ "and Current_Status = 'Payment Creation pending' and CordysStatus is not null and Vendor !='CAMS' and holdflag='Y'");
//
//			jdbctemplate.update(
//					"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");
//
//			jdbctemplate.update(
//					"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");
//
//			jdbctemplate.update(
//					"update tbl_surrender set Hold_Status =null where Current_Status in ('Belong to CAMS','Belong to DATAMATICS') and Hold_Status is not null");
//
//			jdbctemplate.update(
//					"update tbl_surrender set Current_Status='Reversed', Remark='Reversed' where holdflag is null and Current_Status='Reversed - Policy on hold'");

			if (i == 1) {
				m.addAttribute("validationMessage", "HOld File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "HOld File not uploaded sucessfully");
			}

		}

		return "Surrender";
	}

	@PostMapping("/uplIBankcncFile")
	public String uplIBankcncFile(Model m, @RequestParam("cncIbanktn") String cncIbanktn, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (cncIbanktn.contains("cncIbanktn")) {

			int i;
			i = clientLevelDataFile.uplIBankcncSU();

			jdbctemplate.update(
					"update [payout].[dbo].[IBankCNCSurrender] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");

			jdbctemplate.update("update [payout].[dbo].[IBankCNCSurrender] set upl_name = '" + userName + "'");

			jdbctemplate.update(
					"update a set a.channel='IBank'  from tbl_surrender a, IBankCNC b where a. callid=b.Callid");

			jdbctemplate.update("update tbl_surrender set channel='Non-IBank' where channel is null");

			if (i == 1) {
				m.addAttribute("validationMessage", "CNC I Bank File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "CNC I Bank File  uploaded unsucessfully");
			}

		}

		return "Surrender";
	}

	@PostMapping("/uplIAssignTomeFile")
	public String uplIAssignTomeFile(Model m, @RequestParam("assigntome") String cncIbanktn, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (cncIbanktn.contains("assigntome")) {

			int i;
			i = clientLevelDataFile.uplAssigntomeSU();

			jdbctemplate.update(
					"update [payout].[dbo].[assignebyme_Surrender] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");

			jdbctemplate.update("update [payout].[dbo].[assignebyme_Surrender] set upl_name = '" + userName + "'");

			jdbctemplate.update(
					"update a set a.AssignToMeUpload=b.subtype, Mapp_Flag='AssigneeToMe', Current_Status='Assignement Resolved', AssigntoMEDate = (SELECT CAST( GETDATE() AS Date)),  Remark='Assignement Resolved'  \r\n"
							+ "	from  tbl_surrender a, [assignebyme_Surrender] b where a.policyno = b.policyno and a.callid=b.callid and \r\n"
							+ "	Current_Status in ('Discrepancy Pool', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC', 'Re-assigned by CSU without resolution')");

			jdbctemplate.update(
					"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

			jdbctemplate.update(
					"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

			if (i == 1) {
				m.addAttribute("validationMessage", "Assign to Me File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "Assign to Me File  uploaded unsucessfully");
			}

		}

		return "Surrender";
	}
}
