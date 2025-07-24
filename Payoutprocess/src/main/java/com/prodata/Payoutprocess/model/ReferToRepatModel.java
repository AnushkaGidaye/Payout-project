package com.prodata.Payoutprocess.model;

public class ReferToRepatModel {

	
	String srNo,maturitydate,policyNo,applicationNo,type,amount,mode,finalRemark,reason;

	
	
	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getMaturitydate() {
		return maturitydate;
	}

	public void setMaturitydate(String maturitydate) {
		this.maturitydate = maturitydate;
	}

	public String getSrNo() {
		return srNo;
	}

	public void setSrNo(String srNo) {
		this.srNo = srNo;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
	}


	
	


	@Override
	public String toString() {
		return "ReferToRepatModel [srNo=" + srNo + ", maturitydate=" + maturitydate + ", policyNo=" + policyNo
				+ ", applicationNo=" + applicationNo + ", type=" + type + ", amount=" + amount + ", mode=" + mode
				+ ", finalRemark=" + finalRemark + ", reason=" + reason + "]";
	}

	public ReferToRepatModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	


	public ReferToRepatModel(String srNo, String maturitydate, String policyNo, String applicationNo, String type,
			String amount, String mode, String finalRemark, String reason) {
		super();
		this.srNo = srNo;
		this.maturitydate = maturitydate;
		this.policyNo = policyNo;
		this.applicationNo = applicationNo;
		this.type = type;
		this.amount = amount;
		this.mode = mode;
		this.finalRemark = finalRemark;
		this.reason = reason;
	}

	public ReferToRepatModel( String maturitydate, String policyNo, String applicationNo, String type,
			String amount, String mode, String finalRemark, String reason) {
		super();
		this.maturitydate = maturitydate;
		this.policyNo = policyNo;
		this.applicationNo = applicationNo;
		this.type = type;
		this.amount = amount;
		this.mode = mode;
		this.finalRemark = finalRemark;
		this.reason = reason;
	}





}
