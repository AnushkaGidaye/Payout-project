package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.COIReprocessReversalRepo;

@Controller
@RequestMapping("/COIReversal")
public class ReversalReprocessCOICont {
	
	@Autowired
	COIReprocessReversalRepo coiReprocessReversalRepo;
	
	@Autowired
	ApplicationContext context;
	
	@GetMapping("/COIReprocessPage")
	public String ReprocessPage(Model m) {

		List<String> uploadList = coiReprocessReversalRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "COIReprocessReversalPage";
	}
	
	
	@GetMapping("/COIexportfile")
	public String exportfile(Model m) {
		List<String> downloadfile = coiReprocessReversalRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		return "COIReprocessReversalPage";
	}

	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {

		coiReprocessReversalRepo.executquery();
		
		return "COIReprocessReversalPage";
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


	

		if ("Basic D".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoiRevRepoBasicCont.class);


		} else if ("Cheque Reprocessing MIS".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoiRevRepoBasicCont.class);


		} else if ("epm".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(EMPReveRepoMISUplCont.class);


		} else if ("GL regster Query".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoiRevGLRegisterQuery.class);


		}  else if ("Sampling File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoiRevGLRegisterQuery.class);


		} else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ReprocessReversalPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("ReversalSucess")) {

			model.addAttribute("validationMessage", "Reprocess upload File Sucessfully Uploaded ...!");

		} else  if (response.equals("ReversalSucess")) {

			model.addAttribute("validationMessage", "Reprocess upload File Sucessfully Uploaded ...!");

		} else  if (response.equals("ReversalSucess")) {

			model.addAttribute("validationMessage", "Reprocess upload File Sucessfully Uploaded ...!");

		}  else  if (response.equals("ReversalSucess")) {

			model.addAttribute("validationMessage", "Reprocess upload File Sucessfully Uploaded ...!");

		}  else  if (response.equals("ReversalSucess")) {

			model.addAttribute("validationMessage", "Reprocess upload File Sucessfully Uploaded ...!");

		} 

		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "COIReprocessReversalPage";
	}

}

