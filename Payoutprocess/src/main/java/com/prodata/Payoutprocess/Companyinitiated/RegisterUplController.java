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
import com.prodata.Payoutprocess.collectionDetailsRepo.CollectionFileUpload;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.RegisterRepo;

@Controller
@RequestMapping("/UploadRegisterFile")
public class RegisterUplController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	RegisterRepo registerRepo;
	
	@Autowired
	RegisterCOIBaseFileUpload registerCOIBaseFileUpload;
	
	@Autowired
	ApplicationContext context;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "COI_RegisterPage";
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
		FileProcessor fileP= null;

		if ("Cheque Reprocessing MIS".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterChequeReprocessingMISUpload.class);

		}else if ("Basic D".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterBasic_DUpload.class);

		} else if ("GL regster Query".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterGLregsterQueryUpload.class);

		}  else if ("IPL".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterIPLUpload.class);

		} 
//		else if ("COI Base File".equalsIgnoreCase(dropdownfiles)) {
//
//			fileP = context.getBean(RegisterCOIBaseFileUpload.class);
//
//		} 
		else if ("Register Status".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterStatusUpload.class);

		} else if ("Legal MIS".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterLegalMISUpload.class);

		} 
//		else if ("TOF".equalsIgnoreCase(dropdownfiles)) {
//
//			fileProcessor = context.getBean(RegisterTOFUpload.class);
//
//		} 
		else if ("Register Mail".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RegisterUpload.class);

		} else if ("Register Ageing".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NewRegisterController.class);

		}
		 
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "COI_RegisterPage";

		}

		String response = fileProcessor.processFile(file, s);
 
		

		if (response.equals("ChequeReprocessingMISsucess")) {

			model.addAttribute("validationMessage", "Cheque Reprocessing MIS Sucessfully Uploaded ...!");

		} else if (response.equals("bascid sucess")) {

			model.addAttribute("validationMessage", "Basic D File Sucessfully Uploaded ...!");

		} else if (response.equals("glquery sucess")) {

			model.addAttribute("validationMessage", "glquery Sucessfully Uploaded ...!");

		} else if (response.equals("RegisterStatussucess")) {

			model.addAttribute("validationMessage", "Register Status Sucessfully Uploaded ...!");

		} 
		else if (response.equals("Base File sucess")) {

			model.addAttribute("validationMessage", "COI Base File Sucessfully Uploaded ...!");

		} 

		else if (response.equals("LegalStatussucess")) {

			model.addAttribute("validationMessage", "Legal MIS Sucessfully Uploaded ...!");

		} 
		else if (response.equals("TOFStatussucess")) {

			model.addAttribute("validationMessage", "TOF File Sucessfully Uploaded ...!");

		} 

		else if (response.equals("sucessIPLFile")) {

			model.addAttribute("validationMessage", "IPL File Sucessfully Uploaded ...!");

		} else if (response.equals("Agingsucess")) {

			model.addAttribute("validationMessage", "Register Ageing File Sucessfully Uploaded ...!");

		} 

		else if (response.equals("Registermailsucess")) {

			model.addAttribute("validationMessage", "Register Mail File Sucessfully Uploaded ...!");

		} 
		List<String> uploadList = registerRepo.fetchuploadName();
		model.addAttribute("uploadList", uploadList);

		return "COI_RegisterPage";
	}

 
	
	
	@PostMapping("/uplCOIBaseFile")
	public String uplCOIBaseFile(Model m, @RequestParam("COIBaseFile") String COIBaseFilebtn, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (COIBaseFilebtn.contains("COIBaseFilebtn")) {

			int i;
			i = registerCOIBaseFileUpload.uplCOIBaseFile();

		 
			if (i == 1) {
				m.addAttribute("validationMessage", "COI Base File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "COI Base File not uploaded sucessfully !!!!");
			}

		}
		List<String> uploadList = registerRepo.fetchuploadName();
		m.addAttribute("uploadList", uploadList);

		return "COI_RegisterPage";
	}
	
	
	@PostMapping("/uplEpmCallLogFile")
	public String uplEpmCallLogFile(Model m, @RequestParam("EpmCallLogFile") String EpmCallLogFile, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (EpmCallLogFile.contains("EpmCallLogFile")) {

			int i;
			i = registerCOIBaseFileUpload.uplEpmCallLogFile();

		 
			if (i == 1) {
				m.addAttribute("validationMessage", "Epm Call Log File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "Epm Call Log not uploaded sucessfully !!!!");
			}

		}

		List<String> uploadList = registerRepo.fetchuploadName();
		m.addAttribute("uploadList", uploadList);
		return "COI_RegisterPage";
	}
	
	@PostMapping("/uplSamplingStatusConso")
	public String uplSamplingStatusConso(Model m, @RequestParam("SamplingStatusConso") String SamplingStatusConso, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (SamplingStatusConso.contains("SamplingStatusConso")) {

			int i;
			i = registerCOIBaseFileUpload.uplSamplingStatusConso();

		 
			if (i == 1) {
				m.addAttribute("validationMessage", "Sampling Status Conso File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "Sampling Status Conso not uploaded sucessfully !!!!");
			}

		}
		List<String> uploadList = registerRepo.fetchuploadName();
		m.addAttribute("uploadList", uploadList);
		
		return "COI_RegisterPage";
	}
	@PostMapping("/uplRegisterTOF")
	public String uplRegisterTOF(Model m, @RequestParam("RegisterTOF") String RegisterTOF, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (RegisterTOF.contains("RegisterTOF")) {

			int i;
			i = registerCOIBaseFileUpload.RegisterTOF();

		 
			if (i == 1) {
				m.addAttribute("validationMessage", "TOF File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "TOF File not uploaded sucessfully !!!!");
			}

		}

		List<String> uploadList = registerRepo.fetchuploadName();
		m.addAttribute("uploadList", uploadList);
		return "COI_RegisterPage";
	}
	
	
	@PostMapping("/uplRegisterMIS")
	public String uplRegisterYesData(Model m, @RequestParam("RegisterMIS") String RegisterMIS, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		String oldDate = jdbctemplate.queryForObject("select top(1) upl_date from YesturdayRegisterMasterConsoBKP", String.class);
		
		if (RegisterMIS.contains("RegisterMIS")) {

			int i;
			i = registerCOIBaseFileUpload.RegisterMIS();

			String newDate = jdbctemplate.queryForObject("select top(1)upl_date from YesturdayRegisterMasterConsoBKP", String.class);
			
			if (!newDate.equals(oldDate))  {
				m.addAttribute("validationMessage", "Register MIS File uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessage", "!!!MIS Of Register not uploaded sucessfully !!!!");
			}

		}

		List<String> uploadList = registerRepo.fetchuploadName();
		m.addAttribute("uploadList", uploadList);
		return "COI_RegisterPage";
	}
	
	

	
	
}
