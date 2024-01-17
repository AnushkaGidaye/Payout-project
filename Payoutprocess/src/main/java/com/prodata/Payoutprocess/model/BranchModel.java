package com.prodata.Payoutprocess.model;

public class BranchModel {

	
	String callid,policyNo,callSource,location1,recvDate,remark,subtype,Days,state,ageing,spoc,eleven,two;

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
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

	public String getRecvDate() {
		return recvDate;
	}

	public void setRecvDate(String recvDate) {
		this.recvDate = recvDate;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getDays() {
		return Days;
	}

	public void setDays(String days) {
		Days = days;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getSpoc() {
		return spoc;
	}

	public void setSpoc(String spoc) {
		this.spoc = spoc;
	}

	public String getEleven() {
		return eleven;
	}

	public void setEleven(String eleven) {
		this.eleven = eleven;
	}

	public String getTwo() {
		return two;
	}

	public void setTwo(String two) {
		this.two = two;
	}
	
	
	@Override
	public String toString() {
		return "BranchModel [callid=" + callid + ", policyNo=" + policyNo + ", callSource=" + callSource
				+ ", location1=" + location1 + ", recvDate=" + recvDate + ", remark=" + remark + ", subtype=" + subtype
				+ ", Days=" + Days + ", state=" + state + ", ageing=" + ageing + ", spoc=" + spoc + ", eleven=" + eleven
				+ ", two=" + two + "]";
	}

	/**
	 * @param callid
	 * @param policyNo
	 * @param location1
	 * @param remark
	 * @param subtype
	 * @param days
	 * @param state
	 * @param ageing
	 * @param spoc
	 * @param eleven
	 * @param two
	 */
	public BranchModel(String subtype, String callid, String policyNo, String location1, String state,  String days,
			String ageing,  String remark,
			 String spoc, String eleven, String two) {
 		this.subtype = subtype;
		this.callid = callid;
		this.policyNo = policyNo;
		this.location1 = location1;
		this.state = state;
		Days = days;
		this.ageing = ageing;
		this.remark = remark;
		this.spoc = spoc;
		this.eleven = eleven;
		this.two = two;
	}
	
	
  
	/**
	 * @param callid
	 * @param policyNo
	 * @param location1
	 * @param remark
	 * @param subtype
	 * @param days
	 * @param state
	 * @param ageing
	 */
	 

	/**
	 * @param callid
	 * @param policyNo
	 * @param location1
	 * @param subtype
	 * @param days
	 * @param state
	 * @param ageing
	 * @param spoc
	 * @param eleven
	 * @param two
	 */
 
	
	
	
}
