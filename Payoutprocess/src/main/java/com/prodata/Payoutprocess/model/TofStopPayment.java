package com.prodata.Payoutprocess.model;

public class TofStopPayment {

	String date, tofcase, prnno, chqamt, chqdate,cheque,status,status1,nameofcustomer,policyno,typed,callid,clarifications;

	public TofStopPayment(String date, String tofcase, String prnno, String chqamt, String chqdate, String cheque,
			String status, String status1, String nameofcustomer, String policyno, String typed, String callid,
			String clarifications) {
		super();
		this.date = date;
		this.tofcase = tofcase;
		this.prnno = prnno;
		this.chqamt = chqamt;
		this.chqdate = chqdate;
		this.cheque = cheque;
		this.status = status;
		this.status1 = status1;
		this.nameofcustomer = nameofcustomer;
		this.policyno = policyno;
		this.typed = typed;
		this.callid = callid;
		this.clarifications = clarifications;
	}

	public TofStopPayment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTofcase() {
		return tofcase;
	}

	public void setTofcase(String tofcase) {
		this.tofcase = tofcase;
	}

	public String getPrnno() {
		return prnno;
	}

	public void setPrnno(String prnno) {
		this.prnno = prnno;
	}

	public String getChqamt() {
		return chqamt;
	}

	public void setChqamt(String chqamt) {
		this.chqamt = chqamt;
	}

	public String getChqdate() {
		return chqdate;
	}

	public void setChqdate(String chqdate) {
		this.chqdate = chqdate;
	}

	public String getCheque() {
		return cheque;
	}

	public void setCheque(String cheque) {
		this.cheque = cheque;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatus1() {
		return status1;
	}

	public void setStatus1(String status1) {
		this.status1 = status1;
	}

	public String getNameofcustomer() {
		return nameofcustomer;
	}

	public void setNameofcustomer(String nameofcustomer) {
		this.nameofcustomer = nameofcustomer;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getTyped() {
		return typed;
	}

	public void setTyped(String typed) {
		this.typed = typed;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getClarifications() {
		return clarifications;
	}

	public void setClarifications(String clarifications) {
		this.clarifications = clarifications;
	}

	@Override
	public String toString() {
		return "TofStopPayment [date=" + date + ", tofcase=" + tofcase + ", prnno=" + prnno + ", chqamt=" + chqamt
				+ ", chqdate=" + chqdate + ", cheque=" + cheque + ", status=" + status + ", status1=" + status1
				+ ", nameofcustomer=" + nameofcustomer + ", policyno=" + policyno + ", typed=" + typed + ", callid="
				+ callid + ", clarifications=" + clarifications + "]";
	}
	
	
	
}
