package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.UserRepo;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	UserRepo userrepo;

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@GetMapping("/main")
	public String main() {
		return "header";
	}

	@GetMapping("validateUser")
	public String validateUser() {

		jdbctemplate.update("update [payout].[dbo].[tbl_user] set [Valid Status]='Offline'");
		
		return "login";

	}

	@GetMapping("/Logout")
	public String login(@ModelAttribute("user") UserModel user, HttpSession s) {

		UserModel loginuser = (UserModel) s.getAttribute("user");
		String username = loginuser.getEmpid();
		jdbctemplate.update("update [payout].[dbo].[tbl_user] set [Valid Status]='Offline' where [emp id] = ?",
				username);

		return "redirect:/user/login";
	}

	@PostMapping("/login")
	public String login(@ModelAttribute("user") UserModel user, Model m, HttpSession s) {

		String result = userrepo.userLogin(user);

		if ("login".equalsIgnoreCase(result)) {
			s.setAttribute("user", user);

			jdbctemplate.update("update [payout].[dbo].[tbl_user] set [Valid Status]='Online' where [emp id] = ?",
					user.getEmpid());
			return "header";
		}

		else if ("Offline".equalsIgnoreCase(result)) {

			m.addAttribute("error", "Already Login");
			return "login";

		} else {

			m.addAttribute("error", "Wrong Credential");
		}

		return "login";
	}

}
