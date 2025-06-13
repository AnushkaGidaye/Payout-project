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

import com.prodata.Payoutprocess.Companyinitiated.AutoSamplingExport;
import com.prodata.Payoutprocess.Companyinitiated.BulkSamplingSpoolControllerMRNG;
import com.prodata.Payoutprocess.Companyinitiated.EvngBulkSamplingSpoolController;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.AutoSamplingRepo;
import com.prodata.Payoutprocess.repo.ReversalExport;

@Controller
@RequestMapping("/autoSampling")
public class AutoSamplingController {
	

	
	@Autowired
	AutoSamplingRepo autoSamplingRepo;
	
	@Autowired
	ApplicationContext context;

	@GetMapping("/autoSamplingPage")
	public String reconPage() {
		
		return "AutoSampling";
	}
	
	@GetMapping("/autoSamplingInput")
	public String autoSamplingInput(Model m) {
		
		List<String> uploadList=autoSamplingRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList );
		return "AutoSampling";
	}
	
	@GetMapping("/autoSamplingExport")
	public String autoSamplingExport(Model m) {
		
		List<String> downloadfile=autoSamplingRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		
		return "AutoSampling";
	}
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		
		autoSamplingRepo.executequery();
		
		return "AutoSampling";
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


	

		 if("morning BulkSamplingPoolCases".equalsIgnoreCase(dropdownfiles.trim())) {
			
			fileProcessor =context.getBean(BulkSamplingSpoolControllerMRNG.class);
			
		} else if("6pm_BulkSamplingPoolCases".equalsIgnoreCase(dropdownfiles.trim())) {
			
			fileProcessor =context.getBean(EvngBulkSamplingSpoolController.class);
			
		}
		
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "AutoSampling";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("MorningSucess")) {

			model.addAttribute("validationMessage", "morning BulkSamplingPoolCases upload File Sucessfully Uploaded ...!");

		} 
		else if (response.equals("6PMSucess")) {

			model.addAttribute("validationMessage", "6pm_BulkSamplingPoolCases upload File Sucessfully Uploaded ...!");

		} 
		
		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "AutoSampling";
	}

	



}
