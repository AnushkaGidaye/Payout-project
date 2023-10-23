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
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssignmentClosureExport;
import com.prodata.Payoutprocess.Cncbased.FreelookBulkAssignmentCreationExport;
import com.prodata.Payoutprocess.Cncbased.FreelookTppCaseExport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Controller
@RequestMapping("/exportfreelook")
public class FreelookExportController {

	@Autowired
	FreelookRepo freelookRepo;
	
	@Autowired
	ApplicationContext context;
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource>Exportfile(
		@RequestParam("freelookdropdown")String freelookdropdown, Model model,
		@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
		HttpSession s) throws IOException,IndexOutOfBoundsException	{
		
		
		ResponseEntity<InputStreamResource> response=null;
		
		try {
			ExportProcessor export=null;
			
			if ("BulkAssignmentClosureformat".equalsIgnoreCase(freelookdropdown)) {
				
			
				export=context.getBean(FreelookBulkAssignmentClosureExport.class);
			}
			else if ("BulkAssignmentCreationformat".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookBulkAssignmentCreationExport.class);
				
			}
			else if ("TPP_Export".equalsIgnoreCase(freelookdropdown)){
				export=context.getBean(FreelookTppCaseExport.class);
				
			}
			
			
			response = export.fileexport(startdate, enddate, s);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
	
}
