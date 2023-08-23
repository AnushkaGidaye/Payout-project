package com.prodata.Payoutprocess.model;

public class WebEftFreelook {
	
	
	String Contract_Number,Receipt_Number,Cust_Full_Name,Pay_Type,Receipt_Date,Orig_Amount,Cheque_Number,Cheque_Date,Cheque_Type,Bank_Code,Money_Realization_Date,Reverse_Rept;

	public String getContract_Number() {
		return Contract_Number;
	}

	public void setContract_Number(String contract_Number) {
		Contract_Number = contract_Number;
	}

	public String getReceipt_Number() {
		return Receipt_Number;
	}

	public void setReceipt_Number(String receipt_Number) {
		Receipt_Number = receipt_Number;
	}

	public String getCust_Full_Name() {
		return Cust_Full_Name;
	}

	public void setCust_Full_Name(String cust_Full_Name) {
		Cust_Full_Name = cust_Full_Name;
	}

	public String getPay_Type() {
		return Pay_Type;
	}

	public void setPay_Type(String pay_Type) {
		Pay_Type = pay_Type;
	}

	public String getReceipt_Date() {
		return Receipt_Date;
	}

	public void setReceipt_Date(String receipt_Date) {
		Receipt_Date = receipt_Date;
	}

	public String getOrig_Amount() {
		return Orig_Amount;
	}

	public void setOrig_Amount(String orig_Amount) {
		Orig_Amount = orig_Amount;
	}

	public String getCheque_Number() {
		return Cheque_Number;
	}

	public void setCheque_Number(String cheque_Number) {
		Cheque_Number = cheque_Number;
	}

	public String getCheque_Date() {
		return Cheque_Date;
	}

	public void setCheque_Date(String cheque_Date) {
		Cheque_Date = cheque_Date;
	}

	public String getCheque_Type() {
		return Cheque_Type;
	}

	public void setCheque_Type(String cheque_Type) {
		Cheque_Type = cheque_Type;
	}

	public String getBank_Code() {
		return Bank_Code;
	}

	public void setBank_Code(String bank_Code) {
		Bank_Code = bank_Code;
	}

	public String getMoney_Realization_Date() {
		return Money_Realization_Date;
	}

	public void setMoney_Realization_Date(String money_Realization_Date) {
		Money_Realization_Date = money_Realization_Date;
	}

	public String getReverse_Rept() {
		return Reverse_Rept;
	}

	public void setReverse_Rept(String reverse_Rept) {
		Reverse_Rept = reverse_Rept;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("WebEftFreelook [Contract_Number=");
		builder.append(Contract_Number);
		builder.append(", Receipt_Number=");
		builder.append(Receipt_Number);
		builder.append(", Cust_Full_Name=");
		builder.append(Cust_Full_Name);
		builder.append(", Pay_Type=");
		builder.append(Pay_Type);
		builder.append(", Receipt_Date=");
		builder.append(Receipt_Date);
		builder.append(", Orig_Amount=");
		builder.append(Orig_Amount);
		builder.append(", Cheque_Number=");
		builder.append(Cheque_Number);
		builder.append(", Cheque_Date=");
		builder.append(Cheque_Date);
		builder.append(", Cheque_Type=");
		builder.append(Cheque_Type);
		builder.append(", Bank_Code=");
		builder.append(Bank_Code);
		builder.append(", Money_Realization_Date=");
		builder.append(Money_Realization_Date);
		builder.append(", Reverse_Rept=");
		builder.append(Reverse_Rept);
		builder.append("]");
		return builder.toString();
	}

	public WebEftFreelook(String contract_Number, String receipt_Number, String cust_Full_Name, String pay_Type,
			String receipt_Date, String orig_Amount, String cheque_Number, String cheque_Date, String cheque_Type,
			String bank_Code, String money_Realization_Date, String reverse_Rept) {
		super();
		Contract_Number = contract_Number;
		Receipt_Number = receipt_Number;
		Cust_Full_Name = cust_Full_Name;
		Pay_Type = pay_Type;
		Receipt_Date = receipt_Date;
		Orig_Amount = orig_Amount;
		Cheque_Number = cheque_Number;
		Cheque_Date = cheque_Date;
		Cheque_Type = cheque_Type;
		Bank_Code = bank_Code;
		Money_Realization_Date = money_Realization_Date;
		Reverse_Rept = reverse_Rept;
	}

	public WebEftFreelook() {
 
	
	}
	
	
	
	

}
