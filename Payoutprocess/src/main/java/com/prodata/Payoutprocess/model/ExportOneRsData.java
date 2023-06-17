package com.prodata.Payoutprocess.model;

public class ExportOneRsData {

	String policyNo, beneficiaryName, beneAccountNo, ifscCode, additionalRefNo, paymentReason;

	public ExportOneRsData() {

	}

	public ExportOneRsData(String policyNo, String beneficiaryName, String beneAccountNo, String ifscCode,
			String additionalRefNo, String paymentReason) {
		
		super();
		this.policyNo = policyNo;
		this.beneficiaryName = beneficiaryName;
		this.beneAccountNo = beneAccountNo;
		this.ifscCode = ifscCode;
		this.additionalRefNo = additionalRefNo;
		this.paymentReason = paymentReason;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getBeneAccountNo() {
		return beneAccountNo;
	}

	public void setBeneAccountNo(String beneAccountNo) {
		this.beneAccountNo = beneAccountNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getAdditionalRefNo() {
		return additionalRefNo;
	}

	public void setAdditionalRefNo(String additionalRefNo) {
		this.additionalRefNo = additionalRefNo;
	}

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}

	@Override
	public String toString() {
		return "ExportOneRsData [policyNo=" + policyNo + ", beneficiaryName=" + beneficiaryName + ", beneAccountNo="
				+ beneAccountNo + ", ifscCode=" + ifscCode + ", additionalRefNo=" + additionalRefNo + ", paymentReason="
				+ paymentReason + "]";
	}

}
