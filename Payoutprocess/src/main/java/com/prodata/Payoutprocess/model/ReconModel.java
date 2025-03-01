package com.prodata.Payoutprocess.model;

public class ReconModel {
	
	String source, contractNo, dueDate, type, productCode, statcode,
	prn, authDate, clntNum, payAmt, mode, appNo, customerName,
	productCode2,Type2, accNo, ifsc, disbursalDate, remark, finalRemarks, 
	ageing, tat, delayReason, utrnAirwayBillNo, holdReason;

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getStatcode() {
		return statcode;
	}

	public void setStatcode(String statcode) {
		this.statcode = statcode;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getClntNum() {
		return clntNum;
	}

	public void setClntNum(String clntNum) {
		this.clntNum = clntNum;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getAppNo() {
		return appNo;
	}

	public void setAppNo(String appNo) {
		this.appNo = appNo;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getProductCode2() {
		return productCode2;
	}

	public void setProductCode2(String productCode2) {
		this.productCode2 = productCode2;
	}

	public String getType2() {
		return Type2;
	}

	public void setType2(String type2) {
		Type2 = type2;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getTat() {
		return tat;
	}

	public void setTat(String tat) {
		this.tat = tat;
	}

	public String getDelayReason() {
		return delayReason;
	}

	public void setDelayReason(String delayReason) {
		this.delayReason = delayReason;
	}

	public String getUtrnAirwayBillNo() {
		return utrnAirwayBillNo;
	}

	public void setUtrnAirwayBillNo(String utrnAirwayBillNo) {
		this.utrnAirwayBillNo = utrnAirwayBillNo;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	@Override
	public String toString() {
		return "ReconModel [source=" + source + ", contractNo=" + contractNo + ", dueDate=" + dueDate + ", type=" + type
				+ ", productCode=" + productCode + ", statcode=" + statcode + ", prn=" + prn + ", authDate=" + authDate
				+ ", clntNum=" + clntNum + ", payAmt=" + payAmt + ", mode=" + mode + ", appNo=" + appNo
				+ ", customerName=" + customerName + ", productCode2=" + productCode2 + ", Type2=" + Type2 + ", accNo="
				+ accNo + ", ifsc=" + ifsc + ", disbursalDate=" + disbursalDate + ", remark=" + remark
				+ ", finalRemarks=" + finalRemarks + ", ageing=" + ageing + ", tat=" + tat + ", delayReason="
				+ delayReason + ", utrnAirwayBillNo=" + utrnAirwayBillNo + ", holdReason=" + holdReason + "]";
	}

	
	
	
	
	public ReconModel(String source, String contractNo, String dueDate, String type, String productCode,
			String statcode, String prn, String authDate, String clntNum, String payAmt, String mode, String appNo,
			String customerName, String productCode2, String type2, String accNo, String ifsc, String disbursalDate,
			String remark, String finalRemarks, String ageing, String tat, String delayReason, String utrnAirwayBillNo,
			String holdReason) {
		super();
		this.source = source;
		this.contractNo = contractNo;
		this.dueDate = dueDate;
		this.type = type;
		this.productCode = productCode;
		this.statcode = statcode;
		this.prn = prn;
		this.authDate = authDate;
		this.clntNum = clntNum;
		this.payAmt = payAmt;
		this.mode = mode;
		this.appNo = appNo;
		this.customerName = customerName;
		this.productCode2 = productCode2;
		Type2 = type2;
		this.accNo = accNo;
		this.ifsc = ifsc;
		this.disbursalDate = disbursalDate;
		this.remark = remark;
		this.finalRemarks = finalRemarks;
		this.ageing = ageing;
		this.tat = tat;
		this.delayReason = delayReason;
		this.utrnAirwayBillNo = utrnAirwayBillNo;
		this.holdReason = holdReason;
	}

	public ReconModel(String contractNo) {
		super();
		this.contractNo = contractNo;
	}

	
	
	
	

}
