package com.prodata.Payoutprocess.model;

public class NeedCheckAssigneeModel {
	
	String contrctNo,assigneeId,assigneeName,statusLa,nocNo;

	public String getContrctNo() {
		return contrctNo;
	}

	public void setContrctNo(String contrctNo) {
		this.contrctNo = contrctNo;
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

	public String getNocNo() {
		return nocNo;
	}

	public void setNocNo(String nocNo) {
		this.nocNo = nocNo;
	}

	@Override
	public String toString() {
		return "ExceptionDataEntryModel [contrctNo=" + contrctNo + ", assigneeId=" + assigneeId + ", assigneeName="
				+ assigneeName + ", statusLa=" + statusLa + ", nocNo=" + nocNo + "]";
	}

	public NeedCheckAssigneeModel(String contrctNo, String assigneeId, String assigneeName, String statusLa,
			String nocNo) {
		super();
		this.contrctNo = contrctNo;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.statusLa = statusLa;
		this.nocNo = nocNo;
	}

	public NeedCheckAssigneeModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
