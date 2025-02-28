package com.prodata.Payoutprocess.model;

public class EFTControlImplementedExcepLevelModel {
	
	String prnNo,amt,clientNo,pymtType,contract,contStatus,payType,productCode,productName,customerName,descr,vendor,payTypeM;

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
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

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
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

	public String getPayTypeM() {
		return payTypeM;
	}

	public void setPayTypeM(String payTypeM) {
		this.payTypeM = payTypeM;
	}

	public EFTControlImplementedExcepLevelModel(String prnNo, String amt, String clientNo, String pymtType,
			String contract, String contStatus, String payType, String productCode, String productName,
			String customerName, String descr, String vendor, String payTypeM) {
		super();
		this.prnNo = prnNo;
		this.amt = amt;
		this.clientNo = clientNo;
		this.pymtType = pymtType;
		this.contract = contract;
		this.contStatus = contStatus;
		this.payType = payType;
		this.productCode = productCode;
		this.productName = productName;
		this.customerName = customerName;
		this.descr = descr;
		this.vendor = vendor;
		this.payTypeM = payTypeM;
	}

	@Override
	public String toString() {
		return "EFTControlImplementedExcepLevelModel [prnNo=" + prnNo + ", amt=" + amt + ", clientNo=" + clientNo
				+ ", pymtType=" + pymtType + ", contract=" + contract + ", contStatus=" + contStatus + ", payType="
				+ payType + ", productCode=" + productCode + ", productName=" + productName + ", customerName="
				+ customerName + ", descr=" + descr + ", vendor=" + vendor + ", payTypeM=" + payTypeM + "]";
	}

	public EFTControlImplementedExcepLevelModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
	
	

}
