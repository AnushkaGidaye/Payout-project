package com.prodata.Payoutprocess.model;

public class DiscrepancyModel {
	
	String policyno,CustomerName,ClientID,DiscrepancyTag,callid ;

	
	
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

	public DiscrepancyModel(String policyNO, String customerName, String clientID, String discrepancyTag) {
		super();
		policyno = policyNO;
		CustomerName = customerName;
		ClientID = clientID;
		DiscrepancyTag = discrepancyTag;
	}

	
	
	public DiscrepancyModel() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "DiscrepancyModel [policyno=" + policyno + ", CustomerName=" + CustomerName + ", ClientID=" + ClientID
				+ ", DiscrepancyTag=" + DiscrepancyTag + "]";
	}

	 
	
	
	
	
	
}


