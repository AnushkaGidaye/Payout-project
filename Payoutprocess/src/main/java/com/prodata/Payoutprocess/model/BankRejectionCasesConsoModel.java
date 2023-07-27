package com.prodata.Payoutprocess.model;

public class BankRejectionCasesConsoModel {

	String receivedDate, date, beneficiryName, amount, utrNo, modeOfPay, status, batchNo, paymentRefNo,
			userCreditReferenc, count, prn,bankrejectioncasesreconremarks, bankrejectionflag;

	public String getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getBeneficiryName() {
		return beneficiryName;
	}

	public void setBeneficiryName(String beneficiryName) {
		this.beneficiryName = beneficiryName;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getUtrNo() {
		return utrNo;
	}

	public void setUtrNo(String utrNo) {
		this.utrNo = utrNo;
	}

	public String getModeOfPay() {
		return modeOfPay;
	}

	public void setModeOfPay(String modeOfPay) {
		this.modeOfPay = modeOfPay;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getPaymentRefNo() {
		return paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getUserCreditReferenc() {
		return userCreditReferenc;
	}

	public void setUserCreditReferenc(String userCreditReferenc) {
		this.userCreditReferenc = userCreditReferenc;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}
     
	
	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getBankrejectioncasesreconremarks() {
		return bankrejectioncasesreconremarks;
	}

	public void setBankrejectioncasesreconremarks(String bankrejectioncasesreconremarks) {
		this.bankrejectioncasesreconremarks = bankrejectioncasesreconremarks;
	}

	public String getBankrejectionflag() {
		return bankrejectionflag;
	}

	public void setBankrejectionflag(String bankrejectionflag) {
		this.bankrejectionflag = bankrejectionflag;
	}

	

	@Override
	public String toString() {
		return "BankRejectionCasesConsoModel [receivedDate=" + receivedDate + ", date=" + date + ", beneficiryName="
				+ beneficiryName + ", amount=" + amount + ", utrNo=" + utrNo + ", modeOfPay=" + modeOfPay + ", status="
				+ status + ", batchNo=" + batchNo + ", paymentRefNo=" + paymentRefNo + ", userCreditReferenc="
				+ userCreditReferenc + ", count=" + count + ", prn=" + prn + ", bankrejectioncasesreconremarks="
				+ bankrejectioncasesreconremarks + ", bankrejectionflag=" + bankrejectionflag + "]";
	}

	public BankRejectionCasesConsoModel(String receivedDate, String date, String beneficiryName, String amount,
			String utrNo, String modeOfPay, String status, String batchNo, String paymentRefNo,
			String userCreditReferenc ,String count,String prn,String bankrejectioncasesreconremarks, String bankrejectionflag) {
		super();
		this.receivedDate = receivedDate;
		this.date = date;
		this.beneficiryName = beneficiryName;
		this.amount = amount;
		this.utrNo = utrNo;
		this.modeOfPay = modeOfPay;
		this.status = status;
		this.batchNo = batchNo;
		this.paymentRefNo = paymentRefNo;
		this.userCreditReferenc = userCreditReferenc;
		this.count = count;
		this.prn = prn;
		this.bankrejectioncasesreconremarks = bankrejectioncasesreconremarks;
		this.bankrejectionflag = bankrejectionflag;
		
	}
     public BankRejectionCasesConsoModel() {
		super();

	}

}
