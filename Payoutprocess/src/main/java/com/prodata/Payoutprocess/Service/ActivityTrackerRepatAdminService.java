package com.prodata.Payoutprocess.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ActivityTrackerRepatAdminRepo;

@Service
public class ActivityTrackerRepatAdminService {

    @Autowired
    private ActivityTrackerRepatAdminRepo repo;

    public List<Map<String, Object>> getActivities() {
        return repo.getActivities();
    }

    public List<Map<String, Object>> getEmployees() {
        return repo.getEmployees();
    }

    public List<Map<String, Object>> getEntries(String date) {
        return repo.getEntries(date);
    }

    public List<Map<String, Object>> getUserHours(String date) {

        List<Map<String, Object>> employees = repo.getEmployees();
        List<Map<String, Object>> activities = repo.getActivities();
        List<Map<String, Object>> entries = repo.getEntries(date);

        Map<Long, Map<String, Object>> activityMap =
            new HashMap<Long, Map<String, Object>>();

        for (Map<String, Object> activity : activities) {

            activityMap.put(
                ((Number) activity.get("activity_id")).longValue(),
                activity
            );
        }

        Map<String, BigDecimal> totals =
            new HashMap<String, BigDecimal>();

        for (Map<String, Object> employee : employees) {

            totals.put(
                employee.get("actual_employee_id").toString(),
                BigDecimal.ZERO
            );
        }

        for (Map<String, Object> entry : entries) {

            String employeeId =
                entry.get("actual_employee_id").toString();

            Long activityId =
                ((Number) entry.get("activity_id")).longValue();

            Map<String, Object> activity = activityMap.get(activityId);

            if (activity == null || !totals.containsKey(employeeId)) {
                continue;
            }

            BigDecimal minutes = calculateTime(activity, entry);

            if (minutes != null) {
                totals.put(
                    employeeId,
                    totals.get(employeeId).add(minutes)
                );
            }
        }

        List<Map<String, Object>> result =
            new ArrayList<Map<String, Object>>();

        for (Map<String, Object> employee : employees) {

            String id = employee.get("actual_employee_id").toString();

            BigDecimal minutes = totals.get(id)
                .setScale(2, RoundingMode.HALF_UP);

            Map<String, Object> row =
                new HashMap<String, Object>();

            row.put("actual_employee_id", id);
            row.put("employee_name", employee.get("employee_name"));
            row.put("total_minutes", minutes);

            row.put(
                "total_hours",
                minutes.compareTo(BigDecimal.ZERO) == 0
                    ? 0
                    : minutes.divide(
                        new BigDecimal("60"),
                        0,
                        RoundingMode.CEILING
                    ).intValue()
            );

            result.add(row);
        }

        return result;
    }

    public void saveEntry(
            long activityId,
            String employeeId,
            String date,
            BigDecimal employeeValue,
            BigDecimal manualTime,
            String remarks) {

        Map<String, Object> selectedActivity = null;

        for (Map<String, Object> activity : repo.getActivities()) {

            if (((Number) activity.get("activity_id")).longValue()
                    == activityId) {

                selectedActivity = activity;
                break;
            }
        }

        if (selectedActivity == null) {
            throw new IllegalArgumentException("Invalid Repat activity.");
        }

        String name = text(selectedActivity.get("activity_name"));
        String type = text(selectedActivity.get("activity_type"));

        BigDecimal activityTime;

        // Other Activity
        if ("other activity".equalsIgnoreCase(name)) {

            activityTime = validateManualTime(manualTime);

        }
        // Manual activity
        else if ("-".equals(type)) {

            activityTime = validateManualTime(manualTime);

        }
        else {

            if (employeeValue != null
                    && employeeValue.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                    "Employee value cannot be negative.");
            }

            if (employeeValue == null) {
                activityTime = null;
            }
            else if ("bulk".equalsIgnoreCase(type)) {

                activityTime = decimal(
                    selectedActivity.get("standard_time_minutes"));

                if (activityTime == null) {
                    throw new IllegalArgumentException(
                        "Standard time is missing.");
                }

            }
            else if ("individual".equalsIgnoreCase(type)) {

                BigDecimal standard = decimal(
                    selectedActivity.get("standard_time_minutes"));

                BigDecimal average = decimal(
                    selectedActivity.get("average_volume"));

                if (standard == null || average == null
                        || average.compareTo(BigDecimal.ZERO) <= 0) {

                    throw new IllegalArgumentException(
                        "Invalid average volume or standard time.");
                }

                activityTime = standard.divide(
                    average, 8, RoundingMode.HALF_UP)
                    .multiply(employeeValue)
                    .setScale(2, RoundingMode.HALF_UP);

            }
            else {

                throw new IllegalArgumentException(
                    "Unknown Repat activity type: " + type);
            }
        }

        repo.saveEntry(
            activityId,
            employeeId,
            date,
            employeeValue,
            activityTime,
            remarks
        );
    }

    private BigDecimal calculateTime(
            Map<String, Object> activity,
            Map<String, Object> entry) {

        String name = text(activity.get("activity_name"));
        String type = text(activity.get("activity_type"));

        // Other Activity
        if ("other activity".equalsIgnoreCase(name)) {
            return decimal(entry.get("actual_time_minutes"));
        }

        // Manual activity
        if ("-".equals(type)) {
            return decimal(entry.get("actual_time_minutes"));
        }

        BigDecimal value =
            decimal(entry.get("completed_volume"));

        if (value == null) {
            return BigDecimal.ZERO;
        }

        // Bulk
        if ("bulk".equalsIgnoreCase(type)) {

            return decimal(
                activity.get("standard_time_minutes"));
        }

        // Individual
        if ("individual".equalsIgnoreCase(type)) {

            BigDecimal standard =
                decimal(activity.get("standard_time_minutes"));

            BigDecimal average =
                decimal(activity.get("average_volume"));

            if (standard == null || average == null
                    || average.compareTo(BigDecimal.ZERO) <= 0) {
                return BigDecimal.ZERO;
            }

            return standard.divide(
                average, 8, RoundingMode.HALF_UP)
                .multiply(value)
                .setScale(2, RoundingMode.HALF_UP);
        }

        return decimal(entry.get("actual_time_minutes"));
    }

    private BigDecimal validateManualTime(BigDecimal time) {

        if (time != null && time.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Activity time cannot be negative.");
        }

        return time;
    }

    private BigDecimal decimal(Object value) {

        if (value == null || value.toString().trim().isEmpty()) {
            return null;
        }

        return new BigDecimal(value.toString().trim());
    }

    private String text(Object value) {
        return value == null ? "" : value.toString().trim();
    }
}
