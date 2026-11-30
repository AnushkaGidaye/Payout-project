package com.prodata.Payoutprocess.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ActivityTrackerSRURepo;

@Service
public class ActivityTrackerSRUService {

    @Autowired
    private ActivityTrackerSRURepo activityTrackerSRURepo;

    // Get SRU activities
    public List<Map<String, Object>> getSRUActivities() {
        return activityTrackerSRURepo.getSRUActivities();
    }

    // Get active SRU employees
    public List<Map<String, Object>> getSRUEmployees() {
        return activityTrackerSRURepo.getSRUEmployees();
    }

    // Get saved SRU entries for selected date
    public List<Map<String, Object>> getSRUEntries(String activityDate) {
        return activityTrackerSRURepo.getSRUEntries(activityDate);
    }

    // Get employee-wise total hours for selected date
    public List<Map<String, Object>> getSRUUserHours(String activityDate) {
        return activityTrackerSRURepo.getSRUUserHours(activityDate);
    }

    // Save or update SRU entry
    public void saveSRUEntry(
            long activityId,
            String employeeId,
            String activityDate,
            BigDecimal employeeValue,
            BigDecimal activityTime,
            String remarks) {

        activityTrackerSRURepo.saveSRUEntry(
                activityId,
                employeeId,
                activityDate,
                employeeValue,
                activityTime,
                remarks
        );
    }
}
