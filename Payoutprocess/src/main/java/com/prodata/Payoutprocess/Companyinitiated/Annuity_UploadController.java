package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.AnnuityServicesImpl;
import com.prodata.Payoutprocess.Service.impl.Annuity_GlQuery_Upload;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.AnnuityRepo;

@Controller
@RequestMapping("/anuuityupload")
public class Annuity_UploadController {

	@Autowired
	AnnuityServicesImpl annuityServicesImpl;
	
	@Autowired
	ApplicationContext context;

	@Autowired
	AnnuityRepo annuityRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag='Y'");
		List<String> uploadList = annuityRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "Annuity";

	}

	@PostMapping("/uploadAnnutyFile")
	public String uploadAnnutyFile(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessageass", "Please Select File");

		}

		UploadProcessor fileProcessor = null;

		if ("Basic D".equalsIgnoreCase(dropdownfiles)) {
 			fileProcessor = context.getBean(Annuity_BasicD_Upload.class);
 		} 

		else if ("EPM Annuity File".equalsIgnoreCase(dropdownfiles)) {
 			fileProcessor = context.getBean(Annuity_EPM_Upload.class);
 		}

		else if ("Gl Query".equalsIgnoreCase(dropdownfiles)) {
 			fileProcessor = context.getBean(Annuity_GlQuery_Upload.class);
 		}
		
		else if ("Annuity Base file".equalsIgnoreCase(dropdownfiles)) {
 			fileProcessor = context.getBean(Annuity_Base_file_Upload.class);
 		}
		else if ("IA Payout Quary".equalsIgnoreCase(dropdownfiles)) {
 			fileProcessor = context.getBean(Annuity_IA_Payout_Upload.class);
 		}
//		else if ("EPM Annuity File".equalsIgnoreCase(dropdownfiles)) {
//
//			fileProcessor = context.getBean(Annuity_FileUpload.class);
//
//		}
		else {

			model.addAttribute("notvalidationMessageass", "Plase Select Dropdown");

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("failed")) {

			model.addAttribute("notvalidationMessageass", "Please Select Correct File");

		} else if (response.equals("bascid sucess")) {

			model.addAttribute("validationMessageass", "BasicD File Sucessfully Uploaded");

		} else if (response.equals("emp sucess")) {

			model.addAttribute("validationMessageass", "EMP File Sucessfully Uploaded");

		} else if (response.equals("glquery sucess")) {

			model.addAttribute("validationMessageass", "Gl Query File Sucessfully Uploaded");

		} else if (response.equals("payoutpayin sucess")) {

			model.addAttribute("validationMessageass", "Payout_Payin File Sucessfully Uploaded");

		} else if (response.equals("annuity sucess")) {

			model.addAttribute("validationMessageass", "Annuity File Sucessfully Uploaded");

		} 
		else if (response.equals("IA sucess")) {

			model.addAttribute("validationMessageass", "IA File Sucessfully Uploaded");

		}
		else if (response.equals("Annuity Base File sucess")) {

			model.addAttribute("validationMessageass", "Annuity Base File Sucessfully Uploaded");

		}
		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessageass", "Please Check File and Column");

		}
		List<String> uploadList = annuityRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);
		return "Annuity";
	}
	
	
	@PostMapping("/uplSamplingConso")
	public String uplChequeDisbursal(Model m,@RequestParam("cheqdis") String cheqdis,HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		
		if(cheqdis.contains("cheqdis")) {
			
			int i;
			i= annuityServicesImpl.upldischeq();
			
			jdbctemplate.update(
					"update [payout].[dbo].[AnnuitySamplingConso] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			jdbctemplate.update("update [payout].[dbo].[AnnuitySamplingConso] set upl_name = '" + userName + "'");
			
			jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag = 'N' where fileName = 'CHQ NAME CHKEICNG Status'");
			
			
			if (i == 1) {
				m.addAttribute("validationMessage", "Annuity Sampling Conso File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Annuity Sampling Conso File uploaded Unsucessfully");
			}
			
		}
			return "Annuity";
		
			
	}
}
