package com.prodata.Payoutprocess.model;

public class LoanReprocessingModel {

	String callid, recvddatedateformat, calltype, subtype, callcategory, policyno, owner, callsource, location1, state,
			calldesc, custid, applicationno, callstatus, tatdate, expectedclosuredatetime, todadate, committat, days,
			ageing, escage, tatstatus, recvdby, callsourceref, prodcode, nri, recvdtime, callalerts, modeofdispatch,
			expresspayout, agentid, advisorname, affinitynonaffinity, upldate, uplname, customerfullname, assignid,
			assignname, MappFlag, ContactedBy, accountNo, ifsc, discrepancyRemark, discrepancyRaised, Remarks,
			remarksBY, remarkDate, chequeCopy, passbook, bankStatement, paymentReason, nMCode, clientNumber, indicator,
			nreNroIndication, remarksOkNotok, mode, prn, finalRemark;

//	String contractno, modeofpayment, factoryhouse, bankbranchcode, ifsccode, acountNo1, accounttype, name, amount,
//			type, dispatchby, instructions, gmid, sascode, sastype, ownerid, oldprn, date, discrepancyTag, remarks,
//			reference, subtypeteam, remarksby, crossrefpolicy,  crossrefapplication, spaarcpayinacno,
//			chequecopy,bankstatement,branchname;
//	

	String contractno, modeofpayment, factoryhouse, bankbranchcode, ifsccode, acountNo1, accounttype, name, amount,
			type, dispatchby, instructions, gmid, sascode, sastype, ownerid, oldprn, date, discrepancyTag, remarks1,
			reference, subtypeteam, remarksby1, crossrefpolicy, applicationno1, crossrefapplication, spaarcpayinacno,
			ifsccode1, chequecopy, passbook1, bankstatement, branchname;

	String assigneegroup, subgroup, notesbyassignor, decision, assignee, documentReceived;

	public LoanReprocessingModel(String contractno, String modeofpayment, String factoryhouse, String bankbranchcode,
			String ifsccode, String acountNo1, String accounttype, String name, String amount, String type,
			String dispatchby,String instructions, String callid, String sascode, String sastype, String ownerid, String oldprn,
			 String date, String discrepancyTag, String remarks1, String reference,
			String subtypeteam, String remarksby1, String crossrefpolicy, String applicationno1,
			String crossrefapplication, String spaarcpayinacno, String ifsccode1, String chequecopy, String passbook1,
			String bankstatement, String branchname) {
		super();
		this.contractno = contractno;
		this.modeofpayment = modeofpayment;
		this.factoryhouse = factoryhouse;
		this.bankbranchcode = bankbranchcode;
		this.ifsccode = ifsccode;
		this.acountNo1 = acountNo1;
		this.accounttype = accounttype;
		this.name = name;
		this.amount = amount;
		this.type = type;
		this.dispatchby = dispatchby;
		this.instructions = instructions;
		this.callid = callid;
		this.sascode = sascode;
		this.sastype = sastype;
		this.ownerid = ownerid;
		this.oldprn = oldprn;
		this.date = date;
		this.discrepancyTag = discrepancyTag;
		this.remarks1 = remarks1;
		this.reference = reference;
		this.subtypeteam = subtypeteam;
		this.remarksby1 = remarksby1;
		this.crossrefpolicy = crossrefpolicy;
		this.applicationno1 = applicationno1;
		this.crossrefapplication = crossrefapplication;
		this.spaarcpayinacno = spaarcpayinacno;
		this.ifsccode1 = ifsccode1;
		this.chequecopy = chequecopy;
		this.passbook1 = passbook1;
		this.bankstatement = bankstatement;
		this.branchname = branchname;

	}

	public LoanReprocessingModel(String callid, String recvddatedateformat, String calltype, String subtype,
			String callcategory, String policyno, String owner, String callsource, String location1, String state,
			String calldesc, String custid, String applicationno, String callstatus, String tatdate,
			String expectedclosuredatetime, String todadate, String committat, String days, String ageing,
			String escage, String tatstatus, String recvdby, String callsourceref, String prodcode, String nri,
			String recvdtime, String callalerts, String modeofdispatch, String expresspayout, String agentid,
			String advisorname, String affinitynonaffinity, String upldate, String uplname, String customerfullname,
			String assignid, String assignname, String mappFlag, String contactedBy, String accountNo, String ifsc,
			String discrepancyRemark, String discrepancyRaised, String remarks, String remarksBY, String remarkDate,
			String chequeCopy, String passbook, String bankStatement, String paymentReason, String nMCode,
			String clientNumber, String indicator, String nreNroIndication, String remarksOkNotok, String assigneegroup,
			String subgroup, String notesbyassignor, String decision, String documentReceived) {
		super();
		this.callid = callid;
		this.recvddatedateformat = recvddatedateformat;
		this.calltype = calltype;
		this.subtype = subtype;
		this.callcategory = callcategory;
		this.policyno = policyno;
		this.owner = owner;
		this.callsource = callsource;
		this.location1 = location1;
		this.state = state;
		this.calldesc = calldesc;
		this.custid = custid;
		this.applicationno = applicationno;
		this.callstatus = callstatus;
		this.tatdate = tatdate;
		this.expectedclosuredatetime = expectedclosuredatetime;
		this.todadate = todadate;
		this.committat = committat;
		this.days = days;
		this.ageing = ageing;
		this.escage = escage;
		this.tatstatus = tatstatus;
		this.recvdby = recvdby;
		this.callsourceref = callsourceref;
		this.prodcode = prodcode;
		this.nri = nri;
		this.recvdtime = recvdtime;
		this.callalerts = callalerts;
		this.modeofdispatch = modeofdispatch;
		this.expresspayout = expresspayout;
		this.agentid = agentid;
		this.advisorname = advisorname;
		this.affinitynonaffinity = affinitynonaffinity;
		this.upldate = upldate;
		this.uplname = uplname;
		this.customerfullname = customerfullname;
		this.assignid = assignid;
		this.assignname = assignname;
		this.MappFlag = mappFlag;
		this.ContactedBy = contactedBy;
		this.accountNo = accountNo;
		this.ifsc = ifsc;
		this.discrepancyRemark = discrepancyRemark;
		this.discrepancyRaised = discrepancyRaised;
		this.Remarks = remarks;
		this.remarksBY = remarksBY;
		this.remarkDate = remarkDate;
		this.chequeCopy = chequeCopy;
		this.passbook = passbook;
		this.bankStatement = bankStatement;
		this.paymentReason = paymentReason;
		this.nMCode = nMCode;
		this.clientNumber = clientNumber;
		this.indicator = indicator;
		this.nreNroIndication = nreNroIndication;
		this.remarksOkNotok = remarksOkNotok;
		this.documentReceived = documentReceived;
	}
	
	
	@Override
	public String toString() {
		return "LoanReprocessingModel [callid=" + callid + ", recvddatedateformat=" + recvddatedateformat
				+ ", calltype=" + calltype + ", subtype=" + subtype + ", callcategory=" + callcategory + ", policyno="
				+ policyno + ", owner=" + owner + ", callsource=" + callsource + ", location1=" + location1 + ", state="
				+ state + ", calldesc=" + calldesc + ", custid=" + custid + ", applicationno=" + applicationno
				+ ", callstatus=" + callstatus + ", tatdate=" + tatdate + ", expectedclosuredatetime="
				+ expectedclosuredatetime + ", todadate=" + todadate + ", committat=" + committat + ", days=" + days
				+ ", ageing=" + ageing + ", escage=" + escage + ", tatstatus=" + tatstatus + ", recvdby=" + recvdby
				+ ", callsourceref=" + callsourceref + ", prodcode=" + prodcode + ", nri=" + nri + ", recvdtime="
				+ recvdtime + ", callalerts=" + callalerts + ", modeofdispatch=" + modeofdispatch + ", expresspayout="
				+ expresspayout + ", agentid=" + agentid + ", advisorname=" + advisorname + ", affinitynonaffinity="
				+ affinitynonaffinity + ", upldate=" + upldate + ", uplname=" + uplname + ", customerfullname="
				+ customerfullname + ", assignid=" + assignid + ", assignname=" + assignname + ", MappFlag=" + MappFlag
				+ ", ContactedBy=" + ContactedBy + ", accountNo=" + accountNo + ", ifsc=" + ifsc
				+ ", discrepancyRemark=" + discrepancyRemark + ", discrepancyRaised=" + discrepancyRaised + ", Remarks="
				+ Remarks + ", remarksBY=" + remarksBY + ", remarkDate=" + remarkDate + ", chequeCopy=" + chequeCopy
				+ ", passbook=" + passbook + ", bankStatement=" + bankStatement + ", paymentReason=" + paymentReason
				+ ", nMCode=" + nMCode + ", clientNumber=" + clientNumber + ", indicator=" + indicator
				+ ", nreNroIndication=" + nreNroIndication + ", remarksOkNotok=" + remarksOkNotok + ", mode=" + mode
				+ ", prn=" + prn + ", finalRemark=" + finalRemark + ", contractno=" + contractno + ", modeofpayment="
				+ modeofpayment + ", factoryhouse=" + factoryhouse + ", bankbranchcode=" + bankbranchcode
				+ ", ifsccode=" + ifsccode + ", acountNo1=" + acountNo1 + ", accounttype=" + accounttype + ", name="
				+ name + ", amount=" + amount + ", type=" + type + ", dispatchby=" + dispatchby + ", instructions="
				+ instructions + ", gmid=" + gmid + ", sascode=" + sascode + ", sastype=" + sastype + ", ownerid="
				+ ownerid + ", oldprn=" + oldprn + ", date=" + date + ", discrepancyTag=" + discrepancyTag
				+ ", remarks1=" + remarks1 + ", reference=" + reference + ", subtypeteam=" + subtypeteam
				+ ", remarksby1=" + remarksby1 + ", crossrefpolicy=" + crossrefpolicy + ", applicationno1="
				+ applicationno1 + ", crossrefapplication=" + crossrefapplication + ", spaarcpayinacno="
				+ spaarcpayinacno + ", ifsccode1=" + ifsccode1 + ", chequecopy=" + chequecopy + ", passbook1="
				+ passbook1 + ", bankstatement=" + bankstatement + ", branchname=" + branchname + ", assigneegroup="
				+ assigneegroup + ", subgroup=" + subgroup + ", notesbyassignor=" + notesbyassignor + ", decision="
				+ decision + ", assignee=" + assignee + ", documentReceived=" + documentReceived + "]";
	}

	public LoanReprocessingModel(String policyno, String customerfullname, String accountNo, String ifsc, String custid,
			String paymentReason) {
		super();
		this.policyno = policyno;
		this.customerfullname = customerfullname;
		this.accountNo = accountNo;
		this.ifsc = ifsc;
		this.custid = custid;
		this.paymentReason = paymentReason;
	}

	public LoanReprocessingModel(String callid, String assigneegroup, String assignee, String subgroup,
			String discrepancyRemark, String decision, String policyno) {
		super();
		this.callid = callid;
		this.assigneegroup = assigneegroup;
		this.subgroup = subgroup;
		this.discrepancyRemark = discrepancyRemark;
		this.decision = decision;
		this.assignee = assignee;
		this.policyno = policyno;

	}

	public LoanReprocessingModel(String callid, String assigneegroup, String subgroup, String assignee,
			String notesbyassignor, String documentReceived, String policyno, String customerfullname) {
		super();
		this.callid = callid;
		this.assigneegroup = assigneegroup;
		this.subgroup = subgroup;
		this.assignee = assignee;
		this.notesbyassignor = notesbyassignor;
		this.documentReceived = documentReceived;
		this.policyno = policyno;
		this.customerfullname = customerfullname;

	}

	public LoanReprocessingModel(String upldate, String policyno, String callid, String amount, String custid,
			String customerfullname, String mode, String nMCode, String ifsc, String accountNo, String prn,
			String finalRemark, String discrepancyRemark) {
		super();
		this.upldate = upldate;
		this.policyno = policyno;
		this.callid = callid;
		this.amount = amount;
		this.custid = custid;
		this.customerfullname = customerfullname;
		this.mode = mode;
		this.nMCode = nMCode;
		this.ifsc = ifsc;
		this.accountNo = accountNo;
		this.prn = prn;
		this.finalRemark = finalRemark;
		this.discrepancyRemark = discrepancyRemark;

	}

	public LoanReprocessingModel() {
		 
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getRecvddatedateformat() {
		return recvddatedateformat;
	}

	public void setRecvddatedateformat(String recvddatedateformat) {
		this.recvddatedateformat = recvddatedateformat;
	}

	public String getCalltype() {
		return calltype;
	}

	public void setCalltype(String calltype) {
		this.calltype = calltype;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getCallcategory() {
		return callcategory;
	}

	public void setCallcategory(String callcategory) {
		this.callcategory = callcategory;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getCallsource() {
		return callsource;
	}

	public void setCallsource(String callsource) {
		this.callsource = callsource;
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

	public String getCalldesc() {
		return calldesc;
	}

	public void setCalldesc(String calldesc) {
		this.calldesc = calldesc;
	}

	public String getCustid() {
		return custid;
	}

	public void setCustid(String custid) {
		this.custid = custid;
	}

	public String getApplicationno() {
		return applicationno;
	}

	public void setApplicationno(String applicationno) {
		this.applicationno = applicationno;
	}

	public String getCallstatus() {
		return callstatus;
	}

	public void setCallstatus(String callstatus) {
		this.callstatus = callstatus;
	}

	public String getTatdate() {
		return tatdate;
	}

	public void setTatdate(String tatdate) {
		this.tatdate = tatdate;
	}

	public String getExpectedclosuredatetime() {
		return expectedclosuredatetime;
	}

	public void setExpectedclosuredatetime(String expectedclosuredatetime) {
		this.expectedclosuredatetime = expectedclosuredatetime;
	}

	public String getTodadate() {
		return todadate;
	}

	public void setTodadate(String todadate) {
		this.todadate = todadate;
	}

	public String getCommittat() {
		return committat;
	}

	public void setCommittat(String committat) {
		this.committat = committat;
	}

	public String getDays() {
		return days;
	}

	public void setDays(String days) {
		this.days = days;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getEscage() {
		return escage;
	}

	public void setEscage(String escage) {
		this.escage = escage;
	}

	public String getTatstatus() {
		return tatstatus;
	}

	public void setTatstatus(String tatstatus) {
		this.tatstatus = tatstatus;
	}

	public String getRecvdby() {
		return recvdby;
	}

	public void setRecvdby(String recvdby) {
		this.recvdby = recvdby;
	}

	public String getCallsourceref() {
		return callsourceref;
	}

	public void setCallsourceref(String callsourceref) {
		this.callsourceref = callsourceref;
	}

	public String getProdcode() {
		return prodcode;
	}

	public void setProdcode(String prodcode) {
		this.prodcode = prodcode;
	}

	public String getNri() {
		return nri;
	}

	public void setNri(String nri) {
		this.nri = nri;
	}

	public String getRecvdtime() {
		return recvdtime;
	}

	public void setRecvdtime(String recvdtime) {
		this.recvdtime = recvdtime;
	}

	public String getCallalerts() {
		return callalerts;
	}

	public void setCallalerts(String callalerts) {
		this.callalerts = callalerts;
	}

	public String getModeofdispatch() {
		return modeofdispatch;
	}

	public void setModeofdispatch(String modeofdispatch) {
		this.modeofdispatch = modeofdispatch;
	}

	public String getExpresspayout() {
		return expresspayout;
	}

	public void setExpresspayout(String expresspayout) {
		this.expresspayout = expresspayout;
	}

	public String getAgentid() {
		return agentid;
	}

	public void setAgentid(String agentid) {
		this.agentid = agentid;
	}

	public String getAdvisorname() {
		return advisorname;
	}

	public void setAdvisorname(String advisorname) {
		this.advisorname = advisorname;
	}

	public String getAffinitynonaffinity() {
		return affinitynonaffinity;
	}

	public void setAffinitynonaffinity(String affinitynonaffinity) {
		this.affinitynonaffinity = affinitynonaffinity;
	}

	public String getUpldate() {
		return upldate;
	}

	public void setUpldate(String upldate) {
		this.upldate = upldate;
	}

	public String getUplname() {
		return uplname;
	}

	public void setUplname(String uplname) {
		this.uplname = uplname;
	}

	public String getCustomerfullname() {
		return customerfullname;
	}

	public void setCustomerfullname(String customerfullname) {
		this.customerfullname = customerfullname;
	}

	public String getAssignid() {
		return assignid;
	}

	public void setAssignid(String assignid) {
		this.assignid = assignid;
	}

	public String getAssignname() {
		return assignname;
	}

	public void setAssignname(String assignname) {
		this.assignname = assignname;
	}

	public String getMappFlag() {
		return MappFlag;
	}

	public void setMappFlag(String mappFlag) {
		MappFlag = mappFlag;
	}

	public String getContactedBy() {
		return ContactedBy;
	}

	public void setContactedBy(String contactedBy) {
		ContactedBy = contactedBy;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getDiscrepancyRemark() {
		return discrepancyRemark;
	}

	public void setDiscrepancyRemark(String discrepancyRemark) {
		this.discrepancyRemark = discrepancyRemark;
	}

	public String getDiscrepancyRaised() {
		return discrepancyRaised;
	}

	public void setDiscrepancyRaised(String discrepancyRaised) {
		this.discrepancyRaised = discrepancyRaised;
	}

	public String getRemarks() {
		return Remarks;
	}

	public void setRemarks(String remarks) {
		Remarks = remarks;
	}

	public String getRemarksBY() {
		return remarksBY;
	}

	public void setRemarksBY(String remarksBY) {
		this.remarksBY = remarksBY;
	}

	public String getRemarkDate() {
		return remarkDate;
	}

	public void setRemarkDate(String remarkDate) {
		this.remarkDate = remarkDate;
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

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}

	public String getnMCode() {
		return nMCode;
	}

	public void setnMCode(String nMCode) {
		this.nMCode = nMCode;
	}

	public String getClientNumber() {
		return clientNumber;
	}

	public void setClientNumber(String clientNumber) {
		this.clientNumber = clientNumber;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getNreNroIndication() {
		return nreNroIndication;
	}

	public void setNreNroIndication(String nreNroIndication) {
		this.nreNroIndication = nreNroIndication;
	}

	public String getRemarksOkNotok() {
		return remarksOkNotok;
	}

	public void setRemarksOkNotok(String remarksOkNotok) {
		this.remarksOkNotok = remarksOkNotok;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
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

	public String getAcountNo1() {
		return acountNo1;
	}

	public void setAcountNo1(String acountNo1) {
		this.acountNo1 = acountNo1;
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

	public String getOwnerid() {
		return ownerid;
	}

	public void setOwnerid(String ownerid) {
		this.ownerid = ownerid;
	}

	public String getOldprn() {
		return oldprn;
	}

	public void setOldprn(String oldprn) {
		this.oldprn = oldprn;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getDiscrepancyTag() {
		return discrepancyTag;
	}

	public void setDiscrepancyTag(String discrepancyTag) {
		this.discrepancyTag = discrepancyTag;
	}

	public String getRemarks1() {
		return remarks1;
	}

	public void setRemarks1(String remarks1) {
		this.remarks1 = remarks1;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getSubtypeteam() {
		return subtypeteam;
	}

	public void setSubtypeteam(String subtypeteam) {
		this.subtypeteam = subtypeteam;
	}

	public String getRemarksby1() {
		return remarksby1;
	}

	public void setRemarksby1(String remarksby1) {
		this.remarksby1 = remarksby1;
	}

	public String getCrossrefpolicy() {
		return crossrefpolicy;
	}

	public void setCrossrefpolicy(String crossrefpolicy) {
		this.crossrefpolicy = crossrefpolicy;
	}

	public String getApplicationno1() {
		return applicationno1;
	}

	public void setApplicationno1(String applicationno1) {
		this.applicationno1 = applicationno1;
	}

	public String getCrossrefapplication() {
		return crossrefapplication;
	}

	public void setCrossrefapplication(String crossrefapplication) {
		this.crossrefapplication = crossrefapplication;
	}

	public String getSpaarcpayinacno() {
		return spaarcpayinacno;
	}

	public void setSpaarcpayinacno(String spaarcpayinacno) {
		this.spaarcpayinacno = spaarcpayinacno;
	}

	public String getIfsccode1() {
		return ifsccode1;
	}

	public void setIfsccode1(String ifsccode1) {
		this.ifsccode1 = ifsccode1;
	}

	public String getChequecopy() {
		return chequecopy;
	}

	public void setChequecopy(String chequecopy) {
		this.chequecopy = chequecopy;
	}

	public String getPassbook1() {
		return passbook1;
	}

	public void setPassbook1(String passbook1) {
		this.passbook1 = passbook1;
	}

	public String getBankstatement() {
		return bankstatement;
	}

	public void setBankstatement(String bankstatement) {
		this.bankstatement = bankstatement;
	}

	public String getBranchname() {
		return branchname;
	}

	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}

	public String getAssigneegroup() {
		return assigneegroup;
	}

	public void setAssigneegroup(String assigneegroup) {
		this.assigneegroup = assigneegroup;
	}

	public String getSubgroup() {
		return subgroup;
	}

	public void setSubgroup(String subgroup) {
		this.subgroup = subgroup;
	}

	public String getNotesbyassignor() {
		return notesbyassignor;
	}

	public void setNotesbyassignor(String notesbyassignor) {
		this.notesbyassignor = notesbyassignor;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getDocumentReceived() {
		return documentReceived;
	}

	public void setDocumentReceived(String documentReceived) {
		this.documentReceived = documentReceived;
	}


}
