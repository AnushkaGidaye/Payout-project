package com.prodata.Payoutprocess.model;

public class ReconPivotModel {
	
	
	private String dueDate;
	private String source;
	private String finalRemarks;
	private String count;
	private String gTotal;

	
	
	
	
	
	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}

	public String getgTotal() {
		return gTotal;
	}

	public void setgTotal(String gTotal) {
		this.gTotal = gTotal;
	}

	
	
	
	
	@Override
	public String toString() {
		return "ReconPivotModel [dueDate=" + dueDate + ", source=" + source + ", finalRemarks=" + finalRemarks
				+ ", count=" + count + ", gTotal=" + gTotal + "]";
	}

	public ReconPivotModel(String dueDate, String source, String finalRemarks, String count, String gTotal) {
		super();
		this.dueDate = dueDate;
		this.source = source;
		this.finalRemarks = finalRemarks;
		this.count = count;
		this.gTotal = gTotal;
	}

	public ReconPivotModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ReconPivotModel(String dueDate, String source, String finalRemarks, String count) {
		super();
		this.dueDate = dueDate;
		this.source = source;
		this.finalRemarks = finalRemarks;
		this.count = count;
	}

	public ReconPivotModel(String dueDate, String source, String finalRemarks) {
		super();
		this.dueDate = dueDate;
		this.source = source;
		this.finalRemarks = finalRemarks;
	}


	
	
	
	
	
}
