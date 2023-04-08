package com.prodata.Payoutprocess.model;

public class ReOneStatus {

	String policyNo, userId, accNo, fromDate, callid, toDate, beneficiaryName, bankBeneName, beneficiaryAccNo,
			paymentReason, uploadedBy, uploadedOn, bankStatus, nameMatch, cordysStatus, cordysRemark, finalStatus,
			empId, count, ifscCode, remarks;

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getBankBeneName() {
		return bankBeneName;
	}

	public void setBankBeneName(String bankBeneName) {
		this.bankBeneName = bankBeneName;
	}

	public String getBeneficiaryAccNo() {
		return beneficiaryAccNo;
	}

	public void setBeneficiaryAccNo(String beneficiaryAccNo) {
		this.beneficiaryAccNo = beneficiaryAccNo;
	}

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}

	public String getUploadedBy() {
		return uploadedBy;
	}

	public void setUploadedBy(String uploadedBy) {
		this.uploadedBy = uploadedBy;
	}

	public String getUploadedOn() {
		return uploadedOn;
	}

	public void setUploadedOn(String uploadedOn) {
		this.uploadedOn = uploadedOn;
	}

	public String getBankStatus() {
		return bankStatus;
	}

	public void setBankStatus(String bankStatus) {
		this.bankStatus = bankStatus;
	}

	public String getNameMatch() {
		return nameMatch;
	}

	public void setNameMatch(String nameMatch) {
		this.nameMatch = nameMatch;
	}

	public String getCordysStatus() {
		return cordysStatus;
	}

	public void setCordysStatus(String cordysStatus) {
		this.cordysStatus = cordysStatus;
	}

	public String getCordysRemark() {
		return cordysRemark;
	}

	public void setCordysRemark(String cordysRemark) {
		this.cordysRemark = cordysRemark;
	}

	public String getFinalStatus() {
		return finalStatus;
	}

	public void setFinalStatus(String finalStatus) {
		this.finalStatus = finalStatus;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public ReOneStatus(String policyNo, String userId, String accNo, String fromDate, String callid, String toDate,
			String beneficiaryName, String bankBeneName, String beneficiaryAccNo, String paymentReason,
			String uploadedBy, String uploadedOn, String bankStatus, String nameMatch, String cordysStatus,
			String cordysRemark, String finalStatus) {
		super();
		this.policyNo = policyNo;
		this.userId = userId;
		this.accNo = accNo;
		this.fromDate = fromDate;
		this.callid = callid;
		this.toDate = toDate;
		this.beneficiaryName = beneficiaryName;
		this.bankBeneName = bankBeneName;
		this.beneficiaryAccNo = beneficiaryAccNo;
		this.paymentReason = paymentReason;
		this.uploadedBy = uploadedBy;
		this.uploadedOn = uploadedOn;
		this.bankStatus = bankStatus;
		this.nameMatch = nameMatch;
		this.cordysStatus = cordysStatus;
		this.cordysRemark = cordysRemark;
		this.finalStatus = finalStatus;
	}

	public ReOneStatus() {

	}

	@Override
	public String toString() {
		return "ReOneStatus [policyNo=" + policyNo + ", userId=" + userId + ", accNo=" + accNo + ", fromDate="
				+ fromDate + ", callid=" + callid + ", toDate=" + toDate + ", beneficiaryName=" + beneficiaryName
				+ ", bankBeneName=" + bankBeneName + ", beneficiaryAccNo=" + beneficiaryAccNo + ", paymentReason="
				+ paymentReason + ", uploadedBy=" + uploadedBy + ", uploadedOn=" + uploadedOn + ", bankStatus="
				+ bankStatus + ", nameMatch=" + nameMatch + ", cordysStatus=" + cordysStatus + ", cordysRemark="
				+ cordysRemark + ", finalStatus=" + finalStatus + ", empId=" + empId + ", count=" + count
				+ ", ifscCode=" + ifscCode + ", remarks=" + remarks + "]";
	}

}