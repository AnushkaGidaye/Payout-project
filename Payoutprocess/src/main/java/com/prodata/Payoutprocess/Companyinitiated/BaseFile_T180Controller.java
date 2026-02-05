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
import com.prodata.Payoutprocess.Service.BaseFileT_01Service;
import com.prodata.Payoutprocess.Service.BaseFileT_04Service;
import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Controller
@RequestMapping("/basefileprocess")
public class BaseFile_T180Controller {

	@Autowired
	BaseFileT_180Service baseFileServices;

	@Autowired
	BaseFileT_04Service baseFileServicesT04;

	@Autowired
	BaseFileT_01Service baseFileServicesT01;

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

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

			String MonthName = jdbctemplate.queryForObject(" SELECT top(1)\r\n"
					+ " CASE WHEN maturitydate like ('%-11%') THEN 'November' END AS maturitydate \r\n"
					+ "					from payoutfile where maturitydate like '%-11%'", String.class);

			m.addAttribute("MonthName", MonthName);

			//System.out.println("mon= " + MonthName);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SamplingStatus";

	}

	@GetMapping("/baseFileSummeryStatus")
	public String baseFileSummeryStatus(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<UserModel> empIdList = baseFileUploadRepo.fetchEmpId();
			m.addAttribute("empIdList", empIdList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

			int proJunPro = baseFileUploadRepo.baseProjunProCount(s);

			int proJunOKProcess = baseFileUploadRepo.baseProjunOkToProCount(s);

			int proJunNoMandate = baseFileUploadRepo.baseProjunNoMandateCount(s);
			
			int proJunDeatDone = baseFileUploadRepo.baseProjunDeatDoneCount(s);

			int proJunNoDeatEPMReq = baseFileUploadRepo.baseProjunNoDetEpmCount(s);

			int proJunDeatPen = baseFileUploadRepo.baseProjunDeatPenCount(s);

			int proJunRepatPen = baseFileUploadRepo.baseProjunRepPenCount(s);

			int proJunRectPen = baseFileUploadRepo.baseProjunRectPenount(s);

			int proJunOneRsNot = baseFileUploadRepo.baseProjunNotOneRsCount(s);

			int proJunIpru = baseFileUploadRepo.baseProjunIpruCount(s);
			
			int proJun = baseFileUploadRepo.baseProjunCount(s);
			
			int proJunDis = baseFileUploadRepo.baseProJunDisCount(s);
	
			
			//July 
			int proJulPro = baseFileUploadRepo.baseProjulProCount(s);
			
			int proJulOKProcess = baseFileUploadRepo.baseProjulOkToProCount(s);

			int proJulNoMandate = baseFileUploadRepo.baseProjulNoMandateCount(s);

			int proJulDeatDone = baseFileUploadRepo.baseProjulDeatDoneCount(s);

			int proJulNoDeatEPMReq = baseFileUploadRepo.baseProjulNoDetEpmCount(s);

			int proJulDeatPen = baseFileUploadRepo.baseProjulDeatPenCount(s);

			int proJulRepatPen = baseFileUploadRepo.baseProjulRepPenCount(s);

			int proJulRectPen = baseFileUploadRepo.baseProjulRectPenount(s);

			int proJulOneRsNot = baseFileUploadRepo.baseProjulNotOneRsCount(s);

			int proJulIpru = baseFileUploadRepo.baseProjulIpruCount(s);
			
			int proJul = baseFileUploadRepo.baseProjulCount(s);
			
			int proJulDis = baseFileUploadRepo.baseProJulDisCount(s);
			
			//Aug
			
             int proAugPro = baseFileUploadRepo.baseProAugProCount(s);
			
			int proAugOKProcess = baseFileUploadRepo.baseProAugOkToProCount(s);

			int proAugNoMandate = baseFileUploadRepo.baseProAugNoMandateCount(s);

			int proAugDeatDone = baseFileUploadRepo.baseProAugDeatDoneCount(s);

			int proAugNoDeatEPMReq = baseFileUploadRepo.baseProAugNoDetEpmCount(s);

			int proAugDeatPen = baseFileUploadRepo.baseProAugDeatPenCount(s);

			int proAugRepatPen = baseFileUploadRepo.baseProAugRepPenCount(s);

			int proAugRectPen = baseFileUploadRepo.baseProAugRectPenount(s);

			int proAugOneRsNot = baseFileUploadRepo.baseProAugNotOneRsCount(s);

			int proAugIpru = baseFileUploadRepo.baseProAugIpruCount(s);
			
			int proAug = baseFileUploadRepo.baseProAugCount(s);
			
			int proAugDis = baseFileUploadRepo.baseProAugDisCount(s);
			
			
			//Sep
			
            int proSepPro = baseFileUploadRepo.baseProSepProCount(s);
			
			int proSepOKProcess = baseFileUploadRepo.baseProSepOkToProCount(s);

			int proSepNoMandate = baseFileUploadRepo.baseProSepNoMandateCount(s);

			int proSepDeatDone = baseFileUploadRepo.baseProSepDeatDoneCount(s);

			int proSepNoDeatEPMReq = baseFileUploadRepo.baseProSepNoDetEpmCount(s);

			int proSepDeatPen = baseFileUploadRepo.baseProSepDeatPenCount(s);

			int proSepRepatPen = baseFileUploadRepo.baseProSepRepPenCount(s);

			int proSepRectPen = baseFileUploadRepo.baseProSepRectPenount(s);

			int proSepOneRsNot = baseFileUploadRepo.baseProSepNotOneRsCount(s);

			int proSepIpru = baseFileUploadRepo.baseProSepIpruCount(s);
			
			int proSep = baseFileUploadRepo.baseProSepCount(s);

			int proSepDis = baseFileUploadRepo.baseProSepDisCount(s);
			

			//Oct
			
            int proOctPro = baseFileUploadRepo.baseProOctProCount(s);
			
			int proOctOKProcess = baseFileUploadRepo.baseProOctOkToProCount(s);

			int proOctNoMandate = baseFileUploadRepo.baseProOctNoMandateCount(s);

			int proOctDeatDone = baseFileUploadRepo.baseProOctDeatDoneCount(s);

			int proOctNoDeatEPMReq = baseFileUploadRepo.baseProOctNoDetEpmCount(s);

			int proOctDeatPen = baseFileUploadRepo.baseProOctDeatPenCount(s);

			int proOctRepatPen = baseFileUploadRepo.baseProOctRepPenCount(s);

			int proOctRectPen = baseFileUploadRepo.baseProOctRectPenount(s);

			int proOctOneRsNot = baseFileUploadRepo.baseProOctNotOneRsCount(s);

			int proOctIpru = baseFileUploadRepo.baseProOctIpruCount(s);
			
			int proOct = baseFileUploadRepo.baseProOctCount(s);
			
			int proOctDis = baseFileUploadRepo.baseProOctDisCount(s);
			
			//Nov
			
            int proNovPro = baseFileUploadRepo.baseProNovProCount(s);
			
			int proNovOKProcess = baseFileUploadRepo.baseProNovOkToProCount(s);

			int proNovNoMandate = baseFileUploadRepo.baseProNovNoMandateCount(s);

			int proNovDeatDone = baseFileUploadRepo.baseProNovDeatDoneCount(s);

			int proNovNoDeatEPMReq = baseFileUploadRepo.baseProNovNoDetEpmCount(s);

			int proNovDeatPen = baseFileUploadRepo.baseProNovDeatPenCount(s);

			int proNovRepatPen = baseFileUploadRepo.baseNovRepPenCount(s);

			int proNovRectPen = baseFileUploadRepo.baseNovRectPenount(s);

			int proNovOneRsNot = baseFileUploadRepo.baseNovNotOneRsCount(s);

			int proNovIpru = baseFileUploadRepo.baseNovIpruCount(s);
			
			int proNov = baseFileUploadRepo.baseNovCount(s);
			
			int proNovDis = baseFileUploadRepo.baseProNovDisCount(s);
			
			
			
//Dec
			
            int proDecPro = baseFileUploadRepo.baseProDecProCount(s);
			
			int proDecOKProcess = baseFileUploadRepo.baseProDecOkToProCount(s);

			int proDecNoMandate = baseFileUploadRepo.baseProDecNoMandateCount(s);
			
			int proDecDis = baseFileUploadRepo.baseProDecDisCount(s);
			
			int proDecDeatDone = baseFileUploadRepo.baseProDecDeatDoneCount(s);

			int proDecNoDeatEPMReq = baseFileUploadRepo.baseProDecNoDetEpmCount(s);

			int proDecDeatPen = baseFileUploadRepo.baseProDecDeatPenCount(s);

			int proDecRepatPen = baseFileUploadRepo.baseDecRepPenCount(s);

			int proDecRectPen = baseFileUploadRepo.baseDecRectPenount(s);

			int proDecOneRsNot = baseFileUploadRepo.baseDecNotOneRsCount(s);

			int proDecIpru = baseFileUploadRepo.baseDecIpruCount(s);
			
			int proDec = baseFileUploadRepo.baseDecCount(s);
			
			
//Total
			
            int proTPro = baseFileUploadRepo.baseProDecProCount(s);
			
			int proTOKProcess = baseFileUploadRepo.baseProDecOkToProCount(s);

			int proTNoMandate = baseFileUploadRepo.baseProDecNoMandateCount(s);

			int proTDeatDone = baseFileUploadRepo.baseProDecDeatDoneCount(s);

			int proTNoDeatEPMReq = baseFileUploadRepo.baseProDecNoDetEpmCount(s);

			int proTDeatPen = baseFileUploadRepo.baseProDecDeatPenCount(s);

			int proTRepatPen = baseFileUploadRepo.baseDecRepPenCount(s);

			int proTRectPen = baseFileUploadRepo.baseDecRectPenount(s);

			int proTOneRsNot = baseFileUploadRepo.baseDecNotOneRsCount(s);

			int proTIpru = baseFileUploadRepo.baseDecIpruCount(s);
			
			int proT = baseFileUploadRepo.baseDecCount(s);


			
			m.addAttribute("proJunPro", proJunPro);
			m.addAttribute("proJunOKProcess", proJunOKProcess);
			m.addAttribute("proJunNoMandate", proJunNoMandate);
			m.addAttribute("proJunDeatDone", proJunDeatDone);
			m.addAttribute("proJunNoDeatEPMReq", proJunNoDeatEPMReq);
			m.addAttribute("proJunDeatPen", proJunDeatPen);
			m.addAttribute("proJunRepatPen", proJunRepatPen);
			m.addAttribute("proJunRectPen", proJunRectPen);
			m.addAttribute("proJunOneRsNot", proJunOneRsNot);
			m.addAttribute("proJunIpru", proJunIpru);
			m.addAttribute("proJun", proJun);
			
			m.addAttribute("proJulPro", proJulPro);
			m.addAttribute("proJulOKProcess", proJulOKProcess);
			m.addAttribute("proJulNoMandate", proJulNoMandate);
			m.addAttribute("proJulDeatDone", proJulDeatDone);
			m.addAttribute("proJulNoDeatEPMReq", proJulNoDeatEPMReq);
			m.addAttribute("proJulDeatPen", proJulDeatPen);
			m.addAttribute("proJulRepatPen", proJulRepatPen);
			m.addAttribute("proJulRectPen", proJulRectPen);
			m.addAttribute("proJulOneRsNot", proJulOneRsNot);
			m.addAttribute("proJulIpru", proJulIpru);
			m.addAttribute("proJul", proJul);
			
			
			m.addAttribute("proAugPro", proAugPro);
			m.addAttribute("proAugOKProcess", proAugOKProcess);
			m.addAttribute("proAugNoMandate", proAugNoMandate);
			m.addAttribute("proAugDeatDone", proAugDeatDone);
			m.addAttribute("proAugNoDeatEPMReq", proAugNoDeatEPMReq);
			m.addAttribute("proAugDeatPen", proAugDeatPen);
			m.addAttribute("proAugRepatPen", proAugRepatPen);
			m.addAttribute("proAugRectPen", proAugRectPen);
			m.addAttribute("proAugOneRsNot", proAugOneRsNot);
			m.addAttribute("proAugIpru", proAugIpru);
			m.addAttribute("proAug", proAug);
			
			
			m.addAttribute("proSepPro", proSepPro);
			m.addAttribute("proSepOKProcess", proSepOKProcess);
			m.addAttribute("proSepNoMandate", proSepNoMandate);
			m.addAttribute("proSepDeatDone", proSepDeatDone);
			m.addAttribute("proSepNoDeatEPMReq", proSepNoDeatEPMReq);
			m.addAttribute("proSepDeatPen", proSepDeatPen);
			m.addAttribute("proSepRepatPen", proSepRepatPen);
			m.addAttribute("proSepRectPen", proSepRectPen);
			m.addAttribute("proSepOneRsNot", proSepOneRsNot);
			m.addAttribute("proSepIpru", proSepIpru);
			m.addAttribute("proSep", proSep);
			
			
			m.addAttribute("proOctPro", proOctPro);
			m.addAttribute("proOctOKProcess", proOctOKProcess);
			m.addAttribute("proOctNoMandate", proOctNoMandate);
			m.addAttribute("proOctDeatDone", proOctDeatDone);
			m.addAttribute("proOctNoDeatEPMReq", proOctNoDeatEPMReq);
			m.addAttribute("proOctDeatPen", proOctDeatPen);
			m.addAttribute("proOctRepatPen", proOctRepatPen);
			m.addAttribute("proOctRectPen", proOctRectPen);
			m.addAttribute("proOctOneRsNot", proOctOneRsNot);
			m.addAttribute("proOctIpru", proOctIpru);
			m.addAttribute("proOct", proOct);
			
			
			m.addAttribute("proNovPro", proNovPro);
			m.addAttribute("proNovOKProcess", proNovOKProcess);
			m.addAttribute("proNovNoMandate", proNovNoMandate);
			m.addAttribute("proNovDeatDone", proNovDeatDone);
			m.addAttribute("proNovNoDeatEPMReq", proNovNoDeatEPMReq);
			m.addAttribute("proNovDeatPen", proNovDeatPen);
			m.addAttribute("proNovRepatPen", proNovRepatPen);
			m.addAttribute("proNovRectPen", proNovRectPen);
			m.addAttribute("proNovOneRsNot", proNovOneRsNot);
			m.addAttribute("proNovIpru", proNovIpru);
			m.addAttribute("proNov", proNov);
			
			
			
			m.addAttribute("proDecPro", proDecPro);
			m.addAttribute("proDecOKProcess", proDecOKProcess);
			m.addAttribute("proDecNoMandate", proDecNoMandate);
			m.addAttribute("proDecDeatDone", proDecDeatDone);
			m.addAttribute("proDecNoDeatEPMReq", proDecNoDeatEPMReq);
			m.addAttribute("proDecDeatPen", proDecDeatPen);
			m.addAttribute("proDecRepatPen", proDecRepatPen);
			m.addAttribute("proDecRectPen", proDecRectPen);
			m.addAttribute("proDecOneRsNot", proDecOneRsNot);
			m.addAttribute("proDecIpru", proDecIpru);
			m.addAttribute("proDec", proDec);
			m.addAttribute("proDecDis", proDecDis);
			
			m.addAttribute("proNovDis", proNovDis);
			m.addAttribute("proOctDis", proOctDis);
			m.addAttribute("proSepDis", proSepDis);
			m.addAttribute("proAugDis", proAugDis);
			m.addAttribute("proJulDis", proJulDis);
			m.addAttribute("proJunDis", proJunDis);
			
			 
			 
			
		} catch (Exception e) {

			e.printStackTrace();
		}

		return "CoIniPivotStatus";

	}

	@PostMapping("/showDashBorad")
	public String dashBorad(Model m, @RequestParam("sdate") String startDate, @RequestParam("edate") String endDate,
			@RequestParam("empList") String empList, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<UserModel> empIdList = baseFileUploadRepo.fetchEmpId();
			List<BaseFileStatus> reportlist = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> reportlist1 = new ArrayList<BaseFileStatus>();
			BaseFileStatus p = new BaseFileStatus();
			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();

			// String queryString = "SELECT CASE WHEN maturitydate like ('%-10%') THEN
			// 'October' END AS maturitydate from payoutfile";

//            
//			String monthName = jdbctemplate.queryForObject(
//				    "SELECT CASE WHEN EXTRACT(MONTH FROM maturitydate) = 10 THEN 'October' END AS monthName FROM payoutfile", String.class);

			if (empList.equals("all")) {

				for (int i = 0; i < empIdList.size(); i++) {

					UserModel u1 = empIdList.get(i);
					String uname = u1.getUsername();
					reportlist = baseFileUploadRepo.getReport(startDate, endDate, uname);

					for (int j = 0; j < reportlist.size(); j++) {

						p = reportlist.get(j);
						if (p.getUserName() != null) {
							reportlist1.add(p);

						}
					}

				}
				m.addAttribute("report", reportlist1);
				m.addAttribute("empIdList", empIdList);
				m.addAttribute("marqueCount", marqueCount);

			} else {
				reportlist = baseFileUploadRepo.getReport(startDate, endDate, empList);
				try {
					p = reportlist.get(0);
				} catch (Exception e) {

					m.addAttribute("error", "No Task Allocated for " + empList);

				}

				if (p.getUserName() == null) {

					m.addAttribute("error", "No Task Allocated for " + empList);

				} else {

					m.addAttribute("report", reportlist);
					m.addAttribute("empIdList", empIdList);
					m.addAttribute("marqueCount", marqueCount);

				}

			}
			m.addAttribute("employee", empList);
			m.addAttribute("empIdList", empIdList);
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();

		}
		return "SamplingStatus";
	}

	@GetMapping("/basefile")
	public String basefile(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

 			List<String> uploadList = baseFileUploadRepo.fetchFileName();
 			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			List<BaseFileStatus> allcount = baseFileUploadRepo.allCountAsPerMaturityDate();
			m.addAttribute("marqueCount", marqueCount);
			m.addAttribute("allcount", allcount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}

	@PostMapping("/updateRemark")
	public String updateremark(Model m, HttpSession s) {

//		jdbctemplate.update("UPDATE a SET a.SheetUplDate = (select max(upldate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[payoutfile] a where a.remark !='Ok To Process'");
//		jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate and a.remark!='Ok To Process'");
//		
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where sheet_BeneName is null and remark != 'Ok To Process'");
//		jdbctemplate.update("UPDATE a SET a.finalRemark = 'OK TO PROCESS ONE RS', a.remark = 'Ok To Process',a.[current_Status] = 'REONE DONE', a.flag = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND a.custname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate and remark != 'Ok To Process'");
//		
//		jdbctemplate.update("update payoutfile set rs1name=sheet_BeneName where rs1name is null and remark != 'Ok To Process'");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' where sheet_BeneName='NA' and remark != 'Ok To Process'");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(sheet_BeneName,LEN(sheet_BeneName)-5,LEN(sheet_BeneName)) or SUBSTRING(custname,0,7) = SUBSTRING(sheet_BeneName,0,7) or SUBSTRING(sheet_BeneName,0,LEN(sheet_BeneName)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark != 'Ok To Process'");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check', [current_Status] = 'REONE PENDING' where custname != sheet_BeneName and remark != 'Ok To Process'");

//		jdbctemplate.update("UPDATE a SET a.SheetUplDate = (select max(upldate) from [SheetKraft].[dbo].[tbl_SamplingOneRs] b where a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO) FROM [payout].[dbo].[payoutfile] a where a.remark !='Ok To Process'");
//		jdbctemplate.update("UPDATE a SET a.sheet_BeneName = b.Bene_Name, a.onersaccno=b.CREDIT_ACCOUNT_NO,a.onersifsc=b.IFSC_CODE,a.bank_status=b.CURRENT_STATUS,a.bank_remark=b.Remarks FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate and a.remark!='Ok To Process'");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'One Rs Not Found' where sheet_BeneName is null and remark is null and  [accno remark]!='No Mandate'");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set custname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(custname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''),'(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') ,'-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', ''),' ','') where custname is NOT NULL");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set custname= replace(custname,' ', '') , onersname= replace(onersname,' ', '') where custname is NOT NULL and onersname is NOT NULL");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set onersname = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(onersname, '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', ''),' ','') where onersname is NOT NULL");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,4,LEN(onersname)-1) where (onersname like 'mrs%') and onersname is NOT NULL");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,3,LEN(onersname)-1) where (onersname like 'mr%' OR onersname like 'ms%') and onersname is NOT NULL");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set onersname = SUBSTRING(onersname,5,LEN(onersname)-1) where (onersname like 'miss%') and onersname is NOT NULL");
//		jdbctemplate.update("update payoutfile set rs1name=sheet_BeneName where rs1name is null");
//		jdbctemplate.update("UPDATE a SET a.finalRemark = 'OK TO PROCESS ONE RS', a.remark = 'Ok To Process',a.[current_Status] = 'REONE DONE', a.flag = 'N', a.assignto = 'System Done' FROM [payout].[dbo].[payoutfile] a INNER JOIN [SheetKraft].[dbo].[tbl_SamplingOneRs] b ON a.bankaccno COLLATE SQL_Latin1_General_CP1_CI_AS = b.CREDIT_ACCOUNT_NO AND a.custname COLLATE SQL_Latin1_General_CP1_CI_AS = b.Bene_Name  and a.SheetUplDate COLLATE SQL_Latin1_General_CP1_CI_AS = b.upldate and a.remark is null");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check' where sheet_BeneName='NA' and remark is null");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark ='Partial OK' , [current_Status] = 'REONE PENDING' WHERE (SUBSTRING(custname,LEN(custname)-5,LEN(custname)) = SUBSTRING(sheet_BeneName,LEN(sheet_BeneName)-5,LEN(sheet_BeneName)) or SUBSTRING(custname,0,7) = SUBSTRING(sheet_BeneName,0,7) or SUBSTRING(sheet_BeneName,0,LEN(sheet_BeneName)/2) = SUBSTRING(custname,0,LEN(custname)/2)) and remark is null");
//		jdbctemplate.update("update [payout].[dbo].[payoutfile] set remark = 'Need To Be Check', [current_Status] = 'REONE PENDING' where custname != sheet_BeneName and remark is null");
//		jdbctemplate.update("");
//		jdbctemplate.update("");
//		jdbctemplate.update("");

		return "BaseFile";

	}

	@PostMapping("/exeQuery")
	public String exeQuery(Model m, HttpSession s, @RequestParam("dateT01") String DateT01) {

		//System.out.println("date " + DateT01);
		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			baseFileServices.exequerypayout(DateT01);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

			List<String> uploadList = baseFileUploadRepo.fetchFileName();
			m.addAttribute("uploadList", uploadList);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "BaseFile";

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

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = baseFileServices.getLatestCountPartial(userName, currentdate);

			baseFileServices.updateUserPartial(empId);
			getData = baseFileServices.getappDetailsPartial(u.getEmpid());

			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "companyinitiatedT_180";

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

			int countOfuser = baseFileServices.getLatestCountNtbc(userName, currentdate);

			baseFileServices.updateUserNtbc(empId);
			getData = baseFileServices.getappDetailsNtbc(u.getEmpid());

			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "companyinitiatedT_180";

	}

	@GetMapping("/dataEntry")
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

			String userName = jdbctemplate.queryForObject(
					"select username  from [payout].[dbo].[tbl_user] where [emp id]='" + empId + "'", String.class);

			int countOfuser = baseFileServices.getLatestCountDataEntry(userName, currentdate);

			baseFileServices.updateDataEntry(userName);
			getData = baseFileServices.getappDetailsDataEntry(userName);

			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "companyinitiatedT_180_DataEntry";

	}

	@GetMapping("/discrepancyCase")
	public String discrepancyCase(Model m, HttpSession s, @RequestParam("status") String status) {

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

			int countOfuser = baseFileServices.getLatestCountDiscrepancy(userName, currentdate);

//			baseFileServices.updateUserDiscrepancy(empId);
			getData = baseFileServices.getappDetailsDiscrepancy(userName);

			List<String> displaydata = baseFileServices.discripancytag();

			m.addAttribute("getData", getData);
			m.addAttribute("countOfuser", countOfuser);
			m.addAttribute("displaydata", displaydata);
			m.addAttribute("userName", userName);
			m.addAttribute("currentdate", currentdate);
			s.setAttribute("status", status);
			m.addAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "companyinitiatedT_180";

	}

	@ResponseBody
	@GetMapping("/Search")
	public BaseFile search(@RequestParam("policyNo") String policyData, Model m, @RequestParam("status") String status,
			HttpSession s) {

		try {

			BaseFile getData = null;

			if ("dataEntry".equalsIgnoreCase(status)) {

				getData = baseFileServices.searchpolicyDataEntry(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);

			}

			if ("partialOk".equalsIgnoreCase(status)) {

				getData = baseFileServices.searchpolicyPartialOk(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				getData = baseFileServices.searchpolicyNeedToBeCheck(policyData);
				s.setAttribute("status", status);
				m.addAttribute("status", status);

			} else if ("discrepancyCase".equalsIgnoreCase(status)) {

				getData = baseFileServices.searchPolicyDiscrepancy(policyData);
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
	public String back(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<String> uploadList = baseFileUploadRepo.fetchFileName();
			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}

	@PostMapping("/save")
	public String savedata(@RequestParam("policyno") String policyno, @RequestParam("status") String status,
			@ModelAttribute BaseFile coinitiated, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			if ("dataEntry".equalsIgnoreCase(status)) {
				//System.out.println("inn");

				if (coinitiated.getOnersaccno().equals("") || coinitiated.getOnersifsc().equals("")) {
					baseFileServices.oneRsNotDoneT180(coinitiated, policyno);
					return "redirect:/basefileprocess/dataEntry?status=" + status;

				}

				baseFileServices.insertDataEntry(coinitiated, policyno);

				return "redirect:/basefileprocess/dataEntry?status=" + status;

			}

			if ("partialOk".equalsIgnoreCase(status)) {
				//System.out.println("inn");

				baseFileServices.insertpartialok(coinitiated, policyno);

				return "redirect:/basefileprocess/partialOk?status=" + status;

			} else if ("NeedToBeCheck".equalsIgnoreCase(status)) {

				baseFileServices.insertneedtobecheck(coinitiated, policyno);

				return "redirect:/basefileprocess/NeedToBeCheck?status=" + status;

			} else if ("discrepancyCase".equalsIgnoreCase(status)) {
 
				if (coinitiated.getOnersaccno().equals("") || coinitiated.getOnersifsc().equals("")) {
					baseFileServices.oneRsNotDoneT180(coinitiated, policyno);
					return "redirect:/basefileprocess/discrepancyCase?status=" + status;
				}
 
				baseFileServices.insertdiscrepancyCase(coinitiated, policyno);
				

				return "redirect:/basefileprocess/discrepancyCase?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "companyinitiatedT_180";

	}

	@GetMapping("/status")
	public String status(Model m) {

		try {

			List<BaseFileStatus> l = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> l1 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> l2 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> total_T180 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> total_T04 = new ArrayList<BaseFileStatus>();
			List<BaseFileStatus> total_T01 = new ArrayList<BaseFileStatus>();

			l = baseFileServices.baseFileStatus();
			l1 = baseFileServicesT04.baseFileStatusT04();
			l2 = baseFileServicesT01.baseFileStatusT01();
			total_T180 = baseFileServices.countOfT180();
			total_T04 = baseFileServicesT04.countOfT04();
			total_T01 = baseFileServicesT01.countOfT01();

			m.addAttribute("listOfCount", l);
			m.addAttribute("listOfCountl1", l1);
			m.addAttribute("listOfCountl2", l2);
			m.addAttribute("total_T180", total_T180);
			m.addAttribute("total_T04", total_T04);
			m.addAttribute("total_T01", total_T01);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFileStatus";

	}

	@GetMapping("/UploadFIleT180")
	public String basefileUploadFileT180(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='G'");
			
			//Remove Epm File-180
			jdbctemplate.update(
					"update [payout].[dbo].[COI_FileName] set flag='Y' where fileName in ('Payout File','Gl Query','Basic D','Payin Payout File','RepatTeamReport','Mandate Detachment Format Remark','Mandate Deatchment Apporval','Name Mimsatch Apporval','RepatTeamT180Confirmation')");

			List<String> uploadList = baseFileUploadRepo.fetchFileNameT180();
			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}
	
	@GetMapping("/UploadFIleT90")
	public String basefileUploadFileT90(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='G'");
			jdbctemplate.update(
					"update [payout].[dbo].[COI_FileName] set flag='Y' where fileName in ('Epm File-90','Basic D T90','Gl Query T90','Payin Payout File T90')");

			List<String> uploadList = baseFileUploadRepo.fetchFileNameT90();
			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}
	

	@GetMapping("/UploadFIleT30")
	public String basefileUploadFileT30(Model m, HttpSession s) {
		
		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='G'");
			jdbctemplate.update(
					"update [payout].[dbo].[COI_FileName] set flag='Y' where fileName in ('Epm File-30','Basic D T30','Gl Query T30','Payin Payout File T30','Payout FileT30')");

			List<String> uploadList = baseFileUploadRepo.fetchFileNameT30();
			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}

	@GetMapping("/UploadFIleT04")
	public String basefileUploadFileT04(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='G'");
			jdbctemplate.update(
					"  update [payout].[dbo].[COI_FileName] set flag='Y' where fileName in ('Gl Query T04','Basic D T04','Payin Payout File T04','Epm File-04')");

			List<String> uploadList = baseFileUploadRepo.fetchFileNameT04();
			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}

	@GetMapping("/UploadFIleT01")
	public String basefileUploadFileT01(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='G'");
			jdbctemplate.update(
					"update [payout].[dbo].[COI_FileName] set flag='Y' where fileName in ('Gl Query T01','Basic D T01','Payin Payout File T01','Epm File-01') ");

			List<String> uploadList = baseFileUploadRepo.fetchFileNameT01();
			m.addAttribute("uploadList", uploadList);

			List<BaseFileStatus> marqueCount = baseFileUploadRepo.marqueCount();
			m.addAttribute("marqueCount", marqueCount);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "BaseFile";

	}

}
