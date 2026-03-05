package com.prodata.Payoutprocess.Disbursal;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.electronicDisbursalRepo.WebReversalRepo;

@Controller
@RequestMapping("/Webreversal")
public class WebReversalController {
	
	@Autowired
	WebReversalRepo webreversalrepo;
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@GetMapping("/reupload")
	public String reupload(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[WebReversal_FileName] set flag='Y'");  //  create new  table 
		List<String> uploadList = webreversalrepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		
		return "WebReversal";
	}
	
	@GetMapping("/getwebreversalPage")
	public String getwebreversalPage(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[WebReversal_FileName] set flag='Y'");  //  create new  table 
		List<String> uploadList = webreversalrepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		
		return "WebReversal";
	}
	
	@PostMapping("/uploadFile")
	public String cncupload1(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}
		UploadProcessor fileProcessor = null;

		if ("Web Working".equalsIgnoreCase(dropdownfiles)) { // done without texting

			System.out.println("priti laaa yeto ");
			fileProcessor = context.getBean(WebreversalUploadController.class);
		} else {
			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");
			return "WebReversal";
		}
		
		String response = fileProcessor.processFile(file, s);

		if (response.equals("Payoutsucess")) {

			model.addAttribute("validationMessage", "Web Working File Sucessfully Uploaded ...!");
			
			 // Fetching summary data from the database using the provided SQL query
//			  String sql = "SELECT "
//	                     + "    CASE WHEN Date1 IS NULL THEN 'Total' ELSE CONVERT(VARCHAR, Date1, 103) END AS Date, "
//	                     + "    COUNT(*) AS TotalCases, "
//	                     + "    SUM(CASE WHEN Remark LIKE '%Done%' and ChequeType1!='0' THEN 1 ELSE 0 END) AS OkToProcess, "
//	                     + "    SUM(CASE WHEN Remark LIKE '%Reversed%' THEN 1 ELSE 0 END) AS Reverse "
//	                     + "FROM WebreversalContractLevel where Date1!=''"
//	                     + "GROUP BY ROLLUP(Date1) "
//	                     + "ORDER BY CASE WHEN Date1 IS NULL THEN 1 ELSE 0 END, Date1  Desc";
			  
			 String sql ="SELECT CASE WHEN GROUPING(TRY_CONVERT(date, Date1, 103)) = 1 THEN 'Total' ELSE CONVERT(VARCHAR(10), TRY_CONVERT(date, Date1, 103), 103) END AS Date, COUNT(*) AS TotalCases, SUM(CASE WHEN Remark LIKE '%Done%' AND ChequeType1 <> '0' THEN 1 ELSE 0 END) AS OkToProcess, SUM(CASE WHEN Remark LIKE '%Reversed%' THEN 1 ELSE 0 END) AS Reverse FROM WebreversalContractLevel WHERE TRY_CONVERT(date, Date1, 103) IS NOT NULL and Date1!='' GROUP BY ROLLUP(TRY_CONVERT(date, Date1, 103)) ORDER BY GROUPING(TRY_CONVERT(date, Date1, 103)), TRY_CONVERT(date, Date1, 103);";
	        // Execute the query to get summary data
	        List<Map<String, Object>> summaryData = jdbctemplate.queryForList(sql);

	        // Add summary data to the model
	        model.addAttribute("summaryData", summaryData);
	        
		} else if (response.equals("column")) {
			
			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "WebReversal";
	}

}
