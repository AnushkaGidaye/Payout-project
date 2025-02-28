package com.prodata.Payoutprocess.model;

public class Export_MandateAttachFile {

	String contractNo,paymentMode,factoryHouse,branchCode,nmcode,ifscCode,t04AccNo,accountType,custFullName,amount,type,dispatchedBy,branchName,instruction,gmid,sasCode,sasType,clientNumber,oldPrn;

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getFactoryHouse() {
		return factoryHouse;
	}

	public void setFactoryHouse(String factoryHouse) {
		this.factoryHouse = factoryHouse;
	}

	public String getNmcode() {
		return nmcode;
	}

	public void setNmcode(String nmcode) {
		this.nmcode = nmcode;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getT04AccNo() {
		return t04AccNo;
	}

	public void setT04AccNo(String t04AccNo) {
		this.t04AccNo = t04AccNo;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getCustFullName() {
		return custFullName;
	}

	public void setCustFullName(String custFullName) {
		this.custFullName = custFullName;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDispatchedBy() {
		return dispatchedBy;
	}

	public void setDispatchedBy(String dispatchedBy) {
		this.dispatchedBy = dispatchedBy;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}

	public String getGmid() {
		return gmid;
	}

	public void setGmid(String gmid) {
		this.gmid = gmid;
	}

	public String getSasCode() {
		return sasCode;
	}

	public void setSasCode(String sasCode) {
		this.sasCode = sasCode;
	}

	public String getSasType() {
		return sasType;
	}

	public void setSasType(String sasType) {
		this.sasType = sasType;
	}

	public String getClientNumber() {
		return clientNumber;
	}

	public void setClientNumber(String clientNumber) {
		this.clientNumber = clientNumber;
	}

	public String getOldPrn() {
		return oldPrn;
	}

	public void setOldPrn(String oldPrn) {
		this.oldPrn = oldPrn;
	}

	
	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	@Override
	public String toString() {
		return "Export_MandateAttachFile [contractNo=" + contractNo + ", paymentMode=" + paymentMode + ", factoryHouse="
				+ factoryHouse + ", branchCode=" + branchCode + ", nmcode=" + nmcode + ", ifscCode=" + ifscCode
				+ ", t04AccNo=" + t04AccNo + ", accountType=" + accountType + ", custFullName=" + custFullName
				+ ", amount=" + amount + ", type=" + type + ", dispatchedBy=" + dispatchedBy + ", branchName="
				+ branchName + ", instruction=" + instruction + ", gmid=" + gmid + ", sasCode=" + sasCode + ", sasType="
				+ sasType + ", clientNumber=" + clientNumber + ", oldPrn=" + oldPrn + "]";
	}

	 
	public Export_MandateAttachFile(String contractNo, String paymentMode, String factoryHouse, String branchCode,
		  String ifscCode, String t04AccNo, String accountType, String custFullName, String amount,
			String type, String dispatchedBy, String branchName, String instruction, String gmid, String sasCode,
			String sasType, String clientNumber, String oldPrn) {
 		this.contractNo = contractNo;
		this.paymentMode = paymentMode;
		this.factoryHouse = factoryHouse;
		this.branchCode = branchCode;
 		this.ifscCode = ifscCode;
		this.t04AccNo = t04AccNo;
		this.accountType = accountType;
		this.custFullName = custFullName;
		this.amount = amount;
		this.type = type;
		this.dispatchedBy = dispatchedBy;
		this.branchName = branchName;
		this.instruction = instruction;
		this.gmid = gmid;
		this.sasCode = sasCode;
		this.sasType = sasType;
		this.clientNumber = clientNumber;
		this.oldPrn = oldPrn;
	}

 
 
	
	
}
