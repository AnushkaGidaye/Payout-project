package com.prodata.Payoutprocess.model;

public class SpoolModel {
	
	String spool;

	public String getSpool() {
		return spool;
	}

	public void setSpool(String spool) {
		this.spool = spool;
	}

	@Override
	public String toString() {
		return "SpoolModel [spool=" + spool + "]";
	}

	public SpoolModel(String spool) {
		super();
		this.spool = spool;
	}

	public SpoolModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
