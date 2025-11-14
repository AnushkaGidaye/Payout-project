package com.prodata.Payoutprocess.model;

public class TofModel {

	String callid, dateAssign, subType, callSource, policyNo, advisorName, targetNo, amt, remark, reason, 
	approval, tofForm, name, suspenseAmt, status, ac, prn, tds, callId, source, remark2, prodCode, receiptNo, custId;

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getDateAssign() {
		return dateAssign;
	}

	public void setDateAssign(String dateAssign) {
		this.dateAssign = dateAssign;
	}

	public String getSubType() {
		return subType;
	}

	public void setSubType(String subType) {
		this.subType = subType;
	}

	public String getCallSource() {
		return callSource;
	}

	public void setCallSource(String callSource) {
		this.callSource = callSource;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getAdvisorName() {
		return advisorName;
	}

	public void setAdvisorName(String advisorName) {
		this.advisorName = advisorName;
	}

	public String getTargetNo() {
		return targetNo;
	}

	public void setTargetNo(String targetNo) {
		this.targetNo = targetNo;
	}

	public String getAmt() {
		return amt;
	}

	public void setAmt(String amt) {
		this.amt = amt;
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

	public String getApproval() {
		return approval;
	}

	public void setApproval(String approval) {
		this.approval = approval;
	}

	public String getTofForm() {
		return tofForm;
	}

	public void setTofForm(String tofForm) {
		this.tofForm = tofForm;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSuspenseAmt() {
		return suspenseAmt;
	}

	public void setSuspenseAmt(String suspenseAmt) {
		this.suspenseAmt = suspenseAmt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAc() {
		return ac;
	}

	public void setAc(String ac) {
		this.ac = ac;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getTds() {
		return tds;
	}

	public void setTds(String tds) {
		this.tds = tds;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getRemark2() {
		return remark2;
	}

	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}

	public String getProdCode() {
		return prodCode;
	}

	public void setProdCode(String prodCode) {
		this.prodCode = prodCode;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public TofModel(String callid, String dateAssign, String subType, String callSource, String policyNo,
			String advisorName, String targetNo, String amt, String remark, String reason, String approval,
			String tofForm, String name, String suspenseAmt, String status, String ac, String prn, String tds,
			String callId2, String source, String remark2, String prodCode, String receiptNo, String custId) {
		super();
		this.callid = callid;
		this.dateAssign = dateAssign;
		this.subType = subType;
		this.callSource = callSource;
		this.policyNo = policyNo;
		this.advisorName = advisorName;
		this.targetNo = targetNo;
		this.amt = amt;
		this.remark = remark;
		this.reason = reason;
		this.approval = approval;
		this.tofForm = tofForm;
		this.name = name;
		this.suspenseAmt = suspenseAmt;
		this.status = status;
		this.ac = ac;
		this.prn = prn;
		this.tds = tds;
		callId = callId2;
		this.source = source;
		this.remark2 = remark2;
		this.prodCode = prodCode;
		this.receiptNo = receiptNo;
		this.custId = custId;
	}

	@Override
	public String toString() {
		return "TofModel [callid=" + callid + ", dateAssign=" + dateAssign + ", subType=" + subType + ", callSource="
				+ callSource + ", policyNo=" + policyNo + ", advisorName=" + advisorName + ", targetNo=" + targetNo
				+ ", amt=" + amt + ", remark=" + remark + ", reason=" + reason + ", approval=" + approval + ", tofForm="
				+ tofForm + ", name=" + name + ", suspenseAmt=" + suspenseAmt + ", status=" + status + ", ac=" + ac
				+ ", prn=" + prn + ", tds=" + tds + ", callId=" + callId + ", source=" + source + ", remark2=" + remark2
				+ ", prodCode=" + prodCode + ", receiptNo=" + receiptNo + ", custId=" + custId + "]";
	}

	public TofModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TofModel(String callid, String policyNo, String source,String custId,String subType,String callId, String status, String remark) {
		super();
		this.callid = callid;
		this.policyNo = policyNo;
		this.source = source;
		this.custId = custId;
		this.subType = subType;
		this.callId = callId;
		this.status = status;
		this.remark = remark;




	}

	
	
	
}
