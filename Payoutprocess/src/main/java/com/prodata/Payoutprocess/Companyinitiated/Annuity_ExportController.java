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

import com.prodata.Payoutprocess.Service.ExportProcessor;

@Controller
@RequestMapping("/annuityExport")
public class Annuity_ExportController {

	@Autowired
	ApplicationContext context;

	@PostMapping("/exportFileAnnuity")
	public ResponseEntity<InputStreamResource> Exportfile(
			@RequestParam("annuityDropDown") String annuityDropDown, Model model,
			@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, HttpSession s)
			throws IOException, IndexOutOfBoundsException {

		ResponseEntity<InputStreamResource> response = null;
		try {

			ExportProcessor export = null;
			
			System.out.println("-------- " + annuityDropDown);

			if ("Annuity File".equalsIgnoreCase(annuityDropDown)) {

				export = context.getBean(Annuity_FileExport.class);

			}
			response = export.fileexport(startdate, enddate, s);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return response;

	}

}
