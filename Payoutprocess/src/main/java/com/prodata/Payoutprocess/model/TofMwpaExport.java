package com.prodata.Payoutprocess.model;

public class TofMwpaExport {
	
	String callid,policyno,sourceofbusiness;

	
	
	public TofMwpaExport(String callid, String policyno, String sourceofbusiness) {
		super();
		this.callid = callid;
		this.policyno = policyno;
		this.sourceofbusiness = sourceofbusiness;
	}
	
	

	public TofMwpaExport() {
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

	public String getSourceofbusiness() {
		return sourceofbusiness;
	}

	public void setSourceofbusiness(String sourceofbusiness) {
		this.sourceofbusiness = sourceofbusiness;
	}



	@Override
	public String toString() {
		return "TofMwpaExport [callid=" + callid + ", policyno=" + policyno + ", sourceofbusiness=" + sourceofbusiness
				+ "]";
	}
	
	

}
