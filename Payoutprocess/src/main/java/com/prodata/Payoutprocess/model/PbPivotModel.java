package com.prodata.Payoutprocess.model;

public class PbPivotModel {

	private String callsource;
	private String holdReason;
	private String recvdDate;
	private String CT_0;
	private String CT_1;
	private String CT_2;
	private String CT2M;
	private String gTotal;
	private String abc;
	private String disAging;
	private String paymentMode;
	private String disbursalStatus;
	private String cout;
	private String callSourceRef;

	public String getCallSourceRef() {
		return callSourceRef;
	}

	public void setCallSourceRef(String callSourceRef) {
		this.callSourceRef = callSourceRef;
	}

	public String getDisbursalStatus() {
		return disbursalStatus;
	}

	public void setDisbursalStatus(String disbursalStatus) {
		this.disbursalStatus = disbursalStatus;
	}

	public String getRecvdDate() {
		return recvdDate;
	}

	public void setRecvdDate(String recvdDate) {
		this.recvdDate = recvdDate;
	}

	public String getAbc() {
		return abc;
	}

	public void setAbc(String abc) {
		this.abc = abc;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getgTotal() {
		return gTotal;
	}

	public void setgTotal(String gTotal) {
		this.gTotal = gTotal;
	}

	public String getCallsource() {
		return callsource;
	}

	public void setCallsource(String callsource) {
		this.callsource = callsource;
	}

	public String getCT_0() {
		return CT_0;
	}

	public void setCT_0(String cT_0) {
		CT_0 = cT_0;
	}

	public String getCT_1() {
		return CT_1;
	}

	public void setCT_1(String cT_1) {
		CT_1 = cT_1;
	}

	public String getCT_2() {
		return CT_2;
	}

	public void setCT_2(String cT_2) {
		CT_2 = cT_2;
	}

	public String getCT2M() {
		return CT2M;
	}

	public void setCT2M(String cT2M) {
		CT2M = cT2M;
	}

	public String getDisAging() {
		return disAging;
	}

	public void setDisAging(String disAging) {
		this.disAging = disAging;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getCout() {
		return cout;
	}

	public void setCout(String cout) {
		this.cout = cout;
	}

	@Override
	public String toString() {
		return "PbPivotModel [callsource=" + callsource + ", holdReason=" + holdReason + ", recvdDate=" + recvdDate
				+ ", CT_0=" + CT_0 + ", CT_1=" + CT_1 + ", CT_2=" + CT_2 + ", CT2M=" + CT2M + ", gTotal=" + gTotal
				+ ", abc=" + abc + ", disAging=" + disAging + ", paymentMode=" + paymentMode + ", disbursalStatus="
				+ disbursalStatus + ", cout=" + cout + ", callSourceRef=" + callSourceRef + "]";
	}

	public PbPivotModel() {
		super();
		// TODO Auto-generated constructor stub
	}

//	public PbPivotModel( String disbursalStatus,String callsource, String cT_0, String cT_1, String cT_2, String cT2M, String gTotal,
//			String holdReason,String abc) {
//		super();
//		this.disbursalStatus = disbursalStatus;
//        this.callsource = callsource;
//		CT_0 = cT_0;
//		CT_1 = cT_1;
//		CT_2 = cT_2;
//		CT2M = cT2M;
//		this.gTotal = gTotal;
//		this.holdReason = holdReason;
//		this.abc = abc;
//
//
//	}
//	

	// PB MIS as per Call log Date and hold table
	public PbPivotModel(String callsource, String cT_0, String cT_1, String cT_2, String cT2M, String gTotal) {
		super();
		this.callsource = callsource;
		CT_0 = cT_0;
		CT_1 = cT_1;
		CT_2 = cT_2;
		CT2M = cT2M;
		this.gTotal = gTotal;
	}

	// hold Reason table
	public PbPivotModel(String holdReason, String cT_0, String cT_1, String cT_2, String cT2M, String gTotal,
			String abc) {
		super();
		this.holdReason = holdReason;
		CT_0 = cT_0;
		CT_1 = cT_1;
		CT_2 = cT_2;
		CT2M = cT2M;
		this.gTotal = gTotal;
		this.abc = abc;
	}

	public PbPivotModel(String disbursalStatus, String cT_0, String cT_1, String cT_2, String cT2M, String gTotal,
			String callsource, String callSourceRef) {
		super();
		this.disbursalStatus = disbursalStatus;
		CT_0 = cT_0;
		CT_1 = cT_1;
		CT_2 = cT_2;
		CT2M = cT2M;
		this.gTotal = gTotal;
		this.callsource = callsource;
		this.callSourceRef = callSourceRef;
	}

	
	
	
//All cons
	public PbPivotModel(String callsource, String holdReason, String recvdDate, String cT_0, String cT_1, String cT_2,
			String cT2M, String gTotal, String abc, String disAging, String paymentMode, String disbursalStatus,
			String cout, String callSourceRef) {
		super();
		this.callsource = callsource;
		this.holdReason = holdReason;
		this.recvdDate = recvdDate;
		CT_0 = cT_0;
		CT_1 = cT_1;
		CT_2 = cT_2;
		CT2M = cT2M;
		this.gTotal = gTotal;
		this.abc = abc;
		this.disAging = disAging;
		this.paymentMode = paymentMode;
		this.disbursalStatus = disbursalStatus;
		this.cout = cout;
		this.callSourceRef = callSourceRef;
	}

//public PbPivotModel(String callsource, String holdReason, String recvdDate, String cT_0, String cT_1, String cT_2,
//String cT2M, String gTotal, String abc, String disAging, String paymentMode, String disbursalStatus,
//String cout) {
//super();
//this.callsource = callsource;
//this.holdReason = holdReason;
//this.recvdDate = recvdDate;
//CT_0 = cT_0;
//CT_1 = cT_1;
//CT_2 = cT_2;
//CT2M = cT2M;
//this.gTotal = gTotal;
//this.abc = abc;
//this.disAging = disAging;
//this.paymentMode = paymentMode;
//this.disbursalStatus = disbursalStatus;
//this.cout = cout;
//}

//	public PbPivotModel(String recvdDate, String cT_0, String cT_1, String cT_2, String cT2M, String gTotal,String holdReason,String abc) {
//		super();
//		this.recvdDate = recvdDate;
//		CT_0 = cT_0;
//		CT_1 = cT_1;
//		CT_2 = cT_2;
//		CT2M = cT2M;
//		this.gTotal = gTotal;
//		this.holdReason = holdReason;
//		this.abc = abc;
//
//
//}

//public PbPivotModel(String callsource, String holdReason, String cT_0, String cT_1, String cT_2, String cT2M,
//		String gTotal) {
//	super();
//	this.callsource = callsource;
//	this.holdReason = holdReason;
//	CT_0 = cT_0;
//	CT_1 = cT_1;
//	CT_2 = cT_2;
//	CT2M = cT2M;
//	this.gTotal = gTotal;
//}
//	

//PB MIS as per Call log Date and hold table 
//public PbPivotModel(String callsource, String cT_0, String cT_1, String cT_2, String cT2M) {
//	super();
//	this.callsource = callsource;
//	CT_0 = cT_0;
//	CT_1 = cT_1;
//	CT_2 = cT_2;
//	CT2M = cT2M;
//}
//

//public PbPivotModel(String cT_0, String cT_1, String cT_2, String cT2M) {
//	super();
//	CT_0 = cT_0;
//	CT_1 = cT_1;
//	CT_2 = cT_2;
//	CT2M = cT2M;
//}

}
