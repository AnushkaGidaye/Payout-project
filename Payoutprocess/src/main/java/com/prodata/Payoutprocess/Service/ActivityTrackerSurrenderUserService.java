package com.prodata.Payoutprocess.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest;
import com.prodata.Payoutprocess.model.ActivityTrackerSRUUserRequest.Entry;
import com.prodata.Payoutprocess.repo.ActivityTrackerSurrenderUserRepo;

@Service
public class ActivityTrackerSurrenderUserService {

    @Autowired
    private ActivityTrackerSurrenderUserRepo repo;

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

        if (!repo.isSurrenderEmployee(employeeId)) {
            throw new IllegalArgumentException("Invalid Surrender employee.");
        }

        Map<String, Object> data = getTrackerData(employeeId, activityDate);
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
            throw new IllegalArgumentException("Employee ID is required.");
        }

        if (request == null || request.getEntries() == null
                || request.getEntries().isEmpty()) {
            throw new IllegalArgumentException("Please enter tracker details.");
        }

        if (!repo.isSurrenderEmployee(employeeId)) {
            throw new IllegalArgumentException("Invalid Surrender employee.");
        }

        if (repo.isSubmitted(employeeId, activityDate)) {
            throw new IllegalArgumentException("You have already submitted today's tracker.");
        }

        List<Map<String, Object>> activities = repo.getActivities();

        Map<Long, Map<String, Object>> activityMap =
                new HashMap<Long, Map<String, Object>>();

        for (Map<String, Object> activity : activities) {
            Long id = ((Number) activity.get("activity_id")).longValue();
            activityMap.put(id, activity);
        }

        int savedCount = 0;

        for (Entry entry : request.getEntries()) {

            if (entry == null || entry.getActivityId() == null) {
                continue;
            }

            Map<String, Object> activity =
                    activityMap.get(entry.getActivityId());

            if (activity == null) {
                throw new IllegalArgumentException("Invalid activity selected.");
            }

            String activityName =
                    String.valueOf(activity.get("activity_name"));

            String activityType =
                    activity.get("activity_type") == null
                    ? "" : String.valueOf(activity.get("activity_type")).trim();

            BigDecimal completedVolume = null;
            BigDecimal actualTime = null;
            String remarks = entry.getRemarks();

            // Other Activity: user can enter remarks and/or manual time
            if ("Other Activity".equalsIgnoreCase(activityName)) {

                actualTime = parseTime(entry.getActivityTime());

                if ((remarks == null || remarks.trim().isEmpty())
                        && actualTime == null) {
                    continue;
                }
            }

            // Other manual-time activity rows
            else if ("-".equals(activityType)) {

                actualTime = parseTime(entry.getActivityTime());

                if (actualTime == null) {
                    continue;
                }

                completedVolume = null;
            }

            // Normal Bulk / Individual activities
            else {

                completedVolume = toBigDecimal(entry.getEmployeeValue());

                if (completedVolume == null) {
                    continue;
                }

                if (completedVolume.compareTo(BigDecimal.ZERO) < 0) {
                    throw new IllegalArgumentException("Volume cannot be negative.");
                }

                BigDecimal standardTime =
                        toBigDecimal(activity.get("standard_time_minutes"));

                BigDecimal averageVolume =
                        toBigDecimal(activity.get("average_volume"));

                if ("Bulk".equalsIgnoreCase(activityType)) {

                    actualTime = standardTime;
                }
                else if ("Individual".equalsIgnoreCase(activityType)) {

                    if (standardTime != null && averageVolume != null
                            && averageVolume.compareTo(BigDecimal.ZERO) > 0) {

                        actualTime = standardTime
                                .divide(averageVolume, 8, RoundingMode.HALF_UP)
                                .multiply(completedVolume)
                                .setScale(2, RoundingMode.HALF_UP);
                    }
                }
            }

            repo.insertEntry(
                entry.getActivityId(),
                employeeId,
                activityDate,
                completedVolume,
                actualTime,
                remarks
            );

            savedCount++;
        }

        if (savedCount == 0) {
            throw new IllegalArgumentException("Please enter at least one activity.");
        }

        repo.createSubmission(employeeId, activityDate);
    }

    public String getHistoricalEmployeeName(String employeeId) {
        return repo.getSurrenderEmployeeName(employeeId);
    }

    private BigDecimal parseTime(String value) {

        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        BigDecimal time = new BigDecimal(value.trim());

        if (time.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Activity time cannot be negative.");
        }

        return time;
    }

    private BigDecimal toBigDecimal(Object value) {

        if (value == null) {
            return null;
        }

        String text = String.valueOf(value).trim();

        if (text.isEmpty()) {
            return null;
        }

        return new BigDecimal(text);
    }
}
