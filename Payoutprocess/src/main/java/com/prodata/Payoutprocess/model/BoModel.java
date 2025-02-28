package com.prodata.Payoutprocess.model;

public class BoModel {
	
	String chdrnum;

	public String getChdrnum() {
		return chdrnum;
	}

	public void setChdrnum(String chdrnum) {
		this.chdrnum = chdrnum;
	}

	public BoModel(String chdrnum) {
		super();
		this.chdrnum = chdrnum;
	}

	@Override
	public String toString() {
		return "BoModel [chdrnum=" + chdrnum + "]";
	}

	public BoModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
