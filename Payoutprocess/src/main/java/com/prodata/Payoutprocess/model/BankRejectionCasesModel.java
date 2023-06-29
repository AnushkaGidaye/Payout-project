package com.prodata.Payoutprocess.model;

public class BankRejectionCasesModel {

	String todaysDate, receivedDate, agingTat, date, beneficiryName, Amount, utrNo, modeOfPay, status, batchNo,
			paymentRefNo, userCreditReferenc, prn, remarks, bankRejectionCasesReconRemarks, bankRejectionFlag;

	public String getTodaysDate() {
		return todaysDate;
	}

	public void setTodaysDate(String todaysDate) {
		this.todaysDate = todaysDate;
	}

	public String getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getAgingTat() {
		return agingTat;
	}

	public void setAgingTat(String agingTat) {
		this.agingTat = agingTat;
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
		return Amount;
	}

	public void setAmount(String amount) {
		Amount = amount;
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

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getBankRejectionCasesReconRemarks() {
		return bankRejectionCasesReconRemarks;
	}

	public void setBankRejectionCasesReconRemarks(String bankRejectionCasesReconRemarks) {
		this.bankRejectionCasesReconRemarks = bankRejectionCasesReconRemarks;
	}

	public String getBankRejectionFlag() {
		return bankRejectionFlag;
	}

	public void setBankRejectionFlag(String bankRejectionFlag) {
		this.bankRejectionFlag = bankRejectionFlag;
	}

	@Override
	public String toString() {
		return "BankRejectionCasesModel [todaysDate=" + todaysDate + ", receivedDate=" + receivedDate + ", agingTat="
				+ agingTat + ", date=" + date + ", beneficiryName=" + beneficiryName + ", Amount=" + Amount + ", utrNo="
				+ utrNo + ", modeOfPay=" + modeOfPay + ", status=" + status + ", batchNo=" + batchNo + ", paymentRefNo="
				+ paymentRefNo + ", userCreditReferenc=" + userCreditReferenc + ", prn=" + prn + ", remarks=" + remarks
				+ ", bankRejectionCasesReconRemarks=" + bankRejectionCasesReconRemarks + ", bankRejectionFlag="
				+ bankRejectionFlag + "]";
	}

	public BankRejectionCasesModel(String todaysDate, String receivedDate, String agingTat, String date,
			String beneficiryName, String amount, String utrNo, String modeOfPay, String status, String batchNo,
			String paymentRefNo, String userCreditReferenc, String prn, String remarks,
			String bankRejectionCasesReconRemarks, String bankRejectionFlag) {
		super();
		this.todaysDate = todaysDate;
		this.receivedDate = receivedDate;
		this.agingTat = agingTat;
		this.date = date;
		this.beneficiryName = beneficiryName;
		Amount = amount;
		this.utrNo = utrNo;
		this.modeOfPay = modeOfPay;
		this.status = status;
		this.batchNo = batchNo;
		this.paymentRefNo = paymentRefNo;
		this.userCreditReferenc = userCreditReferenc;
		this.prn = prn;
		this.remarks = remarks;
		this.bankRejectionCasesReconRemarks = bankRejectionCasesReconRemarks;
		this.bankRejectionFlag = bankRejectionFlag;
	}

	public BankRejectionCasesModel() {
		super();

	}

}
