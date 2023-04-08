package com.prodata.Payoutprocess.model;

public class ExportFC24 {

	String contractno, modeofpayment, factoryhouse, bankbranchcode, ifsccode, acountno, accounttype, name, amount, type,
			dispatchby, branchname, instructions, gmid, sascode, sastype, clientid, oldprn;

	public ExportFC24() {

	}

	public ExportFC24(String contractno, String modeofpayment, String factoryhouse, String bankbranchcode,
			String ifsccode, String acountno, String accounttype, String name, String amount, String type,
			String dispatchby, String branchname, String instructions, String gmid, String sascode, String sastype,
			String clientid, String oldprn) {
		super();
		this.contractno = contractno;
		this.modeofpayment = modeofpayment;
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
		this.sascode = sascode;
		this.sastype = sastype;
		this.clientid = clientid;
		this.oldprn = oldprn;
	}

	public String getContractno() {
		return contractno;
	}

	public void setContractno(String contractno) {
		this.contractno = contractno;
	}

	public String getModeofpayment() {
		return modeofpayment;
	}

	public void setModeofpayment(String modeofpayment) {
		this.modeofpayment = modeofpayment;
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

	public String getSascode() {
		return sascode;
	}

	public void setSascode(String sascode) {
		this.sascode = sascode;
	}

	public String getSastype() {
		return sastype;
	}

	public void setSastype(String sastype) {
		this.sastype = sastype;
	}

	public String getClientid() {
		return clientid;
	}

	public void setClientid(String clientid) {
		this.clientid = clientid;
	}

	public String getOldprn() {
		return oldprn;
	}

	public void setOldprn(String oldprn) {
		this.oldprn = oldprn;
	}

	@Override
	public String toString() {
		return "Paymandate_FC24 [contractno=" + contractno + ", modeofpayment=" + modeofpayment + ", factoryhouse="
				+ factoryhouse + ", bankbranchcode=" + bankbranchcode + ", ifsccode=" + ifsccode + ", acountno="
				+ acountno + ", accounttype=" + accounttype + ", name=" + name + ", amount=" + amount + ", type=" + type
				+ ", dispatchby=" + dispatchby + ", branchname=" + branchname + ", instructions=" + instructions
				+ ", gmid=" + gmid + ", sascode=" + sascode + ", sastype=" + sastype + ", clientid=" + clientid
				+ ", oldprn=" + oldprn + "]";
	}

}
