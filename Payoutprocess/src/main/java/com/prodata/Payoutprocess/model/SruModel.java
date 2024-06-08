package com.prodata.Payoutprocess.model;

public class SruModel {

	String policyno, callid, mailredate, assignby, custname, productcode, paymentreason, paymenttype, clientid,
			finalamt, prnno, paymentmode, accountnumber, ifsccode, instructions, assigneeId, assignname, landate,
			loanno, micrcode, mergeifsc, bankname, nmcode, branchname, onersaccno, onersifsc, onersname, remark, reason,
			discripancytag, adddiscr, location, groupname, subgroup, assignee, Cheque, Passbook, Bank, remarkby,
			remarkstatus, remarkdate, onersstatus, processname, todaydate, prn, srno, applicationno, suspenseamt,
			bankproof, notesbyassignor, subtype, policystatus, nrenroind, id, bankStatus, bankRemarks, remarks, empId,
			freshCases, reAssignCases, total, checkName, holdCallId, holdPolicyNo, holdSource, holdSubtype,
			holdOwnerShip, holdDepartment, currentStatus, transactionno, splitNreNro, splitPaymentMode, splitAccNo,
			splitIfscCode, splitFinalAmt, splitMicrCode, splitMergeIfsc, splitBankName, splitNmCode, splitBranchName,
			splitPolicyNO, splitCallId, splitPayment, dePool, reOnePool, discrepancyPool, okToProcess, partialOK,
			needToBeCheck, stopPayment, unclaim, paymentCreationPool, splitProductCode, splitPaymentReason,
			splitPaymentType, splitRemarks, splitBankProof, splitdiscripancytag, splitadddiscr, splitlocation,
			splitgroupname, splitassignee, splitsubgroup, otherRemarks, splitTransactionNo, splitPrnNO,
			splitotherRemarks,chqueType, notesbyAssignee ;
	public SruModel() {

	}

	public SruModel(String policyno, String callid, String mailredate, String assignby, String custname,
			String productcode, String paymentreason, String paymenttype, String clientid, String finalamt,
			String prnno, String paymentmode, String accountnumber, String ifsccode, String instructions,
			String assigneeId, String assignname, String landate, String loanno, String micrcode, String mergeifsc,
			String bankname, String nmcode, String branchname, String onersaccno, String onersifsc, String onersname,
			String remark, String reason, String discripancytag, String adddiscr, String location, String groupname,
			String subgroup, String assignee, String cheque, String passbook, String bank, String remarkby,
			String remarkstatus, String remarkdate, String onersstatus, String processname, String todaydate,
			String prn, String srno, String applicationno, String suspenseamt, String bankproof, String notesbyassignor,
			String subtype, String policystatus, String nrenroind, String id, String bankStatus, String bankRemarks,
			String remarks, String empId, String freshCases, String reAssignCases, String total, String checkName,
			String holdCallId, String holdPolicyNo, String holdSource, String holdSubtype, String holdOwnerShip,
			String holdDepartment, String currentStatus, String transactionno, String splitNreNro,
			String splitPaymentMode, String splitAccNo, String splitIfscCode, String splitFinalAmt,
			String splitMicrCode, String splitMergeIfsc, String splitBankName, String splitNmCode,
			String splitBranchName, String splitPolicyNO, String splitCallId, String splitPayment, String dePool,
			String reOnePool, String discrepancyPool, String okToProcess, String partialOK, String needToBeCheck,
			String stopPayment, String unclaim, String paymentCreationPool, String splitProductCode,
			String splitPaymentReason, String splitPaymentType, String splitRemarks, String splitBankProof,String chqueType) {
		super();
		this.policyno = policyno;
		this.callid = callid;
		this.mailredate = mailredate;
		this.assignby = assignby;
		this.custname = custname;
		this.productcode = productcode;
		this.paymentreason = paymentreason;
		this.paymenttype = paymenttype;
		this.clientid = clientid;
		this.finalamt = finalamt;
		this.prnno = prnno;
		this.paymentmode = paymentmode;
		this.accountnumber = accountnumber;
		this.ifsccode = ifsccode;
		this.instructions = instructions;
		this.assigneeId = assigneeId;
		this.assignname = assignname;
		this.landate = landate;
		this.loanno = loanno;
		this.micrcode = micrcode;
		this.mergeifsc = mergeifsc;
		this.bankname = bankname;
		this.nmcode = nmcode;
		this.branchname = branchname;
		this.onersaccno = onersaccno;
		this.onersifsc = onersifsc;
		this.onersname = onersname;
		this.remark = remark;
		this.reason = reason;
		this.discripancytag = discripancytag;
		this.adddiscr = adddiscr;
		this.location = location;
		this.groupname = groupname;
		this.subgroup = subgroup;
		this.assignee = assignee;
		Cheque = cheque;
		Passbook = passbook;
		Bank = bank;
		this.remarkby = remarkby;
		this.remarkstatus = remarkstatus;
		this.remarkdate = remarkdate;
		this.onersstatus = onersstatus;
		this.processname = processname;
		this.todaydate = todaydate;
		this.prn = prn;
		this.srno = srno;
		this.applicationno = applicationno;
		this.suspenseamt = suspenseamt;
		this.bankproof = bankproof;
		this.notesbyassignor = notesbyassignor;
		this.subtype = subtype;
		this.policystatus = policystatus;
		this.nrenroind = nrenroind;
		this.id = id;
		this.bankStatus = bankStatus;
		this.bankRemarks = bankRemarks;
		this.remarks = remarks;
		this.empId = empId;
		this.freshCases = freshCases;
		this.reAssignCases = reAssignCases;
		this.total = total;
		this.checkName = checkName;
		this.holdCallId = holdCallId;
		this.holdPolicyNo = holdPolicyNo;
		this.holdSource = holdSource;
		this.holdSubtype = holdSubtype;
		this.holdOwnerShip = holdOwnerShip;
		this.holdDepartment = holdDepartment;
		this.currentStatus = currentStatus;
		this.transactionno = transactionno;
		this.splitNreNro = splitNreNro;
		this.splitPaymentMode = splitPaymentMode;
		this.splitAccNo = splitAccNo;
		this.splitIfscCode = splitIfscCode;
		this.splitFinalAmt = splitFinalAmt;
		this.splitMicrCode = splitMicrCode;
		this.splitMergeIfsc = splitMergeIfsc;
		this.splitBankName = splitBankName;
		this.splitNmCode = splitNmCode;
		this.splitBranchName = splitBranchName;
		this.splitPolicyNO = splitPolicyNO;
		this.splitCallId = splitCallId;
		this.splitPayment = splitPayment;
		this.dePool = dePool;
		this.reOnePool = reOnePool;
		this.discrepancyPool = discrepancyPool;
		this.okToProcess = okToProcess;
		this.partialOK = partialOK;
		this.needToBeCheck = needToBeCheck;
		this.stopPayment = stopPayment;
		this.unclaim = unclaim;
		this.paymentCreationPool = paymentCreationPool;
		this.splitProductCode = splitProductCode;
		this.splitPaymentReason = splitPaymentReason;
		this.splitPaymentType = splitPaymentType;
		this.splitRemarks = splitRemarks;
		this.splitBankProof = splitBankProof;
		this.chqueType = chqueType;
	}

	public String getNotesbyAssignee() {
		return notesbyAssignee;
	}

	public void setNotesbyAssignee(String notesbyAssignee) {
		this.notesbyAssignee = notesbyAssignee;
	}

	public String getSplitTransactionNo() {
		return SplitTransactionNo;
	}

	public void setSplitTransactionNo(String splitTransactionNo) {
		SplitTransactionNo = splitTransactionNo;
	}

	public String getSplitPrnNO() {
		return splitPrnNO;
	}

	public void setSplitPrnNO(String splitPrnNO) {
		this.splitPrnNO = splitPrnNO;
	}

	public String getSplitotherRemarks() {
		return SplitotherRemarks;
	}

	public void setSplitotherRemarks(String splitotherRemarks) {
		SplitotherRemarks = splitotherRemarks;
	}

	public String getOtherRemarks() {
		return otherRemarks;
	}

	public void setOtherRemarks(String otherRemarks) {
		this.otherRemarks = otherRemarks;
	}

	public String getSplitdiscripancytag() {
		return Splitdiscripancytag;
	}

	public void setSplitdiscripancytag(String splitdiscripancytag) {
		Splitdiscripancytag = splitdiscripancytag;
	}

	public String getSplitadddiscr() {
		return Splitadddiscr;
	}

	public void setSplitadddiscr(String splitadddiscr) {
		Splitadddiscr = splitadddiscr;
	}

	public String getSplitlocation() {
		return Splitlocation;
	}

	public void setSplitlocation(String splitlocation) {
		Splitlocation = splitlocation;
	}

	public String getSplitgroupname() {
		return Splitgroupname;
	}

	public void setSplitgroupname(String splitgroupname) {
		Splitgroupname = splitgroupname;
	}

	public String getSplitassignee() {
		return Splitassignee;
	}

	public void setSplitassignee(String splitassignee) {
		Splitassignee = splitassignee;
	}

	public String getSplitsubgroup() {
		return Splitsubgroup;
	}

	public void setSplitsubgroup(String splitsubgroup) {
		Splitsubgroup = splitsubgroup;
	}

	public String getSplitProductCode() {
		return splitProductCode;
	}

	public void setSplitProductCode(String splitProductCode) {
		this.splitProductCode = splitProductCode;
	}

	public String getSplitPaymentReason() {
		return splitPaymentReason;
	}

	public void setSplitPaymentReason(String splitPaymentReason) {
		this.splitPaymentReason = splitPaymentReason;
	}

	public String getSplitPaymentType() {
		return splitPaymentType;
	}

	public void setSplitPaymentType(String splitPaymentType) {
		this.splitPaymentType = splitPaymentType;
	}

	public String getSplitRemarks() {
		return splitRemarks;
	}

	public void setSplitRemarks(String splitRemarks) {
		this.splitRemarks = splitRemarks;
	}

	public String getSplitBankProof() {
		return splitBankProof;
	}

	public void setSplitBankProof(String splitBankProof) {
		this.splitBankProof = splitBankProof;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getMailredate() {
		return mailredate;
	}

	public void setMailredate(String mailredate) {
		this.mailredate = mailredate;
	}

	public String getAssignby() {
		return assignby;
	}

	public void setAssignby(String assignby) {
		this.assignby = assignby;
	}

	public String getCustname() {
		return custname;
	}

	public void setCustname(String custname) {
		this.custname = custname;
	}

	public String getProductcode() {
		return productcode;
	}

	public void setProductcode(String productcode) {
		this.productcode = productcode;
	}

	public String getPaymentreason() {
		return paymentreason;
	}

	public void setPaymentreason(String paymentreason) {
		this.paymentreason = paymentreason;
	}

	public String getPaymenttype() {
		return paymenttype;
	}

	public void setPaymenttype(String paymenttype) {
		this.paymenttype = paymenttype;
	}

	public String getClientid() {
		return clientid;
	}

	public void setClientid(String clientid) {
		this.clientid = clientid;
	}

	public String getFinalamt() {
		return finalamt;
	}

	public void setFinalamt(String finalamt) {
		this.finalamt = finalamt;
	}

	public String getPrnno() {
		return prnno;
	}

	public void setPrnno(String prnno) {
		this.prnno = prnno;
	}

	public String getPaymentmode() {
		return paymentmode;
	}

	public void setPaymentmode(String paymentmode) {
		this.paymentmode = paymentmode;
	}

	public String getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getAssigneeId() {
		return assigneeId;
	}

	public void setAssigneeId(String assigneeId) {
		this.assigneeId = assigneeId;
	}

	public String getAssignname() {
		return assignname;
	}

	public void setAssignname(String assignname) {
		this.assignname = assignname;
	}

	public String getLandate() {
		return landate;
	}

	public void setLandate(String landate) {
		this.landate = landate;
	}

	public String getLoanno() {
		return loanno;
	}

	public void setLoanno(String loanno) {
		this.loanno = loanno;
	}

	public String getMicrcode() {
		return micrcode;
	}

	public void setMicrcode(String micrcode) {
		this.micrcode = micrcode;
	}

	public String getMergeifsc() {
		return mergeifsc;
	}

	public void setMergeifsc(String mergeifsc) {
		this.mergeifsc = mergeifsc;
	}

	public String getBankname() {
		return bankname;
	}

	public void setBankname(String bankname) {
		this.bankname = bankname;
	}

	public String getNmcode() {
		return nmcode;
	}

	public void setNmcode(String nmcode) {
		this.nmcode = nmcode;
	}

	public String getBranchname() {
		return branchname;
	}

	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}

	public String getOnersaccno() {
		return onersaccno;
	}

	public void setOnersaccno(String onersaccno) {
		this.onersaccno = onersaccno;
	}

	public String getOnersifsc() {
		return onersifsc;
	}

	public void setOnersifsc(String onersifsc) {
		this.onersifsc = onersifsc;
	}

	public String getOnersname() {
		return onersname;
	}

	public void setOnersname(String onersname) {
		this.onersname = onersname;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getDiscripancytag() {
		return discripancytag;
	}

	public void setDiscripancytag(String discripancytag) {
		this.discripancytag = discripancytag;
	}

	public String getAdddiscr() {
		return adddiscr;
	}

	public void setAdddiscr(String adddiscr) {
		this.adddiscr = adddiscr;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getGroupname() {
		return groupname;
	}

	public void setGroupname(String groupname) {
		this.groupname = groupname;
	}

	public String getSubgroup() {
		return subgroup;
	}

	public void setSubgroup(String subgroup) {
		this.subgroup = subgroup;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getCheque() {
		return Cheque;
	}

	public void setCheque(String cheque) {
		Cheque = cheque;
	}

	public String getPassbook() {
		return Passbook;
	}

	public void setPassbook(String passbook) {
		Passbook = passbook;
	}

	public String getBank() {
		return Bank;
	}

	public void setBank(String bank) {
		Bank = bank;
	}

	public String getRemarkby() {
		return remarkby;
	}

	public void setRemarkby(String remarkby) {
		this.remarkby = remarkby;
	}

	public String getRemarkstatus() {
		return remarkstatus;
	}

	public void setRemarkstatus(String remarkstatus) {
		this.remarkstatus = remarkstatus;
	}

	public String getRemarkdate() {
		return remarkdate;
	}

	public void setRemarkdate(String remarkdate) {
		this.remarkdate = remarkdate;
	}

	public String getOnersstatus() {
		return onersstatus;
	}

	public void setOnersstatus(String onersstatus) {
		this.onersstatus = onersstatus;
	}

	public String getProcessname() {
		return processname;
	}

	public void setProcessname(String processname) {
		this.processname = processname;
	}

	public String getTodaydate() {
		return todaydate;
	}

	public void setTodaydate(String todaydate) {
		this.todaydate = todaydate;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getSrno() {
		return srno;
	}

	public void setSrno(String srno) {
		this.srno = srno;
	}

	public String getApplicationno() {
		return applicationno;
	}

	public void setApplicationno(String applicationno) {
		this.applicationno = applicationno;
	}

	public String getSuspenseamt() {
		return suspenseamt;
	}

	public void setSuspenseamt(String suspenseamt) {
		this.suspenseamt = suspenseamt;
	}

	public String getBankproof() {
		return bankproof;
	}

	public void setBankproof(String bankproof) {
		this.bankproof = bankproof;
	}

	public String getNotesbyassignor() {
		return notesbyassignor;
	}

	public void setNotesbyassignor(String notesbyassignor) {
		this.notesbyassignor = notesbyassignor;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getPolicystatus() {
		return policystatus;
	}

	public void setPolicystatus(String policystatus) {
		this.policystatus = policystatus;
	}

	public String getNrenroind() {
		return nrenroind;
	}

	public void setNrenroind(String nrenroind) {
		this.nrenroind = nrenroind;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getBankStatus() {
		return bankStatus;
	}

	public void setBankStatus(String bankStatus) {
		this.bankStatus = bankStatus;
	}

	public String getBankRemarks() {
		return bankRemarks;
	}

	public void setBankRemarks(String bankRemarks) {
		this.bankRemarks = bankRemarks;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getFreshCases() {
		return freshCases;
	}

	public void setFreshCases(String freshCases) {
		this.freshCases = freshCases;
	}

	public String getReAssignCases() {
		return reAssignCases;
	}

	public void setReAssignCases(String reAssignCases) {
		this.reAssignCases = reAssignCases;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getCheckName() {
		return checkName;
	}

	public void setCheckName(String checkName) {
		this.checkName = checkName;
	}

	public String getHoldCallId() {
		return holdCallId;
	}

	public void setHoldCallId(String holdCallId) {
		this.holdCallId = holdCallId;
	}

	public String getHoldPolicyNo() {
		return holdPolicyNo;
	}

	public void setHoldPolicyNo(String holdPolicyNo) {
		this.holdPolicyNo = holdPolicyNo;
	}

	public String getHoldSource() {
		return holdSource;
	}

	public void setHoldSource(String holdSource) {
		this.holdSource = holdSource;
	}

	public String getHoldSubtype() {
		return holdSubtype;
	}

	public void setHoldSubtype(String holdSubtype) {
		this.holdSubtype = holdSubtype;
	}

	public String getHoldOwnerShip() {
		return holdOwnerShip;
	}

	public void setHoldOwnerShip(String holdOwnerShip) {
		this.holdOwnerShip = holdOwnerShip;
	}

	public String getHoldDepartment() {
		return holdDepartment;
	}

	public void setHoldDepartment(String holdDepartment) {
		this.holdDepartment = holdDepartment;
	}

	public String getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}

	public String getTransactionno() {
		return transactionno;
	}

	public void setTransactionno(String transactionno) {
		this.transactionno = transactionno;
	}

	public String getSplitNreNro() {
		return splitNreNro;
	}

	public void setSplitNreNro(String splitNreNro) {
		this.splitNreNro = splitNreNro;
	}

	public String getSplitPaymentMode() {
		return splitPaymentMode;
	}

	public void setSplitPaymentMode(String splitPaymentMode) {
		this.splitPaymentMode = splitPaymentMode;
	}

	public String getSplitAccNo() {
		return splitAccNo;
	}

	public void setSplitAccNo(String splitAccNo) {
		this.splitAccNo = splitAccNo;
	}

	public String getSplitIfscCode() {
		return splitIfscCode;
	}

	public void setSplitIfscCode(String splitIfscCode) {
		this.splitIfscCode = splitIfscCode;
	}

	public String getSplitFinalAmt() {
		return splitFinalAmt;
	}

	public void setSplitFinalAmt(String splitFinalAmt) {
		this.splitFinalAmt = splitFinalAmt;
	}

	public String getSplitMicrCode() {
		return splitMicrCode;
	}

	public void setSplitMicrCode(String splitMicrCode) {
		this.splitMicrCode = splitMicrCode;
	}

	public String getSplitMergeIfsc() {
		return splitMergeIfsc;
	}

	public void setSplitMergeIfsc(String splitMergeIfsc) {
		this.splitMergeIfsc = splitMergeIfsc;
	}

	public String getSplitBankName() {
		return splitBankName;
	}

	public void setSplitBankName(String splitBankName) {
		this.splitBankName = splitBankName;
	}

	public String getSplitNmCode() {
		return splitNmCode;
	}

	public void setSplitNmCode(String splitNmCode) {
		this.splitNmCode = splitNmCode;
	}

	public String getSplitBranchName() {
		return splitBranchName;
	}

	public void setSplitBranchName(String splitBranchName) {
		this.splitBranchName = splitBranchName;
	}

	public String getSplitPolicyNO() {
		return splitPolicyNO;
	}

	public void setSplitPolicyNO(String splitPolicyNO) {
		this.splitPolicyNO = splitPolicyNO;
	}

	public String getSplitCallId() {
		return splitCallId;
	}

	public void setSplitCallId(String splitCallId) {
		this.splitCallId = splitCallId;
	}

	public String getSplitPayment() {
		return splitPayment;
	}

	public void setSplitPayment(String splitPayment) {
		this.splitPayment = splitPayment;
	}

	public String getDePool() {
		return dePool;
	}

	public void setDePool(String dePool) {
		this.dePool = dePool;
	}

	public String getReOnePool() {
		return reOnePool;
	}

	public void setReOnePool(String reOnePool) {
		this.reOnePool = reOnePool;
	}

	public String getDiscrepancyPool() {
		return discrepancyPool;
	}

	public void setDiscrepancyPool(String discrepancyPool) {
		this.discrepancyPool = discrepancyPool;
	}

	public String getOkToProcess() {
		return okToProcess;
	}

	public void setOkToProcess(String okToProcess) {
		this.okToProcess = okToProcess;
	}

	public String getPartialOK() {
		return partialOK;
	}

	public void setPartialOK(String partialOK) {
		this.partialOK = partialOK;
	}

	public String getNeedToBeCheck() {
		return needToBeCheck;
	}

	public void setNeedToBeCheck(String needToBeCheck) {
		this.needToBeCheck = needToBeCheck;
	}

	public String getStopPayment() {
		return stopPayment;
	}

	public void setStopPayment(String stopPayment) {
		this.stopPayment = stopPayment;
	}

	public String getUnclaim() {
		return unclaim;
	}

	public void setUnclaim(String unclaim) {
		this.unclaim = unclaim;
	}

	public String getPaymentCreationPool() {
		return paymentCreationPool;
	}

	public void setPaymentCreationPool(String paymentCreationPool) {
		this.paymentCreationPool = paymentCreationPool;
	}

	public String getSplitProductCode() {
		return splitProductCode;
	}

	public void setSplitProductCode(String splitProductCode) {
		this.splitProductCode = splitProductCode;
	}

	public String getSplitPaymentReason() {
		return splitPaymentReason;
	}

	public void setSplitPaymentReason(String splitPaymentReason) {
		this.splitPaymentReason = splitPaymentReason;
	}

	public String getSplitPaymentType() {
		return splitPaymentType;
	}

	public void setSplitPaymentType(String splitPaymentType) {
		this.splitPaymentType = splitPaymentType;
	}

	public String getSplitRemarks() {
		return splitRemarks;
	}

	public void setSplitRemarks(String splitRemarks) {
		this.splitRemarks = splitRemarks;
	}

	public String getSplitBankProof() {
		return splitBankProof;
	}

	public void setSplitBankProof(String splitBankProof) {
		this.splitBankProof = splitBankProof;
	}

	public String getSplitdiscripancytag() {
		return splitdiscripancytag;
	}

	public void setSplitdiscripancytag(String splitdiscripancytag) {
		this.splitdiscripancytag = splitdiscripancytag;
	}

	public String getSplitadddiscr() {
		return splitadddiscr;
	}

	public void setSplitadddiscr(String splitadddiscr) {
		this.splitadddiscr = splitadddiscr;
	}

	public String getSplitlocation() {
		return splitlocation;
	}

	public void setSplitlocation(String splitlocation) {
		this.splitlocation = splitlocation;
	}

	public String getSplitgroupname() {
		return splitgroupname;
	}

	public void setSplitgroupname(String splitgroupname) {
		this.splitgroupname = splitgroupname;
	}

	public String getSplitassignee() {
		return splitassignee;
	}

	public void setSplitassignee(String splitassignee) {
		this.splitassignee = splitassignee;
	}

	public String getSplitsubgroup() {
		return splitsubgroup;
	}

	public void setSplitsubgroup(String splitsubgroup) {
		this.splitsubgroup = splitsubgroup;
	}

	public String getOtherRemarks() {
		return otherRemarks;
	}

	public void setOtherRemarks(String otherRemarks) {
		this.otherRemarks = otherRemarks;
	}

	public String getSplitTransactionNo() {
		return splitTransactionNo;
	}

	public void setSplitTransactionNo(String splitTransactionNo) {
		this.splitTransactionNo = splitTransactionNo;
	}

	public String getSplitPrnNO() {
		return splitPrnNO;
	}

	public void setSplitPrnNO(String splitPrnNO) {
		this.splitPrnNO = splitPrnNO;
	}

	public String getSplitotherRemarks() {
		return splitotherRemarks;
	}

	public void setSplitotherRemarks(String splitotherRemarks) {
		this.splitotherRemarks = splitotherRemarks;
	}

	public String getChqueType() {
		return chqueType;
	}

	public void setChqueType(String chqueType) {
		this.chqueType = chqueType;
	}

	public String getNotesbyAssignee() {
		return notesbyAssignee;
	}

	public void setNotesbyAssignee(String notesbyAssignee) {
		this.notesbyAssignee = notesbyAssignee;
	}

	@Override
	public String toString() {
		return "SruModel [policyno=" + policyno + ", callid=" + callid + ", mailredate=" + mailredate + ", assignby="
				+ assignby + ", custname=" + custname + ", productcode=" + productcode + ", paymentreason="
				+ paymentreason + ", paymenttype=" + paymenttype + ", clientid=" + clientid + ", finalamt=" + finalamt
				+ ", prnno=" + prnno + ", paymentmode=" + paymentmode + ", accountnumber=" + accountnumber
				+ ", ifsccode=" + ifsccode + ", instructions=" + instructions + ", assigneeId=" + assigneeId
				+ ", assignname=" + assignname + ", landate=" + landate + ", loanno=" + loanno + ", micrcode="
				+ micrcode + ", mergeifsc=" + mergeifsc + ", bankname=" + bankname + ", nmcode=" + nmcode
				+ ", branchname=" + branchname + ", onersaccno=" + onersaccno + ", onersifsc=" + onersifsc
				+ ", onersname=" + onersname + ", remark=" + remark + ", reason=" + reason + ", discripancytag="
				+ discripancytag + ", adddiscr=" + adddiscr + ", location=" + location + ", groupname=" + groupname
				+ ", subgroup=" + subgroup + ", assignee=" + assignee + ", Cheque=" + Cheque + ", Passbook=" + Passbook
				+ ", Bank=" + Bank + ", remarkby=" + remarkby + ", remarkstatus=" + remarkstatus + ", remarkdate="
				+ remarkdate + ", onersstatus=" + onersstatus + ", processname=" + processname + ", todaydate="
				+ todaydate + ", prn=" + prn + ", srno=" + srno + ", applicationno=" + applicationno + ", suspenseamt="
				+ suspenseamt + ", bankproof=" + bankproof + ", notesbyassignor=" + notesbyassignor + ", subtype="
				+ subtype + ", policystatus=" + policystatus + ", nrenroind=" + nrenroind + ", id=" + id
				+ ", bankStatus=" + bankStatus + ", bankRemarks=" + bankRemarks + ", remarks=" + remarks + ", empId="
				+ empId + ", freshCases=" + freshCases + ", reAssignCases=" + reAssignCases + ", total=" + total
				+ ", checkName=" + checkName + ", holdCallId=" + holdCallId + ", holdPolicyNo=" + holdPolicyNo
				+ ", holdSource=" + holdSource + ", holdSubtype=" + holdSubtype + ", holdOwnerShip=" + holdOwnerShip
				+ ", holdDepartment=" + holdDepartment + ", currentStatus=" + currentStatus + ", transactionno="
				+ transactionno + ", splitNreNro=" + splitNreNro + ", splitPaymentMode=" + splitPaymentMode
				+ ", splitAccNo=" + splitAccNo + ", splitIfscCode=" + splitIfscCode + ", splitFinalAmt=" + splitFinalAmt
				+ ", splitMicrCode=" + splitMicrCode + ", splitMergeIfsc=" + splitMergeIfsc + ", splitBankName="
				+ splitBankName + ", splitNmCode=" + splitNmCode + ", splitBranchName=" + splitBranchName
				+ ", splitPolicyNO=" + splitPolicyNO + ", splitCallId=" + splitCallId + ", splitPayment=" + splitPayment
				+ ", dePool=" + dePool + ", reOnePool=" + reOnePool + ", discrepancyPool=" + discrepancyPool
				+ ", okToProcess=" + okToProcess + ", partialOK=" + partialOK + ", needToBeCheck=" + needToBeCheck
				+ ", stopPayment=" + stopPayment + ", unclaim=" + unclaim + ", paymentCreationPool="
				+ paymentCreationPool + ", splitProductCode=" + splitProductCode + ", splitPaymentReason="
				+ splitPaymentReason + ", splitPaymentType=" + splitPaymentType + ", splitRemarks=" + splitRemarks
				+ ", splitBankProof=" + splitBankProof + ", splitdiscripancytag=" + splitdiscripancytag
				+ ", splitadddiscr=" + splitadddiscr + ", splitlocation=" + splitlocation + ", splitgroupname="
				+ splitgroupname + ", splitassignee=" + splitassignee + ", splitsubgroup=" + splitsubgroup
				+ ", otherRemarks=" + otherRemarks + ", splitTransactionNo=" + splitTransactionNo + ", splitPrnNO="
				+ splitPrnNO + ", splitotherRemarks=" + splitotherRemarks + ", chqueType=" + chqueType
				+ ", notesbyAssignee=" + notesbyAssignee + "]";
	}





}
