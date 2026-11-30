
package com.prodata.Payoutprocess.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ActivityTrackerSurrenderRepo;

@Service
public class ActivityTrackerSurrenderService {

    @Autowired
    private ActivityTrackerSurrenderRepo repo;

    public List<Map<String, Object>> getSurrenderActivities() {
        return repo.getSurrenderActivities();
    }

    public List<Map<String, Object>> getSurrenderEmployees() {
        return repo.getSurrenderEmployees();
    }

    public List<Map<String, Object>> getSurrenderEntries(String date) {
        return repo.getSurrenderEntries(date);
    }

    public List<Map<String, Object>> getSurrenderUserHours(String date) {
        return repo.getSurrenderUserHours(date);
    }

    public void saveSurrenderEntry(
            long activityId,
            String employeeId,
            String activityDate,
            BigDecimal employeeValue,
            BigDecimal activityTime,
            String remarks) {

        repo.saveSurrenderEntry(
            activityId,
            employeeId,
            activityDate,
            employeeValue,
            activityTime,
            remarks
        );
    }
}
