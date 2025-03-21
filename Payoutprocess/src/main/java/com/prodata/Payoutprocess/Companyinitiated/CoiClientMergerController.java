package com.prodata.Payoutprocess.Companyinitiated;

import java.io.IOException;
import java.util.List;
import java.util.Map;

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

import com.aspose.email.MapiAttachment;
import com.aspose.email.MapiMessage;
import com.prodata.Payoutprocess.Controller.TrackingService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.repo.ClientMergerRepo;

@Controller
@RequestMapping("/CoiClientMerger")
public class CoiClientMergerController {

	@Autowired
	ClientMergerRepo clientMergerRepo;
	 
	
	  TrackingService trackingService;

	    public CoiClientMergerController(TrackingService trackingService) {
	        this.trackingService = trackingService;
	    }
	    

	final static Logger Logger = LoggerFactory.getLogger(RegisterController.class);

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/CoiClietMergerPage")
	public String RegisterPage() {
		return "ClientMergerActivity";
	}

	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[ClientMergerFileName] set Flag='Y'");
		List<String> uploadList = clientMergerRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		return "ClientMergerActivity";
	}

	@GetMapping("/exeQuery")
	public String exeQuery() {
		clientMergerRepo.exeQuery();
		return "ClientMergerActivity";
	}

	@GetMapping("/getFile")
	public String getFile(Model m) {
		List<String> downloadlist = clientMergerRepo.fetchdownloadlistName();
		m.addAttribute("downloadlist", downloadlist);
		return "ClientMergerActivity";
	}

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("clientMergerdropdown") String clientMergerdropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;

		try {
			ExportProcessor export = null;

			if ("Client_Merger_Export".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(Client_Merger_Export.class);
			}
			else if ("Bank_Funded".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(Bank_Funded_Export.class);
			}
			else if ("Self_Funded".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(Self_Funded_Export.class);
			}			
			else if ("CPD_ELE_Export_Report".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(CPD_ELE_Export_Report.class);
			}

			response = export.fileexport(startdate, enddate, s);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@GetMapping("/saveEmail")
	public String SaveEmail(Model model, HttpSession s) {

		MapiMessage outlookMessageFile = MapiMessage.load("D:\\FW_ Name Mismatch (T-01).msg");

 		for (int i = 0; i < outlookMessageFile.getAttachments().size(); i++) {
		  
		  // Set a reference to the MapiAttachment object
		  MapiAttachment outlookMessageAttachment = (MapiAttachment) outlookMessageFile.getAttachments().get_Item(i);
		  
		  // Display attachment type
		  System.out.println("Att Type : " + outlookMessageAttachment.getMimeTag());
		  
		  // Display attached file name
		  System.out.println("File Name : " + outlookMessageAttachment.getLongFileName());
		  
		  // Save attachment to the disk
		  outlookMessageAttachment.save("D:\\Files\\Email\\" + outlookMessageAttachment.getDisplayName());
		}
		 
	
 
		return null;

	}
	
  
	@GetMapping("/monitoringPage")
	public String MonitoringPage(Model m, HttpSession s) {
 
		 Map<String, Integer> countMap = trackingService.getTrackingCounts();
	        m.addAttribute("countMap", countMap);
	
		return "UserActivity";
	}

	

}
