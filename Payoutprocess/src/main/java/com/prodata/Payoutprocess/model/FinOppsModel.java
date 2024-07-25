package com.prodata.Payoutprocess.model;

public class FinOppsModel {
	
	private String regChannelSubType;
	private String spocName;
	private String d15;
	private String d11_15;
	private String d7_10;
	private String d5_6;
	private String d2_4;
	private String d0_1;
	private String gTotal;
	
	
	public FinOppsModel(String regChannelSubType, String spocName, String d15, String d11_15, String d7_10, String d5_6, String d2_4, String d0_1,
			String gTotal) {
		super();
		this.regChannelSubType = regChannelSubType;
		this.spocName = spocName;
		this.d15 = d15;
		this.d11_15 = d11_15;
		this.d7_10 = d7_10;
		this.d5_6 = d5_6;
		this.d2_4 = d2_4;
		this.d0_1 = d0_1;
		this.gTotal = gTotal;
	}
	
	
	
	public FinOppsModel(String regChannelSubType, String d15, String d11_15, String d7_10, String d5_6, String d2_4,
			String d0_1, String gTotal) {
		super();
		this.regChannelSubType = regChannelSubType;
		this.d15 = d15;
		this.d11_15 = d11_15;
		this.d7_10 = d7_10;
		this.d5_6 = d5_6;
		this.d2_4 = d2_4;
		this.d0_1 = d0_1;
		this.gTotal = gTotal;
	}



	public String getRegChannelSubType() {
		return regChannelSubType;
	}
	
	public void setRegChannelSubType(String regChannelSubType) {
		this.regChannelSubType = regChannelSubType;
	}

	public String getSpocName() {
		return spocName;
	}
	public void setSpocName(String spocName) {
		this.spocName = spocName;
	}
	public String getD15() {
		return d15;
	}
	public void setD15(String d15) {
		this.d15 = d15;
	}
	public String getD11_15() {
		return d11_15;
	}
	public void setD11_15(String d11_15) {
		this.d11_15 = d11_15;
	}
	public String getD7_10() {
		return d7_10;
	}
	public void setD7_10(String d7_10) {
		this.d7_10 = d7_10;
	}
	public String getD5_6() {
		return d5_6;
	}
	public void setD5_6(String d5_6) {
		this.d5_6 = d5_6;
	}
	public String getD2_4() {
		return d2_4;
	}
	public void setD2_4(String d2_4) {
		this.d2_4 = d2_4;
	}
	public String getD0_1() {
		return d0_1;
	}
	public void setD0_1(String d0_1) {
		this.d0_1 = d0_1;
	}
	public String getgTotal() {
		return gTotal;
	}
	public void setgTotal(String gTotal) {
		this.gTotal = gTotal;
	}
	
	

}
