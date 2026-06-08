package com.prodata.Payoutprocess.Companyinitiated;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.prodata.Payoutprocess.Companyinitiated.Annuity_MIS_Exportfile;


import com.prodata.Payoutprocess.Service.ExportProcessor;

@Controller
@RequestMapping("/annuityExport")
public class Annuity_ExportController {

	@Autowired
	ApplicationContext context;

//	@PostMapping("/exportFileAnnuity")
//	public ResponseEntity<InputStreamResource> Exportfile(@RequestParam("annuityDropDown") String annuityDropDown,
//			Model model, @RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
//			HttpSession s) throws IOException, IndexOutOfBoundsException {
//		
//		
//		ResponseEntity<InputStreamResource> response = null;
//		try {
//
//			ExportProcessor export1 = null;
//			
//			System.out.println("annuityDropDown = " + annuityDropDown);
//			String export = null;
//			System.out.println("export = " + export);
//
//
//			if ("Annuity File".equalsIgnoreCase(annuityDropDown)) {
//
//				export1 = context.getBean(Annuity_FileExport.class);
//
//			}
//			
//			else if ("Annuity EPM File".equalsIgnoreCase(annuityDropDown)) {
//
//				export1 = context.getBean(Annuity_EPM_FileExport.class);
//
//			}
//			
//			else if ("Annuity MIS File".equalsIgnoreCase(annuityDropDown)) {
//
//				export1 = context.getBean(Annuity_MIS_Exportfile.class);
//
//			}
//
//			response = export1.fileexport(startdate, enddate, s);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//		return response;
//
//	}
//
//}
	
	@PostMapping("/exportFileAnnuity")
	public ResponseEntity<InputStreamResource> Exportfile(
	        @RequestParam("annuityDropDown") String annuityDropDown,
	        Model model,
	        @RequestParam("startdate") String startdate,
	        @RequestParam("enddate") String enddate,
	        HttpSession s) throws IOException {

	    ResponseEntity<InputStreamResource> response = null;

	    try {

	        ExportProcessor export1 = null;

	        System.out.println("===== EXPORT START =====");
	        System.out.println("annuityDropDown = " + annuityDropDown);
	        System.out.println("startdate = " + startdate);
	        System.out.println("enddate = " + enddate);

	        if ("Annuity File".equalsIgnoreCase(annuityDropDown)) {

	            System.out.println("Annuity File Bean Selected");
	            export1 = context.getBean(Annuity_FileExport.class);

	        } else if ("Annuity EPM File".equalsIgnoreCase(annuityDropDown)) {

	            System.out.println("Annuity EPM File Bean Selected");
	            export1 = context.getBean(Annuity_EPM_FileExport.class);

	        } else if ("Annuity MIS Exportfile".equalsIgnoreCase(annuityDropDown)) {

	            System.out.println("Annuity MIS Exportfile Bean Selected");
	            export1 = context.getBean(Annuity_MIS_Exportfile.class);

	        }

	        System.out.println("export1 = " + export1);

	        if (export1 == null) {
	            throw new RuntimeException(
	                    "No ExportProcessor mapped for dropdown value : " + annuityDropDown);
	        }

	        System.out.println("Before fileexport()");

	        response = export1.fileexport(startdate, enddate, s);

	        System.out.println("After fileexport()");
	        System.out.println("response = " + response);

	        if (response == null) {
	            System.out.println("WARNING : fileexport() returned NULL");
	        }

	        System.out.println("===== EXPORT END =====");

	    } catch (Exception e) {

	        System.out.println("===== ERROR =====");
	        e.printStackTrace();
	    }

	    return response;
	}
}