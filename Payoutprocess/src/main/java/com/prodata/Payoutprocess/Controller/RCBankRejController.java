package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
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
import com.prodata.Payoutprocess.repo.RCBankRejRepo;

@Controller
@RequestMapping("BankRej")
public class RCBankRejController {
	
	

	@Autowired
	ApplicationContext context;
	
	@Autowired
	RCBankRejRepo reconComnRepo;
	
	
	@GetMapping("/RcPage")
	public String pBPage(Model m) {
		
		List<String> uploadList =reconComnRepo.fetchfileName();
		m.addAttribute("uploadList",uploadList);
		return "RCBankRejMIS";
	}

	@GetMapping("/exportfile")
	public String exportfile(Model m) {
		List<String> downloadfile=reconComnRepo.exportFetchFile();
		m.addAttribute("downloadfile",downloadfile);
		return "RCBankRejMIS";
		
	}	

	@GetMapping("/executeQuery")
	public String executeQuery() {
		
		reconComnRepo.executeQuery();
		
		return "RCBankRejMIS";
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


	

		if ("Electronic_Rejection_Letter".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RCElecRejLetterUploadCon.class); 


		}else  if ("payoutNEFTrejectionnew".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RcPayoutNEFTUploadCon.class);


		}


		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "RCBankRejMIS";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("ElectRejLetsucess")) {

			model.addAttribute("validationMessage", "Electronic_Rejection_Letter File Sucessfully Uploaded ...!");

		} else if (response.equals("PayoutNEFTsucess")) {

			model.addAttribute("validationMessage", "payoutNEFTrejectionnew File Sucessfully Uploaded ...!");

		}else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "RCBankRejMIS";
	}


	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(

			@RequestParam("pbdropdown") String pbdropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {
		

		ResponseEntity<InputStreamResource> response = null;
		
		try {

			ExportProcessor export = null;

			if ("Electronic_Rejection_Letter".equalsIgnoreCase(pbdropdown)) {
				

				export = context.getBean(RCElectRejLetExportCon.class);


			}

			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		
		return response;

	}

}

	
	


