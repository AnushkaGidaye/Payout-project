package com.prodata.Payoutprocess.Cncbased;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.TOF_services;
import com.prodata.Payoutprocess.model.Tof_model;

@Controller
@RequestMapping("/uploadtoffile")
public class Tof_uplcontroller {

	@Autowired
	ApplicationContext context;

	@Autowired
	TOF_services tofservices;

	@Autowired
	JdbcTemplate jdbctemplate;

	@PostMapping("/uploadfile")
	public String cncupload1(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		FileProcessor fileProcessor = null;

		Exportprocess export = null;

		if ("Tio Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ToiReportFile_upl.class);

		} else if ("Nastie Output".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NastiFile_upl.class);

		} else if ("Source Bo Output".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(SourceBoFile_upl.class);

		} else if ("Target Bo Output".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(TargetBoFile_upl.class);

		} else if ("LPPS File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Lppsfile_upl.class);

		}

		else if ("Reciept No".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(TofRecieptNoUpload.class);

		} else if ("PRN Upload".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(TofPrnUpl.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "Tofpage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("failed")) {

			model.addAttribute("notvalidationMessage", "Please Select Correct File ...!");

		} else if (response.equals("Tio success")) {

			model.addAttribute("validationMessage", "Tio Report Sucessfully Uploaded ...!");

		} else if (response.equals("nasti sucess")) {

			model.addAttribute("validationMessage", "Nastie File Sucessfully Uploaded ...!");

		} else if (response.equals("tofbo sucess")) {

			model.addAttribute("validationMessage", "Source Bo Sucessfully Uploaded ...!");

		} else if (response.equals("targettofbosucess")) {

			model.addAttribute("validationMessage", "Target Bo Sucessfully Uploaded ...!");

		} else if (response.equals("lpps sucess")) {

			model.addAttribute("validationMessage", "Lpps File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		} else if (response.equals("BoMatch")) {

			model.addAttribute("notvalidationMessage", "Source and Target BO Match");

		} else if (response.equals("reciept sucess")) {

			model.addAttribute("validationMessage", "Reciept No. Sucessfully Uploaded ...!");

		}else if (response.equals("prn sucess")) {

			model.addAttribute("validationMessage", "PRN No. Sucessfully Uploaded ...!");

		}

		int count = jdbctemplate.queryForObject("select count(*) from [payout].[dbo].[TargetBoTof] where flag='Y'",
				Integer.class);
		if (count > 0) {

			export = context.getBean(BoUnmatchExport.class);

		}
		List<Tof_model> listcount = tofservices.toffilescount();
		model.addAttribute("listcount", listcount);

		List<String> filename = tofservices.toffilename();
		model.addAttribute("filename", filename);

		return "Tofpage";
	}

}
