package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.prodata.Payoutprocess.model.Export_BulkCallCreation;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_MandateAttachFile;
import com.prodata.Payoutprocess.model.ExportFC24;
import com.prodata.Payoutprocess.model.ExportHoldBifurcation;
import com.prodata.Payoutprocess.model.ExportIBankManual;
import com.prodata.Payoutprocess.model.ExportMandateVerification;
import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.ExportSummaryBaseFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile_Second;
import com.prodata.Payoutprocess.model.Export_re1uplcordy;
import com.prodata.Payoutprocess.model.ExportcallClosure;
import com.prodata.Payoutprocess.model.ReferToRepatModel;

public interface BaseFileExportRepo {

	List<ExportPayoutFile> exportpayoutfile(String startdate, String enddate);

	List<ExportFC24> paymandateatt(String startdate, String enddate, int offset, int rownum);

	int exportfc24();

	List<Export_BulkCallCreation> exportbulkcall(String startdate, String enddate, int offset, int rownum);

	int exportcount();

	List<ExportMandateVerification> mandateverification(String startdate, String enddate, HttpSession s);

	List<Export_re1uplcordy> Re1uplcordy(String startdate, String enddate);

	List<ExportIBankManual> ibankmanual(String startdate, String enddate);

	List<ExportHoldBifurcation> holdbifurcation(String startdate, String enddate);

	List<ExportSummaryBaseFile> summaryformat(String startdate, String enddate);

	List<Export_SamplingFile> productivityOkCases(String startdate, String enddate);

	List<Export_SamplingFile> productivityDiscrepancyCases(String startdate, String enddate);

	List<Export_SamplingFile_Second> samplingConsoReport(String startdate, String enddate);

	List<ReferToRepatModel> referToRepat(String startdate, String enddate);

	// =================================================================================================================================

	List<Export_SamplingFile> okToProcessStatusFile();

	List<Export_SamplingFile> CheckingOkCases();

	List<Export_SamplingFile> CheckingDiscrepancyCases();

	List<Export_SamplingFile> partialOkStatusFile();

	List<Export_SamplingFile> partialOkPendingStatusFile();

	List<Export_SamplingFile> needToBeCheckStatusFile();

	List<Export_SamplingFile> needToBeCheckPendingStatusFile();

	List<Export_SamplingFile> oneRsNotDoneStatusFile();

	List<Export_SamplingFile> noMandate();

	List<Export_SamplingFile> discrepancyCaseStatusFile();

	List<Export_SamplingFile> SamplingConsoReport();

	// =================================================================================================================================

	List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate);

	List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate);

	List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate);
	
	List<ExportOneRsData> co_initiatedOneRsData(String startdate, String enddate);

	List<Export_SamplingFile> co_Initiated_EpmExportOkCase(String startdate, String enddate);

	List<Export_SamplingFile> co_Initiated_EpmExportDiscrepancyCase(String startdate, String enddate);
	
	List<ExportPayoutFile> co_Initiated_EpmExportConsoT01 (String startdate, String enddate);
	
	List<ExportOneRsData> co_initiatedOneRsDataT01(String startdate, String enddate);

	List<Export_SamplingFile> okToProcessStatusFileT04();

	List<Export_SamplingFile> CheckingOkCasesT04();

	List<Export_SamplingFile> CheckingDiscrepancyCasesT04();

	List<Export_SamplingFile> partialOkStatusFileT04();

	List<Export_SamplingFile> partialOkPendingStatusFileT04();

	List<Export_SamplingFile> needToBeCheckStatusFileT04();

	List<Export_SamplingFile> needToBeCheckPendingStatusFileT04();

	List<Export_SamplingFile> oneRsNotDoneStatusFileT04();

	List<Export_SamplingFile> discrepancyCaseStatusFileT04();

	List<Export_SamplingFile> noMandateT04();

	List<Export_SamplingFile> SamplingConsoReportT04();

	List<Export_MandateAttachFile> MandateAttached(String startdate, String enddate);

	List<Export_SamplingFile> MandateDetachedReport(String startdate, String enddate);

	List<Export_SamplingFile> referToIpruT04();

	List<ExportReferToIpru> refertoIpru(String startdate, String enddate);

	List<ExportcallClosure> BulkCallCreationReport(String startdate, String enddate);

	List<Export_MandateAttachFile> MandateAttachedT180(String startdate, String enddate);

	List<Export_SamplingFile> dataEntryStatusFile();

	List<Export_SamplingFile> dataEntryPendingStatusFile();

	List<Export_SamplingFile> DiscrepancyStatusReport(String startdate, String enddate);

	List<Export_SamplingFile> co_InitiatedMISSummary(String startdate, String enddate);

	List<Export_SamplingFile> co_InitiatedExportOKCaseT30(String startdate, String enddate);

	List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCaseT30(String startdate, String enddate);

	List<ExportPayoutFile> co_initiatedAllDataT30(String startdate, String enddate);

	List<ExportOneRsData> co_initiatedAllOneRsDataT30(String startdate, String enddate);

	List<ExportReferToIpru> refertoIpruT30(String startdate, String enddate);

	List<Export_MandateAttachFile> MandateAttachedT190(String startdate, String enddate);

	List<Export_SamplingFile> MandateDetachedReportT90(String startdate, String enddate);

	List<Export_SamplingFile_Second> samplingMonthlyConsoReport(String startdate, String enddate);
	

}
