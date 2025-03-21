package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.ReconServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Controller
@RequestMapping("/recon")
public class ReconController {
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	ReconRepo reconRepo;
	
	@Autowired
	ReconServiceImpl reconServiceImpl;	
	
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	
	@GetMapping("/reconPage")
	public String reconPage() {
		
		return "ReconPage";
	}

	
	@GetMapping("/ReconInput")
	public String ReconPage(Model m) {
		
		List<String> uploadList=reconRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList );
		
		return "ReconPage";
	}
	
	@GetMapping("/ReconExport")
	public String reconExportfile(Model m) {
		
		List<String> downloadfile=reconRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		
		return "ReconPage";
	}
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		
		reconRepo.executequery();
		
		return "ReconPage";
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


	
//
//		if ("Base file".equalsIgnoreCase(dropdownfiles.trim())) {
//
//			fileProcessor = context.getBean(ReconBaseFileController.class);
//
//
//		}
//		 if("Conso_Register".equalsIgnoreCase(dropdownfiles.trim())) {
//			
//			fileProcessor =context.getBean(ReconConsoRegisterUploadController.class);
//			
//		} else 
			
		if("GL regster Query".equalsIgnoreCase(dropdownfiles.trim())) {
			
			fileProcessor =context.getBean(ReconGlRegisterUplCont.class);
			
		}
		
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ReconPage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("BaseFileSucess")) {

			model.addAttribute("validationMessage", "Basefile upload File Sucessfully Uploaded ...!");

		} 
		else if (response.equals("ReconSucess")) {

			model.addAttribute("validationMessage", "Conso_Register upload File Sucessfully Uploaded ...!");

		} 
		else if (response.equals("GlSucess")) {

			model.addAttribute("validationMessage", "GL regster Query upload File Sucessfully Uploaded ...!");

		} 

		
		else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "ReconPage";
	}


	
	
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("recondropdown") String recondropdown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			
			ExportProcessor export = null;
		
			if ("Recon Master file".equalsIgnoreCase(recondropdown)) {   // done

				export = context.getBean(ReconMasterFileController.class);

			} else if("Recon BO".equalsIgnoreCase(recondropdown)) {
				  
                export = context.getBean(ReconBoContractOutputCon.class);

			
				
			}
		
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}
	
	
	
	@PostMapping("/uplSpoolConsoFile")
	public String uplSpoolfile(Model m, @RequestParam("disSpoolVal") String disSpoolVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (disSpoolVal.contains("disSpoolVal")) {

			int i;
			i = reconServiceImpl.uplSpool();

			jdbcTemplate.update(
					"update [payout].[dbo].[tbl_ReconSpoolFileConso] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			jdbcTemplate.update("update [payout].[dbo].[tbl_ReconSpoolFileConso] set upl_name = '" + userName + "'");
			jdbcTemplate.update("update [payout].[dbo].[tbl_ReconSpoolFileConso] SET CustomerName = CONCAT(COALESCE(SALUTL + ' ', ''), COALESCE(LGIVNAME + ' ', ''), COALESCE(LSURNAME, '')) WHERE CustomerName IS NULL");


			if (i == 1) {
				m.addAttribute("validationMessage", "Spool file conso File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Spool file conso not uploaded sucessfully");
			}

		}

		return "ReconPage";
	}
	
	
	
	
	@PostMapping("/uplBaseFile")
	public String uplBaseFile(Model m, @RequestParam("recbaseVal") String recbaseVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (recbaseVal.contains("recbaseVal")) {

			int i;
			i = reconServiceImpl.uplReconBase();

			jdbcTemplate.update("update [payout].[dbo].[tbl_ReconBaseFile] set upl_name = '" + userName + "'");


			if (i == 1) {
				m.addAttribute("validationMessage", "Base File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Base File not uploaded sucessfully");
			}

		}

		return "ReconPage";
	}
	
	@PostMapping("/uplConsoRegFile")
	public String uplConsoRegFile(Model m, @RequestParam("recRegVal") String recRegVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (recRegVal.contains("recRegVal")) {

			int i;
			i = reconServiceImpl.uplConsoRegister();

//			jdbcTemplate.update(
//					"update [payout].[dbo].[tbl_ReconSpoolFileConso] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			jdbcTemplate.update("update [payout].[dbo].[tbl_ReconConsoRegister] set upl_name = '" + userName + "'");


			if (i == 1) {
				m.addAttribute("validationMessage", "Conso_Register File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Conso_Register File not uploaded sucessfully");
			}

		}

		return "ReconPage";
	}
	
	

}
