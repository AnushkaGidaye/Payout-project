package com.prodata.Payoutprocess.model;

public class ReOneCount {

	String empId, sucess, reject, total, grantTotal;

	public ReOneCount() {
		
	}

	public ReOneCount(String empId, String sucess, String reject, String total, String grantTotal) {
		super();
		this.empId = empId;
		this.sucess = sucess;
		this.reject = reject;
		this.total = total;
		this.grantTotal = grantTotal;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getSucess() {
		return sucess;
	}

	public void setSucess(String sucess) {
		this.sucess = sucess;
	}

	public String getReject() {
		return reject;
	}

	public void setReject(String reject) {
		this.reject = reject;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getGrantTotal() {
		return grantTotal;
	}

	public void setGrantTotal(String grantTotal) {
		this.grantTotal = grantTotal;
	}

	@Override
	public String toString() {
		return "ReOneCount [empId=" + empId + ", sucess=" + sucess + ", reject=" + reject + ", total=" + total
				+ ", grantTotal=" + grantTotal + "]";
	}

}
