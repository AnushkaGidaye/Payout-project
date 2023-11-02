package com.prodata.Payoutprocess.model;

public class DiscrepancyModel {
	
	String policyno,CustomerName,ClientID,DiscrepancyTag,callid,dENroDiscrepancyTag,CallID;

	
	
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
		return DiscrepancyTag;
	}

	public void setDiscrepancyTag(String discrepancyTag) {
		DiscrepancyTag = discrepancyTag;
	}


	public DiscrepancyModel() {
		// TODO Auto-generated constructor stub
	}



	@Override
	public String toString() {
		return "DiscrepancyModel [policyno=" + policyno + ", CustomerName=" + CustomerName + ", ClientID=" + ClientID
				+ ", DiscrepancyTag=" + DiscrepancyTag + ", callid=" + callid + ", dENroDiscrepancyTag="
				+ dENroDiscrepancyTag + ", CallID=" + CallID + "]";
	}

	public DiscrepancyModel(String policyno, String customerName, String clientID, String discrepancyTag, String callid,
			String dENroDiscrepancyTag, String callID2) {
		super();
		this.policyno = policyno;
		CustomerName = customerName;
		ClientID = clientID;
		DiscrepancyTag = discrepancyTag;
		this.callid = callid;
		this.dENroDiscrepancyTag = dENroDiscrepancyTag;
		CallID = callID2;
	}


	 
	
	
	
	
	
}


