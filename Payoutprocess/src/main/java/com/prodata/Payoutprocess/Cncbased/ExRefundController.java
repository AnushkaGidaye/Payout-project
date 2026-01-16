package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.Service.RefundService;

@Controller
@RequestMapping("/ExRefundP")
public class ExRefundController {
	
	@Autowired
	CncFileExportService cncexportservice;
	
	@Autowired
	ApplicationContext context;
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {

		cncexportservice.executquery();
		return "header";
	}

	
	
//	@PostMapping("/exportfile")
//	public ResponseEntity<InputStreamResource> Exportfile(
//			@RequestParam("dropdown") String dropdown, Model model,
//			@RequestParam(value = "startdate", required = false) String startdate, @RequestParam(value = "enddate", required = false) String enddate, HttpSession s)
//			throws IOException, IndexOutOfBoundsException {
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("dropdown") String dropdown, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			RefundService export = null;
		
			if (dropdown.equalsIgnoreCase(dropdown)) {   // done

				export =context.getBean(ExRefundExportFile9AM.class);

//			} else if ("Stale Reversal".equalsIgnoreCase(chequeddropdown)) { // done (Check Query Condition)
//
//				export = context.getBean(ChequeStaleReversalExport.class);

			}
		
			response = export.fileexport();

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	
	@PostMapping("/exportfile4")
	public ResponseEntity<InputStreamResource> Exportfile4pm(
			@RequestParam("dropdown4") String dropdown4, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			RefundService export = null;
		
			if (dropdown4.equalsIgnoreCase(dropdown4)) {   // done

				export =context.getBean(ExRefundExportFile4PM.class);

			}
		
			response = export.fileexport();

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}
	
	
	
	@PostMapping("/exportfile6")
	public ResponseEntity<InputStreamResource> Exportfile6pm(
			@RequestParam("dropdown6") String dropdown6, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			RefundService export = null;
		
			if (dropdown6.equalsIgnoreCase(dropdown6)) {   // done

				export =context.getBean(ExRefundExportFile6PM.class);
           }
		
			response = export.fileexport();

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}
	
	
	
	@PostMapping("/exportfile8")
	public ResponseEntity<InputStreamResource> Exportfile8pm(
			@RequestParam("dropdown8") String dropdown8, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			RefundService export = null;
		
			if (dropdown8.equalsIgnoreCase(dropdown8)) {   // done

				export =context.getBean(ExRefundExportFile8PM.class);

			}
		
			response = export.fileexport();

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}
	
	


}
