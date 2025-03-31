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
import com.prodata.Payoutprocess.repo.CoiMisRepo;

@Controller
@RequestMapping("/coiMISProcess")
public class CoiMisProcess_Controller {

	final static Logger Logger = LoggerFactory.getLogger(RegisterController.class);

	@Autowired
	CoiMisRepo coiMisRepo;

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/CoiMisPage")
	public String RegisterPage() {
		return "COI_MisPage";
	}

	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[CoiMiSFileName] set Flag='Y'");
		List<String> uploadList = coiMisRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "COI_MisPage";
	}

	@GetMapping("/getFile")
	public String getFile(Model m) {
		List<String> downloadlist = coiMisRepo.fetchdownloadlistName();
		m.addAttribute("downloadlist", downloadlist);
		return "COI_MisPage";
	}


	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("coimisdropdown") String coimisdropdown,
			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			HttpSession s) throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;

		try {
			ExportProcessor export = null;

			if ("COI_MIS_Export".equalsIgnoreCase(coimisdropdown)) {

				export = context.getBean(COI_MIS_Export.class);
				
			 
			}

			response = export.fileexport(startdate, enddate, s);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
	
	@GetMapping("/exeQuery")
	public String exeQuery() {
		coiMisRepo.exeQuery();
		return "COI_MisPage";
	}

 
}
