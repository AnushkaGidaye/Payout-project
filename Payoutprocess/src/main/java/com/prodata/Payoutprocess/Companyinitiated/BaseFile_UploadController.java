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
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Controller
@RequestMapping("/uploadBaseFile")
public class BaseFile_UploadController {

	@Autowired
	ApplicationContext context;

	@Autowired
	BaseFileUploadRepo baseFileUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='Y'");

		List<String> uploadList = baseFileUploadRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
		m.addAttribute("marqueCount", marqueCount);

		return "BaseFile";

	}
	

	@PostMapping("/uploadFile")
	public String uploadFile(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles,@RequestParam(value = "boSheet", required = false) String boSheet, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessageass", "Please Select File");

		}

		UploadProcessor fileProcessor = null;

		if ("Basic D".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(BasicD_Upload.class);

//		} else if ("Epm File-180".equalsIgnoreCase(dropdownfiles)) {
//
//			fileProcessor = context.getBean(EpmFile_180_Upload.class);

		}
		else if ("Email File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EmailFileTest_Upload.class);

		}
		
		else if ("Gl Query".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(GlQuery_Upload.class);

		}

		else if ("Payin Payout File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PayinPayout_Upload.class);

		} else if ("Payout File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(MainBaseFile_Upload.class);

		} else if ("Payout FileT30".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(MainBaseFile30Upload.class);

		} else if ("OneRs Cordys File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Oners_Upload.class);

		} else if ("Epm File-04".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EpmFile_04_Upload.class);

		} else if ("Epm File-01".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EpmFile_01_Upload.class);

		} else if ("NM_Code File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NMCodeFile_Upload.class);

		} else if ("Basic D T01".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(basicDuploadT1.class);

		} else if ("Epm File-30".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EpmFile_30_Upload.class);

		} else if ("Basic D T30".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(BasicD_UploadT30.class);

		} else if ("Basic D T04".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(BasicD_UploadT04.class);

		}else if ("Gl Query T30".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(GlQuery_UploadT30.class);

		}else if ("Gl Query T04".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(GlQuery_UploadT04.class);

		}else if ("Gl Query T01".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(GlQuery_UploadT01.class);

		} else if ("Payin Payout File T30".equalsIgnoreCase(dropdownfiles)) {
			
//			 if (!"Y".equalsIgnoreCase(boSheet)) {
//				 
//				 model.addAttribute("notvalidationMessageass",
//			                "Please select YES for Paste BO 2nd Sheet");
//			 }

			fileProcessor = context.getBean(PayinPayout_UploadT30.class);

		} else if ("Payin Payout File T04".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PayinPayout_UploadT04.class);

		} else if ("Payin Payout File T01".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PayinPayout_UploadT01.class);

		} else if ("Epm File-90".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(EpmFile_90_Upload.class);

		} else if ("Basic D T90".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(BasicD_UploadT90.class);

		} else if ("Gl Query T90".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(GlQuery_UploadT90.class);

		} else if ("Payin Payout File T90".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PayinPayout_UploadT90.class);

		} else if ("Mandate Attach".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Mandate_Detachment_Upload.class);

		} else if ("Mandate Attachment T90".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Mandate_AttachmentT90_Upload.class);

		} else if ("T90 Mandate Attachment BKP Remark".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Mandate_Attach_UploadT90.class);

		}

		else if ("Mandate Attach BKP Remark".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Mandate_DetachmentBKPRemark_Upload.class);

		}

		else if ("IPRU Name Mismatch Confirmation".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(IPRU_Name_Mismatch_Confirmation.class);

		} else if ("Detachment Done".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(DetachmentDoneUploadCon.class);

		} else if ("T90 Detachment Done".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(DetachmentDoneUploadConT90.class);

		}

		else if ("Repat Confirmation".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RepatConfirmationUploadController.class);
		}
		else if ("RepatTeamT180Confirmation".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(RepatTeamT180ConfirmationUpl.class);
		}else if ("Mandate Detachment Format Remark".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(MandateDetachmentRemarkUpl.class);
		}else if ("Mandate Deatchment Apporval".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(MandateDeatchmentApporvalCont.class);
		}else if ("Name Mimsatch Apporval".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NameMimsatchApporvalUpl.class);
		}

		else {

			model.addAttribute("notvalidationMessageass", "Plase Select Dropdown");

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("failed")) {

			model.addAttribute("notvalidationMessageass", "Please Select Correct File");

		} else if (response.equals("bascid sucess")) {

			model.addAttribute("validationMessageass", "BasicD File Sucessfully Uploaded");

		}else if (response.equals("bascidT30 sucess")) {

			model.addAttribute("validationMessageass", "BasicD T30 File Sucessfully Uploaded");

		}else if (response.equals("bascid04 sucess")) {

			model.addAttribute("validationMessageass", "BasicD T04 File Sucessfully Uploaded");

		}

		else if (response.equals("emp sucess")) {

			model.addAttribute("validationMessageass", "EMP File Sucessfully Uploaded");

		}else if (response.equals("emp04 sucess")) {

			model.addAttribute("validationMessageass", "EMP04 File Sucessfully Uploaded");

		} else if (response.equals("NameMissMatch T180 sucess")) {

			model.addAttribute("validationMessageass", "Name Mismatch File Sucessfully Uploaded");

		} else if (response.equals("glquery sucess")) {

			model.addAttribute("validationMessageass", "Gl Query File Sucessfully Uploaded");

		} else if (response.equals("glquery T30 sucess")) {

			model.addAttribute("validationMessageass", "Gl Query T30 File Sucessfully Uploaded");

		}else if (response.equals("glquery T30 sucess")) {

			model.addAttribute("validationMessageass", "Gl Query T30 File Sucessfully Uploaded");

		}else if (response.equals("glquery T01 sucess")) {

			model.addAttribute("validationMessageass", "Gl Query T01 File Sucessfully Uploaded");

		} else if (response.equals("glquery T90 sucess")) {

			model.addAttribute("validationMessageass", "Gl Query T90 File Sucessfully Uploaded");

		} else if (response.equals("payoutpayin sucess")) {

			model.addAttribute("validationMessageass", "Payout_Payin File Sucessfully Uploaded");

		} else if (response.equals("payoutpayin T01 sucess")) {

			model.addAttribute("validationMessageass", "Payout_Payin T01 File Sucessfully Uploaded");

		}

		else if (response.equals("payoutpayin T30 sucess")) {

			model.addAttribute("validationMessageass", "Payout_Payin T30 File Sucessfully Uploaded");

		}
		else if (response.equals("payoutpayinT04 sucess")) {

			model.addAttribute("validationMessageass", "Payout_Payin T04 File Sucessfully Uploaded");

		} 
		else if (response.equals("payoutpayin T90 sucess")) {

			model.addAttribute("validationMessageass", "Payout_Payin T90 File Sucessfully Uploaded");

		} else if (response.equals("payout sucess")) {

			model.addAttribute("validationMessageass", "Payout File Sucessfully Uploaded");

		} else if (response.equals("payout30 sucess")) {

			model.addAttribute("validationMessageass", "PayoutT30 File Sucessfully Uploaded");

		} else if (response.equals("onersfile sucess")) {

			model.addAttribute("validationMessageass", "OneRs File Sucessfully Uploaded");

		} else if (response.equals("NMCodesucess")) {

			model.addAttribute("validationMessageass", "NM Code File Sucessfully Uploaded");

		} else if (response.equals("BasicDEpm")) {

			model.addAttribute("validationMessageass", "Basic D Epm File Sucessfully Uploaded");

		} else if (response.equals("successRepat")) {

			model.addAttribute("validationMessageass", "Repat Confirmation File Sucessfully Uploaded");

		} else if (response.equals("Detachment sucess")) {

			model.addAttribute("validationMessageass", "Detachment File Sucessfully Uploaded");

		}

		else if (response.equals("successDetachT90")) {

			model.addAttribute("validationMessageass", "T90 Detachment File Sucessfully Uploaded");

		}

		else if (response.equals("Attachment sucess")) {

			model.addAttribute("validationMessageass", "Attachment T90 File Sucessfully Uploaded");

		} else if (response.equals("Attach T90 success")) {

			model.addAttribute("validationMessageass", "Attachment T90 File Sucessfully Uploaded");

		}else if (response.equals("successRepatT180")) {

			model.addAttribute("validationMessageass", "RepatTeamT180Confirmation File Sucessfully Uploaded");

		}else if (response.equals("successMandateDetachmentT180")) {

			model.addAttribute("validationMessageass", "Mandate Detachment Format Remark File Sucessfully Uploaded");

		}else if (response.equals("successMandDeatApp")) {

			model.addAttribute("validationMessageass", "Mandate Deatchment Apporval File Sucessfully Uploaded");

		}else if (response.equals("successNameMismatchApp")) {

			model.addAttribute("validationMessageass", "Name Mimsatch Apporval File Sucessfully Uploaded");

		}

		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessageass", "Please Check File and Column");

		}

		List<String> uploadList = baseFileUploadRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
		model.addAttribute("marqueCount", marqueCount);

		return "BaseFile";
	}

}
