package com.prodata.Payoutprocess.model;

public class ExportSruMasterfile {

	String mailrecdate, aging, productcode, subtype, callid, policyno, clientid, clientname, paymentreason, gltype,
			finalamt, bankaccno, ifsc, nmcode, mode, onersstatus, remarks, assigneeRemark, prn, holdreason, hold_callId,
			utrn, lotNumber, assignmentDate, appno, rcvdby, name, disbursaldate, eftReqson, authorize;

	public ExportSruMasterfile(String mailrecdate, String assignmentDate, String aging, String appno, String lotNumber,
			String rcvdby, String productcode, String subtype, String callid, String policyno, String clientid,
			String clientname, String paymentreason, String gltype, String finalamt, String bankaccno, String ifsc,
			String nmcode, String mode, String onersstatus, String remarks, String assigneeRemark, String prn,
			String holdreason, String hold_callId, String name, String disbursaldate, String eftReqson,
			String authorize) {
		super();
		this.mailrecdate = mailrecdate;
		this.assignmentDate = assignmentDate;
		this.aging = aging;
		this.appno = appno;
		this.lotNumber = lotNumber;
		this.rcvdby = rcvdby;
		this.productcode = productcode;
		this.subtype = subtype;
		this.callid = callid;
		this.policyno = policyno;
		this.clientid = clientid;
		this.clientname = clientname;
		this.paymentreason = paymentreason;
		this.gltype = gltype;
		this.finalamt = finalamt;
		this.bankaccno = bankaccno;
		this.ifsc = ifsc;
		this.nmcode = nmcode;
		this.mode = mode;
		this.onersstatus = onersstatus;
		this.remarks = remarks;
		this.assigneeRemark = assigneeRemark;
		this.prn = prn;
		this.holdreason = holdreason;
		this.hold_callId = hold_callId;
//		this.utrn = utrn;
		this.name = name;
		this.disbursaldate = disbursaldate;
		this.eftReqson = eftReqson;
		this.authorize = authorize;

	}

	public String getMailrecdate() {
		return mailrecdate;
	}

	public void setMailrecdate(String mailrecdate) {
		this.mailrecdate = mailrecdate;
	}

	public String getAging() {
		return aging;
	}

	public void setAging(String aging) {
		this.aging = aging;
	}

	public String getProductcode() {
		return productcode;
	}

	public void setProductcode(String productcode) {
		this.productcode = productcode;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getClientid() {
		return clientid;
	}

	public void setClientid(String clientid) {
		this.clientid = clientid;
	}

	public String getClientname() {
		return clientname;
	}

	public void setClientname(String clientname) {
		this.clientname = clientname;
	}

	public String getPaymentreason() {
		return paymentreason;
	}

	public void setPaymentreason(String paymentreason) {
		this.paymentreason = paymentreason;
	}

	public String getGltype() {
		return gltype;
	}

	public void setGltype(String gltype) {
		this.gltype = gltype;
	}

	public String getFinalamt() {
		return finalamt;
	}

	public void setFinalamt(String finalamt) {
		this.finalamt = finalamt;
	}

	public String getBankaccno() {
		return bankaccno;
	}

	public void setBankaccno(String bankaccno) {
		this.bankaccno = bankaccno;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getNmcode() {
		return nmcode;
	}

	public void setNmcode(String nmcode) {
		this.nmcode = nmcode;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getOnersstatus() {
		return onersstatus;
	}

	public void setOnersstatus(String onersstatus) {
		this.onersstatus = onersstatus;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getAssigneeRemark() {
		return assigneeRemark;
	}

	public void setAssigneeRemark(String assigneeRemark) {
		this.assigneeRemark = assigneeRemark;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getHoldreason() {
		return holdreason;
	}

	public void setHoldreason(String holdreason) {
		this.holdreason = holdreason;
	}

	public String getHold_callId() {
		return hold_callId;
	}

	public void setHold_callId(String hold_callId) {
		this.hold_callId = hold_callId;
	}

	public String getUtrn() {
		return utrn;
	}

	public void setUtrn(String utrn) {
		this.utrn = utrn;
	}

	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getAssignmentDate() {
		return assignmentDate;
	}

	public void setAssignmentDate(String assignmentDate) {
		this.assignmentDate = assignmentDate;
	}

	public String getAppno() {
		return appno;
	}

	public void setAppno(String appno) {
		this.appno = appno;
	}

	public String getRcvdby() {
		return rcvdby;
	}

	public void setRcvdby(String rcvdby) {
		this.rcvdby = rcvdby;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDisbursaldate() {
		return disbursaldate;
	}

	public void setDisbursaldate(String disbursaldate) {
		this.disbursaldate = disbursaldate;
	}

	public String getEftReqson() {
		return eftReqson;
	}

	public void setEftReqson(String eftReqson) {
		this.eftReqson = eftReqson;
	}

	public String getAuthorize() {
		return authorize;
	}

	public void setAuthorize(String authorize) {
		this.authorize = authorize;
	}

	@Override
	public String toString() {
		return "ExportSruMasterfile [mailrecdate=" + mailrecdate + ", aging=" + aging + ", productcode=" + productcode
				+ ", subtype=" + subtype + ", callid=" + callid + ", policyno=" + policyno + ", clientid=" + clientid
				+ ", clientname=" + clientname + ", paymentreason=" + paymentreason + ", gltype=" + gltype
				+ ", finalamt=" + finalamt + ", bankaccno=" + bankaccno + ", ifsc=" + ifsc + ", nmcode=" + nmcode
				+ ", mode=" + mode + ", onersstatus=" + onersstatus + ", remarks=" + remarks + ", assigneeRemark="
				+ assigneeRemark + ", prn=" + prn + ", holdreason=" + holdreason + ", hold_callId=" + hold_callId
				+ ", utrn=" + utrn + ", lotNumber=" + lotNumber + ", assignmentDate=" + assignmentDate + ", appno="
				+ appno + ", rcvdby=" + rcvdby + ", name=" + name + ", disbursaldate=" + disbursaldate + ", eftReqson="
				+ eftReqson + ", authorize=" + authorize + "]";
	}

}
