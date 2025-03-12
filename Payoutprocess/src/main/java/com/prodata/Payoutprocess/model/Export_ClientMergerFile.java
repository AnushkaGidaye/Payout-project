package com.prodata.Payoutprocess.model;

public class Export_ClientMergerFile {

	String payDate, authDate, clntNum, reqnNo, amount, reqnType, chdrNum, ttmPrcNo, sapName, cntType, pymtSurc,
			bankAccKey, ifsc, bankDesc, bankKey, remark, seqNo, chqNo, payAmt, glClientNo, glAssigneeName, reason;

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}

	public String getAuthDate() {
		return authDate;
	}

	public void setAuthDate(String authDate) {
		this.authDate = authDate;
	}

	public String getClntNum() {
		return clntNum;
	}

	public void setClntNum(String clntNum) {
		this.clntNum = clntNum;
	}

	public String getReqnNo() {
		return reqnNo;
	}

	public void setReqnNo(String reqnNo) {
		this.reqnNo = reqnNo;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getReqnType() {
		return reqnType;
	}

	public void setReqnType(String reqnType) {
		this.reqnType = reqnType;
	}

	public String getChdrNum() {
		return chdrNum;
	}

	public void setChdrNum(String chdrNum) {
		this.chdrNum = chdrNum;
	}

	public String getTtmPrcNo() {
		return ttmPrcNo;
	}

	public void setTtmPrcNo(String ttmPrcNo) {
		this.ttmPrcNo = ttmPrcNo;
	}

	public String getSapName() {
		return sapName;
	}

	public void setSapName(String sapName) {
		this.sapName = sapName;
	}

	public String getCntType() {
		return cntType;
	}

	public void setCntType(String cntType) {
		this.cntType = cntType;
	}

	public String getPymtSurc() {
		return pymtSurc;
	}

	public void setPymtSurc(String pymtSurc) {
		this.pymtSurc = pymtSurc;
	}

	public String getBankAccKey() {
		return bankAccKey;
	}

	public void setBankAccKey(String bankAccKey) {
		this.bankAccKey = bankAccKey;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getBankDesc() {
		return bankDesc;
	}

	public void setBankDesc(String bankDesc) {
		this.bankDesc = bankDesc;
	}

	public String getBankKey() {
		return bankKey;
	}

	public void setBankKey(String bankKey) {
		this.bankKey = bankKey;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getChqNo() {
		return chqNo;
	}

	public void setChqNo(String chqNo) {
		this.chqNo = chqNo;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getGlClientNo() {
		return glClientNo;
	}

	public void setGlClientNo(String glClientNo) {
		this.glClientNo = glClientNo;
	}

	public String getGlAssigneeName() {
		return glAssigneeName;
	}

	public void setGlAssigneeName(String glAssigneeName) {
		this.glAssigneeName = glAssigneeName;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Export_ClientMergerFile(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmPrcNo, String sapName, String cntType, String pymtSurc,
			String bankAccKey, String ifsc, String bankDesc, String bankKey) {
		this.payDate = payDate;
		this.authDate = authDate;
		this.clntNum = clntNum;
		this.reqnNo = reqnNo;
		this.amount = amount;
		this.reqnType = reqnType;
		this.chdrNum = chdrNum;
		this.ttmPrcNo = ttmPrcNo;
		this.sapName = sapName;
		this.cntType = cntType;
		this.pymtSurc = pymtSurc;
		this.bankAccKey = bankAccKey;
		this.ifsc = ifsc;
		this.bankDesc = bankDesc;
		this.bankKey = bankKey;
	}

	public Export_ClientMergerFile(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmPrcNo, String sapName, String cntType, String pymtSurc,
			String bankAccKey, String ifsc, String bankDesc, String bankKey, String remark) {
		this.payDate = payDate;
		this.authDate = authDate;
		this.clntNum = clntNum;
		this.reqnNo = reqnNo;
		this.amount = amount;
		this.reqnType = reqnType;
		this.chdrNum = chdrNum;
		this.ttmPrcNo = ttmPrcNo;
		this.sapName = sapName;
		this.cntType = cntType;
		this.pymtSurc = pymtSurc;
		this.bankAccKey = bankAccKey;
		this.ifsc = ifsc;
		this.bankDesc = bankDesc;
		this.bankKey = bankKey;
		this.remark = remark;
		
	}
	
	 public Export_ClientMergerFile(String chdrNum, String reqnNo, String reason , String remark) {
		this.chdrNum = chdrNum;
	 	this.reqnNo = reqnNo;
		this.reason = reason;
		this.remark = remark;
	 }

	@Override
	public String toString() {
		return "Export_ClientMergerFile [payDate=" + payDate + ", authDate=" + authDate + ", clntNum=" + clntNum
				+ ", reqnNo=" + reqnNo + ", amount=" + amount + ", reqnType=" + reqnType + ", chdrNum=" + chdrNum
				+ ", ttmPrcNo=" + ttmPrcNo + ", sapName=" + sapName + ", cntType=" + cntType + ", pymtSurc=" + pymtSurc
				+ ", bankAccKey=" + bankAccKey + ", ifsc=" + ifsc + ", bankDesc=" + bankDesc + ", bankKey=" + bankKey
				+ ", remark=" + remark + "]";
	}

}
