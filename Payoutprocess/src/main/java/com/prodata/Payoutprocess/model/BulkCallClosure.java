package com.prodata.Payoutprocess.model;

public class BulkCallClosure {
	
	String callid, closedesc, closuretype,defectreason;

	public BulkCallClosure(String callid, String closedesc, String closuretype, String defectreason) {
		super();
		this.callid = callid;
		this.closedesc = closedesc;
		this.closuretype = closuretype;
		this.defectreason = defectreason;
	}

	public BulkCallClosure() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getClosedesc() {
		return closedesc;
	}

	public void setClosedesc(String closedesc) {
		this.closedesc = closedesc;
	}

	public String getClosuretype() {
		return closuretype;
	}

	public void setClosuretype(String closuretype) {
		this.closuretype = closuretype;
	}

	public String getDefectreason() {
		return defectreason;
	}

	public void setDefectreason(String defectreason) {
		this.defectreason = defectreason;
	}

	@Override
	public String toString() {
		return "BulkCallClosure [callid=" + callid + ", closedesc=" + closedesc + ", closuretype=" + closuretype
				+ ", defectreason=" + defectreason + "]";
	}

	

	
	}
