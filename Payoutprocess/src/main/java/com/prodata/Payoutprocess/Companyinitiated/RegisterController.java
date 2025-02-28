package com.prodata.Payoutprocess.Companyinitiated;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.RegisterRepo;

@Controller
@RequestMapping("/register")
public class RegisterController {
 
	final static Logger Logger = LoggerFactory.getLogger(RegisterController.class);
	
	@Autowired
	RegisterRepo registerRepo;
	
	@Autowired
	ApplicationContext context;
	
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/registerPage")
	public String RegisterPage() {

		return "COI_RegisterPage";

	}
	@GetMapping("/exeQuery")
	public String exeQuery() {

		registerRepo.exeQuery();

		return "COI_RegisterPage";

	}

	@GetMapping("/getFile")
	public String getFile(Model m) {
		

		 
 		List<String> downloadlist = registerRepo.fetchdownloadlistName();
		m.addAttribute("downloadlist", downloadlist);
		
	 
		return "COI_RegisterPage";

	}
 
	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		

		jdbctemplate.batchUpdate("update [payout].[dbo].[RegisterFile] set Flag='Y'");
		
 		List<String> uploadList = registerRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		
	 
		return "COI_RegisterPage";

	}
	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource>Exportfile(
		@RequestParam("registerdropdown")String registerdropdown, Model model,
		@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
		HttpSession s) throws IOException,IndexOutOfBoundsException	{
		
		
		ResponseEntity<InputStreamResource> response=null;
		
		try {
			ExportProcessor export=null;
			
			if ("Register_Master_Export".equalsIgnoreCase(registerdropdown)) {
				
			
				export=context.getBean(Register_Master_Export.class);
			}
			  
			response = export.fileexport(startdate, enddate, s);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
}
