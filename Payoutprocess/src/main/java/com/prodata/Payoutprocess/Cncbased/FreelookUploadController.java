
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

import com.prodata.Payoutprocess.Controller.EFTSample;
import com.prodata.Payoutprocess.Controller.StampDutyMedicalCharge;
import com.prodata.Payoutprocess.Service.FreelookService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Controller
@RequestMapping("/UploadfreelookFile")
public class FreelookUploadController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	FreelookRepo freelookRepo;

	@Autowired
	FreelookService freelookService;

	@Autowired
	ApplicationContext context;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "freelook";
	}

	@PostMapping("/uploadFile")
	public String freelookrefundupload(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {
		
		System.out.println("Dropdown value: " + dropdownfiles);

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		// FileProcessor filePr= null;
		//System.out.println("file  " + dropdownfiles);

		if ("Cordys Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CordysReportFreelookUpload.class);

		} else if ("Third Party Payment Data".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ThirdPartyPaymentDataUpload.class);
			
		} else if ("Hold Release".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(HoldReleaseUpload.class);
			
		} else if ("ATS BO Status".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ATSBOUpload.class);
			
		} else if ("IBankCNC_freelook".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(IBankCNCUpload.class);
			
		} else if ("CallClosed".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(callclosedupload.class);
			
		} else if ("StampDutyMedicalCharge".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(StampDutyMedicalCharge.class);
			
		} else if ("EFTSample".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EFTSample.class);

		} else if ("Medical Trigger Cases".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(MedicalTriggerCasesUpload.class);

		} else if ("Payout_Contract_Level_Prompt".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PayoutContractLevelPrompt.class);

		} else if ("Payout_Collection_Prompt".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PayoutCollectionPromptUpload.class);

		} else if ("Assignment Master File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignmentMasterFileController.class);

		} else if ("BulkAssignmentClosureformat".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(BulkAssignmentClosureformatUpload.class);

		} else if ("BulkAssignmentCreationformat".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(BulkAssignmentCreationformat.class);

		} else if ("BulkCallClosureformat".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(BulkCallClosureformatUpload.class);

		} else if ("New Medical Charges updatedV2".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NewMedicalChargesUpload.class);

		} else if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpaarcAssignmentReportUpload.class);

		} else if ("Medical File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(MedicalFileUpload.class);

		} else if ("Assignment Master Checklist".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignmentMasterChecklistCheque.class);
		}
		else if ("Cordys Case Status Report PRN".equalsIgnoreCase(dropdownfiles.trim())) {
			
			fileProcessor = context.getBean(CordysCasePRN.class);
		}
		else if ("PRN Upload".equalsIgnoreCase(dropdownfiles.trim())) {
			
			fileProcessor = context.getBean(PRNreport.class);
		}
		else if ("NAME CHEKICNG Sampling Status".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NameCheckingFreelook.class);
		}
		else {
			
			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "Freelook";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("cordysreportsucess")) {

			model.addAttribute("validationMessage", "Cordys Report File Sucessfully Uploaded ...!");

		} else if (response.equals("thirdpartysucess")) {

			model.addAttribute("validationMessage", "Third Party Payment File Sucessfully Uploaded ...!");
			
		} else if (response.equals("ATSBOSucess")) {

			model.addAttribute("validationMessage", "ATSBO File Sucessfully Uploaded ...!");
			
		} else if (response.equals("HoldReleaseSuccess")) {

			model.addAttribute("validationMessage", "HoldReleaseSuccess File Sucessfully Uploaded ...!");
			
		} else if (response.equals("IBankCNCSuccess")) {

			model.addAttribute("validationMessage", "I-BankCNC  File Sucessfully Uploaded ...!");
			
		} else if (response.equals("callclosedSuccess")) {

			model.addAttribute("validationMessage", "callclosedSuccess  File Sucessfully Uploaded ...!");
			
		} else if (response.equals("StampDutyMedicalCharge")) {

			model.addAttribute("validationMessage", "StampDutyMedicalCharge  File Sucessfully Uploaded ...!");
			
		} else if (response.equals("EFTSample")) {

			model.addAttribute("validationMessage", "EFTSample  File Sucessfully Uploaded ...!");

		} else if (response.equals("medicalsuccess")) {

			model.addAttribute("validationMessage", "Medical Trigger Cases File Sucessfully Uploaded ...!");

		} else if (response.equals("mwpaquery sucess")) {

			model.addAttribute("validationMessage", "MWPA Query File Sucessfully Uploaded ...!");

		} else if (response.equals("payoutcontractsucess")) {

			model.addAttribute("validationMessage", "Payout Contract level prompt File Sucessfully Uploaded ...!");

		} else if (response.equals("payoutcollectionsucess")) {

			model.addAttribute("validationMessage", "Payout Collection Prompt File Sucessfully Uploaded ...!");
		} else if (response.equals("assignmentmastersucess")) {

			model.addAttribute("validationMessage", "Assignment Master  File Sucessfully Uploaded ...!");
		} else if (response.equals("NewMedicalsucess")) {

			model.addAttribute("validationMessage", "New Medical Charges  File Sucessfully Uploaded ...!");
		} else if (response.equals("stalereversalsucess")) {

			model.addAttribute("validationMessage", "Bulk Assignment Creation File Sucessfully Uploaded ...!");
		} else if (response.equals("BulkAssignmentCreationsucess")) {

			model.addAttribute("validationMessage", "Unclaim Reversal File Sucessfully Uploaded ...!");

		} else if (response.equals("Bulkcallclosureformat")) {

			model.addAttribute("validationMessage", "Bulk Call Closure Format File Sucessfully Uploaded ...!");

		} else if (response.equals("stalereversalsucess")) {

			model.addAttribute("validationMessage", "Stale  Reversal File Sucessfully Uploaded ...!");
		} else if (response.equals("SCWFConfirmationsucess")) {

			model.addAttribute("validationMessage", "SCWF Confirmation File Sucessfully Uploaded ...!");

		} else if (response.equals("cordysreportPRN")) {

			model.addAttribute("validationMessage", "Cordys Case Status Report PRN File Sucessfully Uploaded ...!");

		}
		
		
		else if (response.equals("NamecheckFreelook")) {

			model.addAttribute("validationMessage", "Name Checking File Sucessfully Uploaded ...!");

		}

		else if (response.equals("PRNsucess")) {

			model.addAttribute("validationMessage", "PRN File Sucessfully Uploaded ...!");

		}

		else if (response.equals("Sparrcsucess")) {

			model.addAttribute("validationMessage", "Spaarc Assignment Report File Sucessfully Uploaded ...!");

		} else if (response.equals("mastersucess")) {

			model.addAttribute("validationMessage", "Assignment Master chaecklist  File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
 
		
		List<String> uploadList = freelookRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		return "Freelook";
	}
		
	
	
	@PostMapping("/reuploadFile")
	public String freelookreupload(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		// FileProcessor filePr= null;
		//System.out.println("file  " + dropdownfiles);

		if ("Cordys Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CordysReportFreelookUpload.class);

		} else if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpaarcAssignmentReportUpload.class);

		} else if ("Cordys Case Status Report PRN".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CordysCasePRN.class);
		}
		
		 
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "Freelook";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("cordysreportsucess")) {

			model.addAttribute("validationMessage", "Cordys Report File Sucessfully Uploaded ...!");

		} else if (response.equals("thirdpartysucess")) {

			model.addAttribute("validationMessage", "Third Party Payment File Sucessfully Uploaded ...!");

		} else if (response.equals("medicalsuccess")) {

			model.addAttribute("validationMessage", "Medical Trigger Cases File Sucessfully Uploaded ...!");

		} else if (response.equals("mwpaquery sucess")) {

			model.addAttribute("validationMessage", "MWPA Query File Sucessfully Uploaded ...!");

		} else if (response.equals("payoutcontractsucess")) {

			model.addAttribute("validationMessage", "Payout Contract level prompt File Sucessfully Uploaded ...!");

		} else if (response.equals("payoutcollectionsucess")) {

			model.addAttribute("validationMessage", "Payout Collection Prompt File Sucessfully Uploaded ...!");
		} else if (response.equals("assignmentmastersucess")) {

			model.addAttribute("validationMessage", "Assignment Master  File Sucessfully Uploaded ...!");
		} else if (response.equals("NewMedicalsucess")) {

			model.addAttribute("validationMessage", "New Medical Charges  File Sucessfully Uploaded ...!");
		} else if (response.equals("stalereversalsucess")) {

			model.addAttribute("validationMessage", "Bulk Assignment Creation File Sucessfully Uploaded ...!");
		} else if (response.equals("BulkAssignmentCreationsucess")) {

			model.addAttribute("validationMessage", "Unclaim Reversal File Sucessfully Uploaded ...!");

		} else if (response.equals("Bulkcallclosureformat")) {

			model.addAttribute("validationMessage", "Bulk Call Closure Format File Sucessfully Uploaded ...!");

		} else if (response.equals("stalereversalsucess")) {

			model.addAttribute("validationMessage", "Stale  Reversal File Sucessfully Uploaded ...!");
		} else if (response.equals("SCWFConfirmationsucess")) {

			model.addAttribute("validationMessage", "SCWF Confirmation File Sucessfully Uploaded ...!");

		} else if (response.equals("cordysreportPRN")) {

			model.addAttribute("validationMessage", "Cordys Case Status Report PRN File Sucessfully Uploaded ...!");

		}
		
		
		else if (response.equals("NamecheckFreelook")) {

			model.addAttribute("validationMessage", "Name Checking File Sucessfully Uploaded ...!");

		}

		else if (response.equals("PRNsucess")) {

			model.addAttribute("validationMessage", "PRN File Sucessfully Uploaded ...!");

		}

		else if (response.equals("Sparrcsucess")) {

			model.addAttribute("validationMessage", "Spaarc Assignment Report File Sucessfully Uploaded ...!");

		} else if (response.equals("mastersucess")) {

			model.addAttribute("validationMessage", "Assignment Master chaecklist  File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
 
		
		List<String> uploadList = freelookRepo.fetchReuploadName();
		model.addAttribute("uploadList", uploadList);

		return "Freelook";
	
	
	}
	}
