package com.prodata.Payoutprocess.model;

public class BoDuplicateExport {
	
	String contractno, clientno,policystatus,customername;

	public BoDuplicateExport(String contractno, String clientno, String policystatus, String customername) {
		super();
		this.contractno = contractno;
		this.clientno = clientno;
		this.policystatus = policystatus;
		this.customername = customername;
	}

	public BoDuplicateExport() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getContractno() {
		return contractno;
	}

	public void setContractno(String contractno) {
		this.contractno = contractno;
	}

	public String getClientno() {
		return clientno;
	}

	public void setClientno(String clientno) {
		this.clientno = clientno;
	}

	public String getPolicystatus() {
		return policystatus;
	}

	public void setPolicystatus(String policystatus) {
		this.policystatus = policystatus;
	}

	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	@Override
	public String toString() {
		return "BoDuplicateExport [contractno=" + contractno + ", clientno=" + clientno + ", policystatus="
				+ policystatus + ", customername=" + customername + "]";
	}
	
	

}
