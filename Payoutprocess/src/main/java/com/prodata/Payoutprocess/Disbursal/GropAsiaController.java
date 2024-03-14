package com.prodata.Payoutprocess.Disbursal;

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
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Controller
@RequestMapping("/GroupAsia")
public class GropAsiaController {

	@Autowired
	GroupAsiaRepo groupAsiaRepo;

	@Autowired
	ApplicationContext context;

	@GetMapping("/groupAsiaPage")
	public String gropAsia(Model m) {

		List<String> uploadList = groupAsiaRepo.fetchFileName();

		m.addAttribute("uploadList", uploadList);
		return "GroupAsia";
	}

	@GetMapping("exportfile")
	public String exportfile(Model m) {

		List<String> downloadfile = groupAsiaRepo.exportFileName();
		m.addAttribute("downloadfile", downloadfile);

		return "GroupAsia";
	}
	
	@GetMapping("excuteQuery")
	public String excuteQuery() {

		groupAsiaRepo.executequery();
		return "GroupAsia";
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

		if ("Bo_Master code".equalsIgnoreCase(dropdownfiles)) { 
			fileProcessor = context.getBean(BoMasterCodeGroupAsiaCont.class);

		} else if ("GPAYPF Spool".equalsIgnoreCase(dropdownfiles)) {   //not done
			fileProcessor = context.getBean(GroupAsiaGPAYPFSpoolController.class);

		} else if ("Group Asia discrepancy".equalsIgnoreCase(dropdownfiles)) { 
			fileProcessor = context.getBean(GroupAsiaDiscrpancyController.class);

		} else if ("IPL Report".equalsIgnoreCase(dropdownfiles.trim())) { 
			fileProcessor = context.getBean(GroupAsiaIPLController.class);

		} else if ("Master Checklist".equalsIgnoreCase(dropdownfiles.trim())) { //not upload proper 

			fileProcessor = context.getBean(GroupAsiaMasterChecklist.class);

		} else if ("Need to check Master code".equalsIgnoreCase(dropdownfiles.trim())) { //done

			fileProcessor = context.getBean(GroupAsiaNeedCheckMasterCode.class);

		} else if ("Re1RepositoryMIS".equalsIgnoreCase(dropdownfiles.trim())) {  // done 

			fileProcessor = context.getBean(ReOneRepoMisGroupAsiaCont.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "GroupAsia";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("Bosucess")) {

			model.addAttribute("validationMessage", "Bo_Master code File Sucessfully Uploaded ...!");

		} else if (response.equals("sucessspool")) {

			model.addAttribute("validationMessage", "GPAYPF Spool File Sucessfully Uploaded ...!");

		} else if (response.equals("SucessDisc")) {

			model.addAttribute("validationMessage", "Group Asia -discrepancy File Sucessfully Uploaded ...!");

		} else if (response.equals("SucessIPL")) {

			model.addAttribute("validationMessage", "IPL Report File Sucessfully Uploaded ...!");

		}
		 else if (response.equals("SucessMaster")) {

				model.addAttribute("validationMessage", "Master Checklist File Sucessfully Uploaded ...!");

			}else if (response.equals("SucessReOne")) {

			model.addAttribute("validationMessage", "Re1RepositoryMIS File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "GroupAsia";
	}

}
