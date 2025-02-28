package com.prodata.Payoutprocess.model;

import org.springframework.stereotype.Service;

@Service
public class BankRejectionReversalModel {
	
	String customerName,PRNNo,mode,policyNo,Amount,netAmt,TDSAMT,clientID,paymentType,ACNo,IFSCCode,mICRCode,bankName,
	branchName,decisionReason,reprocessMode,samplingRemark,instruction,reprocessRequestDate,Instruction2,vendor,
	standardReason,remarks,spool,productCode;

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPRNNo() {
		return PRNNo;
	}

	public void setPRNNo(String pRNNo) {
		PRNNo = pRNNo;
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
		return netAmt;
	}

	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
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

	public String getACNo() {
		return ACNo;
	}

	public void setACNo(String aCNo) {
		ACNo = aCNo;
	}

	public String getIFSCCode() {
		return IFSCCode;
	}

	public void setIFSCCode(String iFSCCode) {
		IFSCCode = iFSCCode;
	}

	public String getmICRCode() {
		return mICRCode;
	}

	public void setmICRCode(String mICRCode) {
		this.mICRCode = mICRCode;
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

	public String getSamplingRemark() {
		return samplingRemark;
	}

	public void setSamplingRemark(String samplingRemark) {
		this.samplingRemark = samplingRemark;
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

	public String getInstruction2() {
		return Instruction2;
	}

	public void setInstruction2(String instruction2) {
		Instruction2 = instruction2;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getStandardReason() {
		return standardReason;
	}

	public void setStandardReason(String standardReason) {
		this.standardReason = standardReason;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getSpool() {
		return spool;
	}

	public void setSpool(String spool) {
		this.spool = spool;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	@Override
	public String toString() {
		return "BankRejectionReversalModel [customerName=" + customerName + ", PRNNo=" + PRNNo + ", mode=" + mode
				+ ", policyNo=" + policyNo + ", Amount=" + Amount + ", netAmt=" + netAmt + ", TDSAMT=" + TDSAMT
				+ ", clientID=" + clientID + ", paymentType=" + paymentType + ", ACNo=" + ACNo + ", IFSCCode="
				+ IFSCCode + ", mICRCode=" + mICRCode + ", bankName=" + bankName + ", branchName=" + branchName
				+ ", decisionReason=" + decisionReason + ", reprocessMode=" + reprocessMode + ", samplingRemark="
				+ samplingRemark + ", instruction=" + instruction + ", reprocessRequestDate=" + reprocessRequestDate
				+ ", Instruction2=" + Instruction2 + ", vendor=" + vendor + ", standardReason=" + standardReason
				+ ", remarks=" + remarks + ", spool=" + spool + ", productCode=" + productCode + "]";
	}

	public BankRejectionReversalModel(String customerName, String pRNNo, String mode, String policyNo, String amount,
			String netAmt, String tDSAMT, String clientID, String paymentType, String aCNo, String iFSCCode,
			String mICRCode, String bankName, String branchName, String decisionReason, String reprocessMode,
			String samplingRemark, String instruction, String reprocessRequestDate, String instruction2, String vendor,
			String standardReason, String remarks, String spool, String productCode) {
		super();
		this.customerName = customerName;
		PRNNo = pRNNo;
		this.mode = mode;
		this.policyNo = policyNo;
		Amount = amount;
		this.netAmt = netAmt;
		TDSAMT = tDSAMT;
		this.clientID = clientID;
		this.paymentType = paymentType;
		ACNo = aCNo;
		IFSCCode = iFSCCode;
		this.mICRCode = mICRCode;
		this.bankName = bankName;
		this.branchName = branchName;
		this.decisionReason = decisionReason;
		this.reprocessMode = reprocessMode;
		this.samplingRemark = samplingRemark;
		this.instruction = instruction;
		this.reprocessRequestDate = reprocessRequestDate;
		Instruction2 = instruction2;
		this.vendor = vendor;
		this.standardReason = standardReason;
		this.remarks = remarks;
		this.spool = spool;
		this.productCode = productCode;
	}

	public BankRejectionReversalModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
