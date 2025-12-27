package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Cncbased.ExRefundExportFile;
import com.prodata.Payoutprocess.model.SpoolModel;
import com.prodata.Payoutprocess.model.VendorModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Controller
@RequestMapping("/exportExcepFile")
public class ExceptionControllerExport {

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ExceptionRepo exceptionRepo;

	@GetMapping("/spooltime")
	public ResponseEntity<List<SpoolModel>> spoolfile() {

		List<SpoolModel> l = new ArrayList<SpoolModel>();
		try {
			l = exceptionRepo.spoolonedata();

		} catch (Exception e) {
			e.printStackTrace();
		}

		ResponseEntity<List<SpoolModel>> responce = new ResponseEntity<List<SpoolModel>>(l, HttpStatus.OK);
		//System.out.println(responce);
		return responce;

	}

	@GetMapping("/vendor")
	public ResponseEntity<List<VendorModel>> vendorfile() {

		List<VendorModel> p = new ArrayList<VendorModel>();

		try {
			p = exceptionRepo.vendoronedata();
			//System.out.println("error1");

		} catch (Exception e) {
			e.printStackTrace();
		}
		ResponseEntity<List<VendorModel>> responce = new ResponseEntity<List<VendorModel>>(p, HttpStatus.OK);
		//System.out.println(responce);
		return responce;

	}

	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> exportfile(
			@RequestParam("ExceptionElcDropdown") String ExceptionElcDropdown, Model model, HttpSession s,
			@RequestParam(value = "vendname", defaultValue = "") String vendname,
			@RequestParam(value = "splname", defaultValue = "") String splname,
	        @RequestParam(value = "startdate", defaultValue = "") String startdate,
			@RequestParam(value = "enddate", defaultValue = "") String enddate)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExcepExport export = null;

			if ("Assignee Attached CPD & ELE_LOAN CASES".equalsIgnoreCase(ExceptionElcDropdown)) {
				export = context.getBean(AssigneeAttachedCPDELELoanExport.class);
				response = export.fileexport(startdate, enddate, s,vendname,splname);

			} else if ("Assignee Attached_CPD & ELE_IPRU".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(AssigneeAttachedCPDELEIPRUExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("BO Run".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(BoExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("Confirmation Required_ELE & CPD LN LO".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ConfirmationRequiredELECPDLNLOExport.class);
				response = export.fileexport(startdate, enddate,s ,vendname,splname);

			} else if ("Confirmation required_Employer Employee".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ConfirmReqEmployerEmployeeExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("CPD DATA".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(CpdDateExport.class);
				response = export.fileexport(startdate, enddate, s,vendname,splname);

			} else if ("EFT controls to be implemented at Exception Level".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(EFTControlImplementedExcepLevelExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("ELE DATA".equalsIgnoreCase(ExceptionElcDropdown)) {

				//System.out.println("in  ============");

				export = context.getBean(ELEExport.class);
				response = export.fileexport(startdate, enddate,s, vendname,splname);

			} else if ("Exception above ₹1.00 Lakhs checking _CLAIM CASE".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(Excep1LakhCheckClaimExport.class);
				response = export.fileexport(startdate, enddate,s, vendname,splname);

			} else if ("Exception above ₹1.00 Lakhs checking_PRODATA".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(Excep1LakhCheckProdataExport.class);
				response = export.fileexport(startdate, enddate,s, vendname,splname);

			}

			else if ("Exception Cordys Report".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ExceptionClaimsProdataExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			}

			else if ("Exception Discrepancy Report.PRODATA".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ExceptionDiscrepancyReporPDExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("EXCEPTION FINAL REPORT ELE & CPD Cordys".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ExceptionEleCpdCordysExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("EXCEPTION FINAL REPORT ELE & CPD".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ExceptionELECPDExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("Medical Charges not deducted".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(MedicalChargesNotDeductedExport.class);
				response = export.fileexport(startdate, enddate, s,vendname,splname);

			}

			else if ("Servicing of Policies tagged under MWPA".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ServicingPoliciesMWPAExport.class);
				response = export.fileexport(startdate, enddate,s, vendname,splname);

			} else if ("Stamp duty not deducted".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(StampDutyNotDeductedExport.class);
				response = export.fileexport(startdate, enddate, s,vendname,splname);

			} else if ("UploadSingleExceptionBulkFile".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(UploadSingleExceptionBulkExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);

			} else if ("Process confirmation - NPS EXCEPTION".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ProcessConNpsExcepExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);
			}  else if ("Need To Be check Lifeasia".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(ExceptionNeedCheckLifeasiaExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);
			} else if ("Need to check DE Assignee".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(NeedCheckAssigneeExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);
			} else if ("Need to check DE MWPA".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(NeedcheckDeMWPAExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);
			} else if ("AssigneeMWPACasesMIS".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(AssigneeMWPACasesMISExport.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);
			} else if ("Ex-RefundExport".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = (ExcepExport) context.getBean(ExRefundExportFile.class);
				response = export.fileexport(startdate, enddate,s,vendname, splname);
				jdbctemplate.update("update tbl_ExRefund set DownloadFlag='Y' where upl_date  between '"+ startdate + "' and '" + enddate + "'");
			} 

			
			
			
			else if ("All".equalsIgnoreCase(ExceptionElcDropdown)) {

				export = context.getBean(AssigneeAttachedCPDELELoanExport.class);
				export.fileexport(startdate, enddate, s,vendname,splname);
				
				export = context.getBean(AssigneeAttachedCPDELEIPRUExport.class);
				export.fileexport(startdate, enddate, s,vendname,splname);
				
                export = context.getBean(BoExport.class);
				export.fileexport(startdate, enddate, s,vendname,splname);
                
				export = context.getBean(ConfirmationRequiredELECPDLNLOExport.class);
				export.fileexport(startdate, enddate,s, vendname,splname);
				
				export = context.getBean(ConfirmReqEmployerEmployeeExport.class);
				export.fileexport(startdate, enddate,s, vendname,splname);
               
				export = context.getBean(CpdDateExport.class);
				export.fileexport(startdate, enddate,s ,vendname,splname);
				
				export = context.getBean(EFTControlImplementedExcepLevelExport.class);
			    export.fileexport(startdate, enddate,s, vendname,splname);
				

				export = context.getBean(ELEExport.class);
				export.fileexport(startdate, enddate,s,vendname, splname);
				
				export = context.getBean(Excep1LakhCheckClaimExport.class);
				export.fileexport(startdate, enddate, s,vendname,splname);


				export = context.getBean(Excep1LakhCheckProdataExport.class);
			    export.fileexport(startdate, enddate,s, vendname,splname);
				
				export = context.getBean(ExceptionClaimsProdataExport.class);
			    export.fileexport(startdate, enddate,s,vendname, splname);
				
				export = context.getBean(ExceptionDiscrepancyReporPDExport.class);
				export.fileexport(startdate, enddate, s,vendname,splname);
				
				export = context.getBean(ExceptionEleCpdCordysExport.class);
				export.fileexport(startdate, enddate,s,vendname, splname);
				
				export = context.getBean(ExceptionELECPDExport.class);
				export.fileexport(startdate, enddate,s, vendname,splname);

				export = context.getBean(MedicalChargesNotDeductedExport.class);
				export.fileexport(startdate, enddate, s,vendname,splname);


				export = context.getBean(ServicingPoliciesMWPAExport.class);
				export.fileexport(startdate, enddate,s,vendname, splname);
				
				export = context.getBean(StampDutyNotDeductedExport.class);
				export.fileexport(startdate, enddate,s, vendname,splname);
				
				export = context.getBean(UploadSingleExceptionBulkExport.class);
			    export.fileexport(startdate, enddate,s,vendname,splname);
				

				export = context.getBean(ProcessConNpsExcepExport.class);
			    export.fileexport(startdate, enddate ,s,vendname,splname);





			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}
}
