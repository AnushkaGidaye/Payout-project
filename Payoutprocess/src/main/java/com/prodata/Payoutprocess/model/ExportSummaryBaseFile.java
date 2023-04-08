package com.prodata.Payoutprocess.model;

public class ExportSummaryBaseFile {

	String countOfBaseFile, mandateToBeAttached, mandateToBoDetached, noMandateCount;

	public ExportSummaryBaseFile() {

	}

	public ExportSummaryBaseFile(String countOfBaseFile, String mandateToBeAttached, String mandateToBoDetached,
			String noMandateCount) {
		super();
		this.countOfBaseFile = countOfBaseFile;
		this.mandateToBeAttached = mandateToBeAttached;
		this.mandateToBoDetached = mandateToBoDetached;
		this.noMandateCount = noMandateCount;
	}

	public String getCountOfBaseFile() {
		return countOfBaseFile;
	}

	public void setCountOfBaseFile(String countOfBaseFile) {
		this.countOfBaseFile = countOfBaseFile;
	}

	public String getMandateToBeAttached() {
		return mandateToBeAttached;
	}

	public void setMandateToBeAttached(String mandateToBeAttached) {
		this.mandateToBeAttached = mandateToBeAttached;
	}

	public String getMandateToBoDetached() {
		return mandateToBoDetached;
	}

	public void setMandateToBoDetached(String mandateToBoDetached) {
		this.mandateToBoDetached = mandateToBoDetached;
	}

	public String getNoMandateCount() {
		return noMandateCount;
	}

	public void setNoMandateCount(String noMandateCount) {
		this.noMandateCount = noMandateCount;
	}

	@Override
	public String toString() {
		return "Export_180Summary [countOfBaseFile=" + countOfBaseFile + ", mandateToBeAttached=" + mandateToBeAttached
				+ ", mandateToBoDetached=" + mandateToBoDetached + ", noMandateCount=" + noMandateCount + "]";
	}

}
