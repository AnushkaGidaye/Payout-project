package com.prodata.Payoutprocess.model;

public class PbModel {
	
	
	String receivedDate, mailRecdDateTime, callId, callLogDate, callLogRecvtime, dateAssign, timeAssign, subtype, 
	callSource, callSourceRef, policyNo, applicationNo, prn, mode, prnAuthDate, disbursalDate, finalRemarks, paymentMode, 
	disbursalStatus, tillDate, ageing1, recCallLogDateCallLogDateAgeing, ageing2, disbursalDateAgeingCallLogDate,
	oldFinalRemarks, remark, holdReason, holdStatus, todayHoldStatus,recvdDate,productCode,ulipNonUlipStatus;
	int count;

	
	
	
	
	

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getUlipNonUlipStatus() {
		return ulipNonUlipStatus;
	}

	public void setUlipNonUlipStatus(String ulipNonUlipStatus) {
		this.ulipNonUlipStatus = ulipNonUlipStatus;
	}

	public String getRecvdDate() {
		return recvdDate;
	}

	public void setRecvdDate(String recvdDate) {
		this.recvdDate = recvdDate;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public String getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getMailRecdDateTime() {
		return mailRecdDateTime;
	}

	public void setMailRecdDateTime(String mailRecdDateTime) {
		this.mailRecdDateTime = mailRecdDateTime;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getCallLogDate() {
		return callLogDate;
	}

	public void setCallLogDate(String callLogDate) {
		this.callLogDate = callLogDate;
	}

	public String getCallLogRecvtime() {
		return callLogRecvtime;
	}

	public void setCallLogRecvtime(String callLogRecvtime) {
		this.callLogRecvtime = callLogRecvtime;
	}

	public String getDateAssign() {
		return dateAssign;
	}

	public void setDateAssign(String dateAssign) {
		this.dateAssign = dateAssign;
	}

	public String getTimeAssign() {
		return timeAssign;
	}

	public void setTimeAssign(String timeAssign) {
		this.timeAssign = timeAssign;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getCallSource() {
		return callSource;
	}

	public void setCallSource(String callSource) {
		this.callSource = callSource;
	}

	public String getCallSourceRef() {
		return callSourceRef;
	}

	public void setCallSourceRef(String callSourceRef) {
		this.callSourceRef = callSourceRef;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getPrnAuthDate() {
		return prnAuthDate;
	}

	public void setPrnAuthDate(String prnAuthDate) {
		this.prnAuthDate = prnAuthDate;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getDisbursalStatus() {
		return disbursalStatus;
	}

	public void setDisbursalStatus(String disbursalStatus) {
		this.disbursalStatus = disbursalStatus;
	}

	public String getTillDate() {
		return tillDate;
	}

	public void setTillDate(String tillDate) {
		this.tillDate = tillDate;
	}

	public String getAgeing1() {
		return ageing1;
	}

	public void setAgeing1(String ageing1) {
		this.ageing1 = ageing1;
	}

	public String getRecCallLogDateCallLogDateAgeing() {
		return recCallLogDateCallLogDateAgeing;
	}

	public void setRecCallLogDateCallLogDateAgeing(String recCallLogDateCallLogDateAgeing) {
		this.recCallLogDateCallLogDateAgeing = recCallLogDateCallLogDateAgeing;
	}

	public String getAgeing2() {
		return ageing2;
	}

	public void setAgeing2(String ageing2) {
		this.ageing2 = ageing2;
	}

	public String getDisbursalDateAgeingCallLogDate() {
		return disbursalDateAgeingCallLogDate;
	}

	public void setDisbursalDateAgeingCallLogDate(String disbursalDateAgeingCallLogDate) {
		this.disbursalDateAgeingCallLogDate = disbursalDateAgeingCallLogDate;
	}

	public String getOldFinalRemarks() {
		return oldFinalRemarks;
	}

	public void setOldFinalRemarks(String oldFinalRemarks) {
		this.oldFinalRemarks = oldFinalRemarks;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getHoldStatus() {
		return holdStatus;
	}

	public void setHoldStatus(String holdStatus) {
		this.holdStatus = holdStatus;
	}

	public String getTodayHoldStatus() {
		return todayHoldStatus;
	}

	public void setTodayHoldStatus(String todayHoldStatus) {
		this.todayHoldStatus = todayHoldStatus;
	}



	



	@Override
	public String toString() {
		return "PbModel [receivedDate=" + receivedDate + ", mailRecdDateTime=" + mailRecdDateTime + ", callId=" + callId
				+ ", callLogDate=" + callLogDate + ", callLogRecvtime=" + callLogRecvtime + ", dateAssign=" + dateAssign
				+ ", timeAssign=" + timeAssign + ", subtype=" + subtype + ", callSource=" + callSource
				+ ", callSourceRef=" + callSourceRef + ", policyNo=" + policyNo + ", applicationNo=" + applicationNo
				+ ", prn=" + prn + ", mode=" + mode + ", prnAuthDate=" + prnAuthDate + ", disbursalDate="
				+ disbursalDate + ", finalRemarks=" + finalRemarks + ", paymentMode=" + paymentMode
				+ ", disbursalStatus=" + disbursalStatus + ", tillDate=" + tillDate + ", ageing1=" + ageing1
				+ ", recCallLogDateCallLogDateAgeing=" + recCallLogDateCallLogDateAgeing + ", ageing2=" + ageing2
				+ ", disbursalDateAgeingCallLogDate=" + disbursalDateAgeingCallLogDate + ", oldFinalRemarks="
				+ oldFinalRemarks + ", remark=" + remark + ", holdReason=" + holdReason + ", holdStatus=" + holdStatus
				+ ", todayHoldStatus=" + todayHoldStatus + ", recvdDate=" + recvdDate + ", productCode=" + productCode
				+ ", ulipNonUlipStatus=" + ulipNonUlipStatus + ", count=" + count + "]";
	}

	public PbModel(String receivedDate, String mailRecdDateTime, String callId, String callLogDate,
			String callLogRecvtime, String dateAssign, String timeAssign, String subtype, String callSource,
			String callSourceRef, String policyNo, String applicationNo, String prn, String mode, String prnAuthDate,
			String disbursalDate, String finalRemarks, String paymentMode, String disbursalStatus, String tillDate,
			String ageing1, String recCallLogDateCallLogDateAgeing, String ageing2,
			String disbursalDateAgeingCallLogDate, String oldFinalRemarks, String remark, String holdReason,
			String holdStatus, String todayHoldStatus, int count) {
		super();
		this.receivedDate = receivedDate;
		this.mailRecdDateTime = mailRecdDateTime;
		this.callId = callId;
		this.callLogDate = callLogDate;
		this.callLogRecvtime = callLogRecvtime;
		this.dateAssign = dateAssign;
		this.timeAssign = timeAssign;
		this.subtype = subtype;
		this.callSource = callSource;
		this.callSourceRef = callSourceRef;
		this.policyNo = policyNo;
		this.applicationNo = applicationNo;
		this.prn = prn;
		this.mode = mode;
		this.prnAuthDate = prnAuthDate;
		this.disbursalDate = disbursalDate;
		this.finalRemarks = finalRemarks;
		this.paymentMode = paymentMode;
		this.disbursalStatus = disbursalStatus;
		this.tillDate = tillDate;
		this.ageing1 = ageing1;
		this.recCallLogDateCallLogDateAgeing = recCallLogDateCallLogDateAgeing;
		this.ageing2 = ageing2;
		this.disbursalDateAgeingCallLogDate = disbursalDateAgeingCallLogDate;
		this.oldFinalRemarks = oldFinalRemarks;
		this.remark = remark;
		this.holdReason = holdReason;
		this.holdStatus = holdStatus;
		this.todayHoldStatus = todayHoldStatus;
		this.count = count;
	}

	public PbModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PbModel(String receivedDate, String mailRecdDateTime, String callId, String callLogDate,
			String callLogRecvtime, String dateAssign, String timeAssign, String subtype, String callSource,
			String callSourceRef, String policyNo, String applicationNo, String prn, String mode, String prnAuthDate,
			String disbursalDate, String finalRemarks, String paymentMode, String disbursalStatus, String tillDate,
			String ageing1, String recCallLogDateCallLogDateAgeing, String ageing2,
			String disbursalDateAgeingCallLogDate, String oldFinalRemarks, String remark, String holdReason,
			String holdStatus,String productCode, String ulipNonUlipStatus) { 
		//PB MIS COnstructor
		super();
		this.receivedDate = receivedDate;
		this.mailRecdDateTime = mailRecdDateTime;
		this.callId = callId;
		this.callLogDate = callLogDate;
		this.callLogRecvtime = callLogRecvtime;
		this.dateAssign = dateAssign;
		this.timeAssign = timeAssign;
		this.subtype = subtype;
		this.callSource = callSource;
		this.callSourceRef = callSourceRef;
		this.policyNo = policyNo;
		this.applicationNo = applicationNo;
		this.prn = prn;
		this.mode = mode;
		this.prnAuthDate = prnAuthDate;
		this.disbursalDate = disbursalDate;
		this.finalRemarks = finalRemarks;
		this.paymentMode = paymentMode;
		this.disbursalStatus = disbursalStatus;
		this.tillDate = tillDate;
		this.ageing1 = ageing1;
		this.recCallLogDateCallLogDateAgeing = recCallLogDateCallLogDateAgeing;
		this.ageing2 = ageing2;
		this.disbursalDateAgeingCallLogDate = disbursalDateAgeingCallLogDate;
		this.oldFinalRemarks = oldFinalRemarks;
		this.remark = remark;
		this.holdReason = holdReason;
		this.holdStatus = holdStatus;
		this.productCode = productCode;
		this.ulipNonUlipStatus = ulipNonUlipStatus;
		
	}



	public PbModel(String receivedDate, String mailRecdDateTime, String callId, String callLogDate,
			String callLogRecvtime, String dateAssign, String timeAssign, String subtype, String callSource,
			String callSourceRef, String policyNo, String applicationNo, String prn, String mode, String prnAuthDate,
			String disbursalDate, String finalRemarks, String paymentMode, String disbursalStatus, String tillDate,
			String ageing1, String recCallLogDateCallLogDateAgeing, String ageing2,
			String disbursalDateAgeingCallLogDate, String oldFinalRemarks, String remark, String holdReason,
			String holdStatus, String todayHoldStatus, String recvdDate, String productCode, String ulipNonUlipStatus,
			int count) {  //all mis constrctor 
		super(); 
		this.receivedDate = receivedDate;
		this.mailRecdDateTime = mailRecdDateTime;
		this.callId = callId;
		this.callLogDate = callLogDate;
		this.callLogRecvtime = callLogRecvtime;
		this.dateAssign = dateAssign;
		this.timeAssign = timeAssign;
		this.subtype = subtype;
		this.callSource = callSource;
		this.callSourceRef = callSourceRef;
		this.policyNo = policyNo;
		this.applicationNo = applicationNo;
		this.prn = prn;
		this.mode = mode;
		this.prnAuthDate = prnAuthDate;
		this.disbursalDate = disbursalDate;
		this.finalRemarks = finalRemarks;
		this.paymentMode = paymentMode;
		this.disbursalStatus = disbursalStatus;
		this.tillDate = tillDate;
		this.ageing1 = ageing1;
		this.recCallLogDateCallLogDateAgeing = recCallLogDateCallLogDateAgeing;
		this.ageing2 = ageing2;
		this.disbursalDateAgeingCallLogDate = disbursalDateAgeingCallLogDate;
		this.oldFinalRemarks = oldFinalRemarks;
		this.remark = remark;
		this.holdReason = holdReason;
		this.holdStatus = holdStatus;
		this.todayHoldStatus = todayHoldStatus;
		this.recvdDate = recvdDate;
		this.productCode = productCode;
		this.ulipNonUlipStatus = ulipNonUlipStatus;
		this.count = count;
	}
	
	
	
	

}
