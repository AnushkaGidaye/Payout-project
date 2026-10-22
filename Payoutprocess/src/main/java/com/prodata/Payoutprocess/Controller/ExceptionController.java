package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.Service.impl.ExceptionServiceImpl;
import com.prodata.Payoutprocess.UploadSP.UplServiceImpl;
import com.prodata.Payoutprocess.model.FileDetails;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ExceptionAssigneeMWPARepo;
import com.prodata.Payoutprocess.repo.ExceptionRepo;
import com.prodata.Payoutprocess.repo.impl.ExceptionRepoImpl;

@Controller
@RequestMapping("/Exfileupload")
public class ExceptionController {

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ExceptionRepo exceptionRepo;

	@Autowired
	ExceptionServiceImpl ExceptionService;

	
	@Autowired
	CncFileExportService cncexportservice;
	
	@Autowired
	ExceptionRepoImpl excption;
	
	@Autowired
	JdbcTemplate Jdbctemplate;

	@Autowired
	UplServiceImpl uplserviceimpl;


	
	
	



	
	@GetMapping("/uplexcepfile")
	public String uplexcepfile(Model m) {

		List<String> FileNameList = exceptionRepo.exceptionFileName();
		m.addAttribute("FileNameList", FileNameList);

		//System.out.println("list =" + FileNameList);
		

//	    System.out.println(">>> uplexcepfile HIT <<<");

	    List<Object[]> list = exceptionRepo.getFileWiseCount();
	    List<FileDetails> fileList = new ArrayList<>();

	    for (Object[] obj : list) {
	    	
	        int count = Integer.parseInt(obj[1].toString());
	        int exCount = Integer.parseInt(obj[2].toString());

	        if (count == 0) {
	            continue;
	        }

	        FileDetails fd = new FileDetails();
	        fd.setFileName(obj[0].toString());
	        fd.setRecordCount(Integer.parseInt(obj[1].toString()));
	        fd.setExCount(Integer.parseInt(obj[2].toString()));

	        fileList.add(fd);
	    }

	    m.addAttribute("fileData", fileList);

	    return "Exception"; 

	}

	@GetMapping("/exceuteQuery")
	public String exceuteQuery() {

		exceptionRepo.excuteQuery();

		return "Exception";

	}
	
	@GetMapping("/excuteQueryEx")
	public String excuteQuery() {

		cncexportservice.executquery();
		return "Exception";
	}

	

	@GetMapping("/exceuteMwpaQuery")
	public String exceuteMwpaQuery() {

		exceptionRepo.excMwpaQuery();

		return "ExcepMWPAAssignee";

	}

	@GetMapping("/discrpancy")
	public String discrpancy(Model m) {

		List<String> FileNameList = exceptionRepo.exceptionFileName();
		m.addAttribute("FileNameList", FileNameList);

		//System.out.println("list =" + FileNameList);

		return "Discrapancy";
	}

	@GetMapping("/MWPAAssignee")
	public String MWPAAssignee(Model m) {
		return "ExcepMWPAAssignee";
	}

	@GetMapping("/excepupload")
	public String excepupload(@RequestParam("dropdownfiles") String dropdownfiles, Model m, HttpSession s) {

		//System.out.println("inn------------------------------");

		List<String> FileNameList = exceptionRepo.exceptionFileName();
		m.addAttribute("FileNameList", FileNameList);

		if ("DisbursalSpoolCases".equalsIgnoreCase(dropdownfiles)) { 
			String i = ""; 
			i = ExceptionService.UploadDisbursalSpool();

			//System.out.println("===" + i);
			if (i == "sucess_disbursalspool") { 
				m.addAttribute("validationMessageass", "Disbursal Spool File Uploaded Sucessfully ...");
			} else if (i == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Disbursal Cordys TOT".equalsIgnoreCase(dropdownfiles)) {
			String j = "";

			j = ExceptionService.Uploaddisbursaltotfile();

			if (j == "sucessDisbursalTot") {
				m.addAttribute("validationMessageass", "Disbursal  Cordys TOT File Uploaded Sucessfully ...");
			} else if (j == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}
//
//		} else if ("BulkSingleExptProcessingPoolCases".equals(dropdownfiles)) {
//
//			//System.out.println("inn+++++++++++++++++++++++++++++++++");
//			// String k = "";
//			String k = ExceptionService.uplBulkExptCasefile();  sucessBulkSingle
//
//			if (k == "sucessBulkSingle") {
//				m.addAttribute("validationMessageass",
//						"Bulk Single Expt Processing Pool Cases File Uploaded Sucessfully ...");
//			} else if (k == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}
		} else if ("BulkSingleExptProcessingPoolCases".equals(dropdownfiles)) {

			//System.out.println("inn+++++++++++++++++++++++++++++++++");
			// String k = "";
			String k = ExceptionService.uplBulkExptCasefile();

			if (k == "sucessBulkSingle") {
				m.addAttribute("validationMessageass",
						"Bulk Single Expt Processing Pool Cases File Uploaded Sucessfully ...");
			} else if (k == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Exception Query".equals(dropdownfiles)) {
			String l = "";
			l = ExceptionService.uplExceptionQueryfile();

			if (l == "sucessExceptionQuery") {
				m.addAttribute("validationMessageass", "Exception Query File Uploaded Sucessfully ...");
			} else if (l == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Medical Trigger Cases".equals(dropdownfiles)) {
			//System.out.println("Instru");
			String p = "";
			p = ExceptionService.uplMedicalTriggerCasesfile();
			//System.out.println("in instru");

			if (p == "sucessMedicalTrigger") {
				//System.out.println("instru success");
				m.addAttribute("validationMessageass", "Medical Trigger Cases File Uploaded Sucessfully ...");
			} else if (p == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		}

		else if ("Payout Collection Prompt".equals(dropdownfiles)) {
			String q = "";
			q = ExceptionService.uplPayoutCollectionPromptfile();

			//System.out.println("inn******************");

			if (q == "sucessPayoutCollection") {
				m.addAttribute("validationMessageass", "Payout Collection Prompt File Uploaded Sucessfully ...");
			} else if (q == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("Nature of Refund".equals(dropdownfiles)) {
			String r = "";
			r = ExceptionService.uploadNatureofRefundfile();

			if (r == "sucessNatureofRefund") {
				m.addAttribute("validationMessageass", "Nature of Refund File Uploaded Sucessfully ...");
			} else if (r == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		else if ("BO PAY TYPE".equals(dropdownfiles)) {
			String v = "";

			v = ExceptionService.uplBoPayTypefile();

			if (v == "sucessbopaytype") {
				m.addAttribute("validationMessageass", "BO PAY TYPE File Uploaded Sucessfully ...");
			} else if (v == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("CONFIRMATION OK".equals(dropdownfiles)) {
			String t = "";
			t = ExceptionService.uploadConfirmationOkfile();

			if (t == "sucessconfirmationok") {
				m.addAttribute("validationMessageass", "CONFIRMATION OK File Uploaded Sucessfully ...");
			} else if (t == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		else if ("Policy Status".equals(dropdownfiles)) {
			String z = "";
			z = ExceptionService.uploadPolicyStatusfile();

			if (z == "sucessPolicystatus") {
				m.addAttribute("validationMessageass", "Policy Status File Uploaded Sucessfully ...");
			} else if (z == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		else if ("Exception Master Check List".equals(dropdownfiles)) {
			String y = "";
			y = ExceptionService.uploadExceptionMasterCheckListfile();

			if (y == "sucessExceptionCheckList") {
				m.addAttribute("validationMessageass", "Exception Master Check List Uploaded Sucessfully ...");
			} else if (y == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		else if ("Exception Master Check List".equals(dropdownfiles)) {
			String y = "";
			y = ExceptionService.uploadExceptionMasterCheckListfile();

			if (y == "sucessExceptionCheckList") {
				m.addAttribute("validationMessageass", "Exception Master Check List Uploaded Sucessfully ...");
			} else if (y == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		else if ("Mail Request Reversal PRN File".equals(dropdownfiles)) {
			String x = "";
			x = ExceptionService.uploadExceptionMasterCheckListfile();

			if (x == "sucessMailReqReverPRN") {
				m.addAttribute("validationMessageass", "Mail Request Reversal PRN File Uploaded Sucessfully ...");
			} else if (x == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		} else if ("Exception Mail Action File".equals(dropdownfiles)) {
			String w = "";
			w = ExceptionService.uploadExceptionMasterCheckListfile();

			if (w == "sucessExcepMailAct") {
				m.addAttribute("validationMessageass", "Exception Master Check List Uploaded Sucessfully ...");
			} else if (w == "wrong") {
				m.addAttribute("notvalidationMessageass", "Plase Check File and Column");
			}

		}

		return "Exception";

	}

	@GetMapping("/discrpupload")
	public String discrpupload(@RequestParam("dropdownfiles") String dropdownfiles, Model m, HttpSession s) {

//		List<String> FileNameList = exceptionRepo.exceptionFileName();
//		m.addAttribute("FileNameList", FileNameList);

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();

		//System.out.println(userName + "User Name");
		//System.out.println("in");

		if ("Exception Discrepancy Report PRODATA".equalsIgnoreCase(dropdownfiles)) { // database madhe jo name ahe file
																						// cha to samme
			// name
			String i = ""; // lihycha ani tyla match karycha

			i = ExceptionService.UploadExceptionDiscrepancyReport(userName);// file upload karan ek service ahe mhnun
																			// service cha obj banun
			// method call kelA AHE

			if (i == "sucess_ExceptionDiscrepancy") { // service madhe return madhun yeto
				m.addAttribute("validationMessageass",
						"Exception Discrepancy Report.PRODATA File Uploaded Sucessfully ...");
			} else if (i == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Exception Mail Action File".equalsIgnoreCase(dropdownfiles)) {
			String j = "";

			j = ExceptionService.ExceptionMailAction(userName);

			if (j == "sucess_ExceptionMail") {

				m.addAttribute("validationMessageass", "Exception Mail Action File Uploaded Sucessfully ...");

			} else if (j == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("Mail Request Reversal PRN File".equals(dropdownfiles)) {
			String k = "";
			k = ExceptionService.MailRequestReversalPRN(userName);

			if (k == "sucess_MailRequestReversal") {
				m.addAttribute("validationMessageass", "Mail Request Reversal PRN File File Uploaded Sucessfully ...");
			} else if (k == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		}
		return "Discrapancy";
}

	@GetMapping("/mwpaAssupload")
	public String mwpaAssupload(@RequestParam("dropdownfiles") String dropdownfiles, Model m, HttpSession s) {

//		List<String> FileNameList = exceptionRepo.exceptionFileName();
////		m.addAttribute("FileNameList", FileNameList);
//		
//		UserModel user =(UserModel) s.getAttribute("user");
//		String userName=user.getEmpid();		
//
//		//System.out.println(userName+"User Name");
		//System.out.println("in");

		String filePath = "//192.168.6.211/Upload/Exception automation file/Assignee & MWPA input/";
		//System.out.println("path" + dropdownfiles);
		
		if ("TOT Electronic".equalsIgnoreCase(dropdownfiles)) { 
          String i = "";

         i = ExceptionService.UploadTotElectronic();

         //System.out.println("===" + i);
          if (i == "TOTElectronicsucess") { 
           m.addAttribute("validationMessageass", "TOT Electronic File Uploaded Sucessfully ...");
            } else if (i == "wrong") {
          m.addAttribute("notvalidationMessageass", "Please Check File and Column");
           }
          
		}  else if("Assignee BO".equalsIgnoreCase(dropdownfiles)) { 
              String p = "";

             p = ExceptionService.UploadAssigneeBO();

             //System.out.println("===" + p);
              if (p == "AssigneeBOsucess") { 
               m.addAttribute("validationMessageass", "Assignee BO File Uploaded Sucessfully ...");
                } else if (p == "wrong") {
              m.addAttribute("notvalidationMessageass", "Please Check File and Column");
                }
          } else if("Finops Payout Closure MIS".equalsIgnoreCase(dropdownfiles)) { 
                   
        	  String z = "";

                   z = ExceptionService.UploadFinopsPayoutClosureMIS();

                   jdbcTemplate.update(
           				"DELETE FROM [payout].[dbo].[tbl_FinopsPayoutClosureMIS] WHERE SUBSTRING(RecvdDate, 4, 2) <> RIGHT('00' + CAST(MONTH(GETDATE()) AS VARCHAR(2)), 2);");


                    if (z == "Finopssucess") { 
                     m.addAttribute("validationMessageass", "Finops Payout Closure MIS File Uploaded Sucessfully ...");
                      } else if (z == "wrong") {
                    m.addAttribute("notvalidationMessageass", "Please Check File and Column");
                      }
                    
           } else if("CordysVendor".equalsIgnoreCase(dropdownfiles)) { 
                String x = "";

                x = ExceptionService.UploadCordysVendor();

                 if (x == "CordysVendorsucess") { 
                  m.addAttribute("validationMessageass", "Cordys Vendor File Uploaded Sucessfully ...");
                   } else if (x == "wrong") {
                 m.addAttribute("notvalidationMessageass", "Please Check File and Column");
                   }
                 
           }else if("Need To Check DE".equalsIgnoreCase(dropdownfiles)) { 
                 String y = "";

                 y = ExceptionService.UploadNeedToCheckDE();

                  if (y == "NeedToChecksucess") { 
                   m.addAttribute("validationMessageass", "Cordys Vendor File Uploaded Sucessfully ...");
                    } else if (y == "wrong") {
                  m.addAttribute("notvalidationMessageass", "Please Check File and Column");
                    }

           }
                    


	//	--------------------java through code------------------------------------
//           else if ("TOT Electronic".equalsIgnoreCase(dropdownfiles)) {
//			// name
//			String i = "";
//			//System.out.println("filein");
//			// String filePath = "//192.168.6.211/upload/Web
//			// Reversal/ElectronicDisbursal/Input/";
//			ExceptionAssigneeMWPARepo fileupload = null;
//			filePath = filePath + "TOT Electronic.xlsx";
//			fileupload = context.getBean(AssigneeMWPAController.class);
//			String response = fileupload.fileUpload(new File(filePath), s);
//
//			// i = ExceptionService.UploadExceptionDiscrepancyReport(userName);
//
//			if (i == "TOTElectronicsucess") {
//				m.addAttribute("validationMessageass", "TOT Electronic File Uploaded Sucessfully ...");
//			} else if (i == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}
//
//		}
	else if ("TOT Cheque".equalsIgnoreCase(dropdownfiles)) {
			String j = "";

//			j = ExceptionService.ExceptionMailAction(userName);

			ExceptionAssigneeMWPARepo fileupload = null;
			filePath = filePath + "TOT Cheque.xlsx";
			fileupload = context.getBean(ExceptionTotChequeController.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (j == "sucessTOTCheque") {

				m.addAttribute("validationMessageass", "Exception TOT Cheque Uploaded Sucessfully ...");

			} else if (j == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		} else if ("MWPA_BO".equals(dropdownfiles)) {
			String k = "";

			ExceptionAssigneeMWPARepo fileupload = null;
			filePath = filePath + "MWPA_BO.xlsx";
			fileupload = context.getBean(ExceptionMwpaBOController.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (k == "sucess_MWPA_BO") {
				m.addAttribute("validationMessageass", "MWPA_BO File Uploaded Sucessfully ...");
			} else if (k == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

//		} else if ("Finops Payout Closure MIS".equals(dropdownfiles)) {
//			String l = "";
//
//			ExceptionAssigneeMWPARepo fileupload = null;
//			filePath = filePath + "Finops Payout Closure MIS.xlsx";
//			fileupload = context.getBean(FinopsPayoutClosureMISController.class);
//			String response = fileupload.fileUpload(new File(filePath), s);
//			
////			jdbcTemplate.update("DELETE FROM [payout].[dbo].[tbl_FinopsPayoutClosureMIS] WHERE MONTH(RecvdDate) <> MONTH(GETDATE())");
//			
//			if (l == "sucessFinopsPayout") {
//				m.addAttribute("validationMessageass", "Finops Payout Closure MIS File Uploaded Sucessfully ...");
//			} else if (l == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}

		} else if ("DisbursalSpoolCases".equals(dropdownfiles)) {
			String M = "";
//			k = ExceptionService.MailRequestReversalPRN(userName);

			ExceptionAssigneeMWPARepo fileupload = null;
			filePath = filePath + "DisbursalSpoolCases.xls";
			fileupload = context.getBean(ExceptionDisbursalSpoolCasesController.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (M == "sucessDisbursalSpool") {
				m.addAttribute("validationMessageass", "DisbursalSpoolCases File Uploaded Sucessfully ...");
			} else if (M == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

//		} else if ("Assignee BO".equals(dropdownfiles)) {
//			String N = "";
//
//			ExceptionAssigneeMWPARepo fileupload = null;
//			filePath = filePath + "Assignee BO.xlsx";
//			fileupload = context.getBean(ExceptionAssigneeBoController.class);
//			String response = fileupload.fileUpload(new File(filePath), s);
//
//			if (N == "sucessAssignee") {
//				m.addAttribute("validationMessageass", "Assignee BO File Uploaded Sucessfully ...");
//			} else if (N == "wrong") {
//				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
//			}

		}else if ("Need To Be check Lifeasia".equals(dropdownfiles)) {
			String N = "";

			ExceptionAssigneeMWPARepo fileupload = null;
			filePath = filePath + "Need To Be check Lifeasia.xlsx";
			fileupload = context.getBean(ExceptionNeedCheckLifeasiaController.class);
			String response = fileupload.fileUpload(new File(filePath), s);

			if (N == "sucessLifeasia") {
				m.addAttribute("validationMessageass", "Need To Be check Lifeasia Uploaded Sucessfully ...");
			} else if (N == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		}
		
		
		return "ExcepMWPAAssignee";
	
	
}
	
	
	@PostMapping("/upldisSpoolFile")
	public String upldisSpoolFile(Model m, @RequestParam("dis9Val") String dis9Val, @RequestParam("disbursalDate") String spoolDate, @RequestParam("spool") String spool,HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		
		if (spoolDate == null || spoolDate.isEmpty() || spool == null || spool.isEmpty()) {

			m.addAttribute("validationMessage", "Please select Date and Time before upload");
			return "Exception";
		}

		String tableName = "tbl_disbursalspool9AM";

		if (dis9Val.contains("dis9Val")) {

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

	

}

	

	
