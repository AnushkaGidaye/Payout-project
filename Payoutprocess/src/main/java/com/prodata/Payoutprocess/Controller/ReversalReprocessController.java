package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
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

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.repo.ChqueUploadRepo;
import com.prodata.Payoutprocess.repo.ReprocessReversalRepo;

@Controller
@RequestMapping("/Reversal")
public class ReversalReprocessController {

	@Autowired
	ChqueUploadRepo chequeUploadRepo;
	
	@Autowired
	ReprocessReversalRepo reprocessReversalRepo;
	

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ApplicationContext context;

	@GetMapping("/ReprocessPage")
	public String ReprocessPage(Model m) {

		List<String> uploadList = reprocessReversalRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "ReprocessReversalPage";
	}

	@GetMapping("/ownership")
	public ResponseEntity<List<ReversalReprocessModel>> ownership() {

		List<ReversalReprocessModel> l = new ArrayList<ReversalReprocessModel>();

		try {
			 
			l = reprocessReversalRepo.ownershipdata();

			
		} catch (Exception e) {
			e.printStackTrace();
		}

		ResponseEntity<List<ReversalReprocessModel>> responce = new ResponseEntity<List<ReversalReprocessModel>>(l,
				HttpStatus.OK);
		return responce;

	}

	
	
	@GetMapping("/exportfile")
	public String exportfile(Model m) {
		List<String> downloadfile = reprocessReversalRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		return "ReprocessReversalPage";
	}
	

	@GetMapping("/excuteQuery")
	public String excuteQuery() {

		reprocessReversalRepo.executquery();
		return "ReprocessReversalPage";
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


		System.out.println("file  " + dropdownfiles);

		if ("Reprocess Upload File Conso".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ReprocessUploadConsoFileController.class);


		} else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ReprocessReversalPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("ReversalSucess")) {

			model.addAttribute("validationMessage", "Reprocess upload File Sucessfully Uploaded ...!");

		} 
//		else if (response.equals("prnrequire sucess")) {
//
//			model.addAttribute("validationMessage", "PRN req File Sucessfully Uploaded ...!");
//
//		}
		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "ReprocessReversalPage";
	}

}
