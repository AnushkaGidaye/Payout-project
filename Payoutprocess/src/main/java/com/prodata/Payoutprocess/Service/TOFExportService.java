package com.prodata.Payoutprocess.Service;

import java.util.List;

import org.springframework.stereotype.Service;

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

@Service
public interface TOFExportService {

	List<ExportTOFPaymentAuthorization> paymentauthorization(String enddate, String enddate2);

	List<ExportTOFPaymentCreation> paymentcreation(String startdate, String enddate);

	List<Export_bulkassigcreation> blukassignmentcreation(String startdate, String enddate);

	List<Export_bulkassigclosure> blukassignmentclosure(String startdate, String enddate);

	List<ExportTOFMainOutput> tofmainoutput(String startdate, String enddate);

	List<NameMatchReport> tofnamematchoutput(String startdate, String enddate);

	List<NameMismatchReport> tofnamemismatchoutput(String startdate, String enddate);

	List<TofRecieptingExport> tofrecipt(String startdate, String enddate);

	List<BoDuplicateExport> exportBoDuplicate();

	List<TofRecieptingContractNo> tofcontractrecipt(String startdate, String enddate);

	List<BulkCallClosure> bulkcallclosure(String startdate, String enddate);

	List<TofStopPayment> stoppayment(String startdate, String enddate);


	List<TofUnclaimamtmodel> uncalimamtof(String startdate, String enddate);

	List<TofUnclaimamtmodel> scwftof(String startdate, String enddate);

	List<TofUnclaimamtmodel> staleprntof(String startdate, String enddate);

	List<TofMwpaExport> Mwpa(String startdate, String enddate);

	List<TofPaymentReversal> paymentreversal(String startdate, String enddate);
	
	List<TofModel> tofMasterExport(String startdate, String enddate);
	
	List<TioReportModel> toftioExport(String startdate, String enddate);
	
	List<TofModel> tofDPTExport(String startdate, String enddate);


	List<TofModel> tofFreshExport(String startdate, String enddate);
	
	List<TofModel> tofRenewalExport(String startdate, String enddate);
	
	List<TofHoldModel> tofHoldExport(String startdate, String enddate);
	
	List<TofHoldModel> tofHoldDORExport(String startdate, String enddate);

	List<TofHoldModel> tofHoldHoldExport(String startdate, String enddate);

	List<TofHoldModel> tofHoldPanUpExport(String startdate, String enddate);

	List<TofHoldModel> tofHoldSurreExport(String startdate, String enddate);









}
