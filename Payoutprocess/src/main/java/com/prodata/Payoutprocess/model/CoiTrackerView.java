package com.prodata.Payoutprocess.model;

public class CoiTrackerView {

    private int trackerId;
    private String srNo;
    private String activities;
    private String productivity;
    private String aveVol;
    private String processingTimeMins;
    private String actualTime;
    private String automation;

    private String employeeValue;
    private String employeeIndProd;

    public CoiTrackerView() {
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

    public String getActivities() {
        return activities;
    }

    public void setActivities(String activities) {
        this.activities = activities;
    }

    public String getProductivity() {
        return productivity;
    }

    public void setProductivity(String productivity) {
        this.productivity = productivity;
    }

    public String getAveVol() {
        return aveVol;
    }

    public void setAveVol(String aveVol) {
        this.aveVol = aveVol;
    }

    public String getProcessingTimeMins() {
        return processingTimeMins;
    }

    public void setProcessingTimeMins(String processingTimeMins) {
        this.processingTimeMins = processingTimeMins;
    }

    public String getActualTime() {
        return actualTime;
    }

    public void setActualTime(String actualTime) {
        this.actualTime = actualTime;
    }

    public String getAutomation() {
        return automation;
    }

    public void setAutomation(String automation) {
        this.automation = automation;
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
