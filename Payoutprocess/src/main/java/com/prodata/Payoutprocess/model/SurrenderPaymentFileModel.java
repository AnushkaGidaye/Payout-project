package com.prodata.Payoutprocess.model;

public class SurrenderPaymentFileModel {

	String contractno,	modeOfPayment, 	factoryhouse,	bankbranchcode, 	ifsccode, 	acountno,
	accounttype,	name,	amount,	type,	dispatchby,	branchname,	instructions,	gmid,	sasCode, 	sasType, 
	ownerid,	old_prn;



	@Override
	public String toString() {
		return "SurrenderPaymentFileModel [contractno=" + contractno + ", modeOfPayment=" + modeOfPayment
				+ ", factoryhouse=" + factoryhouse + ", bankbranchcode=" + bankbranchcode + ", ifsccode=" + ifsccode
				+ ", acountno=" + acountno + ", accounttype=" + accounttype + ", name=" + name + ", amount=" + amount
				+ ", type=" + type + ", dispatchby=" + dispatchby + ", branchname=" + branchname + ", instructions="
				+ instructions + ", gmid=" + gmid + ", sasCode=" + sasCode + ", sasType=" + sasType + ", ownerid="
				+ ownerid + ", old_prn=" + old_prn + "]";
	}

	public String getContractno() {
		return contractno;
	}

	public void setContractno(String contractno) {
		this.contractno = contractno;
	}

	public String getModeOfPayment() {
		return modeOfPayment;
	}

	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}

	public String getFactoryhouse() {
		return factoryhouse;
	}

	public void setFactoryhouse(String factoryhouse) {
		this.factoryhouse = factoryhouse;
	}

	public String getBankbranchcode() {
		return bankbranchcode;
	}

	public void setBankbranchcode(String bankbranchcode) {
		this.bankbranchcode = bankbranchcode;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getAcountno() {
		return acountno;
	}

	public void setAcountno(String acountno) {
		this.acountno = acountno;
	}

	public String getAccounttype() {
		return accounttype;
	}

	public void setAccounttype(String accounttype) {
		this.accounttype = accounttype;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDispatchby() {
		return dispatchby;
	}

	public void setDispatchby(String dispatchby) {
		this.dispatchby = dispatchby;
	}

	public String getBranchname() {
		return branchname;
	}

	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getGmid() {
		return gmid;
	}

	public void setGmid(String gmid) {
		this.gmid = gmid;
	}

	public String getSasCode() {
		return sasCode;
	}

	public void setSasCode(String sasCode) {
		this.sasCode = sasCode;
	}

	public String getSasType() {
		return sasType;
	}

	public void setSasType(String sasType) {
		this.sasType = sasType;
	}

	public String getOwnerid() {
		return ownerid;
	}

	public void setOwnerid(String ownerid) {
		this.ownerid = ownerid;
	}

	public String getOld_prn() {
		return old_prn;
	}

	public void setOld_prn(String old_prn) {
		this.old_prn = old_prn;
	}

	public SurrenderPaymentFileModel(String contractno, String modeOfPayment, String factoryhouse,
			String bankbranchcode, String ifsccode, String acountno, String accounttype, String name, String amount,
			String type, String dispatchby, String branchname, String instructions, String gmid, String sasCode,
			String sasType, String ownerid, String old_prn) {
		super();
		this.contractno = contractno;
		this.modeOfPayment = modeOfPayment;
		this.factoryhouse = factoryhouse;
		this.bankbranchcode = bankbranchcode;
		this.ifsccode = ifsccode;
		this.acountno = acountno;
		this.accounttype = accounttype;
		this.name = name;
		this.amount = amount;
		this.type = type;
		this.dispatchby = dispatchby;
		this.branchname = branchname;
		this.instructions = instructions;
		this.gmid = gmid;
		this.sasCode = sasCode;
		this.sasType = sasType;
		this.ownerid = ownerid;
		this.old_prn = old_prn;
	}
	
	
}
