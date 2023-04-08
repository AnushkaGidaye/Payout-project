package com.prodata.Payoutprocess.model;

public class Export_Re1authentication {

	String policyno, beneficiaryname, beneaccountno, ifsccode, addtionalref, processname;

	public Export_Re1authentication() {

	}

	public Export_Re1authentication(String policyno, String beneficiaryname, String beneaccountno, String ifsccode,
			String addtionalref, String processname) {
		super();
		this.policyno = policyno;
		this.beneficiaryname = beneficiaryname;
		this.beneaccountno = beneaccountno;
		this.ifsccode = ifsccode;
		this.addtionalref = addtionalref;
		this.processname = processname;
	}

	public String getProcessname() {
		return processname;
	}

	public void setProcessname(String processname) {
		this.processname = processname;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getBeneficiaryname() {
		return beneficiaryname;
	}

	public void setBeneficiaryname(String beneficiaryname) {
		this.beneficiaryname = beneficiaryname;
	}

	public String getBeneaccountno() {
		return beneaccountno;
	}

	public void setBeneaccountno(String beneaccountno) {
		this.beneaccountno = beneaccountno;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getAddtionalref() {
		return addtionalref;
	}

	public void setAddtionalref(String addtionalref) {
		this.addtionalref = addtionalref;
	}

	@Override
	public String toString() {
		return "Export_Re1authentication [policyno=" + policyno + ", beneficiaryname=" + beneficiaryname
				+ ", beneaccountno=" + beneaccountno + ", ifsccode=" + ifsccode + ", addtionalref=" + addtionalref
				+ ", processname=" + processname + "]";
	}

}
