package com.prodata.Payoutprocess.model;

public class Employee {

    private int id;
    private String employeeName;
    private String status;

    public Employee() {
    }

    public Employee(int id, String employeeName, String status) {
        this.id = id;
        this.employeeName = employeeName;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}