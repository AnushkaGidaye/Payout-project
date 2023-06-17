package com.prodata.Payoutprocess.model;

public class MedicalChargesNotDeductedModel {
	
	String clntnum,reqnno,cheqno,reqntype,chdrnum,ttmprcno,cnttype,pmiscchg,pymtsurc,descr,areacdemv;

	public String getClntnum() {
		return clntnum;
	}

	public void setClntnum(String clntnum) {
		this.clntnum = clntnum;
	}

	public String getReqnno() {
		return reqnno;
	}

	public void setReqnno(String reqnno) {
		this.reqnno = reqnno;
	}

	public String getCheqno() {
		return cheqno;
	}

	public void setCheqno(String cheqno) {
		this.cheqno = cheqno;
	}

	public String getReqntype() {
		return reqntype;
	}

	public void setReqntype(String reqntype) {
		this.reqntype = reqntype;
	}

	public String getChdrnum() {
		return chdrnum;
	}

	public void setChdrnum(String chdrnum) {
		this.chdrnum = chdrnum;
	}

	public String getTtmprcno() {
		return ttmprcno;
	}

	public void setTtmprcno(String ttmprcno) {
		this.ttmprcno = ttmprcno;
	}

	public String getCnttype() {
		return cnttype;
	}

	public void setCnttype(String cnttype) {
		this.cnttype = cnttype;
	}

	public String getPmiscchg() {
		return pmiscchg;
	}

	public void setPmiscchg(String pmiscchg) {
		this.pmiscchg = pmiscchg;
	}

	public String getPymtsurc() {
		return pymtsurc;
	}

	public void setPymtsurc(String pymtsurc) {
		this.pymtsurc = pymtsurc;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getAreacdemv() {
		return areacdemv;
	}

	public void setAreacdemv(String areacdemv) {
		this.areacdemv = areacdemv;
	}

	@Override
	public String toString() {
		return "MedicalChargesNotDeductedModel [clntnum=" + clntnum + ", reqnno=" + reqnno + ", cheqno=" + cheqno
				+ ", reqntype=" + reqntype + ", chdrnum=" + chdrnum + ", ttmprcno=" + ttmprcno + ", cnttype=" + cnttype
				+ ", pmiscchg=" + pmiscchg + ", pymtsurc=" + pymtsurc + ", descr=" + descr + ", areacdemv=" + areacdemv
				+ "]";
	}

	public MedicalChargesNotDeductedModel(String clntnum, String reqnno, String cheqno, String reqntype, String chdrnum,
			String ttmprcno, String cnttype, String pmiscchg, String pymtsurc, String descr, String areacdemv) {
		super();
		this.clntnum = clntnum;
		this.reqnno = reqnno;
		this.cheqno = cheqno;
		this.reqntype = reqntype;
		this.chdrnum = chdrnum;
		this.ttmprcno = ttmprcno;
		this.cnttype = cnttype;
		this.pmiscchg = pmiscchg;
		this.pymtsurc = pymtsurc;
		this.descr = descr;
		this.areacdemv = areacdemv;
	}

	public MedicalChargesNotDeductedModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
