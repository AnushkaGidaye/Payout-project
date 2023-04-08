package com.prodata.Payoutprocess.model;

public class ExportMandateVerification {

	String policyno, prn, proessname, payoutvalue, nameofownerasperlifeasia, nameasperbankrespone, fullnameaskyc,
			approvedbyvendorid, approvedbyvendorname, approvedbyipruempid, approvedbyempname, dateofempapproval;

	public ExportMandateVerification() {
		
	}

	public ExportMandateVerification(String policyno, String prn, String proessname, String payoutvalue,
			String nameofownerasperlifeasia, String nameasperbankrespone, String fullnameaskyc,
			String approvedbyvendorid, String approvedbyvendorname, String approvedbyipruempid,
			String approvedbyempname, String dateofempapproval) {
		super();
		this.policyno = policyno;
		this.prn = prn;
		this.proessname = proessname;
		this.payoutvalue = payoutvalue;
		this.nameofownerasperlifeasia = nameofownerasperlifeasia;
		this.nameasperbankrespone = nameasperbankrespone;
		this.fullnameaskyc = fullnameaskyc;
		this.approvedbyvendorid = approvedbyvendorid;
		this.approvedbyvendorname = approvedbyvendorname;
		this.approvedbyipruempid = approvedbyipruempid;
		this.approvedbyempname = approvedbyempname;
		this.dateofempapproval = dateofempapproval;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getProessname() {
		return proessname;
	}

	public void setProessname(String proessname) {
		this.proessname = proessname;
	}

	public String getPayoutvalue() {
		return payoutvalue;
	}

	public void setPayoutvalue(String payoutvalue) {
		this.payoutvalue = payoutvalue;
	}

	public String getNameofownerasperlifeasia() {
		return nameofownerasperlifeasia;
	}

	public void setNameofownerasperlifeasia(String nameofownerasperlifeasia) {
		this.nameofownerasperlifeasia = nameofownerasperlifeasia;
	}

	public String getNameasperbankrespone() {
		return nameasperbankrespone;
	}

	public void setNameasperbankrespone(String nameasperbankrespone) {
		this.nameasperbankrespone = nameasperbankrespone;
	}

	public String getFullnameaskyc() {
		return fullnameaskyc;
	}

	public void setFullnameaskyc(String fullnameaskyc) {
		this.fullnameaskyc = fullnameaskyc;
	}

	public String getApprovedbyvendorid() {
		return approvedbyvendorid;
	}

	public void setApprovedbyvendorid(String approvedbyvendorid) {
		this.approvedbyvendorid = approvedbyvendorid;
	}

	public String getApprovedbyvendorname() {
		return approvedbyvendorname;
	}

	public void setApprovedbyvendorname(String approvedbyvendorname) {
		this.approvedbyvendorname = approvedbyvendorname;
	}

	public String getApprovedbyipruempid() {
		return approvedbyipruempid;
	}

	public void setApprovedbyipruempid(String approvedbyipruempid) {
		this.approvedbyipruempid = approvedbyipruempid;
	}

	public String getApprovedbyempname() {
		return approvedbyempname;
	}

	public void setApprovedbyempname(String approvedbyempname) {
		this.approvedbyempname = approvedbyempname;
	}

	public String getDateofempapproval() {
		return dateofempapproval;
	}

	public void setDateofempapproval(String dateofempapproval) {
		this.dateofempapproval = dateofempapproval;
	}

	@Override
	public String toString() {
		return "Export_mandateverification [policyno=" + policyno + ", prn=" + prn + ", proessname=" + proessname
				+ ", payoutvalue=" + payoutvalue + ", nameofownerasperlifeasia=" + nameofownerasperlifeasia
				+ ", nameasperbankrespone=" + nameasperbankrespone + ", fullnameaskyc=" + fullnameaskyc
				+ ", approvedbyvendorid=" + approvedbyvendorid + ", approvedbyvendorname=" + approvedbyvendorname
				+ ", approvedbyipruempid=" + approvedbyipruempid + ", approvedbyempname=" + approvedbyempname
				+ ", dateofempapproval=" + dateofempapproval + "]";
	}

}
