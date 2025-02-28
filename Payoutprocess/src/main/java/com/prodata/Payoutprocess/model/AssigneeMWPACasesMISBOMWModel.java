package com.prodata.Payoutprocess.model;

public class AssigneeMWPACasesMISBOMWModel {

	
	
	    String contract, productCode, statcode, custIndicator, deathDate, srcebus, date;

		public String getContract() {
			return contract;
		}

		public void setContract(String contract) {
			this.contract = contract;
		}

		public String getProductCode() {
			return productCode;
		}

		public void setProductCode(String productCode) {
			this.productCode = productCode;
		}

		public String getStatcode() {
			return statcode;
		}

		public void setStatcode(String statcode) {
			this.statcode = statcode;
		}

		public String getCustIndicator() {
			return custIndicator;
		}

		public void setCustIndicator(String custIndicator) {
			this.custIndicator = custIndicator;
		}

		public String getDeathDate() {
			return deathDate;
		}

		public void setDeathDate(String deathDate) {
			this.deathDate = deathDate;
		}

		public String getSrcebus() {
			return srcebus;
		}

		public void setSrcebus(String srcebus) {
			this.srcebus = srcebus;
		}

		public String getDate() {
			return date;
		}

		public void setDate(String date) {
			this.date = date;
		}

		@Override
		public String toString() {
			return "AssigneeMWPACasesMISBOMWModel [contract=" + contract + ", productCode=" + productCode
					+ ", statcode=" + statcode + ", custIndicator=" + custIndicator + ", deathDate=" + deathDate
					+ ", srcebus=" + srcebus + ", date=" + date + "]";
		}

		public AssigneeMWPACasesMISBOMWModel(String contract, String productCode, String statcode, String custIndicator,
				String deathDate, String srcebus, String date) {
			super();
			this.contract = contract;
			this.productCode = productCode;
			this.statcode = statcode;
			this.custIndicator = custIndicator;
			this.deathDate = deathDate;
			this.srcebus = srcebus;
			this.date = date;
		}

		public AssigneeMWPACasesMISBOMWModel() {
			super();
			// TODO Auto-generated constructor stub
		}

	
}
