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
	
	private String B15M;
	private String B15;
	private String B14;
	private String B11_13;
	private String B10;
	private String B9;
	private String B8;
	private String B7;
	private String pdownership;
	
	
	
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






	public FinOppsModel(String regChannelSubType, String b15m, String b15, String b14, String b11_13,
			String b10, String b9, String b8, String b7, String gTotal) {
		super();
		this.regChannelSubType = regChannelSubType;
	    B15M = b15m;
		B15 = b15;
		B14 = b14;
		B11_13 = b11_13;
		B10 = b10;
		B9 = b9;
		B8 = b8;
		B7 = b7;
		this.gTotal = gTotal;
	}


	



	public FinOppsModel(String regChannelSubType,String pdownership,String b15m, String b15, String b14, String b11_13, String b10, String b9, String b8, String b7,
			String gTotal) {
		super();
		this.regChannelSubType = regChannelSubType;
		this.pdownership = pdownership;
		B15M = b15m;
		B15 = b15;
		B14 = b14;
		B11_13 = b11_13;
		B10 = b10;
		B9 = b9;
		B8 = b8;
		B7 = b7;
		this.gTotal = gTotal;
	
	}



	public String getPdownership() {
		return pdownership;
	}



	public void setPdownership(String pdownership) {
		this.pdownership = pdownership;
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



	public String getB15M() {
		return B15M;
	}



	public void setB15M(String b15m) {
		B15M = b15m;
	}



	public String getB15() {
		return B15;
	}



	public void setB15(String b15) {
		B15 = b15;
	}



	public String getB14() {
		return B14;
	}



	public void setB14(String b14) {
		B14 = b14;
	}



	public String getB11_13() {
		return B11_13;
	}



	public void setB11_13(String b11_13) {
		B11_13 = b11_13;
	}



	public String getB10() {
		return B10;
	}



	public void setB10(String b10) {
		B10 = b10;
	}



	public String getB9() {
		return B9;
	}



	public void setB9(String b9) {
		B9 = b9;
	}



	public String getB8() {
		return B8;
	}



	public void setB8(String b8) {
		B8 = b8;
	}



	public String getB7() {
		return B7;
	}



	public void setB7(String b7) {
		B7 = b7;
	}
	
	

}
