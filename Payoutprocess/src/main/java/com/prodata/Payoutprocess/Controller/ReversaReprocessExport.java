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

import com.prodata.Payoutprocess.repo.ReprocessReversalRepo;
import com.prodata.Payoutprocess.repo.ReversalExport;

@Controller
@RequestMapping("/exportReversal")
public class ReversaReprocessExport {
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	ReprocessReversalRepo reprocessReversalRepo;
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("chequeddropdown") String chequeddropdown, Model model,
//			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			 @RequestParam(value = "startdate", defaultValue = "") String startdate,
			@RequestParam(value = "enddate", defaultValue = "") String enddate,
			@RequestParam(value = "ownership", defaultValue = "") String ownership,HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			ReversalExport export = null;
		
			if ("Reprocess Export File Conso".equalsIgnoreCase(chequeddropdown)) {   // done
				export = context.getBean(ReversalReprocessFileConsoExport.class);

			} 
			
			else if ("Reprocess Export File".equalsIgnoreCase(chequeddropdown)) { 

				export = context.getBean(ReversalReprocessFileExport.class);
			}

		
			response = export.fileexport(startdate, enddate, s,ownership);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}



}