package com.prodata.Payoutprocess.Service;

import javax.servlet.http.HttpServletResponse;

import com.prodata.Payoutprocess.Controller.SummaryExportController;

public interface SummaryExportService {

    void exportExcel(HttpServletResponse response) throws Exception;

    void saveSummaryExport(

    		int openingMwpa,
    		int openingEft,
    		int openingNre,
    		int openingAssn,
    		int openingTof,
    		int openingSdMed,
    		int openingTpp,
    		int openingLegal,
    		int openingOmbudsman,
    		int openingChequeNre,

    		int freshMwpa,
    		int freshEft,
    		int freshNre,
    		int freshAssn,
    		int freshTof,
    		int freshSdMed,
    		int freshTpp,
    		int freshLegal,
    		int freshOmbudsman,
    		int freshChequeNre,

    		int grandMwpa,
    		int grandEft,
    		int grandNre,
    		int grandAssn,
    		int grandTof,
    		int grandSdMed,
    		int grandTpp,
    		int grandLegal,
    		int grandOmbudsman,
    		int grandChequeNre,

    		int identifiedMwpa,
    		int identifiedEft,
    		int identifiedNre,
    		int identifiedAssn,
    		int identifiedTof,
    		int identifiedSdMed,
    		int identifiedTpp,
    		int identifiedLegal,
    		int identifiedOmbudsman,
    		int identifiedChequeNre,

    		int okMwpa,
    		int okEft,
    		int okNre,
    		int okAssn,
    		int okTof,
    		int okSdMed,
    		int okTpp,
    		int okLegal,
    		int okOmbudsman,
    		int okChequeNre,

    		int notOkMwpa,
    		int notOkEft,
    		int notOkNre,
    		int notOkAssn,
    		int notOkTof,
    		int notOkSdMed,
    		int notOkTpp,
    		int notOkLegal,
    		int notOkOmbudsman,
    		int notOkChequeNre,

    		int closingMwpa,
    		int closingEft,
    		int closingNre,
    		int closingAssn,
    		int closingTof,
    		int closingSdMed,
    		int closingTpp,
    		int closingLegal,
    		int closingOmbudsman,
    		int closingChequeNre,
    		
    		int openingTotal,
    		int freshTotal,
    		int grandTotal,
    		int identifiedTotal,
    		int okTotal,
    		int notOkTotal,
    		int closingTotal


    		);
    
    void saveHeaderData(
            String action1,
            String action2,
            String action3,
            String action4,
            String action5,
            String action6,
            String action7);
	void saveSummaryExport(SummaryExportController bean);

}