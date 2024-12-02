package com.prodata.Payoutprocess.model;

public class ExportPayoutFile {

	String contractnumber, maturitydate, type, appno, calldesc, recvd, epmac, truefasle, mandaterefno, reqntype,
			effectivedate, bankacc, bankaccno, mandatestatus, ifsccode, newifsc, type1, mode, nmcode, deathdate,
			srcebus, trusteeclientid, trusteename, assigneeid, assigneename, clientnumber, custfullname, rs1name,
			rs1status, remark,t180finalremark, t180disreason, t180sampler, t180maker, t180checker, t180samplingDate,
			t190finalRemark, t190DisReason, t190SamplingName, t190SamplingDate;

	public ExportPayoutFile() {

	}
 
	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String rs1name,
			String rs1status, String t180finalremark, String t180disreason, String t180sampler,
			String t180maker, String t180checker, String t180samplingDate, String remark, String t190DisReason,
			String t190SamplingName, String t190SamplingDate) {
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
	}

	
	
	public ExportPayoutFile(String contractnumber, String maturitydate, String type, String appno, String calldesc,
			String recvd, String epmac, String truefasle, String mandaterefno, String reqntype, String effectivedate,
			String bankacc, String bankaccno, String mandatestatus, String ifsccode, String newifsc, String type1,
			String mode, String nmcode, String deathdate, String srcebus, String trusteeclientid, String trusteename,
			String assigneeid, String assigneename, String clientnumber, String custfullname, String rs1name,
			String rs1status,String remark) {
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
				+ t190SamplingName + ", t190SamplingDate=" + t190SamplingDate + "]";
	}

}
