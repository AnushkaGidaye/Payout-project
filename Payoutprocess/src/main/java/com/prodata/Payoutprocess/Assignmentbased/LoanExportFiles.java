package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Controller.AssignmentClosure;
import com.prodata.Payoutprocess.Controller.LoanDataEntryExport;
import com.prodata.Payoutprocess.Controller.LoanmisFinal;
import com.prodata.Payoutprocess.Controller.PayMandateATTPayment;
import com.prodata.Payoutprocess.Controller.Re1UploadSampleFile;
import com.prodata.Payoutprocess.Controller.SpcAssignment;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Controller
@RequestMapping("/exportloan")
public class LoanExportFiles {

	@Autowired
	ApplicationContext context;

	@Autowired
	LoanRepo loanRepo;

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("chequeddropdown") String chequeddropdown,
			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			HttpSession s) throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;

			if ("Assignment Closure".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(AssignmentClosure.class);

			} else if ("Loan MIS Final MIS".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(LoanmisFinal.class);

			} else if ("Pay_Mandate_ATT_Payment_CR_FC24".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(PayMandateATTPayment.class);

			}
//				else if ("Payment_Authorization_SE06".equalsIgnoreCase(chequeddropdown)) {
//
//				export = context.getBean(PaymentAuthorizationSE06.class);
//
//			}
			else if ("Re1UploadSampleFile".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(Re1UploadSampleFile.class);

			} else if ("SPC Assignment".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(SpcAssignment.class);

			} else if ("Loan Data Entry Output".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(LoanDataEntryExport.class);

			} else if ("Re1 Authentication".equalsIgnoreCase(chequeddropdown)) {

				export = context.getBean(LoanOneRsAuthenticationExport.class);

			}

			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

}
