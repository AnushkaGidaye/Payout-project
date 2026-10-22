package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.model.CoiTrackerLogin;
import com.prodata.Payoutprocess.Service.CoiTrackerLoginService;

@Controller
public class CoiTrackerLoginController {

    @Autowired
    private CoiTrackerLoginService coiTrackerLoginService;


@GetMapping("/coiTracker/login")
public String loginPage(
        @RequestParam(value = "passwordChanged", required = false) String passwordChanged,
        Model model) {

    if ("true".equalsIgnoreCase(passwordChanged)) {
        model.addAttribute("success",
                "Password changed successfully. Please login again.");
    }

    return "coiTrackerLogin";
}


    @PostMapping("/coiTracker/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session,
                        Model model) {

        CoiTrackerLogin login = coiTrackerLoginService.validateLogin(username, password);

        if (login == null) {
            model.addAttribute("error", "Invalid Username or Password");
            return "coiTrackerLogin";
        }

        session.setAttribute("coiTrackerUsername", login.getUsername());
        session.setAttribute("coiTrackerEmployee", login.getEmployeeName());
        session.setAttribute("coiTrackerRole", login.getRole());

        if ("ADMIN".equalsIgnoreCase(login.getRole())) {
            return "redirect:/coiTracker/admin";
        }

        if ("USER".equalsIgnoreCase(login.getRole())) {
            return "redirect:/coiTracker/newUser";
        }

        model.addAttribute("error", "Invalid Role");
        return "coiTrackerLogin";
    }
    

@GetMapping("/coiTracker/changePassword")
public String changePasswordPage() {
    return "coiTrackerChangePassword";
}

@PostMapping("/coiTracker/changePassword")
public String changePassword(
        @RequestParam("username") String username,
        @RequestParam("currentPassword") String currentPassword,
        @RequestParam("newPassword") String newPassword,
        @RequestParam("confirmPassword") String confirmPassword,
        Model model) {

    username = username == null ? "" : username.trim();

    if (username.isEmpty()
            || currentPassword == null || currentPassword.isEmpty()
            || newPassword == null || newPassword.isEmpty()
            || confirmPassword == null || confirmPassword.isEmpty()) {

        model.addAttribute("error", "Please fill in all fields.");
        return "coiTrackerChangePassword";
    }

    if (!newPassword.equals(confirmPassword)) {
        model.addAttribute("error",
                "New password and confirm password do not match.");
        return "coiTrackerChangePassword";
    }

    if (newPassword.equals(currentPassword)) {
        model.addAttribute("error",
                "New password must be different from current password.");
        return "coiTrackerChangePassword";
    }

    boolean changed = coiTrackerLoginService.changePassword(
            username, currentPassword, newPassword);

    if (!changed) {
        model.addAttribute("error",
                "Invalid username or current password, or account is inactive.");
        return "coiTrackerChangePassword";
    }

    return "redirect:/coiTracker/login?passwordChanged=true";
}

    

    @GetMapping("/coiTracker/logout")
    public String logout(HttpSession session) {

        session.removeAttribute("coiTrackerUsername");
        session.removeAttribute("coiTrackerEmployee");
        session.removeAttribute("coiTrackerRole");

        return "redirect:/coiTracker/login";
    }
}
