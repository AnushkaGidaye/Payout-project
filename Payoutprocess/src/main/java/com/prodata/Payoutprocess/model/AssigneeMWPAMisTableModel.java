package com.prodata.Payoutprocess.model;

public class AssigneeMWPAMisTableModel {
	
	String checkingstatus,dataEntrystatus,volume;
//	checkingStatusMWPA,dataEntryMWPA,volumeMwpa;

	public String getCheckingstatus() {
		return checkingstatus;
	}

	public void setCheckingstatus(String checkingstatus) {
		this.checkingstatus = checkingstatus;
	}

	public String getDataEntrystatus() {
		return dataEntrystatus;
	}

	public void setDataEntrystatus(String dataEntrystatus) {
		this.dataEntrystatus = dataEntrystatus;
	}

	public String getVolume() {
		return volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	@Override
	public String toString() {
		return "AssigneeMWPAMisTableModel [checkingstatus=" + checkingstatus + ", dataEntrystatus=" + dataEntrystatus
				+ ", volume=" + volume + "]";
	}

	public AssigneeMWPAMisTableModel(String checkingstatus, String dataEntrystatus, String volume) {
		super();
		this.checkingstatus = checkingstatus;
		this.dataEntrystatus = dataEntrystatus;
		this.volume = volume;
	}

	public AssigneeMWPAMisTableModel() {
		super();
		// TODO Auto-generated constructor stub
	}


}
