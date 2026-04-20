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
			nreNroIndication, discrepancyRaised, chequeCopy, passbook, bankStatement, payDate, authDate, clntNum,
			reqnNo, cheqNo, payAmt, reqnType, chdrNum, ttmprcNo, salutl, lgivName, lsurName, cltAddr01, cltAddr02,
			cltAddr03, cltAddr04, cltAddr05, landmark, cltpCode, rmblPhone, stdHome01, stdHome02, homePh01, homePh02,
			description, cntType, ctypeDes, agntNum, aggivName, agsurName, agntAd01, agntAd02, agntAd03, agntAd04,
			agntAd05, lndmark, pcode, grossPrem, pmiscChg, sduty, asgnInd, cpDate, sinstAmt, ptDate, splIndic, mbnkRef,
			rstaFlag, rinternet, emailOff, agstdHome01, agstdHome02, aghomePh01, aghomePh02, agemailOff, pymtSurc,
			adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07, adsc08, adsc09, adsc10, forAttOf, netAmt,
			bankAccKey, ifsc, bankKey, bankDesc, branchDesc, bankAccDsc, remitType, recDate, authCode, collAmt,
			statCode, cownNum, asgnNum, bnyClt, prmDetails, mlResInd, chdrStcdE, noteLine01, noteLine02, noteLine03,
			noteLine04, noteLine05, zisolName, descr, tdstot, gross, agclntNum, zmastrcd, mWPARemarkBy, mWPARemarkDate,
			prnRemarksBy, prnRemarksDate, reconsiledRemarkBy, reconsiledRemarkDate, discrpancyRemarkby,
			discrpancyRemarkDate, recordId, paytRefno, clarification, noc, lanno, nocDate, mergeIfsc, repatSusAmount,
			repatNREAmount, repatNROAmount, vPolicyNo, nroDeVpolicy, dENroNreNroIndication, dENropaymentMode,
			dENroAccountNo, dENroVaccount, dENroIFSCCode, deNroCustomerName, dENroMergeIfsc, dENroBankName, dENroNMCode,
			dENroBranchName, dENroDiscrepancyRaised, dENroChequeCopy, dENroPassbook, dENroBankStatement,
			dENroDiscrepancyTag, deNroRemarks, dENroNOc, dENroLanNO, dENroNocDate, factoryHouse, accountType, type,
			dispatchBy, instructions, gmid, sasCode, sasType, ownerId, groupname, subgroup, assignee, decision,
			assigneeResolveRemarkBy, assigneeResolveRemarkdate, multiTransRemarkBy, multiTransRemarkDate, reservedPool,
			otherReason, discrepancyRemark, currentStatus, holdFlag, unclaimRemarkBy, unclaimRemarkDate, oneRupeeFlag,
			holdRealeaseDate, holdDisc, ovdDocument , assignDate;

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

	
	
	public String getAssignDate() {
		return assignDate;
	}



	public void setAssignDate(String assignDate) {
		this.assignDate = assignDate;
	}



	public String getOvdDocument() {
		return ovdDocument;
	}

	public void setOvdDocument(String ovdDocument) {
		this.ovdDocument = ovdDocument;
	}

	public String getHoldRealeaseDate() {
		return holdRealeaseDate;
	}

	public void setHoldRealeaseDate(String holdRealeaseDate) {
		this.holdRealeaseDate = holdRealeaseDate;
	}

	public String getHoldDisc() {
		return holdDisc;
	}

	public void setHoldDisc(String holdDisc) {
		this.holdDisc = holdDisc;
	}

	public String getOneRupeeFlag() {
		return oneRupeeFlag;
	}

	public void setOneRupeeFlag(String oneRupeeFlag) {
		this.oneRupeeFlag = oneRupeeFlag;
	}

	public String getHoldFlag() {
		return holdFlag;
	}

	public void setHoldFlag(String holdFlag) {
		this.holdFlag = holdFlag;
	}

	public String getUnclaimRemarkBy() {
		return unclaimRemarkBy;
	}

	public void setUnclaimRemarkBy(String unclaimRemarkBy) {
		this.unclaimRemarkBy = unclaimRemarkBy;
	}

	public String getUnclaimRemarkDate() {
		return unclaimRemarkDate;
	}

	public void setUnclaimRemarkDate(String unclaimRemarkDate) {
		this.unclaimRemarkDate = unclaimRemarkDate;
	}

	public String getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}

	public String getDiscrepancyRemark() {
		return discrepancyRemark;
	}

	public void setDiscrepancyRemark(String discrepancyRemark) {
		this.discrepancyRemark = discrepancyRemark;
	}

	public String getOtherReason() {
		return otherReason;
	}

	public void setOtherReason(String otherReason) {
		this.otherReason = otherReason;
	}

	public String getReservedPool() {
		return reservedPool;
	}

	public void setReservedPool(String reservedPool) {
		this.reservedPool = reservedPool;
	}

	public String getMultiTransRemarkBy() {
		return multiTransRemarkBy;
	}

	public void setMultiTransRemarkBy(String multiTransRemarkBy) {
		this.multiTransRemarkBy = multiTransRemarkBy;
	}

	public String getMultiTransRemarkDate() {
		return multiTransRemarkDate;
	}

	public void setMultiTransRemarkDate(String multiTransRemarkDate) {
		this.multiTransRemarkDate = multiTransRemarkDate;
	}

	public String getAssigneeResolveRemarkBy() {
		return assigneeResolveRemarkBy;
	}

	public void setAssigneeResolveRemarkBy(String assigneeResolveRemarkBy) {
		this.assigneeResolveRemarkBy = assigneeResolveRemarkBy;
	}

	public String getAssigneeResolveRemarkdate() {
		return assigneeResolveRemarkdate;
	}

	public void setAssigneeResolveRemarkdate(String assigneeResolveRemarkdate) {
		this.assigneeResolveRemarkdate = assigneeResolveRemarkdate;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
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

	public String getFactoryHouse() {
		return factoryHouse;
	}

	public void setFactoryHouse(String factoryHouse) {
		this.factoryHouse = factoryHouse;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDispatchBy() {
		return dispatchBy;
	}

	public void setDispatchBy(String dispatchBy) {
		this.dispatchBy = dispatchBy;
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

	public String getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(String ownerId) {
		this.ownerId = ownerId;
	}

	public String getdENroNOc() {
		return dENroNOc;
	}

	public void setdENroNOc(String dENroNOc) {
		this.dENroNOc = dENroNOc;
	}

	public String getdENroLanNO() {
		return dENroLanNO;
	}

	public void setdENroLanNO(String dENroLanNO) {
		this.dENroLanNO = dENroLanNO;
	}

	public String getdENroNocDate() {
		return dENroNocDate;
	}

	public void setdENroNocDate(String dENroNocDate) {
		this.dENroNocDate = dENroNocDate;
	}

	public String getNroDeVpolicy() {
		return nroDeVpolicy;
	}

	public void setNroDeVpolicy(String nroDeVpolicy) {
		this.nroDeVpolicy = nroDeVpolicy;
	}

	public String getdENroNreNroIndication() {
		return dENroNreNroIndication;
	}

	public void setdENroNreNroIndication(String dENroNreNroIndication) {
		this.dENroNreNroIndication = dENroNreNroIndication;
	}

	public String getdENropaymentMode() {
		return dENropaymentMode;
	}

	public void setdENropaymentMode(String dENropaymentMode) {
		this.dENropaymentMode = dENropaymentMode;
	}

	public String getdENroAccountNo() {
		return dENroAccountNo;
	}

	public void setdENroAccountNo(String dENroAccountNo) {
		this.dENroAccountNo = dENroAccountNo;
	}

	public String getdENroVaccount() {
		return dENroVaccount;
	}

	public void setdENroVaccount(String dENroVaccount) {
		this.dENroVaccount = dENroVaccount;
	}

	public String getdENroIFSCCode() {
		return dENroIFSCCode;
	}

	public void setdENroIFSCCode(String dENroIFSCCode) {
		this.dENroIFSCCode = dENroIFSCCode;
	}

	public String getDeNroCustomerName() {
		return deNroCustomerName;
	}

	public void setDeNroCustomerName(String deNroCustomerName) {
		this.deNroCustomerName = deNroCustomerName;
	}

	public String getdENroMergeIfsc() {
		return dENroMergeIfsc;
	}

	public void setdENroMergeIfsc(String dENroMergeIfsc) {
		this.dENroMergeIfsc = dENroMergeIfsc;
	}

	public String getdENroBankName() {
		return dENroBankName;
	}

	public void setdENroBankName(String dENroBankName) {
		this.dENroBankName = dENroBankName;
	}

	public String getdENroNMCode() {
		return dENroNMCode;
	}

	public void setdENroNMCode(String dENroNMCode) {
		this.dENroNMCode = dENroNMCode;
	}

	public String getdENroBranchName() {
		return dENroBranchName;
	}

	public void setdENroBranchName(String dENroBranchName) {
		this.dENroBranchName = dENroBranchName;
	}

	public String getdENroDiscrepancyRaised() {
		return dENroDiscrepancyRaised;
	}

	public void setdENroDiscrepancyRaised(String dENroDiscrepancyRaised) {
		this.dENroDiscrepancyRaised = dENroDiscrepancyRaised;
	}

	public String getdENroChequeCopy() {
		return dENroChequeCopy;
	}

	public void setdENroChequeCopy(String dENroChequeCopy) {
		this.dENroChequeCopy = dENroChequeCopy;
	}

	public String getdENroPassbook() {
		return dENroPassbook;
	}

	public void setdENroPassbook(String dENroPassbook) {
		this.dENroPassbook = dENroPassbook;
	}

	public String getdENroBankStatement() {
		return dENroBankStatement;
	}

	public void setdENroBankStatement(String dENroBankStatement) {
		this.dENroBankStatement = dENroBankStatement;
	}

	public String getdENroDiscrepancyTag() {
		return dENroDiscrepancyTag;
	}

	public void setdENroDiscrepancyTag(String dENroDiscrepancyTag) {
		this.dENroDiscrepancyTag = dENroDiscrepancyTag;
	}

	public String getDeNroRemarks() {
		return deNroRemarks;
	}

	public void setDeNroRemarks(String deNroRemarks) {
		this.deNroRemarks = deNroRemarks;
	}

	public String getRepatSusAmount() {
		return repatSusAmount;
	}

	public void setRepatSusAmount(String repatSusAmount) {
		this.repatSusAmount = repatSusAmount;
	}

	public String getRepatNREAmount() {
		return repatNREAmount;
	}

	public void setRepatNREAmount(String repatNREAmount) {
		this.repatNREAmount = repatNREAmount;
	}

	public String getRepatNROAmount() {
		return repatNROAmount;
	}

	public void setRepatNROAmount(String repatNROAmount) {
		this.repatNROAmount = repatNROAmount;
	}

	public String getvPolicyNo() {
		return vPolicyNo;
	}

	public void setvPolicyNo(String vPolicyNo) {
		this.vPolicyNo = vPolicyNo;
	}

	public String getNoc() {
		return noc;
	}

	public String getMergeIfsc() {
		return mergeIfsc;
	}

	public void setMergeIfsc(String mergeIfsc) {
		this.mergeIfsc = mergeIfsc;
	}

	public void setNoc(String noc) {
		this.noc = noc;
	}

	public String getLanno() {
		return lanno;
	}

	public void setLanno(String lanno) {
		this.lanno = lanno;
	}

	public String getNocDate() {
		return nocDate;
	}

	public void setNocDate(String nocDate) {
		this.nocDate = nocDate;
	}

	public String getClarification() {
		return clarification;
	}

	public void setClarification(String clarification) {
		this.clarification = clarification;
	}

	public String getRecordId() {
		return recordId;
	}

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

	public String getPaytRefno() {
		return paytRefno;
	}

	public void setPaytRefno(String paytRefno) {
		this.paytRefno = paytRefno;
	}

	public String getDiscrpancyRemarkby() {
		return discrpancyRemarkby;
	}

	public void setDiscrpancyRemarkby(String discrpancyRemarkby) {
		this.discrpancyRemarkby = discrpancyRemarkby;
	}

	public String getDiscrpancyRemarkDate() {
		return discrpancyRemarkDate;
	}

	public void setDiscrpancyRemarkDate(String discrpancyRemarkDate) {
		this.discrpancyRemarkDate = discrpancyRemarkDate;
	}

	public String getmWPARemarkBy() {
		return mWPARemarkBy;
	}

	public void setmWPARemarkBy(String mWPARemarkBy) {
		this.mWPARemarkBy = mWPARemarkBy;
	}

	public String getmWPARemarkDate() {
		return mWPARemarkDate;
	}

	public void setmWPARemarkDate(String mWPARemarkDate) {
		this.mWPARemarkDate = mWPARemarkDate;
	}

	public String getPrnRemarksBy() {
		return prnRemarksBy;
	}

	public void setPrnRemarksBy(String prnRemarksBy) {
		this.prnRemarksBy = prnRemarksBy;
	}

	public String getPrnRemarksDate() {
		return prnRemarksDate;
	}

	public void setPrnRemarksDate(String prnRemarksDate) {
		this.prnRemarksDate = prnRemarksDate;
	}

	public String getReconsiledRemarkBy() {
		return reconsiledRemarkBy;
	}

	public void setReconsiledRemarkBy(String reconsiledRemarkBy) {
		this.reconsiledRemarkBy = reconsiledRemarkBy;
	}

	public String getReconsiledRemarkDate() {
		return reconsiledRemarkDate;
	}

	public void setReconsiledRemarkDate(String reconsiledRemarkDate) {
		this.reconsiledRemarkDate = reconsiledRemarkDate;
	}

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}

	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getClntNum() {
		return clntNum;
	}

	public void setClntNum(String clntNum) {
		this.clntNum = clntNum;
	}

	public String getReqnNo() {
		return reqnNo;
	}

	public void setReqnNo(String reqnNo) {
		this.reqnNo = reqnNo;
	}

	public String getCheqNo() {
		return cheqNo;
	}

	public void setCheqNo(String cheqNo) {
		this.cheqNo = cheqNo;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getReqnType() {
		return reqnType;
	}

	public void setReqnType(String reqnType) {
		this.reqnType = reqnType;
	}

	public String getChdrNum() {
		return chdrNum;
	}

	public void setChdrNum(String chdrNum) {
		this.chdrNum = chdrNum;
	}

	public String getTtmprcNo() {
		return ttmprcNo;
	}

	public void setTtmprcNo(String ttmprcNo) {
		this.ttmprcNo = ttmprcNo;
	}

	public String getSalutl() {
		return salutl;
	}

	public void setSalutl(String salutl) {
		this.salutl = salutl;
	}

	public String getLgivName() {
		return lgivName;
	}

	public void setLgivName(String lgivName) {
		this.lgivName = lgivName;
	}

	public String getLsurName() {
		return lsurName;
	}

	public void setLsurName(String lsurName) {
		this.lsurName = lsurName;
	}

	public String getCltAddr01() {
		return cltAddr01;
	}

	public void setCltAddr01(String cltAddr01) {
		this.cltAddr01 = cltAddr01;
	}

	public String getCltAddr02() {
		return cltAddr02;
	}

	public void setCltAddr02(String cltAddr02) {
		this.cltAddr02 = cltAddr02;
	}

	public String getCltAddr03() {
		return cltAddr03;
	}

	public void setCltAddr03(String cltAddr03) {
		this.cltAddr03 = cltAddr03;
	}

	public String getCltAddr04() {
		return cltAddr04;
	}

	public void setCltAddr04(String cltAddr04) {
		this.cltAddr04 = cltAddr04;
	}

	public String getCltAddr05() {
		return cltAddr05;
	}

	public void setCltAddr05(String cltAddr05) {
		this.cltAddr05 = cltAddr05;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public String getCltpCode() {
		return cltpCode;
	}

	public void setCltpCode(String cltpCode) {
		this.cltpCode = cltpCode;
	}

	public String getRmblPhone() {
		return rmblPhone;
	}

	public void setRmblPhone(String rmblPhone) {
		this.rmblPhone = rmblPhone;
	}

	public String getStdHome01() {
		return stdHome01;
	}

	public void setStdHome01(String stdHome01) {
		this.stdHome01 = stdHome01;
	}

	public String getStdHome02() {
		return stdHome02;
	}

	public void setStdHome02(String stdHome02) {
		this.stdHome02 = stdHome02;
	}

	public String getHomePh01() {
		return homePh01;
	}

	public void setHomePh01(String homePh01) {
		this.homePh01 = homePh01;
	}

	public String getHomePh02() {
		return homePh02;
	}

	public void setHomePh02(String homePh02) {
		this.homePh02 = homePh02;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCntType() {
		return cntType;
	}

	public void setCntType(String cntType) {
		this.cntType = cntType;
	}

	public String getCtypeDes() {
		return ctypeDes;
	}

	public void setCtypeDes(String ctypeDes) {
		this.ctypeDes = ctypeDes;
	}

	public String getAgntNum() {
		return agntNum;
	}

	public void setAgntNum(String agntNum) {
		this.agntNum = agntNum;
	}

	public String getAggivName() {
		return aggivName;
	}

	public void setAggivName(String aggivName) {
		this.aggivName = aggivName;
	}

	public String getAgsurName() {
		return agsurName;
	}

	public void setAgsurName(String agsurName) {
		this.agsurName = agsurName;
	}

	public String getAgntAd01() {
		return agntAd01;
	}

	public void setAgntAd01(String agntAd01) {
		this.agntAd01 = agntAd01;
	}

	public String getAgntAd02() {
		return agntAd02;
	}

	public void setAgntAd02(String agntAd02) {
		this.agntAd02 = agntAd02;
	}

	public String getAgntAd03() {
		return agntAd03;
	}

	public void setAgntAd03(String agntAd03) {
		this.agntAd03 = agntAd03;
	}

	public String getAgntAd04() {
		return agntAd04;
	}

	public void setAgntAd04(String agntAd04) {
		this.agntAd04 = agntAd04;
	}

	public String getAgntAd05() {
		return agntAd05;
	}

	public void setAgntAd05(String agntAd05) {
		this.agntAd05 = agntAd05;
	}

	public String getLndmark() {
		return lndmark;
	}

	public void setLndmark(String lndmark) {
		this.lndmark = lndmark;
	}

	public String getPcode() {
		return pcode;
	}

	public void setPcode(String pcode) {
		this.pcode = pcode;
	}

	public String getGrossPrem() {
		return grossPrem;
	}

	public void setGrossPrem(String grossPrem) {
		this.grossPrem = grossPrem;
	}

	public String getPmiscChg() {
		return pmiscChg;
	}

	public void setPmiscChg(String pmiscChg) {
		this.pmiscChg = pmiscChg;
	}

	public String getSduty() {
		return sduty;
	}

	public void setSduty(String sduty) {
		this.sduty = sduty;
	}

	public String getAsgnInd() {
		return asgnInd;
	}

	public void setAsgnInd(String asgnInd) {
		this.asgnInd = asgnInd;
	}

	public String getCpDate() {
		return cpDate;
	}

	public void setCpDate(String cpDate) {
		this.cpDate = cpDate;
	}

	public String getSinstAmt() {
		return sinstAmt;
	}

	public void setSinstAmt(String sinstAmt) {
		this.sinstAmt = sinstAmt;
	}

	public String getPtDate() {
		return ptDate;
	}

	public void setPtDate(String ptDate) {
		this.ptDate = ptDate;
	}

	public String getSplIndic() {
		return splIndic;
	}

	public void setSplIndic(String splIndic) {
		this.splIndic = splIndic;
	}

	public String getMbnkRef() {
		return mbnkRef;
	}

	public void setMbnkRef(String mbnkRef) {
		this.mbnkRef = mbnkRef;
	}

	public String getRstaFlag() {
		return rstaFlag;
	}

	public void setRstaFlag(String rstaFlag) {
		this.rstaFlag = rstaFlag;
	}

	public String getRinternet() {
		return rinternet;
	}

	public void setRinternet(String rinternet) {
		this.rinternet = rinternet;
	}

	public String getEmailOff() {
		return emailOff;
	}

	public void setEmailOff(String emailOff) {
		this.emailOff = emailOff;
	}

	public String getAgstdHome01() {
		return agstdHome01;
	}

	public void setAgstdHome01(String agstdHome01) {
		this.agstdHome01 = agstdHome01;
	}

	public String getAgstdHome02() {
		return agstdHome02;
	}

	public void setAgstdHome02(String agstdHome02) {
		this.agstdHome02 = agstdHome02;
	}

	public String getAghomePh01() {
		return aghomePh01;
	}

	public void setAghomePh01(String aghomePh01) {
		this.aghomePh01 = aghomePh01;
	}

	public String getAghomePh02() {
		return aghomePh02;
	}

	public void setAghomePh02(String aghomePh02) {
		this.aghomePh02 = aghomePh02;
	}

	public String getAgemailOff() {
		return agemailOff;
	}

	public void setAgemailOff(String agemailOff) {
		this.agemailOff = agemailOff;
	}

	public String getPymtSurc() {
		return pymtSurc;
	}

	public void setPymtSurc(String pymtSurc) {
		this.pymtSurc = pymtSurc;
	}

	public String getAdsc01() {
		return adsc01;
	}

	public void setAdsc01(String adsc01) {
		this.adsc01 = adsc01;
	}

	public String getAdsc02() {
		return adsc02;
	}

	public void setAdsc02(String adsc02) {
		this.adsc02 = adsc02;
	}

	public String getAdsc03() {
		return adsc03;
	}

	public void setAdsc03(String adsc03) {
		this.adsc03 = adsc03;
	}

	public String getAdsc04() {
		return adsc04;
	}

	public void setAdsc04(String adsc04) {
		this.adsc04 = adsc04;
	}

	public String getAdsc05() {
		return adsc05;
	}

	public void setAdsc05(String adsc05) {
		this.adsc05 = adsc05;
	}

	public String getAdsc06() {
		return adsc06;
	}

	public void setAdsc06(String adsc06) {
		this.adsc06 = adsc06;
	}

	public String getAdsc07() {
		return adsc07;
	}

	public void setAdsc07(String adsc07) {
		this.adsc07 = adsc07;
	}

	public String getAdsc08() {
		return adsc08;
	}

	public void setAdsc08(String adsc08) {
		this.adsc08 = adsc08;
	}

	public String getAdsc09() {
		return adsc09;
	}

	public void setAdsc09(String adsc09) {
		this.adsc09 = adsc09;
	}

	public String getAdsc10() {
		return adsc10;
	}

	public void setAdsc10(String adsc10) {
		this.adsc10 = adsc10;
	}

	public String getForAttOf() {
		return forAttOf;
	}

	public void setForAttOf(String forAttOf) {
		this.forAttOf = forAttOf;
	}

	public String getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
	}

	public String getBankAccKey() {
		return bankAccKey;
	}

	public void setBankAccKey(String bankAccKey) {
		this.bankAccKey = bankAccKey;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getBankKey() {
		return bankKey;
	}

	public void setBankKey(String bankKey) {
		this.bankKey = bankKey;
	}

	public String getBankDesc() {
		return bankDesc;
	}

	public void setBankDesc(String bankDesc) {
		this.bankDesc = bankDesc;
	}

	public String getBranchDesc() {
		return branchDesc;
	}

	public void setBranchDesc(String branchDesc) {
		this.branchDesc = branchDesc;
	}

	public String getBankAccDsc() {
		return bankAccDsc;
	}

	public void setBankAccDsc(String bankAccDsc) {
		this.bankAccDsc = bankAccDsc;
	}

	public String getRemitType() {
		return remitType;
	}

	public void setRemitType(String remitType) {
		this.remitType = remitType;
	}

	public String getRecDate() {
		return recDate;
	}

	public void setRecDate(String recDate) {
		this.recDate = recDate;
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getCollAmt() {
		return collAmt;
	}

	public void setCollAmt(String collAmt) {
		this.collAmt = collAmt;
	}

	public String getStatCode() {
		return statCode;
	}

	public void setStatCode(String statCode) {
		this.statCode = statCode;
	}

	public String getCownNum() {
		return cownNum;
	}

	public void setCownNum(String cownNum) {
		this.cownNum = cownNum;
	}

	public String getAsgnNum() {
		return asgnNum;
	}

	public void setAsgnNum(String asgnNum) {
		this.asgnNum = asgnNum;
	}

	public String getBnyClt() {
		return bnyClt;
	}

	public void setBnyClt(String bnyClt) {
		this.bnyClt = bnyClt;
	}

	public String getPrmDetails() {
		return prmDetails;
	}

	public void setPrmDetails(String prmDetails) {
		this.prmDetails = prmDetails;
	}

	public String getMlResInd() {
		return mlResInd;
	}

	public void setMlResInd(String mlResInd) {
		this.mlResInd = mlResInd;
	}

	public String getChdrStcdE() {
		return chdrStcdE;
	}

	public void setChdrStcdE(String chdrStcdE) {
		this.chdrStcdE = chdrStcdE;
	}

	public String getNoteLine01() {
		return noteLine01;
	}

	public void setNoteLine01(String noteLine01) {
		this.noteLine01 = noteLine01;
	}

	public String getNoteLine02() {
		return noteLine02;
	}

	public void setNoteLine02(String noteLine02) {
		this.noteLine02 = noteLine02;
	}

	public String getNoteLine03() {
		return noteLine03;
	}

	public void setNoteLine03(String noteLine03) {
		this.noteLine03 = noteLine03;
	}

	public String getNoteLine04() {
		return noteLine04;
	}

	public void setNoteLine04(String noteLine04) {
		this.noteLine04 = noteLine04;
	}

	public String getNoteLine05() {
		return noteLine05;
	}

	public void setNoteLine05(String noteLine05) {
		this.noteLine05 = noteLine05;
	}

	public String getZisolName() {
		return zisolName;
	}

	public void setZisolName(String zisolName) {
		this.zisolName = zisolName;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getTdstot() {
		return tdstot;
	}

	public void setTdstot(String tdstot) {
		this.tdstot = tdstot;
	}

	public String getGross() {
		return gross;
	}

	public void setGross(String gross) {
		this.gross = gross;
	}

	public String getAgclntNum() {
		return agclntNum;
	}

	public void setAgclntNum(String agclntNum) {
		this.agclntNum = agclntNum;
	}

	public String getZmastrcd() {
		return zmastrcd;
	}

	public void setZmastrcd(String zmastrcd) {
		this.zmastrcd = zmastrcd;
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
				+ ", passbook=" + passbook + ", bankStatement=" + bankStatement + ", payDate=" + payDate + ", authDate="
				+ authDate + ", clntNum=" + clntNum + ", reqnNo=" + reqnNo + ", cheqNo=" + cheqNo + ", payAmt=" + payAmt
				+ ", reqnType=" + reqnType + ", chdrNum=" + chdrNum + ", ttmprcNo=" + ttmprcNo + ", salutl=" + salutl
				+ ", lgivName=" + lgivName + ", lsurName=" + lsurName + ", cltAddr01=" + cltAddr01 + ", cltAddr02="
				+ cltAddr02 + ", cltAddr03=" + cltAddr03 + ", cltAddr04=" + cltAddr04 + ", cltAddr05=" + cltAddr05
				+ ", landmark=" + landmark + ", cltpCode=" + cltpCode + ", rmblPhone=" + rmblPhone + ", stdHome01="
				+ stdHome01 + ", stdHome02=" + stdHome02 + ", homePh01=" + homePh01 + ", homePh02=" + homePh02
				+ ", description=" + description + ", cntType=" + cntType + ", ctypeDes=" + ctypeDes + ", agntNum="
				+ agntNum + ", aggivName=" + aggivName + ", agsurName=" + agsurName + ", agntAd01=" + agntAd01
				+ ", agntAd02=" + agntAd02 + ", agntAd03=" + agntAd03 + ", agntAd04=" + agntAd04 + ", agntAd05="
				+ agntAd05 + ", lndmark=" + lndmark + ", pcode=" + pcode + ", grossPrem=" + grossPrem + ", pmiscChg="
				+ pmiscChg + ", sduty=" + sduty + ", asgnInd=" + asgnInd + ", cpDate=" + cpDate + ", sinstAmt="
				+ sinstAmt + ", ptDate=" + ptDate + ", splIndic=" + splIndic + ", mbnkRef=" + mbnkRef + ", rstaFlag="
				+ rstaFlag + ", rinternet=" + rinternet + ", emailOff=" + emailOff + ", agstdHome01=" + agstdHome01
				+ ", agstdHome02=" + agstdHome02 + ", aghomePh01=" + aghomePh01 + ", aghomePh02=" + aghomePh02
				+ ", agemailOff=" + agemailOff + ", pymtSurc=" + pymtSurc + ", adsc01=" + adsc01 + ", adsc02=" + adsc02
				+ ", adsc03=" + adsc03 + ", adsc04=" + adsc04 + ", adsc05=" + adsc05 + ", adsc06=" + adsc06
				+ ", adsc07=" + adsc07 + ", adsc08=" + adsc08 + ", adsc09=" + adsc09 + ", adsc10=" + adsc10
				+ ", forAttOf=" + forAttOf + ", netAmt=" + netAmt + ", bankAccKey=" + bankAccKey + ", ifsc=" + ifsc
				+ ", bankKey=" + bankKey + ", bankDesc=" + bankDesc + ", branchDesc=" + branchDesc + ", bankAccDsc="
				+ bankAccDsc + ", remitType=" + remitType + ", recDate=" + recDate + ", authCode=" + authCode
				+ ", collAmt=" + collAmt + ", statCode=" + statCode + ", cownNum=" + cownNum + ", asgnNum=" + asgnNum
				+ ", bnyClt=" + bnyClt + ", prmDetails=" + prmDetails + ", mlResInd=" + mlResInd + ", chdrStcdE="
				+ chdrStcdE + ", noteLine01=" + noteLine01 + ", noteLine02=" + noteLine02 + ", noteLine03=" + noteLine03
				+ ", noteLine04=" + noteLine04 + ", noteLine05=" + noteLine05 + ", zisolName=" + zisolName + ", descr="
				+ descr + ", tdstot=" + tdstot + ", gross=" + gross + ", agclntNum=" + agclntNum + ", zmastrcd="
				+ zmastrcd + ", mWPARemarkBy=" + mWPARemarkBy + ", mWPARemarkDate=" + mWPARemarkDate + ", prnRemarksBy="
				+ prnRemarksBy + ", prnRemarksDate=" + prnRemarksDate + ", reconsiledRemarkBy=" + reconsiledRemarkBy
				+ ", reconsiledRemarkDate=" + reconsiledRemarkDate + ", discrpancyRemarkby=" + discrpancyRemarkby
				+ ", discrpancyRemarkDate=" + discrpancyRemarkDate + ", recordId=" + recordId + ", paytRefno="
				+ paytRefno + ", clarification=" + clarification + ", noc=" + noc + ", lanno=" + lanno + ", nocDate="
				+ nocDate + ", mergeIfsc=" + mergeIfsc + ", repatSusAmount=" + repatSusAmount + ", repatNREAmount="
				+ repatNREAmount + ", repatNROAmount=" + repatNROAmount + ", vPolicyNo=" + vPolicyNo + ", nroDeVpolicy="
				+ nroDeVpolicy + ", dENroNreNroIndication=" + dENroNreNroIndication + ", dENropaymentMode="
				+ dENropaymentMode + ", dENroAccountNo=" + dENroAccountNo + ", dENroVaccount=" + dENroVaccount
				+ ", dENroIFSCCode=" + dENroIFSCCode + ", deNroCustomerName=" + deNroCustomerName + ", dENroMergeIfsc="
				+ dENroMergeIfsc + ", dENroBankName=" + dENroBankName + ", dENroNMCode=" + dENroNMCode
				+ ", dENroBranchName=" + dENroBranchName + ", dENroDiscrepancyRaised=" + dENroDiscrepancyRaised
				+ ", dENroChequeCopy=" + dENroChequeCopy + ", dENroPassbook=" + dENroPassbook + ", dENroBankStatement="
				+ dENroBankStatement + ", dENroDiscrepancyTag=" + dENroDiscrepancyTag + ", deNroRemarks=" + deNroRemarks
				+ ", dENroNOc=" + dENroNOc + ", dENroLanNO=" + dENroLanNO + ", dENroNocDate=" + dENroNocDate
				+ ", factoryHouse=" + factoryHouse + ", accountType=" + accountType + ", type=" + type + ", dispatchBy="
				+ dispatchBy + ", instructions=" + instructions + ", gmid=" + gmid + ", sasCode=" + sasCode
				+ ", sasType=" + sasType + ", ownerId=" + ownerId + ", groupname=" + groupname + ", subgroup="
				+ subgroup + ", assignee=" + assignee + ", decision=" + decision + ", assigneeResolveRemarkBy="
				+ assigneeResolveRemarkBy + ", assigneeResolveRemarkdate=" + assigneeResolveRemarkdate
				+ ", multiTransRemarkBy=" + multiTransRemarkBy + ", multiTransRemarkDate=" + multiTransRemarkDate
				+ ", reservedPool=" + reservedPool + ", otherReason=" + otherReason + ", discrepancyRemark="
				+ discrepancyRemark + ", currentStatus=" + currentStatus + ", holdFlag=" + holdFlag
				+ ", unclaimRemarkBy=" + unclaimRemarkBy + ", unclaimRemarkDate=" + unclaimRemarkDate + "]";
	}

	public ChequeReprocessingModel(String policyNo, String callId) { // 2
		super(); // screen capture data file
		this.policyNo = policyNo;
		this.callId = callId;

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
		super(); // 4
		this.policyNo = policyNo;
		this.clientNumber = clientNumber;
		this.custFullName = custFullName;
		this.dateDeath = dateDeath;
	}

	public ChequeReprocessingModel(String policyNo, String assigneeId, String assigneeName) {
		super(); // 3
		this.policyNo = policyNo;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
	}

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String days, String basePrn,
			String status, String ageing, String reason, String ownershhip) { // 9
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
			String days, String ownershhip) { // scwf 5k 7
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.days = days;
		this.ownershhip = ownershhip;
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
			String amt1, String trnNo2, String amt2, String trnNo3, String amt3, String trnNo4, String amt4,
			String trnNo5, String amt5, String remarksBy, String basAmount, String incAmount, String basePrn,
			String incPrn, String remarks) { // unclaim renistment 20
		super();
		this.recvdDate = recvdDate;
		this.currentDate = currentDate;
		this.callId = callId;
		this.policyNo = policyNo;
		this.trnNo1 = trnNo1;
		this.amt1 = amt1;
		this.trnNo2 = trnNo2;
		this.amt2 = amt2;
		this.trnNo3 = trnNo3;
		this.amt3 = amt3;
		this.trnNo4 = trnNo4;
		this.amt4 = amt4;
		this.trnNo5 = trnNo5;
		this.amt5 = amt5;
		this.remarksBy = remarksBy;
		this.basAmount = basAmount;
		this.incAmount = incAmount;
		this.basePrn = basePrn;
		this.incPrn = incPrn;
		this.remarks = remarks;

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
			String chequeCopy, String passbook, String bankStatement, String payDate, String authDate, String clntNum,
			String reqnNo, String cheqNo, String payAmt, String reqnType, String chdrNum, String ttmprcNo,
			String salutl, String lgivName, String lsurName, String cltAddr01, String cltAddr02, String cltAddr03,
			String cltAddr04, String cltAddr05, String landmark, String cltpCode, String rmblPhone, String stdHome01,
			String stdHome02, String homePh01, String homePh02, String description, String cntType, String ctypeDes,
			String agntNum, String aggivName, String agsurName, String agntAd01, String agntAd02, String agntAd03,
			String agntAd04, String agntAd05, String lndmark, String pcode, String grossPrem, String pmiscChg,
			String sduty, String asgnInd, String cpDate, String sinstAmt, String ptDate, String splIndic,
			String mbnkRef, String rstaFlag, String rinternet, String emailOff, String agstdHome01, String agstdHome02,
			String aghomePh01, String aghomePh02, String agemailOff, String pymtSurc, String adsc01, String adsc02,
			String adsc03, String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09,
			String adsc10, String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey,
			String bankDesc, String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode,
			String collAmt, String statCode, String cownNum, String asgnNum, String bnyClt, String prmDetails,
			String mlResInd, String chdrStcdE, String noteLine01, String noteLine02, String noteLine03,
			String noteLine04, String noteLine05, String zisolName, String descr, String tdstot, String gross,
			String agclntNum, String zmastrcd, String mWPARemarkBy, String mWPARemarkDate, String prnRemarksBy,
			String prnRemarksDate, String reconsiledRemarkBy, String reconsiledRemarkDate, String discrpancyRemarkby,
			String discrpancyRemarkDate, String recordId, String paytRefno, String clarification, String noc,
			String lanno, String nocDate, String mergeIfsc, String repatSusAmount, String repatNREAmount,
			String repatNROAmount, String vPolicyNo, String nroDeVpolicy, String dENroNreNroIndication,
			String dENropaymentMode, String dENroAccountNo, String dENroVaccount, String dENroIFSCCode,
			String deNroCustomerName, String dENroMergeIfsc, String dENroBankName, String dENroNMCode,
			String dENroBranchName, String dENroDiscrepancyRaised, String dENroChequeCopy, String dENroPassbook,
			String dENroBankStatement, String dENroDiscrepancyTag, String deNroRemarks, String dENroNOc,
			String dENroLanNO, String dENroNocDate, String factoryHouse, String accountType, String type,
			String dispatchBy, String instructions, String gmid, String sasCode, String sasType, String ownerId,
			String groupname, String subgroup, String assignee, String decision, String assigneeResolveRemarkBy,
			String assigneeResolveRemarkdate, String multiTransRemarkBy, String multiTransRemarkDate,
			String reservedPool, String otherReason, String discrepancyRemark, String currentStatus, String holdFlag,
			String unclaimRemarkBy, String unclaimRemarkDate) { // all value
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
		this.payDate = payDate;
		this.authDate = authDate;
		this.clntNum = clntNum;
		this.reqnNo = reqnNo;
		this.cheqNo = cheqNo;
		this.payAmt = payAmt;
		this.reqnType = reqnType;
		this.chdrNum = chdrNum;
		this.ttmprcNo = ttmprcNo;
		this.salutl = salutl;
		this.lgivName = lgivName;
		this.lsurName = lsurName;
		this.cltAddr01 = cltAddr01;
		this.cltAddr02 = cltAddr02;
		this.cltAddr03 = cltAddr03;
		this.cltAddr04 = cltAddr04;
		this.cltAddr05 = cltAddr05;
		this.landmark = landmark;
		this.cltpCode = cltpCode;
		this.rmblPhone = rmblPhone;
		this.stdHome01 = stdHome01;
		this.stdHome02 = stdHome02;
		this.homePh01 = homePh01;
		this.homePh02 = homePh02;
		this.description = description;
		this.cntType = cntType;
		this.ctypeDes = ctypeDes;
		this.agntNum = agntNum;
		this.aggivName = aggivName;
		this.agsurName = agsurName;
		this.agntAd01 = agntAd01;
		this.agntAd02 = agntAd02;
		this.agntAd03 = agntAd03;
		this.agntAd04 = agntAd04;
		this.agntAd05 = agntAd05;
		this.lndmark = lndmark;
		this.pcode = pcode;
		this.grossPrem = grossPrem;
		this.pmiscChg = pmiscChg;
		this.sduty = sduty;
		this.asgnInd = asgnInd;
		this.cpDate = cpDate;
		this.sinstAmt = sinstAmt;
		this.ptDate = ptDate;
		this.splIndic = splIndic;
		this.mbnkRef = mbnkRef;
		this.rstaFlag = rstaFlag;
		this.rinternet = rinternet;
		this.emailOff = emailOff;
		this.agstdHome01 = agstdHome01;
		this.agstdHome02 = agstdHome02;
		this.aghomePh01 = aghomePh01;
		this.aghomePh02 = aghomePh02;
		this.agemailOff = agemailOff;
		this.pymtSurc = pymtSurc;
		this.adsc01 = adsc01;
		this.adsc02 = adsc02;
		this.adsc03 = adsc03;
		this.adsc04 = adsc04;
		this.adsc05 = adsc05;
		this.adsc06 = adsc06;
		this.adsc07 = adsc07;
		this.adsc08 = adsc08;
		this.adsc09 = adsc09;
		this.adsc10 = adsc10;
		this.forAttOf = forAttOf;
		this.netAmt = netAmt;
		this.bankAccKey = bankAccKey;
		this.ifsc = ifsc;
		this.bankKey = bankKey;
		this.bankDesc = bankDesc;
		this.branchDesc = branchDesc;
		this.bankAccDsc = bankAccDsc;
		this.remitType = remitType;
		this.recDate = recDate;
		this.authCode = authCode;
		this.collAmt = collAmt;
		this.statCode = statCode;
		this.cownNum = cownNum;
		this.asgnNum = asgnNum;
		this.bnyClt = bnyClt;
		this.prmDetails = prmDetails;
		this.mlResInd = mlResInd;
		this.chdrStcdE = chdrStcdE;
		this.noteLine01 = noteLine01;
		this.noteLine02 = noteLine02;
		this.noteLine03 = noteLine03;
		this.noteLine04 = noteLine04;
		this.noteLine05 = noteLine05;
		this.zisolName = zisolName;
		this.descr = descr;
		this.tdstot = tdstot;
		this.gross = gross;
		this.agclntNum = agclntNum;
		this.zmastrcd = zmastrcd;
		this.mWPARemarkBy = mWPARemarkBy;
		this.mWPARemarkDate = mWPARemarkDate;
		this.prnRemarksBy = prnRemarksBy;
		this.prnRemarksDate = prnRemarksDate;
		this.reconsiledRemarkBy = reconsiledRemarkBy;
		this.reconsiledRemarkDate = reconsiledRemarkDate;
		this.discrpancyRemarkby = discrpancyRemarkby;
		this.discrpancyRemarkDate = discrpancyRemarkDate;
		this.recordId = recordId;
		this.paytRefno = paytRefno;
		this.clarification = clarification;
		this.noc = noc;
		this.lanno = lanno;
		this.nocDate = nocDate;
		this.mergeIfsc = mergeIfsc;
		this.repatSusAmount = repatSusAmount;
		this.repatNREAmount = repatNREAmount;
		this.repatNROAmount = repatNROAmount;
		this.vPolicyNo = vPolicyNo;
		this.nroDeVpolicy = nroDeVpolicy;
		this.dENroNreNroIndication = dENroNreNroIndication;
		this.dENropaymentMode = dENropaymentMode;
		this.dENroAccountNo = dENroAccountNo;
		this.dENroVaccount = dENroVaccount;
		this.dENroIFSCCode = dENroIFSCCode;
		this.deNroCustomerName = deNroCustomerName;
		this.dENroMergeIfsc = dENroMergeIfsc;
		this.dENroBankName = dENroBankName;
		this.dENroNMCode = dENroNMCode;
		this.dENroBranchName = dENroBranchName;
		this.dENroDiscrepancyRaised = dENroDiscrepancyRaised;
		this.dENroChequeCopy = dENroChequeCopy;
		this.dENroPassbook = dENroPassbook;
		this.dENroBankStatement = dENroBankStatement;
		this.dENroDiscrepancyTag = dENroDiscrepancyTag;
		this.deNroRemarks = deNroRemarks;
		this.dENroNOc = dENroNOc;
		this.dENroLanNO = dENroLanNO;
		this.dENroNocDate = dENroNocDate;
		this.factoryHouse = factoryHouse;
		this.accountType = accountType;
		this.type = type;
		this.dispatchBy = dispatchBy;
		this.instructions = instructions;
		this.gmid = gmid;
		this.sasCode = sasCode;
		this.sasType = sasType;
		this.ownerId = ownerId;
		this.groupname = groupname;
		this.subgroup = subgroup;
		this.assignee = assignee;
		this.decision = decision;
		this.assigneeResolveRemarkBy = assigneeResolveRemarkBy;
		this.assigneeResolveRemarkdate = assigneeResolveRemarkdate;
		this.multiTransRemarkBy = multiTransRemarkBy;
		this.multiTransRemarkDate = multiTransRemarkDate;
		this.reservedPool = reservedPool;
		this.otherReason = otherReason;
		this.discrepancyRemark = discrepancyRemark;
		this.currentStatus = currentStatus;
		this.holdFlag = holdFlag;
		this.unclaimRemarkBy = unclaimRemarkBy;
		this.unclaimRemarkDate = unclaimRemarkDate;
	}

	public ChequeReprocessingModel(String currentStatus) {
		super();
		this.currentStatus = currentStatus;
	}
//
//	public ChequeReprocessingModel(String currentDate, String recvdDate, String subType, String callCategory,
//			String callId, String policyNo, String callSource, String policyStatus, String location1, String state,
//			String callDesc, String days, String ageing, String tATStatus, String recvdBy, String callSourceRef,
//			String productCode, String ownershhip, String status, String discrepancyTag, String basePrn,
//			String accountNo, String ifscCode, String nMCode, String reqnType, String clientNumber, String custFullName,
//			String assigneeName, String assigneeId, String oldPrnRecon, String chequeNo, String chequeDate,
//			String amount, String status2, String paymentReason,String holdRealeaseDate,String holdDisc, String repatalert, String oneRsCreditRemarks,
//			String oneRsCheckingName,String ovdDocument, String indicator,String authDate, String holdReason, String reason,String zmastrcd,
//			String department) { // MIS 47
//		super();
//		this.currentDate = currentDate;
//		this.recvdDate = recvdDate;
//		this.subType = subType;
//		this.callCategory = callCategory;
//		this.callId = callId;
//		this.policyNo = policyNo;
//		this.callSource = callSource;
//		this.policyStatus = policyStatus;
//		this.location1 = location1;
//		this.state = state;
//		this.callDesc = callDesc;
//		this.days = days;
//		this.ageing = ageing;
//		this.tATStatus = tATStatus;
//		this.recvdBy = recvdBy;
//		this.callSourceRef = callSourceRef;
//		this.productCode = productCode;
//		this.ownershhip = ownershhip;
//		this.status = status;
//		this.discrepancyTag = discrepancyTag;
//		this.basePrn = basePrn;
//		this.accountNo = accountNo;
//		this.ifscCode = ifscCode;
//		this.nMCode = nMCode;
//		this.reqnType = reqnType;
//		this.clientNumber = clientNumber;
//		this.custFullName = custFullName;
//		this.assigneeName = assigneeName;
//		this.assigneeId = assigneeId;
//		this.oldPrnRecon = oldPrnRecon;
//		this.chequeNo = chequeNo;
//		this.chequeDate = chequeDate;
//		this.amount = amount;
//		this.status2 = status2;
//		this.paymentReason = paymentReason;
//		this.holdRealeaseDate = holdRealeaseDate;
//        this.holdDisc = holdDisc;
//		this.repatalert = repatalert;
//		OneRsCreditRemarks = oneRsCreditRemarks;
//		OneRsCheckingName = oneRsCheckingName;
//		this.ovdDocument = ovdDocument;
//        this.indicator = indicator;
//		this.holdReason = holdReason; //auth date
////		this.holdCallid = holdCallid;
//		this.reason = reason;
//		this.department = department;
//		OneRsCreditRemarks = oneRsCreditRemarks;
//		OneRsCheckingName = oneRsCheckingName;
//		this.indicator = indicator;
//		this.authDate = authDate;
//        this.holdReason = holdReason;
//		this.reason = reason;
//		this.zmastrcd = zmastrcd;
//        this.department = department;
//
//
//	}

	public ChequeReprocessingModel(String currentDate, String recvdDate, String subType, String callCategory,
			String callId, String policyNo, String callSource, String policyStatus, String location1, String state,
			String callDesc, String days, String ageing, String tATStatus, String recvdBy, String callSourceRef,
			String productCode, String ownershhip, String status, String discrepancyTag, String basePrn,
			String accountNo, String ifscCode, String nMCode, String reqnType, String clientNumber, String custFullName,
			String assigneeName, String assigneeId, String oldPrnRecon, String chequeNo, String chequeDate,
			String amount, String status2, String paymentReason, String holdRealeaseDate, String holdDisc,
			String repatalert, String oneRsCreditRemarks, String oneRsCheckingName, String ovdDocument,
			String indicator, String authDate, String holdReason, String holdCallid, String callDescHold,
			String department) { // new Mis
		super();
		this.currentDate = currentDate;
		this.recvdDate = recvdDate;
		this.subType = subType;
		this.callCategory = callCategory;
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.policyStatus = policyStatus;
		this.location1 = location1;
		this.state = state;
		this.callDesc = callDesc;
		this.days = days;
		this.ageing = ageing;
		this.tATStatus = tATStatus;
		this.recvdBy = recvdBy;
		this.callSourceRef = callSourceRef;
		this.productCode = productCode;
		this.ownershhip = ownershhip;
		this.status = status;
		this.discrepancyTag = discrepancyTag;
		this.basePrn = basePrn;
		this.accountNo = accountNo;
		this.ifscCode = ifscCode;
		this.nMCode = nMCode;
		this.reqnType = reqnType;
		this.clientNumber = clientNumber;
		this.custFullName = custFullName;
		this.assigneeName = assigneeName;
		this.assigneeId = assigneeId;
		this.oldPrnRecon = oldPrnRecon;
		this.chequeNo = chequeNo;
		this.chequeDate = chequeDate;
		this.amount = amount;
		this.status2 = status2;
		this.paymentReason = paymentReason;
		this.holdRealeaseDate = holdRealeaseDate;
		this.holdDisc = holdDisc;
		this.repatalert = repatalert;
		OneRsCreditRemarks = oneRsCreditRemarks;
		OneRsCheckingName = oneRsCheckingName;
		this.ovdDocument = ovdDocument;
		this.indicator = indicator;
		this.authDate = authDate;
		this.holdReason = holdReason;
		this.holdCallid = holdCallid;
		this.callDescHold = callDescHold;
		this.department = department;
	}

	
	
	
	public ChequeReprocessingModel(String callId, String policyNo, String assignDate,String callSource, String policyStatus, String location1, String state,
			String callDesc, String days, String ageing, String tATStatus, String recvdBy, String callSourceRef,
			String productCode, String ownershhip, String status, String discrepancyTag,String indicator,
			String oneRsCreditRemarks) { // Call closure 19
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.assignDate = assignDate;
        this.callSource = callSource;
		this.policyStatus = policyStatus;
		this.location1 = location1;
		this.state = state;
		this.callDesc = callDesc;
		this.days = days;
		this.ageing = ageing;
		this.tATStatus = tATStatus;
		this.recvdBy = recvdBy;
		this.callSourceRef = callSourceRef;
		this.productCode = productCode;
		this.ownershhip = ownershhip;
		this.status = status;
		this.discrepancyTag = discrepancyTag;
		this.indicator = indicator;
		
	}

	
	
	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String location1, String state,
			String callDesc, String days, String accountNo, String ifscCode, String nMCode, String reqnType,
			String clientNumber, String custFullName, String assigneeName, String assigneeId, String indicator,
			String oneRsCreditRemarks) { // assignment checking
		super();

		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.location1 = location1;
		this.state = state;
		this.callDesc = callDesc;
		this.days = days;
		this.accountNo = accountNo;
		this.ifscCode = ifscCode;
		this.nMCode = nMCode;
		this.reqnType = reqnType;
		this.clientNumber = clientNumber;
		this.custFullName = custFullName;
		this.assigneeName = assigneeName;
		this.assigneeId = assigneeId;
		this.indicator = indicator;
		OneRsCreditRemarks = oneRsCreditRemarks;


	}

	public ChequeReprocessingModel(String currentDate, String recvdDate, String clientNumber, String reqnNo,
			String cheqNo, String payAmt, String reqnType, String policyNo, String ttmprcNo, String salutl,
			String custFullName, String lsurName, String cltAddr01, String cltAddr02, String cltAddr03,
			String cltAddr04, String cltAddr05, String landmark, String cltpCode, String rmblPhone, String stdHome01,
			String stdHome02, String homePh01, String homePh02, String description, String cntType, String ctypeDes,
			String agntNum, String aggivName, String agsurName, String agntAd01, String agntAd02, String agntAd03,
			String agntAd04, String agntAd05, String lndmark, String pcode, String grossPrem, String pmiscChg,
			String sduty, String asgnInd, String cpDate, String sinstAmt, String ptDate, String splIndic,
			String mbnkRef, String rstaFlag, String rinternet, String emailOff, String agstdHome01, String agstdHome02,
			String aghomePh01, String aghomePh02, String agemailOff, String pymtSurc, String adsc01, String adsc02,
			String adsc03, String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09,
			String adsc10, String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey,
			String bankDesc, String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode,
			String collAmt, String statCode, String cownNum, String asgnNum, String bnyClt, String prmDetails,
			String mlResInd, String chdrStcdE, String noteLine01, String noteLine02, String noteLine03,
			String noteLine04, String noteLine05, String zisolName, String descr, String tdstot, String gross,
			String agclntNum, String zmastrcd) { // one rs constructor
		super();
		this.currentDate = currentDate;
		this.recvdDate = recvdDate;
		this.clientNumber = clientNumber;
		this.reqnNo = reqnNo;
		this.cheqNo = cheqNo;
		this.payAmt = payAmt;
		this.reqnType = reqnType;
		this.policyNo = policyNo;
		this.ttmprcNo = ttmprcNo;
		this.salutl = salutl;
		this.custFullName = custFullName;
		this.lsurName = lsurName;
		this.cltAddr01 = cltAddr01;
		this.cltAddr02 = cltAddr02;
		this.cltAddr03 = cltAddr03;
		this.cltAddr04 = cltAddr04;
		this.cltAddr05 = cltAddr05;
		this.landmark = landmark;
		this.cltpCode = cltpCode;
		this.rmblPhone = rmblPhone;
		this.stdHome01 = stdHome01;
		this.stdHome02 = stdHome02;
		this.homePh01 = homePh01;
		this.homePh02 = homePh02;
		this.description = description;
		this.cntType = cntType;
		this.ctypeDes = ctypeDes;
		this.agntNum = agntNum;
		this.aggivName = aggivName;
		this.agsurName = agsurName;
		this.agntAd01 = agntAd01;
		this.agntAd02 = agntAd02;
		this.agntAd03 = agntAd03;
		this.agntAd04 = agntAd04;
		this.agntAd05 = agntAd05;
		this.lndmark = lndmark;
		this.pcode = pcode;
		this.grossPrem = grossPrem;
		this.pmiscChg = pmiscChg;
		this.sduty = sduty;
		this.asgnInd = asgnInd;
		this.cpDate = cpDate;
		this.sinstAmt = sinstAmt;
		this.ptDate = ptDate;
		this.splIndic = splIndic;
		this.mbnkRef = mbnkRef;
		this.rstaFlag = rstaFlag;
		this.rinternet = rinternet;
		this.emailOff = emailOff;
		this.agstdHome01 = agstdHome01;
		this.agstdHome02 = agstdHome02;
		this.aghomePh01 = aghomePh01;
		this.aghomePh02 = aghomePh02;
		this.agemailOff = agemailOff;
		this.pymtSurc = pymtSurc;
		this.adsc01 = adsc01;
		this.adsc02 = adsc02;
		this.adsc03 = adsc03;
		this.adsc04 = adsc04;
		this.adsc05 = adsc05;
		this.adsc06 = adsc06;
		this.adsc07 = adsc07;
		this.adsc08 = adsc08;
		this.adsc09 = adsc09;
		this.adsc10 = adsc10;
		this.forAttOf = forAttOf;
		this.netAmt = netAmt;
		this.bankAccKey = bankAccKey;
		this.ifsc = ifsc;
		this.bankKey = bankKey;
		this.bankDesc = bankDesc;
		this.branchDesc = branchDesc;
		this.bankAccDsc = bankAccDsc;
		this.remitType = remitType;
		this.recDate = recDate;
		this.authCode = authCode;
		this.collAmt = collAmt;
		this.statCode = statCode;
		this.cownNum = cownNum;
		this.asgnNum = asgnNum;
		this.bnyClt = bnyClt;
		this.prmDetails = prmDetails;
		this.mlResInd = mlResInd;
		this.chdrStcdE = chdrStcdE;
		this.noteLine01 = noteLine01;
		this.noteLine02 = noteLine02;
		this.noteLine03 = noteLine03;
		this.noteLine04 = noteLine04;
		this.noteLine05 = noteLine05;
		this.zisolName = zisolName;
		this.descr = descr;
		this.tdstot = tdstot;
		this.gross = gross;
		this.agclntNum = agclntNum;
		this.zmastrcd = zmastrcd;
	}

	public ChequeReprocessingModel(String recordId, String chequeNo, String accountNo, String amt, String paytRefno,
			String prn, String remarks,String callId) { // 6 stop payment file
		super();
		this.recordId = recordId;
		this.chequeNo = chequeNo;
		this.accountNo = accountNo;
		this.amt = amt;
		this.paytRefno = paytRefno;
		this.prn = prn;	
		this.remarks = remarks;
		this.callId = callId;
	}

//	public ChequeReprocessingModel(String recordId, String chequeNo, String accountNo, String amt, String paytRefno,
//			String prn, String clarification, String callId) { // 8 stop payment file jcr
//		super();
//		this.recordId = recordId;
//		this.chequeNo = chequeNo;
//		this.accountNo = accountNo;
//		this.amt = amt;
//		this.paytRefno = paytRefno;
//		this.prn = prn;
//		this.clarification = clarification;
//		this.callId = callId;
//
//	}

	public ChequeReprocessingModel(String policyNo, String mode, String factoryHouse, String nMCode, String ifscCode,
			String accountNo, String accountType, String custFullName, String amount, String type, String dispatchBy,
			String branchname, String instructions, String gmid, String sasCode, String sasType, String ownerId,
			String prn) { // 18 Payment creation
		super();
		this.policyNo = policyNo;
		this.mode = mode;
		this.factoryHouse = factoryHouse;
		this.nMCode = nMCode;
		this.ifscCode = ifscCode;
		this.accountNo = accountNo;
		this.accountType = accountType;
		this.custFullName = custFullName;
		this.amount = amount;
		this.type = type;
		this.dispatchBy = dispatchBy;
		this.branchname = branchname;
		this.instructions = instructions;
		this.gmid = gmid;
		this.sasCode = sasCode;
		this.sasType = sasType;
		this.ownerId = ownerId;
		this.prn = prn;
	}

	public ChequeReprocessingModel(String callId, String groupname, String subgroup, String assignee,
			String discrepancyTag, String decision, String ownerId, String sasType, String prn, String mode,
			String factoryHouse) {
		super(); // assignment branch 11
		this.callId = callId;
		this.groupname = groupname;
		this.subgroup = subgroup;
		this.assignee = assignee;
		this.discrepancyTag = discrepancyTag;
		this.decision = decision;
		this.ownerId = ownerId;
		this.sasType = sasType;
		this.prn = prn;
		this.mode = mode;
		this.factoryHouse = factoryHouse;

	}

	public ChequeReprocessingModel(String policyNo, String callId, String ownershhip, String status, String reason,
			String status2, String days, String sasType, String ownerId, String groupname, String subgroup,
			String assignee) { // 12 hold release file
		super();
		this.policyNo = policyNo;
		this.callId = callId;
		this.ownershhip = ownershhip;
		this.status = status;
		this.reason = reason;
		this.status2 = status2;
		this.days = days;
		this.sasType = sasType;
		this.ownerId = ownerId;
		this.groupname = groupname;
		this.subgroup = subgroup;
		this.assignee = assignee;

	}

	public ChequeReprocessingModel(String callId, String policyNo, String transactionNo, String trnNo1, String trnNo2) {
		super(); // 5 Stale reversal
		this.callId = callId;
		this.policyNo = policyNo;
		this.transactionNo = transactionNo;
		this.trnNo1 = trnNo1;
		this.trnNo2 = trnNo2;
	}

	public ChequeReprocessingModel(String policyNo, String custFullName, String accountNo, String ifscCode,
			String clientNo, String currentStatus, String callId, String transactionNo, String trnNo1, String trnNo2,
			String paymentDate, String factoryHouse, String subgroup, String groupname, String assignee) { // Re one
																											// upload 15
		super();
		this.policyNo = policyNo;
		this.custFullName = custFullName;
		this.accountNo = accountNo;
		this.ifscCode = ifscCode;
		this.clientNo = clientNo;
		this.currentStatus = currentStatus;
		this.callId = callId;
		this.transactionNo = transactionNo;
		this.trnNo1 = trnNo1;
		this.trnNo2 = trnNo2;
		this.paymentDate = paymentDate;
		this.subgroup = subgroup;
		this.groupname = groupname;
		this.assignee = assignee;

	}

	public ChequeReprocessingModel(String policyNo, String mode, String factoryHouse, String nMCode, String ifscCode,
			String accountNo, String accountType, String custFullName, String amount, String type, String dispatchBy,
			String instructions, String gmid, String sasCode, String sasType, String clientNo, String basePrn,
			String currentDate, String discrepancyTag, String remarks, String assignee, String subType,
			String remarksBy, String vPolicyNo, String callSourceRef, String bankName, String ownerId, String zisolName,
			String chequeCopy, String passbook, String bankStatement, String branchname

	) {
		super();
		this.policyNo = policyNo;
		this.mode = mode;
		this.factoryHouse = factoryHouse;
		this.nMCode = nMCode;
		this.ifscCode = ifscCode;
		this.accountNo = accountNo;
		this.accountType = accountType;
		this.custFullName = custFullName;
		this.amount = amount;
		this.type = type;
		this.dispatchBy = dispatchBy;
		this.instructions = instructions;
		this.gmid = gmid;
		this.sasCode = sasCode;
		this.sasType = sasType;
		this.clientNo = clientNo;
		this.basePrn = basePrn;
		this.currentDate = currentDate;
		this.discrepancyTag = discrepancyTag;
		this.remarks = remarks;
		this.assignee = assignee;
		this.subType = subType;
		this.remarksBy = remarksBy;
		this.vPolicyNo = vPolicyNo;
		this.callSourceRef = callSourceRef;
		this.bankName = bankName;
		this.ownerId = ownerId;
		this.zisolName = zisolName;
		this.chequeCopy = chequeCopy;
		this.passbook = passbook;
		this.bankStatement = bankStatement;
		this.branchname = branchname;
	}

	public ChequeReprocessingModel(String callId, String policyNo, String callSource, String days, String ageing,
			String ownershhip, String status, String reason, String prn, String discrepancyRemark, String currentStatus,
			String holdFlag, String unclaimRemarkBy, String unclaimRemarkDate) {
		super();
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.days = days;
		this.ageing = ageing;
		this.ownershhip = ownershhip;
		this.status = status;
		this.reason = reason;
		this.prn = prn;
		this.discrepancyRemark = discrepancyRemark;
		this.currentStatus = currentStatus;
		this.holdFlag = holdFlag;
		this.unclaimRemarkBy = unclaimRemarkBy;
		this.unclaimRemarkDate = unclaimRemarkDate;

	}

	public ChequeReprocessingModel(String currentDate, String recvdDate, String callId, String policyNo,
			String callSource, String holdReason, String holdCallid, String callDescHold, String department,
			String reservedPool, String otherReason, String discrepancyRemark, String currentStatus) {
		this.currentDate = currentDate;
		this.recvdDate = recvdDate;
		this.callId = callId;
		this.policyNo = policyNo;
		this.callSource = callSource;
		this.holdReason = holdReason;
		this.holdCallid = holdCallid;
		this.callDescHold = callDescHold;
		this.department = department;
		this.reservedPool = reservedPool;
		this.otherReason = otherReason;
		this.discrepancyRemark = discrepancyRemark;
		this.currentStatus = currentStatus;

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
			String chequeCopy, String passbook, String bankStatement, String payDate, String authDate, String clntNum,
			String reqnNo, String cheqNo, String payAmt, String reqnType, String chdrNum, String ttmprcNo,
			String salutl, String lgivName, String lsurName, String cltAddr01, String cltAddr02, String cltAddr03,
			String cltAddr04, String cltAddr05, String landmark, String cltpCode, String rmblPhone, String stdHome01,
			String stdHome02, String homePh01, String homePh02, String description, String cntType, String ctypeDes,
			String agntNum, String aggivName, String agsurName, String agntAd01, String agntAd02, String agntAd03,
			String agntAd04, String agntAd05, String lndmark, String pcode, String grossPrem, String pmiscChg,
			String sduty, String asgnInd, String cpDate, String sinstAmt, String ptDate, String splIndic,
			String mbnkRef, String rstaFlag, String rinternet, String emailOff, String agstdHome01, String agstdHome02,
			String aghomePh01, String aghomePh02, String agemailOff, String pymtSurc, String adsc01, String adsc02,
			String adsc03, String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09,
			String adsc10, String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey,
			String bankDesc, String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode,
			String collAmt, String statCode, String cownNum, String asgnNum, String bnyClt, String prmDetails,
			String mlResInd, String chdrStcdE, String noteLine01, String noteLine02, String noteLine03,
			String noteLine04, String noteLine05, String zisolName, String descr, String tdstot, String gross,
			String agclntNum, String zmastrcd, String mWPARemarkBy, String mWPARemarkDate, String prnRemarksBy,
			String prnRemarksDate, String reconsiledRemarkBy, String reconsiledRemarkDate, String discrpancyRemarkby,
			String discrpancyRemarkDate, String recordId, String paytRefno, String clarification, String noc,
			String lanno, String nocDate, String mergeIfsc, String repatSusAmount, String repatNREAmount,
			String repatNROAmount, String vPolicyNo, String nroDeVpolicy, String dENroNreNroIndication,
			String dENropaymentMode, String dENroAccountNo, String dENroVaccount, String dENroIFSCCode,
			String deNroCustomerName, String dENroMergeIfsc, String dENroBankName, String dENroNMCode,
			String dENroBranchName, String dENroDiscrepancyRaised, String dENroChequeCopy, String dENroPassbook,
			String dENroBankStatement, String dENroDiscrepancyTag, String deNroRemarks, String dENroNOc,
			String dENroLanNO, String dENroNocDate, String factoryHouse, String accountType, String type,
			String dispatchBy, String instructions, String gmid, String sasCode, String sasType, String ownerId,
			String groupname, String subgroup, String assignee, String decision, String assigneeResolveRemarkBy,
			String assigneeResolveRemarkdate, String multiTransRemarkBy, String multiTransRemarkDate,
			String reservedPool, String otherReason, String discrepancyRemark, String currentStatus, String holdFlag,
			String unclaimRemarkBy, String unclaimRemarkDate, String oneRupeeFlag) {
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
		this.payDate = payDate;
		this.authDate = authDate;
		this.clntNum = clntNum;
		this.reqnNo = reqnNo;
		this.cheqNo = cheqNo;
		this.payAmt = payAmt;
		this.reqnType = reqnType;
		this.chdrNum = chdrNum;
		this.ttmprcNo = ttmprcNo;
		this.salutl = salutl;
		this.lgivName = lgivName;
		this.lsurName = lsurName;
		this.cltAddr01 = cltAddr01;
		this.cltAddr02 = cltAddr02;
		this.cltAddr03 = cltAddr03;
		this.cltAddr04 = cltAddr04;
		this.cltAddr05 = cltAddr05;
		this.landmark = landmark;
		this.cltpCode = cltpCode;
		this.rmblPhone = rmblPhone;
		this.stdHome01 = stdHome01;
		this.stdHome02 = stdHome02;
		this.homePh01 = homePh01;
		this.homePh02 = homePh02;
		this.description = description;
		this.cntType = cntType;
		this.ctypeDes = ctypeDes;
		this.agntNum = agntNum;
		this.aggivName = aggivName;
		this.agsurName = agsurName;
		this.agntAd01 = agntAd01;
		this.agntAd02 = agntAd02;
		this.agntAd03 = agntAd03;
		this.agntAd04 = agntAd04;
		this.agntAd05 = agntAd05;
		this.lndmark = lndmark;
		this.pcode = pcode;
		this.grossPrem = grossPrem;
		this.pmiscChg = pmiscChg;
		this.sduty = sduty;
		this.asgnInd = asgnInd;
		this.cpDate = cpDate;
		this.sinstAmt = sinstAmt;
		this.ptDate = ptDate;
		this.splIndic = splIndic;
		this.mbnkRef = mbnkRef;
		this.rstaFlag = rstaFlag;
		this.rinternet = rinternet;
		this.emailOff = emailOff;
		this.agstdHome01 = agstdHome01;
		this.agstdHome02 = agstdHome02;
		this.aghomePh01 = aghomePh01;
		this.aghomePh02 = aghomePh02;
		this.agemailOff = agemailOff;
		this.pymtSurc = pymtSurc;
		this.adsc01 = adsc01;
		this.adsc02 = adsc02;
		this.adsc03 = adsc03;
		this.adsc04 = adsc04;
		this.adsc05 = adsc05;
		this.adsc06 = adsc06;
		this.adsc07 = adsc07;
		this.adsc08 = adsc08;
		this.adsc09 = adsc09;
		this.adsc10 = adsc10;
		this.forAttOf = forAttOf;
		this.netAmt = netAmt;
		this.bankAccKey = bankAccKey;
		this.ifsc = ifsc;
		this.bankKey = bankKey;
		this.bankDesc = bankDesc;
		this.branchDesc = branchDesc;
		this.bankAccDsc = bankAccDsc;
		this.remitType = remitType;
		this.recDate = recDate;
		this.authCode = authCode;
		this.collAmt = collAmt;
		this.statCode = statCode;
		this.cownNum = cownNum;
		this.asgnNum = asgnNum;
		this.bnyClt = bnyClt;
		this.prmDetails = prmDetails;
		this.mlResInd = mlResInd;
		this.chdrStcdE = chdrStcdE;
		this.noteLine01 = noteLine01;
		this.noteLine02 = noteLine02;
		this.noteLine03 = noteLine03;
		this.noteLine04 = noteLine04;
		this.noteLine05 = noteLine05;
		this.zisolName = zisolName;
		this.descr = descr;
		this.tdstot = tdstot;
		this.gross = gross;
		this.agclntNum = agclntNum;
		this.zmastrcd = zmastrcd;
		this.mWPARemarkBy = mWPARemarkBy;
		this.mWPARemarkDate = mWPARemarkDate;
		this.prnRemarksBy = prnRemarksBy;
		this.prnRemarksDate = prnRemarksDate;
		this.reconsiledRemarkBy = reconsiledRemarkBy;
		this.reconsiledRemarkDate = reconsiledRemarkDate;
		this.discrpancyRemarkby = discrpancyRemarkby;
		this.discrpancyRemarkDate = discrpancyRemarkDate;
		this.recordId = recordId;
		this.paytRefno = paytRefno;
		this.clarification = clarification;
		this.noc = noc;
		this.lanno = lanno;
		this.nocDate = nocDate;
		this.mergeIfsc = mergeIfsc;
		this.repatSusAmount = repatSusAmount;
		this.repatNREAmount = repatNREAmount;
		this.repatNROAmount = repatNROAmount;
		this.vPolicyNo = vPolicyNo;
		this.nroDeVpolicy = nroDeVpolicy;
		this.dENroNreNroIndication = dENroNreNroIndication;
		this.dENropaymentMode = dENropaymentMode;
		this.dENroAccountNo = dENroAccountNo;
		this.dENroVaccount = dENroVaccount;
		this.dENroIFSCCode = dENroIFSCCode;
		this.deNroCustomerName = deNroCustomerName;
		this.dENroMergeIfsc = dENroMergeIfsc;
		this.dENroBankName = dENroBankName;
		this.dENroNMCode = dENroNMCode;
		this.dENroBranchName = dENroBranchName;
		this.dENroDiscrepancyRaised = dENroDiscrepancyRaised;
		this.dENroChequeCopy = dENroChequeCopy;
		this.dENroPassbook = dENroPassbook;
		this.dENroBankStatement = dENroBankStatement;
		this.dENroDiscrepancyTag = dENroDiscrepancyTag;
		this.deNroRemarks = deNroRemarks;
		this.dENroNOc = dENroNOc;
		this.dENroLanNO = dENroLanNO;
		this.dENroNocDate = dENroNocDate;
		this.factoryHouse = factoryHouse;
		this.accountType = accountType;
		this.type = type;
		this.dispatchBy = dispatchBy;
		this.instructions = instructions;
		this.gmid = gmid;
		this.sasCode = sasCode;
		this.sasType = sasType;
		this.ownerId = ownerId;
		this.groupname = groupname;
		this.subgroup = subgroup;
		this.assignee = assignee;
		this.decision = decision;
		this.assigneeResolveRemarkBy = assigneeResolveRemarkBy;
		this.assigneeResolveRemarkdate = assigneeResolveRemarkdate;
		this.multiTransRemarkBy = multiTransRemarkBy;
		this.multiTransRemarkDate = multiTransRemarkDate;
		this.reservedPool = reservedPool;
		this.otherReason = otherReason;
		this.discrepancyRemark = discrepancyRemark;
		this.currentStatus = currentStatus;
		this.holdFlag = holdFlag;
		this.unclaimRemarkBy = unclaimRemarkBy;
		this.unclaimRemarkDate = unclaimRemarkDate;
		this.oneRupeeFlag = oneRupeeFlag;
	}

	
	
	
	
	
}
