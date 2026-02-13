package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Controller
@RequestMapping("/UploadsurrenderFile")
public class SurrenderUploadController {

	@Autowired
	ApplicationContext context;

	@Autowired
	SurrenderRepo surrenderRepo;

	List<String> allFiles = new ArrayList<>(); // Initialize with all available files

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("remainingFiles", allFiles);
		return "Surrender";
	}

	@PostMapping("/uploadFile1")
	public String freelookrefundupload(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		UploadProcessor fileProcessor = null;

		if ("Case Status Report".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(CordysReportSurrenderUpload.class);

		}

		else if ("Case Status Details".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AllocationFileSurrender.class);
		}

		else if ("Case Status Details New".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AllocationFileSurrenderNew.class);

		}

		else if ("Client Level Changes data".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ClientLevelDataFile.class);

		}

		else if ("Name Checking Sampling Status".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChqNameChekicngStatusControllerSurrender.class);
		}

		else if ("Assignment Call Closure".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignementCallClosureSurrender.class);
		}

		else if ("Repat File".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RepatUploadSurrender.class);
		}

//		Date of death sholud be text
		else if ("Payout_Contract_Level_Prompt".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssigneeIDSurrender.class);
		}

		else if ("Payout_Collection_Prompt New".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssigneeIDSurrender2.class);
		}

		else if ("CKYC NO".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(CkycNoSurrender.class);
		}

		else if ("GL regster Query".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(GLregsterQuerySurrender.class);
		}

		else if ("Reserved Pool".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ReservedPoolUpload.class);
		}

//		else if ("I-Bank file".equalsIgnoreCase(dropdownfiles.trim())) {
//
//			fileProcessor = context.getBean(IbankFile.class);
//		}

		else if ("Payment_Authorization_SE06".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(PRNUploadController.class);

		}

		else if ("Assign to Finops".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToFinopsUploadSurrender.class);

		}

		else if ("Assign by me".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToMeUploadSurrender.class);

		}

		else if ("SPAARC Assignment Details".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SpaarcAssignmetDetailsSurrender.class);
		}

		/////////////// ===============////////////////////////////////////////////

		else if ("Assignment Master File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignementMasterFileSurrender.class);

		}

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "Surrender";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("cordysreportsucess")) {

			model.addAttribute("validationMessage", "Cordys Case Status Report Sucessfully Uploaded ...!");

		}

		if (response.equals("cordysreportsucessprn")) {

			model.addAttribute("validationMessage", "Cordys Case Status Details Sucessfully Uploaded ...!");

		}

		if (response.equals("cordysreportsucessprnnew")) {

			model.addAttribute("validationMessage", "Cordys Case Status Details New Sucessfully Uploaded ...!");

		}

		else if (response.equals("payoutckyctsucess")) {

			model.addAttribute("validationMessage", "CYKC Bo Sucessfully Uploaded ...!");

		}

		else if (response.equals("ClientLevelDataFileSucess")) {

			model.addAttribute("validationMessage", "Client Level Data File Sucessfully Uploaded ...!");
		}

		else if (response.equals("RepatSucess")) {

			model.addAttribute("validationMessage", "Repat File Sucessfully Uploaded ...!");
		}

		else if (response.equals("payoutcontractsucess")) {

			model.addAttribute("validationMessage", "Payout_Contract_Level_Prompt Sucessfully Uploaded ...!");
		}

		else if (response.equals("payoutcollectionsucess")) {

			model.addAttribute("validationMessage", "Payout_Collection_Prompt Sucessfully Uploaded ...!");
		}

		else if (response.equals("ChqNameChekicngStatusControllerSurrenderSucess")) {

			model.addAttribute("validationMessage", "Name Checking Sampling Status Sucessfully Uploaded ...!");
		}

		else if (response.equals("payoutcontractsucessCL")) {

			model.addAttribute("validationMessage", "Assignment Call Closure File Sucessfully Uploaded ...!");
		}

		else if (response.equals("Reservedsucess")) {

			model.addAttribute("validationMessage", "Reserved Pool Sucessfully Uploaded ...!");
		}

		else if (response.equals("PRNSucess")) {

			model.addAttribute("validationMessage", "Payment_Authorization_SE06 Sucessfully Uploaded ...!");

		}

		else if (response.equals("assigntofinopssucess")) {

			model.addAttribute("validationMessage", "Assign to Finops Sucessfully Uploaded ...!");

		}

		else if (response.equals("assigntomesucess")) {

			model.addAttribute("validationMessage", "Assign by me Sucessfully Uploaded ...!");

		}

		else if (response.equals("spparcAssignementsuccess")) {

			model.addAttribute("validationMessage", "SPAARC Assignment Details File Sucessfully Uploaded ...!");

		}

		int decount, disccount, re1count;

		List<String> uploadList1 = surrenderRepo.fetchFileName();
		model.addAttribute("uploadList1", uploadList1);

		decount = surrenderRepo.getDeCount();
		disccount = surrenderRepo.getDiscCount();
		re1count = surrenderRepo.getRe1Count();

		s.setAttribute("decount", decount);
		s.setAttribute("disccount", disccount);
		s.setAttribute("re1count", re1count);

		return "Surrender";
	}
}
