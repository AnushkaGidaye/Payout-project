package com.prodata.Payoutprocess.model;

public class TofPaymentReversal {

	
	String callid, policyno, status,prn;

	public TofPaymentReversal(String callid, String policyno, String status, String prn) {
		super();
		this.callid = callid;
		this.policyno = policyno;
		this.status = status;
		this.prn = prn;
	}

	public TofPaymentReversal() {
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	@Override
	public String toString() {
		return "TofPaymentReversal [callid=" + callid + ", policyno=" + policyno + ", status=" + status + ", prn=" + prn
				+ "]";
	}
	
	
}
