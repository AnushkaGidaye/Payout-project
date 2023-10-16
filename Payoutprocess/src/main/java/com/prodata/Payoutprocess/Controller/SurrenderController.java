package com.prodata.Payoutprocess.Controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.FreelookService;
import com.prodata.Payoutprocess.Service.SurrenderService;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Controller
@RequestMapping("/surrender")
public class SurrenderController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	SurrenderRepo surrenderRepo;

	@Autowired
	SurrenderService surrenderService;

	@GetMapping("/surrenderhomepage")
	public String surrender(Model m) {
		return "Surrender";
	}

	@GetMapping("/exeQuery")
	public String exeQuery() {

		surrenderRepo.exeQuery();

		return "Surrender";

	}

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[Surrender_FileName] set flag='Y'");
		List<String> uploadList = surrenderRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "Surrender";

	}

	@GetMapping("/getFile")
	public String getFile(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_FreelookExportFile] set flag='Y'");
		List<String> downloadlist = surrenderRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "Surrender";
	}

	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		surrenderRepo.exeQuery();
		return "ChequePage";
	}

	@GetMapping("/SurrenderCases") // count
	public String Cheque(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderCount(s);
		List<SurrenderModel> list = surrenderService.surrenderCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "ToDoListSurrender";

	}

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		System.out.println("policy " + policyNo);
		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();

		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "SurrenderDataEntry";
	}

}
