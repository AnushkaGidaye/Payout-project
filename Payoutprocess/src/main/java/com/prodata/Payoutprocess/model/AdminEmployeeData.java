package com.prodata.Payoutprocess.model;

public class AdminEmployeeData {

    private int employeeId;
    private String employeeName;
    private String employeeValue;
    private String employeeIndProd;

    public AdminEmployeeData() {
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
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