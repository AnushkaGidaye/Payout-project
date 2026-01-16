package com.prodata.Payoutprocess.model;

public class IncidentModel {

	private String dateOfIncident;
	private String policyNo;
	private String prn;
	private String amount;
	private String reportedBy;
    private String department;
	private String affectedProcess;
	private String incidentType;
	private String incidentDescription;
	private String responsiblePerson;
	private String reviewedBy;
	private String penalty;

	public String getDateOfIncident() {
		return dateOfIncident;
	}

	public void setDateOfIncident(String dateOfIncident) {
		this.dateOfIncident = dateOfIncident;
	}
	
	

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getReportedBy() {
		return reportedBy;
	}

	public void setReportedBy(String reportedBy) {
		this.reportedBy = reportedBy;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getAffectedProcess() {
		return affectedProcess;
	}

	public void setAffectedProcess(String affectedProcess) {
		this.affectedProcess = affectedProcess;
	}

	public String getIncidentType() {
		return incidentType;
	}

	public void setIncidentType(String incidentType) {
		this.incidentType = incidentType;
	}

	public String getIncidentDescription() {
		return incidentDescription;
	}

	public void setIncidentDescription(String incidentDescription) {
		this.incidentDescription = incidentDescription;
	}

	public String getResponsiblePerson() {
		return responsiblePerson;
	}

	public void setResponsiblePerson(String responsiblePerson) {
		this.responsiblePerson = responsiblePerson;
	}

	public String getReviewedBy() {
		return reviewedBy;
	}

	public void setReviewedBy(String reviewedBy) {
		this.reviewedBy = reviewedBy;
	}

	public String getPenalty() {
		return penalty;
	}

	public void setPenalty(String penalty) {
		this.penalty = penalty;
	}

	

	public IncidentModel(String dateOfIncident, String policyNo, String prn, String amount, String reportedBy,
			String department, String affectedProcess, String incidentType, String incidentDescription,
			String responsiblePerson, String reviewedBy, String penalty) {
		super();
		this.dateOfIncident = dateOfIncident;
		this.policyNo = policyNo;
		this.prn = prn;
		this.amount = amount;
		this.reportedBy = reportedBy;
		this.department = department;
		this.affectedProcess = affectedProcess;
		this.incidentType = incidentType;
		this.incidentDescription = incidentDescription;
		this.responsiblePerson = responsiblePerson;
		this.reviewedBy = reviewedBy;
		this.penalty = penalty;
	}

	public IncidentModel() {
		super();
		// TODO Auto-generated constructor stub
	}

}
