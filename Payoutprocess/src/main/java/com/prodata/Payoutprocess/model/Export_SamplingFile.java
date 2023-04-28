package com.prodata.Payoutprocess.model;

public class Export_SamplingFile {

	String contractNo, applicationNo, paymentMode, bankAccNo, ifscCode, micrCode, bankName, branchName, custFullName,
			clientNumber, finalRemarks, processByName, processByDate, remarks;

	public Export_SamplingFile() {

	}

	public Export_SamplingFile(String contractNo, String applicationNo, String paymentMode, String bankAccNo,
			String ifscCode, String micrCode, String bankName, String branchName, String custFullName,
			String clientNumber, String finalRemarks, String processByName, String processByDate, String remarks) {
		super();
		this.contractNo = contractNo;
		this.applicationNo = applicationNo;
		this.paymentMode = paymentMode;
		this.bankAccNo = bankAccNo;
		this.ifscCode = ifscCode;
		this.micrCode = micrCode;
		this.bankName = bankName;
		this.branchName = branchName;
		this.custFullName = custFullName;
		this.clientNumber = clientNumber;
		this.finalRemarks = finalRemarks;
		this.processByName = processByName;
		this.processByDate = processByDate;
		this.remarks = remarks;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getBankAccNo() {
		return bankAccNo;
	}

	public void setBankAccNo(String bankAccNo) {
		this.bankAccNo = bankAccNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getMicrCode() {
		return micrCode;
	}

	public void setMicrCode(String micrCode) {
		this.micrCode = micrCode;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getCustFullName() {
		return custFullName;
	}

	public void setCustFullName(String custFullName) {
		this.custFullName = custFullName;
	}

	public String getClientNumber() {
		return clientNumber;
	}

	public void setClientNumber(String clientNumber) {
		this.clientNumber = clientNumber;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getProcessByName() {
		return processByName;
	}

	public void setProcessByName(String processByName) {
		this.processByName = processByName;
	}

	public String getProcessByDate() {
		return processByDate;
	}

	public void setProcessByDate(String processByDate) {
		this.processByDate = processByDate;
	}

	@Override
	public String toString() {
		return "Export_SamplingFile [contractNo=" + contractNo + ", applicationNo=" + applicationNo + ", paymentMode="
				+ paymentMode + ", bankAccNo=" + bankAccNo + ", ifscCode=" + ifscCode + ", micrCode=" + micrCode
				+ ", bankName=" + bankName + ", branchName=" + branchName + ", custFullName=" + custFullName
				+ ", clientNumber=" + clientNumber + ", finalRemarks=" + finalRemarks + ", processByName="
				+ processByName + ", processByDate=" + processByDate + ", remarks=" + remarks + "]";
	}

}
