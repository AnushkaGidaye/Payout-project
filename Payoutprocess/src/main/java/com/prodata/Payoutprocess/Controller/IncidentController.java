package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.IncidentService;
import com.prodata.Payoutprocess.model.IncidentModel;

@Controller
@RequestMapping("/IncidentProcess")
public class IncidentController {
	
	@Autowired
	IncidentService incidentService;

	@Autowired
	ApplicationContext context;
	
	
//	@PostMapping("/viewList")
//	public String getIncidentReport(Model model,HttpSession s) {
//		
//
//
//	    List<IncidentModel> incidentList = incidentService.getAllIncidents(s);
//	    
//
//	    
//	    model.addAttribute("incidentList", incidentList);
//
//	    return "ViewIncident";
//	}
//	
	
	
//	@PostMapping("/viewList")
	@RequestMapping(value = "/viewList", method = {RequestMethod.GET, RequestMethod.POST})
	public String getIncidentReport(
	        @RequestParam(value = "reportedBy", required = false) String reportedBy,
	        @RequestParam(value = "month", required = false) String month,
	        Model model,
	        HttpSession s) {

	  
	    List<String> reportedByList = incidentService.getReportedByList(s);

	    List<IncidentModel> incidentList;
	   
	    if (month != null && !month.isEmpty()) {
	     
	        incidentList = incidentService.getIncidentByMonthAndReportedBy(month, reportedBy, s);
	    } 

	    else if (reportedBy != null && !reportedBy.trim().isEmpty()) {
	   
	        incidentList = incidentService.getIncidentByReportedBy(reportedBy, s);
	    } else {
	        // All data
	        incidentList = incidentService.getAllIncidents(s);
	    }
	    
	    BigDecimal grandTotalPenalty = BigDecimal.ZERO;

	    for (IncidentModel inc : incidentList) {
	        String penaltyStr = inc.getPenalty();
	        if (penaltyStr != null && !penaltyStr.trim().isEmpty()) {
	            try {
	                grandTotalPenalty = grandTotalPenalty.add(new BigDecimal(penaltyStr));
	            } catch (NumberFormatException e) {
	                // ignore invalid penalty value
	            }
	        }
	    }

	    model.addAttribute("reportedByList", reportedByList);
	    model.addAttribute("incidentList", incidentList);
	    model.addAttribute("selectedReportedBy", reportedBy);
	    model.addAttribute("selectedMonth", month);
	    model.addAttribute("grandTotalPenalty", grandTotalPenalty);



	    return "ViewIncident";
	}

	
//	@GetMapping("/viewList")
//	public String getIncidentReport(
//	        @RequestParam(value = "reportedBy", required = false) String reportedBy,
//	        Model model,
//	        HttpSession s) {
//
//	    // Dropdown साठी ReportedBy list
//	    List<String> reportedByList = incidentService.getReportedByList(s);
//
//	    List<IncidentModel> incidentList;
//
//	    if (reportedBy != null && !reportedBy.trim().isEmpty()) {
//	        // 🔹 Particular person cases
//	        incidentList = incidentService.getIncidentByReportedBy(reportedBy, s);
//	    } else {
//	        // 🔹 All cases
//	        incidentList = incidentService.getAllIncidents(s);
//	    }
//
//	    model.addAttribute("reportedByList", reportedByList);
//	    model.addAttribute("incidentList", incidentList);
//	    model.addAttribute("selectedReportedBy", reportedBy);
//
//	    return "ViewIncident";
//	}



	
	@GetMapping("/incidentReport")
	public String getIncidentReport(Model model) {

//	    List<IncidentModel> incidentList = incidentService.getAllIncidents(s);
//	    
//	    model.addAttribute("incidentList", incidentList);

	    return "IncidentReport";
	}


   @PostMapping("/saveIncident")
	    public String saveIncident(@ModelAttribute IncidentModel incident) {

	        incidentService.saveIncident(incident);

	        return "IncidentReport";
	    }
	  
   
	@PostMapping("/exportfile")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("dropdown") String dropdown,@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, Model model, HttpSession s)
			throws IOException, IndexOutOfBoundsException {
		

		ResponseEntity<InputStreamResource> response = null;
		try {

			
//			RefundService export = null;
			ExportProcessor export = null;
		
			if (dropdown.equalsIgnoreCase(dropdown)) {   // done

				export =context.getBean(IncidentReportExport.class);

//			} else if ("Stale Reversal".equalsIgnoreCase(chequeddropdown)) { // done (Check Query Condition)
//
//				export = context.getBean(ChequeStaleReversalExport.class);

			}
		
			response = export.fileexport(startdate, enddate, s);

//			response = export.fileexport();

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

	
	
	  	

}
