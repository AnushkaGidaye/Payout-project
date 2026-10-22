package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.FreelookService;
import com.prodata.Payoutprocess.Service.NbrService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;
import com.prodata.Payoutprocess.repo.NbrRepo;

@Controller
@RequestMapping("/UploadNbrFile")
public class NbrUploadController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NbrRepo nbrRepo;

	@Autowired
	NbrService nbrService;

	@Autowired
	ApplicationContext context;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "Nbr";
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

		 if ("Payout_Contract_Level_Prompt".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NbrPayoutContractLevelPrompt.class);

		} else if ("Payout_Collection_Prompt".equalsIgnoreCase(dropdownfiles.trim())) {

 			fileProcessor = context.getBean(NbrPayoutCollectionPromptUpload.class);

		}  	else if ("Spaarc Assignment Report-Daily".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NbrSpaarcAssignmentReportUpload.class);
		}	
		else if ("Third Party Payment Data".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NbrThirdPartyPaymentDataUpload.class);  
		}
		else if ("Third Party Payment Data NBR".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NbrThirdPartyPaymentDataUpload_New.class);  
		}
			else if ("CNC Report Same Day".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(NbrCNCreportPBCasesUpload.class);
		}
			else if ("PB Agent ID".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(NbrPBagentIDUpload.class);
			}
			else if ("Assigned By Finops".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(NbrAssignedbyUpload.class);
				}
			else if ("Cordys Status Details".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(CordysStatusUploadProcessor.class);
			}
			else if ("Call Closed Today".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(CallClosedTodayUploadProcessor.class);
				
			}else if ("Disbursal Spool Cases".equalsIgnoreCase(dropdownfiles)) {

					fileProcessor = context.getBean(DisbursalSpoolUpload.class);
			
			}else if ("PRN Upload".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(PrnRemarkUpload.class);
			
			}else if ("Remarks_Upload".equalsIgnoreCase(dropdownfiles)) {

				fileProcessor = context.getBean(Remarks_Upload.class);
				
		}else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "NewBusinessRefund";

		}

		String response = fileProcessor.processFile(file, s);

		
		 if (response.equals("payoutcontractsucess")) {

			model.addAttribute("validationMessage", "Payout Contract level prompt File Sucessfully Uploaded ...!");

		} else if (response.equals("payoutcollectionsucess")) {

			model.addAttribute("validationMessage", "Payout Collection Prompt File Sucessfully Uploaded ...!");
		} else if (response.equals("Sparrcsucess")) {

			model.addAttribute("validationMessage", "Spaarc Assignment Report File Sucessfully Uploaded ...!");
		} 
		 else if (response.equals("thirdpartysucess")) {

				model.addAttribute("validationMessage", "Third Party Payment Report File Sucessfully Uploaded ...!");
		} 
		 else if (response.equals("thirdpartynewsucess")) {

				model.addAttribute("validationMessage", "Third Party Payment Report File Sucessfully Uploaded ...!");
		} 
		 else if (response.equals("cncsamedaysucess")) {

				model.addAttribute("validationMessage", "CNC Report Same Day File Sucessfully Uploaded ...!");
			} 
		else if (response.equals("policybazaridsucess")) {

				model.addAttribute("validationMessage", "PB Agent ID File Sucessfully Uploaded ...!");
		    } 
		else if (response.equals("assignedbysuccess")) {

				model.addAttribute("validationMessage", "Assigned By Finops File Sucessfully Uploaded ...!");
			} 
		else if (response.equals("cordysstatussuccess")) {

			model.addAttribute("validationMessage", "Cordys Status Details Sucessfully Uploaded ...!");
		} 
		else if (response.equals("callclosedsuccess")) {

			model.addAttribute("validationMessage", "Call Closed Today Sucessfully Uploaded ...!");
		} 
		else if (response.equals("disbursalsuccess")) {

			model.addAttribute("validationMessage", "Disbursal Spool Cases Sucessfully Uploaded ...!");
		} 
		else if (response.equals("PRNuploadsuccess")) {

			model.addAttribute("validationMessage", "PRN Upload Sucessfully Uploaded ...!");
		}
		else if (response.equals("remarksuploadsuccess")) {

			model.addAttribute("validationMessage", "Remarks_Upload Sucessfully Uploaded ...!");
		}
		 else if (response.equals("column")) {
				model.addAttribute("notvalidationMessage", "Please Check File and Column");

			}
	 
		List<String> uploadList = nbrRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		return "NewBusinessRefund";
	}

}
