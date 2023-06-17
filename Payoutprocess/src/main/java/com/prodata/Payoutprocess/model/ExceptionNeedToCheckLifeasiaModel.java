package com.prodata.Payoutprocess.model;

public class ExceptionNeedToCheckLifeasiaModel {
  
	String contractNo,assigneeId,assigneeName,statusLa;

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

	public String getStatusLa() {
		return statusLa;
	}

	public void setStatusLa(String statusLa) {
		this.statusLa = statusLa;
	}

	public ExceptionNeedToCheckLifeasiaModel(String contractNo, String assigneeId, String assigneeName,
			String statusLa) {
		super();
		this.contractNo = contractNo;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.statusLa = statusLa;
	}

	@Override
	public String toString() {
		return "ExceptionNeedToCheckLifeasiaModel [contractNo=" + contractNo + ", assigneeId=" + assigneeId
				+ ", assigneeName=" + assigneeName + ", statusLa=" + statusLa + "]";
	}

	
	
	
	
}
