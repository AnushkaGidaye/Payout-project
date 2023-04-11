package com.prodata.Payoutprocess.model;

public class AnnuityFile {

	String policyNo, repNum, applicationNo, regPayFre, nextPayDate, deuDate, callDesc, recvDate, mandateRefNo,
			paymentMode, effectiveDate, nmCode, accNumber, madateStatus, ifscCode, mergeIfsc, deathDate, clientNumber,
			custFullName, oneRsName, remarksOners, remarks;

	public AnnuityFile() {

	}

	public AnnuityFile(String policyNo, String repNum, String applicationNo, String regPayFre, String nextPayDate,
			String deuDate, String callDesc, String recvDate, String mandateRefNo, String paymentMode,
			String effectiveDate, String nmCode, String accNumber, String madateStatus, String ifscCode,
			String mergeIfsc, String deathDate, String clientNumber, String custFullName, String oneRsName,
			String remarksOners, String remarks) {
		super();
		this.policyNo = policyNo;
		this.repNum = repNum;
		this.applicationNo = applicationNo;
		this.regPayFre = regPayFre;
		this.nextPayDate = nextPayDate;
		this.deuDate = deuDate;
		this.callDesc = callDesc;
		this.recvDate = recvDate;
		this.mandateRefNo = mandateRefNo;
		this.paymentMode = paymentMode;
		this.effectiveDate = effectiveDate;
		this.nmCode = nmCode;
		this.accNumber = accNumber;
		this.madateStatus = madateStatus;
		this.ifscCode = ifscCode;
		this.mergeIfsc = mergeIfsc;
		this.deathDate = deathDate;
		this.clientNumber = clientNumber;
		this.custFullName = custFullName;
		this.oneRsName = oneRsName;
		this.remarksOners = remarksOners;
		this.remarks = remarks;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getRepNum() {
		return repNum;
	}

	public void setRepNum(String repNum) {
		this.repNum = repNum;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getRegPayFre() {
		return regPayFre;
	}

	public void setRegPayFre(String regPayFre) {
		this.regPayFre = regPayFre;
	}

	public String getNextPayDate() {
		return nextPayDate;
	}

	public void setNextPayDate(String nextPayDate) {
		this.nextPayDate = nextPayDate;
	}

	public String getDeuDate() {
		return deuDate;
	}

	public void setDeuDate(String deuDate) {
		this.deuDate = deuDate;
	}

	public String getCallDesc() {
		return callDesc;
	}

	public void setCallDesc(String callDesc) {
		this.callDesc = callDesc;
	}

	public String getRecvDate() {
		return recvDate;
	}

	public void setRecvDate(String recvDate) {
		this.recvDate = recvDate;
	}

	public String getMandateRefNo() {
		return mandateRefNo;
	}

	public void setMandateRefNo(String mandateRefNo) {
		this.mandateRefNo = mandateRefNo;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getNmCode() {
		return nmCode;
	}

	public void setNmCode(String nmCode) {
		this.nmCode = nmCode;
	}

	public String getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}

	public String getMadateStatus() {
		return madateStatus;
	}

	public void setMadateStatus(String madateStatus) {
		this.madateStatus = madateStatus;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getMergeIfsc() {
		return mergeIfsc;
	}

	public void setMergeIfsc(String mergeIfsc) {
		this.mergeIfsc = mergeIfsc;
	}

	public String getDeathDate() {
		return deathDate;
	}

	public void setDeathDate(String deathDate) {
		this.deathDate = deathDate;
	}

	public String getClientNumber() {
		return clientNumber;
	}

	public void setClientNumber(String clientNumber) {
		this.clientNumber = clientNumber;
	}

	public String getCustFullName() {
		return custFullName;
	}

	public void setCustFullName(String custFullName) {
		this.custFullName = custFullName;
	}

	public String getOneRsName() {
		return oneRsName;
	}

	public void setOneRsName(String oneRsName) {
		this.oneRsName = oneRsName;
	}

	public String getRemarksOners() {
		return remarksOners;
	}

	public void setRemarksOners(String remarksOners) {
		this.remarksOners = remarksOners;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "AnnuityFile [policyNo=" + policyNo + ", repNum=" + repNum + ", applicationNo=" + applicationNo
				+ ", regPayFre=" + regPayFre + ", nextPayDate=" + nextPayDate + ", deuDate=" + deuDate + ", callDesc="
				+ callDesc + ", recvDate=" + recvDate + ", mandateRefNo=" + mandateRefNo + ", paymentMode="
				+ paymentMode + ", effectiveDate=" + effectiveDate + ", nmCode=" + nmCode + ", accNumber=" + accNumber
				+ ", madateStatus=" + madateStatus + ", ifscCode=" + ifscCode + ", mergeIfsc=" + mergeIfsc
				+ ", deathDate=" + deathDate + ", clientNumber=" + clientNumber + ", custFullName=" + custFullName
				+ ", oneRsName=" + oneRsName + ", remarksOners=" + remarksOners + ", remarks=" + remarks + "]";
	}

}
