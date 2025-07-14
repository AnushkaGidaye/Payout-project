	package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.PolicyBajarRepo;

@Controller
@RequestMapping("PolicyBajar")
public class PBController {
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	PolicyBajarRepo policyBajarRepo;
	
	@GetMapping("/PBPage")
	public String pBPage(Model m) {
		
		List<String> uploadList =policyBajarRepo.fetchfileName();
		m.addAttribute("uploadList",uploadList);
		return "PolicyBajar";
	}
	
	@GetMapping("/exportfile")
	public String exportfile(Model m) {
		List<String> downloadfile=policyBajarRepo.exportFetchFile();
		m.addAttribute("downloadfile",downloadfile);
		return "PolicyBajar";
		
	}
	
	@GetMapping("/executeQuery")
	public String executeQuery() {
		
		policyBajarRepo.executeQuery();
		
		return "PolicyBajar";
	}
	
	
	@PostMapping("/uploadFile")
	public String finopsFile(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;


	

		if ("PB CALL ID".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PbCallIdController.class); 


		}else  if ("Web Reversal Master".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PBWebReversalController.class);


		}else  if ("PBAgeing".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PgAgeingController.class);
		}else  if ("Web Intelligence".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PBWebIntelligenceController.class);
		}else  if ("Holiday CALL-LOG".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PBHolidayCollLogController.class);
		}else  if ("DisbursalSpoolCases".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PBDisbursalSpool.class);
		}else  if ("PB Call-LOG after 6PM".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PbCallLogDateController.class);
		}else  if ("Same_Day_CNC_Report".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PBSameDayCNCReportContro.class);
		}


		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "PolicyBajar";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("CallIdsucess")) {

			model.addAttribute("validationMessage", "PB CALLID File Sucessfully Uploaded ...!");

		} else if (response.equals("Websucess")) {

			model.addAttribute("validationMessage", "Web Reversal Master File Sucessfully Uploaded ...!");

		} else if (response.equals("Agingsucess")) {

			model.addAttribute("validationMessage", "Pb Ageing  File Sucessfully Uploaded ...!");

		}else if (response.equals("Bosucess")) {

			model.addAttribute("validationMessage", "Web Intelligence  File Sucessfully Uploaded ...!");

		}
		else if (response.equals("Holidaysucess")) {

			model.addAttribute("validationMessage", "Holiday CALL-LOG  File Sucessfully Uploaded ...!");

		}else if (response.equals("Spoolsucess")) {

			model.addAttribute("validationMessage", "DisbursalSpoolCases File Sucessfully Uploaded ...!");

		}else if (response.equals("pbCallLogsucess")) {

			model.addAttribute("validationMessage", "PB Call-LOG after 6PM File Sucessfully Uploaded ...!");

		}else if (response.equals("LiveCncsucess")) {

			model.addAttribute("validationMessage", "Same_Day_CNC_Report File Sucessfully Uploaded ...!");

		}
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "PolicyBajar";
	}

	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(

			@RequestParam("pbdropdown") String pbdropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {
		

		ResponseEntity<InputStreamResource> response = null;
		
		try {

			ExportProcessor export = null;

			if ("PBMis".equalsIgnoreCase(pbdropdown)) {
				

				export = context.getBean(PBMisExportController.class);


			}

			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		
		return response;

	}

}
