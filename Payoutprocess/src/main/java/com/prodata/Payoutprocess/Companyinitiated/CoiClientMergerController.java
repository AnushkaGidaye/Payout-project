package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.dao.EmptyResultDataAccessException;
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
import com.aspose.email.MapiPropertyTag;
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
			} else if ("Bank_Funded".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(Bank_Funded_Export.class);
			} else if ("Self_Funded".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(Self_Funded_Export.class);
			} else if ("CPD_ELE_Export_Report".equalsIgnoreCase(clientMergerdropdown)) {

				export = context.getBean(CPD_ELE_Export_Report.class);
			}

			response = export.fileexport(startdate, enddate, s);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@GetMapping("/saveEmail")
	public String SaveEmail(Model model, HttpSession s) {  File directory = new File("D:\\Akriti\\");

    // Check if directory exists
    if (!directory.exists() || !directory.isDirectory()) {
        System.err.println("Directory does not exist: " + directory.getAbsolutePath());
		return "ClientMergerActivity";
    }

    // Filter .msg files containing "FW_ Name Mismatch"
    File[] matchingFiles = directory.listFiles(file ->
            file.isFile() && file.getName().contains("FW_ Name Mismatch") && file.getName().endsWith(".msg")
    );

    if (matchingFiles != null && matchingFiles.length > 0) {
        File outlookFile = matchingFiles[0]; // Pick the first matching file
        System.out.println("Processing email file: " + outlookFile.getAbsolutePath());

        try {
            MapiMessage outlookMessageFile = MapiMessage.load(outlookFile.getAbsolutePath());
            String saveDirPath = "D:\\Files\\Email\\";
            File saveDir = new File(saveDirPath);

            if (!saveDir.exists() && !saveDir.mkdirs()) {
                System.err.println("Failed to create directory: " + saveDirPath);
                return "ClientMergerActivity";
            }

            // Process each attachment
            for (int i = 0; i < outlookMessageFile.getAttachments().size(); i++) {
                MapiAttachment attachment = (MapiAttachment) outlookMessageFile.getAttachments().get_Item(i);

                // Skip inline images (Check PR_ATTACH_CONTENT_ID or PR_ATTACH_FLAGS properties)
                if (attachment.getProperties().containsKey(MapiPropertyTag.PR_ATTACH_CONTENT_ID) || 
                    (attachment.getProperties().containsKey(MapiPropertyTag.PR_ATTACH_FLAGS) &&
                    (attachment.getProperties().get_Item(MapiPropertyTag.PR_ATTACH_FLAGS).getLong() & 4) != 0)) {
                    System.out.println("Skipping inline attachment: " + attachment.getFileName());
                    continue;
                }

                // Get file name
                String fileName = attachment.getLongFileName();
                if (fileName == null || fileName.trim().isEmpty()) {
                    fileName = attachment.getFileName();
                }

                // Validate file name
                if (fileName == null || fileName.trim().isEmpty()) {
                    System.err.println("Skipping attachment with no valid name.");
                    continue;
                }

                // Ensure the save path is valid
                File savedFile = new File(saveDir, fileName);
                System.out.println("Saving attachment to: " + savedFile.getAbsolutePath());

                // Save attachment
                try (FileOutputStream fos = new FileOutputStream(savedFile)) {
                    byte[] fileData = attachment.getBinaryData();
                    if (fileData != null && fileData.length > 0) {
                        fos.write(fileData);
                        fos.flush();
                        System.out.println("Attachment saved successfully to: " + savedFile.getAbsolutePath());
                    } else {
                        System.err.println("Attachment data is null or empty for: " + fileName);
                    }
                } catch (Exception e) {
                    System.err.println("Error saving attachment: " + fileName);
                    e.printStackTrace();
                }
            }

            // Open the .msg file in Outlook
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "start", outlookFile.getAbsolutePath()).start();
                System.out.println("Opening Outlook message: " + outlookFile.getAbsolutePath());
            } else {
                System.err.println("Opening Outlook files is only supported on Windows.");
            }

        } catch (IOException e) {
            System.err.println("Error opening Outlook file: ");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error processing email attachments: ");
            e.printStackTrace();
        }
    } else {
        System.out.println("No matching .msg file found.");
    }
    return "ClientMergerActivity";
}
 
	@GetMapping("/monitoringPage")
	public String MonitoringPage(Model m, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		String CLientMergerOk = "", checkRegisterOK = "", checkCOIMISOK = "" ,checkReconOK= "";
		
		Map<String, Map<String, Integer>> countMap = trackingService.getTrackingCounts();	
		List<Map<String, Object>> fileList = trackingService.getFileList();
		List <Map<String, Object>> fileStatus = trackingService.getFileStatus();
		
//	    String checkClient = jdbctemplate.queryForObject("select top(1)upl_date from [ClientMergerConsoForCPD] where upl_date = '" + today + "'", String.class);	 
//	    String checkCoiMIs = jdbctemplate.queryForObject("select top(1)upl_date from [COI_MIS_Export_Conso] where upl_date = '" + today + "'", String.class);	 
//		String TotalCountClient = jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ClientMergerConso] where chqEleTot is null and pymtSurc !='IA' and upl_date = '" + today + "'", String.class);	 
//	    String TotalCountCPD = jdbctemplate.queryForObject("select COUNT(*) from [ClientMergerConsoForCpd] where upl_date = '" + today + "'", String.class);	 
//	    String TotalCountCOI = jdbctemplate.queryForObject("select COUNT(*) from COI_MIS_Export_Conso", String.class);	 
//	    String TotalRegister = jdbctemplate.queryForObject("select COUNT(*) from RegisterMasterConso", String.class);	 

		String checkClient = "",checkCoiMIs = "",TotalCountClient="",TotalCountCPD="", TotalCountCOI="",TotalRegister="";
		
try {
    checkClient = jdbctemplate.queryForObject(
        "select top(1)upl_date from [ClientMergerConsoForCPD] where upl_date = ?",
        String.class, today);
    checkClient = (checkClient != null) ? checkClient : "0";
} catch (EmptyResultDataAccessException e) {
    checkClient = "0";
}

 
try {
     checkCoiMIs = jdbctemplate.queryForObject(
        "select top(1)upl_date from [COI_MIS_Export_Conso] where upl_date = ?",
        String.class, today);
    checkCoiMIs = (checkCoiMIs != null) ? checkCoiMIs : "0";
} catch (EmptyResultDataAccessException e) {
    checkCoiMIs = "0";
}


try {
     TotalCountClient = jdbctemplate.queryForObject(
        "select COUNT(*) from [payout].[dbo].[ClientMergerConso] where chqEleTot is null and pymtSurc !='IA' and upl_date = ?",
        String.class, today);
    TotalCountClient = (TotalCountClient != null) ? TotalCountClient : "0";
} catch (EmptyResultDataAccessException e) {
    TotalCountClient = "0";
}

try {
     TotalCountCPD = jdbctemplate.queryForObject(
        "select COUNT(*) from [ClientMergerConsoForCpd] where upl_date = ?",
        String.class, today);
    TotalCountCPD = (TotalCountCPD != null) ? TotalCountCPD : "0";
} catch (EmptyResultDataAccessException e) {
    TotalCountCPD = "0";
}

try {
     TotalCountCOI = jdbctemplate.queryForObject(
        "select COUNT(*) from COI_MIS_Export_Conso",
        String.class);
    TotalCountCOI = (TotalCountCOI != null) ? TotalCountCOI : "0";
} catch (EmptyResultDataAccessException e) {
    TotalCountCOI = "0";
}

try {
     TotalRegister = jdbctemplate.queryForObject(
        "select COUNT(*) from RegisterMasterConso",
        String.class);
    TotalRegister = (TotalRegister != null) ? TotalRegister : "0";
} catch (EmptyResultDataAccessException e) {
    TotalRegister = "0";
}
	    //String checkRegister = jdbctemplate.queryForObject("select top(1)upl_date FROM RegisterMasterConso where  upl_date = '" + today + "'", String.class);	 
	
	    checkCOIMISOK = checkCoiMIs;
	    
		if (checkClient.equals(today)) {
			CLientMergerOk = "OK";
		}
		checkRegisterOK = "RegOk";
    
	    System.out.println(checkRegisterOK);
	    m.addAttribute("TotalCountClient",TotalCountClient);
	    m.addAttribute("fileList",fileList);
	    m.addAttribute("TotalRegister",TotalRegister);
	    m.addAttribute("TotalCountCOI",TotalCountCOI);
	    m.addAttribute("TotalCountCPD",TotalCountCPD);
	    m.addAttribute("CLientMergerOk",CLientMergerOk);
	    m.addAttribute("checkRegisterOK",checkRegisterOK);
	    m.addAttribute("checkCOIMISOK",checkCOIMISOK);
	    m.addAttribute("checkReconOK",checkReconOK);
	    m.addAttribute("checkCOIMISOK", checkCOIMISOK);
	    m.addAttribute("countMap", countMap);
	      
	    return "UserActivity";
	}
try {
     TotalRegister = jdbctemplate.queryForObject(
        "select COUNT(*) from RegisterMasterConso",
        String.class);
    TotalRegister = (TotalRegister != null) ? TotalRegister : "0";
} catch (EmptyResultDataAccessException e) {
    TotalRegister = "0";
}
	    //String checkRegister = jdbctemplate.queryForObject("select top(1)upl_date FROM RegisterMasterConso where  upl_date = '" + today + "'", String.class);	 
	
	    checkCOIMISOK = checkCoiMIs;
	    
		if (checkClient.equals(today)) {
			CLientMergerOk = "OK";
		}
		checkRegisterOK = "RegOk";
    
	    System.out.println(checkRegisterOK);
	    m.addAttribute("TotalCountClient",TotalCountClient);
	    m.addAttribute("fileList",fileList);
	    m.addAttribute("TotalRegister",TotalRegister);
	    m.addAttribute("TotalCountCOI",TotalCountCOI);
	    m.addAttribute("TotalCountCPD",TotalCountCPD);
	    m.addAttribute("CLientMergerOk",CLientMergerOk);
	    m.addAttribute("checkRegisterOK",checkRegisterOK);
	    m.addAttribute("checkCOIMISOK",checkCOIMISOK);
	    m.addAttribute("checkReconOK",checkReconOK);
	    m.addAttribute("checkCOIMISOK", checkCOIMISOK);
	    m.addAttribute("countMap", countMap);
	      
	    return "UserActivity";
	}

}