package com.prodata.Payoutprocess.model;

public class DiscrepancyModel {
	
	String policyno,CustomerName,ClientID,discrepancyTag,callid,dENroDiscrepancyTag,CallID,remarks,reservedPool,remarkDate,checkerId;

	
	
	public String getRemarkDate() {
		return remarkDate;
	}

	public void setRemarkDate(String remarkDate) {
		this.remarkDate = remarkDate;
	}

	public String getCheckerId() {
		return checkerId;
	}

	public void setCheckerId(String checkerId) {
		this.checkerId = checkerId;
	}

	public String getReservedPool() {
		return reservedPool;
	}

	public void setReservedPool(String reservedPool) {
		this.reservedPool = reservedPool;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCallID() {
		return CallID;
	}

	public void setCallID(String callID) {
		CallID = callID;
	}

	public String getdENroDiscrepancyTag() {
		return dENroDiscrepancyTag;
	}

	public void setdENroDiscrepancyTag(String dENroDiscrepancyTag) {
		this.dENroDiscrepancyTag = dENroDiscrepancyTag;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getCustomerName() {
		return CustomerName;
	}

	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}

	public String getClientID() {
		return ClientID;
	}

	public void setClientID(String clientID) {
		ClientID = clientID;
	}


	public String getDiscrepancyTag() {
		return discrepancyTag;
	}

	public void setDiscrepancyTag(String discrepancyTag) {
		this.discrepancyTag = discrepancyTag;
	}




	@Override
	public String toString() {
		return "DiscrepancyModel [policyno=" + policyno + ", CustomerName=" + CustomerName + ", ClientID=" + ClientID
				+ ", discrepancyTag=" + discrepancyTag + ", callid=" + callid + ", dENroDiscrepancyTag="
				+ dENroDiscrepancyTag + ", CallID=" + CallID + ", remarks=" + remarks + ", reservedPool=" + reservedPool
				+ ", remarkDate=" + remarkDate + ", checkerId=" + checkerId + "]";
	}

	public DiscrepancyModel(String policyno, String customerName, String clientID, String discrepancyTag, String callid,
			String dENroDiscrepancyTag, String callID2, String remarks, String reservedPool) {
		super();
		this.policyno = policyno;
		CustomerName = customerName;
		ClientID = clientID;
		this.discrepancyTag = discrepancyTag;
		this.callid = callid;
		this.dENroDiscrepancyTag = dENroDiscrepancyTag;
		CallID = callID2;
		this.remarks = remarks;
		this.reservedPool = reservedPool;
	}



	public DiscrepancyModel() {
		// TODO Auto-generated constructor stub
	}
 
	
	
	
	
	
}


