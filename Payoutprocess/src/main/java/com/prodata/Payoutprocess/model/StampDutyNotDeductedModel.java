package com.prodata.Payoutprocess.model;

public class StampDutyNotDeductedModel {
	
	String clntNum,reqnNo,cheqNo,reqnType,chdrNum,ttmprcNo,cntType,sduty,pymtsurc,descr,areacdemv;

	public String getClntNum() {
		return clntNum;
	}

	public void setClntNum(String clntNum) {
		this.clntNum = clntNum;
	}

	public String getReqnNo() {
		return reqnNo;
	}

	public void setReqnNo(String reqnNo) {
		this.reqnNo = reqnNo;
	}

	public String getCheqNo() {
		return cheqNo;
	}

	public void setCheqNo(String cheqNo) {
		this.cheqNo = cheqNo;
	}

	public String getReqnType() {
		return reqnType;
	}

	public void setReqnType(String reqnType) {
		this.reqnType = reqnType;
	}

	public String getChdrNum() {
		return chdrNum;
	}

	public void setChdrNum(String chdrNum) {
		this.chdrNum = chdrNum;
	}

	public String getTtmprcNo() {
		return ttmprcNo;
	}

	public void setTtmprcNo(String ttmprcNo) {
		this.ttmprcNo = ttmprcNo;
	}

	public String getCntType() {
		return cntType;
	}

	public void setCntType(String cntType) {
		this.cntType = cntType;
	}

	public String getSduty() {
		return sduty;
	}

	public void setSduty(String sduty) {
		this.sduty = sduty;
	}

	public String getPymtsurc() {
		return pymtsurc;
	}

	public void setPymtsurc(String pymtsurc) {
		this.pymtsurc = pymtsurc;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getAreacdemv() {
		return areacdemv;
	}

	public void setAreacdemv(String areacdemv) {
		this.areacdemv = areacdemv;
	}

	@Override
	public String toString() {
		return "StampDutyNotDeductedModel [clntNum=" + clntNum + ", reqnNo=" + reqnNo + ", cheqNo=" + cheqNo
				+ ", reqnType=" + reqnType + ", chdrNum=" + chdrNum + ", ttmprcNo=" + ttmprcNo + ", cntType=" + cntType
				+ ", sduty=" + sduty + ", pymtsurc=" + pymtsurc + ", descr=" + descr + ", areacdemv=" + areacdemv + "]";
	}

	public StampDutyNotDeductedModel(String clntNum, String reqnNo, String cheqNo, String reqnType, String chdrNum,
			String ttmprcNo, String cntType, String sduty, String pymtsurc, String descr, String areacdemv) {
		super();
		this.clntNum = clntNum;
		this.reqnNo = reqnNo;
		this.cheqNo = cheqNo;
		this.reqnType = reqnType;
		this.chdrNum = chdrNum;
		this.ttmprcNo = ttmprcNo;
		this.cntType = cntType;
		this.sduty = sduty;
		this.pymtsurc = pymtsurc;
		this.descr = descr;
		this.areacdemv = areacdemv;
	}

	public StampDutyNotDeductedModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
