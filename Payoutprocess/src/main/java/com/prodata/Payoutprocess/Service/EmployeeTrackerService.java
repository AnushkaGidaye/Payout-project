package com.prodata.Payoutprocess.Service;

import java.sql.Date;
import java.util.List;
import com.prodata.Payoutprocess.model.CoiTrackerView;

import com.prodata.Payoutprocess.model.EmployeeTracker;
import com.prodata.Payoutprocess.model.AdminTrackerRow;

public interface EmployeeTrackerService {

    List<EmployeeTracker> getTrackerData(
            int employeeId,
            Date trackerDate);
    
    List<CoiTrackerView> getTrackerViewData(
            int employeeId,
            Date trackerDate);

    void updateEmployeeData(
            int employeeId,
            int trackerId,
            String employeeValue,
            String employeeIndProd,
            Date trackerDate);

    boolean hasSubmitted(
            int employeeId,
            Date submissionDate);

    void saveSubmission(
            int employeeId,
            Date submissionDate);
    
    void ensureDailyTrackerRows(
            int employeeId,
            Date trackerDate);
    
    List<java.util.Map<String, Object>> getAdminTrackerData(Date trackerDate);
    
    List<AdminTrackerRow> getAdminTrackerRows(Date trackerDate);
    
}
