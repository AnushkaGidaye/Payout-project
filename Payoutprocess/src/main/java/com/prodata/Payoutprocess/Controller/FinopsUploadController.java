package com.prodata.Payoutprocess.Controller;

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

@Controller
@RequestMapping("/UploadFinops")
public class FinopsUploadController {
	
	@Autowired
	ApplicationContext context;

	
	@PostMapping("/uploadFile")
	public String finopsFile(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdown2") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;


	

		if ("AssignedByFinops".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignByFinopsMisUPlController.class);  //done


		}else  if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SprcAssigFinopsMIsUplConto.class);


		} else  if ("CallClosedToday".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CallClosedFinopsMicContro.class);


		}else  if ("ALL Cordys data".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CordysDataFInopsMISController.class);


		}else  if ("Ageing".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(FiopsAgingController.class);


		}else  if ("Ownership File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(OwnershipFinopsMisController.class);


		}else  if ("Subtype Removal".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(FinopsSubtypeRemovalController.class);


		}
//		else  if ("LPPS File".equalsIgnoreCase(dropdownfiles.trim())) {
//
//			fileProcessor = context.getBean(LPPSFileFinopsMis.class);
//
//
//		}
		else  if ("Stop_payment_27012024JCR_New ac".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(FinopsStopPaymentFile.class);


		}else  if ("CALL ID FINAL STATUS".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(FinopsCallStatusUpdateController.class);


		}else  if ("PayoutSPOC".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(FinopsMisPayoutSPOCCont.class);


		}
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "FinopsMISPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("assigntofinopssucess")) {

			model.addAttribute("validationMessage", "Assignee By Finops File Sucessfully Uploaded ...!");

		} else if (response.equals("assigntomesucess")) {

			model.addAttribute("validationMessage", "Spaarc Assignment Report Daily File Sucessfully Uploaded ...!");

		} 	else if (response.equals("CallClosesucess")) {

			model.addAttribute("validationMessage", "Call Close File Sucessfully Uploaded ...!");

		}	else if (response.equals("Agingsucess")) {

			model.addAttribute("validationMessage", "Ageing  File Sucessfully Uploaded ...!");

		} else if (response.equals("Cordyssucess")) { 

			model.addAttribute("validationMessage", "ALl Cordys data File Sucessfully Uploaded ...!");

		} else if (response.equals("Ownersucess")) { 

			model.addAttribute("validationMessage", "Ownership File Sucessfully Uploaded ...!");

		} else if (response.equals("lpps sucess")) {  

			model.addAttribute("validationMessage", "LPPS File Sucessfully Uploaded ...!");

		}  else if (response.equals("Stopsucess")) {  

			model.addAttribute("validationMessage", "Stop Payment File Sucessfully Uploaded ...!");

		}  else if (response.equals("CallUpdate")) {  

			model.addAttribute("validationMessage", "CallID Update File Sucessfully Uploaded ...!");

		} else if (response.equals("SPOC")) {  

			model.addAttribute("validationMessage", "Payout SPOC File Sucessfully Uploaded ...!");

		} else if (response.equals("Removesucess")) {  

			model.addAttribute("validationMessage", "Subtype Removal File Sucessfully Uploaded ...!");

		}




		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "FinopsMISPage";
	}


}
