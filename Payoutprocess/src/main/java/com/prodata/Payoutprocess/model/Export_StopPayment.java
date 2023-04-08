package com.prodata.Payoutprocess.model;

public class Export_StopPayment {

	String date, Case, prnNo, cheqAmt, cheqDate, cheque, status, status1, nameOfCustomer, policyNo, typeD, callId,
			clarification;

	public Export_StopPayment() {
		
	}

	public Export_StopPayment(String date, String case1, String prnNo, String cheqAmt, String cheqDate, String cheque,
			String status, String status1, String nameOfCustomer, String policyNo, String typeD, String callId,
			String clarification) {
		super();
		this.date = date;
		Case = case1;
		this.prnNo = prnNo;
		this.cheqAmt = cheqAmt;
		this.cheqDate = cheqDate;
		this.cheque = cheque;
		this.status = status;
		this.status1 = status1;
		this.nameOfCustomer = nameOfCustomer;
		this.policyNo = policyNo;
		this.typeD = typeD;
		this.callId = callId;
		this.clarification = clarification;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getCase() {
		return Case;
	}

	public void setCase(String case1) {
		Case = case1;
	}

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
	}

	public String getCheqAmt() {
		return cheqAmt;
	}

	public void setCheqAmt(String cheqAmt) {
		this.cheqAmt = cheqAmt;
	}

	public String getCheqDate() {
		return cheqDate;
	}

	public void setCheqDate(String cheqDate) {
		this.cheqDate = cheqDate;
	}

	public String getCheque() {
		return cheque;
	}

	public void setCheque(String cheque) {
		this.cheque = cheque;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatus1() {
		return status1;
	}

	public void setStatus1(String status1) {
		this.status1 = status1;
	}

	public String getNameOfCustomer() {
		return nameOfCustomer;
	}

	public void setNameOfCustomer(String nameOfCustomer) {
		this.nameOfCustomer = nameOfCustomer;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getTypeD() {
		return typeD;
	}

	public void setTypeD(String typeD) {
		this.typeD = typeD;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getClarification() {
		return clarification;
	}

	public void setClarification(String clarification) {
		this.clarification = clarification;
	}

	@Override
	public String toString() {
		return "Export_StopPayment [date=" + date + ", Case=" + Case + ", prnNo=" + prnNo + ", cheqAmt=" + cheqAmt
				+ ", cheqDate=" + cheqDate + ", cheque=" + cheque + ", status=" + status + ", status1=" + status1
				+ ", nameOfCustomer=" + nameOfCustomer + ", policyNo=" + policyNo + ", typeD=" + typeD + ", callId="
				+ callId + ", clarification=" + clarification + "]";
	}

}
