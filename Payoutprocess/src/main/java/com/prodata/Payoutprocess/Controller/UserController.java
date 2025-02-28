package com.prodata.Payoutprocess.Controller;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.model.PasswordEncryption;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.UserRepo;

@Controller
@RequestMapping("/user")
public class UserController {
	
	final static Logger LOGGER = LoggerFactory.getLogger(UserController.class);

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
	public String validateUser(@ModelAttribute("user") UserModel user, HttpSession s) {

		System.out.println("Test Msg");
	 	String userid = user.getEmpid();
	 	LOGGER.info("Validating user: " + user.getUsername());
		jdbctemplate.update("update [UserManagement].[dbo].[ManageUser] set status='lock' where employeeId = ?",
				userid);	
		 return "login";

	}
	
	@PostMapping("/updatePassword")
	
	public String update(@ModelAttribute("user") UserModel user,@RequestParam("empid") String empid,@RequestParam("password") String password, Model m, HttpSession s) {
	
		List<String> previousPasswords = userrepo.getPreviousPasswords(empid);
		String decryptedPassword = PasswordEncryption.decryptPassword(password);
 
		if (previousPasswords.contains(decryptedPassword)) {

			m.addAttribute("error", "Dont insert same password again");
			 
			m.addAttribute("empid", empid);

			return "update";
		}
		
		else {
			
			 userrepo.updatepassword(password, empid);
			 m.addAttribute("error", "Password update successfully ");
		}
		return "login";
	 
	}

	@GetMapping("/Logout")
	public String login(@ModelAttribute("user") UserModel user, HttpSession s) {

		UserModel loginuser = (UserModel) s.getAttribute("user");
		String username = loginuser.getEmpid();
		jdbctemplate.update("update [UserManagement].[dbo].[ManageUser] set status='Unblock' where employeeId = ?",
				username);
		s.removeAttribute("user");

		return "redirect:/user/login";
	}

	@PostMapping("/login")
	public String login(@ModelAttribute("user") UserModel user,@RequestParam("empid") String empid,@RequestParam("password") String password, Model m, HttpSession s) {
		
	 
		String status1 = jdbctemplate.queryForObject(
				"select status from [UserManagement].[dbo].[ManageUser] where employeeId=? ", String.class,
				user.getEmpid());
		
		if ( s.getAttribute("user") != null && (status1.equalsIgnoreCase("lock"))) {
			
			jdbctemplate.update("update [UserManagement].[dbo].[ManageUser] set status='lock' , loginAttempts='0' where employeeId = ?",
					user.getEmpid());
				return "header";
		}
		System.out.println("log Msg");
	 	LOGGER.info("login user: " + user.getUsername());
		
		 
		String passDate = userrepo.passdate(empid);
		 
		if(passDate == null) {
			m.addAttribute("error", "Wrong Credential");
			return "login";
		}
 		 
		LocalDate currentDate = LocalDate.now();
		
		LocalDate parsedPassDate = LocalDate.parse(passDate);

		// Rest of your code remains unchanged

		if (passDate != null) {
		    long daysBetween = ChronoUnit.DAYS.between(parsedPassDate, currentDate);
		    
		    if(daysBetween > 30) {
		    	
		        m.addAttribute("error", "Your Password Is Expired");
		        m.addAttribute("empid", empid);
		        return "update";
		    }
		}
		
		String result = userrepo.userLogin(user, password );
 
		
  		if ("login".equalsIgnoreCase(result)) {
			s.setAttribute("user", user);

			jdbctemplate.update("update [UserManagement].[dbo].[ManageUser] set status='lock' , loginAttempts='0' where employeeId = ?",
					user.getEmpid());
			return "header";
		}
		
		else if ("Attempts".equalsIgnoreCase(result)){
			int loginAttempts = userrepo.CheckAttempts(empid);
			if (loginAttempts < 3) {
				int updatedAttempts = loginAttempts + 1;
				   userrepo.updateAttempts(empid ,updatedAttempts );
				   m.addAttribute("error", "Wrong credentials. Attempts left: " + (3 - updatedAttempts) );
				   return "login";
			}
		}

		 if ("Unblock".equalsIgnoreCase(result)) {
			 
				System.out.println("already Msg");
			 	LOGGER.info("already user: " + user.getUsername());


			m.addAttribute("error", "Already Login");
			return "login";

		} else {

			m.addAttribute("error", "Wrong Credential");
		}

		return "login";
	}

	 

}
