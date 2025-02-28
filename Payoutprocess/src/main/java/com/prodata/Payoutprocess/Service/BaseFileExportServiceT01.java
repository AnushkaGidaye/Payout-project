package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;

public interface BaseFileExportServiceT01 {

	List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate);

	List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate);

	List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate);

	List<ExportOneRsData> co_initiatedAllOneRsData(String startdate, String enddate);

	List<ExportReferToIpru> refertoIpru(String startdate, String enddate);

	List<Export_SamplingFile> co_InitiatedExportOKCaseT30(String startdate, String enddate);

	List<ExportPayoutFile> co_initiatedAllDataT30(String startdate, String enddate);

	List<Export_DiscrepancyFile> co_InitiatedExportT90DiscrepancyCase(String startdate, String enddate);

	List<ExportReferToIpru> T30refertoIpru(String startdate, String enddate);

	List<ExportPayoutFile> co_InitiatedExportT30DiscrepancyCase(String startdate, String enddate);

	List<ExportPayoutFile> co_initiatedAllOneRsDataT90(String startdate, String enddate);

 
}
