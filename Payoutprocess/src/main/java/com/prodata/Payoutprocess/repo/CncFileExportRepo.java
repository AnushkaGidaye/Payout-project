package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.BankRejectionCasesConsoModel;
import com.prodata.Payoutprocess.model.ExRefundModel;
import com.prodata.Payoutprocess.model.ExportCncFile;

public interface CncFileExportRepo {

	List<ExportCncFile> Companyinitiated();

	List<ExportCncFile> SUPW(String param);

	List<ExportCncFile> TOF();

	List<ExportCncFile> FLCFI();

	List<ExportCncFile> NBR();

	List<ExportCncFile> GroupandI_Bank();

	List<ExportCncFile> Ex_Refund();
	
	List<ExRefundModel> exRefundfile(String startdate, String enddate);

	List<ExRefundModel> exRefundfile();
	
	List<ExRefundModel> exRefund4pmfile();
	
	List<ExRefundModel> exRefund6pmfile();
	
	List<ExRefundModel> exRefund8pmfile();


	List<ExportCncFile> Legal();

	List<ExportCncFile> Cheq_reprocessing_revalidation();

	List<ExportCncFile> Other(String param);
	
	
}
