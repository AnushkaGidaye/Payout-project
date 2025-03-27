package com.prodata.Payoutprocess.model;

public class ExportPayoutFile {

	String contractnumber, maturitydate, type, appno, calldesc, recvd, epmac, truefasle, mandaterefno, reqntype,
			effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1, mode, nmcode, deathdate,
			srcebus, trusteeclientid, trusteename, assigneeid, assigneename, clientnumber, custfullname, rs1name,
			rs1status, remark, t180finalremark, t180disreason, t180sampler, t180maker, t180checker, t180samplingDate,
			t190finalRemark, t190DisReason, t190SamplingName, t190SamplingDate, sheetBeneName, t90SheetBeneName,
			t90BankRemark, finalRemark, discrepancyReason, assignTo, makerCheckerStatus, checkerName, processDate,
			t90Remarks, t90DiscrepancyReason, t90AssignTo, t90ProcessDate, t30SheetBeneName, t30BankRemark,
			t30DiscrepancyReason, t30FinalRemarks, t30accNo, detachmentstatus, t30assignto, t30processdate,
			t30DetachmentStatus, t04Remarks, t04FinalRemarks, t04assignto, t04processdate, t04DetachmentStatus,
			bankName, branchName, t04DiscrepancyReason, t01DiscrepancyReason, t01Remarks,t01FinalRemarks, t01assignto,
			t01processdate, t01DetachmentStatus;

	public ExportPayoutFile() {

	}

	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String rs1name,
			String rs1status, String remark) {
		this.contractnumber = contractnumber;
		this.maturitydate = maturitydate;
		this.type = type;
		this.appno = appno;
		this.calldesc = calldesc;
		this.recvd = recvd;
		this.epmac = epmac;
		this.truefasle = truefasle;
		this.mandaterefno = mandaterefno;
		this.reqntype = reqntype;
		this.effectivedate = effectivedate;
		this.bankacc = bankacc;
		this.bankaccno = bankaccno;
		this.mandatestatus = mandatestatus;
		this.ifsccode = ifsccode;
		this.newifsc = newifsc;
		this.type1 = type1;
		this.mode = mode;
		this.nmcode = nmcode;
		this.deathdate = deathdate;
		this.srcebus = srcebus;
		this.trusteeclientid = trusteeclientid;
		this.trusteename = trusteename;
		this.assigneeid = assigneeid;
		this.assigneename = assigneename;
		this.clientnumber = clientnumber;
		this.custfullname = custfullname;
		this.rs1name = rs1name;
		this.rs1status = rs1status;
		this.remark = remark;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////
	//////// T30 Export//////////////
	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String t30accNo, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String t30SheetBeneName,
			String t30BankRemark, String finalRemark, String discrepancyReason, String assignTo,
			String makerCheckerStatus, String checkerName, String processDate, String t90Remarks,
			String t90DiscrepancyReason, String t90AssignTo, String t90ProcessDate, String t30FinalRemarks,
			String t30DiscrepancyReason, String t30assignto, String t30processdate) {

		this.contractnumber = contractnumber;
		this.maturitydate = maturitydate;
		this.type = type;
		this.appno = appno;
		this.calldesc = calldesc;
		this.recvd = recvd;
		this.epmac = epmac;
		this.truefasle = truefasle;
		this.mandaterefno = mandaterefno;
		this.reqntype = reqntype;
		this.effectivedate = effectivedate;
		this.bankacc = bankacc;
		this.t30accNo = t30accNo;
		this.mandatestatus = mandatestatus;
		this.ifsccode = ifsccode;
		this.newifsc = newifsc;
		this.type1 = type1;
		this.mode = mode;
		this.nmcode = nmcode;
		this.deathdate = deathdate;
		this.srcebus = srcebus;
		this.trusteeclientid = trusteeclientid;
		this.trusteename = trusteename;
		this.assigneeid = assigneeid;
		this.assigneename = assigneename;
		this.clientnumber = clientnumber;
		this.custfullname = custfullname;
		this.t30SheetBeneName = t30SheetBeneName;
		this.t30BankRemark = t30BankRemark;
		this.finalRemark = finalRemark;
		this.discrepancyReason = discrepancyReason;
		this.assignTo = assignTo;
		this.makerCheckerStatus = makerCheckerStatus;
		this.checkerName = checkerName;
		this.processDate = processDate;
		this.t90Remarks = t90Remarks;
		this.t90DiscrepancyReason = t90DiscrepancyReason;
		this.t90AssignTo = t90AssignTo;
		this.t90ProcessDate = t90ProcessDate;
		this.t30FinalRemarks = t30FinalRemarks;
		this.t30DiscrepancyReason = t30DiscrepancyReason;
		this.t30assignto = t30assignto;
		this.t30processdate = t30processdate;
	}
////////////////////////////////////    T30 ENDDD////////////////////////////////////////////////////////////////

////////////////////////////////////	T04 ////////////////////////////////////////////////////////////////
	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String rs1name,
			String rs1status, String remark, String t180disreason, String t180sampler, String t180samplingDate,
			String t180maker, String t180checker, String t30FinalRemarks, String t30DiscrepancyReason,
			String t30assignto, String t30processdate, String t30DetachmentStatus, String t04Remarks,
			String t04FinalRemarks, String t04DiscrepancyReason, String t04assignto, String t04processdate,
			String t04DetachmentStatus) {
		this.contractnumber = contractnumber;
		this.maturitydate = maturitydate;
		this.type = type;
		this.appno = appno;
		this.calldesc = calldesc;
		this.recvd = recvd;
		this.epmac = epmac;
		this.truefasle = truefasle;
		this.mandaterefno = mandaterefno;
		this.reqntype = reqntype;
		this.effectivedate = effectivedate;
		this.bankacc = bankacc;
		this.bankaccno = bankaccno;
		this.mandatestatus = mandatestatus;
		this.ifsccode = ifsccode;
		this.newifsc = newifsc;
		this.type1 = type1;
		this.mode = mode;
		this.nmcode = nmcode;
		this.deathdate = deathdate;
		this.srcebus = srcebus;
		this.trusteeclientid = trusteeclientid;
		this.trusteename = trusteename;
		this.assigneeid = assigneeid;
		this.assigneename = assigneename;
		this.clientnumber = clientnumber;
		this.custfullname = custfullname;
		this.rs1name = rs1name;
		this.rs1status = rs1status;
		this.remark = remark;
		this.t180disreason = t180disreason;
		this.t180sampler = t180sampler;
		this.t180maker = t180maker;
		this.t180checker = t180checker;
		this.t180samplingDate = t180samplingDate;
		this.t30FinalRemarks = t30FinalRemarks;
		this.t30DiscrepancyReason = t30DiscrepancyReason;
		this.t30assignto = t30assignto;
		this.t30processdate = t30processdate;
		this.t30DetachmentStatus = t30DetachmentStatus;
		this.t04Remarks = t04Remarks;
		this.t04FinalRemarks = t04FinalRemarks;
		this.t04DiscrepancyReason = t04DiscrepancyReason;
		this.t04assignto = t04assignto;
		this.t04processdate = t04processdate;
		this.t04DetachmentStatus = t04DetachmentStatus;
	}
////////////////////////////////////  T04  ENDDD ////////////////////////////////////////////////////////////////

	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String rs1name,
			String rs1status, String remark, String t180disreason, String t180sampler, String t180samplingDate,
			String t180maker, String t180checker, String t30FinalRemarks, String t30DiscrepancyReason,
			String t30assignto, String t30processdate, String t30DetachmentStatus, String t04FinalRemarks,
			String t04DiscrepancyReason, String t04assignto, String t04processdate, String t04DetachmentStatus,
			String t01Remarks, String t01FinalRemarks, String t01DiscrepancyReason, String t01assignto, String t01processdate,
			String t01DetachmentStatus) {
		this.contractnumber = contractnumber;
		this.maturitydate = maturitydate;
		this.type = type;
		this.appno = appno;
		this.calldesc = calldesc;
		this.recvd = recvd;
		this.epmac = epmac;
		this.truefasle = truefasle;
		this.mandaterefno = mandaterefno;
		this.reqntype = reqntype;
		this.effectivedate = effectivedate;
		this.bankacc = bankacc;
		this.bankaccno = bankaccno;
		this.mandatestatus = mandatestatus;
		this.ifsccode = ifsccode;
		this.newifsc = newifsc;
		this.type1 = type1;
		this.mode = mode;
		this.nmcode = nmcode;
		this.deathdate = deathdate;
		this.srcebus = srcebus;
		this.trusteeclientid = trusteeclientid;
		this.trusteename = trusteename;
		this.assigneeid = assigneeid;
		this.assigneename = assigneename;
		this.clientnumber = clientnumber;
		this.custfullname = custfullname;
		this.rs1name = rs1name;
		this.rs1status = rs1status;
		this.remark = remark;
		this.t180disreason = t180disreason;
		this.t180sampler = t180sampler;
		this.t180maker = t180maker;
		this.t180checker = t180checker;
		this.t180samplingDate = t180samplingDate;
		this.t30FinalRemarks = t30FinalRemarks;
		this.t30DiscrepancyReason = t30DiscrepancyReason;
		this.t30assignto = t30assignto;
		this.t30processdate = t30processdate;
		this.t30DetachmentStatus = t30DetachmentStatus;
		this.t04FinalRemarks = t04FinalRemarks;
		this.t04DiscrepancyReason = t04DiscrepancyReason;
		this.t04assignto = t04assignto;
		this.t04processdate = t04processdate;
		this.t04DetachmentStatus = t04DetachmentStatus;
		this.t01Remarks = t01Remarks;
		this.t01FinalRemarks = t01FinalRemarks;
		this.t01DiscrepancyReason = t01DiscrepancyReason;
		this.t01assignto = t01assignto;
		this.t01processdate = t01processdate;
		this.t01DetachmentStatus = t01DetachmentStatus;
	}

////////////////////////////////////T90  START ////////////////////////////////////////////////////////////////

	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String rs1name,
			String rs1status, String t180finalremark, String t180disreason, String t180sampler, String t180maker,
			String t180checker, String t180samplingDate, String remark, String t190DisReason, String t190SamplingName,
			String t190SamplingDate, String detachmentstatus) {
		this.contractnumber = contractnumber;
		this.maturitydate = maturitydate;
		this.type = type;
		this.appno = appno;
		this.calldesc = calldesc;
		this.recvd = recvd;
		this.epmac = epmac;
		this.truefasle = truefasle;
		this.mandaterefno = mandaterefno;
		this.reqntype = reqntype;
		this.effectivedate = effectivedate;
		this.bankacc = bankacc;
		this.bankaccno = bankaccno;
		this.mandatestatus = mandatestatus;
		this.ifsccode = ifsccode;
		this.newifsc = newifsc;
		this.type1 = type1;
		this.mode = mode;
		this.nmcode = nmcode;
		this.deathdate = deathdate;
		this.srcebus = srcebus;
		this.trusteeclientid = trusteeclientid;
		this.trusteename = trusteename;
		this.assigneeid = assigneeid;
		this.assigneename = assigneename;
		this.clientnumber = clientnumber;
		this.custfullname = custfullname;
		this.rs1name = rs1name;
		this.rs1status = rs1status;
		this.t180finalremark = t180finalremark;
		this.t180disreason = t180disreason;
		this.t180sampler = t180sampler;
		this.t180maker = t180maker;
		this.t180checker = t180checker;
		this.t180samplingDate = t180samplingDate;
		this.remark = remark;
		this.t190DisReason = t190DisReason;
		this.t190SamplingName = t190SamplingName;
		this.t190SamplingDate = t190SamplingDate;
		this.detachmentstatus = detachmentstatus;

	}

////////////////////////////////////T90  ENDD ////////////////////////////////////////////////////////////////

	public ExportPayoutFile(String contractnumber, String appno, String reqntype, String t30accNo, String ifsccode,
			String nmcode, String bankName, String branchName, String custfullname, String clientnumber,
			String t30DiscrepancyReason, String t30FinalRemarks, String t30assignto, String t30processdate,
			String maturitydate) {
		this.contractnumber = contractnumber;
		this.appno = appno;
		this.reqntype = reqntype;
		this.t30accNo = t30accNo;
		this.ifsccode = ifsccode;
		this.nmcode = nmcode;
		this.bankName = bankName;
		this.branchName = branchName;
		this.custfullname = custfullname;
		this.clientnumber = clientnumber;
		this.t30DiscrepancyReason = t30DiscrepancyReason;
		this.t30FinalRemarks = t30FinalRemarks;
		this.t30assignto = t30assignto;
		this.t30processdate = t30processdate;
		this.maturitydate = maturitydate;

	}

	public ExportPayoutFile(String contractnumber, String custfullname, String t30accNo, String ifsccode,
			String clientnumber, String remark) {
		this.contractnumber = contractnumber;
		this.custfullname = custfullname;
		this.t30accNo = t30accNo;
		this.ifsccode = ifsccode;
		this.clientnumber = clientnumber;
		this.remark = remark;

	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getContractnumber() {
		return contractnumber;
	}

	public void setContractnumber(String contractnumber) {
		this.contractnumber = contractnumber;
	}

	public String getMaturitydate() {
		return maturitydate;
	}

	public void setMaturitydate(String maturitydate) {
		this.maturitydate = maturitydate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAppno() {
		return appno;
	}

	public void setAppno(String appno) {
		this.appno = appno;
	}

	public String getCalldesc() {
		return calldesc;
	}

	public void setCalldesc(String calldesc) {
		this.calldesc = calldesc;
	}

	public String getRecvd() {
		return recvd;
	}

	public void setRecvd(String recvd) {
		this.recvd = recvd;
	}

	public String getEpmac() {
		return epmac;
	}

	public void setEpmac(String epmac) {
		this.epmac = epmac;
	}

	public String getTruefasle() {
		return truefasle;
	}

	public void setTruefasle(String truefasle) {
		this.truefasle = truefasle;
	}

	public String getMandaterefno() {
		return mandaterefno;
	}

	public void setMandaterefno(String mandaterefno) {
		this.mandaterefno = mandaterefno;
	}

	public String getReqntype() {
		return reqntype;
	}

	public void setReqntype(String reqntype) {
		this.reqntype = reqntype;
	}

	public String getEffectivedate() {
		return effectivedate;
	}

	public void setEffectivedate(String effectivedate) {
		this.effectivedate = effectivedate;
	}

	public String getBankacc() {
		return bankacc;
	}

	public void setBankacc(String bankacc) {
		this.bankacc = bankacc;
	}

	public String getBankaccno() {
		return bankaccno;
	}

	public void setBankaccno(String bankaccno) {
		this.bankaccno = bankaccno;
	}

	public String getMandatestatus() {
		return mandatestatus;
	}

	public void setMandatestatus(String mandatestatus) {
		this.mandatestatus = mandatestatus;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public String getNewifsc() {
		return newifsc;
	}

	public void setNewifsc(String newifsc) {
		this.newifsc = newifsc;
	}

	public String getType1() {
		return type1;
	}

	public void setType1(String type1) {
		this.type1 = type1;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getNmcode() {
		return nmcode;
	}

	public void setNmcode(String nmcode) {
		this.nmcode = nmcode;
	}

	public String getDeathdate() {
		return deathdate;
	}

	public void setDeathdate(String deathdate) {
		this.deathdate = deathdate;
	}

	public String getSrcebus() {
		return srcebus;
	}

	public void setSrcebus(String srcebus) {
		this.srcebus = srcebus;
	}

	public String getTrusteeclientid() {
		return trusteeclientid;
	}

	public void setTrusteeclientid(String trusteeclientid) {
		this.trusteeclientid = trusteeclientid;
	}

	public String getTrusteename() {
		return trusteename;
	}

	public void setTrusteename(String trusteename) {
		this.trusteename = trusteename;
	}

	public String getAssigneeid() {
		return assigneeid;
	}

	public void setAssigneeid(String assigneeid) {
		this.assigneeid = assigneeid;
	}

	public String getAssigneename() {
		return assigneename;
	}

	public void setAssigneename(String assigneename) {
		this.assigneename = assigneename;
	}

	public String getClientnumber() {
		return clientnumber;
	}

	public void setClientnumber(String clientnumber) {
		this.clientnumber = clientnumber;
	}

	public String getCustfullname() {
		return custfullname;
	}

	public void setCustfullname(String custfullname) {
		this.custfullname = custfullname;
	}

	public String getRs1name() {
		return rs1name;
	}

	public void setRs1name(String rs1name) {
		this.rs1name = rs1name;
	}

	public String getRs1status() {
		return rs1status;
	}

	public void setRs1status(String rs1status) {
		this.rs1status = rs1status;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getT180finalremark() {
		return t180finalremark;
	}

	public void setT180finalremark(String t180finalremark) {
		this.t180finalremark = t180finalremark;
	}

	public String getT180disreason() {
		return t180disreason;
	}

	public void setT180disreason(String t180disreason) {
		this.t180disreason = t180disreason;
	}

	public String getT180sampler() {
		return t180sampler;
	}

	public void setT180sampler(String t180sampler) {
		this.t180sampler = t180sampler;
	}

	public String getT180maker() {
		return t180maker;
	}

	public void setT180maker(String t180maker) {
		this.t180maker = t180maker;
	}

	public String getT180checker() {
		return t180checker;
	}

	public void setT180checker(String t180checker) {
		this.t180checker = t180checker;
	}

	public String getT180samplingDate() {
		return t180samplingDate;
	}

	public void setT180samplingDate(String t180samplingDate) {
		this.t180samplingDate = t180samplingDate;
	}

	public String getT190finalRemark() {
		return t190finalRemark;
	}

	public void setT190finalRemark(String t190finalRemark) {
		this.t190finalRemark = t190finalRemark;
	}

	public String getT190DisReason() {
		return t190DisReason;
	}

	public void setT190DisReason(String t190DisReason) {
		this.t190DisReason = t190DisReason;
	}

	public String getT190SamplingName() {
		return t190SamplingName;
	}

	public void setT190SamplingName(String t190SamplingName) {
		this.t190SamplingName = t190SamplingName;
	}

	public String getT190SamplingDate() {
		return t190SamplingDate;
	}

	public void setT190SamplingDate(String t190SamplingDate) {
		this.t190SamplingDate = t190SamplingDate;
	}

	public String getSheetBeneName() {
		return sheetBeneName;
	}

	public void setSheetBeneName(String sheetBeneName) {
		this.sheetBeneName = sheetBeneName;
	}

	public String getT90SheetBeneName() {
		return t90SheetBeneName;
	}

	public void setT90SheetBeneName(String t90SheetBeneName) {
		this.t90SheetBeneName = t90SheetBeneName;
	}

	public String getT90BankRemark() {
		return t90BankRemark;
	}

	public void setT90BankRemark(String t90BankRemark) {
		this.t90BankRemark = t90BankRemark;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
	}

	public String getDiscrepancyReason() {
		return discrepancyReason;
	}

	public void setDiscrepancyReason(String discrepancyReason) {
		this.discrepancyReason = discrepancyReason;
	}

	public String getAssignTo() {
		return assignTo;
	}

	public void setAssignTo(String assignTo) {
		this.assignTo = assignTo;
	}

	public String getMakerCheckerStatus() {
		return makerCheckerStatus;
	}

	public void setMakerCheckerStatus(String makerCheckerStatus) {
		this.makerCheckerStatus = makerCheckerStatus;
	}

	public String getCheckerName() {
		return checkerName;
	}

	public void setCheckerName(String checkerName) {
		this.checkerName = checkerName;
	}

	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getT90Remarks() {
		return t90Remarks;
	}

	public void setT90Remarks(String t90Remarks) {
		this.t90Remarks = t90Remarks;
	}

	public String getT90DiscrepancyReason() {
		return t90DiscrepancyReason;
	}

	public void setT90DiscrepancyReason(String t90DiscrepancyReason) {
		this.t90DiscrepancyReason = t90DiscrepancyReason;
	}

	public String getT90AssignTo() {
		return t90AssignTo;
	}

	public void setT90AssignTo(String t90AssignTo) {
		this.t90AssignTo = t90AssignTo;
	}

	public String getT90ProcessDate() {
		return t90ProcessDate;
	}

	public void setT90ProcessDate(String t90ProcessDate) {
		this.t90ProcessDate = t90ProcessDate;
	}

	public String getT30SheetBeneName() {
		return t30SheetBeneName;
	}

	public void setT30SheetBeneName(String t30SheetBeneName) {
		this.t30SheetBeneName = t30SheetBeneName;
	}

	public String getT30BankRemark() {
		return t30BankRemark;
	}

	public void setT30BankRemark(String t30BankRemark) {
		this.t30BankRemark = t30BankRemark;
	}

	public String getT30FinalRemarks() {
		return t30FinalRemarks;
	}

	public void setT30FinalRemarks(String t30FinalRemarks) {
		this.t30FinalRemarks = t30FinalRemarks;
	}

	public String getT30accNo() {
		return t30accNo;
	}

	public void setT30accNo(String t30accNo) {
		this.t30accNo = t30accNo;
	}

	public String getT30DiscrepancyReason() {
		return t30DiscrepancyReason;
	}

	public void setT30DiscrepancyReason(String t30DiscrepancyReason) {
		this.t30DiscrepancyReason = t30DiscrepancyReason;
	}

	public String getDetachmentstatus() {
		return detachmentstatus;
	}

	public void setDetachmentstatus(String detachmentstatus) {
		this.detachmentstatus = detachmentstatus;
	}

	public String getT30assignto() {
		return t30assignto;
	}

	public void setT30assignto(String t30assignto) {
		this.t30assignto = t30assignto;
	}

	public String getT30processdate() {
		return t30processdate;
	}

	public void setT30processdate(String t30processdate) {
		this.t30processdate = t30processdate;
	}

	public String getT30DetachmentStatus() {
		return t30DetachmentStatus;
	}

	public void setT30DetachmentStatus(String t30DetachmentStatus) {
		this.t30DetachmentStatus = t30DetachmentStatus;
	}

	public String getT04FinalRemarks() {
		return t04FinalRemarks;
	}

	public void setT04FinalRemarks(String t04FinalRemarks) {
		this.t04FinalRemarks = t04FinalRemarks;
	}

	public String getT04assignto() {
		return t04assignto;
	}

	public void setT04assignto(String t04assignto) {
		this.t04assignto = t04assignto;
	}

	public String getT04processdate() {
		return t04processdate;
	}

	public void setT04processdate(String t04processdate) {
		this.t04processdate = t04processdate;
	}

	public String getT04DetachmentStatus() {
		return t04DetachmentStatus;
	}

	public void setT04DetachmentStatus(String t04DetachmentStatus) {
		this.t04DetachmentStatus = t04DetachmentStatus;
	}

	public String getT04DiscrepancyReason() {
		return t04DiscrepancyReason;
	}

	public void setT04DiscrepancyReason(String t04DiscrepancyReason) {
		this.t04DiscrepancyReason = t04DiscrepancyReason;
	}

	public String getT01DiscrepancyReason() {
		return t01DiscrepancyReason;
	}

	public void setT01DiscrepancyReason(String t01DiscrepancyReason) {
		this.t01DiscrepancyReason = t01DiscrepancyReason;
	}

	public String getT01FinalRemarks() {
		return t01FinalRemarks;
	}

	public void setT01FinalRemarks(String t01FinalRemarks) {
		this.t01FinalRemarks = t01FinalRemarks;
	}

	public String getT01assignto() {
		return t01assignto;
	}

	public void setT01assignto(String t01assignto) {
		this.t01assignto = t01assignto;
	}

	public String getT01processdate() {
		return t01processdate;
	}

	public void setT01processdate(String t01processdate) {
		this.t01processdate = t01processdate;
	}

	public String getT01DetachmentStatus() {
		return t01DetachmentStatus;
	}

	public void setT01DetachmentStatus(String t01DetachmentStatus) {
		this.t01DetachmentStatus = t01DetachmentStatus;
	}

	public String getT04Remarks() {
		return t04Remarks;
	}

	public void setT04Remarks(String t04Remarks) {
		this.t04Remarks = t04Remarks;
	}

	public String getT01Remarks() {
		return t01Remarks;
	}

	public void setT01Remarks(String t01Remarks) {
		this.t01Remarks = t01Remarks;
	}

	@Override
	public String toString() {
		return "ExportPayoutFile [contractnumber=" + contractnumber + ", maturitydate=" + maturitydate + ", type="
				+ type + ", appno=" + appno + ", calldesc=" + calldesc + ", recvd=" + recvd + ", epmac=" + epmac
				+ ", truefasle=" + truefasle + ", mandaterefno=" + mandaterefno + ", reqntype=" + reqntype
				+ ", effectivedate=" + effectivedate + ", bankacc=" + bankacc + ", bankaccno=" + bankaccno
				+ ", mandatestatus=" + mandatestatus + ", ifsccode=" + ifsccode + ", newifsc=" + newifsc + ", type1="
				+ type1 + ", mode=" + mode + ", nmcode=" + nmcode + ", deathdate=" + deathdate + ", srcebus=" + srcebus
				+ ", trusteeclientid=" + trusteeclientid + ", trusteename=" + trusteename + ", assigneeid=" + assigneeid
				+ ", assigneename=" + assigneename + ", clientnumber=" + clientnumber + ", custfullname=" + custfullname
				+ ", rs1name=" + rs1name + ", rs1status=" + rs1status + ", remark=" + remark + ", t180finalremark="
				+ t180finalremark + ", t180disreason=" + t180disreason + ", t180sampler=" + t180sampler + ", t180maker="
				+ t180maker + ", t180checker=" + t180checker + ", t180samplingDate=" + t180samplingDate
				+ ", t190finalRemark=" + t190finalRemark + ", t190DisReason=" + t190DisReason + ", t190SamplingName="
				+ t190SamplingName + ", t190SamplingDate=" + t190SamplingDate + ", sheetBeneName=" + sheetBeneName
				+ ", t90SheetBeneName=" + t90SheetBeneName + ", t90BankRemark=" + t90BankRemark + ", finalRemark="
				+ finalRemark + ", discrepancyReason=" + discrepancyReason + ", assignTo=" + assignTo
				+ ", makerCheckerStatus=" + makerCheckerStatus + ", checkerName=" + checkerName + ", processDate="
				+ processDate + ", t90Remarks=" + t90Remarks + ", t90DiscrepancyReason=" + t90DiscrepancyReason
				+ ", t90AssignTo=" + t90AssignTo + ", t90ProcessDate=" + t90ProcessDate + ", t30SheetBeneName="
				+ t30SheetBeneName + ", t30BankRemark=" + t30BankRemark + ", t30DiscrepancyReason="
				+ t30DiscrepancyReason + ", t30FinalRemarks=" + t30FinalRemarks + ", t30accNo=" + t30accNo
				+ ", detachmentstatus=" + detachmentstatus + ", t30assignto=" + t30assignto + ", t30processdate="
				+ t30processdate + ", bankName=" + bankName + ", branchName=" + branchName + "]";
	}

}
