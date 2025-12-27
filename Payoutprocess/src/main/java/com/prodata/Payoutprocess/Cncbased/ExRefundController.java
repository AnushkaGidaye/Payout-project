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

import com.prodata.Payoutprocess.Controller.ChequeAssignToBranchExport;
import com.prodata.Payoutprocess.Controller.ChequeAssignToCSUExport;
import com.prodata.Payoutprocess.Controller.ChequeAssignToSPCController;
import com.prodata.Payoutprocess.Controller.ChequeBulkAssignmentClosureController;
import com.prodata.Payoutprocess.Controller.ChequeBulkAssignmentCreaExport;
import com.prodata.Payoutprocess.Controller.ChequeBulkCallClosureController;
import com.prodata.Payoutprocess.Controller.ChqDataEntryExportController;
import com.prodata.Payoutprocess.Controller.ChqReOneExportController;
import com.prodata.Payoutprocess.Controller.ReconTeamChequeExport;
import com.prodata.Payoutprocess.Controller.RiskDeclinedChqExpotController;
import com.prodata.Payoutprocess.Controller.RsAuthenticatiionChequeExport;
import com.prodata.Payoutprocess.Controller.SCWF5kChequeExport;
import com.prodata.Payoutprocess.Controller.UnclaimReinstatementChequeExport;
import com.prodata.Payoutprocess.Controller.UnclaimStaleScwfScreenCaptureConExport;
import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.Exportprocess;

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
//			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
//			throws IOException, IndexOutOfBoundsException {
//
//		ResponseEntity<InputStreamResource> response = null;
//		try {
//
//			
//			Exportprocess export = null;
//		
//			if (dropdown.equalsIgnoreCase(dropdown)) {   // done
//
//				export = context.getBean(ExRefundExportFile.class);
//
////			} else if ("Stale Reversal".equalsIgnoreCase(chequeddropdown)) { // done (Check Query Condition)
////
////				export = context.getBean(ChequeStaleReversalExport.class);
//
//			}
//		
//			response = export.fileexport(startdate, enddate);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//		return response;
//
//	}


}
