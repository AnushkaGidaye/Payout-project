package com.prodata.Payoutprocess.model;

public class Excep1LakhCheckProdataModel {

	String prnNno,exceptionName,exceptionPoint,exceptionError,exceptionStatus,amt,clientNo,pymtType,contract,
	contStatus,payType,acNo,ifsc,productCode,customerName,remark,reason,descr,vendor,uploadStatus,auditRemark;

	public String getPrnNno() {
		return prnNno;
	}

	public void setPrnNno(String prnNno) {
		this.prnNno = prnNno;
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

	public String getExceptionStatus() {
		return exceptionStatus;
	}

	public void setExceptionStatus(String exceptionStatus) {
		this.exceptionStatus = exceptionStatus;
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

	public String getAcNo() {
		return acNo;
	}

	public void setAcNo(String acNo) {
		this.acNo = acNo;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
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

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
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

	public String getUploadStatus() {
		return uploadStatus;
	}

	public void setUploadStatus(String uploadStatus) {
		this.uploadStatus = uploadStatus;
	}

	public String getAuditRemark() {
		return auditRemark;
	}

	public void setAuditRemark(String auditRemark) {
		this.auditRemark = auditRemark;
	}

	@Override
	public String toString() {
		return "Excep1LakhCheckProdataModel [prnNno=" + prnNno + ", exceptionName=" + exceptionName
				+ ", exceptionPoint=" + exceptionPoint + ", exceptionError=" + exceptionError + ", exceptionStatus="
				+ exceptionStatus + ", amt=" + amt + ", clientNo=" + clientNo + ", pymtType=" + pymtType + ", contract="
				+ contract + ", contStatus=" + contStatus + ", payType=" + payType + ", acNo=" + acNo + ", ifsc=" + ifsc
				+ ", productCode=" + productCode + ", customerName=" + customerName + ", remark=" + remark + ", reason="
				+ reason + ", descr=" + descr + ", vendor=" + vendor + ", uploadStatus=" + uploadStatus
				+ ", auditRemark=" + auditRemark + "]";
	}

	public Excep1LakhCheckProdataModel(String prnNno, String exceptionName, String exceptionPoint,
			String exceptionError, String exceptionStatus, String amt, String clientNo, String pymtType,
			String contract, String contStatus, String payType, String acNo, String ifsc, String productCode,
			String customerName, String remark, String reason, String descr, String vendor, String uploadStatus,
			String auditRemark) {
		super();
		this.prnNno = prnNno;
		this.exceptionName = exceptionName;
		this.exceptionPoint = exceptionPoint;
		this.exceptionError = exceptionError;
		this.exceptionStatus = exceptionStatus;
		this.amt = amt;
		this.clientNo = clientNo;
		this.pymtType = pymtType;
		this.contract = contract;
		this.contStatus = contStatus;
		this.payType = payType;
		this.acNo = acNo;
		this.ifsc = ifsc;
		this.productCode = productCode;
		this.customerName = customerName;
		this.remark = remark;
		this.reason = reason;
		this.descr = descr;
		this.vendor = vendor;
		this.uploadStatus = uploadStatus;
		this.auditRemark = auditRemark;
	}

	public Excep1LakhCheckProdataModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
}
