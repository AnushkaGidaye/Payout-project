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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Service.ActivityTrackerUnclaimUserService;
import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest;

@Controller
@RequestMapping("/activityTracker/user/unclaim")
public class ActivityTrackerUnclaimUserController {

    @Autowired
    private ActivityTrackerUnclaimUserService service;

    private static final String ZONE = "Asia/Kolkata";

    // Open Unclaim User Page
    @GetMapping
    public String userPage(HttpSession session) {

        if (!isAuthorized(session)) {
            return "redirect:/activityTracker/login";
        }

        return "activityTrackerUnclaimUser";
    }

    // Load today's tracker data
    @GetMapping("/data")
    @ResponseBody
    public ResponseEntity<?> getTrackerData(HttpSession session) {

        if (!isAuthorized(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(response(false, "Unauthorized access."));
        }

        try {

            String employeeId =
                session.getAttribute("activityTrackerActualEmployeeId")
                    .toString();

            LocalDate today =
                LocalDate.now(ZoneId.of(ZONE));

            Date activityDate = Date.valueOf(today);

            Map<String, Object> data =
                service.getTrackerData(employeeId, activityDate);

            data.put("date", today.toString());

            return ResponseEntity.ok(data);

        } catch (Exception ex) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response(false, ex.getMessage()));
        }
    }

    // Submit Unclaim Tracker
    @PostMapping("/submit")
    @ResponseBody
    public ResponseEntity<?> submitTracker(
            @RequestBody ActivityTrackerSRUUserRequest request,
            HttpSession session) {

        if (!isAuthorized(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(response(false, "Unauthorized access."));
        }

        try {

            String employeeId =
                session.getAttribute("activityTrackerActualEmployeeId")
                    .toString();

            LocalDate today =
                LocalDate.now(ZoneId.of(ZONE));

            Date activityDate = Date.valueOf(today);

            service.submit(employeeId, activityDate, request);

            return ResponseEntity.ok(
                response(true, "Unclaim Tracker submitted successfully.")
            );

        } catch (IllegalStateException ex) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(response(false, ex.getMessage()));

        } catch (IllegalArgumentException ex) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response(false, ex.getMessage()));

        } catch (Exception ex) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response(false, "Unable to submit Unclaim Tracker."));
        }
    }

    // Validate USER role and Unclaim process
    private boolean isAuthorized(HttpSession session) {

        if (session == null
                || session.getAttribute("activityTrackerRole") == null
                || session.getAttribute("activityTrackerProcessId") == null
                || session.getAttribute("activityTrackerActualEmployeeId") == null) {

            return false;
        }

        String role =
            session.getAttribute("activityTrackerRole").toString();

        String processId =
            session.getAttribute("activityTrackerProcessId").toString();

        return "USER".equalsIgnoreCase(role)
                && "6".equals(processId);
    }

    // JSON response
    private Map<String, Object> response(
            boolean success, String message) {

        Map<String, Object> result =
            new HashMap<String, Object>();

        result.put("success", success);
        result.put("message", message);

        return result;
    }
}
