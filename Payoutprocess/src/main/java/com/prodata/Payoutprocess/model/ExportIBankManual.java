package com.prodata.Payoutprocess.model;

public class ExportIBankManual {

	String beneficiaryname, amount, paymentdate, beneadd, beneficiaryaccno, ifsccode, debitaccno, oca, addrefno,
			debitnarration;

	public ExportIBankManual() {

	}

	public ExportIBankManual(String beneficiaryname, String amount, String paymentdate, String beneadd,
			String beneficiaryaccno, String ifsccode, String debitaccno, String oca, String addrefno,
			String debitnarration) {
		super();
		this.beneficiaryname = beneficiaryname;
		this.amount = amount;
		this.paymentdate = paymentdate;
		this.beneadd = beneadd;
		this.beneficiaryaccno = beneficiaryaccno;
		this.ifsccode = ifsccode;
		this.debitaccno = debitaccno;
		this.oca = oca;
		this.addrefno = addrefno;
		this.debitnarration = debitnarration;
	}

	public String getBeneficiaryname() {
		return beneficiaryname;
	}

	public void setBeneficiaryname(String beneficiaryname) {
		this.beneficiaryname = beneficiaryname;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getPaymentdate() {
		return paymentdate;
	}

	public void setPaymentdate(String paymentdate) {
		this.paymentdate = paymentdate;
	}

	public String getBeneadd() {
		return beneadd;
	}

	public void setBeneadd(String beneadd) {
		this.beneadd = beneadd;
	}

	public String getBeneficiaryaccno() {
		return beneficiaryaccno;
	}

	public void setBeneficiaryaccno(String beneficiaryaccno) {
		this.beneficiaryaccno = beneficiaryaccno;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getDebitaccno() {
		return debitaccno;
	}

	public void setDebitaccno(String debitaccno) {
		this.debitaccno = debitaccno;
	}

	public String getOca() {
		return oca;
	}

	public void setOca(String oca) {
		this.oca = oca;
	}

	public String getAddrefno() {
		return addrefno;
	}

	public void setAddrefno(String addrefno) {
		this.addrefno = addrefno;
	}

	public String getDebitnarration() {
		return debitnarration;
	}

	public void setDebitnarration(String debitnarration) {
		this.debitnarration = debitnarration;
	}

	@Override
	public String toString() {
		return "Export_Ibankmanual [beneficiaryname=" + beneficiaryname + ", amount=" + amount + ", paymentdate="
				+ paymentdate + ", beneadd=" + beneadd + ", beneficiaryaccno=" + beneficiaryaccno + ", ifsccode="
				+ ifsccode + ", debitaccno=" + debitaccno + ", oca=" + oca + ", addrefno=" + addrefno
				+ ", debitnarration=" + debitnarration + "]";
	}

}
