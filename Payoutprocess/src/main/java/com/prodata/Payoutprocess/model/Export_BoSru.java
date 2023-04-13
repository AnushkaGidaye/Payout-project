package com.prodata.Payoutprocess.model;

public class Export_BoSru {

	String callid, policyno;

	public Export_BoSru() {

	}

	public Export_BoSru(String callid, String policyno) {
		super();
		this.callid = callid;
		this.policyno = policyno;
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

	@Override
	public String toString() {
		return "Export_BoSru [callid=" + callid + ", policyno=" + policyno + "]";
	}

}
