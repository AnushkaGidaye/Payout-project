package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Controller.NewMergeIFSCController;
import com.prodata.Payoutprocess.Controller.PayoutAgingController;
import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.impl.FreelookServiceImpl;
import com.prodata.Payoutprocess.UploadSP.UplServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;

@Controller
@RequestMapping("/Upload")
public class CentralFileUploadController {

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcTemplate Jdbctemplate;

	@Autowired
	UplServiceImpl uplserviceimpl;

	@Autowired
	FreelookServiceImpl freelookServiceImpl;

	@PostMapping("/uploadfilecncbased")
	public String cncupload1(@RequestParam("file") MultipartFile file,
			@RequestParam("dropdownfiles") String dropdownfiles, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		if (ObjectUtils.isEmpty(file.getOriginalFilename())) {
			model.addAttribute("notvalidationMessage", "Please Select File...!");
			return "column";
		}

		FileProcessor fileProcessor = null;

		if ("CNC".equalsIgnoreCase(dropdownfiles)) {

//			fileProcessor = context.getBean(CNCFile_Upload.class);

			fileProcessor = context.getBean(CentrallyCncUploadController.class);

		}
		if ("CNC I Bank".equalsIgnoreCase(dropdownfiles)) {

//			fileProcessor = context.getBean(CNCFile_Upload.class);

			fileProcessor = context.getBean(CentrallyIBankCNCUpload.class);

		} else if ("Hold File".equalsIgnoreCase(dropdownfiles)) {

//			String j = "";
//
//			UserModel user = (UserModel) s.getAttribute("user");
//			String userName = user.getEmpid();
//			//System.out.println("userName" + userName);

			fileProcessor = context.getBean(CentralHoldFileUpload.class);
//			j = freelookServiceImpl.uploadholdfile(userName);

//			Jdbctemplate.update("update [payout].[dbo].[holdfile] set upl_name = '" + userName + "'");
//			Jdbctemplate.update(
//					"update [payout].[dbo].[holdfile] set  upl_date  =(SELECT ( GETDATE() )) where upl_date is null");

		} else if ("LPPS File".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(Lppsfileupl.class);

		} else if ("Vendor Bifurcation".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(VendorBifurcationUpload.class);

		} else if ("Assign to Finops".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToFinopsUpload.class);

		} else if ("Assign by me".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(AssignToMeUpload.class);

		} else if ("Electronic TOT".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ElectronicTOTUpl.class);

		} else if ("Cheque TOT".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(ChequeTOTUpl.class);

		} else if ("Aging".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(PayoutAgingController.class);

		} else if ("NewBankMergeList".equalsIgnoreCase(dropdownfiles)) {

			fileProcessor = context.getBean(NewMergeIFSCController.class);

		}

//			else if("Hold File".equalsIgnoreCase(dropdownfiles)) {
//			fileProcessor = context.getBean(uploadholdfile.class);
//			
//		}
		else {

			model.addAttribute("notvalidationMessage", "Please Select Dropdown...!");

			return "header";

		}

		String response = fileProcessor.processFile(file, s);

		if (response.equals("failed")) {

			model.addAttribute("notvalidationMessage", "Please Select Correct File ...!");

		} else if (response.equals("lpps sucess")) {

			model.addAttribute("validationMessage", "Lpps File Sucessfully Uploaded ...!");

		} else if (response.equals("hold sucess")) {

			model.addAttribute("validationMessage", "Hold File Sucessfully Uploaded ...!");

		} else if (response.equals("cnc sucess")) {

			model.addAttribute("validationMessage", "CNC File Sucessfully Uploaded ...!");

		} else if (response.equals("vendor sucess")) {

			model.addAttribute("validationMessage", "Vendor Bifurcation File Sucessfully Uploaded ...!");

		} else if (response.equals("assign to finops sucess")) {

			model.addAttribute("validationMessage", "Assign to Finops File Sucessfully Uploaded ...!");

		} else if (response.equals("assign to me sucess")) {

			model.addAttribute("validationMessage", "Assign to me File Sucessfully Uploaded ...!");

		} else if (response.equals("electronic tot sucess")) {

			model.addAttribute("validationMessage", "Electronic TOT Sucessfully Uploaded ...!");

		} else if (response.equals("cheque tot sucess")) {

			model.addAttribute("validationMessage", "Cheque TOT Sucessfully Uploaded ...!");

		} else if (response.equals("sucessHoldFile")) {
			model.addAttribute("validationMessageass", "Hold  File Uploaded Sucessfully ...");

		} else if (response.equals("MergeFilesucess")) {
			model.addAttribute("validationMessageass", "New Bank merge File Uploaded Sucessfully ...");

		} else if (response.equals("Agingsucess")) {
			model.addAttribute("validationMessageass", "Aging  File Uploaded Sucessfully ...");

		} else if (response.equals("column")) {

			model.addAttribute("notvalidationMessage", "Please Check File and Column");

		}
		return "header";
	}

	@PostMapping("/uplHdlFile")
	public String uplhldfile(Model m, @RequestParam("btnVal") String btnVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (btnVal.contains("btnVal")) {

			int i;
			i = uplserviceimpl.uplhld();

			Jdbctemplate.update(
					"update [payout].[dbo].[holdfile] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[holdfile] set upl_name = '" + userName + "'");

			if (i == 1) {
				m.addAttribute("validationMessage", "HOld File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "HOld File not uploaded sucessfully");
			}

		}

		return "header";
	}

	@PostMapping("/uplIBankcncFile")
	public String uplIBankcncFile(Model m, @RequestParam("IBankcncVal") String IBankcncVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (IBankcncVal.contains("IBankcncVal")) {

			int i;
			i = uplserviceimpl.uplIBankcnc();

			Jdbctemplate.update(
					"update [payout].[dbo].[IBankCNC] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[IBankCNC] set upl_name = '" + userName + "'");

			if (i == 1) {
				m.addAttribute("validationMessage", "CNC I Bank File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "CNC I Bank File  uploaded unsucessfully");
			}

		}

		return "header";
	}

	@PostMapping("/uplcncFile")
	public String uplcncFile(Model m, @RequestParam("cncVal") String cncVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (cncVal.contains("cncVal")) {

			int i;
			i = uplserviceimpl.uplcnc();

			Jdbctemplate.update(
					"update [payout].[dbo].[cncfile] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[cncfile] set upl_name = '" + userName + "'");

			if (i == 1) {
				m.addAttribute("validationMessage", "CNC File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "CNC File not uploaded sucessfully");
			}

		}

		return "header";
	}

	@PostMapping("/uplcncSPCFile")
	public String uplcncSPCFile(Model m, @RequestParam("cncSPCVal") String cncVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (cncVal.contains("cncSPCVal")) {

			int i;
			i = uplserviceimpl.uplcncSPC();

			Jdbctemplate.update(
					"update [payout].[dbo].[cnc_SPC_file] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[cnc_SPC_file] set upl_name = '" + userName + "'");

			if (i == 1) {

				Jdbctemplate.update(
						"update a set a.detachment_done_flag = 'No'  from  [payout].[dbo].[payoutfile] a , [payout].[dbo].[cnc_SPC_file] b where a.callid = b.callid");

				Jdbctemplate.update(
						"update payoutfile set detachment_done_flag = 'Yes' ,detachment_status='Discrepancy-Detachment Done' where detachment_status='Discrepancy-Detachment Pending' and detachment_done_flag != 'No'");

				m.addAttribute("validationMessage", "CNC SPC File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "CNC SPC File not uploaded sucessfully");
			}

		}

		return "header";
	}

	@PostMapping("/upltotElectrFile")
	public String upltotElectrFile(Model m, @RequestParam("eleVal") String eleVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (eleVal.contains("eleVal")) {

			int i;
			i = uplserviceimpl.upltotElec();
			
			
			String invalidDateQuery =
			        "SELECT COUNT(*) FROM [payout].[dbo].[tbl_TotElectronic] " +
			        "WHERE " +
			        "TRY_CONVERT(date, AuthDate, 105) IS NULL OR " +
			        "TRY_CONVERT(date, [Date], 105) IS NULL OR " +
			        "TRY_CONVERT(date, DisbursalDate, 105) IS NULL OR " +
			        "TRY_CONVERT(date, PayDate, 105) IS NULL";

			Integer invalidCount = Jdbctemplate.queryForObject(invalidDateQuery, Integer.class);

			if (invalidCount != null && invalidCount > 0) {
			    m.addAttribute("validationMessage",
			            "Date format please check. Required format is DD-MM-YYYY (e.g. 09-02-2026)");
			    return "header";
			}

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_TotElectronic] set DisbursalDate='Hold' where FinalRemark in ('HOLD FOR SAMPLING/EXCEPTION','HOLD FOR EXCEPTION','HOLD FOR SAMPLING','HOLD IN CORDYS','SAMPLING OK BUT TDS PENDING')");

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_TotElectronic] set DisbursalDate='PENDING' where FinalRemark='DISBURSAL_ELIGIBLE'");

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_TotElectronic] set DisbursalDate='PRN REVERSED'  where FinalRemark in ('BANK REJECTION','CORDYS REVERSAL','EXCEPTION REVERSAL','HOLD REVERSAL','Refund Reversal','SAMPLING REVERSAL')");

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_TotElectronic] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[tbl_TotElectronic] set upl_name = '" + userName + "'");

			Jdbctemplate.update(
					"INSERT INTO [payout].[dbo].[tbl_TotConso] (ContractNo, PRNNo, NetAmt, PaymentReason, AuthDate,"
							+ " upl_date, upl_Name) SELECT ContractNo, PRN, NetAmt, PaymentReason, AuthDate, upl_date, upl_name "
							+ "FROM [payout].[dbo].[tbl_TotElectronic] e WHERE e.PaymentReason LIKE 'RP%' AND NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_TotConso]  c "
							+ "WHERE c.PRNNo = e.PRN )");

			if (i == 1) {
				m.addAttribute("validationMessage", "TOT Electronic File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "TOT Electronic File Unsucessfully");
			}

		}

		return "header";
	}
	
	
	

	@PostMapping("/upltotChequeFile")
	public String upltotChequeFile(Model m, @RequestParam("cheqVal") String cheqVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (cheqVal.contains("cheqVal")) {

			int i;
			i = uplserviceimpl.upltotcheq();
			
			String invalidDateQuery =
			        "SELECT COUNT(*) FROM [payout].[dbo].[tbl_totcheque] " +
			        "WHERE " +
			        "TRY_CONVERT(date, PAYDATE, 105) IS NULL OR " +
			        "TRY_CONVERT(date, [AuthDate], 105) IS NULL"; 
			       

			Integer invalidCount = Jdbctemplate.queryForObject(invalidDateQuery, Integer.class);

			if (invalidCount != null && invalidCount > 0) {
			    m.addAttribute("validationMessage",
			            "Date format please check. Required format is DD-MM-YYYY (e.g. 09-02-2026)");
			    return "header";
			}

//			Jdbctemplate.update("UPDATE [payout].[dbo].[tbl_totcheque] SET PrintingDate = FORMAT(CONVERT(datetime, PrintingDate,120),'dd-MM-yyyy') where PrintingDate !='Reverse'");
//			Jdbctemplate.update("UPDATE [payout].[dbo].[tbl_totcheque] SET DispatchDate = FORMAT(CONVERT(datetime, DispatchDate), 'dd-MM-yyyy') where DispatchDate !='Reversed'");
			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_totcheque] set DispatchDate='Reversed' ,ChequeNo='Not Print', PrintingDate='Reverse' where FinalDecision='Cordys Reversed'");
			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_totcheque] set DispatchDate='Not Print' ,ChequeNo='Not Print', PrintingDate='DISBURSAL_ELIGIBLE' where FinalDecision='DISBURSAL_ELIGIBLE'");

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_totcheque] set DispatchDate='HOLD' ,ChequeNo='Not Print', PrintingDate='HOLD' where FinalDecision='EXCEPTION PENDING'");

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_totcheque] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque] set upl_name = '" + userName + "'");

			Jdbctemplate.update(
					"INSERT INTO [payout].[dbo].[tbl_TotConso] (ContractNo, PRNNo, NetAmt, PaymentReason, AuthDate, upl_date, "
							+ "upl_Name) SELECT ContractNo, PRNNo, NetAmt, PaymentReason, AuthDate, upl_date, upl_name FROM [payout].[dbo].[tbl_totcheque] t"
							+ " WHERE t.PaymentReason LIKE 'RP%' AND NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_TotConso] c WHERE c.PRNNo = t.PRNNo );");

			if (i == 1) {
				m.addAttribute("validationMessage", "Cheque ToT File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Cheque TOT  File Unsucessfully");
			}

		}

		return "header";
	}

	@PostMapping("/upldisSpoolFile")
	public String upldisSpoolFile(Model m, @RequestParam("disVal") String disVal, @RequestParam("disbursalDate") String spoolDate, @RequestParam("spool") String spool,HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		
		if (spoolDate == null || spoolDate.isEmpty() || spool == null || spool.isEmpty()) {

			m.addAttribute("validationMessageass", "Please select Date and Time before upload");
			return "Exception";
		}

		String tableName = "tbl_disbursalspool9AM";

		if (disVal.contains("disVal")) {

			int i;
			i = uplserviceimpl.uplDisSpool();
			
			uplserviceimpl.insertSpoolData(tableName, spoolDate, spool);


			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_disbursalspool9AM] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");

			Jdbctemplate.update("update [payout].[dbo].[tbl_disbursalspool9AM] set upl_name = '" + userName + "'");
			Jdbctemplate.update(
					"INSERT INTO [payout].[dbo].[tbl_CentrDisbursalSpoolConso] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
							+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_CentrDisbursalSpoolConso] c WHERE c.REQNNO = d.REQNNO )");

//			Jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMergerdisbursalspool] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
//					+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_ClientMergerdisbursalspool] c WHERE c.REQNNO = d.REQNNO )");

//			Jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMergerdisbursalspool] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]");

//
//			Jdbctemplate.update("update [payout].[dbo].[tbl_ClientMergerdisbursalspool] set SpoolFlag9AM='Y'  where SpoolFlag9AM is null");

//			Jdbctemplate.update("DELETE FROM [tbl_ClientMergerdisbursalspool] WHERE   SpoolFlag9AM='Y'  and  CAST(upl_date AS DATE) = CAST(DATEADD(DAY, -1, GETDATE()) AS DATE)");

//			Jdbctemplate.update("delete from tbl_ClientMergerdisbursalspool where upl_date !=(select MAX (upl_date) from tbl_ClientMergerdisbursalspool where SpoolFlag9AM='Y')");

			if (i == 2) {
			    m.addAttribute("validationMessageass","Filename should be DisbursalSpoolFile9AM and file format must be .xlsx");
			    
			    return "Exception";
			}
			if (i == 1) {
				m.addAttribute("validationMessageass", "Disbursal Spool File 9AM uploaded sucessfully");
			} else {
				m.addAttribute("notvalidationMessageass", "Disbursal Spool File 9AM uploaded Unsucessfully");
			}

		}

		return "Exception";
	}



	@PostMapping("/upldisSpool4PmFile")
	public String upldisSpool4PmFile(Model m, @RequestParam("disVal") String disVal,
			@RequestParam("disbursalDate") String spoolDate, @RequestParam("spool") String spool, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (spoolDate == null || spoolDate.isEmpty() || spool == null || spool.isEmpty()) {

			m.addAttribute("validationMessage", "Please select Date and Time before upload");
			
			return "Exception";
		}

		String tableName = "tbl_disbursalspool4PM";

		if (disVal.contains("disVal")) {

			int i;
			
			i = uplserviceimpl.uplDis4PMSpool();

			uplserviceimpl.insertSpoolData(tableName, spoolDate, spool);

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_disbursalspool4PM] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
		
			Jdbctemplate.update("update [payout].[dbo].[tbl_disbursalspool4PM] set upl_name = '" + userName + "'");
			
			Jdbctemplate.update(
					"INSERT INTO [payout].[dbo].[tbl_CentrDisbursalSpoolConso] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
							+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_CentrDisbursalSpoolConso] c WHERE c.REQNNO = d.REQNNO )");

//			Jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMergerdisbursalspool] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
//					+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_ClientMergerdisbursalspool] c WHERE c.REQNNO = d.REQNNO )");

//			Jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMergerdisbursalspool] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]");

//			Jdbctemplate.update("update [payout].[dbo].[tbl_ClientMergerdisbursalspool] set SpoolFlag4PM='Y'  where SpoolFlag4PM is null");
			if (i == 2) {
			  
				m.addAttribute("validationMessageass","Filename should be DisbursalSpoolFile4PM and file format must be .xlsx");
			    
			    return "Exception";
			}
			
			if (i == 1) {

				m.addAttribute("validationMessageass", "Disbursal Spool File 4PM uploaded sucessfully");
				
				 return "Exception";

			} else {
				m.addAttribute("notvalidationMessageass", "Disbursal Spool File 4pm uploaded Unsucessfully");
				
				 return "Exception";
			}

		}

		return "Exception";
	}

	@PostMapping("/upldisSpool6PmFile")
	public String upldisSpool6PmFile(Model m, @RequestParam("disVal") String disVal,
			@RequestParam("disbursalDate") String spoolDate, @RequestParam("spool") String spool, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (spoolDate == null || spoolDate.isEmpty() || spool == null || spool.isEmpty()) {

			m.addAttribute("validationMessage", "Please select Date and Time before upload");
			return "Exception";
		}

		String tableName = "tbl_disbursalspool6PM";

		if (disVal.contains("disVal")) {

			int i;
			i = uplserviceimpl.uplDis6PMSpool();

			uplserviceimpl.insertSpoolData(tableName, spoolDate, spool);

	
			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_disbursalspool6PM] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			
			Jdbctemplate.update("update [payout].[dbo].[tbl_disbursalspool6PM] set upl_name = '" + userName + "'");
			
			Jdbctemplate.update(
					"INSERT INTO [payout].[dbo].[tbl_CentrDisbursalSpoolConso] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
							+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_CentrDisbursalSpoolConso] c WHERE c.REQNNO = d.REQNNO )");

//			Jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMergerdisbursalspool] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
//					+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_ClientMergerdisbursalspool] c WHERE c.REQNNO = d.REQNNO )");

//			Jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_ClientMergerdisbursalspool] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]");

//			Jdbctemplate.update("update [payout].[dbo].[tbl_ClientMergerdisbursalspool] set SpoolFlag6PM='Y'  where SpoolFlag6PM is null");
			
//			System.out.println("Value of i = " + i);
			
			if (i == 2) {
				
//				 System.out.println("Inside i == 2");
				 
			    m.addAttribute("validationMessageass","Filename should be DisbursalSpoolFile6PM and file format must be .xlsx");
			    
			    return "Exception";
			}
			
		
			if (i == 1) {

//				 System.out.println("Inside i == 1");
				 
				m.addAttribute("validationMessageass", "Disbursal Spool File 6PM uploaded sucessfully");
				
//				 System.out.println("Message added successfully");
				 
				 return "Exception";


			} else {
				
//				 System.out.println("Inside else");
				
				m.addAttribute("notvalidationMessageass", "Disbursal Spool File 6pm uploaded Unsucessfully");
				
				 return "Exception";
			}

		}

		return "Exception";
	}

	@PostMapping("/upldisSpool8PmFile")
	public String upldisSpool8PmFile(Model m, @RequestParam("disVal") String disVal,
			@RequestParam("disbursalDate") String spoolDate, @RequestParam("spool") String spool, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		
		if (spoolDate == null || spoolDate.isEmpty() || spool == null || spool.isEmpty()) {

			m.addAttribute("validationMessage", "Please select Date and Time before upload");
			return "Exception";
		}

		String tableName = "tbl_disbursalspool8PM";
		
		

		if (disVal.contains("disVal")) {

			int i;
			i = uplserviceimpl.uplDis8PMSpool();

			uplserviceimpl.insertSpoolData(tableName, spoolDate, spool);

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_disbursalspool8PM] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[tbl_disbursalspool8PM] set upl_name = '" + userName + "'");
			Jdbctemplate.update(
					"INSERT INTO [payout].[dbo].[tbl_CentrDisbursalSpoolConso] SELECT * FROM [payout].[dbo].[tbl_disbursalspool]\r\n"
							+ "		  d WHERE NOT EXISTS ( SELECT 1 FROM [payout].[dbo].[tbl_CentrDisbursalSpoolConso] c WHERE c.REQNNO = d.REQNNO )");

			if (i == 2) {
			    m.addAttribute("validationMessageass","Filename should be DisbursalSpoolFile8PM and file format must be .xlsx");
			    
			    return "Exception";
			}

			if (i == 1) {

				m.addAttribute("validationMessageass", "Disbursal Spool File 8PM uploaded sucessfully");
				   return "Exception";

			} else {
				m.addAttribute("notvalidationMessageass", "Disbursal Spool File 8pm uploaded Unsucessfully");
				   return "Exception";
			}

		}

		return "Exception";
	}

	@PostMapping("/upldisTotFile")
	public String upldisTotFile(Model m, @RequestParam("distotVal") String distotVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (distotVal.contains("distotVal")) {

			Jdbctemplate.update("Truncate table  [payout].[dbo].[tbl_DisbursalTOTFile] ");

			int i;
			i = uplserviceimpl.uplDisTotSpool();

			Jdbctemplate.update(
					"update [payout].[dbo].[tbl_DisbursalTOTFile] set  [upl_date] =(SELECT CAST( GETDATE() AS Date) ) where [upl_date] is null");
			Jdbctemplate.update("update [payout].[dbo].[tbl_DisbursalTOTFile] set upl_name = '" + userName + "'");
////			Jdbctemplate.update(
//					"with cte as(select * from [payout].[dbo].[tbl_DisbursalTOTFile] t1 where t1.[upl_date] = (select max([upl_date]) from [payout].[dbo].[tbl_DisbursalTOTFile] t2 where t2.[REQNNO] = t1.[REQNNO]) )update cte set PRNFlag='Y'");

			if (i == 1) {
				m.addAttribute("validationMessage", "Disbursal TOT File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Disbursal TOT File uploaded Unsucessfully");
			}

		}

		return "header";
	}

	@PostMapping("/uplBaseFile")
	public String uplBaseFile(Model m, @RequestParam("recbaseVal") String recbaseVal, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		if (recbaseVal.contains("recbaseVal")) {

			int i;
			i = uplserviceimpl.uplReconBase();

			Jdbctemplate.update("update [payout].[dbo].[tbl_ReconBaseFile] set upl_name = '" + userName + "'");

			if (i == 1) {
				m.addAttribute("validationMessage", "Base File uploaded sucessfully");
			} else {
				m.addAttribute("validationMessage", "Base File not uploaded sucessfully");
			}

		}

		return "header";
	}

}