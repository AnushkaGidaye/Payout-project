package com.prodata.Payoutprocess.model;

public class ExportReferToIpru {
	
	String date,contractno,applicationNo,prn,processName,payoutValue,owner,bankProof,rsOneName,kycName,reason;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getContractno() {
		return contractno;
	}

	public void setContractno(String contractno) {
		this.contractno = contractno;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public String getPayoutValue() {
		return payoutValue;
	}

	public void setPayoutValue(String payoutValue) {
		this.payoutValue = payoutValue;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getBankProof() {
		return bankProof;
	}

	public void setBankProof(String bankProof) {
		this.bankProof = bankProof;
	}

	public String getRsOneName() {
		return rsOneName;
	}

	public void setRsOneName(String rsOneName) {
		this.rsOneName = rsOneName;
	}

	public String getKycName() {
		return kycName;
	}

	public void setKycName(String kycName) {
		this.kycName = kycName;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	@Override
	public String toString() {
		return "ExportReferToIpru [date=" + date + ", contractno=" + contractno + ", applicationNo=" + applicationNo
				+ ", prn=" + prn + ", processName=" + processName + ", payoutValue=" + payoutValue + ", owner=" + owner
				+ ", bankProof=" + bankProof + ", rsOneName=" + rsOneName + ", kycName=" + kycName + ", reason="
				+ reason + "]";
	}

	/**
	 * @param date
	 * @param contractno
	 * @param applicationNo
	 * @param prn
	 * @param processName
	 * @param payoutValue
	 * @param owner
	 * @param bankProof
	 * @param rsOneName
	 * @param kycName
	 * @param reason
	 */
	public ExportReferToIpru(String date, String contractno, String applicationNo, String prn, String processName,
			String payoutValue, String owner, String bankProof, String rsOneName, String kycName, String reason) {
	 	this.date = date;
		this.contractno = contractno;
		this.applicationNo = applicationNo;
		this.prn = prn;
		this.processName = processName;
		this.payoutValue = payoutValue;
		this.owner = owner;
		this.bankProof = bankProof;
		this.rsOneName = rsOneName;
		this.kycName = kycName;
		this.reason = reason;
	}
 	
	

}
