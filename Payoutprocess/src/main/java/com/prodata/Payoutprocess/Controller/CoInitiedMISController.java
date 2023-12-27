package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.context.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Controller
@RequestMapping("/Comapny")
public class CoInitiedMISController {
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	CoInitedRepo CoRepo;
	
	@GetMapping("/coIniPage")
	public String  coIniPage(Model m) {
		
		List<String> uploadList=CoRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "CoInitiatedPage";
		
	}
	
	
	@GetMapping("/executeQuery")
	public String executeQuery() {
	CoRepo.executquery();
	return "CoInitiatedPage";
}
	
	@PostMapping("/uploadFile")
	public String cncupload1(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;


		System.out.println("file  " + dropdownfiles);

		if ("Base File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoinitBasefileController.class);


		}else if ("Product Code".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoiniProductController.class);


		}else if ("CPD_ELE".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoInitiCPDELEController.class);


		} else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ReprocessReversalPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("BaseSucess")) {

			model.addAttribute("validationMessage", "Base File  Sucessfully Uploaded ...!");

		} 
		else if (response.equals("ProSucess")) {

			model.addAttribute("validationMessage", "Product Code File Sucessfully Uploaded ...!");

		}
		else if (response.equals("CPDSucess")) {

			model.addAttribute("validationMessage", "CPD ELE File Sucessfully Uploaded ...!");

		}
	
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "CoInitiatedPage";
	}

}


