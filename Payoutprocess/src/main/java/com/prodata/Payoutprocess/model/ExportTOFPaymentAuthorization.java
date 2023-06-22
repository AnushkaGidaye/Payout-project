package com.prodata.Payoutprocess.model;

public class ExportTOFPaymentAuthorization {
	
	String prnNumber,policyNumber,amount;

	
	

	public ExportTOFPaymentAuthorization(String prnNumber, String policyNumber, String amount) {
		super();
		this.prnNumber = prnNumber;
		this.policyNumber = policyNumber;
		this.amount = amount;
	}
	
	

	public ExportTOFPaymentAuthorization() {
		super();
		// TODO Auto-generated constructor stub
	}



	public String getPrnNumber() {
		return prnNumber;
	}

	public void setPrnNumber(String prnNumber) {
		this.prnNumber = prnNumber;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "ExportTOFPaymentAuthorization [prnNumber=" + prnNumber + ", policyNumber=" + policyNumber + ", amount="
				+ amount + "]";
	}
	
	
	

}
