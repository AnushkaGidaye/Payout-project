package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.BoDuplicateExport;
import com.prodata.Payoutprocess.model.BulkCallClosure;
import com.prodata.Payoutprocess.model.ExportTOFMainOutput;
import com.prodata.Payoutprocess.model.ExportTOFPaymentAuthorization;
import com.prodata.Payoutprocess.model.ExportTOFPaymentCreation;
import com.prodata.Payoutprocess.model.Export_bulkassigclosure;
import com.prodata.Payoutprocess.model.Export_bulkassigcreation;
import com.prodata.Payoutprocess.model.NameMatchReport;
import com.prodata.Payoutprocess.model.NameMismatchReport;
import com.prodata.Payoutprocess.model.TioReportModel;
import com.prodata.Payoutprocess.model.TofHoldModel;
import com.prodata.Payoutprocess.model.TofModel;
import com.prodata.Payoutprocess.model.TofMwpaExport;
import com.prodata.Payoutprocess.model.TofPaymentReversal;
import com.prodata.Payoutprocess.model.TofRecieptingContractNo;
import com.prodata.Payoutprocess.model.TofRecieptingExport;
import com.prodata.Payoutprocess.model.TofStopPayment;
import com.prodata.Payoutprocess.model.TofUnclaimamtmodel;
import com.prodata.Payoutprocess.repo.TOFExportRepo;

@Service
public class TOFExportImpl implements TOFExportService {

	@Autowired
	TOFExportRepo tofexportrepo;

	@Override
	public List<ExportTOFPaymentAuthorization> paymentauthorization(String startdate, String enddate) {
		return tofexportrepo.paymentauthorization(startdate, enddate);

	}

	@Override
	public List<ExportTOFPaymentCreation> paymentcreation(String startdate, String enddate) {
		return tofexportrepo.paymentcreation(startdate, enddate);
	}

	@Override
	public List<Export_bulkassigcreation> blukassignmentcreation(String startdate, String enddate) {
		return tofexportrepo.blukassignmentcreation(startdate, enddate);

	}

	@Override
	public List<Export_bulkassigclosure> blukassignmentclosure(String startdate, String enddate) {
		return tofexportrepo.blukassignmentclosure(startdate, enddate);
	}

	@Override
	public List<ExportTOFMainOutput> tofmainoutput(String startdate, String enddate) {
		return tofexportrepo.tofmainoutput(startdate, enddate);

	}

	@Override
	public List<NameMatchReport> tofnamematchoutput(String startdate, String enddate) {
		return tofexportrepo.tofnamematchoutput(startdate, enddate);

		}

	@Override
	public List<NameMismatchReport> tofnamemismatchoutput(String startdate, String enddate) {
		return tofexportrepo.tofnamemismatchoutput(startdate, enddate);

	}

	@Override
	public List<TofRecieptingExport> tofrecipt(String startdate, String enddate) {
		return tofexportrepo.tofrecipt(startdate, enddate);

	}

	@Override
	public List<BoDuplicateExport> exportBoDuplicate() {
		return tofexportrepo.exportBoDuplicate();

	}

	@Override
	public List<TofRecieptingContractNo> tofcontractrecipt(String startdate, String enddate) {
		return tofexportrepo.tofcontractrecipt(startdate, enddate);

		}

	@Override
	public List<BulkCallClosure> bulkcallclosure(String startdate, String enddate) {
		return tofexportrepo.bulkcallclosure(startdate, enddate);

	}

	@Override
	public List<TofStopPayment> stoppayment(String startdate, String enddate) {
		return tofexportrepo.stoppayment(startdate, enddate);
	
	}

	@Override
	public List<TofUnclaimamtmodel> uncalimamtof(String startdate, String enddate) {
		return tofexportrepo.uncalimamtof(startdate, enddate);

	}

	@Override
	public List<TofUnclaimamtmodel> scwftof(String startdate, String enddate) {
		return tofexportrepo.scwftof(startdate, enddate);

	}

	@Override
	public List<TofUnclaimamtmodel> staleprntof(String startdate, String enddate) {
		return tofexportrepo.staleprntof(startdate, enddate);

	}

	@Override
	public List<TofMwpaExport> Mwpa(String startdate, String enddate) {
		return tofexportrepo.Mwpa(startdate, enddate);

		}

	@Override
	public List<TofPaymentReversal> paymentreversal(String startdate, String enddate) {
		return tofexportrepo.paymentreversal(startdate, enddate);

		}

	@Override
	public List<TofModel> tofMasterExport(String startdate, String enddate) {
		return tofexportrepo.tofMasterExport(startdate, enddate);
	}

	@Override
	public List<TioReportModel> toftioExport(String startdate, String enddate) {
		return tofexportrepo.tofTioExport(startdate, enddate);
	}

	@Override
	public List<TofModel> tofDPTExport(String startdate, String enddate) {
		return tofexportrepo.tofDPTExport(startdate, enddate);		
		
	}

	@Override
	public List<TofModel> tofFreshExport(String startdate, String enddate) {
		
		return tofexportrepo.tofFreshExport(startdate, enddate);
	}

	@Override
	public List<TofModel> tofRenewalExport(String startdate, String enddate) {
		
		return tofexportrepo.tofRenvExport(startdate, enddate);
	}

	@Override
	public List<TofHoldModel> tofHoldExport(String startdate, String enddate) {
		
		return tofexportrepo.tofHoldDataExport(startdate, enddate);
	}

	@Override
	public List<TofHoldModel> tofHoldDORExport(String startdate, String enddate) {
		
		return tofexportrepo.tofHoldDORExport(startdate, enddate);
	}

	@Override
	public List<TofHoldModel> tofHoldHoldExport(String startdate, String enddate) {
		
		return tofexportrepo.tofHoldHoldExport(startdate, enddate);
	}

	@Override
	public List<TofHoldModel> tofHoldPanUpExport(String startdate, String enddate) {
		
		return tofexportrepo.tofHoldPanUpdExport(startdate, enddate);
	}

	@Override
	public List<TofHoldModel> tofHoldSurreExport(String startdate, String enddate) {
		
		return tofexportrepo.tofHoldsurrExport(startdate, enddate);
	}

}
