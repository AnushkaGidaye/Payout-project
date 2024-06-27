package com.prodata.Payoutprocess.model;

public class BaseFileStatus {

	String total_T180, done_T180, pending_T180, type, total_T04, done_T04, pending_T04, total_T01, done_T01,
			pending_T01, totalCount_T180, totalPartialOk_T180, totalNeedToBeCheck_T180, totalCount_T04,
			totalPartialOk_T04, totalNeedToBeCheck_T04, totalCount_T01, totalPartialOk_T01, totalNeedToBeCheck_T01;
	String userName, partialOkDone, needToBeCheckDone, total;
	String okToProcess, partialOk, needToBeCheck, oneRsNotFound, discrepancyCases, okToProcessOneRs, checkingDone,
			noMandate, consoCount, partialOkPending, needToBeCheckPending,dataEntry,dataEntryPending,finalRemark,maturitydate,remarkStatus,detachmentPending,detachmentDone;

	public BaseFileStatus() {

	}

	public String getRemarkStatus() {
		return remarkStatus;
	}

	public void setRemarkStatus(String remarkStatus) {
		this.remarkStatus = remarkStatus;
	}

	public String getFinalRemark() {
		return finalRemark;
	}

	public void setFinalRemark(String finalRemark) {
		this.finalRemark = finalRemark;
	}

	public String getMaturitydate() {
		return maturitydate;
	}

	public void setMaturitydate(String maturitydate) {
		this.maturitydate = maturitydate;
	}
	
	public String getDetachmentPending() {
		return detachmentPending;
	}

	public void setDetachmentPending(String detachmentPending) {
		this.detachmentPending = detachmentPending;
	}

	public String getDetachmentDone() {
		return detachmentDone;
	}

	public void setDetachmentDone(String detachmentDone) {
		this.detachmentDone = detachmentDone;
	}

	public BaseFileStatus(String total_T180, String done_T180, String pending_T180, String type, String total_T04,
			String done_T04, String pending_T04, String total_T01, String done_T01, String pending_T01,
			String totalCount_T180, String totalPartialOk_T180, String totalNeedToBeCheck_T180, String totalCount_T04,
			String totalPartialOk_T04, String totalNeedToBeCheck_T04, String totalCount_T01, String totalPartialOk_T01,
			String totalNeedToBeCheck_T01, String userName, String partialOkDone, String needToBeCheckDone,
			String total, String okToProcess, String partialOk, String needToBeCheck, String oneRsNotFound) {

		this.total_T180 = total_T180;
		this.done_T180 = done_T180;
		this.pending_T180 = pending_T180;
		this.type = type;
		this.total_T04 = total_T04;
		this.done_T04 = done_T04;
		this.pending_T04 = pending_T04;
		this.total_T01 = total_T01;
		this.done_T01 = done_T01;
		this.pending_T01 = pending_T01;
		this.totalCount_T180 = totalCount_T180;
		this.totalPartialOk_T180 = totalPartialOk_T180;
		this.totalNeedToBeCheck_T180 = totalNeedToBeCheck_T180;
		this.totalCount_T04 = totalCount_T04;
		this.totalPartialOk_T04 = totalPartialOk_T04;
		this.totalNeedToBeCheck_T04 = totalNeedToBeCheck_T04;
		this.totalCount_T01 = totalCount_T01;
		this.totalPartialOk_T01 = totalPartialOk_T01;
		this.totalNeedToBeCheck_T01 = totalNeedToBeCheck_T01;
		this.userName = userName;
		this.partialOkDone = partialOkDone;
		this.needToBeCheckDone = needToBeCheckDone;
		this.total = total;
		this.okToProcess = okToProcess;
		this.partialOk = partialOk;
		this.needToBeCheck = needToBeCheck;
		this.oneRsNotFound = oneRsNotFound;
	}

	public String getDataEntry() {
		return dataEntry;
	}

	public void setDataEntry(String dataEntry) {
		this.dataEntry = dataEntry;
	}

	public String getConsoCount() {
		return consoCount;
	}

	public void setConsoCount(String consoCount) {
		this.consoCount = consoCount;
	}

	public String getPartialOkPending() {
		return partialOkPending;
	}

	public void setPartialOkPending(String partialOkPending) {
		this.partialOkPending = partialOkPending;
	}

	public String getNeedToBeCheckPending() {
		return needToBeCheckPending;
	}

	public void setNeedToBeCheckPending(String needToBeCheckPending) {
		this.needToBeCheckPending = needToBeCheckPending;
	}

	public String getOkToProcessOneRs() {
		return okToProcessOneRs;
	}

	public void setOkToProcessOneRs(String okToProcessOneRs) {
		this.okToProcessOneRs = okToProcessOneRs;
	}

	public String getCheckingDone() {
		return checkingDone;
	}

	public void setCheckingDone(String checkingDone) {
		this.checkingDone = checkingDone;
	}

	public String getNoMandate() {
		return noMandate;
	}

	public void setNoMandate(String noMandate) {
		this.noMandate = noMandate;
	}

	public String getDiscrepancyCases() {
		return discrepancyCases;
	}

	public void setDiscrepancyCases(String discrepancyCases) {
		this.discrepancyCases = discrepancyCases;
	}

	public String getOkToProcess() {
		return okToProcess;
	}

	public void setOkToProcess(String okToProcess) {
		this.okToProcess = okToProcess;
	}

	public String getPartialOk() {
		return partialOk;
	}

	public void setPartialOk(String partialOk) {
		this.partialOk = partialOk;
	}

	public String getNeedToBeCheck() {
		return needToBeCheck;
	}

	public void setNeedToBeCheck(String needToBeCheck) {
		this.needToBeCheck = needToBeCheck;
	}

	public String getOneRsNotFound() {
		return oneRsNotFound;
	}

	public void setOneRsNotFound(String oneRsNotFound) {
		this.oneRsNotFound = oneRsNotFound;
	}

	public String getTotal_T180() {
		return total_T180;
	}

	public void setTotal_T180(String total_T180) {
		this.total_T180 = total_T180;
	}

	public String getDone_T180() {
		return done_T180;
	}

	public void setDone_T180(String done_T180) {
		this.done_T180 = done_T180;
	}

	public String getPending_T180() {
		return pending_T180;
	}

	public void setPending_T180(String pending_T180) {
		this.pending_T180 = pending_T180;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTotal_T04() {
		return total_T04;
	}

	public void setTotal_T04(String total_T04) {
		this.total_T04 = total_T04;
	}

	public String getDone_T04() {
		return done_T04;
	}

	public void setDone_T04(String done_T04) {
		this.done_T04 = done_T04;
	}

	public String getPending_T04() {
		return pending_T04;
	}

	public void setPending_T04(String pending_T04) {
		this.pending_T04 = pending_T04;
	}

	public String getTotal_T01() {
		return total_T01;
	}

	public void setTotal_T01(String total_T01) {
		this.total_T01 = total_T01;
	}

	public String getDone_T01() {
		return done_T01;
	}

	public void setDone_T01(String done_T01) {
		this.done_T01 = done_T01;
	}

	public String getPending_T01() {
		return pending_T01;
	}

	public void setPending_T01(String pending_T01) {
		this.pending_T01 = pending_T01;
	}

	public String getTotalCount_T180() {
		return totalCount_T180;
	}

	public void setTotalCount_T180(String totalCount_T180) {
		this.totalCount_T180 = totalCount_T180;
	}

	public String getTotalPartialOk_T180() {
		return totalPartialOk_T180;
	}

	public void setTotalPartialOk_T180(String totalPartialOk_T180) {
		this.totalPartialOk_T180 = totalPartialOk_T180;
	}

	public String getTotalNeedToBeCheck_T180() {
		return totalNeedToBeCheck_T180;
	}

	public void setTotalNeedToBeCheck_T180(String totalNeedToBeCheck_T180) {
		this.totalNeedToBeCheck_T180 = totalNeedToBeCheck_T180;
	}

	public String getTotalCount_T04() {
		return totalCount_T04;
	}

	public void setTotalCount_T04(String totalCount_T04) {
		this.totalCount_T04 = totalCount_T04;
	}

	public String getTotalPartialOk_T04() {
		return totalPartialOk_T04;
	}

	public void setTotalPartialOk_T04(String totalPartialOk_T04) {
		this.totalPartialOk_T04 = totalPartialOk_T04;
	}

	public String getTotalNeedToBeCheck_T04() {
		return totalNeedToBeCheck_T04;
	}

	public void setTotalNeedToBeCheck_T04(String totalNeedToBeCheck_T04) {
		this.totalNeedToBeCheck_T04 = totalNeedToBeCheck_T04;
	}

	public String getTotalCount_T01() {
		return totalCount_T01;
	}

	public void setTotalCount_T01(String totalCount_T01) {
		this.totalCount_T01 = totalCount_T01;
	}

	public String getTotalPartialOk_T01() {
		return totalPartialOk_T01;
	}

	public void setTotalPartialOk_T01(String totalPartialOk_T01) {
		this.totalPartialOk_T01 = totalPartialOk_T01;
	}

	public String getTotalNeedToBeCheck_T01() {
		return totalNeedToBeCheck_T01;
	}

	public void setTotalNeedToBeCheck_T01(String totalNeedToBeCheck_T01) {
		this.totalNeedToBeCheck_T01 = totalNeedToBeCheck_T01;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPartialOkDone() {
		return partialOkDone;
	}

	public void setPartialOkDone(String partialOkDone) {
		this.partialOkDone = partialOkDone;
	}

	public String getNeedToBeCheckDone() {
		return needToBeCheckDone;
	}

	public void setNeedToBeCheckDone(String needToBeCheckDone) {
		this.needToBeCheckDone = needToBeCheckDone;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getDataEntryPending() {
		return dataEntryPending;
	}

	public void setDataEntryPending(String dataEntryPending) {
		this.dataEntryPending = dataEntryPending;
	}

	@Override
	public String toString() {
		return "BaseFileStatus [total_T180=" + total_T180 + ", done_T180=" + done_T180 + ", pending_T180="
				+ pending_T180 + ", type=" + type + ", total_T04=" + total_T04 + ", done_T04=" + done_T04
				+ ", pending_T04=" + pending_T04 + ", total_T01=" + total_T01 + ", done_T01=" + done_T01
				+ ", pending_T01=" + pending_T01 + ", totalCount_T180=" + totalCount_T180 + ", totalPartialOk_T180="
				+ totalPartialOk_T180 + ", totalNeedToBeCheck_T180=" + totalNeedToBeCheck_T180 + ", totalCount_T04="
				+ totalCount_T04 + ", totalPartialOk_T04=" + totalPartialOk_T04 + ", totalNeedToBeCheck_T04="
				+ totalNeedToBeCheck_T04 + ", totalCount_T01=" + totalCount_T01 + ", totalPartialOk_T01="
				+ totalPartialOk_T01 + ", totalNeedToBeCheck_T01=" + totalNeedToBeCheck_T01 + ", userName=" + userName
				+ ", partialOkDone=" + partialOkDone + ", needToBeCheckDone=" + needToBeCheckDone + ", total=" + total
				+ ", okToProcess=" + okToProcess + ", partialOk=" + partialOk + ", needToBeCheck=" + needToBeCheck
				+ ", oneRsNotFound=" + oneRsNotFound + ", discrepancyCases=" + discrepancyCases + ", okToProcessOneRs="
				+ okToProcessOneRs + ", checkingDone=" + checkingDone + ", noMandate=" + noMandate + ", consoCount="
				+ consoCount + ", partialOkPending=" + partialOkPending + ", needToBeCheckPending="
				+ needToBeCheckPending + ", dataEntry=" + dataEntry + ", dataEntryPending=" + dataEntryPending
				+ ", finalRemark=" + finalRemark + ", maturitydate=" + maturitydate + ", remarkStatus=" + remarkStatus
				+ ", detachmentPending=" + detachmentPending + ", detachmentDone=" + detachmentDone + "]";
	}

}
