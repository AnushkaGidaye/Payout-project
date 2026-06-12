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
@RequestMapping("/annuityupload")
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

		System.out.println("🔥 Controller HIT");

		System.out.println("Selected Dropdown: " + dropdownfiles);

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {

			model.addAttribute("notvalidationMessageass", "Please Select File");

			List<String> uploadList = annuityRepo.fetchFileName();
			model.addAttribute("uploadList", uploadList);

			return "Annuity";
		}

		UploadProcessor fileProcessor = null;

		// ================= BASIC D =================

		if ("Basic D".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Annuity_BasicD_Upload.class);

		}

		// ================= EPM FILE =================

		else if ("EPM Annuity File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Annuity_EPM_Upload.class);

		}

		// ================= GL QUERY =================

		else if ("Gl Query".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Annuity_GlQuery_Upload.class);

		}

		// ================= BASE FILE =================

		else if ("Annuity Base file".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Annuity_Base_file_Upload.class);

		}

		// ================= IA FILE =================

		else if ("IA Payout Quary".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Annuity_IA_Payout_Upload.class);

		}

		// ================= 0430 FILE =================

		else if ("Annuity_0430_upload".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Annuity_0430_upload.class);

		}

		// ================= CALL DETAILS FILE =================

//		else if ("Annuity_Morning_Spool".equalsIgnoreCase(dropdownfiles)) {
//
//			fileProcessor = context.getBean(Annuity_0930_upload.class);
//
//		}

		// ================= INVALID DROPDOWN =================

		else {

			model.addAttribute("notvalidationMessageass", "Please Select Dropdown");

			List<String> uploadList = annuityRepo.fetchFileName();
			model.addAttribute("uploadList", uploadList);

			return "Annuity";
		}

		// ================= NULL CHECK =================

		if (fileProcessor == null) {

			model.addAttribute("notvalidationMessageass", "File Processor Not Found");

			List<String> uploadList = annuityRepo.fetchFileName();
			model.addAttribute("uploadList", uploadList);

			return "Annuity";
		}

		// ================= PROCESS FILE =================

		String response = fileProcessor.processFile(file, s);

		// ================= RESPONSE =================

		if (response.equals("failed")) {

			model.addAttribute("notvalidationMessageass", "Please Select Correct File");

		}

		else if (response.equals("bascid sucess")) {

			model.addAttribute("validationMessageass", "BasicD File Successfully Uploaded");

		}

		else if (response.equals("emp sucess")) {

			model.addAttribute("validationMessageass", "EMP File Successfully Uploaded");

		}

		else if (response.equals("glquery sucess")) {

			model.addAttribute("validationMessageass", "GL Query File Successfully Uploaded");

		}

		else if (response.equals("payoutpayin sucess")) {

			model.addAttribute("validationMessageass", "Payout Payin File Successfully Uploaded");

		}

		else if (response.equals("annuity sucess")) {

			model.addAttribute("validationMessageass", "Annuity File Successfully Uploaded");

		}

		else if (response.equals("IA sucess")) {

			model.addAttribute("validationMessageass", "IA File Successfully Uploaded");

		}

		else if (response.equals("Annuity Base File sucess")) {

			model.addAttribute("validationMessageass", "Annuity Base File Successfully Uploaded");

		}

		else if (response.equals("0430 sucess")) {

			model.addAttribute("validationMessageass", "Annuity Spool File Successfully Uploaded");

		}
		
//		else if (response.equals("0930 sucess")) {
//
//			model.addAttribute("validationMessageass", "Annuity Spool File Successfully Uploaded");
//
//		}


		else if (response.equals("CallDetails sucess")) {

			model.addAttribute("validationMessageass", "Annuity Call Details File Successfully Uploaded");

		}

//		else if (response.equals("sucess")) {
//
//			model.addAttribute("validationMessageass", "Annuity EPM File Successfully Uploaded");
//
//		}

		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessageass", "Please Check File and Column");

		}

		List<String> uploadList = annuityRepo.fetchFileName();

		model.addAttribute("uploadList", uploadList);

		return "Annuity";
	}

	// =========================================================
	// ANNUITY CALL DETAILS UPLOAD
	// =========================================================

	@PostMapping("/uplAnnuityCallDetails")
	public String uplAnnuityCallDetails(Model m, @RequestParam("annuitycall") String annuitycall, HttpSession s) {

		// ===== GET USER =====

		UserModel user = (UserModel) s.getAttribute("user");

		String userName = "";

		if (user != null) {

			userName = user.getEmpid();
		}

		System.out.println("===== START =====");

		// ===== VALIDATION =====

		if (annuitycall != null && annuitycall.contains("annuitycall")) {

			System.out.println("===== INSIDE =====");

			int i = annuityServicesImpl.uplAnnuityCallDetails();

			// ===== UPDATE DATE =====

			jdbctemplate.update(

					"UPDATE [payout].[dbo].[Annuity_CallDetails_Temp] SET [upldate] = CAST(GETDATE() AS DATE) WHERE [upldate] IS NULL"

			);

			// ===== UPDATE USER NAME =====

			jdbctemplate.update(

					"UPDATE [payout].[dbo].[Annuity_CallDetails_Temp] SET [uplname] = ? WHERE [uplname] IS NULL",

					userName

			);

			// ===== SUCCESS / FAILED MESSAGE =====

			if (i == 1) {

				m.addAttribute(

						"validationMessage",

						"Annuity Call Details File Uploaded Successfully"

				);

			}

			else  {

				m.addAttribute(

						"validationMessage",

						"Annuity Call Details File Not Uploaded Successfully"

				);
			}
		}
			
			else {

				m.addAttribute(

						"validationMessage",

						"Invalid Request"

				);
			}

	

	

		System.out.println("===== END =====");

		return "Annuity";
		
		
	} 
	
	
		// SAMPLING CONSO
		// =========================================================

	@PostMapping("/uplSamplingConso")
	public String uplChequeDisbursal(Model m, @RequestParam("cheqdis") String cheqdis, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");

		String userName = user.getEmpid();

		if (cheqdis.contains("cheqdis")) {

			int i;

			i = annuityServicesImpl.upldischeq();

			jdbctemplate.update("update [payout].[dbo].[AnnuitySamplingConso] " + "set [upl_date] = "
					+ "(SELECT CAST(GETDATE() AS Date)) " + "where [upl_date] is null");

			jdbctemplate.update("update [payout].[dbo].[AnnuitySamplingConso] " + "set upl_name = '" + userName + "'");

			jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] " + "set flag = 'N' "
					+ "where fileName = 'CHQ NAME CHKEICNG Status'");

			if (i == 1) {

				m.addAttribute("validationMessage", "Annuity Sampling Conso File uploaded successfully");

			}

			else {

				m.addAttribute("validationMessage", "Annuity Sampling Conso File uploaded unsuccessfully");
			}

		}

		return "Annuity";
	}
}