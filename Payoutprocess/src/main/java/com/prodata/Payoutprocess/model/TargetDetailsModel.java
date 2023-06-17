package com.prodata.Payoutprocess.model;

public class TargetDetailsModel {
	
	
	String targetContractNo1, targetApplicatioNo1, amountForTof1 , policyHolderName;

	public String getTargetContractNo1() {
		return targetContractNo1;
	}

	public void setTargetContractNo1(String targetContractNo1) {
		this.targetContractNo1 = targetContractNo1;
	}

	public String getTargetApplicatioNo1() {
		return targetApplicatioNo1;
	}

	public void setTargetApplicatioNo1(String targetApplicatioNo1) {
		this.targetApplicatioNo1 = targetApplicatioNo1;
	}

	public String getAmountForTof1() {
		return amountForTof1;
	}

	public void setAmountForTof1(String amountForTof1) {
		this.amountForTof1 = amountForTof1;
	}

	public String getPolicyHolderName() {
		return policyHolderName;
	}

	public void setPolicyHolderName(String policyHolderName) {
		this.policyHolderName = policyHolderName;
	}

	@Override
	public String toString() {
		return "TargetDetailsModel [targetContractNo1=" + targetContractNo1 + ", targetApplicatioNo1="
				+ targetApplicatioNo1 + ", amountForTof1=" + amountForTof1 + ", policyHolderName=" + policyHolderName
				+ "]";
	}
	
	


	
	

	
	
}
