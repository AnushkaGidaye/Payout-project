package com.prodata.Payoutprocess.Companyinitiated;

import java.util.ArrayList;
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
import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileT_90Service;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT90;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;


@Controller
@RequestMapping("/baseFileT_90")
public class BaseFile_T90Controller {

	@Autowired
	BaseFileT_90Service basefileservices;

	@Autowired
	BaseFileT_180Service baseFileServices;

	@Autowired
	BaseFileUploadRepo baseFileUploadRepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@GetMapping("/baseFileStatus")
	public String baseFileStatus(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<UserModel> empIdList = baseFileUploadRepo.fetchEmpId();
			m.addAttribute("empIdList", empIdList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount90();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SamplingStatust01";

	}
	
	
	@GetMapping("/status")
	public String status(Model m) {

		try {

			List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> l1 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> l2 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> total_T180 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> total_T90 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> total_T01 = new ArrayList<BaseFileStatus>();

			l = baseFileServices.baseFileStatus();
			l1 = basefileservices.baseFileStatusT90();
			// l2 = baseFileServicesT01.baseFileStatusT01();
			total_T180 = baseFileServices.countOfT180();
			total_T90 = basefileservices.countOfT90();
			//total_T01 = baseFileServicesT01.countOfT01();

			m.addAttribute("listOfCount", l);
			m.addAttribute("listOfCountl1", l1);
		//	m.addAttribute("listOfCountl2", l2);
			m.addAttribute("total_T180", total_T180);
			m.addAttribute("total_T90", total_T90);
		//	m.addAttribute("total_T01", total_T01);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFileStatusT90";

	}
	
	
	@GetMapping("/DataEntry")
	public String DataEntry (Model m, HttpSession s, @RequestParam("status") String status) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			BaseFileT90 getData = null;

			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = basefileservices.getLatestCountDataEntryT90(userName, currentdate);

			basefileservices.updateUserPartial(empId);
			getData = basefileservices.getappDetailsDataEntryT90(u.getEmpid());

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

		return "CompanyInitiatedT_90DataEntry";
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

			BaseFileT90 getData = null;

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

		return "CompanyInitiatedT_90";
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

			BaseFileT90 getData = null;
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

		return "CompanyInitiatedT_90";
	}

	@GetMapping("/discrepancyCase")
	public String Discrepancy(Model m, HttpSession s, @RequestParam("status") String status) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			BaseFileT90 getData = null;
			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

 			String userName = jdbctemplate.queryForObject(
 					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

	//		int countOfuser = basefileservices.getLatestCountDiscrepancy();

		//	basefileservices.updateUserNtbc(empId);
			getData = basefileservices.getT90Discrepancy(u.getEmpid());
			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
		//	m.addAttribute("countOfUser1", countOfuser);
			m.addAttribute("displaydata", displaydata);
		 	m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_90";
	}
	
	@ResponseBody
	@GetMapping("/Search")
	public BaseFileT90 search(@RequestParam("policyNo") String policyData, @RequestParam("status") String status  ,Model m, 
			HttpSession s) {
		BaseFileT90 getData = null;

		try {
			
			
			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			
			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = basefileservices.getLatestCountPartial(userName, currentdate);
			
			List<String> displaydata = baseFileServices.discripancytag();

			
			

 			if ("partialOk".equalsIgnoreCase(status)) {

				getData = basefileservices.searchpolicyPartialOk(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				getData = basefileservices.searchpolicyNeedToBeCheck(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);
 		//		List<String> displaydata = baseFileServices.discripancytag();
 
			}
			else if ("DataEntry".equalsIgnoreCase(status)) {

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

		return getData;


	}
	
	
	@ResponseBody
	@GetMapping("/getOneRsName")
	public BaseFileT90 getOneRsName(@RequestParam("vaccNo") String vaccNo, Model m, 
			HttpSession s) {
		BaseFileT90 getData = null;

		try {

			getData = basefileservices.getOneRsDetails(vaccNo);
			m.addAttribute("getData", getData);


		} catch (Exception e) {

			e.printStackTrace();
		}

		return getData;


	}
 	

	@PostMapping("/Back")
	public String back() {
		return "BaseFileT90";
	}

	@PostMapping("/save")
	public String savedata(@RequestParam("policyno") String policyno, @RequestParam("status") String status,
			@ModelAttribute BaseFileT90 coinitiated) {

		try {
			
			BaseFileT90 dbBaseFile = null;

			
			if (coinitiated.getT90_onersaccno() == null || coinitiated.getT90_onersifsc()== null) {
				dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
			}
	 
			if ("partialOk".equalsIgnoreCase(status)) {
				if (coinitiated.getT90_onersaccno() == null || coinitiated.getT90_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_90/partialOk?status=" + status;

				}

				// if(!coinitiated.getVaccountnumber().equals(db) || coinitiated.

			//	BaseFileT90 dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);

//				if (!coinitiated.getIfsccode().equals(dbBaseFile.getIfsccode())
//						|| (!coinitiated.getVaccountnumber().equals(dbBaseFile.getVaccountnumber()))) {

					basefileservices.insertpartialok(coinitiated, policyno, false);
//				} 
//				else {
//					basefileservices.insertpartialok(coinitiated, policyno, false);
//				}

				return "redirect:/baseFileT_90/partialOk?status=" + status;

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				if (coinitiated.getT90_onersaccno() == null || coinitiated.getT90_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_90/NeedToBeCheck?status=" + status;

				}
				
				basefileservices.insertneedtobecheck(coinitiated, policyno);

				return "redirect:/baseFileT_90/NeedToBeCheck?status=" + status;

			}
			else if ("DataEntry".equalsIgnoreCase(status)) {
				
				if (coinitiated.getT90_onersaccno() == null || coinitiated.getT90_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_90/DataEntry?status=" + status;
				}

			//	BaseFileT90 dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);

//				if (!coinitiated.getIfsccode().equals(dbBaseFile.getIfsccode())
//						|| (!coinitiated.getVaccountnumber().equals(dbBaseFile.getVaccountnumber()))) {


				basefileservices.insertDataEntry(coinitiated, policyno,false);
// 				}
//				else {basefileservices.insertDataEntry(coinitiated, policyno, false);
//
//	 			}
				return "redirect:/baseFileT_90/DataEntry?status=" + status;
			}
			else if ("Discrepancy".equalsIgnoreCase(status)) {
				
//				BaseFileT90 dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);

//				if (!coinitiated.getIfsccode().equals(dbBaseFile.getIfsccode())
//						|| (!coinitiated.getVaccountnumber().equals(dbBaseFile.getVaccountnumber()))) {

				if (coinitiated.getT90_onersaccno() == null || coinitiated.getT90_onersifsc()== null) {
					dbBaseFile = basefileservices.oneRsNotDone(coinitiated, policyno);
					return "redirect:/baseFileT_90/Discrepancy?status=" + status;
				}
				basefileservices.insertdiscrepancy(coinitiated, policyno,false);
				
//				}
				
//				else {
//					
//					basefileservices.insertdiscrepancy(coinitiated, policyno,false);
//					
//					
//				}

				return "redirect:/baseFileT_90/Discrepancy?status=" + status;
			
			}
			

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CompanyInitiatedT_90";

	}

}
