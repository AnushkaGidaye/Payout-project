package com.prodata.Payoutprocess.model;

public class FinopsMisPivotModel {
	
	String regulatoryTAT,channelDescription,count,ownerWiseSubtypes;

	
	
	public String getOwnerWiseSubtypes() {
		return ownerWiseSubtypes;
	}

	public void setOwnerWiseSubtypes(String ownerWiseSubtypes) {
		this.ownerWiseSubtypes = ownerWiseSubtypes;
	}

	public String getRegulatoryTAT() {
		return regulatoryTAT;
	}

	public void setRegulatoryTAT(String regulatoryTAT) {
		this.regulatoryTAT = regulatoryTAT;
	}

	public String getChannelDescription() {
		return channelDescription;
	}

	public void setChannelDescription(String channelDescription) {
		this.channelDescription = channelDescription;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}

	

	@Override
	public String toString() {
		return "FinopsMisPivotModel [regulatoryTAT=" + regulatoryTAT + ", channelDescription=" + channelDescription
				+ ", count=" + count + ", ownerWiseSubtypes=" + ownerWiseSubtypes + "]";
	}

	public FinopsMisPivotModel(String regulatoryTAT, String channelDescription, String count,
			String ownerWiseSubtypes) {
		super();
		this.regulatoryTAT = regulatoryTAT;
		this.channelDescription = channelDescription;
		this.count = count;
		this.ownerWiseSubtypes = ownerWiseSubtypes;
	}

	
	
	

}
