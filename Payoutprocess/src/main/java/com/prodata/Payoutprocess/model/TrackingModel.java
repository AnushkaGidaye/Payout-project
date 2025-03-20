package com.prodata.Payoutprocess.model;

public class TrackingModel {
	
	String t180Count,t30Count,t04Count,t01Count,coiMis,register,clientMerger,recon;

	public String getT180Count() {
		return t180Count;
	}

	public void setT180Count(String t180Count) {
		this.t180Count = t180Count;
	}

	public String getT30Count() {
		return t30Count;
	}

	public void setT30Count(String t30Count) {
		this.t30Count = t30Count;
	}

	public String getT04Count() {
		return t04Count;
	}

	public void setT04Count(String t04Count) {
		this.t04Count = t04Count;
	}

	public String getT01Count() {
		return t01Count;
	}

	public void setT01Count(String t01Count) {
		this.t01Count = t01Count;
	}

	public String getCoiMis() {
		return coiMis;
	}

	public void setCoiMis(String coiMis) {
		this.coiMis = coiMis;
	}

	public String getRegister() {
		return register;
	}

	public void setRegister(String register) {
		this.register = register;
	}

	public String getClientMerger() {
		return clientMerger;
	}

	public void setClientMerger(String clientMerger) {
		this.clientMerger = clientMerger;
	}

	public String getRecon() {
		return recon;
	}

	public void setRecon(String recon) {
		this.recon = recon;
	}

	@Override
	public String toString() {
		return "TrackingModel [t180Count=" + t180Count + ", t30Count=" + t30Count + ", t04Count=" + t04Count
				+ ", t01Count=" + t01Count + ", coiMis=" + coiMis + ", register=" + register + ", clientMerger="
				+ clientMerger + ", recon=" + recon + "]";
	}
	
	
	

}
