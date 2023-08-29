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

import com.prodata.Payoutprocess.Cncbased.AssigneeAttachedChequeExport;
import com.prodata.Payoutprocess.Cncbased.CallCloseChequeExport;
import com.prodata.Payoutprocess.Cncbased.ChequeMisExport;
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
		
			if ("Unclaim Reinstatement".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(UnclaimReinstatementChequeExport.class);

			} else if ("Stale Reversal".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(PaymentCreation_Export.class);

			} else if ("1Rs Authentication".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ReOneUploadCordy_Export.class);

			} else if ("5k SCWF".equalsIgnoreCase(chequeddropdown)) {  // done 

				export = context.getBean(SCWF5kChequeExport.class);

			} else if ("Stop_payment_01072023_New ac".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(BulkCallCreation_Export.class);

			} else if ("Stop_payment_01072023_New ac".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(HoldBifurcation_Export.class);

			}else if ("Payment Authourization".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ReOneUploadCordy_Export.class);

			} else if ("Payment Creation".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(PaymentCreation_Export.class);
			}else if ("Hold Release".equalsIgnoreCase(chequeddropdown)) { // done

				export = context.getBean(HoldReasonChequeExport.class);
			}else if ("Death Case".equalsIgnoreCase(chequeddropdown)) { //done

				export = context.getBean(DeathCaseExportChequeExport.class);  
			}else if ("Assignee Attached".equalsIgnoreCase(chequeddropdown)) {   //done

				export = context.getBean(AssigneeAttachedChequeExport.class);
			}else if ("Call close".equalsIgnoreCase(chequeddropdown)) { //Query Reamining

				export = context.getBean(CallCloseChequeExport.class);
			}else if ("Recon Team".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(ReconTeamChequeExport.class);   //query is ready  but one feild chequedate feild in which data? 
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
