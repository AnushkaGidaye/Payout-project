package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.model.BulkCallClosure;

@Controller
@RequestMapping("/UploadfreelookFile")
public class FreelookUploadController {

	@Autowired
	ApplicationContext context;
	
	@PostMapping("/uploadFile")
	public String freelookrefundupload(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		// FileProcessor filePr= null;
		System.out.println("file  " + dropdownfiles);

		if ("Cordys Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CordysReportFreelookUpload.class);

		} else if ("Third Party Payment Data".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ThirdPartyPaymentDataUpload.class);

		} else if ("Medical Trigger Cases".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(MedicalTriggerCasesUpload.class);

		} else if ("Payout_Contract_Level_Prompt.".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PayoutContractLevelPrompt.class);

		} else if ("Payout_Collection_Prompt".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(StaleUpload.class);

		} else if ("Assignment Master File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignmentMasterFileController.class);

		} else if ("Bulk_Assignment_Closure_format".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(BulkAssignmentClosureformatUpload.class);

		} else if ("Bulk_Assignment_Creation_format".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(BulkAssignmentCreationformat.class);
		} else if ("Bulk_Call_Closure_format".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(BulkCallClosureformatUpload.class);
		} else if ("New Medical Charges_updatedV2".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NewMedicalChargesUpload.class);
		} else if ("Spaarc Assignment Report".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpaarcAssignmentReportUpload.class);
		} else if ("Stop Payment Confirmation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(StopPaymentConfirmationUpload.class);
		} else if ("IPRU Name Confirmation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(IPRUNameConfirmationChequeUpload.class);
		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ChequePage";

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
			
		} 
		else if (response.equals("IPRUsucess")) {

			model.addAttribute("validationMessage", "IPRU Name Confirmation File Sucessfully Uploaded ...!");
			
		
		}else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "ChequePage";
	}
}


