package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Controller.ChequeAgingController;
import com.prodata.Payoutprocess.Controller.ChequeAssignToMeUploadController;
import com.prodata.Payoutprocess.Controller.ChequeStopPaymentResponceController;
import com.prodata.Payoutprocess.Controller.RiskDeclineInputController;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.ChequeServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChqueUploadRepo;

@Controller
@RequestMapping("/UploadChequeFile")
public class ChequeUploadController {
	
	@Autowired
	ChequeServiceImpl chequeServiceImpl;

	@Autowired
	ChqueUploadRepo chequeUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ApplicationContext context;
	
//	@Autowired
//	private JobLauncher jobLauncher;
//	
//	@Autowired
//	private Job job;

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[cheque_FileName] set flag='Y'");
		List<String> uploadList = chequeUploadRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "ChequePage";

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

		// FileProcessor filePr= null;
//		//System.out.println("file  " + dropdownfiles);

		if ("Contract Bo".equalsIgnoreCase(dropdownfiles)) {  //done  without texting

			fileProcessor = context.getBean(ChequePayoutContractBoUpload.class);
//
//		} else if ("Cheque Tot".equalsIgnoreCase(dropdownfiles.trim())) {
//
//			fileProcessor = context.getBean(ChequeTOTUpl.class);

		} else if ("PRN req".equalsIgnoreCase(dropdownfiles)) {   


			fileProcessor = context.getBean(PrnRequireUpload.class);
//			try {
//				jobLauncher.run(job, null);
//			} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
//					| JobParametersInvalidException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}

		} else if ("FCPD BO".equalsIgnoreCase(dropdownfiles)) {   


			fileProcessor = context.getBean(FCPDBoUplContro.class);


		} else if ("MWPA Query".equalsIgnoreCase(dropdownfiles)) { 

			fileProcessor = context.getBean(MWPAQueryUpload.class);

		} else if ("SCWF".equalsIgnoreCase(dropdownfiles.trim())) {
			fileProcessor = context.getBean(SCWFUpload.class);

		} else if ("Stale".equalsIgnoreCase(dropdownfiles.trim())) { 

			fileProcessor = context.getBean(StaleUpload.class);

		} else if ("Sparc Details".equalsIgnoreCase(dropdownfiles.trim())) {   

			fileProcessor = context.getBean(SparcDetailsChequeUpload.class);

		} else if ("Name validation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(NameValidationChequeUpload.class);

		} else if ("Stale Reversal".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(StaleReversalChequeUpload.class);
		} else if ("Unclaim Reversal".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(UnclaimReversalChequeUpload.class);
		} else if ("Unclaim".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(UnclaimChequeUpload.class);
		} else if ("SCWF Reversal Confirmation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(SCWFReversalConfirmationUpload.class);
		} else if ("Stop Payment Confirmation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(StopPaymentConfirmationUpload.class);
		} else if ("IPRU Name Confirmation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(IPRUNameConfirmationChequeUpload.class);
		} else if ("ReconReply".equalsIgnoreCase(dropdownfiles.trim())) { 

			fileProcessor = context.getBean(ReconReplyChequeController.class);
		} else if ("CHQ NAME CHKEICNG Status".equalsIgnoreCase(dropdownfiles.trim())) {  

			fileProcessor = context.getBean(ChqNameChekicngStatusController.class);
		} else if ("SCWF Confirmation".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChqSCWFConfirmUPlController.class);
		} else if ("Repat Status".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChqRepatStatusUploadController.class);
		}else if ("Goukar".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChequeGokurUploadController.class);
		} 
			else if ("Assign To Me".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChequeAssignToMeUploadController.class);
	
		}else if ("STOP Payment Responce".equalsIgnoreCase(dropdownfiles.trim())) {  //done without texting


			fileProcessor = context.getBean(ChequeStopPaymentResponceController.class);
		}else if ("PRN Upload".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChequePrnUploadController.class);
		}else if ("Cheque Reprocessing Aging".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChequeAgingController.class);
		}else if ("Risk Declined Input".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(RiskDeclineInputController.class);
		}else if ("SENT TO DATA ENTRY".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChqAssignmentResolveCon.class);
		}else if ("Assignment Checking Resolved".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(AssignmentCheckingResolvedUpl.class);
		}else if ("SPS".equalsIgnoreCase(dropdownfiles.trim())) {

			fileProcessor = context.getBean(ChqSPSContro.class);
		}
		
		

		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "ChequePage";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("Payoutsucess")) {

			model.addAttribute("validationMessage", "BO File Sucessfully Uploaded ...!");

		} else if (response.equals("prnrequire sucess")) {

			model.addAttribute("validationMessage", "PRN req File Sucessfully Uploaded ...!");

		}else if (response.equals("Fcpdsucess")) {

			model.addAttribute("validationMessage", "FCPD BO File Sucessfully Uploaded ...!");

		} else if (response.equals("cheque tot sucess")) {

			model.addAttribute("validationMessage", "Cheque Tot File Sucessfully Uploaded ...!");

		} else if (response.equals("mwpaquerysucess")) {

			model.addAttribute("validationMessage", "MWPA Query File Sucessfully Uploaded ...!");

		} else if (response.equals("scwf sucess")) {

			model.addAttribute("validationMessage", "SCWF File Sucessfully Uploaded ...!");

		} else if (response.equals("stale sucess")) {

			model.addAttribute("validationMessage", "STALE File Sucessfully Uploaded ...!");
		} else if (response.equals("sparc sucess")) {

			model.addAttribute("validationMessage", "Sparc File Sucessfully Uploaded ...!");
		} else if (response.equals("Validation sucess")) {

			model.addAttribute("validationMessage", "Name validation File Sucessfully Uploaded ...!");
		} else if (response.equals("stalereversalsucess")) {

			model.addAttribute("validationMessage", "Stale Reversal File Sucessfully Uploaded ...!");
		} else if (response.equals("unclaimReversalsucess")) {

			model.addAttribute("validationMessage", "Unclaim Reversal File Sucessfully Uploaded ...!");

		} else if (response.equals("unclaimsucess")) {

			model.addAttribute("validationMessage", "Unclaim  File Sucessfully Uploaded ...!");

		} else if (response.equals("stalereversalsucess")) {

			model.addAttribute("validationMessage", "Stale  Reversal File Sucessfully Uploaded ...!");
		} else if (response.equals("SCWFConfirmationsucess")) {

			model.addAttribute("validationMessage", "SCWF Confirmation File Sucessfully Uploaded ...!");

		} else if (response.equals("IPRUsucess")) {

			model.addAttribute("validationMessage", "IPRU Name Confirmation File Sucessfully Uploaded ...!");

		} else if (response.equals("reconsucess")) {

			model.addAttribute("validationMessage", "Recon Team File Sucessfully Uploaded ...!");

		} else if (response.equals("OneRssucess")) {

			model.addAttribute("validationMessage", "CHQ NAME CHKEICNG Status File Sucessfully Uploaded ...!");

		} else if (response.equals("SCWFConfirmationSucess")) {

			model.addAttribute("validationMessage", "SCWF Confirmation File Status File Sucessfully Uploaded ...!");

		} else if (response.equals("StopSucess")) {

			model.addAttribute("validationMessage", "Stop Payment Responce File Sucessfully Uploaded ...!");

		} else if (response.equals("RepatSucess")) {

			model.addAttribute("validationMessage", "Repat Status File Sucessfully Uploaded ...!");

		}else if (response.equals("AssignTosucess")) {

			model.addAttribute("validationMessage", "Assign To Me File Sucessfully Uploaded ...!");

		}else if (response.equals("PrnSucess")) {

			model.addAttribute("validationMessage", "PRN Upload File Sucessfully Uploaded ...!");

		}else if (response.equals("GokurSucess")) {

			model.addAttribute("validationMessage", "Gokur 	File Sucessfully Uploaded ...!");

		}else if (response.equals("AgeingSucess")) {

			model.addAttribute("validationMessage", " Cheque Ageing File Sucessfully Uploaded ...!");

		}else if (response.equals("RiskSucess")) {

			model.addAttribute("validationMessage", "Risk Decline  File Sucessfully Uploaded ...!");

		} else if (response.equals("AssignmetResolveSucess")) {

			model.addAttribute("validationMessage", "SENT DATA ENTRY  File Sucessfully Uploaded ...!");

		}else if (response.equals("AssignmetSucess")) {

			model.addAttribute("validationMessage", "Assignment Checking Resolved  File Sucessfully Uploaded ...!");

		}else if (response.equals("SPSSucess")) {

			model.addAttribute("validationMessage", "SPS  File Sucessfully Uploaded ...!");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "ChequePage";
	}
	
	@PostMapping("/uplChequeDisbursal")
	public String uplChequeDisbursal(Model m,@RequestParam("cheqdis") String cheqdis,HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		
		System.out.println("Not in");

		
		if(cheqdis.contains("cheqdis")) {
			
			System.out.println("in ");
			
			int i;
			i= chequeServiceImpl.upldischeq();
			
			jdbctemplate.update(
					"update [payout].[dbo].[ChequeDisbursal] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			
			jdbctemplate.update("update [payout].[dbo].[ChequeDisbursal] set upl_name = '" + userName + "'");
			
			if (i == 1) {
				m.addAttribute("validationMessage", "Cheque Disbural Spool File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Cheque Disbursal Spool File uploaded Unsucessfully");
			}
			
		}
			return "ChequePage";
		
			
	}
	
}
