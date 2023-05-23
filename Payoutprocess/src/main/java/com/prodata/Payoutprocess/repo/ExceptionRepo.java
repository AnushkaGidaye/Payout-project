package com.prodata.Payoutprocess.repo;

import java.util.List;


import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELEIPRUModel;
import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELELoanModel;
import com.prodata.Payoutprocess.model.BoModel;
import com.prodata.Payoutprocess.model.CPDDataModel;
import com.prodata.Payoutprocess.model.ConfiReqEmployerEmployeeModel;
import com.prodata.Payoutprocess.model.ConfirmReqEleTdsCasesModel;
import com.prodata.Payoutprocess.model.ConfirmationRequiredELECPDLNLOModel;
import com.prodata.Payoutprocess.model.EFTControlImplementedExcepLevelModel;
import com.prodata.Payoutprocess.model.ELEDataModel;
import com.prodata.Payoutprocess.model.Excep1LakhCheckClaimModel;
import com.prodata.Payoutprocess.model.Excep1LakhCheckProdataModel;
import com.prodata.Payoutprocess.model.ExceptionClaimsProdataModel;
import com.prodata.Payoutprocess.model.ExceptionDiscrepancyReporPDModel;
import com.prodata.Payoutprocess.model.ExceptionELECPDCordys;
import com.prodata.Payoutprocess.model.ExceptionELECPDModel;
import com.prodata.Payoutprocess.model.MedicalChargesNotDeductedModel;
import com.prodata.Payoutprocess.model.ProcessConNpsExcepModel;
import com.prodata.Payoutprocess.model.ServicingPoliciesMWPAModel;
import com.prodata.Payoutprocess.model.SpoolModel;
import com.prodata.Payoutprocess.model.StampDutyNotDeductedModel;
import com.prodata.Payoutprocess.model.UploadSingleExceptionBulkModel;
import com.prodata.Payoutprocess.model.VendorModel;


public interface ExceptionRepo {
	List<String> exceptionFileName();
	

	boolean uploadDisbursalSpool(String string);

	boolean upldisbursaltotfile(String string);

	boolean uplBulkExptProcessPoolCase(String string);

	boolean uplExceptionQuery(String string);

	boolean uplPayoutCollectionPrompt(String string);

	boolean uplMedicalTriggerCases(String string);

	boolean uploadNatureofRefund(String string);
	
	boolean uplBoPayType(String string);

	boolean uploadConfirmationOk(String string);
	
	boolean uploadPolicyStatus(String string);
	
	boolean uploadExceptionMasterCheckList(String string);
	
	boolean uploadExceptionDiscrepancyReport(String string,String username);

	boolean uploadExceptionMailActionFile(String string,String username);
	
	boolean uploadMailRequestReversalPRNFile(String string,String username);
	
	boolean setlUsername(String uname);

	
	
	Boolean excuteQuery();
	
	List<BoModel> Bofile(String startdate, String enddate,String vendname,String splname);

    List<CPDDataModel> CPDDDatafile(String startdate, String enddate,String vendname,String splname);

	List<ELEDataModel> ELEDDatafile(String startdate, String enddate,String vendname,String splname);

	List<ExceptionELECPDCordys> ExceptionELECPDCordysfile(String startdate, String enddate,String vendname,String splname);
	
	List<ExceptionELECPDModel> ExceptionELECPDfile(String startdate, String enddate,String vendname,String splname);
	
	List<StampDutyNotDeductedModel> StampDutyNotDeductedfile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeAttachedCPDELELoanModel> AssigneeAttachedCPDELELoanfile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeAttachedCPDELEIPRUModel> AssigneeAttachedCPDELEIPRUfile(String startdate, String enddate,String vendname,String splname);

	
	List<ConfirmationRequiredELECPDLNLOModel> ConfirmationRequiredELECPDLNLOfile(String startdate, String enddate,String vendname,String splname);
	
	List<ConfiReqEmployerEmployeeModel> ConfiReqEmployerEmployeefile(String startdate, String enddate,String vendname,String splname);
    
	List<Excep1LakhCheckClaimModel> Excep1LakhCheckClaimfile(String startdate, String enddate,String vendname,String splname);
	
	List<Excep1LakhCheckProdataModel>Excep1LakhCheckProdatafile(String startdate, String enddate,String vendname,String splname);
    
	
	List<ExceptionClaimsProdataModel>ExceptionClaimsProdatafile(String startdate, String enddate,String vendname,String splname);
	
	List<MedicalChargesNotDeductedModel>MedicalChargesNotDeductedfile(String startdate, String enddate,String vendname,String splname);


	List<ServicingPoliciesMWPAModel>ServicingPoliciesMWPAfile(String startdate, String enddate,String vendname,String splname);

	List<EFTControlImplementedExcepLevelModel> EFTcontrolimplementedExcepLevelfile(String startdate, String enddate,String vendname,String splname);
	
	List<ExceptionDiscrepancyReporPDModel> ExceptionDiscrepancyReporPDfile(String startdate, String enddate,String vendname,String splname);
	
	List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,String vendname,String splname);

	List<ProcessConNpsExcepModel> ProcessConNpsExcepModelfile(String startdate, String enddate,String vendname,String splname);

	List<ConfirmReqEleTdsCasesModel> ConfirmReqEleTdsCasesfile(String startdate, String enddate,String vendname,String splname);
	 
	
	
	List<SpoolModel> spoolonedata();
    
	
	List<VendorModel> vendoronedata();

	
	

	


}
