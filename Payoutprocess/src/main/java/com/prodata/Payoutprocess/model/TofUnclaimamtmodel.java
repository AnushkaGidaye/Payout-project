package com.prodata.Payoutprocess.model;

public class TofUnclaimamtmodel {
	
	String callid,policyno,status,transactionno;

	public TofUnclaimamtmodel(String callid, String policyno, String status, String transactionno) {
		super();
		this.callid = callid;
		this.policyno = policyno;
		this.status = status;
		this.transactionno = transactionno;
	}

	public TofUnclaimamtmodel() {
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

	public String getTransactionno() {
		return transactionno;
	}

	public void setTransactionno(String transactionno) {
		this.transactionno = transactionno;
	}

	@Override
	public String toString() {
		return "TofUnclaimamt [callid=" + callid + ", policyno=" + policyno + ", status=" + status + ", transactionno="
				+ transactionno + "]";
	}
	
	
	

}
