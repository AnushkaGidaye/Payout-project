package com.prodata.Payoutprocess.Service.impl;

import java.sql.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.EmployeeTrackerService;
import com.prodata.Payoutprocess.model.CoiTrackerView;
import com.prodata.Payoutprocess.model.EmployeeTracker;
import com.prodata.Payoutprocess.repo.EmployeeTrackerRepo;
import com.prodata.Payoutprocess.model.AdminTrackerRow;

@Service
public class EmployeeTrackerServiceImpl
        implements EmployeeTrackerService {

    @Autowired
    private EmployeeTrackerRepo employeeTrackerRepo;


    @Override
    public List<EmployeeTracker> getTrackerData(
            int employeeId,
            Date trackerDate) {

        return employeeTrackerRepo.getTrackerData(
                employeeId,
                trackerDate);
    }


    @Override
    public List<CoiTrackerView> getTrackerViewData(
            int employeeId,
            Date trackerDate) {

        return employeeTrackerRepo.getTrackerViewData(
                employeeId,
                trackerDate);
    }


    @Override
    public void updateEmployeeData(
            int employeeId,
            int trackerId,
            String employeeValue,
            String employeeIndProd,
            Date trackerDate) {

        employeeTrackerRepo.updateEmployeeData(
                employeeId,
                trackerId,
                employeeValue,
                employeeIndProd,
                trackerDate);
    }


    @Override
    public boolean hasSubmitted(
            int employeeId,
            Date submissionDate) {

        return employeeTrackerRepo.hasSubmitted(
                employeeId,
                submissionDate);
    }


    @Override
    public void saveSubmission(
            int employeeId,
            Date submissionDate) {

        employeeTrackerRepo.saveSubmission(
                employeeId,
                submissionDate);
    }
    
    @Override
    public void ensureDailyTrackerRows(
            int employeeId,
            Date trackerDate) {

        employeeTrackerRepo.ensureDailyTrackerRows(
                employeeId,
                trackerDate);
    }
    
    @Override
    public List<java.util.Map<String, Object>> getAdminTrackerData(Date trackerDate) {

        return employeeTrackerRepo.getAdminTrackerData(trackerDate);
    }
    
    
    @Override
    public List<AdminTrackerRow> getAdminTrackerRows(Date trackerDate) {

        return employeeTrackerRepo.getAdminTrackerRows(
                trackerDate);
    }
    
    
}