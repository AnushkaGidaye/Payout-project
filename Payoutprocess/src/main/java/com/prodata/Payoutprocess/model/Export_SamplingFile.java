package com.prodata.Payoutprocess.model;

public class Export_SamplingFile {

	String contractNo, applicationNo, paymentMode, bankAccNo, ifscCode, nmCode, bankName, branchName, custFullName,
			clientNumber, remarks, finalRemarks, discrepancyReason, processByName, processByDate, deuDate, bankproof,
			setdiscrepancy, bankStatus, bankremark, re1custName,maturitydate,type,MakerCheckerStatus,checkername,t04assignto,t04_accno,t04_oners;

	public Export_SamplingFile() {

	}
	


	// ---------------Sampling Conso report without Date--------------------------
	public Export_SamplingFile(String contractNo, String maturitydate,String applicationNo, String paymentMode, String bankAccNo,
			String ifscCode, String nmCode, String bankName, String branchName, String custFullName, String bankStatus,
			String bankremark, String re1custName, String clientNumber, String remarks, String finalRemarks,
			String processByName, String processByDate, String discrepancyReason) {
		super();
		this.contractNo = contractNo;
		this.maturitydate = maturitydate;
		this.applicationNo = applicationNo;
		this.paymentMode = paymentMode;
		this.bankAccNo = bankAccNo;
		this.ifscCode = ifscCode;
		this.nmCode = nmCode;
		this.bankName = bankName;
		this.branchName = branchName;
		this.custFullName = custFullName;
		this.bankStatus = bankStatus;
		this.bankremark = bankremark;
		this.re1custName = re1custName;
		this.clientNumber = clientNumber;
		this.remarks = remarks;
		this.finalRemarks = finalRemarks;
		this.processByName = processByName;
		this.processByDate = processByDate;

	}
	
 

	// ---------------Sampling Conso report without Date--------------------------
		public Export_SamplingFile(String contractNo, String applicationNo, String paymentMode, String bankAccNo,
				String ifscCode, String nmCode, String bankName, String branchName, String custFullName, String bankStatus,
				String bankremark, String re1custName, String clientNumber, String remarks, String finalRemarks,
				String processByName, String processByDate,String maturitydate,String type,String bankremark1) {
			super();
			this.contractNo = contractNo;
 			this.applicationNo = applicationNo;
			this.paymentMode = paymentMode;
			this.bankAccNo = bankAccNo;
			this.ifscCode = ifscCode;
			this.nmCode = nmCode;
			this.bankName = bankName;
			this.branchName = branchName;
			this.custFullName = custFullName;
			this.bankStatus = bankStatus;
			this.bankremark = bankremark1;
			this.re1custName = re1custName;
			this.clientNumber = clientNumber;
			this.remarks = remarks;
			this.finalRemarks = finalRemarks;
			this.processByName = processByName;
			this.processByDate = processByDate;
			this.maturitydate = maturitydate;
			this.type = type;
			this.bankremark = bankremark1;
			
		}
		
	// -------------------------------End------------------------------------------

      
	public Export_SamplingFile(String contractNo, String applicationNo, String paymentMode, String bankAccNo,
			String ifscCode, String nmCode, String bankName, String branchName, String custFullName,
			String clientNumber,  String remarks, String finalRemarks,String discrepancyReason, String processByName,
			String processByDate, String deuDate,  String type  ) {
		super();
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
		this.remarks = remarks;
		this.finalRemarks = finalRemarks;
		this.discrepancyReason = discrepancyReason;
 		this.processByName = processByName;
		this.processByDate = processByDate;
		this.deuDate = deuDate;
		this.type = type;

	}

	/**
	 * @param makerCheckerStatus
	 * @param checkername
	 */
	public Export_SamplingFile(String makerCheckerStatus, String checkername) {
		super();
		MakerCheckerStatus = makerCheckerStatus;
		this.checkername = checkername;
	}



	public Export_SamplingFile(String contractNo, String applicationNo, String paymentMode, String bankAccNo,
			String ifscCode, String nmCode, String bankName, String branchName, String custFullName,
			String clientNumber, String remarks, String discrepancyReason, String setdiscrepancy, String processByName,
			String processByDate) {
		super();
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
		this.remarks = remarks;
		this.discrepancyReason = discrepancyReason;
		this.setdiscrepancy = setdiscrepancy;
		this.processByName = processByName;
		this.processByDate = processByDate;

	}

	public String getRe1custName() {
		return re1custName;
	}

	public void setRe1custName(String re1custName) {
		this.re1custName = re1custName;
	}

	public String getBankremark() {
		return bankremark;
	}

	public void setBankremark(String bankremark) {
		this.bankremark = bankremark;
	}

	public String getBankStatus() {
		return bankStatus;
	}

	public void setBankStatus(String bankStatus) {
		this.bankStatus = bankStatus;
	}

	public String getSetdiscrepancy() {
		return setdiscrepancy;
	}

	public void setSetdiscrepancy(String setdiscrepancy) {
		this.setdiscrepancy = setdiscrepancy;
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

	public String getDiscrepancyReason() {
		return discrepancyReason;
	}

	public void setDiscrepancyReason(String discrepancyReason) {
		this.discrepancyReason = discrepancyReason;
	}
	

	public String getMaturitydate() {
		return maturitydate;
	}

	public void setMaturitydate(String maturitydate) {
		this.maturitydate = maturitydate;
	}
 	public String getType() {
		return type;
	}
 	public void setType(String type) {
		this.type = type;
	}

	public String getMakerCheckerStatus() {
		return MakerCheckerStatus;
	}

	public void setMakerCheckerStatus(String makerCheckerStatus) {
		MakerCheckerStatus = makerCheckerStatus;
	}

	public String getCheckername() {
		return checkername;
	}

	public void setCheckername(String checkername) {
		this.checkername = checkername;
	}

	public String getT04assignto() {
		return t04assignto;
	}

	public void setT04assignto(String t04assignto) {
		this.t04assignto = t04assignto;
	}

	public String getT04_accno() {
		return t04_accno;
	}



	public void setT04_accno(String t04_accno) {
		this.t04_accno = t04_accno;
	}



	public String getT04_oners() {
		return t04_oners;
	}



	public void setT04_oners(String t04_oners) {
		this.t04_oners = t04_oners;
	}



	@Override
	public String toString() {
		return "Export_SamplingFile [contractNo=" + contractNo + ", applicationNo=" + applicationNo + ", paymentMode="
				+ paymentMode + ", bankAccNo=" + bankAccNo + ", ifscCode=" + ifscCode + ", nmCode=" + nmCode
				+ ", bankName=" + bankName + ", branchName=" + branchName + ", custFullName=" + custFullName
				+ ", clientNumber=" + clientNumber + ", remarks=" + remarks + ", finalRemarks=" + finalRemarks
				+ ", discrepancyReason=" + discrepancyReason + ", processByName=" + processByName + ", processByDate="
				+ processByDate + ", deuDate=" + deuDate + ", bankproof=" + bankproof + ", setdiscrepancy="
				+ setdiscrepancy + ", bankStatus=" + bankStatus + ", bankremark=" + bankremark + ", re1custName="
				+ re1custName + ", maturitydate=" + maturitydate + ", type=" + type + ", MakerCheckerStatus="
				+ MakerCheckerStatus + ", checkername=" + checkername + ", t04assignto=" + t04assignto + ", t04_accno="
				+ t04_accno + ", t04_oners=" + t04_oners + "]";
	}


 
	public Export_SamplingFile(String remarks) {
 		this.remarks = remarks;
	}


 

}
