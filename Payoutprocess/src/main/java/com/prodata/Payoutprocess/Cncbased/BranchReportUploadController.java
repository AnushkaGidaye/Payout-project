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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.branchRepo;


@Controller
@RequestMapping("/UploadbrachFile")
public class BranchReportUploadController {
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	branchRepo branchRepo;
	
	@Autowired
	ApplicationContext context;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files


	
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
		//System.out.println("file  " + dropdownfiles);

		if ("Cheque Reprocessing MIS".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ChequeReprocessingMISUpload.class);

		} else if ("SUPW MIS".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(SUPWFileUpload.class);

		}  
		else if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpaarcAssignmentReportUploadBranch.class);

		} 

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "BrachReportExport";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("ChequeReprocessingMISsucess")) {

			model.addAttribute("validationMessage", "Cheque Reprocessing MIS File Sucessfully Uploaded ...!");

		} else if (response.equals("SurrenderMISsucess")) {

			model.addAttribute("validationMessage", "Surrender MIS File Sucessfully Uploaded ...!");

		}  	
		else if (response.equals("Sparrcsucess")) {

			model.addAttribute("validationMessage", "Spaarch Assignment Report Daily File Sucessfully Uploaded ...!");

		}  	
		 else if (response.equals("column")) {

				model.addAttribute("notvalidationMessagebo", "Please Check File and Column");

			}
		
		List<String> uploadList = branchRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		return "BrachReportExport";
	}
	
	

}
