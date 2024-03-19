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
import com.prodata.Payoutprocess.Service.BaseFileT_01Service;
import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Controller
@RequestMapping("/baseFileT_01")
public class BaseFile_T01Controller {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileUploadRepo baseFileUploadRepo;
	
	@Autowired
	BaseFileT_01Service basefileservices;

	@Autowired
	BaseFileT_180Service baseFileServices;
	
	
	
	@GetMapping("/baseFileStatus")
	public String baseFileStatus(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<UserModel> empIdList = baseFileUploadRepo.fetchEmpId();
			m.addAttribute("empIdList", empIdList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount01();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SamplingStatust04";

	}
	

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

			int countOfuser = basefileservices.getLatestCountPartial(empId, currentdate);

			basefileservices.updateUserPartial(empId);
			getData = basefileservices.getappDetailsPartial(u.getEmpid());
			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfUser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_01";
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

			int countOfuser = basefileservices.getLatestCountNtbc(empId, currentdate);

			basefileservices.updateUserNtbc(empId);
			getData = basefileservices.getappDetailsNtbc(u.getEmpid());
			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfUser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_01";
	}
	
	
	@GetMapping("/Discrepancy")
	public String Discrepancy(Model m, HttpSession s, @RequestParam("status") String status) {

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

			int countOfuser = basefileservices.getLatestCountNtbc(empId, currentdate);

			basefileservices.updateUserdiscrepany(empId);
			getData = basefileservices.getappDetailsDiscrepancy(u.getEmpid());
			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfUser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_01";
	}

	// ==============================DATA ENTRY===========================
	@GetMapping("dataEntryT1")
	public String dataEntry(Model m, HttpSession s, @RequestParam("status") String status) {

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

			int countOfuser = basefileservices.getLatestDataEntryCount(empId, currentdate);

			basefileservices.updateDataEntry(empId);
			getData = basefileservices.getappDetailsDataEntry(u.getEmpid());
			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfUser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_01";
	}
	//=====================================END==================================//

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

			} else if ("dataEntryT1".equalsIgnoreCase(status)) {
				
				getData = basefileservices.searchpolicyDataEntry(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status",status);
				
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
	public String savedata(@RequestParam("policyno") String policyno, @RequestParam("status") String status,@RequestParam("Vaccountnumber") String Vaccountnumber,@RequestParam("ifsccode") String ifsccode,
			@ModelAttribute BaseFile coinitiated, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			if ("partialOk".equalsIgnoreCase(status)) {

				basefileservices.insertpartialok(coinitiated, policyno);

				return "redirect:/baseFileT_01/partialOk?status=" + status;

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				basefileservices.insertneedtobecheck(coinitiated, policyno);

				return "redirect:/baseFileT_01/NeedToBeCheck?status=" + status;

			} else if ("dataEntryT1".equalsIgnoreCase(status)) {
				basefileservices.insertDataEntry(coinitiated, policyno, Vaccountnumber,ifsccode);
				
				return "redirect:/baseFileT_01/dataEntryT1?status=" + status;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_01";

	}

}
