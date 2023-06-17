package com.prodata.Payoutprocess.model;

import java.util.ArrayList;
import java.util.List;

public class Tof_model {

	String policyno, callid, calltype, subtype, recevieddate, assignee, clientid, location, calldecision, holdflag,
			holdreason, holdcallid, holdownership, holddeptname, sourceapplicationno, sourceamoutfortof,
			sourcepolicyholdername, targetpolicyholdername, ageing, dnpApprover, sourceClientId, targetClientId,
			namecheck, createdBy, CreatedDate, approvalcheck, approval1, approvaltwo, stateheadapproval, dnpapproval1,
			nameMismatchReason, approvalreqreason, tdpolicyno, policyStatus, targetclientid,holddesc,approverti1,approverti2,
			currentstatus,discrepancymark,filename,totalcount,matchcount,unmatchcount,sourceamount,glcode,userselectedglcode,
			transactionno,lppsamt,prnno,discrepancydrop,sourceofbusiness,assigneetag,targetglcode ;

	List<TargetDetailsModel> targetlist = new ArrayList<TargetDetailsModel>();
	List<SourceTargetDetails> sourcelist = new ArrayList<SourceTargetDetails>();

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

	public String getRecevieddate() {
		return recevieddate;
	}

	public void setRecevieddate(String recevieddate) {
		this.recevieddate = recevieddate;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getClientid() {
		return clientid;
	}

	public void setClientid(String clientid) {
		this.clientid = clientid;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCalldecision() {
		return calldecision;
	}

	public void setCalldecision(String calldecision) {
		this.calldecision = calldecision;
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

	public String getHolddeptname() {
		return holddeptname;
	}

	public void setHolddeptname(String holddeptname) {
		this.holddeptname = holddeptname;
	}

	public String getSourceapplicationno() {
		return sourceapplicationno;
	}

	public void setSourceapplicationno(String sourceapplicationno) {
		this.sourceapplicationno = sourceapplicationno;
	}

	public String getSourceamoutfortof() {
		return sourceamoutfortof;
	}

	public void setSourceamoutfortof(String sourceamoutfortof) {
		this.sourceamoutfortof = sourceamoutfortof;
	}

	public String getSourcepolicyholdername() {
		return sourcepolicyholdername;
	}

	public void setSourcepolicyholdername(String sourcepolicyholdername) {
		this.sourcepolicyholdername = sourcepolicyholdername;
	}

	public String getTargetpolicyholdername() {
		return targetpolicyholdername;
	}

	public void setTargetpolicyholdername(String targetpolicyholdername) {
		this.targetpolicyholdername = targetpolicyholdername;
	}

	public String getAgeing() {
		return ageing;
	}

	public void setAgeing(String ageing) {
		this.ageing = ageing;
	}

	public String getDnpApprover() {
		return dnpApprover;
	}

	public void setDnpApprover(String dnpApprover) {
		this.dnpApprover = dnpApprover;
	}

	public String getSourceClientId() {
		return sourceClientId;
	}

	public void setSourceClientId(String sourceClientId) {
		this.sourceClientId = sourceClientId;
	}

	public String getTargetClientId() {
		return targetClientId;
	}

	public void setTargetClientId(String targetClientId) {
		this.targetClientId = targetClientId;
	}

	public String getNamecheck() {
		return namecheck;
	}

	public void setNamecheck(String namecheck) {
		this.namecheck = namecheck;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return CreatedDate;
	}

	public void setCreatedDate(String createdDate) {
		CreatedDate = createdDate;
	}

	public String getApprovalcheck() {
		return approvalcheck;
	}

	public void setApprovalcheck(String approvalcheck) {
		this.approvalcheck = approvalcheck;
	}

	public String getApproval1() {
		return approval1;
	}

	public void setApproval1(String approval1) {
		this.approval1 = approval1;
	}

	public String getApprovaltwo() {
		return approvaltwo;
	}

	public void setApprovaltwo(String approvaltwo) {
		this.approvaltwo = approvaltwo;
	}

	public String getStateheadapproval() {
		return stateheadapproval;
	}

	public void setStateheadapproval(String stateheadapproval) {
		this.stateheadapproval = stateheadapproval;
	}

	public String getDnpapproval1() {
		return dnpapproval1;
	}

	public void setDnpapproval1(String dnpapproval1) {
		this.dnpapproval1 = dnpapproval1;
	}

	public String getNameMismatchReason() {
		return nameMismatchReason;
	}

	public void setNameMismatchReason(String nameMismatchReason) {
		this.nameMismatchReason = nameMismatchReason;
	}

	public String getApprovalreqreason() {
		return approvalreqreason;
	}

	public void setApprovalreqreason(String approvalreqreason) {
		this.approvalreqreason = approvalreqreason;
	}

	public List<TargetDetailsModel> getTargetlist() {
		return targetlist;
	}

	public void setTargetlist(List<TargetDetailsModel> targetlist) {
		this.targetlist = targetlist;
	}

	public List<SourceTargetDetails> getSourcelist() {
		return sourcelist;
	}

	public void setSourcelist(List<SourceTargetDetails> sourcelist) {
		this.sourcelist = sourcelist;
	}

	public String getTdpolicyno() {
		return tdpolicyno;
	}

	public void setTdpolicyno(String tdpolicyno) {
		this.tdpolicyno = tdpolicyno;
	}

	public String getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(String policyStatus) {
		this.policyStatus = policyStatus;
	}
	
	

	public String getTargetclientid() {
		return targetclientid;
	}

	public void setTargetclientid(String targetclientid) {
		this.targetclientid = targetclientid;
	}
	
	

	public String getHolddesc() {
		return holddesc;
	}

	public void setHolddesc(String holddesc) {
		this.holddesc = holddesc;
	}
	

	public String getApproverti1() {
		return approverti1;
	}

	public void setApproverti1(String approverti1) {
		this.approverti1 = approverti1;
	}

	public String getApproverti2() {
		return approverti2;
	}

	public void setApproverti2(String approverti2) {
		this.approverti2 = approverti2;
	}

	
	public String getCurrentstatus() {
		return currentstatus;
	}

	public void setCurrentstatus(String currentstatus) {
		this.currentstatus = currentstatus;
	}
	
	

	public String getDiscrepancymark() {
		return discrepancymark;
	}

	public void setDiscrepancymark(String discrepancymark) {
		this.discrepancymark = discrepancymark;
	}
	
	

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getTotalcount() {
		return totalcount;
	}

	public void setTotalcount(String totalcount) {
		this.totalcount = totalcount;
	}

	public String getMatchcount() {
		return matchcount;
	}

	public void setMatchcount(String matchcount) {
		this.matchcount = matchcount;
	}

	public String getUnmatchcount() {
		return unmatchcount;
	}

	public void setUnmatchcount(String unmatchcount) {
		this.unmatchcount = unmatchcount;
	}
	
	

	public String getSourceamount() {
		return sourceamount;
	}

	public void setSourceamount(String sourceamount) {
		this.sourceamount = sourceamount;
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

	public String getTransactionno() {
		return transactionno;
	}

	public void setTransactionno(String transactionno) {
		this.transactionno = transactionno;
	}

	
	public String getLppsamt() {
		return lppsamt;
	}

	public void setLppsamt(String lppsamt) {
		this.lppsamt = lppsamt;
	}
	
	

	public String getPrnno() {
		return prnno;
	}

	public void setPrnno(String prnno) {
		this.prnno = prnno;
	}
	
	

	public String getDiscrepancydrop() {
		return discrepancydrop;
	}

	public void setDiscrepancydrop(String discrepancydrop) {
		this.discrepancydrop = discrepancydrop;
	}
	
	

	public String getSourceofbusiness() {
		return sourceofbusiness;
	}

	public void setSourceofbusiness(String sourceofbusiness) {
		this.sourceofbusiness = sourceofbusiness;
	}

	public String getAssigneetag() {
		return assigneetag;
	}

	public void setAssigneetag(String assigneetag) {
		this.assigneetag = assigneetag;
	}
	
	

	public String getTargetglcode() {
		return targetglcode;
	}

	public void setTargetglcode(String targetglcode) {
		this.targetglcode = targetglcode;
	}

	@Override
	public String toString() {
		return "Tof_model [policyno=" + policyno + ", callid=" + callid + ", calltype=" + calltype + ", subtype="
				+ subtype + ", recevieddate=" + recevieddate + ", assignee=" + assignee + ", clientid=" + clientid
				+ ", location=" + location + ", calldecision=" + calldecision + ", holdflag=" + holdflag
				+ ", holdreason=" + holdreason + ", holdcallid=" + holdcallid + ", holdownership=" + holdownership
				+ ", holddeptname=" + holddeptname + ", sourceapplicationno=" + sourceapplicationno
				+ ", sourceamoutfortof=" + sourceamoutfortof + ", sourcepolicyholdername=" + sourcepolicyholdername
				+ ", targetpolicyholdername=" + targetpolicyholdername + ", ageing=" + ageing + ", dnpApprover="
				+ dnpApprover + ", sourceClientId=" + sourceClientId + ", targetClientId=" + targetClientId
				+ ", namecheck=" + namecheck + ", createdBy=" + createdBy + ", CreatedDate=" + CreatedDate
				+ ", approvalcheck=" + approvalcheck + ", approval1=" + approval1 + ", approvaltwo=" + approvaltwo
				+ ", stateheadapproval=" + stateheadapproval + ", dnpapproval1=" + dnpapproval1
				+ ", nameMismatchReason=" + nameMismatchReason + ", approvalreqreason=" + approvalreqreason
				+ ", tdpolicyno=" + tdpolicyno + ", policyStatus=" + policyStatus + ", targetclientid=" + targetclientid
				+ ", holddesc=" + holddesc + ", approverti1=" + approverti1 + ", approverti2=" + approverti2
				+ ", currentstatus=" + currentstatus + ", discrepancymark=" + discrepancymark + ", filename=" + filename
				+ ", totalcount=" + totalcount + ", matchcount=" + matchcount + ", unmatchcount=" + unmatchcount
				+ ", sourceamount=" + sourceamount + ", glcode=" + glcode + ", userselectedglcode=" + userselectedglcode
				+ ", transactionno=" + transactionno + ", lppsamt=" + lppsamt + ", prnno=" + prnno
				+ ", discrepancydrop=" + discrepancydrop + ", sourceofbusiness=" + sourceofbusiness + ", assigneetag="
				+ assigneetag + ", targetglcode=" + targetglcode + ", targetlist=" + targetlist + ", sourcelist="
				+ sourcelist + "]";
	}

	
}
