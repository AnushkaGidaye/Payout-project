package com.prodata.Payoutprocess.model;

public class ExceptionSamplingReversalModel {
	
	String Date,customerName,PRNNO,mode,policyNo,Amount,NetAmt,TDSAMT,clientID,paymentType,decisionReason,reprocessMode,	
	instruction,reprocessRequestDate,standardReason,SOX,instruction2,vendor,DESCR,ownership,XX,productCode;

	public String getDate() {
		return Date;
	}

	public void setDate(String date) {
		Date = date;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPRNNO() {
		return PRNNO;
	}

	public void setPRNNO(String pRNNO) {
		PRNNO = pRNNO;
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
		return Amount;
	}

	public void setAmount(String amount) {
		Amount = amount;
	}

	public String getNetAmt() {
		return NetAmt;
	}

	public void setNetAmt(String netAmt) {
		NetAmt = netAmt;
	}

	public String getTDSAMT() {
		return TDSAMT;
	}

	public void setTDSAMT(String tDSAMT) {
		TDSAMT = tDSAMT;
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

	public String getDecisionReason() {
		return decisionReason;
	}

	public void setDecisionReason(String decisionReason) {
		this.decisionReason = decisionReason;
	}

	public String getReprocessMode() {
		return reprocessMode;
	}

	public void setReprocessMode(String reprocessMode) {
		this.reprocessMode = reprocessMode;
	}

	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}

	public String getReprocessRequestDate() {
		return reprocessRequestDate;
	}

	public void setReprocessRequestDate(String reprocessRequestDate) {
		this.reprocessRequestDate = reprocessRequestDate;
	}

	public String getStandardReason() {
		return standardReason;
	}

	public void setStandardReason(String standardReason) {
		this.standardReason = standardReason;
	}

	public String getSOX() {
		return SOX;
	}

	public void setSOX(String sOX) {
		SOX = sOX;
	}

	public String getInstruction2() {
		return instruction2;
	}

	public void setInstruction2(String instruction2) {
		this.instruction2 = instruction2;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getDESCR() {
		return DESCR;
	}

	public void setDESCR(String dESCR) {
		DESCR = dESCR;
	}

	public String getOwnership() {
		return ownership;
	}

	public void setOwnership(String ownership) {
		this.ownership = ownership;
	}

	public String getXX() {
		return XX;
	}

	public void setXX(String xX) {
		XX = xX;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	@Override
	public String toString() {
		return "ExceptionSamplingReversalModel [Date=" + Date + ", customerName=" + customerName + ", PRNNO=" + PRNNO
				+ ", mode=" + mode + ", policyNo=" + policyNo + ", Amount=" + Amount + ", NetAmt=" + NetAmt
				+ ", TDSAMT=" + TDSAMT + ", clientID=" + clientID + ", paymentType=" + paymentType + ", decisionReason="
				+ decisionReason + ", reprocessMode=" + reprocessMode + ", instruction=" + instruction
				+ ", reprocessRequestDate=" + reprocessRequestDate + ", standardReason=" + standardReason + ", SOX="
				+ SOX + ", instruction2=" + instruction2 + ", vendor=" + vendor + ", DESCR=" + DESCR + ", ownership="
				+ ownership + ", XX=" + XX + ", productCode=" + productCode + "]";
	}

	public ExceptionSamplingReversalModel(String date, String customerName, String pRNNO, String mode, String policyNo,
			String amount, String netAmt, String tDSAMT, String clientID, String paymentType, String decisionReason,
			String reprocessMode, String instruction, String reprocessRequestDate, String standardReason, String sOX,
			String instruction2, String vendor, String dESCR, String ownership, String xX, String productCode) {
		super();
		Date = date;
		this.customerName = customerName;
		PRNNO = pRNNO;
		this.mode = mode;
		this.policyNo = policyNo;
		Amount = amount;
		NetAmt = netAmt;
		TDSAMT = tDSAMT;
		this.clientID = clientID;
		this.paymentType = paymentType;
		this.decisionReason = decisionReason;
		this.reprocessMode = reprocessMode;
		this.instruction = instruction;
		this.reprocessRequestDate = reprocessRequestDate;
		this.standardReason = standardReason;
		SOX = sOX;
		this.instruction2 = instruction2;
		this.vendor = vendor;
		DESCR = dESCR;
		this.ownership = ownership;
		XX = xX;
		this.productCode = productCode;
	}

	public ExceptionSamplingReversalModel() {
		super();
		// TODO Auto-generated constructor stub
	}
     
	

}
