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

import com.prodata.Payoutprocess.Service.ExportProcessor;

@Controller
@RequestMapping("/exportFinops")
public class FinopsMISExportController {

	@Autowired
	ApplicationContext context;

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(

			@RequestParam("finopsdropdown") String finopsdropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;

			if ("FinopsMIS".equalsIgnoreCase(finopsdropdown)) {

				export = context.getBean(FinopsMisControllerExport.class);

//			} else if ("FinopsMIS Pivot".equalsIgnoreCase(finopsdropdown)) {
//
//				export = context.getBean(FinopsMisPivotFileController.class);
//				
			}else if ("Call Close Export".equalsIgnoreCase(finopsdropdown)) {

				export = context.getBean(CallCloseFinopsExportController.class);
			} else if ("FinopsPayoutBODMis".equalsIgnoreCase(finopsdropdown)) {
				
				export=context.getBean(FinopsBODMISController.class);
			}else if("FinopsPayoutSpcMIS".equalsIgnoreCase(finopsdropdown)) {
				
				export=context.getBean(FinopsSPCExportController.class);
			}else if("FinopsPayoutCSUMIS".equalsIgnoreCase(finopsdropdown)) {
				
				export=context.getBean(FinopsCSUExportController.class);
			}

			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}
}