package com.prodata.Payoutprocess.Assignmentbased;

import java.io.IOException;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Controller
@RequestMapping("/LoanProcess")
public class LoanUplPayoutController {

	@Autowired
	ApplicationContext context;
	
	@Autowired
	LoanRepo loanrepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	
	@GetMapping("/LoanPage")
		public String Home(Model m) {
		
		return "LoanPage";
		
	}
		
	
	
	

	@GetMapping("/UplLoanPage")
	public String loanpage(Model m) {

		jdbctemplate.update("update [payout].[dbo].[tbl_LoanFileName] set flag='Y'");
		List<String> uploadList = loanrepo.LoanfetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "LoanPage";

	}

	@PostMapping("/uploadFile")
	public String loanFilesupload(@RequestParam("file") MultipartFile file, RedirectAttributes attributes,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		// FileProcessor filePr= null;
		System.out.println("file  " + dropdownfiles);

		if ("Payout_Contract_Level_Prompt".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(LoanContractBoUpl.class);

		} else if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(LoanSpaarcAssignmentUpl.class);
			
		} else if ("NAME CHKEICNG Sampling Status".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(LoanNameCheckingSamplingStatus.class);
			
		}else if ("Loan Amount".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(LoanAmount.class);
			
		}else if ("PRN Upload".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PrnUpload.class);
			
		}


		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "LoanPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("ContratctboSucess")) {

			model.addAttribute("validationMessage", "Payout_Contract_Level_Prompt File Sucessfully Uploaded ...!");

		} else if (response.equals("LoanSparrcsucess")) {

			model.addAttribute("validationMessage", "Spaarc Assignment Report-Daily File Sucessfully Uploaded ...!");

		} else if (response.equals("LoanNameChecking")) {

			model.addAttribute("validationMessage", "NAME CHKEICNG Sampling Status File Sucessfully Uploaded ...!");

		} else if (response.equals("LoanAmount")) {

			model.addAttribute("validationMessage", "Loan Amount File Sucessfully Uploaded ...!");

		}else if (response.equals("prnUpload")) {

			model.addAttribute("validationMessage", "Prn Upload File Sucessfully Uploaded ...!");

		}  else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		
		
		
		List<String> uploadList = loanrepo.LoanfetchFileName();
		model.addAttribute("uploadList", uploadList);


		return "LoanPage";
		}
	}
