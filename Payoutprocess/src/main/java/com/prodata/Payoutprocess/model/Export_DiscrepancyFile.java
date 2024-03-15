package com.prodata.Payoutprocess.model;

public class Export_DiscrepancyFile {
	
	String contractNo, applicationNo, paymentMode, bankAccNo, ifscCode, nmCode, bankName, branchName, custFullName,
	clientNumber, remarks, finalRemarks, discrepancyReason, processByName, processByDate, deuDate, bankproof,
	setdiscrepancy, bankStatus, bankremark, re1custName,maturitydate;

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

	public String getNmCode() {
		return nmCode;
	}

	public void setNmCode(String nmCode) {
		this.nmCode = nmCode;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getDiscrepancyReason() {
		return discrepancyReason;
	}

	public void setDiscrepancyReason(String discrepancyReason) {
		this.discrepancyReason = discrepancyReason;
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

	public String getDeuDate() {
		return deuDate;
	}

	public void setDeuDate(String deuDate) {
		this.deuDate = deuDate;
	}

	public String getBankproof() {
		return bankproof;
	}

	public void setBankproof(String bankproof) {
		this.bankproof = bankproof;
	}

	public String getSetdiscrepancy() {
		return setdiscrepancy;
	}

	public void setSetdiscrepancy(String setdiscrepancy) {
		this.setdiscrepancy = setdiscrepancy;
	}

	public String getBankStatus() {
		return bankStatus;
	}

	public void setBankStatus(String bankStatus) {
		this.bankStatus = bankStatus;
	}

	public String getBankremark() {
		return bankremark;
	}

	public void setBankremark(String bankremark) {
		this.bankremark = bankremark;
	}

	public String getRe1custName() {
		return re1custName;
	}

	public void setRe1custName(String re1custName) {
		this.re1custName = re1custName;
	}

	public String getMaturitydate() {
		return maturitydate;
	}

	public void setMaturitydate(String maturitydate) {
		this.maturitydate = maturitydate;
	}

	
	public Export_DiscrepancyFile(String contractNo, String applicationNo, String paymentMode, String bankAccNo,
			String ifscCode, String nmCode, String bankName, String branchName, String custFullName,
			String clientNumber, String discrepancyReason, String finalRemarks, String processByName,
			String processByDate, String deuDate, String remarks, String bankproof ) {
 
		this.contractNo = contractNo;
		this.applicationNo = applicationNo;
		this.paymentMode = paymentMode;
		this.bankAccNo = bankAccNo;
		this.ifscCode = ifscCode;
		this.nmCode = nmCode;
		this.bankName = bankName;
		this.branchName = branchName;
		this.custFullName = custFullName;
		this.clientNumber = clientNumber;
		this.discrepancyReason = discrepancyReason;
		this.finalRemarks = finalRemarks;
 		this.processByName = processByName;
		this.processByDate = processByDate;
		this.deuDate = deuDate;
	 	this.remarks = remarks;
		this.bankproof = bankproof;
		

	}

	
}
