package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;

@Controller
@RequestMapping("/Upload")
public class BoUpload_Controller {

	@Autowired
	ApplicationContext context;

	@PostMapping("/uploadfileBO")
	public String cncupload1(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessagebo", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		if ("Payout Contrat level".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PayoutContract_BoUpload.class);

		} else if ("Prn require".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PrnRequire_Upload.class);

		} else if ("SCWF".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(SCWF_Upload.class);

		} else if ("Unclaim BO Screen".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Unclaim_BoUpload.class);

		} else {

			model.addAttribute("notvalidationMessagebo", "Please Select Dropdown...!");

			return "header";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("failed")) {

			model.addAttribute("notvalidationMessagebo", "Please Select Correct File ...!");

		} else if (response.equals("payoutcontractbo sucess")) {

			model.addAttribute("validationMessagebo", "Payout Contract Level File Sucessfully Uploaded ...!");

		} else if (response.equals("scwf sucess")) {

			model.addAttribute("validationMessagebo", "Scwf File Sucessfully Uploaded ...!");

		} else if (response.equals("unclaimboscreen sucess")) {

			model.addAttribute("validationMessagebo", "Unclaim BO Screen Capture File Sucessfully Uploaded ...!");

		} else if (response.equals("prnrequire sucess")) {

			model.addAttribute("validationMessagebo", "PRN Require File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessagebo", "Please Check File and Column");

		}
		return "header";
	}

}
