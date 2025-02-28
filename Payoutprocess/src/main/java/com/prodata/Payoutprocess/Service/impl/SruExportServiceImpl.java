package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SruExportService;
import com.prodata.Payoutprocess.model.ExportFC24;
import com.prodata.Payoutprocess.model.ExportSruMasterfile;
import com.prodata.Payoutprocess.model.Export_BoSru;
import com.prodata.Payoutprocess.model.Export_BulkAssignClosure;
import com.prodata.Payoutprocess.model.Export_BulkAssignCreation;
import com.prodata.Payoutprocess.model.Export_Re1authentication;
import com.prodata.Payoutprocess.model.Export_SE06;
import com.prodata.Payoutprocess.model.Export_StopPayment;
import com.prodata.Payoutprocess.model.Export_Unclaim;
import com.prodata.Payoutprocess.model.Export_srufile;
import com.prodata.Payoutprocess.repo.SruExportRepo;

@Service
public class SruExportServiceImpl implements SruExportService {

	@Autowired
	SruExportRepo assignmentrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<ExportSruMasterfile> srufile(String startdate, String enddate) {
		return assignmentrepo.srufile(startdate, enddate);
	}

	
	@Override
	public List<ExportSruMasterfile> srufileCallClosed(String startdate, String enddate) {
		return assignmentrepo.srufileCallClosed(startdate, enddate);
		}
	@Override
	public List<ExportFC24> paymentcreation(String startdate, String enddate) {
		return assignmentrepo.paymentcreation(startdate, enddate);
	}

	@Override
	public List<Export_SE06> paymentauthorization(String startdate, String enddate) {
		return assignmentrepo.paymentauthorization(startdate, enddate);
	}

	@Override
	public List<Export_BulkAssignCreation> blukassignmentcreation(String startdate, String enddate) {
		return assignmentrepo.blukassignmentcreation(startdate, enddate);
	}

	@Override
	public List<Export_BulkAssignClosure> blukassignmentclosure(String startdate, String enddate) {
		return assignmentrepo.blukassignmentclosure(startdate, enddate);
	}

	@Override
	public List<Export_Re1authentication> re1exportfile() {
		return assignmentrepo.re1exportfile();
	}

	@Override
	public List<Export_BoSru> boformatexport() {
		return assignmentrepo.boformatexport();
	}

	@Override
	public List<Export_StopPayment> stopPayment(String startdate, String enddate) {
		return assignmentrepo.stopPayment(startdate, enddate);
	}

	@Override
	public List<Export_Unclaim> unclaimPayment(String startdate, String enddate) {
		return assignmentrepo.unclaimPayment(startdate, enddate);
	}

	@Override
	public List<Export_srufile> dePool() {
		return assignmentrepo.dePool();
	}

	@Override
	public List<Export_srufile> reOnePool() {
		return assignmentrepo.reOnePool();
	}

	@Override
	public List<Export_srufile> discrepancyPool() {
		return assignmentrepo.discrepancyPool();
	}

	@Override
	public List<Export_srufile> okToProcess() {
		return assignmentrepo.okToProcess();
	}

	@Override
	public List<Export_srufile> partialOk() {
		return assignmentrepo.partialOk();
	}

	@Override
	public List<Export_srufile> stopPayment() {
		return assignmentrepo.stopPayment();
	}

	@Override
	public List<Export_srufile> unclaim() {
		return assignmentrepo.unclaim();
	}

	@Override
	public List<Export_srufile> paymentCreation() {
		return assignmentrepo.paymentCreation();
	}

	@Override
	public List<Export_srufile> bulkAssignment() {
		return assignmentrepo.bulkAssignment();
	}

	@Override
	public List<Export_srufile> needToBeCheck() {
		return assignmentrepo.needToBeCheck();
	}

	

}
