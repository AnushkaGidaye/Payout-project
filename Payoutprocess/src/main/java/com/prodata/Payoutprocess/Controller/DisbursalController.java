package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.impl.DisbursalServicesImpl;
import com.prodata.Payoutprocess.model.BaseFileModel;
import com.prodata.Payoutprocess.model.User;
import com.prodata.Payoutprocess.repo.DisbursalRepo;


@Controller
@RequestMapping("/disFileUpload")
public class DisbursalController {

	@Autowired
	JdbcTemplate Jdbctemplate;

	@Autowired
	DisbursalServicesImpl disbursalService; // service layer cha obj create ghycha

	@Autowired
	DisbursalRepo disbursalrepo; // repo layer cha obj create karycha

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
		System.out.println("listFileName " + listFileName);
		m.addAttribute("listFileName", listFileName);

		return "DisbursalUPL";
	}

	@GetMapping("/seachData")
	public String seachData() {
		return "PRN_LifeCycle";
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
			System.out.println("CCcontroller");
			Jdbctemplate.update("truncate table  [Disbursal].[dbo].[NOTEPAD]");
			Jdbctemplate.update(
					"BULK INSERT [Disbursal].[dbo].[NOTEPAD] FROM '//192.168.6.211/Upload/Notepad-conversion/notpad1.txt' WITH (FIELDTERMINATOR = '\t',  ROWTERMINATOR = '0x0a')");
			Jdbctemplate.update("Delete top(1) from  [Disbursal].[dbo].[NOTEPAD]");
		}

		return "Notepad";

	}

	@GetMapping("/DisUpload")
	public String DisUpload(@RequestParam("dropdownvalue") String dropdownvalue, Model m, HttpSession s) { // req pram
																											// madhli
																											// value jsp
		// page vr jo
		// name madhe value dila ahe to ghycha

		List<String> listFileName = disbursalrepo.disbursalFileName(); // hi method repo la banvli karan list an ek
																		// service nahi ahe mhnun
		System.out.println("listFileName " + listFileName);
		m.addAttribute("listFileName", listFileName);

		// String i = "";

		System.out.println("ddd " + dropdownvalue);

		if ("Disbursal Spool Cases".equalsIgnoreCase(dropdownvalue)) { // database madhe jo name ahe file cha to samme
																		// name
			String i = ""; // lihycha ani tyla match karycha

			i = disbursalService.UploadDisbursalSpool();// file upload karan ek service ahe mhnun service cha obj banun
			// method call kelA AHE

			System.out.println("===" + i);
			if (i == "sucess_disbursalspool") { // service madhe return madhun yeto
				m.addAttribute("validationMessageass", "Disbursal Spool File Uploaded Sucessfully ...");
			} else if (i == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Disbursal Cordys TOT".equalsIgnoreCase(dropdownvalue)) {
			String j = "";

			User user = (User) s.getAttribute("user");
			String username = user.getUsername();
			System.out.println("username " + username);

			j = disbursalService.uploaddisbursaltotfile();
			Jdbctemplate.update("delete from [Disbursal].[dbo].[Disbursal_TOTFile] where REQNTYPE='1'");
			Jdbctemplate.update("update [Disbursal].[dbo].[Disbursal_TOTFile] set upl_name = '" + username + "'");
			// jdbctemplate.update("update [Disbursal].[dbo].[Disbursal_TOTFile] set uplDate
			// =(SELECT ( GETDATE() ))");
			Jdbctemplate.update(
					"update [Disbursal].[dbo].[Disbursal_TOTFile] set  uplDate  =(SELECT ( GETDATE() )) where flag is null");
			Jdbctemplate.update("update [Disbursal].[dbo].[Disbursal_TOTFile] set flag='Y'");
			Jdbctemplate.update(
					"with cte as(select * from [Disbursal].[dbo].[Disbursal_TOTFile] t1 where t1.[uplDate] = (select max([uplDate]) from [Disbursal].[dbo].[Disbursal_TOTFile] t2 where t2.[REQNNO] = t1.[REQNNO]) )update cte set PRNFlag='Y'");

			if (j == "sucessDisbursalTot") {
				m.addAttribute("validationMessageass", "Disbursal  Cordys TOT File Uploaded Sucessfully ...");
			} else if (j == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Bank Rejection Cases".equals(dropdownvalue)) {
			String k = "";
			k = disbursalService.uploadbankrejectioncasesreconfile();

			if (k == "sucessBankRejectionCasesRecon") {
				m.addAttribute("validationMessageass", "Bank Rejection Cases Recon File Uploaded Sucessfully ...");
			} else if (k == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Cancellation Download".equals(dropdownvalue)) {
			String l = "";
			l = disbursalService.uploadcancellationfile();

			if (l == "sucessCancellationFile") {
				m.addAttribute("validationMessageass", "Cancellation Download File Uploaded Sucessfully ...");
			} else if (l == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Instrument Issued Report".equals(dropdownvalue)) {
			System.out.println("Instru");
			String p = "";
			p = disbursalService.uploadinstrumentalissuedreportfile();
			System.out.println("in instru");

			if (p == "sucessInstrumentalIssuedReportFile") {
				System.out.println("instru success");
				m.addAttribute("validationMessageass", "Instrumental Issued Report File Uploaded Sucessfully ...");
			} else if (p == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		}

		else if ("Excel Notepad".equals(dropdownvalue)) {
			String q = "";
			q = disbursalService.uploadExcelNotepadfile();

			if (q == "sucessExcelNotepad") {
				m.addAttribute("validationMessageass", "Excel Notepad File Uploaded Sucessfully ...");
			} else if (q == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("Web Reversal Master".equals(dropdownvalue)) {
			String r = "";
			r = disbursalService.uploadWebReversalMasterFile();

			if (r == "sucessWebReversal") {
				m.addAttribute("validationMessageass", "Web Reversal Master File Uploaded Sucessfully ...");
			} else if (r == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("Nature of Refund".equals(dropdownvalue)) {
			String p = "";
			p = disbursalService.uploadNatureofRefundFile();

			if (p == "sucessNatureRefund") {
				m.addAttribute("validationMessageass", "Nature of Refund File Uploaded Sucessfully ...");
			} else if (p == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		return "DisbursalUPL";

	}
}
