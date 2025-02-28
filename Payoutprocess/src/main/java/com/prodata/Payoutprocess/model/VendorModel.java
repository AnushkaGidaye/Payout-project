package com.prodata.Payoutprocess.model;

public class VendorModel {
	
	String vendor;

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	@Override
	public String toString() {
		return "VendorModel [vendor=" + vendor + "]";
	}

	public VendorModel(String vendor) {
		super();
		this.vendor = vendor;
	}

	public VendorModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	

}
