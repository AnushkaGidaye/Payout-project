package com.prodata.Payoutprocess.ReOneAuthentication;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.ReOneAuthenticationService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.model.ReOneCount;
import com.prodata.Payoutprocess.model.ReOneStatus;
import com.prodata.Payoutprocess.model.UserModel;

@Controller
@RequestMapping("/reOneAuthentication")
public class ReOneController {

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ReOneAuthenticationService reOneAuthenticationServices;

	@GetMapping("/RsOneStatus")
	public String RsOneStatus() {
		return "OneRsStatus";
	}

	@PostMapping("/reset")
	public String reset() {
		return "OneRsStatus";
	}

	@PostMapping("/back")
	public String back() {
		return "header";
	}

	@GetMapping("/RsOneAuthentication")
	public String RsOneAuthentication(Model m, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String role = jdbctemplate.queryForObject("select role from tbl_user where [emp id] = '" + username + "'",
				String.class);

		List<ReOneCount> l = new ArrayList<ReOneCount>();

		l = reOneAuthenticationServices.oneRsCount();

		m.addAttribute("listOfCount", l);
		m.addAttribute("role", role);

		return "OneRsAuthentication";
	}

	@PostMapping("/uplOneRsAuthentication")
	public String uplOneRsAuthentication(@RequestParam("file") MultipartFile file, Model model, HttpSession s) {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {

			model.addAttribute("notvalidationMessageass", "Please Select File...");

			List<ReOneCount> l = new ArrayList<ReOneCount>();

			l = reOneAuthenticationServices.oneRsCount();

			model.addAttribute("listOfCount", l);

			return "OneRsAuthentication";
		}

		UploadProcessor fileProcessor = null;

		fileProcessor = context.getBean(ReOneFileUpload.class);

		String response = fileProcessor.processFile(file, s);

		if (response.equals("reonesucess")) {

			model.addAttribute("validationMessageass", "File Upload Sucessfully...");

			List<ReOneCount> l = new ArrayList<ReOneCount>();

			l = reOneAuthenticationServices.oneRsCount();

			model.addAttribute("listOfCount", l);

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessageass", "Please Check File and Column");

			List<ReOneCount> l = new ArrayList<ReOneCount>();

			l = reOneAuthenticationServices.oneRsCount();

			model.addAttribute("listOfCount", l);

		} else if (response.equals("failed")) {

			model.addAttribute("notvalidationMessageass", "Please Select Correct File ...!");

			List<ReOneCount> l = new ArrayList<ReOneCount>();

			l = reOneAuthenticationServices.oneRsCount();

			model.addAttribute("listOfCount", l);

		}
		return "OneRsAuthentication";
	}

	@GetMapping("/getstatus")
	public ResponseEntity<List<ReOneStatus>> fetchstatus(@RequestParam("accNo") String accNo, Model u) {
		List<ReOneStatus> l = new ArrayList<ReOneStatus>();
		l = reOneAuthenticationServices.fetchDeatils(accNo);
		u.addAttribute("status", l);
		ResponseEntity<List<ReOneStatus>> response = new ResponseEntity<List<ReOneStatus>>(l, HttpStatus.OK);
		return response;
	}

	@PostMapping("/ExportOneRsAuthentication")
	public ResponseEntity<InputStreamResource> ExportOneRsAuthentication(
			@RequestParam("exportDropDown") String exportDropDown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s) {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;

			if ("&#8377; 1 UploadSample File".equalsIgnoreCase(exportDropDown)) {

				export = context.getBean(ReOneFileExport.class);

			} else if ("&#8377; 1 Reject File".equalsIgnoreCase(exportDropDown)) {

				export = context.getBean(ReOneDiscripancyExport.class);

			} else if ("&#8377; 1 Sample File".equalsIgnoreCase(exportDropDown)) {

				export = context.getBean(ReOneSampleFile.class);

			}
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	@PostMapping("/Search")
	public String search(@RequestParam("policyNo") String policyNo, Model m, @RequestParam("accNo") String accNo,
			@RequestParam("status") String status, @RequestParam("toDate") String endDate,
			@RequestParam("fromDate") String startDate) {

		List<ReOneStatus> listofcase = reOneAuthenticationServices.fetchData(policyNo, accNo, status, startDate,
				endDate);

		m.addAttribute("listofcase", listofcase);
		m.addAttribute("count", listofcase.size());

		return "OneRsStatus";

	}

}
