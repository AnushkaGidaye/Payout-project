package com.prodata.Payoutprocess.Controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.impl.ExceptionServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ExceptionRepo;
import com.prodata.Payoutprocess.repo.impl.ExceptionRepoImpl;

@Controller
@RequestMapping("/Exfileupload")
public class ExceptionController {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ExceptionRepo exceptionRepo;

	@Autowired
	ExceptionServiceImpl ExceptionService;
	
	@Autowired
	ExceptionRepoImpl excption;

	@GetMapping("/uplexcepfile")
	public String uplexcepfile(Model m) {

		List<String> FileNameList = exceptionRepo.exceptionFileName();
		m.addAttribute("FileNameList", FileNameList);

		System.out.println("list =" + FileNameList);

		return "Exception";
	}

	@GetMapping("/exceuteQuery")
	public String exceuteQuery() {
		exceptionRepo.excuteQuery();

		return "Exception";

	}
	

	@GetMapping("/discrpancy")
	public String discrpancy(Model m) {

		List<String> FileNameList = exceptionRepo.exceptionFileName();
		m.addAttribute("FileNameList", FileNameList);

		System.out.println("list =" + FileNameList);

		return "Discrapancy";
	}

	@GetMapping("/excepupload")
	public String excepupload(@RequestParam("dropdownfiles") String dropdownfiles, Model m, HttpSession s) {

		List<String> FileNameList = exceptionRepo.exceptionFileName();
		m.addAttribute("FileNameList", FileNameList);
		

		if ("DisbursalSpoolCases".equalsIgnoreCase(dropdownfiles)) { // database madhe jo name ahe file cha to samme
																		// name
			String i = ""; // lihycha ani tyla match karycha

			i = ExceptionService.UploadDisbursalSpool();// file upload karan ek service ahe mhnun service cha obj banun
			// method call kelA AHE

			System.out.println("===" + i);
			if (i == "sucess_disbursalspool") { // service madhe return madhun yeto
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

		} else if ("BulkSingleExptProcessingPoolCases".equals(dropdownfiles)) {
			String k = "";
			k = ExceptionService.uplBulkExptCasefile();
			
			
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
			System.out.println("Instru");
			String p = "";
			p = ExceptionService.uplMedicalTriggerCasesfile();
			System.out.println("in instru");

			if (p == "sucessMedicalTrigger") {
				System.out.println("instru success");
				m.addAttribute("validationMessageass", "Medical Trigger Cases File Uploaded Sucessfully ...");
			} else if (p == "wrong") {
				m.addAttribute("notvalidationMessageass", "Please Check File and Column");
			}

		}

		else if ("Payout Collection Prompt".equals(dropdownfiles)) {
			String q = "";
			q = ExceptionService.uplPayoutCollectionPromptfile();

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
    public String  discrpupload(@RequestParam("dropdownfiles") String dropdownfiles, Model m, HttpSession s) {
		
		
//		List<String> FileNameList = exceptionRepo.exceptionFileName();
//		m.addAttribute("FileNameList", FileNameList);
		
		UserModel user =(UserModel) s.getAttribute("user");
		String userName=user.getEmpid();		

		System.out.println(userName+"User Name");
		System.out.println("in");
		
    
		if ("Exception Discrepancy Report PRODATA".equalsIgnoreCase(dropdownfiles)) { // database madhe jo name ahe file cha to samme
			// name
            String i = ""; // lihycha ani tyla match karycha

         i = ExceptionService.UploadExceptionDiscrepancyReport(userName);// file upload karan ek service ahe mhnun service cha obj banun
        // method call kelA AHE

          if (i == "sucess_ExceptionDiscrepancy") { // service madhe return madhun yeto
          m.addAttribute("validationMessageass", "Exception Discrepancy Report.PRODATA File Uploaded Sucessfully ...");
           } else if (i == "wrong") {
          m.addAttribute("notvalidationMessageass", "Please Check File and Column");
          }

          }else if ("Exception Mail Action File".equalsIgnoreCase(dropdownfiles)) {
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
}
