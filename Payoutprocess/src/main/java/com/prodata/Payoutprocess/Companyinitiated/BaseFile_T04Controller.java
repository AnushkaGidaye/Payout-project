package com.prodata.Payoutprocess.Companyinitiated;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Controller.ValidateSession;
import com.prodata.Payoutprocess.Service.BaseFileT_04Service;
import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.UserModel;

@Controller
@RequestMapping("/baseFileT_04")
public class BaseFile_T04Controller {

	@Autowired
	BaseFileT_04Service basefileservices;

	@Autowired
	BaseFileT_180Service baseFileServices;

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/partialOk")
	public String partialOk(Model m, HttpSession s, @RequestParam("status") String status) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			BaseFile getData = null;

			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = basefileservices.getLatestCountPartial(userName, currentdate);

			basefileservices.updateUserPartial(empId);
			getData = basefileservices.getappDetailsPartial(u.getEmpid());

			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfUser1", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_04";
	}

	@GetMapping("/NeedToBeCheck")
	public String NeedToBeCheck(Model m, HttpSession s, @RequestParam("status") String status) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			BaseFile getData = null;
			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = basefileservices.getLatestCountNtbc(userName, currentdate);

			basefileservices.updateUserNtbc(empId);
			getData = basefileservices.getappDetailsNtbc(u.getEmpid());
			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfUser1", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_04";
	}

//	@GetMapping("/Discrepancy")
//	public String Discrepancy(Model m, HttpSession s, @RequestParam("status") String status) {
//
//		try {
//
//			if (!ValidateSession.validateUser(s)) {
//
//				return "redirect:/user/validateUser";
//			}
//
////			String currentdate = jdbctemplate.queryForObject(
////					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
////					String.class);
//
//			BaseFile getData = null;
//			UserModel u = (UserModel) s.getAttribute("user");
//			String empId = u.getEmpid();
//
//// 			String userName = jdbctemplate.queryForObject(
//// 					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);
//
//		//	int countOfuser = basefileservices.getLatestCountDiscrepancy();
//
//		//	basefileservices.updateUserNtbc(empId);
//			getData = basefileservices.gett4Discrepancy(u.getEmpid());
//			List<String> displaydata = baseFileServices.discripancytag();
//
//			m.addAttribute("getData", getData);
//		//	m.addAttribute("countOfUser1", countOfuser);
//			m.addAttribute("displaydata", displaydata);
//		 //	m.addAttribute("userName", userName);
//		//	m.addAttribute("currentdate", currentdate);
//			s.setAttribute("status", status);
//			m.addAttribute("status", status);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//
//		return "CompanyInitiatedT_04";
//	}
//	
	@ResponseBody
	@GetMapping("/Search")
	public BaseFile search(@RequestParam("policyNo") String policyData, Model m, @RequestParam("status") String status,
			HttpSession s) {

		try {

			BaseFile getData = null;

			if ("partialOk".equalsIgnoreCase(status)) {

				getData = basefileservices.searchpolicyPartialOk(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				getData = basefileservices.searchpolicyNeedToBeCheck(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);

			}

			return getData;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}

	@PostMapping("/Back")
	public String back() {
		return "BaseFile";
	}

	@PostMapping("/save")
	public String savedata(@RequestParam("policyno") String policyno, @RequestParam("status") String status,
			@ModelAttribute BaseFile coinitiated) {

		try {

			if ("partialOk".equalsIgnoreCase(status)) {

				// if(!coinitiated.getVaccountnumber().equals(db) || coinitiated.

				BaseFile dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);

				if (!coinitiated.getIfsccode().equals(dbBaseFile.getIfsccode())
						|| (!coinitiated.getVaccountnumber().equals(dbBaseFile.getVaccountnumber()))) {

					basefileservices.insertpartialok(coinitiated, policyno, true);
				} else {
					basefileservices.insertpartialok(coinitiated, policyno, false);
				}

				return "redirect:/baseFileT_04/partialOk?status=" + status;

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				basefileservices.insertneedtobecheck(coinitiated, policyno);

				return "redirect:/baseFileT_04/NeedToBeCheck?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_04";

	}

}
