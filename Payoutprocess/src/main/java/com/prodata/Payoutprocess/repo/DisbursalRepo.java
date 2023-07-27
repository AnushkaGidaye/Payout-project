package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BankRejectionCasesConsoModel;
import com.prodata.Payoutprocess.model.BankRejectionCasesModel;
import com.prodata.Payoutprocess.model.BankRejectionReversalModel;
import com.prodata.Payoutprocess.model.BaseFileModel;
import com.prodata.Payoutprocess.model.ElectronicPaymentDataModel;
import com.prodata.Payoutprocess.model.ExceptionSamplingReversalModel;
import com.prodata.Payoutprocess.model.IBANKModel;
import com.prodata.Payoutprocess.model.NEFT_DC_ECS_MasterConsoModel;
import com.prodata.Payoutprocess.model.NotepadModel;
import com.prodata.Payoutprocess.model.TotElectronicMonthModel;
import com.prodata.Payoutprocess.model.TotElectronicPaymentDataModel;
import com.prodata.Payoutprocess.model.WebReversalMasterModel;


@Service
public interface DisbursalRepo {

	List<String> disbursalFileName();

	boolean uploadDisbursalSpool(String string);

	boolean upldisbursaltotfile(String string, String username);


	boolean uplBankRejectionFile(String string);

	boolean uplCancellationFile(String string);

	boolean uplInstrumentalIssuedReportFile(String string);

	boolean uplExcelNotepadFile(String string);

	boolean uploadWebReversalMaster(String string);

	boolean uploadNatureofRefund(String string);

	List<BankRejectionCasesConsoModel> bankRejectionCasesConsofile(String startdate, String enddate);

	List<BankRejectionCasesModel> bankRejectionCasesfile(String startdate, String enddate);

	List<ElectronicPaymentDataModel> electronicPaymentDatafile(String startdate, String enddate);

	List<IBANKModel> IBANKfile(String startdate, String enddate, String disdate);

	List<NEFT_DC_ECS_MasterConsoModel> nEFTDCECSMasterConsofile(String startdate, String enddate);

	List<TotElectronicMonthModel> totElectronicMonthfile(String startdate, String enddate);

	List<TotElectronicPaymentDataModel> totElectronicPaymentDatafile(String startdate, String enddate);

	List<WebReversalMasterModel> webReversalfile(String startdate, String enddate);

	List<NotepadModel> notepadfile(String startdate, String enddate);

	List<BankRejectionReversalModel> bankRejectionReversalFile(String startdate, String enddate, String revdate);

	List<ExceptionSamplingReversalModel> exceptionsamplingreversalfile(String startdate, String enddate,
			String revdate);

	List<BaseFileModel> workingbasefile();

	boolean exeQuery();

	List<BaseFileModel> fetchData(String policyNo, String reqno, String utrNo);


}
