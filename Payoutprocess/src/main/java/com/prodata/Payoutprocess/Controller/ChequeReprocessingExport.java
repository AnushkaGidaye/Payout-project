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

import com.prodata.Payoutprocess.Assignmentbased.PaymentAuthorization_Export;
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
import com.prodata.Payoutprocess.Cncbased.StaleReversalChequeUpload;
import com.prodata.Payoutprocess.Companyinitiated.BulkCallCreation_Export;
import com.prodata.Payoutprocess.Companyinitiated.HoldBifurcation_Export;
import com.prodata.Payoutprocess.Companyinitiated.IBankManual_Export;
import com.prodata.Payoutprocess.Companyinitiated.PaymentCreation_Export;
import com.prodata.Payoutprocess.Companyinitiated.ReOneUploadCordy_Export;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Controller
@RequestMapping("/exportcheque")
public class ChequeReprocessingExport {

	@Autowired
	ApplicationContext context;
	
	@Autowired
	ChequeRepo chequeRepo;
	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("chequeddropdown") String chequeddropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			ExportProcessor export = null;
		
			if ("Unclaim Reinstatement".equalsIgnoreCase(chequeddropdown)) {   // done

				export = context.getBean(UnclaimReinstatementChequeExport.class);

			} else if ("Stale Reversal".equalsIgnoreCase(chequeddropdown)) { // remaining const and query

				export = context.getBean(ChequeStaleReversalExport.class);

			} else if ("SCWF Reversal".equalsIgnoreCase(chequeddropdown)) { // remaining const and query

				export = context.getBean(ChequeScwfReversalExport.class);

			}
			else if ("1Rs Authentication".equalsIgnoreCase(chequeddropdown)) {  // done

				export = context.getBean(RsAuthenticatiionChequeExport.class);

			} else if ("5k SCWF".equalsIgnoreCase(chequeddropdown)) {  // done 

				export = context.getBean(SCWF5kChequeExport.class);

			} else if ("StopPayment01072023NewAc".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(ChequeStoppayment01072023Export.class);

			} else if ("Stop_payment_01072023JCR_New ac".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(ChequeStopPayment01072023JCR.class);

			}else if ("Payment Authourization".equalsIgnoreCase(chequeddropdown)) { // remaining const and query and repoimpl

				export = context.getBean(ChequePaymentAuthorizationExport.class);

			} else if ("Payment Creation".equalsIgnoreCase(chequeddropdown)) { // remaining const and query and repoimpl

				export = context.getBean(ChequePaymentCreationExport.class);
			}else if ("Hold Release".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(HoldReasonChequeExport.class);
			}else if ("Death Case".equalsIgnoreCase(chequeddropdown)) { //done

				export = context.getBean(DeathCaseExportChequeExport.class);  
			}else if ("Assignee Attached".equalsIgnoreCase(chequeddropdown)) {   //done

				export = context.getBean(AssigneeAttachedChequeExport.class);
			}else if ("Call close".equalsIgnoreCase(chequeddropdown)) { //Query Reamining

				export = context.getBean(CallCloseChequeExport.class);
			}else if ("Recon Team".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ReconTeamChequeExport.class);   //done 
			}else if ("Screen Capture File".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(UnclaimStaleScwfScreenCaptureConExport.class);   //done 
			}else if ("MIS".equalsIgnoreCase(chequeddropdown)) { 

				export = context.getBean(ChequeMisExport.class);
			}

		
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}


}
