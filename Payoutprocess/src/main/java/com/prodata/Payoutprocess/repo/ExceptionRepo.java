package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELEIPRUModel;
import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELELoanModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISBOAssigneeModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISBOMWModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISCncDataModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISMainDataAssigneeeModel;
import com.prodata.Payoutprocess.model.AssigneeMWPAMisTableModel;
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
import com.prodata.Payoutprocess.model.ExceptionNeedToCheckLifeasiaModel;
import com.prodata.Payoutprocess.model.MaindataMWPAModel;
import com.prodata.Payoutprocess.model.MedicalChargesNotDeductedModel;
import com.prodata.Payoutprocess.model.NeedCheckAssigneeModel;
import com.prodata.Payoutprocess.model.NeedCheckDeMWPAModel;
import com.prodata.Payoutprocess.model.ProcessConNpsExcepModel;
import com.prodata.Payoutprocess.model.ServicingPoliciesMWPAModel;
import com.prodata.Payoutprocess.model.SpoolModel;
import com.prodata.Payoutprocess.model.StampDutyNotDeductedModel;
import com.prodata.Payoutprocess.model.UploadSingleExceptionBulkModel;
import com.prodata.Payoutprocess.model.VendorModel;

@Service
public interface ExceptionRepo {
	
	List<String> exceptionFileName();
	
//	List<List> getFileWiseCount();
	
	 List<Object[]> getFileWiseCount();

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
	
	boolean uploadTOTElectronicFile(String string);

	boolean uploadAssigneeBoFile(String string);
	 
	boolean  uploadFinopsPayoutClosureMISFile(String string);
	
	boolean  uploadCordysVendorFile(String string);

	boolean  uploadNeedCheckDEFile(String string);

	boolean setlUsername(String uname);

//	void exportfc24(String startdate, String enddate,String vendname, String splname);
	int exportfc24();
	
	List<UploadSingleExceptionBulkModel> export(String startdate, String enddate, String vendname,String splname,int offset, int rownum);

	List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,String vendname,String splname);

	
	int exportcount();
	
	Boolean excuteQuery();
	
	Boolean excMwpaQuery();
	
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
	

	List<ProcessConNpsExcepModel> ProcessConNpsExcepModelfile(String startdate, String enddate,String vendname,String splname);

	List<ConfirmReqEleTdsCasesModel> ConfirmReqEleTdsCasesfile(String startdate, String enddate,String vendname,String splname);
	 
	
	List<ExceptionNeedToCheckLifeasiaModel>NeedToCheckLifeasiafile(String startdate, String enddate,String vendname,String splname);

	List<NeedCheckAssigneeModel>NeedCheckAssigneefile(String startdate, String enddate,String vendname,String splname);

	List<NeedCheckDeMWPAModel>NeedCheckDeMWPAfile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeMWPACasesMISCncDataModel>AssigneeMWPACasesMISCncfile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeMWPACasesMISMainDataAssigneeeModel>AssigneeMWPACasesMISMainDataAssigneeefile(String startdate, String enddate,String vendname,String splname);

	List<MaindataMWPAModel>AssigneeMWPACasesMISMaindataMWPAfile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeMWPACasesMISBOAssigneeModel>AssigneeMWPACasesMISBOAssigneefile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeMWPACasesMISBOMWModel>AssigneeMWPACasesMISBOMWfile(String startdate, String enddate,String vendname,String splname);

	List<AssigneeMWPAMisTableModel>AssigneeMWPAMisTablefile(String startdate, String enddate,String vendname,String splname);

	
	List<SpoolModel> spoolonedata();
    
	
	List<VendorModel> vendoronedata();

	
	

	


}
