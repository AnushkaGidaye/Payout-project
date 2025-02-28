package com.prodata.Payoutprocess.model;

public class UserModel {

	String empid, password, activestatus, username, role, date;

	public String getEmpid() {
		return empid;
	
	}
	public void setEmpid(String empid) {
		this.empid = empid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getActivestatus() {
		return activestatus;
	}

	public void setActivestatus(String activestatus) {
		this.activestatus = activestatus;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}
	
	

	public UserModel(String empid, String password, String activestatus, String username, String role, String date) {
		super();
		this.empid = empid;
		this.password = password;
		this.activestatus = activestatus;
		this.username = username;
		this.role = role;
		this.date = date;
	}
	public UserModel() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "User [empid=" + empid + ", password=" + password + ", activestatus=" + activestatus + ", username="
				+ username + ", role=" + role + ", date=" + date + "]";
	}

	
	
	

}
