package com.prodata.Payoutprocess.model;

public class SurrenderDiscModel {

	String policyno, customerName, clientId, discrepancyTag, callId;

	

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getDiscrepancyTag() {
		return discrepancyTag;
	}

	public void setDiscrepancyTag(String discrepancyTag) {
		this.discrepancyTag = discrepancyTag;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public SurrenderDiscModel(String policyNo, String customerName, String clientID, String discrepancyTag, String clientId) {
		super();
		this.policyno = policyNo;
		this.customerName = customerName;
		this.clientId = clientId;
		this.discrepancyTag = discrepancyTag;
	}

	public SurrenderDiscModel() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "SurrenderDiscModel [policyno=" + policyno + ", customerName=" + customerName + ", clientId=" + clientId
				+ ", discrepancyTag=" + discrepancyTag + ", callId=" + callId + "]";
	}


}
