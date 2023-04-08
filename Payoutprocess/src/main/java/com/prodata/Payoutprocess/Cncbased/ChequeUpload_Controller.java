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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.ChqueUploadRepo;

@Controller
@RequestMapping("/UploadChequeFile")
public class ChequeUpload_Controller {

	@Autowired
	ChqueUploadRepo chequeUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ApplicationContext context;

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[cheque_FileName] set flag='Y'");
		List<String> uploadList = chequeUploadRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "ChequePage";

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

		if ("Payout_Contract_Level_Bo".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ChequePayoutContract_BoUpload.class);

		} else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ChequePage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("Payoutsucess")) {

			model.addAttribute("validationMessage", "BO File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "ChequePage";
	}

}
