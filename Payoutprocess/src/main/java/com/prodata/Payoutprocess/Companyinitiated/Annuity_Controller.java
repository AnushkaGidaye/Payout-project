package com.prodata.Payoutprocess.Companyinitiated;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.UserModel;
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

	@GetMapping("/partialOk")
	public String partialOk(Model m, HttpSession s, @RequestParam("status") String status) {

		try {

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			AnnuityFile getData = null;

			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = annuityservices.getLatestCountPartial(userName, currentdate);

			annuityservices.updateUserPartial(empId);
			getData = annuityservices.getappDetailsPartial(u.getEmpid());
			// List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			// m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "AnnuityDataEntry";

	}

}
