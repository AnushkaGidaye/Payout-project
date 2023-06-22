package com.prodata.Payoutprocess.model;

public class AssigneeMWPAMisTableModel {

	String volume;
//	checkingStatusMWPA,dataEntryMWPA,volumeMwpa;

	public String getVolume() {
		return volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	@Override
	public String toString() {
		return "AssigneeMWPAMisTableModel [volume=" + volume + "]";
	}

	public AssigneeMWPAMisTableModel(String volume) {
		super();
		this.volume = volume;
	}

	public AssigneeMWPAMisTableModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
}
