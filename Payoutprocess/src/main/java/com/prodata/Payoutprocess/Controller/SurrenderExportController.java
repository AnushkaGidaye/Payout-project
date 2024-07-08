package com.prodata.Payoutprocess.Controller;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Assignmentbased.BulkAssignmentCreation_Export;
import com.prodata.Payoutprocess.Cncbased.DiscrepancyFile_Surrender;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssignmentClosureExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssignmentCreationExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkCallCloseExport;
import com.prodata.Payoutprocess.Cncbased.FreelookDiscrepancyExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderAssignToBranchExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderAssignToCSUExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderAssignToSPCController;
import com.prodata.Payoutprocess.Cncbased.SurrenderBranchExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderBulkAssignmentClosureExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderBulkAssignmentCreationExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderBulkCallCloseExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderCSUExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderDataEntryPendingExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderExportReport;
import com.prodata.Payoutprocess.Cncbased.SurrenderHoldPolicyExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderMWPACasesExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderOnersExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderPaymentFile;
import com.prodata.Payoutprocess.Cncbased.SurrenderRe1RendingExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderReverseCasesExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderSPCExport;
import com.prodata.Payoutprocess.Cncbased.SurrenderTransactionNotTriggerdExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Controller
@RequestMapping("/exportsurrender")
public class SurrenderExportController {

	@Autowired
	ApplicationContext context;

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("surrenderdropdown") String surrenderdropdown,
			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			HttpSession s) throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;

		try {
			ExportProcessor export = null;

			if ("Re 1 Authentication".equalsIgnoreCase(surrenderdropdown)) {

				export = context.getBean(SurrenderRe1RendingExport.class);
			}

			else if ("BulkAssignmentClosure".equalsIgnoreCase(surrenderdropdown)) {

				export = context.getBean(SurrenderBulkAssignmentClosureExport.class);
			}

			else if ("BulkAssignmentCreation".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderBulkAssignmentCreationExport.class);

			}

			else if ("Payment Creation File".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderPaymentFile.class);

			}

//			else if ("Assign To Branch SPPARC".equalsIgnoreCase(surrenderdropdown)) {
//
//				export = context.getBean(SurrenderAssignToBranchExport.class); // done
//			}
//
//			else if ("Assign To SPC SPPARC".equalsIgnoreCase(surrenderdropdown)) {
//
//				export = context.getBean(SurrenderAssignToSPCController.class); // done
//			}
//
//			else if ("Assign To CSU SPPARC".equalsIgnoreCase(surrenderdropdown)) {
//
//				export = context.getBean(SurrenderAssignToCSUExport.class); // done
//			}

			else if ("Surrender Export".equalsIgnoreCase(surrenderdropdown)) {

				export = context.getBean(SurrenderExportReport.class); // done
			}

			else if ("Bulk Call Closure".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderBulkCallCloseExport.class);

			}

			else if ("Discrepancy Pool".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderDiscrepancyExport.class);

			}

			else if ("Assign To Branch".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderBranchExport.class);

			}

			else if ("Assign To SPC".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderSPCExport.class);

			}

			else if ("Assign To CSU".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderCSUExport.class);

			}

			else if ("Assignment Resolved".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderAssignmentResolvedExport.class);

			}

			else if ("Data Entry Pending".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderDataEntryPendingExport.class);

			}

			else if ("MWPA CASES".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderMWPACasesExport.class);

			}

			else if ("Reverse Cases".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderReverseCasesExport.class);

			}

			else if ("Transaction not Triggered".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderTransactionNotTriggerdExport.class);

			}

			else if ("Policy on Hold".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderHoldPolicyExport.class);

			}
			
			else if ("One Rs Discrepancy".equalsIgnoreCase(surrenderdropdown)) {
				export = context.getBean(SurrenderOnersExport.class);

			}

			response = export.fileexport(startdate, enddate, s);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;
	}

}
