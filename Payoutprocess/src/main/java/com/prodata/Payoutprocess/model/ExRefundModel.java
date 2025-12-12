package com.prodata.Payoutprocess.model;

public class ExRefundModel {

	String prn, customerName, contractNo, callId, grossAmount, netAmt, tdsAmt, clientId, productCode, reqnType, paymentReason, type, category, callLogDate, disbursalDate, entity, channelDescription9, callDescription, amt2,
	tag1,flag,remarks;

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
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

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getCallLogDate() {
		return callLogDate;
	}

	public void setCallLogDate(String callLogDate) {
		this.callLogDate = callLogDate;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getEntity() {
		return entity;
	}

	public void setEntity(String entity) {
		this.entity = entity;
	}

	public String getChannelDescription9() {
		return channelDescription9;
	}

	public void setChannelDescription9(String channelDescription9) {
		this.channelDescription9 = channelDescription9;
	}

	public String getCallDescription() {
		return callDescription;
	}

	public void setCallDescription(String callDescription) {
		this.callDescription = callDescription;
	}

	public String getAmt2() {
		return amt2;
	}

	public void setAmt2(String amt2) {
		this.amt2 = amt2;
	}

	public String getTag1() {
		return tag1;
	}

	public void setTag1(String tag1) {
		this.tag1 = tag1;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "ExRefundModel [prn=" + prn + ", customerName=" + customerName + ", contractNo=" + contractNo
				+ ", callId=" + callId + ", grossAmount=" + grossAmount + ", netAmt=" + netAmt + ", tdsAmt=" + tdsAmt
				+ ", clientId=" + clientId + ", productCode=" + productCode + ", reqnType=" + reqnType
				+ ", paymentReason=" + paymentReason + ", type=" + type + ", category=" + category + ", callLogDate="
				+ callLogDate + ", disbursalDate=" + disbursalDate + ", entity=" + entity + ", channelDescription9="
				+ channelDescription9 + ", callDescription=" + callDescription + ", amt2=" + amt2 + ", tag1=" + tag1
				+ ", flag=" + flag + ", remarks=" + remarks + "]";
	}

	public ExRefundModel(String prn, String customerName, String contractNo, String callId, String grossAmount,
			String netAmt, String tdsAmt, String clientId, String productCode, String reqnType, String paymentReason,
			String type, String category, String callLogDate, String disbursalDate, String entity,
			String channelDescription9, String callDescription, String amt2, String tag1, String flag, String remarks) {
		super();
		this.prn = prn;
		this.customerName = customerName;
		this.contractNo = contractNo;
		this.callId = callId;
		this.grossAmount = grossAmount;
		this.netAmt = netAmt;
		this.tdsAmt = tdsAmt;
		this.clientId = clientId;
		this.productCode = productCode;
		this.reqnType = reqnType;
		this.paymentReason = paymentReason;
		this.type = type;
		this.category = category;
		this.callLogDate = callLogDate;
		this.disbursalDate = disbursalDate;
		this.entity = entity;
		this.channelDescription9 = channelDescription9;
		this.callDescription = callDescription;
		this.amt2 = amt2;
		this.tag1 = tag1;
		this.flag = flag;
		this.remarks = remarks;
	}

	public ExRefundModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	
	
}
