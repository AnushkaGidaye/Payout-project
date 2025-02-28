package com.prodata.Payoutprocess.model;

public class BaseFileModel {

	String authDate, reqno, payamt, reqnType, chdrnum, ttmprcno, custName, cnttype, pymtsurc1, descr, utrNo,
			disbursalDate, statusDecision, remarks, status, finalRemark,ownership;

	public String getOwnership() {
		return ownership;
	}

	public void setOwnership(String ownership) {
		this.ownership = ownership;
	}

	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getReqno() {
		return reqno;
	}

	public void setReqno(String reqno) {
		this.reqno = reqno;
	}

	public String getPayamt() {
		return payamt;
	}

	public void setPayamt(String payamt) {
		this.payamt = payamt;
	}

	public String getReqnType() {
		return reqnType;
	}

	public void setReqnType(String reqnType) {
		this.reqnType = reqnType;
	}

	public String getChdrnum() {
		return chdrnum;
	}

	public void setChdrnum(String chdrnum) {
		this.chdrnum = chdrnum;
	}

	public String getTtmprcno() {
		return ttmprcno;
	}

	public void setTtmprcno(String ttmprcno) {
		this.ttmprcno = ttmprcno;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCnttype() {
		return cnttype;
	}

	public void setCnttype(String cnttype) {
		this.cnttype = cnttype;
	}

	public String getPymtsurc1() {
		return pymtsurc1;
	}

	public void setPymtsurc1(String pymtsurc1) {
		this.pymtsurc1 = pymtsurc1;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getUtrNo() {
		return utrNo;
	}

	public void setUtrNo(String utrNo) {
		this.utrNo = utrNo;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getStatusDecision() {
		return statusDecision;
	}

	public void setStatusDecision(String statusDecision) {
		this.statusDecision = statusDecision;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
	}

	@Override
	public String toString() {
		return "BaseFileModel [authDate=" + authDate + ", reqno=" + reqno + ", payamt=" + payamt + ", reqnType="
				+ reqnType + ", chdrnum=" + chdrnum + ", ttmprcno=" + ttmprcno + ", custName=" + custName + ", cnttype="
				+ cnttype + ", pymtsurc1=" + pymtsurc1 + ", descr=" + descr + ", utrNo=" + utrNo + ", disbursalDate="
				+ disbursalDate + ", statusDecision=" + statusDecision + ", remarks=" + remarks + ", status=" + status
				+ ", finalRemark=" + finalRemark + ", ownership=" + ownership + "]";
	}

	
	public BaseFileModel(String authDate, String reqno, String payamt, String reqnType, String chdrnum, String ttmprcno,
			String custName, String cnttype, String pymtsurc1, String descr, String utrNo, String disbursalDate,
			String statusDecision, String remarks, String status, String finalRemark, String ownership) {
		super();
		this.authDate = authDate;
		this.reqno = reqno;
		this.payamt = payamt;
		this.reqnType = reqnType;
		this.chdrnum = chdrnum;
		this.ttmprcno = ttmprcno;
		this.custName = custName;
		this.cnttype = cnttype;
		this.pymtsurc1 = pymtsurc1;
		this.descr = descr;
		this.utrNo = utrNo;
		this.disbursalDate = disbursalDate;
		this.statusDecision = statusDecision;
		this.remarks = remarks;
		this.status = status;
		this.finalRemark = finalRemark;
		this.ownership = ownership;
	}

	public BaseFileModel() {
		super();
		// TODO Auto-generated constructor stub
	}

}
