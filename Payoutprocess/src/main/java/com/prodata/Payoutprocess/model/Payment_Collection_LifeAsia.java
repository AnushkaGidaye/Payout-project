package com.prodata.Payoutprocess.model;

public class Payment_Collection_LifeAsia {

	String date, beneName, prn, policyNo, paymentType, micr, bankAccKey, authCode, refundAmt, gateway, applicationNo,
			authCodeDate, boAuthCode, boReceiptDate, boCheqType, boAmt;

	public Payment_Collection_LifeAsia(String date, String beneName, String prn, String policyNo, String paymentType,
			String micr, String bankAccKey, String authCode, String refundAmt, String gateway, String applicationNo,
			String authCodeDate, String boAuthCode, String boReceiptDate, String boCheqType, String boAmt) {
		super();
		this.date = date;
		this.beneName = beneName;
		this.prn = prn;
		this.policyNo = policyNo;
		this.paymentType = paymentType;
		this.micr = micr;
		this.bankAccKey = bankAccKey;
		this.authCode = authCode;
		this.refundAmt = refundAmt;
		this.gateway = gateway;
		this.applicationNo = applicationNo;
		this.authCodeDate = authCodeDate;
		this.boAuthCode = boAuthCode;
		this.boReceiptDate = boReceiptDate;
		this.boCheqType = boCheqType;
		this.boAmt = boAmt;
	}

	public Payment_Collection_LifeAsia() {

	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getBeneName() {
		return beneName;
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getMicr() {
		return micr;
	}

	public void setMicr(String micr) {
		this.micr = micr;
	}

	public String getBankAccKey() {
		return bankAccKey;
	}

	public void setBankAccKey(String bankAccKey) {
		this.bankAccKey = bankAccKey;
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getRefundAmt() {
		return refundAmt;
	}

	public void setRefundAmt(String refundAmt) {
		this.refundAmt = refundAmt;
	}

	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getAuthCodeDate() {
		return authCodeDate;
	}

	public void setAuthCodeDate(String authCodeDate) {
		this.authCodeDate = authCodeDate;
	}

	public String getBoAuthCode() {
		return boAuthCode;
	}

	public void setBoAuthCode(String boAuthCode) {
		this.boAuthCode = boAuthCode;
	}

	public String getBoReceiptDate() {
		return boReceiptDate;
	}

	public void setBoReceiptDate(String boReceiptDate) {
		this.boReceiptDate = boReceiptDate;
	}

	public String getBoCheqType() {
		return boCheqType;
	}

	public void setBoCheqType(String boCheqType) {
		this.boCheqType = boCheqType;
	}

	public String getBoAmt() {
		return boAmt;
	}

	public void setBoAmt(String boAmt) {
		this.boAmt = boAmt;
	}

	@Override
	public String toString() {
		return "Payment_Collection_La [date=" + date + ", beneName=" + beneName + ", prn=" + prn + ", policyNo="
				+ policyNo + ", paymentType=" + paymentType + ", micr=" + micr + ", bankAccKey=" + bankAccKey
				+ ", authCode=" + authCode + ", refundAmt=" + refundAmt + ", gateway=" + gateway + ", applicationNo="
				+ applicationNo + ", authCodeDate=" + authCodeDate + ", boAuthCode=" + boAuthCode + ", boReceiptDate="
				+ boReceiptDate + ", boCheqType=" + boCheqType + ", boAmt=" + boAmt + "]";
	}

}
