package com.prodata.Payoutprocess.model;

public class MaindataMWPAModel {
	
	
	    String contractNo, assigneeId, assigneeName, clientNumber, policyStatus, suspenseAmount, 
	    custFullName, custIndicator, dateOfDeath, date, dataEntryStatus, mwpaName, mwpaClientId, prn, 
	    paymentStatus, paymentProcessName, mode, pdOwnership, ownership, standardRemark, finalRemark, hold,
	    holdReason, channelDescription9, remarks;

		public String getContractNo() {
			return contractNo;
		}

		public void setContractNo(String contractNo) {
			this.contractNo = contractNo;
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

		public String getSuspenseAmount() {
			return suspenseAmount;
		}

		public void setSuspenseAmount(String suspenseAmount) {
			this.suspenseAmount = suspenseAmount;
		}

		public String getCustFullName() {
			return custFullName;
		}

		public void setCustFullName(String custFullName) {
			this.custFullName = custFullName;
		}

		public String getCustIndicator() {
			return custIndicator;
		}

		public void setCustIndicator(String custIndicator) {
			this.custIndicator = custIndicator;
		}

		public String getDateOfDeath() {
			return dateOfDeath;
		}

		public void setDateOfDeath(String dateOfDeath) {
			this.dateOfDeath = dateOfDeath;
		}

		public String getDate() {
			return date;
		}

		public void setDate(String date) {
			this.date = date;
		}

		public String getDataEntryStatus() {
			return dataEntryStatus;
		}

		public void setDataEntryStatus(String dataEntryStatus) {
			this.dataEntryStatus = dataEntryStatus;
		}

		public String getMwpaName() {
			return mwpaName;
		}

		public void setMwpaName(String mwpaName) {
			this.mwpaName = mwpaName;
		}

		public String getMwpaClientId() {
			return mwpaClientId;
		}

		public void setMwpaClientId(String mwpaClientId) {
			this.mwpaClientId = mwpaClientId;
		}

		public String getPrn() {
			return prn;
		}

		public void setPrn(String prn) {
			this.prn = prn;
		}

		public String getPaymentStatus() {
			return paymentStatus;
		}

		public void setPaymentStatus(String paymentStatus) {
			this.paymentStatus = paymentStatus;
		}

		public String getPaymentProcessName() {
			return paymentProcessName;
		}

		public void setPaymentProcessName(String paymentProcessName) {
			this.paymentProcessName = paymentProcessName;
		}

		public String getMode() {
			return mode;
		}

		public void setMode(String mode) {
			this.mode = mode;
		}

		public String getPdOwnership() {
			return pdOwnership;
		}

		public void setPdOwnership(String pdOwnership) {
			this.pdOwnership = pdOwnership;
		}

		public String getOwnership() {
			return ownership;
		}

		public void setOwnership(String ownership) {
			this.ownership = ownership;
		}

		public String getStandardRemark() {
			return standardRemark;
		}

		public void setStandardRemark(String standardRemark) {
			this.standardRemark = standardRemark;
		}

		public String getFinalRemark() {
			return finalRemark;
		}

		public void setFinalRemark(String finalRemark) {
			this.finalRemark = finalRemark;
		}

		public String getHold() {
			return hold;
		}

		public void setHold(String hold) {
			this.hold = hold;
		}

		public String getHoldReason() {
			return holdReason;
		}

		public void setHoldReason(String holdReason) {
			this.holdReason = holdReason;
		}

		public String getChannelDescription9() {
			return channelDescription9;
		}

		public void setChannelDescription9(String channelDescription9) {
			this.channelDescription9 = channelDescription9;
		}

		public String getRemarks() {
			return remarks;
		}

		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}

		@Override
		public String toString() {
			return "MaindataMWPAModel [contractNo=" + contractNo + ", assigneeId=" + assigneeId + ", assigneeName="
					+ assigneeName + ", clientNumber=" + clientNumber + ", policyStatus=" + policyStatus
					+ ", suspenseAmount=" + suspenseAmount + ", custFullName=" + custFullName + ", custIndicator="
					+ custIndicator + ", dateOfDeath=" + dateOfDeath + ", date=" + date + ", dataEntryStatus="
					+ dataEntryStatus + ", mwpaName=" + mwpaName + ", mwpaClientId=" + mwpaClientId + ", prn=" + prn
					+ ", paymentStatus=" + paymentStatus + ", paymentProcessName=" + paymentProcessName + ", mode="
					+ mode + ", pdOwnership=" + pdOwnership + ", ownership=" + ownership + ", standardRemark="
					+ standardRemark + ", finalRemark=" + finalRemark + ", hold=" + hold + ", holdReason=" + holdReason
					+ ", channelDescription9=" + channelDescription9 + ", remarks=" + remarks + "]";
		}

		public MaindataMWPAModel(String contractNo, String assigneeId, String assigneeName, String clientNumber,
				String policyStatus, String suspenseAmount, String custFullName, String custIndicator,
				String dateOfDeath, String date, String dataEntryStatus, String mwpaName, String mwpaClientId,
				String prn, String paymentStatus, String paymentProcessName, String mode, String pdOwnership,
				String ownership, String standardRemark, String finalRemark, String hold, String holdReason,
				String channelDescription9, String remarks) {
			super();
			this.contractNo = contractNo;
			this.assigneeId = assigneeId;
			this.assigneeName = assigneeName;
			this.clientNumber = clientNumber;
			this.policyStatus = policyStatus;
			this.suspenseAmount = suspenseAmount;
			this.custFullName = custFullName;
			this.custIndicator = custIndicator;
			this.dateOfDeath = dateOfDeath;
			this.date = date;
			this.dataEntryStatus = dataEntryStatus;
			this.mwpaName = mwpaName;
			this.mwpaClientId = mwpaClientId;
			this.prn = prn;
			this.paymentStatus = paymentStatus;
			this.paymentProcessName = paymentProcessName;
			this.mode = mode;
			this.pdOwnership = pdOwnership;
			this.ownership = ownership;
			this.standardRemark = standardRemark;
			this.finalRemark = finalRemark;
			this.hold = hold;
			this.holdReason = holdReason;
			this.channelDescription9 = channelDescription9;
			this.remarks = remarks;
		}

		public MaindataMWPAModel() {
			super();
			// TODO Auto-generated constructor stub
		}


       
}
