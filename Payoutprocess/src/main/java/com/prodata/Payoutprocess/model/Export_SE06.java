package com.prodata.Payoutprocess.model;

public class Export_SE06 {

	String prnnumber, policynumber, amount;

	public Export_SE06() {

	}

	public Export_SE06(String prnnumber, String policynumber, String amount) {
		super();
		this.prnnumber = prnnumber;
		this.policynumber = policynumber;
		this.amount = amount;
	}

	public String getPrnnumber() {
		return prnnumber;
	}

	public void setPrnnumber(String prnnumber) {
		this.prnnumber = prnnumber;
	}

	public String getPolicynumber() {
		return policynumber;
	}

	public void setPolicynumber(String policynumber) {
		this.policynumber = policynumber;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "ExportpaymentauthorizationSE06 [prnnumber=" + prnnumber + ", policynumber=" + policynumber + ", amount="
				+ amount + "]";
	}

}
