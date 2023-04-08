package com.prodata.Payoutprocess.model;

public class Export_Unclaim {

	String callLogDate, reinstReqstDate, callId, policyNumber, transactionNumber, unclaimAmt, owner, basAmt, incAmt,
			basePrn, incPrn, remarks;

	public Export_Unclaim() {

	}

	public Export_Unclaim(String callLogDate, String reinstReqstDate, String callId, String policyNumber,
			String transactionNumber, String unclaimAmt, String owner, String basAmt, String incAmt, String basePrn,
			String incPrn, String remarks) {
		super();
		this.callLogDate = callLogDate;
		this.reinstReqstDate = reinstReqstDate;
		this.callId = callId;
		this.policyNumber = policyNumber;
		this.transactionNumber = transactionNumber;
		this.unclaimAmt = unclaimAmt;
		this.owner = owner;
		this.basAmt = basAmt;
		this.incAmt = incAmt;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;
	}

	public String getCallLogDate() {
		return callLogDate;
	}

	public void setCallLogDate(String callLogDate) {
		this.callLogDate = callLogDate;
	}

	public String getReinstReqstDate() {
		return reinstReqstDate;
	}

	public void setReinstReqstDate(String reinstReqstDate) {
		this.reinstReqstDate = reinstReqstDate;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getTransactionNumber() {
		return transactionNumber;
	}

	public void setTransactionNumber(String transactionNumber) {
		this.transactionNumber = transactionNumber;
	}

	public String getUnclaimAmt() {
		return unclaimAmt;
	}

	public void setUnclaimAmt(String unclaimAmt) {
		this.unclaimAmt = unclaimAmt;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getBasAmt() {
		return basAmt;
	}

	public void setBasAmt(String basAmt) {
		this.basAmt = basAmt;
	}

	public String getIncAmt() {
		return incAmt;
	}

	public void setIncAmt(String incAmt) {
		this.incAmt = incAmt;
	}

	public String getBasePrn() {
		return basePrn;
	}

	public void setBasePrn(String basePrn) {
		this.basePrn = basePrn;
	}

	public String getIncPrn() {
		return incPrn;
	}

	public void setIncPrn(String incPrn) {
		this.incPrn = incPrn;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "Export_Unclaim [callLogDate=" + callLogDate + ", reinstReqstDate=" + reinstReqstDate + ", callId="
				+ callId + ", policyNumber=" + policyNumber + ", transactionNumber=" + transactionNumber
				+ ", unclaimAmt=" + unclaimAmt + ", owner=" + owner + ", basAmt=" + basAmt + ", incAmt=" + incAmt
				+ ", basePrn=" + basePrn + ", incPrn=" + incPrn + ", remarks=" + remarks + "]";
	}

}
