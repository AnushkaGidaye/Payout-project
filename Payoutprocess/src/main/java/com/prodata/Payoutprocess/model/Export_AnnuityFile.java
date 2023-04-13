package com.prodata.Payoutprocess.model;

public class Export_AnnuityFile {

	String chdrnum, repnum, applicationno, regpayfreq, nextpaydate, duedate, calldesc, recvd, mandaterefno, reqntype,
			effectivedate, bankacc, bankaccno, mandatestatus, ifsc, mergerifsc, deathdate, customerclientnumber,
			custfullname, rs1name, remarkoners, remark;

	public Export_AnnuityFile() {

	}

	public Export_AnnuityFile(String chdrnum, String repnum, String applicationno, String regpayfreq, String nextpaydate,
			String duedate, String calldesc, String recvd, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsc, String mergerifsc, String deathdate,
			String customerclientnumber, String custfullname, String rs1name, String remarkoners, String remark) {
		super();
		this.chdrnum = chdrnum;
		this.repnum = repnum;
		this.applicationno = applicationno;
		this.regpayfreq = regpayfreq;
		this.nextpaydate = nextpaydate;
		this.duedate = duedate;
		this.calldesc = calldesc;
		this.recvd = recvd;
		this.mandaterefno = mandaterefno;
		this.reqntype = reqntype;
		this.effectivedate = effectivedate;
		this.bankacc = bankacc;
		this.bankaccno = bankaccno;
		this.mandatestatus = mandatestatus;
		this.ifsc = ifsc;
		this.mergerifsc = mergerifsc;
		this.deathdate = deathdate;
		this.customerclientnumber = customerclientnumber;
		this.custfullname = custfullname;
		this.rs1name = rs1name;
		this.remarkoners = remarkoners;
		this.remark = remark;
	}

	public String getChdrnum() {
		return chdrnum;
	}

	public void setChdrnum(String chdrnum) {
		this.chdrnum = chdrnum;
	}

	public String getRepnum() {
		return repnum;
	}

	public void setRepnum(String repnum) {
		this.repnum = repnum;
	}

	public String getApplicationno() {
		return applicationno;
	}

	public void setApplicationno(String applicationno) {
		this.applicationno = applicationno;
	}

	public String getRegpayfreq() {
		return regpayfreq;
	}

	public void setRegpayfreq(String regpayfreq) {
		this.regpayfreq = regpayfreq;
	}

	public String getNextpaydate() {
		return nextpaydate;
	}

	public void setNextpaydate(String nextpaydate) {
		this.nextpaydate = nextpaydate;
	}

	public String getDuedate() {
		return duedate;
	}

	public void setDuedate(String duedate) {
		this.duedate = duedate;
	}

	public String getCalldesc() {
		return calldesc;
	}

	public void setCalldesc(String calldesc) {
		this.calldesc = calldesc;
	}

	public String getRecvd() {
		return recvd;
	}

	public void setRecvd(String recvd) {
		this.recvd = recvd;
	}

	public String getMandaterefno() {
		return mandaterefno;
	}

	public void setMandaterefno(String mandaterefno) {
		this.mandaterefno = mandaterefno;
	}

	public String getReqntype() {
		return reqntype;
	}

	public void setReqntype(String reqntype) {
		this.reqntype = reqntype;
	}

	public String getEffectivedate() {
		return effectivedate;
	}

	public void setEffectivedate(String effectivedate) {
		this.effectivedate = effectivedate;
	}

	public String getBankacc() {
		return bankacc;
	}

	public void setBankacc(String bankacc) {
		this.bankacc = bankacc;
	}

	public String getBankaccno() {
		return bankaccno;
	}

	public void setBankaccno(String bankaccno) {
		this.bankaccno = bankaccno;
	}

	public String getMandatestatus() {
		return mandatestatus;
	}

	public void setMandatestatus(String mandatestatus) {
		this.mandatestatus = mandatestatus;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getMergerifsc() {
		return mergerifsc;
	}

	public void setMergerifsc(String mergerifsc) {
		this.mergerifsc = mergerifsc;
	}

	public String getDeathdate() {
		return deathdate;
	}

	public void setDeathdate(String deathdate) {
		this.deathdate = deathdate;
	}

	public String getCustomerclientnumber() {
		return customerclientnumber;
	}

	public void setCustomerclientnumber(String customerclientnumber) {
		this.customerclientnumber = customerclientnumber;
	}

	public String getCustfullname() {
		return custfullname;
	}

	public void setCustfullname(String custfullname) {
		this.custfullname = custfullname;
	}

	public String getRs1name() {
		return rs1name;
	}

	public void setRs1name(String rs1name) {
		this.rs1name = rs1name;
	}

	public String getRemarkoners() {
		return remarkoners;
	}

	public void setRemarkoners(String remarkoners) {
		this.remarkoners = remarkoners;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	public String toString() {
		return "Annuityfilemodel [chdrnum=" + chdrnum + ", repnum=" + repnum + ", applicationno=" + applicationno
				+ ", regpayfreq=" + regpayfreq + ", nextpaydate=" + nextpaydate + ", duedate=" + duedate + ", calldesc="
				+ calldesc + ", recvd=" + recvd + ", mandaterefno=" + mandaterefno + ", reqntype=" + reqntype
				+ ", effectivedate=" + effectivedate + ", bankacc=" + bankacc + ", bankaccno=" + bankaccno
				+ ", mandatestatus=" + mandatestatus + ", ifsc=" + ifsc + ", mergerifsc=" + mergerifsc + ", deathdate="
				+ deathdate + ", customerclientnumber=" + customerclientnumber + ", custfullname=" + custfullname
				+ ", rs1name=" + rs1name + ", remarkoners=" + remarkoners + ", remark=" + remark + "]";
	}

}
