
package com.prodata.Payoutprocess.model;

public class ActivityTrackerLogin {

    private String actualEmployeeId;
    private String username;
    private String employeeName;
    private String role;
    private String processName;
    private String status;

    public String getActualEmployeeId() {
        return actualEmployeeId;
    }

    public void setActualEmployeeId(String actualEmployeeId) {
        this.actualEmployeeId = actualEmployeeId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    private Integer processId;

    public Integer getProcessId() {
        return processId;
    }

    public void setProcessId(Integer processId) {
        this.processId = processId;
    }
    
}

