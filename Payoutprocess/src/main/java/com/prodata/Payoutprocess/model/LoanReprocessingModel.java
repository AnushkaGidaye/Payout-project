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

	String currentDate, recvdDate, reqnNo, cheqNo, payAmt, reqnType, policyNo, ttmprcNo, salutl, custFullName, lsurName,
			cltAddr01, cltAddr02, cltAddr03, cltAddr04, cltAddr05, landmark, cltpCode, rmblPhone, stdHome01, stdHome02,
			homePh01, homePh02, description, cntType, ctypeDes, agntNum, aggivName, agsurName, agntAd01, agntAd02,
			agntAd03, agntAd04, agntAd05, lndmark, pcode, grossPrem, pmiscChg, sduty, asgnInd, cpDate, sinstAmt, ptDate,
			splIndic, mbnkRef, rstaFlag, rinternet, emailOff, agstdHome01, agstdHome02, aghomePh01, aghomePh02,
			agemailOff, pymtSurc, adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07, adsc08, adsc09, adsc10,
			forAttOf, netAmt, bankAccKey, bankKey, bankDesc, branchDesc, bankAccDsc, remitType, recDate, authCode,
			collAmt, statCode, cownNum, asgnNum, bnyClt, prmDetails, mlResInd, chdrStcdE, noteLine01, noteLine02,
			noteLine03, noteLine04, noteLine05, zisolName, descr, tdstot, gross, agclntNum, zmastrcd;

	String contractno, modeofpayment, factoryhouse, bankbranchcode, ifsccode, acountNo1, accounttype, name, amount,
			type, dispatchby, instructions, gmid, sascode, sastype, ownerid, oldprn, date, discrepancyTag, remarks1,
			reference, subtypeteam, remarksby1, crossrefpolicy, applicationno1, crossrefapplication, spaarcpayinacno,
			ifsccode1, chequecopy, passbook1, bankstatement, branchname;

	String assigneegroup, subgroup, notesbyassignor, decision, assignee, documentReceived;

	public LoanReprocessingModel(String contractno, String modeofpayment, String factoryhouse, String bankbranchcode,
			String ifsccode, String acountNo1, String accounttype, String name, String amount, String type,
			String dispatchby, String branchname, String instructions, String gmid, String sascode, String sastype,
			String ownerid, String oldprn) {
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
		this.branchname = branchname;
		this.instructions = instructions;
		this.gmid = gmid;
		this.callid = callid;
		this.sascode = sascode;
		this.sastype = sastype;
		this.ownerid = ownerid;
		this.oldprn = oldprn;

	}

	public LoanReprocessingModel(String contractno, String modeofpayment, String factoryhouse, String bankbranchcode,
			String ifsccode, String acountNo1, String accounttype, String name, String amount, String type,
			String dispatchby, String instructions, String callid, String sascode, String sastype, String ownerid,
			String oldprn, String date, String discrepancyTag, String remarks1, String reference, String subtypeteam,
			String remarksby1, String crossrefpolicy, String applicationno1, String crossrefapplication,
			String spaarcpayinacno, String ifsccode1, String chequecopy, String passbook1, String bankstatement,
			String branchname) {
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
				+ ", prn=" + prn + ", finalRemark=" + finalRemark + ", currentDate=" + currentDate + ", recvdDate="
				+ recvdDate + ", reqnNo=" + reqnNo + ", cheqNo=" + cheqNo + ", payAmt=" + payAmt + ", reqnType="
				+ reqnType + ", policyNo=" + policyNo + ", ttmprcNo=" + ttmprcNo + ", salutl=" + salutl
				+ ", custFullName=" + custFullName + ", lsurName=" + lsurName + ", cltAddr01=" + cltAddr01
				+ ", cltAddr02=" + cltAddr02 + ", cltAddr03=" + cltAddr03 + ", cltAddr04=" + cltAddr04 + ", cltAddr05="
				+ cltAddr05 + ", landmark=" + landmark + ", cltpCode=" + cltpCode + ", rmblPhone=" + rmblPhone
				+ ", stdHome01=" + stdHome01 + ", stdHome02=" + stdHome02 + ", homePh01=" + homePh01 + ", homePh02="
				+ homePh02 + ", description=" + description + ", cntType=" + cntType + ", ctypeDes=" + ctypeDes
				+ ", agntNum=" + agntNum + ", aggivName=" + aggivName + ", agsurName=" + agsurName + ", agntAd01="
				+ agntAd01 + ", agntAd02=" + agntAd02 + ", agntAd03=" + agntAd03 + ", agntAd04=" + agntAd04
				+ ", agntAd05=" + agntAd05 + ", lndmark=" + lndmark + ", pcode=" + pcode + ", grossPrem=" + grossPrem
				+ ", pmiscChg=" + pmiscChg + ", sduty=" + sduty + ", asgnInd=" + asgnInd + ", cpDate=" + cpDate
				+ ", sinstAmt=" + sinstAmt + ", ptDate=" + ptDate + ", splIndic=" + splIndic + ", mbnkRef=" + mbnkRef
				+ ", rstaFlag=" + rstaFlag + ", rinternet=" + rinternet + ", emailOff=" + emailOff + ", agstdHome01="
				+ agstdHome01 + ", agstdHome02=" + agstdHome02 + ", aghomePh01=" + aghomePh01 + ", aghomePh02="
				+ aghomePh02 + ", agemailOff=" + agemailOff + ", pymtSurc=" + pymtSurc + ", adsc01=" + adsc01
				+ ", adsc02=" + adsc02 + ", adsc03=" + adsc03 + ", adsc04=" + adsc04 + ", adsc05=" + adsc05
				+ ", adsc06=" + adsc06 + ", adsc07=" + adsc07 + ", adsc08=" + adsc08 + ", adsc09=" + adsc09
				+ ", adsc10=" + adsc10 + ", forAttOf=" + forAttOf + ", netAmt=" + netAmt + ", bankAccKey=" + bankAccKey
				+ ", bankKey=" + bankKey + ", bankDesc=" + bankDesc + ", branchDesc=" + branchDesc + ", bankAccDsc="
				+ bankAccDsc + ", remitType=" + remitType + ", recDate=" + recDate + ", authCode=" + authCode
				+ ", collAmt=" + collAmt + ", statCode=" + statCode + ", cownNum=" + cownNum + ", asgnNum=" + asgnNum
				+ ", bnyClt=" + bnyClt + ", prmDetails=" + prmDetails + ", mlResInd=" + mlResInd + ", chdrStcdE="
				+ chdrStcdE + ", noteLine01=" + noteLine01 + ", noteLine02=" + noteLine02 + ", noteLine03=" + noteLine03
				+ ", noteLine04=" + noteLine04 + ", noteLine05=" + noteLine05 + ", zisolName=" + zisolName + ", descr="
				+ descr + ", tdstot=" + tdstot + ", gross=" + gross + ", agclntNum=" + agclntNum + ", zmastrcd="
				+ zmastrcd + ", contractno=" + contractno + ", modeofpayment=" + modeofpayment + ", factoryhouse="
				+ factoryhouse + ", bankbranchcode=" + bankbranchcode + ", ifsccode=" + ifsccode + ", acountNo1="
				+ acountNo1 + ", accounttype=" + accounttype + ", name=" + name + ", amount=" + amount + ", type="
				+ type + ", dispatchby=" + dispatchby + ", instructions=" + instructions + ", gmid=" + gmid
				+ ", sascode=" + sascode + ", sastype=" + sastype + ", ownerid=" + ownerid + ", oldprn=" + oldprn
				+ ", date=" + date + ", discrepancyTag=" + discrepancyTag + ", remarks1=" + remarks1 + ", reference="
				+ reference + ", subtypeteam=" + subtypeteam + ", remarksby1=" + remarksby1 + ", crossrefpolicy="
				+ crossrefpolicy + ", applicationno1=" + applicationno1 + ", crossrefapplication=" + crossrefapplication
				+ ", spaarcpayinacno=" + spaarcpayinacno + ", ifsccode1=" + ifsccode1 + ", chequecopy=" + chequecopy
				+ ", passbook1=" + passbook1 + ", bankstatement=" + bankstatement + ", branchname=" + branchname
				+ ", assigneegroup=" + assigneegroup + ", subgroup=" + subgroup + ", notesbyassignor=" + notesbyassignor
				+ ", decision=" + decision + ", assignee=" + assignee + ", documentReceived=" + documentReceived + "]";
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

	public LoanReprocessingModel(String currentDate, String recvdDate, String clientNumber, String reqnNo,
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
	
	

	public String getCurrentDate() {
		return currentDate;
	}

	public void setCurrentDate(String currentDate) {
		this.currentDate = currentDate;
	}

	public String getRecvdDate() {
		return recvdDate;
	}

	public void setRecvdDate(String recvdDate) {
		this.recvdDate = recvdDate;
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

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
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

	public String getCustFullName() {
		return custFullName;
	}

	public void setCustFullName(String custFullName) {
		this.custFullName = custFullName;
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
