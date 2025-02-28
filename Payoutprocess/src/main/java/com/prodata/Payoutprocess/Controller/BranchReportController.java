package com.prodata.Payoutprocess.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

 import com.prodata.Payoutprocess.repo.branchRepo;

@Controller
@RequestMapping("/branch")
public class BranchReportController {
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	branchRepo branchRepo;
	
	
	
	
	@GetMapping("/ExportReport")
	public String branchReport(Model m) {
		return "BrachReportExport";
 	}
	
	
	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		

		jdbctemplate.batchUpdate("update [payout].[dbo].[branch_FileName] set flag='Y'");
		List<String> uploadList = branchRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "BrachReportExport";

	}

	@GetMapping("/getFile")
	public String  getFile(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_BranchExportFile] set flag='Y'");
		List<String> downloadlist = branchRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "BrachReportExport";
	}
	
	
 	@GetMapping("/exeQuery")
	public String exeQuery() {

		branchRepo.exeQuery();

		return "BrachReportExport";

	}


}
