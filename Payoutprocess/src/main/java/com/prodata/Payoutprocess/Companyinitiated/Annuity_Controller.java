package com.prodata.Payoutprocess.Companyinitiated;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.repo.AnnuityRepo;

@Controller
@RequestMapping("/annuity")
public class Annuity_Controller {

	@Autowired
	AnnuityRepo annuityRepo;

	@Autowired
	AnnuityServices annuityservices;

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/annuityPage")
	public String annuityPage(Model m) {

		List<String> uploadList = annuityRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		
		return "Annuity";

	}

	@PostMapping("/exeQuery")
	public String exeQuery(Model m) {

		List<String> uploadList = annuityRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		annuityservices.exeQuery();

		return "Annuity";
	}
}
