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

		if ("Cordys Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CordysReportSurrenderReUpload.class);

		}

		else if ("Cordys Case Status Report PRN".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AllocationFileReSurrender.class);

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

		else if ("Assign to Finops".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToFinopsUploadSurrender.class);

		}

		else if ("Assign to me".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToMeUploadSurrender.class);

		}

		else if ("LPPS File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(LppsfileuplSurrender.class);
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

		else if ("MWPA Query".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(MWPAQueryUploadSurrender.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "Surrender";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("cordysreportsucess")) {

			model.addAttribute("validationMessage", "Cordys Case Status Report Sucessfully Uploaded ...!");

		}

		else if (response.equals("cordysreportsucessprn")) {

			model.addAttribute("validationMessage", "Cordys Case Status Report PRN Sucessfully Uploaded ...!");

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
				m.addAttribute("validationMessage", "Client Level Changes data not uploaded sucessfully");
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

			jdbctemplate.update("update  SurrenderDisbursalSpool set upl_name = ? where upl_name is null", userName);

			jdbctemplate.update(
					"with cte as( select * from SurrenderDisbursalSpool  t1 where t1.REQNNO = (select max(REQNNO) from SurrenderDisbursalSpool t2 where t2.CHDRNUM = t1.CHDRNUM and t1.PYMTSURC in ('SU','PW','RP_SU','RP_PW')) )update cte set flag='Y'");

			jdbctemplate.update(
					"update a set a.PRN_NUMBER=b.REQNNO from tbl_surrender a, SurrenderDisbursalSpool b where a.policyno=b.CHDRNUM and b.flag='Y' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

			jdbctemplate.update(
					"update a set a.paymentDate=b.AUTHDATE, a.Final_decision=b.DISBURSAL_FINAL_STATUS, a.paymentreason=b.PYMTSURC from tbl_surrender a, SurrenderDisbursalSpool b where a.PRN_NUMBER=b.REQNNO and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.flag='Y'");

			jdbctemplate.update(
					"update tbl_surrender set Mapp_Flag='Processed', Current_Status='Payment Disbursed', Remark='Payment Disbursed' where Final_decision in ('DISBURSED') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

			jdbctemplate.update(
					"update tbl_surrender set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where Final_decision in ('DISBURSAL_ELIGIBLE','CONFIRMATION','AUTO_SAMPLING_FAILED', 'MANUAL_CONFIRMATION') and Current_Status not in ('Belong to CAMS', 'Allocation pending', 'Transaction not triggered', 'Call Closed', 'Payment Disbursed', 'Transaction not triggered')");

			jdbctemplate.update(
					"update tbl_surrender set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where Final_decision in ('HOLD') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag is null");

			jdbctemplate.update(
					"update tbl_surrender set Mapp_Flag='Hold_Y', Current_Status='Policy on Hold', Remark='Policy on Hold' where Final_decision in ('HOLD') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag='Y'");

			jdbctemplate.update(
					"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y',Remark='Reversed' where Final_decision in ('REVERSED','REVERSAL_FAILED','REVERSAL', 'Cordys Reversed') and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Waiting For 1rs Output', 'Payment Creation pending')");

			jdbctemplate.update(
					"update a set a.Reversal_reason=b.SAMPLING_REMARK from tbl_surrender a, SurrenderDisbursalSpool b where a.PRN_NUMBER=b.REQNNO and Current_Status='Reversed'");
//
//			jdbctemplate.update("");

			if (i == 1) {
				m.addAttribute("validationMessage", "Disbursal Spool uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Disbursal Spool not uploaded sucessfully");
			}

		}

		return "Surrender";
	}

}
