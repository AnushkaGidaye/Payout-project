package com.prodata.Payoutprocess.model;

public class UploadSingleExceptionBulkModel {
	
	String prnNo,exceptionName,action,remarks;

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
	}

	public String getExceptionName() {
		return exceptionName;
	}

	public void setExceptionName(String exceptionName) {
		this.exceptionName = exceptionName;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "UploadSingleExceptionBulkModel [prnNo=" + prnNo + ", exceptionName=" + exceptionName + ", action="
				+ action + ", remarks=" + remarks + "]";
	}

	public UploadSingleExceptionBulkModel(String prnNo, String exceptionName, String action, String remarks) {
		super();
		this.prnNo = prnNo;
		this.exceptionName = exceptionName;
		this.action = action;
		this.remarks = remarks;
	}

	public UploadSingleExceptionBulkModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	



}
