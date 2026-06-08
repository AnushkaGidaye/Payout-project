package com.prodata.Payoutprocess.model;

public class Annuity_EPM_FileExport {

	String paydate, authdate, clntnum, reqnno, payamt, reqntype,
			chdrnum, ttmprcno, sapname, pymtsurc, bankacckey,
			bankdesc, bankkey, ifsc, calldesc,
			recvdDateDateFormat, epmAcc;

	public Annuity_EPM_FileExport() {

	}

	public String getPaydate() {
		return paydate;
	}

	public void setPaydate(String paydate) {
		this.paydate = paydate;
	}

	public String getAuthdate() {
		return authdate;
	}

	public void setAuthdate(String authdate) {
		this.authdate = authdate;
	}

	public String getClntnum() {
		return clntnum;
	}

	public void setClntnum(String clntnum) {
		this.clntnum = clntnum;
	}

	public String getReqnno() {
		return reqnno;
	}

	public void setReqnno(String reqnno) {
		this.reqnno = reqnno;
	}

	public String getPayamt() {
		return payamt;
	}

	public void setPayamt(String payamt) {
		this.payamt = payamt;
	}

	public String getReqntype() {
		return reqntype;
	}

	public void setReqntype(String reqntype) {
		this.reqntype = reqntype;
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

	public String getSapname() {
		return sapname;
	}

	public void setSapname(String sapname) {
		this.sapname = sapname;
	}

	public String getPymtsurc() {
		return pymtsurc;
	}

	public void setPymtsurc(String pymtsurc) {
		this.pymtsurc = pymtsurc;
	}

	public String getBankacckey() {
		return bankacckey;
	}

	public void setBankacckey(String bankacckey) {
		this.bankacckey = bankacckey;
	}

	public String getBankdesc() {
		return bankdesc;
	}

	public void setBankdesc(String bankdesc) {
		this.bankdesc = bankdesc;
	}

	public String getBankkey() {
		return bankkey;
	}

	public void setBankkey(String bankkey) {
		this.bankkey = bankkey;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getCalldesc() {
		return calldesc;
	}

	public void setCalldesc(String calldesc) {
		this.calldesc = calldesc;
	}

	public String getRecvdDateDateFormat() {
		return recvdDateDateFormat;
	}

	public void setRecvdDateDateFormat(String recvdDateDateFormat) {
		this.recvdDateDateFormat = recvdDateDateFormat;
	}

	public String getEpmAcc() {
		return epmAcc;
	}

	public void setEpmAcc(String epmAcc) {
		this.epmAcc = epmAcc;
	}

	public Annuity_EPM_FileExport(String paydate, String authdate, String clntnum,
			String reqnno, String payamt, String reqntype,
			String chdrnum, String ttmprcno, String sapname,
			String pymtsurc, String bankacckey, String bankdesc,
			String bankkey, String ifsc, String calldesc,
			String recvdDateDateFormat, String epmAcc) {

		this.paydate = paydate;
		this.authdate = authdate;
		this.clntnum = clntnum;
		this.reqnno = reqnno;
		this.payamt = payamt;
		this.reqntype = reqntype;
		this.chdrnum = chdrnum;
		this.ttmprcno = ttmprcno;
		this.sapname = sapname;
		this.pymtsurc = pymtsurc;
		this.bankacckey = bankacckey;
		this.bankdesc = bankdesc;
		this.bankkey = bankkey;
		this.ifsc = ifsc;
		this.calldesc = calldesc;
		this.recvdDateDateFormat = recvdDateDateFormat;
		this.epmAcc = epmAcc;
	}

	@Override
	public String toString() {
		return "Export_AnnuityEPMFile [paydate=" + paydate
				+ ", authdate=" + authdate
				+ ", clntnum=" + clntnum
				+ ", reqnno=" + reqnno
				+ ", payamt=" + payamt
				+ ", reqntype=" + reqntype
				+ ", chdrnum=" + chdrnum
				+ ", ttmprcno=" + ttmprcno
				+ ", sapname=" + sapname
				+ ", pymtsurc=" + pymtsurc
				+ ", bankacckey=" + bankacckey
				+ ", bankdesc=" + bankdesc
				+ ", bankkey=" + bankkey
				+ ", ifsc=" + ifsc
				+ ", calldesc=" + calldesc
				+ ", recvdDateDateFormat=" + recvdDateDateFormat
				+ ", epmAcc=" + epmAcc + "]";
	}

}