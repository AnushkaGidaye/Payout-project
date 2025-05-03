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

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.ClientMergerUploadServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ClientMergerRepo;

@Controller
@RequestMapping("/UploadClientMergerFile")
public class ClientMergerUploadFilesController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ClientMergerRepo clientMergerRepo;

	@Autowired
	ClientMergerUploadServiceImpl clientMergerUploadServiceImpl;
	
	@Autowired
	ApplicationContext context;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "ClientMergerActivity";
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

		if ("Conso Raw base file Data".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ConsoRawbasefileDataUpload.class);

		} else if ("Conso Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ClientMergerConsoReportUpload.class);

		} else if ("Copy of Base".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ClientMergerCopyOfBaseUpload.class);

		} else if ("GCB conso".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ClientMergerGCBConsoUpload.class);

		} else if ("GCB Conso payout".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ClientMergerGCBConsoPayoutUpload.class);

		} else if ("GL regster Query".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(GLregsterQueryUploadClientMerger.class);

		}else if ("client id again Policy no".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ClientidagainPolicynoClientMerger.class);

		}else if ("Base II Consolidated Data_V2".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(BaseIIConsolidatedData_V2ClientMerger.class);

		}


		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "COI_MisPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("ConsoRawbasefileDataSuccess")) {

			model.addAttribute("validationMessage", "Conso Rawbase File DataSucessfully Uploaded ...!");

		} else if (response.equals("ConsoReportSuccess")) {

			model.addAttribute("validationMessage", "Conso Report Sucessfully Uploaded ...!");

		} else if (response.equals("CopyOfBaseSuccess")) {

			model.addAttribute("validationMessage", "Copy of Base File Sucessfully Uploaded ...!");

		} else if (response.equals("GCBconsoSuccess")) {

			model.addAttribute("validationMessage", "GCB Conso File Sucessfully Uploaded ...!");
		} else if (response.equals("GCBPayoutsucess")) {

			model.addAttribute("validationMessage", "GCB Payout File Sucessfully Uploaded ...!");

		} else if (response.equals("glquery sucess")) {

			model.addAttribute("validationMessage", "Gl Register File Sucessfully Uploaded ...!");

		}
		else if (response.equals("epmclientmergersuccess")) {

			model.addAttribute("validationMessage", "Client Id Against Policy No Sucessfully Uploaded ...!");

		}
		else if (response.equals("BaseIIConsolidatedData_V2success")) {

			model.addAttribute("validationMessage", "Base II Consolidated Data_V2 Sucessfully Uploaded ...!");

		}

		

		List<String> uploadList = clientMergerRepo.fetchFileName();
		model.addAttribute("uploadList", uploadList);

		return "ClientMergerActivity";
	}
	
	
	@PostMapping("/upldisSpoolFile")
	public String upldisSpool6PmFile(Model m, @RequestParam("disVal") String disVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (disVal.contains("disVal")) {

			int i;
			i = clientMergerUploadServiceImpl.uplDisSpool();

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_ClientMergerdisbursalspool] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			jdbctemplate.update("update [payout].[dbo].[tbl_ClientMergerdisbursalspool] set upl_name = '" + userName + "'");
			if (i == 1) {
		
				m.addAttribute("validationMessage", "ClientMerger Disbursal Spool File  uploaded sucessfully");
			
			}else {
				m.addAttribute("validationMessage", "ClientMerger Disbursal Spool File  uploaded Unsucessfully");
			}

		}

		return "ClientMergerActivity";
	}


}
