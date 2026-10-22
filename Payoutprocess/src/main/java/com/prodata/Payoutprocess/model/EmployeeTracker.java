package com.prodata.Payoutprocess.model;

import java.util.Date;

public class EmployeeTracker {

    private int id;
    private int employeeId;
    private int trackerId;
    private String srNo;
    private Date trackerDate;
    private String employeeValue;
    private String employeeIndProd;

    public EmployeeTracker() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getTrackerId() {
        return trackerId;
    }

    public void setTrackerId(int trackerId) {
        this.trackerId = trackerId;
    }

    public String getSrNo() {
        return srNo;
    }

    public void setSrNo(String srNo) {
        this.srNo = srNo;
    }

    public Date getTrackerDate() {
        return trackerDate;
    }

    public void setTrackerDate(Date trackerDate) {
        this.trackerDate = trackerDate;
    }

    public String getEmployeeValue() {
        return employeeValue;
    }

    public void setEmployeeValue(String employeeValue) {
        this.employeeValue = employeeValue;
    }

    public String getEmployeeIndProd() {
        return employeeIndProd;
    }

    public void setEmployeeIndProd(String employeeIndProd) {
        this.employeeIndProd = employeeIndProd;
    }
}
