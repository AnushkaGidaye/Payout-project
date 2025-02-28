package com.prodata.Payoutprocess.model;

public class TotElectronicMonthModel {

	String date, customerName, prn, contractNo, grossAmount, netAmt, tdsAmt, clientId, reqnType, paymentReason,
			natureOfRefund, payDate, authDate, disbursalDate, decisionstatus, remarks, bankRejection, productCode,
			productName, utrnNoSequenceNumber, finalRemark, descr, spoolName, mbnkref, agntnum;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getGrossAmount() {
		return grossAmount;
	}

	public void setGrossAmount(String grossAmount) {
		this.grossAmount = grossAmount;
	}

	public String getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
	}

	public String getTdsAmt() {
		return tdsAmt;
	}

	public void setTdsAmt(String tdsAmt) {
		this.tdsAmt = tdsAmt;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getReqnType() {
		return reqnType;
	}

	public void setReqnType(String reqnType) {
		this.reqnType = reqnType;
	}

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}

	public String getNatureOfRefund() {
		return natureOfRefund;
	}

	public void setNatureOfRefund(String natureOfRefund) {
		this.natureOfRefund = natureOfRefund;
	}

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}

	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getDecisionstatus() {
		return decisionstatus;
	}

	public void setDecisionstatus(String decisionstatus) {
		this.decisionstatus = decisionstatus;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getBankRejection() {
		return bankRejection;
	}

	public void setBankRejection(String bankRejection) {
		this.bankRejection = bankRejection;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getUtrnNoSequenceNumber() {
		return utrnNoSequenceNumber;
	}

	public void setUtrnNoSequenceNumber(String utrnNoSequenceNumber) {
		this.utrnNoSequenceNumber = utrnNoSequenceNumber;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getSpoolName() {
		return spoolName;
	}

	public void setSpoolName(String spoolName) {
		this.spoolName = spoolName;
	}

	public String getMbnkref() {
		return mbnkref;
	}

	public void setMbnkref(String mbnkref) {
		this.mbnkref = mbnkref;
	}

	public String getAgntnum() {
		return agntnum;
	}

	public void setAgntnum(String agntnum) {
		this.agntnum = agntnum;
	}

	@Override
	public String toString() {
		return "TotElectronicMonthModel [date=" + date + ", customerName=" + customerName + ", prn=" + prn
				+ ", contractNo=" + contractNo + ", grossAmount=" + grossAmount + ", netAmt=" + netAmt + ", tdsAmt="
				+ tdsAmt + ", clientId=" + clientId + ", reqnType=" + reqnType + ", paymentReason=" + paymentReason
				+ ", natureOfRefund=" + natureOfRefund + ", payDate=" + payDate + ", authDate=" + authDate
				+ ", disbursalDate=" + disbursalDate + ", decisionstatus=" + decisionstatus + ", remarks=" + remarks
				+ ", bankRejection=" + bankRejection + ", productCode=" + productCode + ", productName=" + productName
				+ ", utrnNoSequenceNumber=" + utrnNoSequenceNumber + ", finalRemark=" + finalRemark + ", descr=" + descr
				+ ", spoolName=" + spoolName + ", mbnkref=" + mbnkref + ", agntnum=" + agntnum + "]";
	}

	public TotElectronicMonthModel(String date, String customerName, String prn, String contractNo, String grossAmount,
			String netAmt, String tdsAmt, String clientId, String reqnType, String paymentReason, String natureOfRefund,
			String payDate, String authDate, String disbursalDate, String decisionstatus, String remarks,
			String bankRejection, String productCode, String productName, String utrnNoSequenceNumber,
			String finalRemark, String descr, String spoolName, String mbnkref, String agntnum) {
		super();
		this.date = date;
		this.customerName = customerName;
		this.prn = prn;
		this.contractNo = contractNo;
		this.grossAmount = grossAmount;
		this.netAmt = netAmt;
		this.tdsAmt = tdsAmt;
		this.clientId = clientId;
		this.reqnType = reqnType;
		this.paymentReason = paymentReason;
		this.natureOfRefund = natureOfRefund;
		this.payDate = payDate;
		this.authDate = authDate;
		this.disbursalDate = disbursalDate;
		this.decisionstatus = decisionstatus;
		this.remarks = remarks;
		this.bankRejection = bankRejection;
		this.productCode = productCode;
		this.productName = productName;
		this.utrnNoSequenceNumber = utrnNoSequenceNumber;
		this.finalRemark = finalRemark;
		this.descr = descr;
		this.spoolName = spoolName;
		this.mbnkref = mbnkref;
		this.agntnum = agntnum;
	}

	public TotElectronicMonthModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	}
