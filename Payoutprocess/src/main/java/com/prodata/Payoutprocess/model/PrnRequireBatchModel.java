package com.prodata.Payoutprocess.model;

public class PrnRequireBatchModel {
	
	private String contractNumber;
	private String sacscode;
	private String sacstype;
	private String origAmount;
	private String paymentDate;
	private String prn;
	private String paytype;
	private String paymentReason;
	private String procind;
	
	public PrnRequireBatchModel() {}
	
	public PrnRequireBatchModel(String contractNumber, String sacscode, String sacstype, String origAmount, String paymentDate,
			String prn, String paytype, String paymentReason, String procind) {
		super();
		this.contractNumber = contractNumber;
		this.sacscode = sacscode;
		this.sacstype = sacstype;
		this.origAmount = origAmount;
		this.paymentDate = paymentDate;
		this.prn = prn;
		this.paytype = paytype;
		this.paymentReason = paymentReason;
		this.procind = procind;
	}

	public String getSacstype() {
		return sacstype;
	}

	public void setSacstype(String sacstype) {
		this.sacstype = sacstype;
	}

	public String getContractNumber() {
		return contractNumber;
	}
	public void setContractNumber(String contractNumber) {
		this.contractNumber = contractNumber;
	}
	public String getSacscode() {
		return sacscode;
	}
	public void setSacscode(String sacscode) {
		this.sacscode = sacscode;
	}
	public String getOrigAmount() {
		return origAmount;
	}
	public void setOrigAmount(String origAmount) {
		this.origAmount = origAmount;
	}
	public String getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}
	public String getPrn() {
		return prn;
	}
	public void setPrn(String prn) {
		this.prn = prn;
	}
	public String getPaytype() {
		return paytype;
	}
	public void setPaytype(String paytype) {
		this.paytype = paytype;
	}
	public String getPaymentReason() {
		return paymentReason;
	}
	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}
	public String getProcind() {
		return procind;
	}
	public void setProcind(String procind) {
		this.procind = procind;
	}
	
	
	


}
