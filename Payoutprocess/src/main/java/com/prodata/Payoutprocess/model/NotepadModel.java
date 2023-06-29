package com.prodata.Payoutprocess.model;

public class NotepadModel {

	String beneficiaryName, paymentAmount, paymentDate, payableLocation, printLocation, paytype, beneAddress1,
			beneAddress2, beneAddress3, creditAccNo, ifscCode, debitAccNo, creditnNrration, emailId, prnNo, leiNumber;

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(String paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPayableLocation() {
		return payableLocation;
	}

	public void setPayableLocation(String payableLocation) {
		this.payableLocation = payableLocation;
	}

	public String getPrintLocation() {
		return printLocation;
	}

	public void setPrintLocation(String printLocation) {
		this.printLocation = printLocation;
	}

	public String getPaytype() {
		return paytype;
	}

	public void setPaytype(String paytype) {
		this.paytype = paytype;
	}

	public String getBeneAddress1() {
		return beneAddress1;
	}

	public void setBeneAddress1(String beneAddress1) {
		this.beneAddress1 = beneAddress1;
	}

	public String getBeneAddress2() {
		return beneAddress2;
	}

	public void setBeneAddress2(String beneAddress2) {
		this.beneAddress2 = beneAddress2;
	}

	public String getBeneAddress3() {
		return beneAddress3;
	}

	public void setBeneAddress3(String beneAddress3) {
		this.beneAddress3 = beneAddress3;
	}

	public String getCreditAccNo() {
		return creditAccNo;
	}

	public void setCreditAccNo(String creditAccNo) {
		this.creditAccNo = creditAccNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getDebitAccNo() {
		return debitAccNo;
	}

	public void setDebitAccNo(String debitAccNo) {
		this.debitAccNo = debitAccNo;
	}

	public String getCreditnNrration() {
		return creditnNrration;
	}

	public void setCreditnNrration(String creditnNrration) {
		this.creditnNrration = creditnNrration;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
	}

	public String getLeiNumber() {
		return leiNumber;
	}

	public void setLeiNumber(String leiNumber) {
		this.leiNumber = leiNumber;
	}

	@Override
	public String toString() {
		return "NotepadModel [beneficiaryName=" + beneficiaryName + ", paymentAmount=" + paymentAmount
				+ ", paymentDate=" + paymentDate + ", payableLocation=" + payableLocation + ", printLocation="
				+ printLocation + ", paytype=" + paytype + ", beneAddress1=" + beneAddress1 + ", beneAddress2="
				+ beneAddress2 + ", beneAddress3=" + beneAddress3 + ", creditAccNo=" + creditAccNo + ", ifscCode="
				+ ifscCode + ", debitAccNo=" + debitAccNo + ", creditnNrration=" + creditnNrration + ", emailId="
				+ emailId + ", prnNo=" + prnNo + ", leiNumber=" + leiNumber + "]";
	}

	public NotepadModel(String beneficiaryName, String paymentAmount, String paymentDate, String payableLocation,
			String printLocation, String paytype, String beneAddress1, String beneAddress2, String beneAddress3,
			String creditAccNo, String ifscCode, String debitAccNo, String creditnNrration, String emailId,
			String prnNo, String leiNumber) {
		super();
		this.beneficiaryName = beneficiaryName;
		this.paymentAmount = paymentAmount;
		this.paymentDate = paymentDate;
		this.payableLocation = payableLocation;
		this.printLocation = printLocation;
		this.paytype = paytype;
		this.beneAddress1 = beneAddress1;
		this.beneAddress2 = beneAddress2;
		this.beneAddress3 = beneAddress3;
		this.creditAccNo = creditAccNo;
		this.ifscCode = ifscCode;
		this.debitAccNo = debitAccNo;
		this.creditnNrration = creditnNrration;
		this.emailId = emailId;
		this.prnNo = prnNo;
		this.leiNumber = leiNumber;
	}

	public NotepadModel() {
		super();
		// TODO Auto-generated constructor stub
	}

}
