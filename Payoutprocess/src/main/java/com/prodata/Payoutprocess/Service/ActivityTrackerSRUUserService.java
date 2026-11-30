package com.prodata.Payoutprocess.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest;
import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest.Entry;
import com.prodata.Payoutprocess.repo.ActivityTrackerSRUUserRepo;

@Service
public class ActivityTrackerSRUUserService {

    @Autowired
    private ActivityTrackerSRUUserRepo repo;

    public Map<String, Object> getTrackerData(
            String employeeId, Date activityDate) {

        Map<String, Object> result = new HashMap<>();

        result.put("activities", repo.getActivities());
        result.put("entries", repo.getEmployeeEntries(employeeId, activityDate));
        result.put("submitted", repo.isSubmitted(employeeId, activityDate));

        return result;
    }

    public Map<String, Object> getHistoricalTrackerData(
            String employeeId, Date activityDate) {

        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is missing.");
        }

        if (!repo.isSRUEmployee(employeeId)) {
            throw new IllegalArgumentException("Invalid SRU employee.");
        }

        Map<String, Object> result = new HashMap<>();

        result.put("activities", repo.getActivities());
        result.put(
            "entries",
            repo.getEmployeeEntries(employeeId, activityDate)
        );
        result.put(
            "submitted",
            repo.isSubmitted(employeeId, activityDate)
        );

        result.put("date", activityDate.toString());
        result.put("readOnly", true);

        return result;
    }
    
    @Transactional
    public void submit(
            String employeeId,
            Date activityDate,
            ActivityTrackerSRUUserRequest request) {

        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is missing.");
        }

        if (request == null || request.getEntries() == null) {
            throw new IllegalArgumentException("No activity data received.");
        }

        if (repo.isSubmitted(employeeId, activityDate)) {
            throw new IllegalStateException(
                "You have already submitted your SRU tracker for today.");
        }

        List<Map<String, Object>> activities = repo.getActivities();

        Map<Long, Map<String, Object>> activityMap = new HashMap<>();

        for (Map<String, Object> activity : activities) {
            Long id = ((Number) activity.get("activity_id")).longValue();
            activityMap.put(id, activity);
        }

        // Submission header is inserted first.
        // The unique employee/date constraint prevents duplicate submissions.
        repo.createSubmission(employeeId, activityDate);
        int savedEntries = 0;

        for (Entry entry : request.getEntries()) {

            if (entry.getActivityId() == null) {
                continue;
            }

            Map<String, Object> activity =
                activityMap.get(entry.getActivityId());

            if (activity == null) {
                throw new IllegalArgumentException("Invalid SRU activity.");
            }

            String activityName =
                String.valueOf(activity.get("activity_name"));

            String activityType =
                activity.get("activity_type") == null
                ? ""
                : String.valueOf(activity.get("activity_type")).trim();

            String employeeValueText = entry.getEmployeeValue() == null
                ? "" : entry.getEmployeeValue().trim();

            String activityTimeText = entry.getActivityTime() == null
                ? "" : entry.getActivityTime().trim();

            String remarks = entry.getRemarks() == null
                ? "" : entry.getRemarks().trim();

            BigDecimal completedVolume = null;
            BigDecimal actualTime = null;

            // Other Activity: description + manually entered time
         // Other Activity: description OR Activity Time, either one is allowed
            if ("Other Activity".equalsIgnoreCase(activityName)) {

                if (remarks.isEmpty() && activityTimeText.isEmpty()) {
                    continue;
                }

                if (!activityTimeText.isEmpty()) {
                    actualTime = parseTime(activityTimeText);
                }

                repo.insertEntry(
                    entry.getActivityId(),
                    employeeId,
                    activityDate,
                    null,
                    actualTime,
                    remarks.isEmpty() ? null : remarks
                );

                savedEntries++;
                continue;
            }

            // Meeting / Hold / System Issue / Training:
            // Employee Value stays blank; Activity Time is manual.
         // Meeting / Hold / System Issue / Training
         // Employee Value blank; Activity Time manually entered
         if ("-".equalsIgnoreCase(activityType)) {

             if (activityTimeText.isEmpty()) {
                 continue;
             }

             actualTime = parseTime(activityTimeText);

             repo.insertEntry(
                 entry.getActivityId(),
                 employeeId,
                 activityDate,
                 null,
                 actualTime,
                 null
             );

             savedEntries++;
             continue;
         }

            // Normal Bulk / Individual activities
            if (employeeValueText.isEmpty()) {
                continue;
            }

            completedVolume = parseTime(employeeValueText);

            if (completedVolume.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                    "Employee Value cannot be negative.");
            }

            BigDecimal standardTime =
                toBigDecimal(activity.get("standard_time_minutes"));

            BigDecimal averageVolume =
                toBigDecimal(activity.get("average_volume"));

            if ("Bulk".equalsIgnoreCase(activityType)) {

                actualTime = standardTime;

            } else if ("Individual".equalsIgnoreCase(activityType)) {

                if (standardTime == null || averageVolume == null
                        || averageVolume.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException(
                        "Standard Time or Average Volume is missing for "
                        + activityName);
                }

                actualTime = standardTime
                    .divide(averageVolume, 8, RoundingMode.HALF_UP)
                    .multiply(completedVolume);

            } else {
                // No calculation metadata: don't invent a time.
                actualTime = null;
            }

            repo.insertEntry(
                entry.getActivityId(),
                employeeId,
                activityDate,
                completedVolume,
                actualTime,
                null
            );
            savedEntries++;
        }
        if (savedEntries == 0) {
            throw new IllegalArgumentException(
                "Please enter at least one activity value before submitting.");
        }
    }

    private BigDecimal parseTime(String value) {

        try {
            BigDecimal number = new BigDecimal(value);

            if (number.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                    "Value cannot be negative.");
            }

            return number;

        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                "Please enter a valid numeric value.");
        }
    }

    private BigDecimal toBigDecimal(Object value) {

        if (value == null) {
            return null;
        }

        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }

        return new BigDecimal(value.toString());
    }
    
    public String getHistoricalEmployeeName(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is missing.");
        }

        return repo.getSRUEmployeeName(employeeId);
    }
    
}