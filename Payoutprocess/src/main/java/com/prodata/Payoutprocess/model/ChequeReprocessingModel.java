package com.prodata.Payoutprocess.model;

public class ChequeReprocessingModel {

//	String  callId,policyNo,callSource,location1,state,days;
	String callId, policyNo, callSource, location1, state, days, callLogDate, reinstReqstDate, transactionNo,
			unclaimedAmt, owner, basAmount, incAmount, basePrn, incPrn, remarks, assigneeId, assigneeName, clientNumber,
			policyStatus, custFullName, status, dateDeath, prn, origAmount, procind, paymentReason, paymentDate, ageing,
			status2, reason, ownershhip, currentDate, paymentRequestNo, chequeDate, chequeNo, amt, reconStatus,
			recvdDate, subType, callCategory, callDesc, tATStatus, recvdBy, callSourceRef, productCode, accountNo,
			ifscCode, nMCode, mode, clientNo, amount, repatalert, OneRsCreditRemarks, OneRsCheckingName, indicator,
			holdReason, holdCallid, department, callDescHold, custid, amt1, amt2, amt3, amt4, amt5, trnNo1, trnNo2,
			trnNo3, trnNo4, trnNo5, oldPrnRecon, remarksBy, remarkDate, MWPAName, clntnumMWPA, masterBankAccount,
			masterIFSC, masterNmCode, sparcPrn, bankName, paymentMode, vaccount, dERemark, discrepancyTag, branchname,
			nreNroIndication, discrepancyRaised, chequeCopy, passbook, bankStatement;

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String location1, String state,
			String days, String callLogDate, String reinstReqstDate, String transactionNo, String unclaimedAmt,
			String owner, String basAmount, String incAmount, String basePrn, String incPrn, String remarks,
			String assigneeId, String assigneeName, String clientNumber, String policyStatus, String custFullName,
			String status, String dateDeath, String prn, String origAmount, String procind, String paymentReason,
			String paymentDate, String ageing, String status2, String reason, String ownershhip, String currentDate,
			String paymentRequestNo, String chequeDate, String chequeNo, String amt, String reconStatus,
			String recvdDate, String subType, String callCategory, String callDesc, String tATStatus, String recvdBy,
			String callSourceRef, String productCode, String accountNo, String ifscCode, String nMCode, String mode,
			String clientNo, String amount, String repatalert, String oneRsCreditRemarks, String oneRsCheckingName,
			String indicator, String holdReason, String holdCallid, String department, String callDescHold,
			String custid, String amt1, String amt2, String amt3, String amt4, String amt5, String trnNo1,
			String trnNo2, String trnNo3, String trnNo4, String trnNo5, String oldPrnRecon) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
		this.callLogDate = callLogDate;
		this.reinstReqstDate = reinstReqstDate;
		this.transactionNo = transactionNo;
		this.unclaimedAmt = unclaimedAmt;
		this.owner = owner;
		this.basAmount = basAmount;
		this.incAmount = incAmount;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.clientNumber = clientNumber;
		this.policyStatus = policyStatus;
		this.custFullName = custFullName;
		this.status = status;
		this.dateDeath = dateDeath;
		this.prn = prn;
		this.origAmount = origAmount;
		this.procind = procind;
		this.paymentReason = paymentReason;
		this.paymentDate = paymentDate;
		this.ageing = ageing;
		this.status2 = status2;
		this.reason = reason;
		this.ownershhip = ownershhip;
		this.currentDate = currentDate;
		this.paymentRequestNo = paymentRequestNo;
		this.chequeDate = chequeDate;
		this.chequeNo = chequeNo;
		this.amt = amt;
		this.reconStatus = reconStatus;
		this.recvdDate = recvdDate;
		this.subType = subType;
		this.callCategory = callCategory;
		this.callDesc = callDesc;
		this.tATStatus = tATStatus;
		this.recvdBy = recvdBy;
		this.callSourceRef = callSourceRef;
		this.productCode = productCode;
		this.accountNo = accountNo;
		this.ifscCode = ifscCode;
		this.nMCode = nMCode;
		this.mode = mode;
		this.clientNo = clientNo;
		this.amount = amount;
		this.repatalert = repatalert;
		OneRsCreditRemarks = oneRsCreditRemarks;
		OneRsCheckingName = oneRsCheckingName;
		this.indicator = indicator;
		this.holdReason = holdReason;
		this.holdCallid = holdCallid;
		this.department = department;
		this.callDescHold = callDescHold;
		this.custid = custid;
		this.amt1 = amt1;
		this.amt2 = amt2;
		this.amt3 = amt3;
		this.amt4 = amt4;
		this.amt5 = amt5;
		this.trnNo1 = trnNo1;
		this.trnNo2 = trnNo2;
		this.trnNo3 = trnNo3;
		this.trnNo4 = trnNo4;
		this.trnNo5 = trnNo5;
		this.oldPrnRecon = oldPrnRecon;
	}

	public String getChequeCopy() {
		return chequeCopy;
	}

	public void setChequeCopy(String chequeCopy) {
		this.chequeCopy = chequeCopy;
	}

	public String getPassbook() {
		return passbook;
	}

	public void setPassbook(String passbook) {
		this.passbook = passbook;
	}

	public String getBankStatement() {
		return bankStatement;
	}

	public void setBankStatement(String bankStatement) {
		this.bankStatement = bankStatement;
	}

	public String getDiscrepancyRaised() {
		return discrepancyRaised;
	}

	public void setDiscrepancyRaised(String discrepancyRaised) {
		this.discrepancyRaised = discrepancyRaised;
	}

	public String getNreNroIndication() {
		return nreNroIndication;
	}

	public void setNreNroIndication(String nreNroIndication) {
		this.nreNroIndication = nreNroIndication;
	}

	public String getBranchname() {
		return branchname;
	}

	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}

	public String getDiscrepancyTag() {
		return discrepancyTag;
	}

	public void setDiscrepancyTag(String discrepancyTag) {
		this.discrepancyTag = discrepancyTag;
	}

	public String getdERemark() {
		return dERemark;
	}

	public void setdERemark(String dERemark) {
		this.dERemark = dERemark;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getVaccount() {
		return vaccount;
	}

	public void setVaccount(String vaccount) {
		this.vaccount = vaccount;
	}

	public String getSparcPrn() {
		return sparcPrn;
	}

	public void setSparcPrn(String sparcPrn) {
		this.sparcPrn = sparcPrn;
	}

	public String getClntnumMWPA() {
		return clntnumMWPA;
	}

	public void setClntnumMWPA(String clntnumMWPA) {
		this.clntnumMWPA = clntnumMWPA;
	}

	public String getOldPrnRecon() {
		return oldPrnRecon;
	}

	public void setOldPrnRecon(String oldPrnRecon) {
		this.oldPrnRecon = oldPrnRecon;
	}

	public String getCustid() {
		return custid;
	}

	public void setCustid(String custid) {
		this.custid = custid;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getCallSource() {
		return callSource;
	}

	public void setCallSource(String callSource) {
		this.callSource = callSource;
	}

	public String getLocation1() {
		return location1;
	}

	public void setLocation1(String location1) {
		this.location1 = location1;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getDays() {
		return days;
	}

	public void setDays(String days) {
		this.days = days;
	}

	public String getCallLogDate() {
		return callLogDate;
	}

	public void setCallLogDate(String callLogDate) {
		this.callLogDate = callLogDate;
	}

	public String getReinstReqstDate() {
		return reinstReqstDate;
	}

	public void setReinstReqstDate(String reinstReqstDate) {
		this.reinstReqstDate = reinstReqstDate;
	}

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public String getUnclaimedAmt() {
		return unclaimedAmt;
	}

	public void setUnclaimedAmt(String unclaimedAmt) {
		this.unclaimedAmt = unclaimedAmt;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getBasAmount() {
		return basAmount;
	}

	public void setBasAmount(String basAmount) {
		this.basAmount = basAmount;
	}

	public String getIncAmount() {
		return incAmount;
	}

	public void setIncAmount(String incAmount) {
		this.incAmount = incAmount;
	}

	public String getBasePrn() {
		return basePrn;
	}

	public void setBasePrn(String basePrn) {
		this.basePrn = basePrn;
	}

	public String getIncPrn() {
		return incPrn;
	}

	public void setIncPrn(String incPrn) {
		this.incPrn = incPrn;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public String getClientNumber() {
		return clientNumber;
	}

	public void setClientNumber(String clientNumber) {
		this.clientNumber = clientNumber;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getCustFullName() {
		return custFullName;
	}

	public void setCustFullName(String custFullName) {
		this.custFullName = custFullName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDateDeath() {
		return dateDeath;
	}

	public void setDateDeath(String dateDeath) {
		this.dateDeath = dateDeath;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getOrigAmount() {
		return origAmount;
	}

	public void setOrigAmount(String origAmount) {
		this.origAmount = origAmount;
	}

	public String getProcind() {
		return procind;
	}

	public void setProcind(String procind) {
		this.procind = procind;
	}

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getStatus2() {
		return status2;
	}

	public void setStatus2(String status2) {
		this.status2 = status2;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getOwnershhip() {
		return ownershhip;
	}

	public void setOwnershhip(String ownershhip) {
		this.ownershhip = ownershhip;
	}

	public String getCurrentDate() {
		return currentDate;
	}

	public void setCurrentDate(String currentDate) {
		this.currentDate = currentDate;
	}

	public String getPaymentRequestNo() {
		return paymentRequestNo;
	}

	public void setPaymentRequestNo(String paymentRequestNo) {
		this.paymentRequestNo = paymentRequestNo;
	}

	public String getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(String chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public String getAmt() {
		return amt;
	}

	public void setAmt(String amt) {
		this.amt = amt;
	}

	public String getReconStatus() {
		return reconStatus;
	}

	public void setReconStatus(String reconStatus) {
		this.reconStatus = reconStatus;
	}

	public String getRecvdDate() {
		return recvdDate;
	}

	public void setRecvdDate(String recvdDate) {
		this.recvdDate = recvdDate;
	}

	public String getSubType() {
		return subType;
	}

	public void setSubType(String subType) {
		this.subType = subType;
	}

	public String getCallCategory() {
		return callCategory;
	}

	public void setCallCategory(String callCategory) {
		this.callCategory = callCategory;
	}

	public String getCallDesc() {
		return callDesc;
	}

	public void setCallDesc(String callDesc) {
		this.callDesc = callDesc;
	}

	public String gettATStatus() {
		return tATStatus;
	}

	public void settATStatus(String tATStatus) {
		this.tATStatus = tATStatus;
	}

	public String getRecvdBy() {
		return recvdBy;
	}

	public void setRecvdBy(String recvdBy) {
		this.recvdBy = recvdBy;
	}

	public String getCallSourceRef() {
		return callSourceRef;
	}

	public void setCallSourceRef(String callSourceRef) {
		this.callSourceRef = callSourceRef;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getnMCode() {
		return nMCode;
	}

	public void setnMCode(String nMCode) {
		this.nMCode = nMCode;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getClientNo() {
		return clientNo;
	}

	public void setClientNo(String clientNo) {
		this.clientNo = clientNo;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getRepatalert() {
		return repatalert;
	}

	public void setRepatalert(String repatalert) {
		this.repatalert = repatalert;
	}

	public String getOneRsCreditRemarks() {
		return OneRsCreditRemarks;
	}

	public void setOneRsCreditRemarks(String oneRsCreditRemarks) {
		OneRsCreditRemarks = oneRsCreditRemarks;
	}

	public String getOneRsCheckingName() {
		return OneRsCheckingName;
	}

	public void setOneRsCheckingName(String oneRsCheckingName) {
		OneRsCheckingName = oneRsCheckingName;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getHoldCallid() {
		return holdCallid;
	}

	public void setHoldCallid(String holdCallid) {
		this.holdCallid = holdCallid;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCallDescHold() {
		return callDescHold;
	}

	public void setCallDescHold(String callDescHold) {
		this.callDescHold = callDescHold;
	}

	public String getAmt1() {
		return amt1;
	}

	public void setAmt1(String amt1) {
		this.amt1 = amt1;
	}

	public String getAmt2() {
		return amt2;
	}

	public void setAmt2(String amt2) {
		this.amt2 = amt2;
	}

	public String getAmt3() {
		return amt3;
	}

	public void setAmt3(String amt3) {
		this.amt3 = amt3;
	}

	public String getAmt4() {
		return amt4;
	}

	public void setAmt4(String amt4) {
		this.amt4 = amt4;
	}

	public String getAmt5() {
		return amt5;
	}

	public void setAmt5(String amt5) {
		this.amt5 = amt5;
	}

	public String getTrnNo1() {
		return trnNo1;
	}

	public void setTrnNo1(String trnNo1) {
		this.trnNo1 = trnNo1;
	}

	public String getTrnNo2() {
		return trnNo2;
	}

	public void setTrnNo2(String trnNo2) {
		this.trnNo2 = trnNo2;
	}

	public String getTrnNo3() {
		return trnNo3;
	}

	public void setTrnNo3(String trnNo3) {
		this.trnNo3 = trnNo3;
	}

	public String getTrnNo4() {
		return trnNo4;
	}

	public void setTrnNo4(String trnNo4) {
		this.trnNo4 = trnNo4;
	}

	public String getTrnNo5() {
		return trnNo5;
	}

	public void setTrnNo5(String trnNo5) {
		this.trnNo5 = trnNo5;
	}

	public String getMWPAName() {
		return MWPAName;
	}

	public void setMWPAName(String mWPAName) {
		MWPAName = mWPAName;
	}

	public void setRemarksBy(String remarksBy) {
		this.remarksBy = remarksBy;
	}

	public String getRemarksBy() {
		return remarksBy;
	}

	public String getRemarkDate() {
		return remarkDate;
	}

	public void setRemarkDate(String remarkDate) {
		this.remarkDate = remarkDate;
	}

	public String getMasterBankAccount() {
		return masterBankAccount;
	}

	public void setMasterBankAccount(String masterBankAccount) {
		this.masterBankAccount = masterBankAccount;
	}

	public String getMasterIFSC() {
		return masterIFSC;
	}

	public void setMasterIFSC(String masterIFSC) {
		this.masterIFSC = masterIFSC;
	}

	public String getMasterNmCode() {
		return masterNmCode;
	}

	public void setMasterNmCode(String masterNmCode) {
		this.masterNmCode = masterNmCode;
	}

	@Override
	public String toString() {
		return "ChequeReprocessingModel [callId=" + callId + ", policyNo=" + policyNo + ", callSource=" + callSource
				+ ", location1=" + location1 + ", state=" + state + ", days=" + days + ", callLogDate=" + callLogDate
				+ ", reinstReqstDate=" + reinstReqstDate + ", transactionNo=" + transactionNo + ", unclaimedAmt="
				+ unclaimedAmt + ", owner=" + owner + ", basAmount=" + basAmount + ", incAmount=" + incAmount
				+ ", basePrn=" + basePrn + ", incPrn=" + incPrn + ", remarks=" + remarks + ", assigneeId=" + assigneeId
				+ ", assigneeName=" + assigneeName + ", clientNumber=" + clientNumber + ", policyStatus=" + policyStatus
				+ ", custFullName=" + custFullName + ", status=" + status + ", dateDeath=" + dateDeath + ", prn=" + prn
				+ ", origAmount=" + origAmount + ", procind=" + procind + ", paymentReason=" + paymentReason
				+ ", paymentDate=" + paymentDate + ", ageing=" + ageing + ", status2=" + status2 + ", reason=" + reason
				+ ", ownershhip=" + ownershhip + ", currentDate=" + currentDate + ", paymentRequestNo="
				+ paymentRequestNo + ", chequeDate=" + chequeDate + ", chequeNo=" + chequeNo + ", amt=" + amt
				+ ", reconStatus=" + reconStatus + ", recvdDate=" + recvdDate + ", subType=" + subType
				+ ", callCategory=" + callCategory + ", callDesc=" + callDesc + ", tATStatus=" + tATStatus
				+ ", recvdBy=" + recvdBy + ", callSourceRef=" + callSourceRef + ", productCode=" + productCode
				+ ", accountNo=" + accountNo + ", ifscCode=" + ifscCode + ", nMCode=" + nMCode + ", mode=" + mode
				+ ", clientNo=" + clientNo + ", amount=" + amount + ", repatalert=" + repatalert
				+ ", OneRsCreditRemarks=" + OneRsCreditRemarks + ", OneRsCheckingName=" + OneRsCheckingName
				+ ", indicator=" + indicator + ", holdReason=" + holdReason + ", holdCallid=" + holdCallid
				+ ", department=" + department + ", callDescHold=" + callDescHold + ", custid=" + custid + ", amt1="
				+ amt1 + ", amt2=" + amt2 + ", amt3=" + amt3 + ", amt4=" + amt4 + ", amt5=" + amt5 + ", trnNo1="
				+ trnNo1 + ", trnNo2=" + trnNo2 + ", trnNo3=" + trnNo3 + ", trnNo4=" + trnNo4 + ", trnNo5=" + trnNo5
				+ ", oldPrnRecon=" + oldPrnRecon + ", remarksBy=" + remarksBy + ", remarkDate=" + remarkDate
				+ ", MWPAName=" + MWPAName + ", clntnumMWPA=" + clntnumMWPA + ", masterBankAccount=" + masterBankAccount
				+ ", masterIFSC=" + masterIFSC + ", masterNmCode=" + masterNmCode + ", sparcPrn=" + sparcPrn
				+ ", bankName=" + bankName + ", paymentMode=" + paymentMode + ", vaccount=" + vaccount + ", dERemark="
				+ dERemark + ", discrepancyTag=" + discrepancyTag + ", branchname=" + branchname + ", nreNroIndication="
				+ nreNroIndication + ", discrepancyRaised=" + discrepancyRaised + ", chequeCopy=" + chequeCopy
				+ ", passbook=" + passbook + ", bankStatement=" + bankStatement + "]";
	}

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String location1, String state,
			String days, String callLogDate, String reinstReqstDate, String transactionNo, String unclaimedAmt,
			String owner, String basAmount, String incAmount, String basePrn, String incPrn, String remarks,
			String assigneeId, String assigneeName, String clientNumber, String policyStatus, String custFullName,
			String status, String dateDeath, String prn, String origAmount, String procind, String paymentReason,
			String paymentDate, String ageing, String status2, String reason, String ownershhip, String currentDate,
			String paymentRequestNo, String chequeDate, String chequeNo, String amt, String reconStatus) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
		this.callLogDate = callLogDate;
		this.reinstReqstDate = reinstReqstDate;
		this.transactionNo = transactionNo;
		this.unclaimedAmt = unclaimedAmt;
		this.owner = owner;
		this.basAmount = basAmount;
		this.incAmount = incAmount;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.clientNumber = clientNumber;
		this.policyStatus = policyStatus;
		this.custFullName = custFullName;
		this.status = status;
		this.dateDeath = dateDeath;
		this.prn = prn;
		this.origAmount = origAmount;
		this.procind = procind;
		this.paymentReason = paymentReason;
		this.paymentDate = paymentDate;
		this.ageing = ageing;
		this.status2 = status2;
		this.reason = reason;
		this.ownershhip = ownershhip;
		this.currentDate = currentDate;
		this.paymentRequestNo = paymentRequestNo;
		this.chequeDate = chequeDate;
		this.chequeNo = chequeNo;
		this.amt = amt;
		this.reconStatus = reconStatus;
	}


	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String location1, String state,
			String days, String callLogDate, String reinstReqstDate, String transactionNo, String unclaimedAmt,
			String owner, String basAmount, String incAmount, String basePrn, String incPrn, String remarks,
			String assigneeId, String assigneeName, String clientNumber, String policyStatus, String custFullName,
			String status, String dateDeath, String prn, String origAmount, String procind, String paymentReason,
			String paymentDate, String ageing, String status2, String reason, String ownershhip, String currentDate,
			String paymentRequestNo, String chequeDate, String chequeNo, String amt, String reconStatus,
			String recvdDate, String subType, String callCategory, String callDesc, String tATStatus, String recvdBy,
			String callSourceRef, String productCode, String accountNo, String ifscCode, String nMCode, String mode,
			String clientNo, String amount, String repatalert, String oneRsCreditRemarks, String oneRsCheckingName,
			String indicator, String holdReason, String holdCallid, String department, String callDescHold,
			String custid, String amt1, String amt2, String amt3, String amt4, String amt5, String trnNo1,
			String trnNo2, String trnNo3, String trnNo4, String trnNo5, String oldPrnRecon, String remarksBy,
			String remarkDate, String mWPAName, String clntnumMWPA, String masterBankAccount, String masterIFSC,
			String masterNmCode, String sparcPrn, String bankName, String paymentMode, String vaccount, String dERemark,
			String discrepancyTag, String branchname, String nreNroIndication, String discrepancyRaised,
			String chequeCopy, String passbook, String bankStatement) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
		this.callLogDate = callLogDate;
		this.reinstReqstDate = reinstReqstDate;
		this.transactionNo = transactionNo;
		this.unclaimedAmt = unclaimedAmt;
		this.owner = owner;
		this.basAmount = basAmount;
		this.incAmount = incAmount;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.clientNumber = clientNumber;
		this.policyStatus = policyStatus;
		this.custFullName = custFullName;
		this.status = status;
		this.dateDeath = dateDeath;
		this.prn = prn;
		this.origAmount = origAmount;
		this.procind = procind;
		this.paymentReason = paymentReason;
		this.paymentDate = paymentDate;
		this.ageing = ageing;
		this.status2 = status2;
		this.reason = reason;
		this.ownershhip = ownershhip;
		this.currentDate = currentDate;
		this.paymentRequestNo = paymentRequestNo;
		this.chequeDate = chequeDate;
		this.chequeNo = chequeNo;
		this.amt = amt;
		this.reconStatus = reconStatus;
		this.recvdDate = recvdDate;
		this.subType = subType;
		this.callCategory = callCategory;
		this.callDesc = callDesc;
		this.tATStatus = tATStatus;
		this.recvdBy = recvdBy;
		this.callSourceRef = callSourceRef;
		this.productCode = productCode;
		this.accountNo = accountNo;
		this.ifscCode = ifscCode;
		this.nMCode = nMCode;
		this.mode = mode;
		this.clientNo = clientNo;
		this.amount = amount;
		this.repatalert = repatalert;
		OneRsCreditRemarks = oneRsCreditRemarks;
		OneRsCheckingName = oneRsCheckingName;
		this.indicator = indicator;
		this.holdReason = holdReason;
		this.holdCallid = holdCallid;
		this.department = department;
		this.callDescHold = callDescHold;
		this.custid = custid;
		this.amt1 = amt1;
		this.amt2 = amt2;
		this.amt3 = amt3;
		this.amt4 = amt4;
		this.amt5 = amt5;
		this.trnNo1 = trnNo1;
		this.trnNo2 = trnNo2;
		this.trnNo3 = trnNo3;
		this.trnNo4 = trnNo4;
		this.trnNo5 = trnNo5;
		this.oldPrnRecon = oldPrnRecon;
		this.remarksBy = remarksBy;
		this.remarkDate = remarkDate;
		MWPAName = mWPAName;
		this.clntnumMWPA = clntnumMWPA;
		this.masterBankAccount = masterBankAccount;
		this.masterIFSC = masterIFSC;
		this.masterNmCode = masterNmCode;
		this.sparcPrn = sparcPrn;
		this.bankName = bankName;
		this.paymentMode = paymentMode;
		this.vaccount = vaccount;
		this.dERemark = dERemark;
		this.discrepancyTag = discrepancyTag;
		this.branchname = branchname;
		this.nreNroIndication = nreNroIndication;
		this.discrepancyRaised = discrepancyRaised;
		this.chequeCopy = chequeCopy;
		this.passbook = passbook;
		this.bankStatement = bankStatement;
	}

	public ChequeReprocessingModel(String policyNo, String clientNumber, String custFullName, String dateDeath) {
		super();
		this.policyNo = policyNo;
		this.clientNumber = clientNumber;
		this.custFullName = custFullName;
		this.dateDeath = dateDeath;
	}

	public ChequeReprocessingModel(String policyNo, String assigneeId, String assigneeName) {
		super();
		this.policyNo = policyNo;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
	}

	public ChequeReprocessingModel(String policyNo, String callId, String ownershhip, String status, String reason,
			String status2, String days) { // hold realse file
		super();
		this.policyNo = policyNo;
		this.callId = callId;
		this.ownershhip = ownershhip;
		this.status = status;
		this.reason = reason;
		this.status2 = status2;
		this.days = days;
	}

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String days, String basePrn,
			String status, String ageing, String reason, String ownershhip) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.days = days;
		this.basePrn = basePrn;
		this.status = status;
		this.ageing = ageing;
		this.reason = reason;
		this.ownershhip = ownershhip;
	}

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String location1, String state,
			String days) { // scwf 5k
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
	}

	public ChequeReprocessingModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void ChequeReprocessingModel1(String callId, String clientNumber, String custFullName, String prn,
			String currentDate, String chequeDate, String chequeNo, String amt, String reconStatus) { // call close 9

		this.callId = callId;
		this.clientNumber = clientNumber;
		this.custFullName = custFullName;
		this.prn = prn;
		this.currentDate = currentDate;
		this.chequeDate = chequeDate;
		this.chequeNo = chequeNo;
		this.amt = amt;
		this.reconStatus = reconStatus;
	}

	public ChequeReprocessingModel(String currentDate, String callId, String prn, String paymentDate, String chequeNo,
			String chequeDate, String custFullName, String clientNo, String amount, String reconStatus) { // recon team
																											// file 10
		super();
		this.currentDate = currentDate;
		this.callId = callId;
		this.prn = prn;
		this.paymentDate = paymentDate;
		this.chequeNo = chequeNo;
		this.chequeDate = chequeDate;
		this.custFullName = custFullName;
		this.clientNo = clientNo;
		this.amount = amount;
		this.reconStatus = reconStatus;

	}

	public ChequeReprocessingModel(String recvdDate, String currentDate, String callId, String policyNo, String trnNo1,
			String amt1, String remarksBy, String basAmount, String incAmount, String basePrn, String incPrn,
			String remarks) { // unclaim renistment 12
		super();
		this.recvdDate = recvdDate;
		this.currentDate = currentDate;
		this.callId = callId;
		this.policyNo = policyNo;
		this.trnNo1 = trnNo1;
		this.amt1 = amt1;
		this.remarksBy = remarksBy;
		this.basAmount = basAmount;
		this.incAmount = incAmount;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;

	}

}
