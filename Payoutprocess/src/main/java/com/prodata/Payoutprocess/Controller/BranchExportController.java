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

import com.prodata.Payoutprocess.Cncbased.BranchExportReport;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.branchRepo;

@Controller
@RequestMapping("/exportBranch")
public class BranchExportController {

	@Autowired
	branchRepo branchRepo;
	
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
			
			if ("Export Report".equalsIgnoreCase(freelookdropdown)) {
				
			
				export=context.getBean(BranchExportReport.class);
			}  
			response = export.fileexport(startdate, enddate, s);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
 

	
	
}
