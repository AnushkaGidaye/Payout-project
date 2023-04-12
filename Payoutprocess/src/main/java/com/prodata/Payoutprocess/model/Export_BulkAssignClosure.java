package com.prodata.Payoutprocess.model;

public class Export_BulkAssignClosure {

	String callid, assignegrp, subgrp, assignee, notebyassignee, documentreceived;

	public Export_BulkAssignClosure() {

	}

	public Export_BulkAssignClosure(String callid, String assignegrp, String subgrp, String assignee,
			String notebyassignee, String documentreceived) {
		super();
		this.callid = callid;
		this.assignegrp = assignegrp;
		this.subgrp = subgrp;
		this.assignee = assignee;
		this.notebyassignee = notebyassignee;
		this.documentreceived = documentreceived;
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

	public String getNotebyassignee() {
		return notebyassignee;
	}

	public void setNotebyassignee(String notebyassignee) {
		this.notebyassignee = notebyassignee;
	}

	public String getDocumentreceived() {
		return documentreceived;
	}

	public void setDocumentreceived(String documentreceived) {
		this.documentreceived = documentreceived;
	}

	@Override
	public String toString() {
		return "Export_bulkassigclosure [callid=" + callid + ", assignegrp=" + assignegrp + ", subgrp=" + subgrp
				+ ", assignee=" + assignee + ", notebyassignee=" + notebyassignee + ", documentreceived="
				+ documentreceived + "]";
	}

}
