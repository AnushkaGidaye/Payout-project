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

import com.prodata.Payoutprocess.Service.AutoExportProcessor;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.AutoSamplingRepo;

@Controller
@RequestMapping("/exportAuto")
public class AutoSamplingExportController {
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	AutoSamplingRepo autoSamplingRepo;
	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("autoSamplingdropdown") String autoSamplingdropdown, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			AutoExportProcessor export = null;
		
			if ("AutoSamplingExport".equalsIgnoreCase(autoSamplingdropdown)) {   // done

				export = context.getBean(AutoSamplingExport.class);

			}else if ("Company Export".equalsIgnoreCase(autoSamplingdropdown)) {   // done

				export = context.getBean(ASCompanyExportController.class);

			}else if ("customer Export".equalsIgnoreCase(autoSamplingdropdown)) {   // done
				
				export = context.getBean(ASCustomberExport.class);

			}
		
			response = export.fileexport(s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

}
