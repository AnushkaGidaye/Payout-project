package com.prodata.Payoutprocess.Companyinitiated;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;
import javax.websocket.server.PathParam;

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

	
	
	@GetMapping("/sheetkraft")
	public void Storeprocedure(@RequestParam String no) {
		
		 try (BufferedReader reader = new BufferedReader(new FileReader("d://account.txt"))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                //System.out.println(line);
	                String queryString = "insert into [SheetKraft].[dbo].[tbl_SamplingOneRs]\r\n"
	        		 		+ "select top(1) * from \r\n"
	        		 		+ " [SheetKraft].[dbo].[tbl_SamplingOneRs_bk_19-04-2024]\r\n"
	        		 		+ "where  CREDIT_ACCOUNT_NO = ? \r\n"
	        		 		+ "and formattedDate = (select max(formattedDate) from  [SheetKraft].[dbo].[tbl_SamplingOneRs_bk_19-04-2024] where  CREDIT_ACCOUNT_NO = ?)";
	        		 
	        		 
	        		 jdbctemplate.update(queryString, line, line);
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
		
		
		 
		 
		 //System.out.println("herllo");

		   
	}
	
	
//	
//	@GetMapping("/annuityPage")
//	public String annuityPage(Model m) {
//
//		try {
//
//			List<String> uploadList = annuityRepo.fetchFileName();
//			m.addAttribute("uploadList", uploadList);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//
//		return "Annuity";
//
//	}

	@PostMapping("/exeQuery")
	public String exeQuery(Model m) {

		try {

			List<String> uploadList = annuityRepo.fetchFileName();
			m.addAttribute("uploadList", uploadList);

			annuityservices.exeQuery();

		} catch (Exception e) {

			e.printStackTrace();
		}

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

			int countOfuser = annuityservices.getLatestCountPartial(empId, currentdate);

			annuityservices.updateUserPartial(empId);
			getData = annuityservices.getappDetailsPartial(u.getEmpid());
			List<String> displaydata = annuityservices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "AnnuityDataEntry";

	}

	@GetMapping("/needToBeCheck")
	public String needToBeCheck(Model m, HttpSession s, @RequestParam("status") String status) {

		try {

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			AnnuityFile getData = null;

			UserModel u = (UserModel) s.getAttribute("user");
			String empId = u.getEmpid();

			int countOfuser = annuityservices.getLatestCountNTBC(empId, currentdate);

			annuityservices.updateUserNTBC(empId);
			getData = annuityservices.getappDetailsNTBC(u.getEmpid());
			List<String> displaydata = annuityservices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "AnnuityDataEntry";

	}

	@PostMapping("/save")
	public String savedata(@RequestParam("policyNo") String policyno, @RequestParam("status") String status,
			@ModelAttribute AnnuityFile annuityFile) {

		try {

			if ("partialOk".equalsIgnoreCase(status)) {

				annuityservices.insertpartialok(annuityFile, policyno);

				return "redirect:/annuity/partialOk?status=" + status;

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				annuityservices.insertneedtobecheck(annuityFile, policyno);

				return "redirect:/annuity/needToBeCheck?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "AnnuityDataEntry";

	}

	@PostMapping("/Back")
	public String back(Model m) {

		try {

			List<String> uploadList = annuityRepo.fetchFileName();
			m.addAttribute("uploadList", uploadList);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "Annuity";

	}

	@ResponseBody
	@GetMapping("/Search")
	public AnnuityFile search(@RequestParam("policyNo") String policyData, Model m,
			@RequestParam("status") String status, HttpSession s) {

		AnnuityFile getData = null;

		try {

			if ("partialOk".equalsIgnoreCase(status)) {

				getData = annuityservices.searchpolicyPartialOk(policyData);

				s.setAttribute("status", status);
				m.addAttribute("status", status);

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				getData = annuityservices.searchpolicyNeedToBeCheck(policyData);

				s.setAttribute("status", status);
				m.addAttribute("status", status);

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return getData;

	}

}
