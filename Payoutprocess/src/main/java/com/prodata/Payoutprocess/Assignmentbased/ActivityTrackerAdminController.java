
package com.prodata.Payoutprocess.Assignmentbased;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.ActivityTrackerLoginService;
import java.util.List;

@Controller
public class ActivityTrackerAdminController {

    @Autowired
    private ActivityTrackerLoginService activityTrackerLoginService;

    private boolean isAdmin(HttpSession session) {
        String role = (String) session.getAttribute(
            "activityTrackerRole");

        return role != null && "ADMIN".equalsIgnoreCase(role);
    }

    private List<String> getProcesses() {
        return activityTrackerLoginService.getActiveProcessNames();
    }

    @GetMapping("/activityTracker/admin")
    public String adminPage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute("processes", getProcesses());
        return "activityTrackerAdmin";
    }

    @PostMapping("/activityTracker/admin/employee/add")
    public String addEmployee(
            @RequestParam("actualEmployeeId") String actualEmployeeId,
            @RequestParam("employeeName") String employeeName,
            @RequestParam("password") String password,
            @RequestParam("role") String role,
            @RequestParam(value = "processName", required = false)
            String processName,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute("processes", getProcesses());

        if (actualEmployeeId == null || employeeName == null
                || password == null || role == null
                || actualEmployeeId.trim().isEmpty()
                || employeeName.trim().isEmpty()
                || password.isEmpty()) {

            model.addAttribute("error", "Please fill in all fields.");
            return "activityTrackerAdmin";
        }

        try {
            boolean created = activityTrackerLoginService.createEmployee(
                actualEmployeeId,
                employeeName,
                password,
                role,
                processName
            );

            if (!created) {
                model.addAttribute("error",
                    "Employee ID already exists or the details are invalid.");
                return "activityTrackerAdmin";
            }

            model.addAttribute("success",
                "Employee added successfully. Username is the Actual Employee ID.");

        } catch (org.springframework.dao.DataAccessException ex) {
            model.addAttribute("error",
                "Employee could not be added. Check the entered details.");
        }

        return "activityTrackerAdmin";
    }
}
