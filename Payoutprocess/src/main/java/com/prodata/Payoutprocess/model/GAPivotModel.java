package com.prodata.Payoutprocess.model;

public class GAPivotModel {

	private String finalRem;
	private String count;
	private String netAmt;
	private String disbursalDate;
	
	
	

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getFinalRem() {

		return finalRem;
	}

	public void setFinalRem(String finalRem) {
		this.finalRem = finalRem;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}

	public String getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
	}



	@Override
	public String toString() {
		return "GAPivotModel [finalRem=" + finalRem + ", count=" + count + ", netAmt=" + netAmt + ", disbursalDate="
				+ disbursalDate + "]";
	}

	public GAPivotModel(String finalRem, String count, String netAmt) {
		super();
		this.finalRem = finalRem;
		this.count = count;
		this.netAmt = netAmt;
	}

	public GAPivotModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GAPivotModel(String finalRem, String count, String netAmt, String disbursalDate) {
		super();
		this.finalRem = finalRem;
		this.count = count;
		this.netAmt = netAmt;
		this.disbursalDate = disbursalDate;
	}
	
	
}
