package com.prodata.Payoutprocess.model;

public class TofHoldModel {

	String contractNo, tofCallId, callId, holdDate, tillDate, ageing, source, callType, subType,
	recvBy, callDesc, ownership, department,status,remark;
	
	
	
	

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getTofCallId() {
		return tofCallId;
	}

	public void setTofCallId(String tofCallId) {
		this.tofCallId = tofCallId;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getHoldDate() {
		return holdDate;
	}

	public void setHoldDate(String holdDate) {
		this.holdDate = holdDate;
	}

	public String getTillDate() {
		return tillDate;
	}

	public void setTillDate(String tillDate) {
		this.tillDate = tillDate;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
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

	public String getRecvBy() {
		return recvBy;
	}

	public void setRecvBy(String recvBy) {
		this.recvBy = recvBy;
	}

	public String getCallDesc() {
		return callDesc;
	}

	public void setCallDesc(String callDesc) {
		this.callDesc = callDesc;
	}

	public String getOwnership() {
		return ownership;
	}

	public void setOwnership(String ownership) {
		this.ownership = ownership;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public TofHoldModel(String contractNo, String tofCallId, String callId, String holdDate, String tillDate,
			String ageing, String source, String callType, String subType, String recvBy, String callDesc,
			String ownership, String department) {
		super();
		this.contractNo = contractNo;
		this.tofCallId = tofCallId;
		this.callId = callId;
		this.holdDate = holdDate;
		this.tillDate = tillDate;
		this.ageing = ageing;
		this.source = source;
		this.callType = callType;
		this.subType = subType;
		this.recvBy = recvBy;
		this.callDesc = callDesc;
		this.ownership = ownership;
		this.department = department;
	}



	@Override
	public String toString() {
		return "TofHoldModel [contractNo=" + contractNo + ", tofCallId=" + tofCallId + ", callId=" + callId
				+ ", holdDate=" + holdDate + ", tillDate=" + tillDate + ", ageing=" + ageing + ", source=" + source
				+ ", callType=" + callType + ", subType=" + subType + ", recvBy=" + recvBy + ", callDesc=" + callDesc
				+ ", ownership=" + ownership + ", department=" + department + ", status=" + status + ", remark="
				+ remark + "]";
	}

	public TofHoldModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TofHoldModel( String tofCallId,String contractNo,String source, String department, String subType,String callId,
			String status,String remark ) {
		super();
        this.tofCallId = tofCallId;
        this.contractNo = contractNo;
		this.source = source;
		this.department = department;
		this.subType = subType;
        this.callId = callId;
		this.status = status;
		this.remark = remark;
	}
	
	
	
	
	
	
	
	

}
