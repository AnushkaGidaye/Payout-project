package com.prodata.Payoutprocess.model;

public class SourceTargetDetails {
	
	
	String sourcepolicyno, sourceapplicationno, sourceamoutfortof,sourcepolicyholdername ;

	public String getSourcepolicyno() {
		return sourcepolicyno;
	}

	public void setSourcepolicyno(String sourcepolicyno) {
		this.sourcepolicyno = sourcepolicyno;
	}

	public String getSourceapplicationno() {
		return sourceapplicationno;
	}

	public void setSourceapplicationno(String sourceapplicationno) {
		this.sourceapplicationno = sourceapplicationno;
	}

	public String getSourceamoutfortof() {
		return sourceamoutfortof;
	}

	public void setSourceamoutfortof(String sourceamoutfortof) {
		this.sourceamoutfortof = sourceamoutfortof;
	}

	public String getSourcepolicyholdername() {
		return sourcepolicyholdername;
	}

	public void setSourcepolicyholdername(String sourcepolicyholdername) {
		this.sourcepolicyholdername = sourcepolicyholdername;
	}

	@Override
	public String toString() {
		return "SourceTargetDetails [sourcepolicyno=" + sourcepolicyno + ", sourceapplicationno=" + sourceapplicationno
				+ ", sourceamoutfortof=" + sourceamoutfortof + ", sourcepolicyholdername=" + sourcepolicyholdername
				+ "]";
	}
	
	

}
