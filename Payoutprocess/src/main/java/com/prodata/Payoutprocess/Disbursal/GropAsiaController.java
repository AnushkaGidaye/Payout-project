package com.prodata.Payoutprocess.Disbursal;

import java.io.IOException;
import java.util.List;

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
import com.prodata.Payoutprocess.Service.impl.GroupAsiaServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Controller
@RequestMapping("/GroupAsia")
public class GropAsiaController {

	@Autowired
	GroupAsiaRepo groupAsiaRepo;

	@Autowired
	ApplicationContext context;
	
	@Autowired
	GroupAsiaServiceImpl asiaServiceImpl;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@GetMapping("/groupAsiaPage")
	public String gropAsia(Model m) {

		List<String> uploadList = groupAsiaRepo.fetchFileName();

		m.addAttribute("uploadList", uploadList);
		return "GroupAsia";
	}

	@GetMapping("exportfile")
	public String exportfile(Model m) {

		List<String> downloadfile = groupAsiaRepo.exportFileName();
		m.addAttribute("downloadfile", downloadfile);

		return "GroupAsia";
	}
	
	@GetMapping("excuteQuery")
	public String excuteQuery() {

		groupAsiaRepo.executequery();
		return "GroupAsia";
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

		if ("Bo_Master code".equalsIgnoreCase(dropdownfiles)) { 
			
			fileProcessor = context.getBean(BoMasterCodeGroupAsiaCont.class);

		} 
		
		else if ("GADisbursalSpoolCases".equalsIgnoreCase(dropdownfiles)) { 
			
			fileProcessor = context.getBean(GroupAsiaGPAYPFSpoolController.class);

		}
		
		else if ("Group Asia discrepancy".equalsIgnoreCase(dropdownfiles)) {
			
			fileProcessor = context.getBean(GroupAsiaDiscrpancyController.class);

		} 
		else if ("IPL Report".equalsIgnoreCase(dropdownfiles.trim())) { 
			fileProcessor = context.getBean(GroupAsiaIPLController.class);

		} 
		else if ("MPH Details".equalsIgnoreCase(dropdownfiles.trim())) { 

			fileProcessor = context.getBean(GroupAsiaMasterChecklist.class);

		} else if ("Master Checklist Claims".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(GAMasterChecklistClaims.class);

		}
//		else if ("Need to check Master code".equalsIgnoreCase(dropdownfiles.trim())) { //done
//
//			fileProcessor = context.getBean(GroupAsiaNeedCheckMasterCode.class);
//
//		} 
		else if ("Re1RepositoryMISResponse".equalsIgnoreCase(dropdownfiles.trim())) {  // work pending try to upload on front ne 

			fileProcessor = context.getBean(ReOneRepoMisGroupAsiaCont.class);

		}
		else if ("Final Remark status".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(GAFinalRemarkCont.class);

		}else if ("DisbursalSpoolStatus".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(GADisbursalStatusUplCon.class);

		}
//		else if ("TDS".equalsIgnoreCase(dropdownfiles.trim())) {  
//
//			fileProcessor = context.getBean(GATdsUploadCon.class);
//
//		}
		
		// not need to upload beacuse master code already uploaded so 
		else if ("Master required file".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(MasterFileRequiredCont.class);

		}else if ("Group Asia Master File Conso".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(GroupAsiaMasterFileConsoContro.class);

		}else if ("GroupAsiaChequeMasterFile".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(GroupAsiaChequeMasterController.class);

		}


		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "GroupAsia";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("Bosucess")) {

			model.addAttribute("validationMessage", "Bo_Master code File Sucessfully Uploaded ...!");

		}else if (response.equals("sucessspool")) {

			model.addAttribute("validationMessage", "GPAYPF Spool File Sucessfully Uploaded ...!");

		} else if (response.equals("SucessDisc")) {

			model.addAttribute("validationMessage", "Group Asia -discrepancy File Sucessfully Uploaded ...!");

		} else if (response.equals("SucessIPL")) {

			model.addAttribute("validationMessage", "IPL Report File Sucessfully Uploaded ...!");

		}
		 else if (response.equals("SucessMaster")) {

				model.addAttribute("validationMessage", "Master Checklist File Sucessfully Uploaded ...!");

		}else if (response.equals("SucessReOne")) { 

			model.addAttribute("validationMessage", "Re1RepositoryMIS File Sucessfully Uploaded ...!");

		}else if (response.equals("SucessStatus")) { 

			model.addAttribute("validationMessage", "Final Remark status File Sucessfully Uploaded ...!");

		}
		else if (response.equals("masterConso")) {

			model.addAttribute("validationMessage", "Group Asia Master File Conso File Sucessfully Uploaded ...!");

		}
		else if (response.equals("SucessMasterClaims")) {

			model.addAttribute("validationMessage", "Master Checklist Claims File Sucessfully Uploaded ...!");

		}else if (response.equals("SucessTDS")) {

			model.addAttribute("validationMessage", "TDS File Sucessfully Uploaded ...!");

		}else if (response.equals("masterRequired")) {

			model.addAttribute("validationMessage", "Master required  File Sucessfully Uploaded ...!");

		}else if (response.equals("sucessspoolStatus")) {

			model.addAttribute("validationMessage", "DisbursalSpoolStatus  File Sucessfully Uploaded ...!");

		}else if (response.equals("column")) {
	
				model.addAttribute("notvalidationMessage", "Please Check File and Column");
	
		}
		return "GroupAsia";
	}
	
	
	@PostMapping("/uplMaster")
	public String uplMasterCode(Model m,@RequestParam("btnVal") String btnVal, HttpSession s) {


		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (btnVal.contains("btnVal")) {

			int i;
			i = asiaServiceImpl.uplMasterCode();

//			jdbcTemplate.update(
//					"update [payout].[dbo].[holdfile] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
//			jdbcTemplate.update("update [payout].[dbo].[holdfile] set upl_name = '" + userName + "'");

			if (i == 1) {
				m.addAttribute("validationMessage", "Master Code uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Master Code not uploaded sucessfully");
			}

		}

		return "GroupAsia";
	
	}

}
