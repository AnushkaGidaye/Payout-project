package com.prodata.Payoutprocess.model;

public class ConfirmationRequiredELECPDLNLOModel {
	
	String prnNo,exceptionName,exceptionPoint,exceptionError,amt,clientNo,pymtType,contract,contStatus,payType,
	productCode,customerName,descr,vendor;

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
	}

	public String getExceptionName() {
		return exceptionName;
	}

	public void setExceptionName(String exceptionName) {
		this.exceptionName = exceptionName;
	}

	public String getExceptionPoint() {
		return exceptionPoint;
	}

	public void setExceptionPoint(String exceptionPoint) {
		this.exceptionPoint = exceptionPoint;
	}

	public String getExceptionError() {
		return exceptionError;
	}

	public void setExceptionError(String exceptionError) {
		this.exceptionError = exceptionError;
	}

	public String getAmt() {
		return amt;
	}

	public void setAmt(String amt) {
		this.amt = amt;
	}

	public String getClientNo() {
		return clientNo;
	}

	public void setClientNo(String clientNo) {
		this.clientNo = clientNo;
	}

	public String getPymtType() {
		return pymtType;
	}

	public void setPymtType(String pymtType) {
		this.pymtType = pymtType;
	}

	public String getContract() {
		return contract;
	}

	public void setContract(String contract) {
		this.contract = contract;
	}

	public String getContStatus() {
		return contStatus;
	}

	public void setContStatus(String contStatus) {
		this.contStatus = contStatus;
	}

	public String getPayType() {
		return payType;
	}

	public void setPayType(String payType) {
		this.payType = payType;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	@Override
	public String toString() {
		return "ConfirmationRequiredELECPDLNLOModel [prnNo=" + prnNo + ", exceptionName=" + exceptionName
				+ ", exceptionPoint=" + exceptionPoint + ", exceptionError=" + exceptionError + ", amt=" + amt
				+ ", clientNo=" + clientNo + ", pymtType=" + pymtType + ", contract=" + contract + ", contStatus="
				+ contStatus + ", payType=" + payType + ", productCode=" + productCode + ", customerName="
				+ customerName + ", descr=" + descr + ", vendor=" + vendor + "]";
	}

	public ConfirmationRequiredELECPDLNLOModel(String prnNo, String exceptionName, String exceptionPoint,
			String exceptionError, String amt, String clientNo, String pymtType, String contract, String contStatus,
			String payType, String productCode, String customerName, String descr, String vendor) {
		super();
		this.prnNo = prnNo;
		this.exceptionName = exceptionName;
		this.exceptionPoint = exceptionPoint;
		this.exceptionError = exceptionError;
		this.amt = amt;
		this.clientNo = clientNo;
		this.pymtType = pymtType;
		this.contract = contract;
		this.contStatus = contStatus;
		this.payType = payType;
		this.productCode = productCode;
		this.customerName = customerName;
		this.descr = descr;
		this.vendor = vendor;
	}

	public ConfirmationRequiredELECPDLNLOModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
}
