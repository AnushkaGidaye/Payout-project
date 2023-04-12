package com.prodata.Payoutprocess.model;

public class Export_BulkAssignCreation {

	String callid, assignegrp, subgrp, assignee, notebyassignor, decision;

	public Export_BulkAssignCreation() {
		
	}

	public Export_BulkAssignCreation(String callid, String assignegrp, String subgrp, String assignee, String notebyassignor,
			String decision) {
		super();
		this.callid = callid;
		this.assignegrp = assignegrp;
		this.subgrp = subgrp;
		this.assignee = assignee;
		this.notebyassignor = notebyassignor;
		this.decision = decision;
	}

	public String getCallid() {
		return callid;
	}

	public void setCallid(String callid) {
		this.callid = callid;
	}

	public String getAssignegrp() {
		return assignegrp;
	}

	public void setAssignegrp(String assignegrp) {
		this.assignegrp = assignegrp;
	}

	public String getSubgrp() {
		return subgrp;
	}

	public void setSubgrp(String subgrp) {
		this.subgrp = subgrp;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getNotebyassignor() {
		return notebyassignor;
	}

	public void setNotebyassignor(String notebyassignor) {
		this.notebyassignor = notebyassignor;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	@Override
	public String toString() {
		return "Exportblukassignment [callid=" + callid + ", assignegrp=" + assignegrp + ", subgrp=" + subgrp
				+ ", assignee=" + assignee + ", notebyassignor=" + notebyassignor + ", decision=" + decision + "]";
	}

}
