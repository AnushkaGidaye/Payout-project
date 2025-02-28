package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Cncbased.AssigneeAttachedChequeExport;
import com.prodata.Payoutprocess.Cncbased.CallCloseChequeExport;
import com.prodata.Payoutprocess.Cncbased.ChequeMisExport;
import com.prodata.Payoutprocess.Cncbased.ChequePaymentAuthorizationExport;
import com.prodata.Payoutprocess.Cncbased.ChequePaymentCreationExport;
import com.prodata.Payoutprocess.Cncbased.ChequeScwfReversalExport;
import com.prodata.Payoutprocess.Cncbased.ChequeStaleReversalExport;
import com.prodata.Payoutprocess.Cncbased.ChequeStopPayment01072023JCR;
import com.prodata.Payoutprocess.Cncbased.ChequeStoppayment01072023Export;
import com.prodata.Payoutprocess.Cncbased.DeathCaseExportChequeExport;
import com.prodata.Payoutprocess.Cncbased.HoldReasonChequeExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Controller
@RequestMapping("/Recon")
public class ReconController {
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	ReconRepo reconRepo;
	
	@GetMapping("/ReconInput")
	public String ReconPage(Model m) {
		
		List<String> uploadList=reconRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList );
		
		return "ReconPage";
	}
	
	@GetMapping("/ReconExport")
	public String reconExportfile(Model m) {
		
		List<String> downloadfile=reconRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		
		return "ReconPage";
	}
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		
		reconRepo.executequery();
		
		return null;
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


	

		if ("Base file".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ReconBaseFileController.class);


		} else if("Conso_Register".equalsIgnoreCase(dropdownfiles.trim())) {
			
			fileProcessor =context.getBean(ReconConsoRegisterUploadController.class);
			
		}
		
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ReconPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("BaseFileSucess")) {

			model.addAttribute("validationMessage", "Basefile upload File Sucessfully Uploaded ...!");

		} 

		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "ReconPage";
	}


	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("recondropdown") String recondropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			ExportProcessor export = null;
		
			if ("Recon Master file".equalsIgnoreCase(recondropdown)) {   // done

				export = context.getBean(ReconMasterFileController.class);

			} 
		
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	
	
	
	

}
