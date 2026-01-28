package com.prodata.Payoutprocess.model;

public class Export_srufile {

	String mailreceiveddate, assignby, callid, policyno, clientid, name, onersname, productcode, paymentreason,
			paymenttype, finalamount, bankaccountno, ifsc, nmcode, paymentmode, onersstatus, remark, prn, status,
			reason;

	public Export_srufile() {

	}

	public Export_srufile(String mailreceiveddate, String assignby, String callid, String policyno, String clientid,
			String name, String onersname, String productcode, String paymentreason, String paymenttype,
			String finalamount, String bankaccountno, String ifsc, String nmcode, String paymentmode,
			String onersstatus, String remark, String prn, String status, String reason) {
		super();
		this.mailreceiveddate = mailreceiveddate;
		this.assignby = assignby;
		this.callid = callid;
		this.policyno = policyno;
		this.clientid = clientid;
		this.name = name;
		this.onersname = onersname;
		this.productcode = productcode;
		this.paymentreason = paymentreason;
		this.paymenttype = paymenttype;
		this.finalamount = finalamount;
		this.bankaccountno = bankaccountno;
		this.ifsc = ifsc; 
		this.nmcode = nmcode;
		this.paymentmode = paymentmode;
		this.onersstatus = onersstatus;
		this.remark = remark;
		this.prn = prn;
		this.status = status;
		this.reason = reason;
	}

	public String getMailreceiveddate() {
		return mailreceiveddate;
	}

	public void setMailreceiveddate(String mailreceiveddate) {
		this.mailreceiveddate = mailreceiveddate;
	}

	public String getAssignby() {
		return assignby;
	}

	public void setAssignby(String assignby) {
		this.assignby = assignby;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOnersname() {
		return onersname;
	}

	public void setOnersname(String onersname) {
		this.onersname = onersname;
	}

	public String getProductcode() {
		return productcode;
	}

	public void setProductcode(String productcode) {
		this.productcode = productcode;
	}

	public String getPaymentreason() {
		return paymentreason;
	}

	public void setPaymentreason(String paymentreason) {
		this.paymentreason = paymentreason;
	}

	public String getPaymenttype() {
		return paymenttype;
	}

	public void setPaymenttype(String paymenttype) {
		this.paymenttype = paymenttype;
	}

	public String getFinalamount() {
		return finalamount;
	}

	public void setFinalamount(String finalamount) {
		this.finalamount = finalamount;
	}

	public String getBankaccountno() {
		return bankaccountno;
	}

	public void setBankaccountno(String bankaccountno) {
		this.bankaccountno = bankaccountno;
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

	public String getPaymentmode() {
		return paymentmode;
	}

	public void setPaymentmode(String paymentmode) {
		this.paymentmode = paymentmode;
	}

	public String getOnersstatus() {
		return onersstatus;
	}

	public void setOnersstatus(String onersstatus) {
		this.onersstatus = onersstatus;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	@Override
	public String toString() {
		return "Export_srufile [mailreceiveddate=" + mailreceiveddate + ", assignby=" + assignby + ", callid=" + callid
				+ ", policyno=" + policyno + ", clientid=" + clientid + ", name=" + name + ", onersname=" + onersname
				+ ", productcode=" + productcode + ", paymentreason=" + paymentreason + ", paymenttype=" + paymenttype
				+ ", finalamount=" + finalamount + ", bankaccountno=" + bankaccountno + ", ifsc=" + ifsc + ", nmcode="
				+ nmcode + ", paymentmode=" + paymentmode + ", onersstatus=" + onersstatus + ", remark=" + remark
				+ ", prn=" + prn + ", status=" + status + ", reason=" + reason + "]";
	}

}
