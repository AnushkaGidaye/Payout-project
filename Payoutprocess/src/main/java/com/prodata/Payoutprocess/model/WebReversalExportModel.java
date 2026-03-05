package com.prodata.Payoutprocess.model;

public class WebReversalExportModel {

	String prnno,disbursalflag,authcode,chequetype,remarks;

	public WebReversalExportModel(String prnno, String disbursalflag, String authcode, String chequetype,
			String remarks) {
		super();
		this.prnno = prnno;
		this.disbursalflag = disbursalflag;
		this.authcode = authcode;
		this.chequetype = chequetype;
		this.remarks = remarks;
	}

	public String getPrnno() {
		return prnno;
	}

	public void setPrnno(String prnno) {
		this.prnno = prnno;
	}

	public String getDisbursalflag() {
		return disbursalflag;
	}

	public void setDisbursalflag(String disbursalflag) {
		this.disbursalflag = disbursalflag;
	}

	public String getAuthcode() {
		return authcode;
	}

	public void setAuthcode(String authcode) {
		this.authcode = authcode;
	}

	public String getChequetype() {
		return chequetype;
	}

	public void setChequetype(String chequetype) {
		this.chequetype = chequetype;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	
	@Override
	public String toString() {
		return "WebReversalExportModel [prnno=" + prnno + ", disbursalflag=" + disbursalflag + ", authcode=" + authcode
				+ ", chequetype=" + chequetype + ", remarks=" + remarks + "]";
	}
	
	
}
