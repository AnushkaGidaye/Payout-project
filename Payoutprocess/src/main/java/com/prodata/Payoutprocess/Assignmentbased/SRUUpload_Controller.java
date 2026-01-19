package com.prodata.Payoutprocess.Assignmentbased;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.repo.SruUploadRepo;

@Controller
@RequestMapping("/UploadSruFiles")
public class SRUUpload_Controller {

	@Autowired
	ApplicationContext context;

	@Autowired
	SruUploadRepo sruUploadRepo;

	@PostMapping("/uploadFiles")
	public String uploadfileassignment(@RequestParam("file") MultipartFile file, Model model, HttpSession s,
			@RequestParam("dropdownfiles") String dropdownfiles) throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
		}

		UploadProcessor fileProcessor = null;

		if ("Assignment Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(SRUMaterFile_Upload.class);
			// System.out.println("file name " + dropdownfiles );

		} else if ("Re1RepositoryMIS".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(OneRsSruFile_Upload.class);

		} else if ("Bo Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(SRUBo_Upload.class);

		} else if ("Payment Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Pay_Mandate_CrRemark_Upload.class);

		} else if ("Mail Case Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EmailCase_Upload.class);

		} else if ("PRN Upload".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PRN_Upload_SRU.class);

		} else if ("NM code File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NMCodeFile_Upload_SRU.class);

		} else {

			model.addAttribute("notvalidationMessageass", "Please Check File Name");
		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("failed")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

			model.addAttribute("notvalidationMessageass", "Please Select Correct File ...!");

		}

		// ------------------- Added -------------------
		String response1 = fileProcessor.processFile(file, s);

		// If success => update uploaded flag so dropdown hides this file
		if (!response1.equals("failed") && !response1.equals("column")) {
			sruUploadRepo.updateUploadedFlag(dropdownfiles);
		}
		// --------------------------------------------------------------

		if (response.equals("Sru sucess")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

			List<SruModel> l = sruUploadRepo.sruFileCount();
			model.addAttribute("listOfCount", l);

			model.addAttribute("validationMessageass", "Assignment Report File Sucessfully Uploaded ...!");

		} else if (response.equals("oners sucess")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

			List<SruModel> l = sruUploadRepo.sruFileCount();
			model.addAttribute("listOfCount", l);

			model.addAttribute("validationMessageass", "File Sucessfully Uploaded ...!");

		}
		// ----- changes -----

		else if (response.equals("payoutcollection sucess")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

//		List<SruModel> l = new ArrayList<SruModel>();
//
//		l = sruUploadRepo.sruFileCount();

			List<SruModel> l = sruUploadRepo.sruFileCount();

			model.addAttribute("listOfCount", l);

			model.addAttribute("validationMessageass", "BO REPORT File Sucessfully Uploaded ...!");

		} else if (response.equals("filesucess")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

//		List<SruModel> l = new ArrayList<SruModel>();
//        
//		l = sruUploadRepo.sruFileCount();

			List<SruModel> l = sruUploadRepo.sruFileCount();

			model.addAttribute("listOfCount", l);

			model.addAttribute("validationMessageass", "Mail Cases File Sucessfully Uploaded ...!");

		} else if (response.equals("paymandate sucess")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

//		List<SruModel> l = new ArrayList<SruModel>();
//
//		l = sruUploadRepo.sruFileCount();

			List<SruModel> l = sruUploadRepo.sruFileCount();

			model.addAttribute("listOfCount", l);

			model.addAttribute("validationMessageass", "Payment Report File Sucessfully Uploaded ...!");

		} else if (response.equals("onersfile sucess")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

//		List<SruModel> l = new ArrayList<SruModel>();
//
//		l = sruUploadRepo.sruFileCount();

			List<SruModel> l = sruUploadRepo.sruFileCount();

			model.addAttribute("listOfCount", l);

			model.addAttribute("validationMessageass", "RE1 MIS File Sucessfully Uploaded ...!");

		}

		else if (response.equals("PRNfilesucess")) {

			model.addAttribute("validationMessageass", "PRN File Sucessfully Uploaded ...!");

		} else if (response.equals("NMCodeFilesucess")) {

			model.addAttribute("validationMessageass", "NM code File Sucessfully Uploaded ...!");

		}
		// --------------------------------------------------------------------------------------------------------

		else if (response.equals("column")) {

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			model.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

//        List<SruModel> l = new ArrayList<SruModel>();
//
//		l = sruUploadRepo.sruFileCount(); 

			List<SruModel> l = sruUploadRepo.sruFileCount();
			model.addAttribute("listOfCount", l);

			model.addAttribute("notvalidationMessageass", "Please Check File and Column");

		}

		// fetch updated dropdown list
		List<String> uploadList = sruUploadRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		return "SruPage";
	}
}
