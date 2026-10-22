package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.EmployeeService;
import org.springframework.dao.DataIntegrityViolationException;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;


@PostMapping("/coiTracker/admin/employee/add")
public String addEmployee(
        @RequestParam("actualEmployeeId") String actualEmployeeId,
        @RequestParam("employeeName") String employeeName,
        @RequestParam("password") String password,
        HttpSession session) {

    String role = (String) session.getAttribute("coiTrackerRole");

    if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
        return "redirect:/coiTracker/login";
    }

    actualEmployeeId = actualEmployeeId.trim();
    String username = actualEmployeeId;
    
    if (actualEmployeeId == null || actualEmployeeId.trim().isEmpty()
            || employeeName == null || employeeName.trim().isEmpty()
            || username == null || username.trim().isEmpty()
            || password == null || password.trim().isEmpty()) {
        return "redirect:/coiTracker/admin?error=required";
    }

    try {
        employeeService.addEmployee(
                actualEmployeeId, employeeName, username, password);

        return "redirect:/coiTracker/admin?success=employeeAdded";

    } catch (IllegalArgumentException e) {
        return "redirect:/coiTracker/admin?error=" + e.getMessage();

    } catch (DataIntegrityViolationException e) {
        return "redirect:/coiTracker/admin?error=duplicate";
    }
}


    @PostMapping("/coiTracker/admin/employee/deactivate")
    public String deactivateEmployee(
            @RequestParam("id") int id,
            HttpSession session) {

        String role = (String) session.getAttribute("coiTrackerRole");

        if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
            return "redirect:/coiTracker/login";
        }

        employeeService.deactivateEmployee(id);

        return "redirect:/coiTracker/admin";
    }
}