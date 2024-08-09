package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Companyinitiated.BankFunSelfFundExport;
import com.prodata.Payoutprocess.Companyinitiated.ClientMargerBoController;
import com.prodata.Payoutprocess.Companyinitiated.ClientMargerExport;
import com.prodata.Payoutprocess.Companyinitiated.CoIniContractBoUpload;
import com.prodata.Payoutprocess.Companyinitiated.CoIniMISExport;
import com.prodata.Payoutprocess.Companyinitiated.CoIniReversalUploadContro;
import com.prodata.Payoutprocess.Companyinitiated.GLRegisterSFBFUploadController;
import com.prodata.Payoutprocess.Service.CoInitedService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.CoInitedServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Controller
@RequestMapping("/Comapny")
public class CoInitiedMISController {

	@Autowired
	ApplicationContext context;

	@Autowired
	CoInitedRepo CoRepo;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	CoInitedService coInitedService;

	@Autowired
	CoInitedServiceImpl coInitedServiceImpl;

	@GetMapping("/coIniPage")
	public String coIniPage(Model m) {

		List<String> uploadList = CoRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "CoInitiatedPage";

	}

	@GetMapping("/exportfileName")
	public String exportfile(Model m) {

		List<String> downloadfile = CoRepo.exportFetchFileName();
		m.addAttribute("downloadfile", downloadfile);
		return "CoInitiatedPage";
	}

	@GetMapping("/executeQuery")
	public String executeQuery() {
		CoRepo.executquery();
		return "CoInitiatedPage";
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

		// System.out.println("file " + dropdownfiles);

		if ("Base File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoinitBasefileController.class);

		} else if ("Product Code".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoiniProductController.class);

		} else if ("CPD_ELE".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoInitiCPDELEController.class);

		} else if ("ContractBo".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoIniContractBoUpload.class);

		} else if ("Reversal cases".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CoIniReversalUploadContro.class);

		} else if ("ClientMargerBo".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ClientMargerBoController.class);

		} else if ("GL regster Query".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(GLRegisterSFBFUploadController.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ReprocessReversalPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("BaseSucess")) {

			model.addAttribute("validationMessage", "Base File  Sucessfully Uploaded ...!");

		} else if (response.equals("ProSucess")) {

			model.addAttribute("validationMessage", "Product Code File Sucessfully Uploaded ...!");

		} else if (response.equals("CPDSucess")) {

			model.addAttribute("validationMessage", "CPD ELE File Sucessfully Uploaded ...!");

		} else if (response.equals("BoSucess")) {

			model.addAttribute("validationMessage", "Contract Bo File Sucessfully Uploaded ...!");

		} else if (response.equals("RevSucess")) {

			model.addAttribute("validationMessage", "Reversal Reprocess File Sucessfully Uploaded ...!");

		} else if (response.equals("clientMargerBoSucess")) {

			model.addAttribute("validationMessage", "ClientMargerBo File Sucessfully Uploaded ...!");

		} else if (response.equals("rgisterBoSucess")) {

			model.addAttribute("validationMessage", "GL regster Query File Sucessfully Uploaded ...!");

		}

		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "CoInitiatedPage";
	}

	@PostMapping("/uplsampling")
	public String uplsampling(Model m, @RequestParam("coinidisbtn") String coinidisbtn, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (coinidisbtn.contains("coinidisbtn")) {

			int i;
			i = coInitedServiceImpl.uplSamplingStatus();

			jdbcTemplate.update("Truncate table [payout].[dbo].[tbl_coiniSamplingStatus]");

			jdbcTemplate.update(
					"update [payout].[dbo].[tbl_coiniSamplingStatus] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			jdbcTemplate.update("update [payout].[dbo].[tbl_coiniSamplingStatus] set upl_name = '" + userName + "'");

			if (i == 1) {
				m.addAttribute("validationMessageass", "Sampling Status  File Uploaded Sucessfully ...");
			} else {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}
		}
		return "CoInitiatedPage";

	}

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("conInidropdown") String conInidropdown,
			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			HttpSession s) throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;

			if ("CoInitiatedMIS".equalsIgnoreCase(conInidropdown)) {

				export = context.getBean(CoIniMISExport.class);

			} else if ("Client Merger".equalsIgnoreCase(conInidropdown)) {

				export = context.getBean(ClientMargerExport.class);

			} else if ("ExportBFSF".equalsIgnoreCase(conInidropdown)) {
				
				export = context.getBean(BankFunSelfFundExport.class);
				
			}

			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;
	}

}
