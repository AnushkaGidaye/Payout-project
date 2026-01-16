package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.ExRefundModel;
import com.prodata.Payoutprocess.model.ExportCncFile;

public interface CncFileExportService {

	List<ExportCncFile> Companyinitiated();

	List<ExportCncFile> SUPW(String param);

	List<ExportCncFile> TOF();

	List<ExportCncFile> FLCFI();

	List<ExportCncFile> NBR();

	List<ExportCncFile> GroupandI_Bank();

	List<ExportCncFile> Ex_Refund();
	
	List<ExRefundModel> exRefundfile(String startdate, String enddate);
	
	List<ExRefundModel> exRefund();
	
	
	List<ExRefundModel> exRefund4pm();
	

	List<ExRefundModel> exRefund6pm();
	
	List<ExRefundModel> exRefund8pm();
	


	List<ExportCncFile> Legal();

	List<ExportCncFile> Cheq_reprocessing_revalidation();

	List<ExportCncFile> Other(String param);
	
	boolean executquery();


}
