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
import com.prodata.Payoutprocess.repo.ActivityTrackerUnclaimUserRepo;

@Service
public class ActivityTrackerUnclaimUserService {

    @Autowired
    private ActivityTrackerUnclaimUserRepo repo;

    public Map<String, Object> getTrackerData(
            String employeeId, Date activityDate) {

        Map<String, Object> data = new HashMap<String, Object>();

        data.put("activities", repo.getActivities());
        data.put("entries", repo.getEmployeeEntries(employeeId, activityDate));
        data.put("submitted", repo.isSubmitted(employeeId, activityDate));

        return data;
    }

    public Map<String, Object> getHistoricalTrackerData(
            String employeeId, Date activityDate) {

        if (!repo.isUnclaimEmployee(employeeId)) {
            throw new IllegalArgumentException("Invalid Unclaim employee.");
        }

        Map<String, Object> data =
            getTrackerData(employeeId, activityDate);

        data.put("date", activityDate);
        data.put("readOnly", true);

        return data;
    }

    @Transactional
    public void submit(
            String employeeId,
            Date activityDate,
            ActivityTrackerSRUUserRequest request) {

        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid employee ID.");
        }

        if (request == null || request.getEntries() == null) {
            throw new IllegalArgumentException("No tracker data received.");
        }

        if (!repo.isUnclaimEmployee(employeeId)) {
            throw new IllegalArgumentException("Invalid Unclaim employee.");
        }

        if (repo.isSubmitted(employeeId, activityDate)) {
            throw new IllegalStateException(
                "Unclaim Tracker already submitted for this date.");
        }

        List<Map<String, Object>> activities = repo.getActivities();

        Map<Long, Map<String, Object>> activityMap =
            new HashMap<Long, Map<String, Object>>();

        for (Map<String, Object> activity : activities) {

            Long activityId =
                ((Number) activity.get("activity_id")).longValue();

            activityMap.put(activityId, activity);
        }

        int savedCount = 0;

        for (Entry entry : request.getEntries()) {

            if (entry == null || entry.getActivityId() == null) {
                continue;
            }

            Long activityId = entry.getActivityId();

            Map<String, Object> activity = activityMap.get(activityId);

            if (activity == null) {
                throw new IllegalArgumentException(
                    "Invalid Unclaim activity selected.");
            }

            String activityName =
                text(activity.get("activity_name"));

            String activityType =
                text(activity.get("activity_type"));

            BigDecimal completedVolume = null;
            BigDecimal actualTime = null;

            String remarks = entry.getRemarks();

            // Other Activity: Description + manual time
            if ("Other Activity".equalsIgnoreCase(activityName)) {

                actualTime = parseTime(entry.getActivityTime());

                if ((remarks == null || remarks.trim().isEmpty())
                        && actualTime == null) {
                    continue;
                }

            }
            // Manual activity
            else if ("-".equals(activityType)) {

                actualTime = parseTime(entry.getActivityTime());

                if (actualTime == null) {
                    continue;
                }

            }
            else {

                completedVolume =
                    toBigDecimal(entry.getEmployeeValue());

                if (completedVolume == null) {
                    continue;
                }

                if (completedVolume.compareTo(BigDecimal.ZERO) < 0) {
                    throw new IllegalArgumentException(
                        "Employee value cannot be negative.");
                }

                BigDecimal standardTime =
                    toBigDecimal(activity.get("standard_time_minutes"));

                BigDecimal averageVolume =
                    toBigDecimal(activity.get("average_volume"));

                if (standardTime == null) {
                    throw new IllegalArgumentException(
                        "Standard time is missing for " + activityName);
                }


             // Bulk calculation
             // Bulk and Bulk/Individual calculation
                if ("Bulk".equalsIgnoreCase(activityType)
                        || "Bulk/Individual".equalsIgnoreCase(activityType)) {

                    actualTime = standardTime;

             }
             // Individual calculation
             else if ("Individual".equalsIgnoreCase(activityType)) {

                 if (averageVolume == null
                         || averageVolume.compareTo(BigDecimal.ZERO) <= 0) {

                     throw new IllegalArgumentException(
                         "Average volume is invalid for " + activityName);
                 }

                 actualTime = standardTime
                     .divide(averageVolume, 8, RoundingMode.HALF_UP)
                     .multiply(completedVolume)
                     .setScale(2, RoundingMode.HALF_UP);

             }
             else {

                 throw new IllegalArgumentException(
                     "Invalid activity type for " + activityName);
             }

            }

            repo.insertEntry(
                activityId,
                employeeId,
                activityDate,
                completedVolume,
                actualTime,
                remarks
            );

            savedCount++;
        }

        if (savedCount == 0) {
            throw new IllegalArgumentException(
                "Please enter at least one activity before submitting.");
        }

        repo.createSubmission(employeeId, activityDate);
    }

    public String getHistoricalEmployeeName(String employeeId) {
        return repo.getUnclaimEmployeeName(employeeId);
    }

    private BigDecimal parseTime(String value) {

        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        try {

            BigDecimal time = new BigDecimal(value.trim());

            if (time.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                    "Activity time cannot be negative.");
            }

            return time;

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                "Please enter a valid activity time.");
        }
    }

    private BigDecimal toBigDecimal(Object value) {

        if (value == null || value.toString().trim().isEmpty()) {
            return null;
        }

        try {
            return new BigDecimal(value.toString().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                "Please enter a valid numeric value.");
        }
    }

    private String text(Object value) {
        return value == null ? "" : value.toString().trim();
    }
}
