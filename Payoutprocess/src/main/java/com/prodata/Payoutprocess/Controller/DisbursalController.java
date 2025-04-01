package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Cncbased.ElectronicPaymentDataExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.DisbursalServicesImpl;
import com.prodata.Payoutprocess.collectionDetailsRepo.CollectionFileUpload;
import com.prodata.Payoutprocess.model.BaseFileModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.DisbursalRepo;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Controller
@RequestMapping("/disFileUpload")
public class DisbursalController {

	@Autowired
	JdbcTemplate Jdbctemplate;

	@Autowired
	ApplicationContext context;

	@Autowired
	DisbursalServicesImpl disbursalService;


	@Autowired
	FreelookRepo freelookRepo;
	 
	@Autowired
	DisbursalRepo disbursalrepo;

	@GetMapping("/Notepad")
	public String Notepad() {
		return "Notepad";
	}

	@GetMapping("/Disexp")
	public String Disexp() {
		return "DisbursalEXP";

	}

	@GetMapping("/exeQuery")
	public String exeQuery() {

		disbursalrepo.exeQuery();

		return "DisbursalUPL";

	}

	@GetMapping("/upldisbursalfile")
	public String upldisbursalfile(Model m) {

		List<String> listFileName = disbursalrepo.disbursalFileName();
		// System.out.println("listFileName " + listFileName);
		m.addAttribute("listFileName", listFileName);

		return "DisbursalUPL";
	}

	@GetMapping("/seachData")
	public String seachData() {
		return "PRN_LifeCycle";
	}

	@GetMapping("/disbursalsk")
	public String disbursalSK() {
		return "DisbursalSK";
	}

	@PostMapping("/searchData")
	public String searchData(@RequestParam("policyNo") String policyNo, @RequestParam("reqno") String reqno,
			@RequestParam("utrNo") String utrNo, Model m) {

		List<BaseFileModel> listofcase = disbursalrepo.fetchData(policyNo, reqno, utrNo);

		m.addAttribute("listofcase", listofcase);

		return "PRN_LifeCycle";
	}

	@PostMapping("/upldNotepad")
	public String upldNotepad(Model m, RedirectAttributes redirectAttributes, @RequestParam("upload") String upload,
			HttpSession s) throws IOException, SQLException {

		if (upload.equalsIgnoreCase("upload")) {
			// System.out.println("CCcontroller");
			Jdbctemplate.update("truncate table  [payout].[dbo]..[NOTEPAD]");
			Jdbctemplate.update(
					"BULK INSERT [payout].[dbo].[NOTEPAD] FROM '//192.168.6.211/Upload/Notepad-conversion/notpad1.txt' WITH (FIELDTERMINATOR = '\t',  ROWTERMINATOR = '0x0a')");
			Jdbctemplate.update("Delete top(1) from  [payout].[dbo].[NOTEPAD]");
		}

		return "Notepad";

	}

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		String uploadList = "Electronic Payment Data";
		m.addAttribute("uploadList", uploadList);

		return "DisbursalSK";

	}
	
	@GetMapping("/getFile")
	public String  getFile(Model m) {
		
		
		String downloadlist = "Electronic Payment Data Export";
		m.addAttribute("downloadlist", downloadlist);
		return "DisbursalSK";
	}
	

	@PostMapping("/uploadFile")
	public String uploadDisbursalSk(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;
		
		if ("Electronic Payment Data".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ElePaymentDataFileUpload.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "DisbursalSK";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("Elesucess")) {

			model.addAttribute("validationMessage", "Electronic Payment Data File Sucessfully Uploaded ...!");

		}
		return "DisbursalSK";
	}

	@GetMapping("/DisUpload")
	public String DisUpload(@RequestParam("dropdownvalue") String dropdownvalue, Model m, HttpSession s) {

		List<String> listFileName = disbursalrepo.disbursalFileName();
		// System.out.println("listFileName " + listFileName);
		m.addAttribute("listFileName", listFileName);

//		String filePath = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Input/";

		 String filePath = "C://ElectronicDisbursal/";

		CollectionFileUpload fileupload = null;

		// String i = "";

//		//System.out.println("ddd " + dropdownvalue);

		if ("Disbursal Spool Cases".equalsIgnoreCase(dropdownvalue)) {

			String i = ""; 

			i = disbursalService.UploadDisbursalSpool();
		

			if (i == "sucess_disbursalspool") { 
				m.addAttribute("validationMessageass", "Disbursal Spool File Uploaded Sucessfully ...");
			} else if (i == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
		}
//                   java through code 		 	
//
//			String i = "";
//
//			filePath = filePath + "DisbursalSpoolCases.xlsx";
//			fileupload = context.getBean(ElectroncDisbursalUplDisbursalSpoolCaseFile.class);
//			String response = fileupload.fileUpload(new File(filePath), s);
//
//			if (response.equals("sucess_disbursalspool")) {
//				m.addAttribute("validationMessageass", "Disbursal Spool File Uploaded Sucessfully ...");
//			} else if (i == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}

		} else if ("Disbursal Cordys Tot".equalsIgnoreCase(dropdownvalue)) {
			String j = "";

			UserModel user = (UserModel) s.getAttribute("user");
			String userName = user.getEmpid();
			// System.out.println("userName" + userName);

			j = disbursalService.uploaddisbursaltotfile(userName);
			Jdbctemplate.update("delete from [payout].[dbo].[tbl_Disbursal_TOTFile] where REQNTYPE='1'");
			Jdbctemplate.update("update [payout].[dbo].[tbl_Disbursal_TOTFile] set upl_name = '" + userName + "'");
			// jdbctemplate.update("update [Disbursal].[dbo].[Disbursal_TOTFile] set uplDate
			// =(SELECT ( GETDATE() ))");
			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_Disbursal_TOTFile] set  uplDate  =(SELECT ( GETDATE() )) where flag is null");
			Jdbctemplate.update("update [payout].[dbo].[tbl_Disbursal_TOTFile] set flag='Y'");
			Jdbctemplate.update(
					"with cte as(select * from [payout].[dbo].[tbl_Disbursal_TOTFile] t1 where t1.[uplDate] = (select max([uplDate]) from [payout].[dbo].[tbl_Disbursal_TOTFile] t2 where t2.[REQNNO] = t1.[REQNNO]) )update cte set PRNFlag='Y'");

			if (j == "sucessDisbursalTot") {
				m.addAttribute("validationMessageass", "Disbursal  Cordys TOT File Uploaded Sucessfully ...");
			} else if (j == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Bank Rejection Cases".equals(dropdownvalue)) {
//			Store procedure 
//			String k = "";
//			k = disbursalService.uploadbankrejectioncasesreconfile();
//
//			if (k == "sucessBankRejectionCasesRecon") {
//				m.addAttribute("validationMessageass", "Bank Rejection Cases Recon File Uploaded Sucessfully ...");
//			} else if (k == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}
//--------------------------------------------------------------------------------------------------------------------
			String k = "";
			filePath = filePath + "Bank Rejection Cases-Recon.xlsx";
			fileupload = context.getBean(ElectronicDisbursalBankRejection.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (response.equals("sucessBankRejectionCasesRecon")) {
				m.addAttribute("validationMessageass", "Bank Rejection Cases Recon File Uploaded Sucessfully ...");
			} else if (k == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Cancellation Download".equals(dropdownvalue)) {
// store procedure		
//			String l = "";
//			l = disbursalService.uploadcancellationfile();
//
//			if (l == "sucessCancellationFile") {
//				m.addAttribute("validationMessageass", "Cancellation Download File Uploaded Sucessfully ...");
//			} else if (l == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}
//----------------------------------------------------------------------------------------------------------------------			
			String l = "";

			filePath = filePath + "Cancellation Download.xlsx";
			fileupload = context.getBean(ElectroniDisbursalCancellationFile.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (response.equals("sucessCancellationFile")) {
				m.addAttribute("validationMessageass", "Cancellation Download File Uploaded Sucessfully ...");
			} else if (l == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Instrument Issued Report".equals(dropdownvalue)) {
			// System.out.println("Instru");
			String p = "";
			p = disbursalService.uploadinstrumentalissuedreportfile();
			// System.out.println("in instru");

			if (p == "sucessInstrumentalIssuedReportFile") {
				// System.out.println("instru success");
				m.addAttribute("validationMessageass", "Instrumental Issued Report File Uploaded Sucessfully ...");
			} else if (p == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		}

		else if ("Excel Notepad".equals(dropdownvalue)) {
// Store procedure 		
//			String q = "";
//			q = disbursalService.uploadExcelNotepadfile();
//
//			if (q == "sucessExcelNotepad") {
//				m.addAttribute("validationMessageass", "Excel Notepad File Uploaded Sucessfully ...");
//			} else if (q == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
//			}
//------------------------------------------------------------------------------------------------------------------------

			String q = "";

			filePath = filePath + "Excel Notepad.xlsx";
			fileupload = context.getBean(ElectronicDisbursalNotepadFileUpl.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			// q = disbursalService.uploadExcelNotepadfile();

			if (response.equals("sucessExcelNotepad")) {
				m.addAttribute("validationMessageass", "Excel Notepad File Uploaded Sucessfully ...");
			} else if (q == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("Web Reversal Master".equals(dropdownvalue)) {
			// Store procedure
//			String r = "";
//			r = disbursalService.uploadWebReversalMasterFile();
//
//			if (r == "sucessWebReversal") {
//				m.addAttribute("validationMessageass", "Web Reversal Master File Uploaded Sucessfully ...");
//			} else if (r == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
//			}
//----------------------------------------------------------------------------------------------------------

			String r = "";

			filePath = filePath + "Web Reversal Master.xlsx";
			fileupload = context.getBean(ElectronicDisbursalWebReversalFileUpl.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (response.equals("sucessWebReversal")) {
				m.addAttribute("validationMessageass", "Web Reversal Master File Uploaded Sucessfully ...");
			} else if (r == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("Nature of Refund".equals(dropdownvalue)) {
// Store procedure 			
//			String p = "";
//			p = disbursalService.uploadNatureofRefundFile();
//
//			if (p == "sucessNatureRefund") {
//				m.addAttribute("validationMessageass", "Nature of Refund File Uploaded Sucessfully ...");
//			} else if (p == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
//			}
//---------------------------------------------------------------------------------------------------------------------

			String p = "";

			filePath = filePath + "Nature of Refund.xlsx";
			fileupload = context.getBean(ElectronicDisbursalNatureOfRefundFileUpl.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (response.equals("sucessNatureRefund")) {
				m.addAttribute("validationMessageass", "Nature of Refund File Uploaded Sucessfully ...");
			} else if (p == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		return "DisbursalUPL";

	}
	
	
	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource>Exportfile(
		@RequestParam("freelookdropdown")String freelookdropdown, Model model,
		@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
		HttpSession s) throws IOException,IndexOutOfBoundsException	{
		
		
		ResponseEntity<InputStreamResource> response=null;
		
		try {
			ExportProcessor export=null;
			
			if ("Electronic Payment Data".equalsIgnoreCase(freelookdropdown)) {
				
			
				export=context.getBean(ElectronicPaymentDataExport.class);
			}  
			response = export.fileexport(startdate, enddate, s);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
}
