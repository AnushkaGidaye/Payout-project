package com.prodata.Payoutprocess.model;

public class ExportcallClosure {
	
	String contractNo,appNo,custType,custId,agentId,tracker,category,masterCallType,callType,subType,city,location,clientType,callDesc,callSource,callSourceRef,firstName,lastName;

	
	
	public String getCallSource() {
		return callSource;
	}

	public void setCallSource(String callSource) {
		this.callSource = callSource;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getAppNo() {
		return appNo;
	}

	public void setAppNo(String appNo) {
		this.appNo = appNo;
	}

	public String getCustType() {
		return custType;
	}

	public void setCustType(String custType) {
		this.custType = custType;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getTracker() {
		return tracker;
	}

	public void setTracker(String tracker) {
		this.tracker = tracker;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getMasterCallType() {
		return masterCallType;
	}

	public void setMasterCallType(String masterCallType) {
		this.masterCallType = masterCallType;
	}

	public String getCallType() {
		return callType;
	}

	public void setCallType(String callType) {
		this.callType = callType;
	}

	public String getSubType() {
		return subType;
	}

	public void setSubType(String subType) {
		this.subType = subType;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getClientType() {
		return clientType;
	}

	public void setClientType(String clientType) {
		this.clientType = clientType;
	}

	public String getCallDesc() {
		return callDesc;
	}

	public void setCallDesc(String callDesc) {
		this.callDesc = callDesc;
	}

	public String getCallSourceRef() {
		return callSourceRef;
	}

	public void setCallSourceRef(String callSourceRef) {
		this.callSourceRef = callSourceRef;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	@Override
	public String toString() {
		return "ExportcallClosure [contractNo=" + contractNo + ", appNo=" + appNo + ", custType=" + custType
				+ ", custId=" + custId + ", agentId=" + agentId + ", tracker=" + tracker + ", category=" + category
				+ ", masterCallType=" + masterCallType + ", callType=" + callType + ", subType=" + subType + ", city="
				+ city + ", location=" + location + ", clientType=" + clientType + ", callDesc=" + callDesc
				+ ", callSource=" + callSource + ", callSourceRef=" + callSourceRef + ", firstName=" + firstName
				+ ", lastName=" + lastName + "]";
	}
 
	
	public ExportcallClosure(String contractNo, String appNo, String custType, String custId, String agentId,
			String tracker, String category, String masterCallType, String callType, String subType, String city,
			String location, String clientType, String callDesc, String callSource, String callSourceRef,
			String firstName, String lastName) {
	 	this.contractNo = contractNo;
		this.appNo = appNo;
		this.custType = custType;
		this.custId = custId;
		this.agentId = agentId;
		this.tracker = tracker;
		this.category = category;
		this.masterCallType = masterCallType;
		this.callType = callType;
		this.subType = subType;
		this.city = city;
		this.location = location;
		this.clientType = clientType;
		this.callDesc = callDesc;
		this.callSource = callSource;
		this.callSourceRef = callSourceRef;
		this.firstName = firstName;
		this.lastName = lastName;
	}
 
	 

	
	
	
}
