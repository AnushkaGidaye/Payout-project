package com.prodata.Payoutprocess.model;

public class ChequeReprocessingModel {

//	String  callId,policyNo,callSource,location1,state,days;
	String callId, policyNo, callSource, location1, state, days, callLogDate, reinstReqstDate, transactionNo,
			unclaimedAmt, owner, basAmount, incAmount, basePrn, incPrn, remarks, assigneeId, assigneeName, clientNumber,
			policyStatus, custFullName, status, dateDeath, prn, origAmount, procind, paymentReason, paymentDate, ageing,
			status2, reason, ownershhip, currentDate, paymentRequestNo, chequeDate, chequeNo, amt, reconStatus,
			recvdDate, subType, callCategory, callDesc, tATStatus, recvdBy, callSourceRef, productCode, accountNo,
			ifscCode, nMCode, mode, clientNo, amount, repatalert, OneRsCreditRemarks, OneRsCheckingName, indicator,
			holdReason, holdCallid, CallID, department, callDescHold;

	public ChequeReprocessingModel(String currentDate, String recvdDate, String subType, String callCategory,
			String callId, String policyNo, String callSource, String policyStatus, String location1, String state,
			String callDesc, String days, String ageing, String tATStatus, String recvdBy, String callSourceRef,
			String productCode,String ownershhip, String status,String reason, String basePrn,String accountNo, String ifscCode,
			String nMCode,String mode, String clientNo, String custFullName,String assigneeName,String chequeNo,
			String assigneeId, 
			 String prn, String paymentReason, String status2, 
			String chequeDate,
			 String amount, String repatalert, String oneRsCreditRemarks, String oneRsCheckingName,
			String indicator, String holdReason, String holdCallid, String department, String callDescHold) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
		this.basePrn = basePrn;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.policyStatus = policyStatus;
		this.custFullName = custFullName;
		this.status = status;
		this.prn = prn;
		this.paymentReason = paymentReason;
		this.ageing = ageing;
		this.status2 = status2;
		this.reason = reason;
		this.ownershhip = ownershhip;
		this.currentDate = currentDate;
		this.chequeDate = chequeDate;
		this.chequeNo = chequeNo;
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

	public String getCallID() {
		return CallID;
	}

	public void setCallID(String callID) {
		CallID = callID;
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
				+ ", indicator=" + indicator + ", holdReason=" + holdReason + ", holdCallid=" + holdCallid + ", CallID="
				+ CallID + ", department=" + department + ", callDescHold=" + callDescHold + "]";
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

	public ChequeReprocessingModel(String callId, String policyNo, String ageing, String status2, String reason,
			String ownershhip, String status) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.ageing = ageing;
		this.status2 = status2;
		this.reason = reason;
		this.ownershhip = ownershhip;
		this.status = status;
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
			String days) {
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
			String currentDate, String chequeDate, String chequeNo, String amt, String reconStatus) {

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

}
