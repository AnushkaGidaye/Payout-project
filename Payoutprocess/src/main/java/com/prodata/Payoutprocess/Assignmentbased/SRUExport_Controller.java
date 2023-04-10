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

import com.prodata.Payoutprocess.Service.ExportProcessor;

@Controller
@RequestMapping("/Sruexport")
public class SRUExport_Controller {

	@Autowired
	ApplicationContext context;

	@PostMapping("/Exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("srudropdown") String srudropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {
		
		System.out.println("startdate "+startdate +"enddate "+enddate);

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;

			if ("Sru Master File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(SRUMaterFile_Export.class);

			} else if ("Bulk Assignment Creation File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(BulkAssignmentCreation_Export.class);

			} else if ("Bulk Assignment Closure File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(BulkAssignmentClosure_Export.class);

			} else if ("Payment Creation - FC24".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(PaymentCreation_FC24_Export.class);

			} else if ("Payment Authorization - SE06".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(PaymentAuthorization_Export.class);

			} else if ("Re1 Authentication File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(ReOneAuthentication_Export.class);

			} else if ("BO Format Upload File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(SRUBo_Export.class);

			} else if ("Stop Payment File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(StopPayment_Export.class);

			} else if ("Unclaim File".equalsIgnoreCase(srudropdown)) {

				export = context.getBean(Unclaim_Export.class);

			}
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

}
