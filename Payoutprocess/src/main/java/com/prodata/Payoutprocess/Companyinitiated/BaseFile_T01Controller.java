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

		return "SamplingStatust01";

	}
	
	@GetMapping("/dataEntryT1")
	public String DataEntry (Model m, HttpSession s, @RequestParam("status") String status) {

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

			int countOfuser = basefileservices.getLatestCountDataEntry(userName, currentdate);

		//	basefileservices.updateUserPartial(empId);
			getData = basefileservices.getappDetailsDataEntry(u.getEmpid());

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

		return "CompanyInitiatedT_01DataEntry";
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

			int countOfuser = basefileservices.getLatestCountPartial();

		//	basefileservices.updateUserPartial(empId);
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

			int countOfuser = basefileservices.getLatestCountNtbc();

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

			int countOfuser = basefileservices.getLatestCountDiscrepancy();

//			basefileservices.updateUserdiscrepany(empId);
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
//	@GetMapping("dataEntryT1")
//	public String dataEntry(Model m, HttpSession s, @RequestParam("status") String status) {
//
//		try {
//
//			if (!ValidateSession.validateUser(s)) {
//
//				return "redirect:/user/validateUser";
//			}
//
//			String currentdate = jdbctemplate.queryForObject(
//					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
//					String.class);
//
//			BaseFile getData = null;
//			UserModel u = (UserModel) s.getAttribute("user");
//			String empId = u.getEmpid();
//
//			int countOfuser = basefileservices.getLatestDataEntryCount(empId, currentdate);
//
//			basefileservices.updateDataEntry(empId);
//			getData = basefileservices.getappDetailsDataEntry(u.getEmpid());
//			List<String> displaydata = baseFileServices.discripancytag();
//
//			m.addAttribute("getData", getData);
//			m.addAttribute("countOfUser", countOfuser);
//			m.addAttribute("displaydata", displaydata);
//			m.addAttribute("currentdate", currentdate);
//			s.setAttribute("status", status);
//			m.addAttribute("status", status);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//
//		return "CompanyInitiatedT_01DataEntry";
//	}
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
				m.addAttribute("status", status);
 		//		List<String> displaydata = baseFileServices.discripancytag();

			}
			else if ("Discrepancy".equalsIgnoreCase(status)) {

				getData = basefileservices.searchpolicyDiscrepancy(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);
 		//		List<String> displaydata = baseFileServices.discripancytag();
 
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
	public String savedata(@RequestParam("policyno") String policyno, @RequestParam("status") String status,@ModelAttribute BaseFile coinitiated, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

		
		try {
			BaseFile dbBaseFile = null;

			if (coinitiated.getT01_onersaccno() == null || coinitiated.getT01_onersifsc()== null) {
				dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
			}
			else if (coinitiated.getT01_onersaccno().equals("") || coinitiated.getT01_onersifsc().equals("")) {
				dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
			}  
  
			if (!ValidateSession.validateUser(s)) {
				return "redirect:/user/validateUser";
			}

			if ("partialOk".equalsIgnoreCase(status)) {
				
				if (coinitiated.getT01_onersaccno() == null || coinitiated.getT01_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_01/partialOk?status=" + status;
					
		 	} 
			 else {
					basefileservices.insertpartialok(coinitiated, policyno, false);
					return "redirect:/baseFileT_01/partialOk?status=" + status;
				}

  
		}
			else if ("NeedToBeCheck".equalsIgnoreCase(status)) {
				
				if (coinitiated.getT01_onersaccno() == null || coinitiated.getT01_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_01/NeedToBeCheck?status=" + status;
 				}
				
				else {
					
					basefileservices.insertneedtobecheck(coinitiated, policyno);
						
					return "redirect:/baseFileT_01/NeedToBeCheck?status=" + status;
				}
				
				 
				
			} else if ("dataEntryT1".equalsIgnoreCase(status)) {
				
				
				if (coinitiated.getT01_onersaccno() == null || coinitiated.getT01_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_01/dataEntryT1?status=" + status;
  				}
				
				else {
					basefileservices.insertDataEntry(coinitiated, policyno, false);
					return "redirect:/baseFileT_01/dataEntryT1?status=" + status;

				}

			}

			else if ("Discrepancy".equalsIgnoreCase(status)) {
				
//				if (coinitiated.getT01_onersaccno() == null || coinitiated.getT01_onersifsc()== null) {
//					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
//					return "redirect:/baseFileT_01/dataEntryT1?status=" + status;
//  				}
//
//				else {
					basefileservices.insertdiscrepancyT01(coinitiated, policyno, false);
					return "redirect:/baseFileT_01/Discrepancy?status=" + status;
				}

 
//			}
		}
				catch (Exception e) {
				e.printStackTrace();
			}
		}
		 catch (Exception e) {

				e.printStackTrace();
			}

		    return "CompanyInitiatedT_01";
//		try {
//			if(coinitiated.getT01_onersaccno().equals("") || coinitiated.getT01_onersifsc().equals("")) {
//				
//				BaseFile dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
//			}
//
//			if (!ValidateSession.validateUser(s)) {
//
//				return "redirect:/user/validateUser";
//			}
//
//			if ("partialOk".equalsIgnoreCase(status)) {
//
////			BaseFile dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
//
//			if (!coinitiated.getIfsccode().equals(dbBaseFile.getIfsccode())
//					|| (!coinitiated.getT01_AccNo().equals(dbBaseFile.getVaccountnumber()))) {
//
//				basefileservices.insertpartialok(coinitiated, policyno, true);
//			} else {
//				basefileservices.insertpartialok(coinitiated, policyno, false);
//			}
//
//			return "redirect:/baseFileT_01/partialOk?status=" + status;
//
//		}
//			  else if ("NeedToBeCheck".equalsIgnoreCase(status)) {
//
//				basefileservices.insertneedtobecheck(coinitiated, policyno);
//
//				return "redirect:/baseFileT_01/NeedToBeCheck?status=" + status;
//
//			} 
//			else if ("dataEntryT1".equalsIgnoreCase(status)) {
//
//
//				if (!coinitiated.getIfsccode().equals(dbBaseFile.getIfsccode())
//						|| (!coinitiated.getT01_AccNo().equals(dbBaseFile.getT01_AccNo()))) {
//
//					basefileservices.insertDataEntry(coinitiated, policyno, true);
//				} else {
//					basefileservices.insertDataEntry(coinitiated, policyno, false);
//				}
//
//			}
//			return "redirect:/baseFileT_01/dataEntryT1?status=" + status;
//		} 
//			catch (Exception e) {
//
//			e.printStackTrace();
//		}
//
//		return "CompanyInitiatedT_01";

	}

}
