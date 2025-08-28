package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.ExportProcessor;

@Controller
@RequestMapping("/exportcoinitiated")
public class BaseFile_ExportController {

	@Autowired
	ApplicationContext context;

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("coinitiateddropdown") String coinitiateddropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;

			if ("Mandate Verification File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MandateVerification_Export.class);

			} else if ("Payment Creation File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(PaymentCreation_Export.class);

			} else if ("Re1 Authentication File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(ReOneUploadCordy_Export.class);

			} else if ("I Bank Manual File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(IBankManual_Export.class);

			} else if ("Bulk call Creation File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(BulkCallCreation_Export.class);

			} else if ("Hold Bifurcation File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(HoldBifurcation_Export.class);

			} else if ("180 Summary File".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(SummaryBaseFile_Export.class);

			} else if ("Base File Report".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MainBaseFile_Export.class);

			} else if ("180 Daily Status".equalsIgnoreCase(coinitiateddropdown)) {

				
				export = context.getBean(SamplingProductivity_Export.class);

			} else if ("180 Conso Report".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(SamplingCansoExport.class);

			} else if ("180 Monthly Conso Report".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(SamplingMonthlyCansoExport.class);

			} 
//			else if ("130 Conso Report".equalsIgnoreCase(coinitiateddropdown)) {
//
//				export = context.getBean(T30CansoExport.class);
//
//			}
			else if ("Discrepancy Checking Status".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(DiscrepancyCheckingExport.class);

			} else if ("T04 Co-initiated Payoutfile".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(Co_Initiated_Export.class);

			} else if ("T01 Co-initiated Epm Payoutfile".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(Co_initiated_Epm_Payoutfile.class);

			} else if ("T30 Co-initiated Payoutfile".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(Co_initiated_T90_Payoutfile.class);

			} 
//			else if ("Co-initiated T30 Payoutfile".equalsIgnoreCase(coinitiateddropdown)) {
//
//				export = context.getBean(Co_initiated_T30_Payoutfile.class);
//
//			}
			else if ("Mandate Attach T180 Cases".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MandateAttachExportT180.class);

			} else if ("Mandate Attach T90 Cases".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MandateAttachExportT90.class);

			} else if ("MandateAttach".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MandateAttachExport.class);

			} else if ("Mandate Detach".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MandateDetachedExport.class);
			}

			else if ("Mandate Detach T90".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(MandateDetachedT90Export.class);
			}

			else if ("Bulk Call Creation Format".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(BulkCallCreationExport.class);

			} else if ("Coinitiated Mis Summery".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(CoinitedMisPivotController.class);

			}

			else if ("T180 Mis Report".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(T180MISExport.class);

			}else if ("Repat Team ReportT180".equalsIgnoreCase(coinitiateddropdown)) {

				export = context.getBean(RepatTeamReport.class);

			}

			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

}
