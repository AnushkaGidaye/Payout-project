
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

import com.prodata.Payoutprocess.Service.ActivityTrackerSurrenderUserService;
import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest;

@Controller
public class ActivityTrackerSurrenderUserController {

    @Autowired
    private ActivityTrackerSurrenderUserService service;

    private boolean isSurrenderUser(HttpSession session) {

        Object role = session.getAttribute("activityTrackerRole");
        Object processId = session.getAttribute("activityTrackerProcessId");
        Object employeeId =
            session.getAttribute("activityTrackerActualEmployeeId");

        return role != null
            && "USER".equalsIgnoreCase(role.toString())
            && processId != null
            && "2".equals(processId.toString())
            && employeeId != null
            && !employeeId.toString().trim().isEmpty();
    }

    @GetMapping("/activityTracker/user/surrender")
    public String surrenderUserPage(HttpSession session, Model model) {

        if (!isSurrenderUser(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute(
            "employeeName",
            session.getAttribute("activityTrackerEmployeeName")
        );

        return "activityTrackerSurrenderUser";
    }

    @GetMapping("/activityTracker/user/surrender/data")
    @ResponseBody
    public ResponseEntity<?> getSurrenderData(HttpSession session) {

        if (!isSurrenderUser(session)) {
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

    @PostMapping("/activityTracker/user/surrender/submit")
    @ResponseBody
    public ResponseEntity<?> submitSurrender(
            HttpSession session,
            @RequestBody ActivityTrackerSRUUserRequest request) {

        if (!isSurrenderUser(session)) {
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
            response.put("message",
                "Surrender Tracker submitted successfully.");

            return ResponseEntity.ok(response);

        } catch (IllegalStateException ex) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ex.getMessage());

        } catch (IllegalArgumentException ex) {

            return ResponseEntity.badRequest()
                .body(ex.getMessage());
        }
    }
}
