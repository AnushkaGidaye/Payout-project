package com.prodata.Payoutprocess.model;

public class AssigneeMWPACasesMISBOAssigneeModel {
	
	     String contractNo, assigneeId, assigneeName, clientNumber, policyStatus, suspenseAmount, custFullName, custIndicator, dateOfDeath, date, status;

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

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		@Override
		public String toString() {
			return "AssigneeMWPACasesMISBOAssigneeModel [contractNo=" + contractNo + ", assigneeId=" + assigneeId
					+ ", assigneeName=" + assigneeName + ", clientNumber=" + clientNumber + ", policyStatus="
					+ policyStatus + ", suspenseAmount=" + suspenseAmount + ", custFullName=" + custFullName
					+ ", custIndicator=" + custIndicator + ", dateOfDeath=" + dateOfDeath + ", date=" + date
					+ ", status=" + status + "]";
		}

		public AssigneeMWPACasesMISBOAssigneeModel(String contractNo, String assigneeId, String assigneeName,
				String clientNumber, String policyStatus, String suspenseAmount, String custFullName,
				String custIndicator, String dateOfDeath, String date, String status) {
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
			this.status = status;
		}

		public AssigneeMWPACasesMISBOAssigneeModel() {
			super();
			// TODO Auto-generated constructor stub
		}

	 


}
