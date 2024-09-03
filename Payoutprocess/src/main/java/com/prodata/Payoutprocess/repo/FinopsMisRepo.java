package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.FinopsPayoutMisModel;

@Component
public interface FinopsMisRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFile();
	
    boolean executquery();
    
    List<FinopsPayoutMisModel> finopsMis();
    
    List<FinopsPayoutMisModel> finopsBodMis();
    
    List<FinopsPayoutMisModel> finopsCallClose();
    
    List<FinopsPayoutMisModel> finopsSPCMis();
    
    List<FinopsPayoutMisModel> finopsCSUMis();
    
//    List<FinopsPayoutMisModel> finopsMis(String startdate, String enddate);
    
    List<FinopsPayoutMisModel> MisPivotIcIp (String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisRegIciCount (String regulatoryTAT);

   
    


    
    List<FinopsPayoutMisModel> MisRegPenRemIcCACHCount(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisRegPenRemIcPDCHCount(String regulatoryTAT);
    

    
    List<FinopsPayoutMisModel> MisRegPenRemOthDGCLCount(String regulatoryTAT);


    List<FinopsPayoutMisModel> MisRegPenRemOthPDMUCount(String regulatoryTAT);
    

    List<FinopsPayoutMisModel> MisRegPenRemOthPDCHCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisRegPenRemOthCACHCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisNonRegPenRemOthCACHCount(String regulatoryTAT);

    

    List<FinopsPayoutMisModel> MisRegPenRemOthCAMUCount(String regulatoryTAT);
    


    List<FinopsPayoutMisModel> MisRegPenRemOthIPRUCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisRegPenRemOthDaCount(String regulatoryTAT);


    List<FinopsPayoutMisModel> MisRegPenRemIcIPRUCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisRegPenRemIcDaCount(String regulatoryTAT);





    List<FinopsPayoutMisModel> MisRegOthCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegOth (String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisNonRegiciCount(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotNonRegIc (String regulatoryTAT);
    

    List<FinopsPayoutMisModel> MisPivotNonRegOthCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotNonRegOthList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemIcList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotReasonPenRemIcList(String regulatoryTAT);
    

    
    List<FinopsPayoutMisModel> MisPivotRegPenRemIcPDCHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemIcDGCLList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcDGCLList(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotRegPenRemOthPDMUList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemOthPDCHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemOthDGCLList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemOthCACHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthCACHList(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotRegPenRemOthCAMUList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemIcCAMUList(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcCAMUList(String regulatoryTAT);




    
	List<FinopsPayoutMisModel> MisRegPenRemIcPDMUCount(String regulatoryTAT);
	
    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcCAMUList(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcCACHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotNonRegPenReasonIcCACHList(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcPDCHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcDGCLList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcIPRUList(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcDataList(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonIcDAList(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthPDMUList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthPDCHList(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthDGCLList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthCACHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthCAMUList(String regulatoryTAT);
    
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthIPRUList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotRegPenReasonOthDaList(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisNonRegPenRemIcPDCHCount(String regulatoryTAT);
    
    
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcPDCHList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisNonRegPenRemIcIPRUCount(String regulatoryTAT);

    
    
    List<FinopsPayoutMisModel> MisNonRegPenRemIcDaCount(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcIPRUList(String regulatoryTAT);


    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcDaList(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisPivotRegPenRemOthIPRUList(String regulatoryTAT);
	
	
	List<FinopsPayoutMisModel> MisPivotRegPenRemOthDaList(String regulatoryTAT);

	
	List<FinopsPayoutMisModel> MisPivotRegPenRemIcIPRUList(String regulatoryTAT);
	
	List<FinopsPayoutMisModel> MisPivotRegPenRemIcDaList(String regulatoryTAT);


	
	
    List<FinopsPayoutMisModel> MisNonRegPenRemIcCACHCount(String regulatoryTAT);

    
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcCACHList(String regulatoryTAT);
    
    
    List<FinopsPayoutMisModel> MisPivotRegPenRemIcCACHList(String regulatoryTAT);
    
    
	List<FinopsPayoutMisModel> MisNonRegPenRemIcPDMUCount(String regulatoryTAT);
	
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemIcList(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisPivotNonRegPenReasIcList(String regulatoryTAT);



    List<FinopsPayoutMisModel> MisNonRegPenRemOthIPRUCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisNonRegPenRemOthDaCount(String regulatoryTAT);

    
	List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthIPRUList(String regulatoryTAT);
	
	List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthDaList(String regulatoryTAT);

	
    List<FinopsPayoutMisModel> MisNonRegPenRemOthCAMUCount(String regulatoryTAT);
    
    List<FinopsPayoutMisModel> MisNonPivotRegPenRemOthCAMUList(String regulatoryTAT);

    List<FinopsPayoutMisModel> MisNonRegPenRemOthPDCHCount(String regulatoryTAT);
    
    
    List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthPDCHList(String regulatoryTAT);
    
         List<FinopsPayoutMisModel> MisPivotNonRegPenRemOthCAMUList(String regulatoryTAT);

         List<FinopsPayoutMisModel> MisNonRegPenRemOthPDMUCount(String regulatoryTAT);


         List<FinopsPayoutMisModel> MisNonRegPenRemOthPDMUList(String regulatoryTAT);

	
         List<FinopsPayoutMisModel> MisNonRegPenRemOthDGCLCount(String regulatoryTAT);

         List<FinopsPayoutMisModel> MisNonRegPenRemOthDGCLList(String regulatoryTAT);
         

         List<FinopsPayoutMisModel> MisPivotNonRegPenReasonIcPDCHList(String regulatoryTAT);
         
         
         List<FinopsPayoutMisModel> MisNonRegPenReasonIcDGCLCount(String regulatoryTAT);

		List<FinopsPayoutMisModel> MisRegPenRemIcDGCLCount(String regulatoryTAT);
		
		List<FinopsPayoutMisModel> MisNonRegPenRemIcDGCLCount(String regulatoryTAT);

		
	    List<FinopsPayoutMisModel> MisNonRegPenReasonIcDGCLList(String regulatoryTAT);
	    
	    List<FinopsPayoutMisModel> MisRegPenRemIcCAMUCount(String regulatoryTAT);
	    
	    List<FinopsPayoutMisModel> MisNonRegPenRemIcCAMUCount(String regulatoryTAT);
	    
	    List<FinopsPayoutMisModel> MisPivotNonRegPenResIcCAMUList(String regulatoryTAT);

	    List<FinopsPayoutMisModel> MisPivotNonRegPenResIcIPRUList(String regulatoryTAT);
	    
	    
	    List<FinopsPayoutMisModel> holdIcCount();
	    
	    List<FinopsPayoutMisModel> holdOthCount();

	    
	    List<FinopsPayoutMisModel> holdIcList();
	    
	    List<FinopsPayoutMisModel> holdOthList();
	    
	    List<FinopsPayoutMisModel> bodMisPdmuCount();
	    
	    List<FinopsPayoutMisModel> bodMisPdmuList();
	    
	    List<FinopsPayoutMisModel> bodMisPdcCount();
	    
	    List<FinopsPayoutMisModel> bodMisPdcList();
	    
        List<FinopsPayoutMisModel> bodMisPdMUSubRem();
	 
        List<FinopsPayoutMisModel> bodMisPdCheSubRem();
	 
        List<FinopsPayoutMisModel> bodMisAllOwnerSubtype();

	    List<FinopsPayoutMisModel> bodSPCMisSub();
	 
	    List<FinopsPayoutMisModel>  csuMisSub();

















    
    











    

}
