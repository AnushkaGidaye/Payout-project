package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.SummaryExportService;
import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/SummaryExport")
public class SummaryExportController {

    @Autowired
    private SummaryExportService summaryExportService;

    @GetMapping("/SummaryExportPage")
    public String SummaryExportPage() {

        System.out.println("Summary Export Controller Hit");

        return "SummaryExportPage";
    }

    @GetMapping("/EditTable")
    public String editTable() {

        System.out.println("Edit Table Controller Hit");

        return "editTable";
    }

    @GetMapping("/TOFControl")
    public String tofControl() {

        System.out.println("TOF Control Page Opened");

        return "TOFControl";
    }

    @GetMapping("/D1D2Control")
    public String d1d2Control() {

        System.out.println("D1 D2 Control Page Opened");

        return "D1D2Control";
    }

    @PostMapping("/saveTatSummary")
    public String saveTatSummary(
            @RequestParam("grandTotal") int grandTotal,
            HttpSession session) {

        session.setAttribute("grandTotal", grandTotal);

        return "redirect:/SummaryExport/SummaryExportPage";
    }

    @PostMapping("/saveTOFControl")
    public String saveTOFControl(
            @RequestParam("totalCases") int totalCases,
            @RequestParam("tofDone") int tofDone,
            @RequestParam("pending") int pending,
            @RequestParam("callClosed") int callClosed,
            HttpSession session) {

        session.setAttribute("totalCases", totalCases);
        session.setAttribute("tofDone", tofDone);
        session.setAttribute("pending", pending);
        session.setAttribute("callClosed", callClosed);

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    @PostMapping("/saveD1D2Control")
    public String saveD1D2Control(
            @RequestParam("d1Count") int d1Count,
            @RequestParam("d2Count") int d2Count,
            @RequestParam("totalCount") int totalCount,
            HttpSession session) {

        session.setAttribute("d1Count", d1Count);
        session.setAttribute("d2Count", d2Count);
        session.setAttribute("totalCount", totalCount);

        return "redirect:/SummaryExport/SummaryExportPage";
    }

    @GetMapping("/IPRUFollowUp")
    public String ipruFollowUp() {

        return "IPRUFollowUp";
    }

    @PostMapping("/saveIPRUFollowUp")
    public String saveIPRUFollowUp(
            @RequestParam("sameDay") int sameDay,
            @RequestParam("lessThan3") int lessThan3,
            @RequestParam("greaterThan3") int greaterThan3,
            HttpSession session) {

        session.setAttribute("sameDay", sameDay);
        session.setAttribute("lessThan3", lessThan3);
        session.setAttribute("greaterThan3", greaterThan3);

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    
    @GetMapping("/EODPendingStatus")
    public String eodPendingStatus() {

        return "EODPendingStatus";
    }

    @PostMapping("/saveEODPendingStatus")
    public String saveEODPendingStatus(
            @RequestParam("rddTotal") int rddTotal,
            @RequestParam("pendingEodTotal") int pendingEodTotal,
            HttpSession session) {

        session.setAttribute("rddTotal", rddTotal);
        session.setAttribute("pendingEodTotal", pendingEodTotal);

        return "redirect:/SummaryExport/SummaryExportPage";
    }

    @GetMapping("/ExportFile")
    public void exportFile(HttpServletResponse response) throws Exception {

        System.out.println("===== EXPORT START =====");

        summaryExportService.exportExcel(response);

        System.out.println("===== EXPORT END =====");
    }
    
       
    @PostMapping("/saveSummaryExport")
    public String saveSummaryExport(
    		
    		

            // Opening Balance
            @RequestParam("openingMwpa") int openingMwpa,
            @RequestParam("openingEft") int openingEft,
            @RequestParam("openingNre") int openingNre,
            @RequestParam("openingAssn") int openingAssn,
            @RequestParam("openingTof") int openingTof,
            @RequestParam("openingSdMed") int openingSdMed,
            @RequestParam("openingTpp") int openingTpp,
            @RequestParam("openingLegal") int openingLegal,
            @RequestParam("openingOmbudsman") int openingOmbudsman,
            @RequestParam("openingChequeNre") int openingChequeNre,
            @RequestParam("openingTotal") int openingTotal,


            // Fresh Cases
            @RequestParam("freshMwpa") int freshMwpa,
            @RequestParam("freshEft") int freshEft,
            @RequestParam("freshNre") int freshNre,
            @RequestParam("freshAssn") int freshAssn,
            @RequestParam("freshTof") int freshTof,
            @RequestParam("freshSdMed") int freshSdMed,
            @RequestParam("freshTpp") int freshTpp,
            @RequestParam("freshLegal") int freshLegal,
            @RequestParam("freshOmbudsman") int freshOmbudsman,
            @RequestParam("freshChequeNre") int freshChequeNre,
            @RequestParam("freshTotal") int freshTotal,


            // Grand Total
            @RequestParam("grandMwpa") int grandMwpa,
            @RequestParam("grandEft") int grandEft,
            @RequestParam("grandNre") int grandNre,
            @RequestParam("grandAssn") int grandAssn,
            @RequestParam("grandTof") int grandTof,
            @RequestParam("grandSdMed") int grandSdMed,
            @RequestParam("grandTpp") int grandTpp,
            @RequestParam("grandLegal") int grandLegal,
            @RequestParam("grandOmbudsman") int grandOmbudsman,
            @RequestParam("grandChequeNre") int grandChequeNre,
            @RequestParam("grandTotal") int grandTotal,


            // Identified
            @RequestParam("identifiedMwpa") int identifiedMwpa,
            @RequestParam("identifiedEft") int identifiedEft,
            @RequestParam("identifiedNre") int identifiedNre,
            @RequestParam("identifiedAssn") int identifiedAssn,
            @RequestParam("identifiedTof") int identifiedTof,
            @RequestParam("identifiedSdMed") int identifiedSdMed,
            @RequestParam("identifiedTpp") int identifiedTpp,
            @RequestParam("identifiedLegal") int identifiedLegal,
            @RequestParam("identifiedOmbudsman") int identifiedOmbudsman,
            @RequestParam("identifiedChequeNre") int identifiedChequeNre,
            @RequestParam("identifiedTotal") int identifiedTotal,


            // Ok Case
            @RequestParam("okMwpa") int okMwpa,
            @RequestParam("okEft") int okEft,
            @RequestParam("okNre") int okNre,
            @RequestParam("okAssn") int okAssn,
            @RequestParam("okTof") int okTof,
            @RequestParam("okSdMed") int okSdMed,
            @RequestParam("okTpp") int okTpp,
            @RequestParam("okLegal") int okLegal,
            @RequestParam("okOmbudsman") int okOmbudsman,
            @RequestParam("okChequeNre") int okChequeNre,
            @RequestParam("okTotal") int okTotal,


            // Not Ok
            @RequestParam("notOkMwpa") int notOkMwpa,
            @RequestParam("notOkEft") int notOkEft,
            @RequestParam("notOkNre") int notOkNre,
            @RequestParam("notOkAssn") int notOkAssn,
            @RequestParam("notOkTof") int notOkTof,
            @RequestParam("notOkSdMed") int notOkSdMed,
            @RequestParam("notOkTpp") int notOkTpp,
            @RequestParam("notOkLegal") int notOkLegal,
            @RequestParam("notOkOmbudsman") int notOkOmbudsman,
            @RequestParam("notOkChequeNre") int notOkChequeNre,
            @RequestParam("notOkTotal") int notOkTotal,


            // Closing
            @RequestParam("closingMwpa") int closingMwpa,
            @RequestParam("closingEft") int closingEft,
            @RequestParam("closingNre") int closingNre,
            @RequestParam("closingAssn") int closingAssn,
            @RequestParam("closingTof") int closingTof,
            @RequestParam("closingSdMed") int closingSdMed,
            @RequestParam("closingTpp") int closingTpp,
            @RequestParam("closingLegal") int closingLegal,
            @RequestParam("closingOmbudsman") int closingOmbudsman,
            @RequestParam("closingChequeNre") int closingChequeNre,
            @RequestParam("closingTotal") int closingTotal,
            
            
            @RequestParam("action1") String action1,
            @RequestParam("action2") String action2,
            @RequestParam("action3") String action3,
            @RequestParam("action4") String action4,
            @RequestParam("action5") String action5,
            @RequestParam("action6") String action6,
            @RequestParam("action7") String action7

    ) {
    	
    	
    	System.out.println("===== SAVE BUTTON CLICKED =====");
        System.out.println("Opening MWPA = " + openingMwpa);


        summaryExportService.saveSummaryExport(
                openingMwpa, openingEft, openingNre, openingAssn, openingTof,
                openingSdMed, openingTpp, openingLegal, openingOmbudsman, openingChequeNre,freshTotal,

                freshMwpa, freshEft, freshNre, freshAssn, freshTof,
                freshSdMed, freshTpp, freshLegal, freshOmbudsman, freshChequeNre,freshTotal,

                grandMwpa, grandEft, grandNre, grandAssn, grandTof,
                grandSdMed, grandTpp, grandLegal, grandOmbudsman, grandChequeNre,grandTotal,

                identifiedMwpa, identifiedEft, identifiedNre, identifiedAssn, identifiedTof,
                identifiedSdMed, identifiedTpp, identifiedLegal, identifiedOmbudsman, identifiedChequeNre,identifiedTotal,

                okMwpa, okEft, okNre, okAssn, okTof,
                okSdMed, okTpp, okLegal, okOmbudsman, okChequeNre,okTotal,

                notOkMwpa, notOkEft, notOkNre, notOkAssn, notOkTof,
                notOkSdMed, notOkTpp, notOkLegal, notOkOmbudsman, notOkChequeNre,notOkTotal,

                closingMwpa, closingEft, closingNre, closingAssn, closingTof,
                closingSdMed, closingTpp, closingLegal, closingOmbudsman, closingChequeNre,closingTotal
        );
        
        summaryExportService.saveHeaderData(
                action1,
                action2,
                action3,
                action4,
                action5,
                action6,
                action7
        );

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    }