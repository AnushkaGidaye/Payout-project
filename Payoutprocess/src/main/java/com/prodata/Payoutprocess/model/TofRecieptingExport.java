package com.prodata.Payoutprocess.model;

public class TofRecieptingExport {
	
	String bankcode,paymenttype,clientno,sacscode1,sasstype1,contractno,amount1,sacscode2,sacstype2,applicationno,amount2,callid,approvercode;

	
	
	public TofRecieptingExport(String bankcode, String paymenttype, String clientno, String sacscode1, String sasstype1,
			String contractno, String amount1, String sacscode2, String sacstype2, String applicationno, String amount2,
			String callid, String approvercode) {
		super();
		this.bankcode = bankcode;
		this.paymenttype = paymenttype;
		this.clientno = clientno;
		this.sacscode1 = sacscode1;
		this.sasstype1 = sasstype1;
		this.contractno = contractno;
		this.amount1 = amount1;
		this.sacscode2 = sacscode2;
		this.sacstype2 = sacstype2;
		this.applicationno = applicationno;
		this.amount2 = amount2;
		this.callid = callid;
		this.approvercode = approvercode;
	}

	
	public TofRecieptingExport() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getBankcode() {
		return bankcode;
	}

	public void setBankcode(String bankcode) {
		this.bankcode = bankcode;
	}

	public String getPaymenttype() {
		return paymenttype;
	}

	public void setPaymenttype(String paymenttype) {
		this.paymenttype = paymenttype;
	}

	public String getClientno() {
		return clientno;
	}

	public void setClientno(String clientno) {
		this.clientno = clientno;
	}

	public String getSacscode1() {
		return sacscode1;
	}

	public void setSacscode1(String sacscode1) {
		this.sacscode1 = sacscode1;
	}

	public String getSasstype1() {
		return sasstype1;
	}

	public void setSasstype1(String sasstype1) {
		this.sasstype1 = sasstype1;
	}

	public String getContractno() {
		return contractno;
	}

	public void setContractno(String contractno) {
		this.contractno = contractno;
	}

	public String getAmount1() {
		return amount1;
	}

	public void setAmount1(String amount1) {
		this.amount1 = amount1;
	}

	public String getSacscode2() {
		return sacscode2;
	}

	public void setSacscode2(String sacscode2) {
		this.sacscode2 = sacscode2;
	}

	public String getSacstype2() {
		return sacstype2;
	}

	public void setSacstype2(String sacstype2) {
		this.sacstype2 = sacstype2;
	}

	public String getApplicationno() {
		return applicationno;
	}

	public void setApplicationno(String applicationno) {
		this.applicationno = applicationno;
	}

	public String getAmount2() {
		return amount2;
	}

	public void setAmount2(String amount2) {
		this.amount2 = amount2;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getApprovercode() {
		return approvercode;
	}

	public void setApprovercode(String approvercode) {
		this.approvercode = approvercode;
	}


	@Override
	public String toString() {
		return "TofRecieptingExport [bankcode=" + bankcode + ", paymenttype=" + paymenttype + ", clientno=" + clientno
				+ ", sacscode1=" + sacscode1 + ", sasstype1=" + sasstype1 + ", contractno=" + contractno + ", amount1="
				+ amount1 + ", sacscode2=" + sacscode2 + ", sacstype2=" + sacstype2 + ", applicationno=" + applicationno
				+ ", amount2=" + amount2 + ", callid=" + callid + ", approvercode=" + approvercode + "]";
	}

	
	
}
