package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.model.ExportCncFile;
import com.prodata.Payoutprocess.repo.CncFileExportRepo;

@Service
public class CncFileExportServiceImpl implements CncFileExportService {

	@Autowired
	CncFileExportRepo cncexport;

	@Override
	public List<ExportCncFile> Companyinitiated() {
		return cncexport.Companyinitiated();
	}

	@Override
	public List<ExportCncFile> SUPW(String param) {
		return cncexport.SUPW(param);
	}

	@Override
	public List<ExportCncFile> TOF() {
		return cncexport.TOF();
	}

	@Override
	public List<ExportCncFile> FLCFI() {
		return cncexport.FLCFI();
	}

	@Override
	public List<ExportCncFile> NBR() {
		return cncexport.NBR();
	}

	@Override
	public List<ExportCncFile> GroupandI_Bank() {
		return cncexport.GroupandI_Bank();
	}

	@Override
	public List<ExportCncFile> Ex_Refund() {
		return cncexport.Ex_Refund();
	}

	@Override
	public List<ExportCncFile> Legal() {
		return cncexport.Legal();
	}

	@Override
	public List<ExportCncFile> Cheq_reprocessing_revalidation() {
		return cncexport.Cheq_reprocessing_revalidation();
	}

	@Override
	public List<ExportCncFile> Other(String param) {
		return cncexport.Other(param);
	}

}
