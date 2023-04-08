package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.ExportBoSru;
import com.prodata.Payoutprocess.model.ExportFC24;
import com.prodata.Payoutprocess.model.Export_Re1authentication;
import com.prodata.Payoutprocess.model.Export_SE06;
import com.prodata.Payoutprocess.model.Export_StopPayment;
import com.prodata.Payoutprocess.model.Export_Unclaim;
import com.prodata.Payoutprocess.model.ExportBulkAssignClosure;
import com.prodata.Payoutprocess.model.ExportBulkAssignCreation;
import com.prodata.Payoutprocess.model.Export_srufile;

public interface SruExportService {

	List<Export_srufile> srufile(String startdate, String enddate);

	List<Export_srufile> dePool();

	List<Export_srufile> reOnePool();

	List<Export_srufile> discrepancyPool();

	List<Export_srufile> okToProcess();

	List<Export_srufile> partialOk();

	List<Export_srufile> needToBeCheck();

	List<Export_srufile> stopPayment();

	List<Export_srufile> unclaim();

	List<Export_srufile> paymentCreation();

	List<Export_srufile> bulkAssignment();

	List<ExportFC24> paymentcreation(String startdate, String enddate);

	List<Export_SE06> paymentauthorization(String startdate, String enddate);

	List<ExportBulkAssignCreation> blukassignmentcreation(String startdate, String enddate);

	List<ExportBulkAssignClosure> blukassignmentclosure(String startdate, String enddate);

	List<Export_Re1authentication> re1exportfile(String startdate, String enddate);

	List<Export_StopPayment> stopPayment(String startdate, String enddate);

	List<Export_Unclaim> unclaimPayment(String startdate, String enddate);

	List<ExportBoSru> boformatexport();

}
