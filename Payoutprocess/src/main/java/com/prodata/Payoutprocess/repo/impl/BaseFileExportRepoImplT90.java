package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
import com.prodata.Payoutprocess.repo.BaseFileExportRepoT90;
@Repository
public class BaseFileExportRepoImplT90 implements BaseFileExportRepoT90 {

	@Override
	public List<Export_SamplingFile> co_InitiatedExportOKCase(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Export_DiscrepancyFile> co_InitiatedExportDiscrepancyCase(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ExportPayoutFile> co_initiatedAllData(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ExportOneRsData> co_initiatedAllOneRsData(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ExportReferToIpru> refertoIpru(String startdate, String enddate) {
		// TODO Auto-generated method stub
		return null;
	}

}
