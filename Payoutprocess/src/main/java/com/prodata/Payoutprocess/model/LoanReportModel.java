package com.prodata.Payoutprocess.model;

public class LoanReportModel {
	
	String username,allocateTask,pendingTask,completedTask;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getAllocateTask() {
		return allocateTask;
	}

	public void setAllocateTask(String allocateTask) {
		this.allocateTask = allocateTask;
	}

	public String getPendingTask() {
		return pendingTask;
	}

	public void setPendingTask(String pendingTask) {
		this.pendingTask = pendingTask;
	}

	public String getCompletedTask() {
		return completedTask;
	}

	public void setCompletedTask(String completedTask) {
		this.completedTask = completedTask;
	}

	@Override
	public String toString() {
		return "LoanReportModel [username=" + username + ", allocateTask=" + allocateTask + ", pendingTask="
				+ pendingTask + ", completedTask=" + completedTask + "]";
	}
	
	

}
