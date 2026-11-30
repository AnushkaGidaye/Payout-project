package com.prodata.Payoutprocess.Assignmentbased;

import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Service.ActivityTrackerSRUUserService;
import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.format.DateTimeParseException;

@Controller
public class ActivityTrackerSRUUserController {

    @Autowired
    private ActivityTrackerSRUUserService service;

    private boolean isSRUUser(HttpSession session) {

        Object role = session.getAttribute("activityTrackerRole");
        Object processId = session.getAttribute("activityTrackerProcessId");
        Object employeeId =
            session.getAttribute("activityTrackerActualEmployeeId");

        return role != null
            && "USER".equalsIgnoreCase(role.toString())
            && processId != null
            && "1".equals(processId.toString())
            && employeeId != null
            && !employeeId.toString().trim().isEmpty();
    }

    @GetMapping("/activityTracker/user/sru")
    public String sruUserPage(HttpSession session, Model model) {

        if (!isSRUUser(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute(
            "employeeName",
            session.getAttribute("activityTrackerEmployeeName")
        );

        return "activityTrackerSRUUser";
    }

    @GetMapping("/activityTracker/user/sru/data")
    @ResponseBody
    public ResponseEntity<?> getSRUData(HttpSession session) {

        if (!isSRUUser(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Session expired. Please login again.");
        }

        String employeeId =
            session.getAttribute("activityTrackerActualEmployeeId").toString();

        Date today = Date.valueOf(
            LocalDate.now(ZoneId.of("Asia/Kolkata"))
        );

        Map<String, Object> result =
            service.getTrackerData(employeeId, today);

        result.put("date", today.toString());

        return ResponseEntity.ok(result);
    }

    @PostMapping("/activityTracker/user/sru/submit")
    @ResponseBody
    public ResponseEntity<?> submitSRU(
            HttpSession session,
            @RequestBody ActivityTrackerSRUUserRequest request) {

        if (!isSRUUser(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Session expired. Please login again.");
        }

        String employeeId =
            session.getAttribute("activityTrackerActualEmployeeId").toString();

        Date today = Date.valueOf(
            LocalDate.now(ZoneId.of("Asia/Kolkata"))
        );

        try {
            service.submit(employeeId, today, request);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "SRU Tracker submitted successfully.");

            return ResponseEntity.ok(response);

        } catch (IllegalStateException ex) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ex.getMessage());

        } catch (IllegalArgumentException ex) {

            return ResponseEntity.badRequest()
                .body(ex.getMessage());
        }
    }
    
    private boolean isAdmin(HttpSession session) {
        Object role = session.getAttribute("activityTrackerRole");

        return role != null
            && "ADMIN".equalsIgnoreCase(role.toString());
    }
}