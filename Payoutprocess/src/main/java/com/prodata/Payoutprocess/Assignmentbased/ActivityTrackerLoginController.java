package com.prodata.Payoutprocess.Assignmentbased;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.model.ActivityTrackerLogin;
import com.prodata.Payoutprocess.Service.ActivityTrackerLoginService;

@Controller
public class ActivityTrackerLoginController {

    @Autowired
    private ActivityTrackerLoginService activityTrackerLoginService;

    @GetMapping("/activityTracker/login")
    public String loginPage(
            @RequestParam(value = "passwordChanged",
                          required = false) String passwordChanged,
            Model model) {

        if ("true".equalsIgnoreCase(passwordChanged)) {
            model.addAttribute("success",
                "Password changed successfully. Please login again.");
        }

        return "activityTrackerLogin";
    }

    @PostMapping("/activityTracker/login")
    public String login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        ActivityTrackerLogin login =
            activityTrackerLoginService.validateLogin(username, password);

        if (login == null) {
            model.addAttribute("error",
                "Invalid username or password, or account is inactive.");
            return "activityTrackerLogin";
        }

        // Activity Tracker ke separate session attributes
     // Activity Tracker ke separate session attributes
        session.setAttribute("activityTrackerUsername", login.getUsername());

        session.setAttribute("activityTrackerEmployee",
                             login.getEmployeeName());

        session.setAttribute("activityTrackerEmployeeName",
                             login.getEmployeeName());

        session.setAttribute("activityTrackerRole",
                             login.getRole());

        session.setAttribute("activityTrackerProcess",
                             login.getProcessName());

        session.setAttribute("activityTrackerEmployeeId",
                             login.getActualEmployeeId());

        session.setAttribute("activityTrackerActualEmployeeId",
                             login.getActualEmployeeId());

        session.setAttribute("activityTrackerProcessId",
                             login.getProcessId());
        
        if ("ADMIN".equalsIgnoreCase(login.getRole())) {
            return "redirect:/activityTracker/admin";
        }

        if ("USER".equalsIgnoreCase(login.getRole())) {

            if (login.getProcessId() != null) {

                if (login.getProcessId() == 1) {
                    return "redirect:/activityTracker/user/sru";
                }

                if (login.getProcessId() == 2) {
                    return "redirect:/activityTracker/user/surrender";
                }

                if (login.getProcessId() == 3) {
                    return "redirect:/activityTracker/user/nb";
                }
                if (login.getProcessId() == 6) {
                    return "redirect:/activityTracker/user/unclaim";
                }

                if (login.getProcessId() == 7) {
                    return "redirect:/activityTracker/user/repat";
                }
            }

            model.addAttribute("error", "Invalid process assigned to user.");
            return "activityTrackerLogin";
        }

        session.removeAttribute("activityTrackerUsername");
        session.removeAttribute("activityTrackerEmployee");
        session.removeAttribute("activityTrackerRole");
        session.removeAttribute("activityTrackerProcess");
        session.removeAttribute("activityTrackerEmployeeId");

        model.addAttribute("error", "Invalid role.");
        return "activityTrackerLogin";
    }

    @GetMapping("/activityTracker/changePassword")
    public String changePasswordPage() {
        return "activityTrackerChangePassword";
    }

    @PostMapping("/activityTracker/changePassword")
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
            return "activityTrackerChangePassword";
        }

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error",
                "New password and confirm password do not match.");
            return "activityTrackerChangePassword";
        }

        if (newPassword.equals(currentPassword)) {
            model.addAttribute("error",
                "New password must be different from current password.");
            return "activityTrackerChangePassword";
        }

        boolean changed = activityTrackerLoginService.changePassword(
            username, currentPassword, newPassword);

        if (!changed) {
            model.addAttribute("error",
                "Invalid username or current password, or account is inactive.");
            return "activityTrackerChangePassword";
        }

        return "redirect:/activityTracker/login?passwordChanged=true";
    }


@GetMapping("/activityTracker/logout")
public String logout(HttpSession session) {

    session.removeAttribute("activityTrackerUsername");
    session.removeAttribute("activityTrackerEmployee");
    session.removeAttribute("activityTrackerEmployeeName");
    session.removeAttribute("activityTrackerRole");
    session.removeAttribute("activityTrackerProcess");
    session.removeAttribute("activityTrackerEmployeeId");
    session.removeAttribute("activityTrackerActualEmployeeId");
    session.removeAttribute("activityTrackerProcessId");


    return "redirect:/activityTracker/login";
}

    
}
