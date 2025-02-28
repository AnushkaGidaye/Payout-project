package com.prodata.Payoutprocess.model;

public class LoanDataEntryModel {

	String callid, policyno, applicationno, subtype, CustomerFullName, custid, recvddatedateformat, Holdcallid,
			holdflag, holdDate, holdsubtype, holdowner, location1, holdReason, callsource, sumAssured, stampDuty,
			ContractSuspence_amount, test, Charges, drcode, MasterBankAccount, MasterIFSC, MasterNmCode, assigneeId,
			assigneeName, oldIFSC, newIFSCCode, newNM, mergeIfsc, nmCode,bankName;
	
	

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getNmCode() {
		return nmCode;
	}

	public void setNmCode(String nmCode) {
		this.nmCode = nmCode;
	}

	public String getMergeIfsc() {
		return mergeIfsc;
	}

	public void setMergeIfsc(String mergeIfsc) {
		this.mergeIfsc = mergeIfsc;
	}

	public String getOldIFSC() {
		return oldIFSC;
	}

	public void setOldIFSC(String oldIFSC) {
		this.oldIFSC = oldIFSC;
	}

	public String getNewIFSCCode() {
		return newIFSCCode;
	}

	public void setNewIFSCCode(String newIFSCCode) {
		this.newIFSCCode = newIFSCCode;
	}

	public String getNewNM() {
		return newNM;
	}

	public void setNewNM(String newNM) {
		this.newNM = newNM;
	}

	public String getAssigneeId() {
		return assigneeId;
	}

	public void setAssigneeId(String assigneeId) {
		this.assigneeId = assigneeId;
	}

	public String getAssigneeName() {
		return assigneeName;
	}

	public void setAssigneeName(String assigneeName) {
		this.assigneeName = assigneeName;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getApplicationno() {
		return applicationno;
	}

	public void setApplicationno(String applicationno) {
		this.applicationno = applicationno;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getCustomerFullName() {
		return CustomerFullName;
	}

	public void setCustomerFullName(String customerFullName) {
		CustomerFullName = customerFullName;
	}

	public String getCustid() {
		return custid;
	}

	public void setCustid(String custid) {
		this.custid = custid;
	}

	public String getRecvddatedateformat() {
		return recvddatedateformat;
	}

	public void setRecvddatedateformat(String recvddatedateformat) {
		this.recvddatedateformat = recvddatedateformat;
	}

	public String getHoldcallid() {
		return Holdcallid;
	}

	public void setHoldcallid(String holdcallid) {
		Holdcallid = holdcallid;
	}

	public String getHoldflag() {
		return holdflag;
	}

	public void setHoldflag(String holdflag) {
		this.holdflag = holdflag;
	}

	public String getHoldDate() {
		return holdDate;
	}

	public void setHoldDate(String holdDate) {
		this.holdDate = holdDate;
	}

	public String getHoldsubtype() {
		return holdsubtype;
	}

	public void setHoldsubtype(String holdsubtype) {
		this.holdsubtype = holdsubtype;
	}

	public String getHoldowner() {
		return holdowner;
	}

	public void setHoldowner(String holdowner) {
		this.holdowner = holdowner;
	}

	public String getLocation1() {
		return location1;
	}

	public void setLocation1(String location1) {
		this.location1 = location1;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getCallsource() {
		return callsource;
	}

	public void setCallsource(String callsource) {
		this.callsource = callsource;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getStampDuty() {
		return stampDuty;
	}

	public void setStampDuty(String stampDuty) {
		this.stampDuty = stampDuty;
	}

	public String getContractSuspence_amount() {
		return ContractSuspence_amount;
	}

	public void setContractSuspence_amount(String contractSuspence_amount) {
		ContractSuspence_amount = contractSuspence_amount;
	}

	public String getTest() {
		return test;
	}

	public void setTest(String test) {
		this.test = test;
	}

	public String getCharges() {
		return Charges;
	}

	public void setCharges(String charges) {
		Charges = charges;
	}

	public String getDrcode() {
		return drcode;
	}

	public void setDrcode(String drcode) {
		this.drcode = drcode;
	}

	public String getMasterBankAccount() {
		return MasterBankAccount;
	}

	public void setMasterBankAccount(String masterBankAccount) {
		MasterBankAccount = masterBankAccount;
	}

	public String getMasterIFSC() {
		return MasterIFSC;
	}

	public void setMasterIFSC(String masterIFSC) {
		MasterIFSC = masterIFSC;
	}

	public String getMasterNmCode() {
		return MasterNmCode;
	}

	public void setMasterNmCode(String masterNmCode) {
		MasterNmCode = masterNmCode;
	}

	

	@Override
	public String toString() {
		return "LoanDataEntryModel [callid=" + callid + ", policyno=" + policyno + ", applicationno=" + applicationno
				+ ", subtype=" + subtype + ", CustomerFullName=" + CustomerFullName + ", custid=" + custid
				+ ", recvddatedateformat=" + recvddatedateformat + ", Holdcallid=" + Holdcallid + ", holdflag="
				+ holdflag + ", holdDate=" + holdDate + ", holdsubtype=" + holdsubtype + ", holdowner=" + holdowner
				+ ", location1=" + location1 + ", holdReason=" + holdReason + ", callsource=" + callsource
				+ ", sumAssured=" + sumAssured + ", stampDuty=" + stampDuty + ", ContractSuspence_amount="
				+ ContractSuspence_amount + ", test=" + test + ", Charges=" + Charges + ", drcode=" + drcode
				+ ", MasterBankAccount=" + MasterBankAccount + ", MasterIFSC=" + MasterIFSC + ", MasterNmCode="
				+ MasterNmCode + ", assigneeId=" + assigneeId + ", assigneeName=" + assigneeName + ", oldIFSC="
				+ oldIFSC + ", newIFSCCode=" + newIFSCCode + ", newNM=" + newNM + ", mergeIfsc=" + mergeIfsc
				+ ", nmCode=" + nmCode + ", bankName=" + bankName + "]";
	}

	public LoanDataEntryModel(String callid, String policyno, String applicationno, String subtype,
			String customerFullName, String custid, String recvddatedateformat, String holdcallid, String holdflag,
			String holdDate, String holdsubtype, String holdowner, String location1, String holdReason,
			String callsource, String sumAssured, String stampDuty, String contractSuspence_amount, String test,
			String charges, String drcode, String masterBankAccount, String masterIFSC, String masterNmCode,
			String assigneeId, String assigneeName, String oldIFSC, String newIFSCCode, String newNM,
			String mergeIfsc, String nmCode) {
		super();
		this.callid = callid;
		this.policyno = policyno;
		this.applicationno = applicationno;
		this.subtype = subtype;
		CustomerFullName = customerFullName;
		this.custid = custid;
		this.recvddatedateformat = recvddatedateformat;
		Holdcallid = holdcallid;
		this.holdflag = holdflag;
		this.holdDate = holdDate;
		this.holdsubtype = holdsubtype;
		this.holdowner = holdowner;
		this.location1 = location1;
		this.holdReason = holdReason;
		this.callsource = callsource;
		this.sumAssured = sumAssured;
		this.stampDuty = stampDuty;
		ContractSuspence_amount = contractSuspence_amount;
		this.test = test;
		Charges = charges;
		this.drcode = drcode;
		MasterBankAccount = masterBankAccount;
		MasterIFSC = masterIFSC;
		MasterNmCode = masterNmCode;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.oldIFSC = oldIFSC;
		this.newIFSCCode = newIFSCCode;
		this.newNM = newNM;
		this.mergeIfsc = mergeIfsc;
		this.nmCode = nmCode;
	}

	public LoanDataEntryModel() {
		super();
		// TODO Auto-generated constructor stub
	}

}
