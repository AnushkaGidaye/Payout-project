package com.prodata.Payoutprocess.model;

public class NeedCheckDeMWPAModel {
	
	String contrctNo,clientId,assigneeName,deMwpaStatusLa,mwpaName;

	public String getContrctNo() {
		return contrctNo;
	}

	public void setContrctNo(String contrctNo) {
		this.contrctNo = contrctNo;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getAssigneeName() {
		return assigneeName;
	}

	public void setAssigneeName(String assigneeName) {
		this.assigneeName = assigneeName;
	}

	public String getDeMwpaStatusLa() {
		return deMwpaStatusLa;
	}

	public void setDeMwpaStatusLa(String deMwpaStatusLa) {
		this.deMwpaStatusLa = deMwpaStatusLa;
	}
	
	

	public String getMwpaName() {
		return mwpaName;
	}

	public void setMwpaName(String mwpaName) {
		this.mwpaName = mwpaName;
	}

	
	@Override
	public String toString() {
		return "NeedCheckDeMWPAModel [contrctNo=" + contrctNo + ", clientId=" + clientId + ", assigneeName="
				+ assigneeName + ", deMwpaStatusLa=" + deMwpaStatusLa + ", mwpaName=" + mwpaName + "]";
	}
	
	

	public NeedCheckDeMWPAModel(String contrctNo, String clientId, String assigneeName, String deMwpaStatusLa,
			String mwpaName) {
		super();
		this.contrctNo = contrctNo;
		this.clientId = clientId;
		this.assigneeName = assigneeName;
		this.deMwpaStatusLa = deMwpaStatusLa;
		this.mwpaName = mwpaName;
	}

	public NeedCheckDeMWPAModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
