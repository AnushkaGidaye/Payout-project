package com.prodata.Payoutprocess.model;

public class ExportHoldBifurcation {

	String callid, holddate, tilldate, ageing, contractno, source, calltype, subtype, recvdby, calldesc, ownership,
			department;

	public ExportHoldBifurcation() {
		
	}

	public ExportHoldBifurcation(String callid, String holddate, String tilldate, String ageing, String contractno,
			String source, String calltype, String subtype, String recvdby, String calldesc, String ownership,
			String department) {
		super();
		this.callid = callid;
		this.holddate = holddate;
		this.tilldate = tilldate;
		this.ageing = ageing;
		this.contractno = contractno;
		this.source = source;
		this.calltype = calltype;
		this.subtype = subtype;
		this.recvdby = recvdby;
		this.calldesc = calldesc;
		this.ownership = ownership;
		this.department = department;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getHolddate() {
		return holddate;
	}

	public void setHolddate(String holddate) {
		this.holddate = holddate;
	}

	public String getTilldate() {
		return tilldate;
	}

	public void setTilldate(String tilldate) {
		this.tilldate = tilldate;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getContractno() {
		return contractno;
	}

	public void setContractno(String contractno) {
		this.contractno = contractno;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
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

	public String getRecvdby() {
		return recvdby;
	}

	public void setRecvdby(String recvdby) {
		this.recvdby = recvdby;
	}

	public String getCalldesc() {
		return calldesc;
	}

	public void setCalldesc(String calldesc) {
		this.calldesc = calldesc;
	}

	public String getOwnership() {
		return ownership;
	}

	public void setOwnership(String ownership) {
		this.ownership = ownership;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Export_holdBifurcation [callid=" + callid + ", holddate=" + holddate + ", tilldate=" + tilldate
				+ ", ageing=" + ageing + ", contractno=" + contractno + ", source=" + source + ", calltype=" + calltype
				+ ", subtype=" + subtype + ", recvdby=" + recvdby + ", calldesc=" + calldesc + ", ownership="
				+ ownership + ", department=" + department + "]";
	}

}
