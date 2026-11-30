package com.prodata.Payoutprocess.model;

import java.util.List;

public class ActivityTrackerSRUUserRequest {

    private List<Entry> entries;

    public List<Entry> getEntries() {
        return entries;
    }

    public void setEntries(List<Entry> entries) {
        this.entries = entries;
    }

    public static class Entry {

        private Long activityId;
        private String employeeValue;
        private String activityTime;
        private String remarks;

        public Long getActivityId() {
            return activityId;
        }

        public void setActivityId(Long activityId) {
            this.activityId = activityId;
        }

        public String getEmployeeValue() {
            return employeeValue;
        }

        public void setEmployeeValue(String employeeValue) {
            this.employeeValue = employeeValue;
        }

        public String getActivityTime() {
            return activityTime;
        }

        public void setActivityTime(String activityTime) {
            this.activityTime = activityTime;
        }

        public String getRemarks() {
            return remarks;
        }

        public void setRemarks(String remarks) {
            this.remarks = remarks;
        }
    }
}