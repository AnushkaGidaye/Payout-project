package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileExportServiceT01;
import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
import com.prodata.Payoutprocess.repo.BaseFileExportRepoT01;

@Service
public class BaseFileExportServiceImplT01 implements BaseFileExportServiceT01 {

	@Autowired
	BaseFileExportRepoT01 companyinitiatedexportrepo;

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportOKCase(startdate, enddate);
		}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportDiscrepancyCase(startdate, enddate);
		}

	@Override
	public List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllData(startdate, enddate);
		}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsData(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllOneRsData(startdate, enddate);
		}

	@Override
	public List<ExportReferToIpru> refertoIpru(String startdate, String enddate) {
		return companyinitiatedexportrepo.refertoIpru(startdate, enddate);
		}

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCaseT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportOKCaseT30(startdate, enddate);
		}

	@Override
	public List<ExportPayoutFile> co_initiatedAllDataT30(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllDataT30(startdate, enddate);
		}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportT90DiscrepancyCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportT90DiscrepancyCase(startdate, enddate);
		}

	@Override
	public List<ExportReferToIpru> T30refertoIpru(String startdate, String enddate) {
		return companyinitiatedexportrepo.T30refertoIpru(startdate, enddate);
		}

	@Override
	public List<ExportPayoutFile> co_InitiatedExportT30DiscrepancyCase(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_InitiatedExportT30DiscrepancyCase(startdate, enddate);
		}

	@Override
	public List<ExportPayoutFile> co_initiatedAllOneRsDataT90(String startdate, String enddate) {
		return companyinitiatedexportrepo.co_initiatedAllOneRsDataT90(startdate, enddate);
		}


  

}
