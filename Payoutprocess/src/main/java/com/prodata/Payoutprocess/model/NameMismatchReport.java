package com.prodata.Payoutprocess.model;

public class NameMismatchReport {

	String callid,policyno,policyname,targetno,applicationname,remark,approvalname,approverremark;

	public NameMismatchReport(String callid, String policyno, String policyname, String targetno,
			String applicationname, String remark, String approvalname, String approverremark) {
		super();
		this.callid = callid;
		this.policyno = policyno;
		this.policyname = policyname;
		this.targetno = targetno;
		this.applicationname = applicationname;
		this.remark = remark;
		this.approvalname = approvalname;
		this.approverremark = approverremark;
	}

	public NameMismatchReport() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getPolicyname() {
		return policyname;
	}

	public void setPolicyname(String policyname) {
		this.policyname = policyname;
	}

	public String getTargetno() {
		return targetno;
	}

	public void setTargetno(String targetno) {
		this.targetno = targetno;
	}

	public String getApplicationname() {
		return applicationname;
	}

	public void setApplicationname(String applicationname) {
		this.applicationname = applicationname;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getApprovalname() {
		return approvalname;
	}

	public void setApprovalname(String approvalname) {
		this.approvalname = approvalname;
	}

	public String getApproverremark() {
		return approverremark;
	}

	public void setApproverremark(String approverremark) {
		this.approverremark = approverremark;
	}

	@Override
	public String toString() {
		return "NameMismatchReport [callid=" + callid + ", policyno=" + policyno + ", policyname=" + policyname
				+ ", targetno=" + targetno + ", applicationname=" + applicationname + ", remark=" + remark
				+ ", approvalname=" + approvalname + ", approverremark=" + approverremark + "]";
	}

	
}
