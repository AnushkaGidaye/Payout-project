package com.prodata.Payoutprocess.model;

public class Export_re1uplcordy {

	String policyno, beneficiaryname, beneaccno, ifsccode, addrefno, paymentreason;

	public Export_re1uplcordy() {
		
	}

	public Export_re1uplcordy(String policyno, String beneficiaryname, String beneaccno, String ifsccode,
			String addrefno, String paymentreason) {
		super();
		this.policyno = policyno;
		this.beneficiaryname = beneficiaryname;
		this.beneaccno = beneaccno;
		this.ifsccode = ifsccode;
		this.addrefno = addrefno;
		this.paymentreason = paymentreason;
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

	public String getBeneaccno() {
		return beneaccno;
	}

	public void setBeneaccno(String beneaccno) {
		this.beneaccno = beneaccno;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getAddrefno() {
		return addrefno;
	}

	public void setAddrefno(String addrefno) {
		this.addrefno = addrefno;
	}

	public String getPaymentreason() {
		return paymentreason;
	}

	public void setPaymentreason(String paymentreason) {
		this.paymentreason = paymentreason;
	}

	@Override
	public String toString() {
		return "Export_re1uplcordy [policyno=" + policyno + ", beneficiaryname=" + beneficiaryname + ", beneaccno="
				+ beneaccno + ", ifsccode=" + ifsccode + ", addrefno=" + addrefno + ", paymentreason=" + paymentreason
				+ "]";
	}

}
