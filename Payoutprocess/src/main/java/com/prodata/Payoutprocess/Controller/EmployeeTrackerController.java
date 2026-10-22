package com.prodata.Payoutprocess.Controller;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.EmployeeService;
import com.prodata.Payoutprocess.Service.EmployeeTrackerService;
import com.prodata.Payoutprocess.model.CoiTrackerView;
import com.prodata.Payoutprocess.model.Employee;

@Controller
public class EmployeeTrackerController {

    @Autowired
    private EmployeeTrackerService employeeTrackerService;

    @Autowired
    private EmployeeService employeeService;


    // =========================================================
    // USER TRACKER
    // =========================================================

    @GetMapping("/coiTracker/newUser")
    public String openUserTracker(
            HttpSession session,
            Model model) {

        String role =
                (String) session.getAttribute("coiTrackerRole");

        String employeeName =
                (String) session.getAttribute("coiTrackerEmployee");

        if (role == null
                || !"USER".equalsIgnoreCase(role)
                || employeeName == null) {

            return "redirect:/coiTracker/login";
        }


        // Get active employees
        List<Employee> employees =
                employeeService.getActiveEmployees();

        Employee loggedEmployee = null;

        for (Employee employee : employees) {

            if (employee.getEmployeeName()
                    .equalsIgnoreCase(employeeName)) {

                loggedEmployee = employee;
                break;
            }
        }


        if (loggedEmployee == null) {

            return "redirect:/coiTracker/login";
        }


        // Today's date
        Date today =
                Date.valueOf(LocalDate.now());


        employeeTrackerService.ensureDailyTrackerRows(
                loggedEmployee.getId(), today);
        
        // Get tracker data with activity details
        List<CoiTrackerView> trackerData =
                employeeTrackerService.getTrackerViewData(
                        loggedEmployee.getId(),
                        today);


        // Check whether user already submitted today
        boolean alreadySubmitted =
                employeeTrackerService.hasSubmitted(
                        loggedEmployee.getId(),
                        today);


        model.addAttribute(
                "trackerData",
                trackerData);

        model.addAttribute(
                "employeeName",
                loggedEmployee.getEmployeeName());

        model.addAttribute(
                "employeeId",
                loggedEmployee.getId());

        model.addAttribute(
                "alreadySubmitted",
                alreadySubmitted);

        model.addAttribute(
                "role",
                role);


        return "coiTrackerUser";
    }


    // =========================================================
    // USER SUBMIT
    // =========================================================

 @PostMapping("/coiTracker/newUser/submit")
 public String submitUserTracker(

         @RequestParam("trackerId")
         int[] trackerId,

         @RequestParam("activity")
         String[] activity,

         @RequestParam("employeeValue")
         String[] employeeValue,

         @RequestParam("employeeIndProd")
         String[] employeeIndProd,

         HttpSession session) {
	 
     String role =
             (String) session.getAttribute("coiTrackerRole");

     String employeeName =
             (String) session.getAttribute("coiTrackerEmployee");

     // USER login check
     if (role == null
             || !"USER".equalsIgnoreCase(role)
             || employeeName == null) {

         return "redirect:/coiTracker/login";
     }

     // Check array lengths
     if (trackerId.length != activity.length
             || trackerId.length != employeeValue.length
             || trackerId.length != employeeIndProd.length) {

         System.out.println(
                 "COI submit array mismatch: "
                 + "trackerId=" + trackerId.length
                 + ", activity=" + activity.length
                 + ", employeeValue=" + employeeValue.length
                 + ", employeeIndProd=" + employeeIndProd.length
         );

         return "redirect:/coiTracker/newUser";
     }

     // Find logged-in employee
     List<Employee> employees =
             employeeService.getActiveEmployees();

     Employee loggedEmployee = null;

     for (Employee employee : employees) {

         if (employee.getEmployeeName()
                 .equalsIgnoreCase(employeeName)) {

             loggedEmployee = employee;
             break;
         }
     }

     if (loggedEmployee == null) {
         return "redirect:/coiTracker/login";
     }

     // Today's date
     Date today =
             Date.valueOf(LocalDate.now());

     // Only one submission per day
     if (employeeTrackerService.hasSubmitted(
             loggedEmployee.getId(),
             today)) {

         return "redirect:/coiTracker/newUser";
     }

     // =====================================================
     // SAVE ONLY FILLED CELLS
     // =====================================================

     for (int i = 0; i < trackerId.length; i++) {

         String currentActivity =
                 activity[i] == null
                         ? ""
                         : activity[i].trim();

         String currentEmployeeValue =
                 employeeValue[i] == null
                         ? ""
                         : employeeValue[i].trim();

         String currentIndProd =
                 employeeIndProd[i] == null
                         ? ""
                         : employeeIndProd[i].trim();

         // -------------------------------------------------
         // TOTAL ROWS
         // Do not save Total min / Total working Hrs
         // -------------------------------------------------
         if ("Total min".equalsIgnoreCase(currentActivity)
                 || "Total working Hrs"
                         .equalsIgnoreCase(currentActivity)) {

             continue;
         }

         // -------------------------------------------------
         // OTHER ACTIVITY
         // User manually enters Ind Prod
         // -------------------------------------------------
         if ("Other Activity"
        	        .equalsIgnoreCase(currentActivity)) {

        	    if (currentEmployeeValue.isEmpty()
        	            && currentIndProd.isEmpty()) {

        	        continue;
        	    }

        	    employeeTrackerService.updateEmployeeData(
        	            loggedEmployee.getId(),
        	            trackerId[i],
        	            currentEmployeeValue,
        	            currentIndProd,
        	            today
        	    );

        	    continue;
        	}

         // 0 is NOT blank, so it will be saved
         employeeTrackerService.updateEmployeeData(
                 loggedEmployee.getId(),
                 trackerId[i],
                 currentEmployeeValue,
                 currentIndProd,
                 today
         );
     }

     // =====================================================
     // MARK SUBMISSION COMPLETED
     // =====================================================

     employeeTrackerService.saveSubmission(
             loggedEmployee.getId(),
             today
     );

     return "redirect:/coiTracker/newUser";
 }


    // =========================================================
    // ADMIN TRACKER
    // =========================================================

    @GetMapping("/coiTracker/newAdmin")
    public String openAdminTracker(

            @RequestParam(
                    value = "employeeId",
                    required = false)
            Integer employeeId,

            HttpSession session,
            Model model) {


        String role =
                (String) session.getAttribute("coiTrackerRole");


        if (role == null
                || !"ADMIN".equalsIgnoreCase(role)) {

            return "redirect:/coiTracker/login";
        }


        // Active employees
        List<Employee> employees =
                employeeService.getActiveEmployees();


        Date today =
                Date.valueOf(LocalDate.now());


        // If employee selected
        if (employeeId != null) {


            List<CoiTrackerView> trackerData =
                    employeeTrackerService.getTrackerViewData(
                            employeeId,
                            today);


            model.addAttribute(
                    "trackerData",
                    trackerData);

            model.addAttribute(
                    "selectedEmployeeId",
                    employeeId);
        }


        model.addAttribute(
                "employees",
                employees);

        model.addAttribute(
                "role",
                role);


        return "coiTrackerAdmin";
    }


    // =========================================================
    // ADMIN SAVE
    // =========================================================

    @PostMapping("/coiTracker/newAdmin/save")
    public String saveAdminTracker(

            @RequestParam("employeeId")
            int employeeId,

            @RequestParam("trackerId")
            int[] trackerId,

            @RequestParam("employeeValue")
            String[] employeeValue,

            @RequestParam("employeeIndProd")
            String[] employeeIndProd,

            HttpSession session) {


        String role =
                (String) session.getAttribute("coiTrackerRole");


        if (role == null
                || !"ADMIN".equalsIgnoreCase(role)) {

            return "redirect:/coiTracker/login";
        }


        // Check array lengths
        if (trackerId.length != employeeValue.length
                || trackerId.length != employeeIndProd.length) {

            return "redirect:/coiTracker/newAdmin";
        }


        Date today =
                Date.valueOf(LocalDate.now());


        // Admin can edit/save anytime
        for (int i = 0;
             i < trackerId.length;
             i++) {


            employeeTrackerService.updateEmployeeData(
                    employeeId,
                    trackerId[i],
                    employeeValue[i],
                    employeeIndProd[i],
                    today);
        }


        return "redirect:/coiTracker/newAdmin?employeeId="
                + employeeId;
    }
    
}