package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.CoiMisRepo;

@Controller
@RequestMapping("/UploadCoiMisFile")
public class CoiMisUplController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	CoiMisRepo coiMisRepo;

	@Autowired
	ApplicationContext context;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "COI_MisPage";
	}

	@PostMapping("/uploadFile")
	public String freelookreupload(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		if ("CPD File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CoiMisCpdEleUpload.class);

		} else if ("GL regster Query".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CoiMisGlQueryUpload.class);

		} else if ("Annuity Base file".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CoiMisAnnuityBasefileUpload.class);

		} else if ("Reversal Reprocess".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CoiMisReversalReprocessUpload.class);

		} else if ("Cordys Spool".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CoiMisCordyfileUpload.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "COI_MisPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("cpdEleSuccess")) {

			model.addAttribute("validationMessage", "CPD ELE Sucessfully Uploaded ...!");

		} else if (response.equals("glquery sucess")) {

			model.addAttribute("validationMessage", "Gl Register File Sucessfully Uploaded ...!");

		}

		else if (response.equals("baseFileAnnuitySuccess")) {

			model.addAttribute("validationMessage", "Annuity Base File Sucessfully Uploaded ...!");

		}
		else if (response.equals("CordysSpoolSuccess")) {

			model.addAttribute("validationMessage", "Cordys Spool File Sucessfully Uploaded ...!");

		}

		else if (response.equals("reversalSuccess")) {

			model.addAttribute("validationMessage", "Reversal File Sucessfully Uploaded ...!");

		}

		List<String> uploadList = coiMisRepo.fetchuploadName();
		model.addAttribute("uploadList", uploadList);

		return "COI_MisPage";
	}

}
