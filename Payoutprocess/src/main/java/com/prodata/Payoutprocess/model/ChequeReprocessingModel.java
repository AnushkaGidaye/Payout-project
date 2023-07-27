package com.prodata.Payoutprocess.model;

public class ChequeReprocessingModel {
	
//	String  callId,policyNo,callSource,location1,state,days;
	String callId, policyNo, callSource, location1, state, days, callLogDate, reinstReqstDate, transactionNo, unclaimedAmt, owner, basAmount, incAmount, basePrn, incPrn, remarks;

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getCallSource() {
		return callSource;
	}

	public void setCallSource(String callSource) {
		this.callSource = callSource;
	}

	public String getLocation1() {
		return location1;
	}

	public void setLocation1(String location1) {
		this.location1 = location1;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getDays() {
		return days;
	}

	public void setDays(String days) {
		this.days = days;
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

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public String getUnclaimedAmt() {
		return unclaimedAmt;
	}

	public void setUnclaimedAmt(String unclaimedAmt) {
		this.unclaimedAmt = unclaimedAmt;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getBasAmount() {
		return basAmount;
	}

	public void setBasAmount(String basAmount) {
		this.basAmount = basAmount;
	}

	public String getIncAmount() {
		return incAmount;
	}

	public void setIncAmount(String incAmount) {
		this.incAmount = incAmount;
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

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String location1, String state,
			String days) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
		this.callLogDate = callLogDate;
		this.reinstReqstDate = reinstReqstDate;
		this.transactionNo = transactionNo;
		this.unclaimedAmt = unclaimedAmt;
		this.owner = owner;
		this.basAmount = basAmount;
		this.incAmount = incAmount;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;	
	}

	@Override
	public String toString() {
		return "ChequeReprocessingModel [callId=" + callId + ", policyNo=" + policyNo + ", callSource=" + callSource
				+ ", location1=" + location1 + ", state=" + state + ", days=" + days + ", callLogDate=" + callLogDate
				+ ", reinstReqstDate=" + reinstReqstDate + ", transactionNo=" + transactionNo + ", unclaimedAmt="
				+ unclaimedAmt + ", owner=" + owner + ", basAmount=" + basAmount + ", incAmount=" + incAmount
				+ ", basePrn=" + basePrn + ", incPrn=" + incPrn + ", remarks=" + remarks + "]";
	}

	
	public ChequeReprocessingModel(String string, String string2, String string3, String string4, String string5,
			String string6, String string7, String string8, String string9, String string10, String string11,
			String string12) {
		
	}


}
