package com.prodata.Payoutprocess.model;

public class ReOneRejectCaseExport {

	String policyNo, beneName, beneAccNo, ifscCode, addtionalRefNo, paymentReason, remark;

	public ReOneRejectCaseExport() {

	}

	public ReOneRejectCaseExport(String policyNo, String beneName, String beneAccNo, String ifscCode,
			String addtionalRefNo, String paymentReason, String remark) {
		super();
		this.policyNo = policyNo;
		this.beneName = beneName;
		this.beneAccNo = beneAccNo;
		this.ifscCode = ifscCode;
		this.addtionalRefNo = addtionalRefNo;
		this.paymentReason = paymentReason;
		this.remark = remark;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getBeneAccNo() {
		return beneAccNo;
	}

	public void setBeneAccNo(String beneAccNo) {
		this.beneAccNo = beneAccNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getAddtionalRefNo() {
		return addtionalRefNo;
	}

	public void setAddtionalRefNo(String addtionalRefNo) {
		this.addtionalRefNo = addtionalRefNo;
	}

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	public String toString() {
		return "ReOneRejectCaseExport [policyNo=" + policyNo + ", beneName=" + beneName + ", beneAccNo=" + beneAccNo
				+ ", ifscCode=" + ifscCode + ", addtionalRefNo=" + addtionalRefNo + ", paymentReason=" + paymentReason
				+ ", remark=" + remark + "]";
	}

}
