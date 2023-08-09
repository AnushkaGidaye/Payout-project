package com.prodata.Payoutprocess.model;

public class DiscrepancyModel {
	
	String PolicyNO,CustomerName,ClientID,DiscrepancyTag ;

	public String getPolicyNO() {
		return PolicyNO;
	}

	public void setPolicyNO(String policyNO) {
		PolicyNO = policyNO;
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
		PolicyNO = policyNO;
		CustomerName = customerName;
		ClientID = clientID;
		DiscrepancyTag = discrepancyTag;
	}

	
	
	public DiscrepancyModel() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "DiscrepancyModel [PolicyNO=" + PolicyNO + ", CustomerName=" + CustomerName + ", ClientID=" + ClientID
				+ ", DiscrepancyTag=" + DiscrepancyTag + ", getPolicyNO()=" + getPolicyNO() + ", getCustomerName()="
				+ getCustomerName() + ", getClientID()=" + getClientID() + ", getDiscrepancyTag()="
				+ getDiscrepancyTag() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	
	
	
	
	
}


