package com.prodata.Payoutprocess.model;

public class Export_BulkCallCreation {

	String policyno, appnumber, custtype, custid, agentid, tracker, category, mastercalltype, calltype, subtype, city,
			location, clienttype, calldesc, callsource, callsourceref, fisrtname, lastename;

	public Export_BulkCallCreation() {

	}

	public Export_BulkCallCreation(String policyno, String appnumber, String custtype, String custid, String agentid,
			String tracker, String category, String mastercalltype, String calltype, String subtype, String city,
			String location, String clienttype, String calldesc, String callsource, String callsourceref,
			String fisrtname, String lastename) {
		super();
		this.policyno = policyno;
		this.appnumber = appnumber;
		this.custtype = custtype;
		this.custid = custid;
		this.agentid = agentid;
		this.tracker = tracker;
		this.category = category;
		this.mastercalltype = mastercalltype;
		this.calltype = calltype;
		this.subtype = subtype;
		this.city = city;
		this.location = location;
		this.clienttype = clienttype;
		this.calldesc = calldesc;
		this.callsource = callsource;
		this.callsourceref = callsourceref;
		this.fisrtname = fisrtname;
		this.lastename = lastename;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getAppnumber() {
		return appnumber;
	}

	public void setAppnumber(String appnumber) {
		this.appnumber = appnumber;
	}

	public String getCusttype() {
		return custtype;
	}

	public void setCusttype(String custtype) {
		this.custtype = custtype;
	}

	public String getCustid() {
		return custid;
	}

	public void setCustid(String custid) {
		this.custid = custid;
	}

	public String getAgentid() {
		return agentid;
	}

	public void setAgentid(String agentid) {
		this.agentid = agentid;
	}

	public String getTracker() {
		return tracker;
	}

	public void setTracker(String tracker) {
		this.tracker = tracker;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getMastercalltype() {
		return mastercalltype;
	}

	public void setMastercalltype(String mastercalltype) {
		this.mastercalltype = mastercalltype;
	}

	public String getCalltype() {
		return calltype;
	}

	public void setCalltype(String calltype) {
		this.calltype = calltype;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getClienttype() {
		return clienttype;
	}

	public void setClienttype(String clienttype) {
		this.clienttype = clienttype;
	}

	public String getCalldesc() {
		return calldesc;
	}

	public void setCalldesc(String calldesc) {
		this.calldesc = calldesc;
	}

	public String getCallsource() {
		return callsource;
	}

	public void setCallsource(String callsource) {
		this.callsource = callsource;
	}

	public String getCallsourceref() {
		return callsourceref;
	}

	public void setCallsourceref(String callsourceref) {
		this.callsourceref = callsourceref;
	}

	public String getFisrtname() {
		return fisrtname;
	}

	public void setFisrtname(String fisrtname) {
		this.fisrtname = fisrtname;
	}

	public String getLastename() {
		return lastename;
	}

	public void setLastename(String lastename) {
		this.lastename = lastename;
	}

	@Override
	public String toString() {
		return "Export_bulkcallcreation [policyno=" + policyno + ", appnumber=" + appnumber + ", custtype=" + custtype
				+ ", custid=" + custid + ", agentid=" + agentid + ", tracker=" + tracker + ", category=" + category
				+ ", mastercalltype=" + mastercalltype + ", calltype=" + calltype + ", subtype=" + subtype + ", city="
				+ city + ", location=" + location + ", clienttype=" + clienttype + ", calldesc=" + calldesc
				+ ", callsource=" + callsource + ", callsourceref=" + callsourceref + ", fisrtname=" + fisrtname
				+ ", lastename=" + lastename + "]";
	}

}
