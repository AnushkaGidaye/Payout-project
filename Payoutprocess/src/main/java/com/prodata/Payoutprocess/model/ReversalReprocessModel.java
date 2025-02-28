package com.prodata.Payoutprocess.model;

public class ReversalReprocessModel {
	String spoolDate, customerName,	prnNO,mode,policyNo,amount,clientID,paymentType,productCode,decisionReason,
	reprocessRequestDate,authDate,vendor,dESCR,	ownership,finalRemark,tillDate,ageing,agingTat,newPRN,prnAuthDate,reprocessPendingReason,
	finalReprocessStatus;

	
	
	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getSpoolDate() {
		return spoolDate;
	}

	public void setSpoolDate(String spoolDate) {
		this.spoolDate = spoolDate;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPrnNO() {
		return prnNO;
	}

	public void setPrnNO(String prnNO) {
		this.prnNO = prnNO;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getClientID() {
		return clientID;
	}

	public void setClientID(String clientID) {
		this.clientID = clientID;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getDecisionReason() {
		return decisionReason;
	}

	public void setDecisionReason(String decisionReason) {
		this.decisionReason = decisionReason;
	}

	public String getReprocessRequestDate() {
		return reprocessRequestDate;
	}

	public void setReprocessRequestDate(String reprocessRequestDate) {
		this.reprocessRequestDate = reprocessRequestDate;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getdESCR() {
		return dESCR;
	}

	public void setdESCR(String dESCR) {
		this.dESCR = dESCR;
	}

	public String getOwnership() {
		return ownership;
	}

	public void setOwnership(String ownership) {
		this.ownership = ownership;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
	}

	public String getTillDate() {
		return tillDate;
	}

	public void setTillDate(String tillDate) {
		this.tillDate = tillDate;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getAgingTat() {
		return agingTat;
	}

	public void setAgingTat(String agingTat) {
		this.agingTat = agingTat;
	}

	public String getNewPRN() {
		return newPRN;
	}

	public void setNewPRN(String newPRN) {
		this.newPRN = newPRN;
	}

	public String getPrnAuthDate() {
		return prnAuthDate;
	}

	public void setPrnAuthDate(String prnAuthDate) {
		this.prnAuthDate = prnAuthDate;
	}

	public String getReprocessPendingReason() {
		return reprocessPendingReason;
	}

	public void setReprocessPendingReason(String reprocessPendingReason) {
		this.reprocessPendingReason = reprocessPendingReason;
	}

	public String getFinalReprocessStatus() {
		return finalReprocessStatus;
	}

	public void setFinalReprocessStatus(String finalReprocessStatus) {
		this.finalReprocessStatus = finalReprocessStatus;
	}


	@Override
	public String toString() {
		return "ReversalReprocessModel [spoolDate=" + spoolDate + ", customerName=" + customerName + ", prnNO=" + prnNO
				+ ", mode=" + mode + ", policyNo=" + policyNo + ", amount=" + amount + ", clientID=" + clientID
				+ ", paymentType=" + paymentType + ", productCode=" + productCode + ", decisionReason=" + decisionReason
				+ ", reprocessRequestDate=" + reprocessRequestDate + ", authDate=" + authDate + ", vendor=" + vendor
				+ ", dESCR=" + dESCR + ", ownership=" + ownership + ", finalRemark=" + finalRemark + ", tillDate="
				+ tillDate + ", ageing=" + ageing + ", agingTat=" + agingTat + ", newPRN=" + newPRN + ", prnAuthDate="
				+ prnAuthDate + ", reprocessPendingReason=" + reprocessPendingReason + ", finalReprocessStatus="
				+ finalReprocessStatus + "]";
	}

	

	public ReversalReprocessModel(String spoolDate, String customerName, String prnNO, String mode, String policyNo,
			String amount, String clientID, String paymentType, String productCode, String decisionReason,
			String reprocessRequestDate, String authDate, String vendor, String dESCR, String ownership,
			String finalRemark, String tillDate, String ageing, String agingTat, String newPRN, String prnAuthDate,
			String reprocessPendingReason, String finalReprocessStatus) {
		super();
		this.spoolDate = spoolDate;
		this.customerName = customerName;
		this.prnNO = prnNO;
		this.mode = mode;
		this.policyNo = policyNo;
		this.amount = amount;
		this.clientID = clientID;
		this.paymentType = paymentType;
		this.productCode = productCode;
		this.decisionReason = decisionReason;
		this.reprocessRequestDate = reprocessRequestDate;
		this.authDate = authDate;
		this.vendor = vendor;
		this.dESCR = dESCR;
		this.ownership = ownership;
		this.finalRemark = finalRemark;
		this.tillDate = tillDate;
		this.ageing = ageing;
		this.agingTat = agingTat;
		this.newPRN = newPRN;
		this.prnAuthDate = prnAuthDate;
		this.reprocessPendingReason = reprocessPendingReason;
		this.finalReprocessStatus = finalReprocessStatus;
	}

	public ReversalReprocessModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
}
