package com.prodata.Payoutprocess.model;

public class ExportTOFMainOutput {
	
	String callid,calltype,subtype,callsource,recvddate,assignee,location1,policyno,policystatus, applicationno,amount,
	sourcepolicyholdername,clientId,targetclientid,amountfortransfer1,targetapplicationno2,targetcontractno2,amountfortransfer2,
	targetapplicationno3,targetcontractno3,amountfortransfer3,targetpolicyholdername,approver,approver2,approverDNPRenewal,
	createdby,createddate, approver1selected,approver2selected,stateheadapprover,dnpapprover,approvalcheckstatus,
	approvalrequiredreason, approvercheckeddate ,approvercheckeduser, holdflag,holdreason,holdcallid,holdownership,
	holddepartmentname,namematchtatus,currentstatus,namemismatchreason, tofdonedate,tofdoneuser,glcode,userselectedglcode,managerqueuestatus,
	discrepancy,transactionno,prnno,namecheckuser,approvercheckuser,discuser,assigneeuser,mwpauser,managerqueueuser;

	public ExportTOFMainOutput(String callid, String calltype, String subtype, String callsource, String recvddate,
			String assignee, String location1, String policyno, String policystatus, String applicationno,
			String amount, String sourcepolicyholdername, String clientId, String targetclientid,
			String amountfortransfer1, String targetapplicationno2, String targetcontractno2, String amountfortransfer2,
			String targetapplicationno3, String targetcontractno3, String amountfortransfer3,
			String targetpolicyholdername, String approver, String approver2, String approverDNPRenewal,
			String createdby, String createddate, String approver1selected, String approver2selected,
			String stateheadapprover, String dnpapprover, String approvalcheckstatus, String approvalrequiredreason,
			String approvercheckeddate, String approvercheckeduser, String holdflag, String holdreason,
			String holdcallid, String holdownership, String holddepartmentname, String namematchtatus,
			String currentstatus, String namemismatchreason, String tofdonedate, String tofdoneuser, String glcode,
			String userselectedglcode, String managerqueuestatus, String discrepancy, String transactionno,
			String prnno, String namecheckuser, String approvercheckuser, String discuser, String assigneeuser,
			String mwpauser, String managerqueueuser) {
		super();
		this.callid = callid;
		this.calltype = calltype;
		this.subtype = subtype;
		this.callsource = callsource;
		this.recvddate = recvddate;
		this.assignee = assignee;
		this.location1 = location1;
		this.policyno = policyno;
		this.policystatus = policystatus;
		this.applicationno = applicationno;
		this.amount = amount;
		this.sourcepolicyholdername = sourcepolicyholdername;
		this.clientId = clientId;
		this.targetclientid = targetclientid;
		this.amountfortransfer1 = amountfortransfer1;
		this.targetapplicationno2 = targetapplicationno2;
		this.targetcontractno2 = targetcontractno2;
		this.amountfortransfer2 = amountfortransfer2;
		this.targetapplicationno3 = targetapplicationno3;
		this.targetcontractno3 = targetcontractno3;
		this.amountfortransfer3 = amountfortransfer3;
		this.targetpolicyholdername = targetpolicyholdername;
		this.approver = approver;
		this.approver2 = approver2;
		this.approverDNPRenewal = approverDNPRenewal;
		this.createdby = createdby;
		this.createddate = createddate;
		this.approver1selected = approver1selected;
		this.approver2selected = approver2selected;
		this.stateheadapprover = stateheadapprover;
		this.dnpapprover = dnpapprover;
		this.approvalcheckstatus = approvalcheckstatus;
		this.approvalrequiredreason = approvalrequiredreason;
		this.approvercheckeddate = approvercheckeddate;
		this.approvercheckeduser = approvercheckeduser;
		this.holdflag = holdflag;
		this.holdreason = holdreason;
		this.holdcallid = holdcallid;
		this.holdownership = holdownership;
		this.holddepartmentname = holddepartmentname;
		this.namematchtatus = namematchtatus;
		this.currentstatus = currentstatus;
		this.namemismatchreason = namemismatchreason;
		this.tofdonedate = tofdonedate;
		this.tofdoneuser = tofdoneuser;
		this.glcode = glcode;
		this.userselectedglcode = userselectedglcode;
		this.managerqueuestatus = managerqueuestatus;
		this.discrepancy = discrepancy;
		this.transactionno = transactionno;
		this.prnno = prnno;
		this.namecheckuser = namecheckuser;
		this.approvercheckuser = approvercheckuser;
		this.discuser = discuser;
		this.assigneeuser = assigneeuser;
		this.mwpauser = mwpauser;
		this.managerqueueuser = managerqueueuser;
	}

	public ExportTOFMainOutput() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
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

	public String getCallsource() {
		return callsource;
	}

	public void setCallsource(String callsource) {
		this.callsource = callsource;
	}

	public String getRecvddate() {
		return recvddate;
	}

	public void setRecvddate(String recvddate) {
		this.recvddate = recvddate;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getLocation1() {
		return location1;
	}

	public void setLocation1(String location1) {
		this.location1 = location1;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getPolicystatus() {
		return policystatus;
	}

	public void setPolicystatus(String policystatus) {
		this.policystatus = policystatus;
	}

	public String getApplicationno() {
		return applicationno;
	}

	public void setApplicationno(String applicationno) {
		this.applicationno = applicationno;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getSourcepolicyholdername() {
		return sourcepolicyholdername;
	}

	public void setSourcepolicyholdername(String sourcepolicyholdername) {
		this.sourcepolicyholdername = sourcepolicyholdername;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getTargetclientid() {
		return targetclientid;
	}

	public void setTargetclientid(String targetclientid) {
		this.targetclientid = targetclientid;
	}

	public String getAmountfortransfer1() {
		return amountfortransfer1;
	}

	public void setAmountfortransfer1(String amountfortransfer1) {
		this.amountfortransfer1 = amountfortransfer1;
	}

	public String getTargetapplicationno2() {
		return targetapplicationno2;
	}

	public void setTargetapplicationno2(String targetapplicationno2) {
		this.targetapplicationno2 = targetapplicationno2;
	}

	public String getTargetcontractno2() {
		return targetcontractno2;
	}

	public void setTargetcontractno2(String targetcontractno2) {
		this.targetcontractno2 = targetcontractno2;
	}

	public String getAmountfortransfer2() {
		return amountfortransfer2;
	}

	public void setAmountfortransfer2(String amountfortransfer2) {
		this.amountfortransfer2 = amountfortransfer2;
	}

	public String getTargetapplicationno3() {
		return targetapplicationno3;
	}

	public void setTargetapplicationno3(String targetapplicationno3) {
		this.targetapplicationno3 = targetapplicationno3;
	}

	public String getTargetcontractno3() {
		return targetcontractno3;
	}

	public void setTargetcontractno3(String targetcontractno3) {
		this.targetcontractno3 = targetcontractno3;
	}

	public String getAmountfortransfer3() {
		return amountfortransfer3;
	}

	public void setAmountfortransfer3(String amountfortransfer3) {
		this.amountfortransfer3 = amountfortransfer3;
	}

	public String getTargetpolicyholdername() {
		return targetpolicyholdername;
	}

	public void setTargetpolicyholdername(String targetpolicyholdername) {
		this.targetpolicyholdername = targetpolicyholdername;
	}

	public String getApprover() {
		return approver;
	}

	public void setApprover(String approver) {
		this.approver = approver;
	}

	public String getApprover2() {
		return approver2;
	}

	public void setApprover2(String approver2) {
		this.approver2 = approver2;
	}

	public String getApproverDNPRenewal() {
		return approverDNPRenewal;
	}

	public void setApproverDNPRenewal(String approverDNPRenewal) {
		this.approverDNPRenewal = approverDNPRenewal;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getCreateddate() {
		return createddate;
	}

	public void setCreateddate(String createddate) {
		this.createddate = createddate;
	}

	public String getApprover1selected() {
		return approver1selected;
	}

	public void setApprover1selected(String approver1selected) {
		this.approver1selected = approver1selected;
	}

	public String getApprover2selected() {
		return approver2selected;
	}

	public void setApprover2selected(String approver2selected) {
		this.approver2selected = approver2selected;
	}

	public String getStateheadapprover() {
		return stateheadapprover;
	}

	public void setStateheadapprover(String stateheadapprover) {
		this.stateheadapprover = stateheadapprover;
	}

	public String getDnpapprover() {
		return dnpapprover;
	}

	public void setDnpapprover(String dnpapprover) {
		this.dnpapprover = dnpapprover;
	}

	public String getApprovalcheckstatus() {
		return approvalcheckstatus;
	}

	public void setApprovalcheckstatus(String approvalcheckstatus) {
		this.approvalcheckstatus = approvalcheckstatus;
	}

	public String getApprovalrequiredreason() {
		return approvalrequiredreason;
	}

	public void setApprovalrequiredreason(String approvalrequiredreason) {
		this.approvalrequiredreason = approvalrequiredreason;
	}

	public String getApprovercheckeddate() {
		return approvercheckeddate;
	}

	public void setApprovercheckeddate(String approvercheckeddate) {
		this.approvercheckeddate = approvercheckeddate;
	}

	public String getApprovercheckeduser() {
		return approvercheckeduser;
	}

	public void setApprovercheckeduser(String approvercheckeduser) {
		this.approvercheckeduser = approvercheckeduser;
	}

	public String getHoldflag() {
		return holdflag;
	}

	public void setHoldflag(String holdflag) {
		this.holdflag = holdflag;
	}

	public String getHoldreason() {
		return holdreason;
	}

	public void setHoldreason(String holdreason) {
		this.holdreason = holdreason;
	}

	public String getHoldcallid() {
		return holdcallid;
	}

	public void setHoldcallid(String holdcallid) {
		this.holdcallid = holdcallid;
	}

	public String getHoldownership() {
		return holdownership;
	}

	public void setHoldownership(String holdownership) {
		this.holdownership = holdownership;
	}

	public String getHolddepartmentname() {
		return holddepartmentname;
	}

	public void setHolddepartmentname(String holddepartmentname) {
		this.holddepartmentname = holddepartmentname;
	}

	public String getNamematchtatus() {
		return namematchtatus;
	}

	public void setNamematchtatus(String namematchtatus) {
		this.namematchtatus = namematchtatus;
	}

	public String getCurrentstatus() {
		return currentstatus;
	}

	public void setCurrentstatus(String currentstatus) {
		this.currentstatus = currentstatus;
	}

	public String getNamemismatchreason() {
		return namemismatchreason;
	}

	public void setNamemismatchreason(String namemismatchreason) {
		this.namemismatchreason = namemismatchreason;
	}

	public String getTofdonedate() {
		return tofdonedate;
	}

	public void setTofdonedate(String tofdonedate) {
		this.tofdonedate = tofdonedate;
	}

	public String getTofdoneuser() {
		return tofdoneuser;
	}

	public void setTofdoneuser(String tofdoneuser) {
		this.tofdoneuser = tofdoneuser;
	}

	public String getGlcode() {
		return glcode;
	}

	public void setGlcode(String glcode) {
		this.glcode = glcode;
	}

	public String getUserselectedglcode() {
		return userselectedglcode;
	}

	public void setUserselectedglcode(String userselectedglcode) {
		this.userselectedglcode = userselectedglcode;
	}

	public String getManagerqueuestatus() {
		return managerqueuestatus;
	}

	public void setManagerqueuestatus(String managerqueuestatus) {
		this.managerqueuestatus = managerqueuestatus;
	}

	public String getDiscrepancy() {
		return discrepancy;
	}

	public void setDiscrepancy(String discrepancy) {
		this.discrepancy = discrepancy;
	}

	public String getTransactionno() {
		return transactionno;
	}

	public void setTransactionno(String transactionno) {
		this.transactionno = transactionno;
	}

	public String getPrnno() {
		return prnno;
	}

	public void setPrnno(String prnno) {
		this.prnno = prnno;
	}

	public String getNamecheckuser() {
		return namecheckuser;
	}

	public void setNamecheckuser(String namecheckuser) {
		this.namecheckuser = namecheckuser;
	}

	public String getApprovercheckuser() {
		return approvercheckuser;
	}

	public void setApprovercheckuser(String approvercheckuser) {
		this.approvercheckuser = approvercheckuser;
	}

	public String getDiscuser() {
		return discuser;
	}

	public void setDiscuser(String discuser) {
		this.discuser = discuser;
	}

	public String getAssigneeuser() {
		return assigneeuser;
	}

	public void setAssigneeuser(String assigneeuser) {
		this.assigneeuser = assigneeuser;
	}

	public String getMwpauser() {
		return mwpauser;
	}

	public void setMwpauser(String mwpauser) {
		this.mwpauser = mwpauser;
	}

	public String getManagerqueueuser() {
		return managerqueueuser;
	}

	public void setManagerqueueuser(String managerqueueuser) {
		this.managerqueueuser = managerqueueuser;
	}

	@Override
	public String toString() {
		return "ExportTOFMainOutput [callid=" + callid + ", calltype=" + calltype + ", subtype=" + subtype
				+ ", callsource=" + callsource + ", recvddate=" + recvddate + ", assignee=" + assignee + ", location1="
				+ location1 + ", policyno=" + policyno + ", policystatus=" + policystatus + ", applicationno="
				+ applicationno + ", amount=" + amount + ", sourcepolicyholdername=" + sourcepolicyholdername
				+ ", clientId=" + clientId + ", targetclientid=" + targetclientid + ", amountfortransfer1="
				+ amountfortransfer1 + ", targetapplicationno2=" + targetapplicationno2 + ", targetcontractno2="
				+ targetcontractno2 + ", amountfortransfer2=" + amountfortransfer2 + ", targetapplicationno3="
				+ targetapplicationno3 + ", targetcontractno3=" + targetcontractno3 + ", amountfortransfer3="
				+ amountfortransfer3 + ", targetpolicyholdername=" + targetpolicyholdername + ", approver=" + approver
				+ ", approver2=" + approver2 + ", approverDNPRenewal=" + approverDNPRenewal + ", createdby=" + createdby
				+ ", createddate=" + createddate + ", approver1selected=" + approver1selected + ", approver2selected="
				+ approver2selected + ", stateheadapprover=" + stateheadapprover + ", dnpapprover=" + dnpapprover
				+ ", approvalcheckstatus=" + approvalcheckstatus + ", approvalrequiredreason=" + approvalrequiredreason
				+ ", approvercheckeddate=" + approvercheckeddate + ", approvercheckeduser=" + approvercheckeduser
				+ ", holdflag=" + holdflag + ", holdreason=" + holdreason + ", holdcallid=" + holdcallid
				+ ", holdownership=" + holdownership + ", holddepartmentname=" + holddepartmentname
				+ ", namematchtatus=" + namematchtatus + ", currentstatus=" + currentstatus + ", namemismatchreason="
				+ namemismatchreason + ", tofdonedate=" + tofdonedate + ", tofdoneuser=" + tofdoneuser + ", glcode="
				+ glcode + ", userselectedglcode=" + userselectedglcode + ", managerqueuestatus=" + managerqueuestatus
				+ ", discrepancy=" + discrepancy + ", transactionno=" + transactionno + ", prnno=" + prnno
				+ ", namecheckuser=" + namecheckuser + ", approvercheckuser=" + approvercheckuser + ", discuser="
				+ discuser + ", assigneeuser=" + assigneeuser + ", mwpauser=" + mwpauser + ", managerqueueuser="
				+ managerqueueuser + "]";
	}
	
	
	
	

	

}
