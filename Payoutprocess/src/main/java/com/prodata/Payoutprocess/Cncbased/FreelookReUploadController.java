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

import com.prodata.Payoutprocess.Service.FreelookService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;


@Controller
@RequestMapping("/ReUploadFreelookFile")

public class FreelookReUploadController {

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

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		// FileProcessor filePr= null;
		//System.out.println("file  " + dropdownfiles);

		if ("Cordys Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RECordysReportFreelookUpload.class);

		 } else if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RESpaarcAssignmentReportUpload.class);

		} 
		else if ("Cordys Case Status Report PRN".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RECordysCasePRN.class);
		}
		else if ("PRN Upload".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(REPRNreport.class);
		}
		
		else if ("NAME CHEKICNG Sampling Status".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RENameCheckingFreelook.class);
		}
		
		else if ("Hold Release".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(REHoldReleaseFreelookUpload.class);

		 } 
		else if ("PB CASES".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(REPBcaseSFreelookUpload.class);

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

		else if (response.equals("HoldReleasesucess")) {

			model.addAttribute("validationMessage", "Hold Release File Sucessfully Uploaded ...!");

		}

		else if (response.equals("Sparrcsucess")) {

			model.addAttribute("validationMessage", "Spaarc Assignment Report File Sucessfully Uploaded ...!");

		} else if (response.equals("mastersucess")) {

			model.addAttribute("validationMessage", "Assignment Master chaecklist  File Sucessfully Uploaded ...!");

		} else if (response.equals("PBcaseSucess")) {

			model.addAttribute("validationMessage", "PB Case File Sucessfully Uploaded ...!");

		}

		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
 
		
		List<String> uploadList = freelookRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		return "Freelook";
	}
}
