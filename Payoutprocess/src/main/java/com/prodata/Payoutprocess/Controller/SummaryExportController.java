package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.SummaryExportService;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/SummaryExport")
public class SummaryExportController {

    @Autowired
    private SummaryExportService summaryExportService;

    @GetMapping("/SummaryExportPage")
    public String SummaryExportPage(HttpSession session) {

//        System.out.println("Summary Export Controller Hit");
    	
    	
        Map<String, Object> previousClosing =summaryExportService.getPreviousClosingBalance();

        if (previousClosing != null && !previousClosing.isEmpty()) {

            session.setAttribute("openingMwpa", previousClosing.get("MWPA"));
            session.setAttribute("openingEft", previousClosing.get("EFT"));
            session.setAttribute("openingNre", previousClosing.get("NRE"));
            session.setAttribute("openingAssn", previousClosing.get("ASSN"));
            session.setAttribute("openingTof", previousClosing.get("TOF"));
            session.setAttribute("openingSdMed", previousClosing.get("SD_MED"));
            session.setAttribute("openingTpp", previousClosing.get("TPP"));
            session.setAttribute("openingLegal", previousClosing.get("LEGAL1"));
            session.setAttribute("openingOmbudsman", previousClosing.get("OMBUDSMAN"));
            session.setAttribute("openingChequeNre", previousClosing.get("CHEQUE_NRE"));
            session.setAttribute("openingTotal", previousClosing.get("TOTAL"));
        }

        return "SummaryExportPage";
    }

    @GetMapping("/EditTable")
    public String editTable(@RequestParam(value = "actionDate", required = false) String actionDate,
            Model model) {

//        System.out.println("Edit Table Controller Hit");
    	
    	 model.addAttribute("actionDate", actionDate);

        return "editTable";
    }

    @GetMapping("/TOFControl")
    public String tofControl(@RequestParam(value = "actionDate", required = false) String actionDate,
            Model model) {

//        System.out.println("TOF Control Page Opened");

   	 model.addAttribute("actionDate", actionDate);
   	 
        return "TOFControl";
    }
    
    @GetMapping("/D1D2Control")
    public String d1d2Control() {

//        System.out.println("D1D2Control Page Opened");

        return "D1D2Control";
    }
    
    
    @PostMapping("/saveTatSummary")
    public String saveTatSummary(

            @RequestParam("status") String[] status,
            @RequestParam("volume") String[] volume,
            @RequestParam("note") String[] note,
            @RequestParam("actionDate") String actionDate,
            HttpSession session) {

        // Database Save
        summaryExportService.saveTatSummary(status, volume, note,actionDate);

        // Dashboard ke liye
        List<Map<String, Object>> tatSummaryList = new ArrayList<>();

        int grandTotal = 0;

        for (int i = 0; i < status.length; i++) {

            int vol = 0;

            if (volume[i] != null && !volume[i].trim().isEmpty()) {
                vol = Integer.parseInt(volume[i]);
            }

            if (vol > 0) {

                Map<String, Object> row = new HashMap<>();

                row.put("status", status[i]);
                row.put("volume", vol);
                row.put("note", note[i]);

                tatSummaryList.add(row);

                grandTotal += vol;
            }
        }

        session.setAttribute("tatSummaryList", tatSummaryList);
        session.setAttribute("grandTotal", grandTotal);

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

            @RequestParam("remark") String[] remark,
            @RequestParam("day0") String[] day0,
            @RequestParam("day1to3") String[] day1to3,
            @RequestParam("day3plus") String[] day3plus,

            @RequestParam("sameDay") int sameDay,
            @RequestParam("lessThan3") int lessThan3,
            @RequestParam("greaterThan3") int greaterThan3,

            RedirectAttributes redirectAttributes,
            HttpSession session) {

        // Database Save
        summaryExportService.saveIPRUFollowUp(
                remark,
                day0,
                day1to3,
                day3plus,
                sameDay,
                lessThan3,
                greaterThan3);

        // Dashboard List
        List<Map<String, Object>> ipruList = new ArrayList<>();

        int ipruGrandTotal = 0;

        for (int i = 0; i < remark.length; i++) {

            int d0 = (day0[i] == null || day0[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(day0[i]);

            int d13 = (day1to3[i] == null || day1to3[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(day1to3[i]);

            int d3 = (day3plus[i] == null || day3plus[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(day3plus[i]);

            int rowTotal = d0 + d13 + d3;
            ipruGrandTotal += rowTotal;

            if (rowTotal > 0) {

                Map<String, Object> row = new HashMap<>();

                row.put("remark", remark[i]);
                row.put("day0", d0);
                row.put("day1to3", d13);
                row.put("day3plus", d3);
                row.put("total", rowTotal);

                ipruList.add(row);
            }
        }

        // Dashboard Session
        session.setAttribute("ipruList", ipruList);
        session.setAttribute("ipruFollowUpTotal", ipruGrandTotal);

        // Summary Page Session
        session.setAttribute("sameDay", sameDay);
        session.setAttribute("lessThan3", lessThan3);
        session.setAttribute("greaterThan3", greaterThan3);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "IPRU Saved Successfully");

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    @GetMapping("/EODPendingStatus")
    public String eodPendingStatus() {

        return "EODPendingStatus";
    }
    
    
    @PostMapping("/saveEODPendingStatus")
    public String saveEODPendingStatus(

            // UPPER TABLE
            @RequestParam("owner") String[] owner,
            @RequestParam("day0") String[] day0,
            @RequestParam("day1to3") String[] day1to3,
            @RequestParam("day3plus") String[] day3plus,

            // LOWER TABLE
            @RequestParam("eodOwner") String[] eodOwner,
            @RequestParam("eodDay0") String[] eodDay0,
            @RequestParam("eodDay1to3") String[] eodDay1to3,
            @RequestParam("eodDay3plus") String[] eodDay3plus,

            // Hidden Fields
            @RequestParam("pendingEodTotal") int pendingEodTotal,
            @RequestParam("rddTotal") int rddTotal,

            HttpSession session) {

        // Save Database
        summaryExportService.saveEODPendingStatus(
                owner,
                day0,
                day1to3,
                day3plus,
                eodOwner,
                eodDay0,
                eodDay1to3,
                eodDay3plus
        );

        List<Map<String, Object>> eodDetailList = new ArrayList<>();
        List<Map<String, Object>> eodSummaryList = new ArrayList<>();

        int detailGrand0 = 0;
        int detailGrand1to3 = 0;
        int detailGrand3Plus = 0;
        int detailGrandTotal = 0;

        int summaryGrand0 = 0;
        int summaryGrand1to3 = 0;
        int summaryGrand3Plus = 0;
        int summaryGrandTotal = 0;

        // ================= OWNER / REASON =================

        for (int i = 0; i < owner.length; i++) {

            int d0 = day0[i].trim().isEmpty() ? 0 : Integer.parseInt(day0[i]);
            int d13 = day1to3[i].trim().isEmpty() ? 0 : Integer.parseInt(day1to3[i]);
            int d3 = day3plus[i].trim().isEmpty() ? 0 : Integer.parseInt(day3plus[i]);

            int total = d0 + d13 + d3;

            Map<String, Object> row = new HashMap<>();
            row.put("owner", owner[i]);
            row.put("day0", d0);
            row.put("day1to3", d13);
            row.put("day3plus", d3);
            row.put("total", total);

            eodDetailList.add(row);

            detailGrand0 += d0;
            detailGrand1to3 += d13;
            detailGrand3Plus += d3;
            detailGrandTotal += total;
        }

        // ================= EOD PENDING =================

        for (int i = 0; i < eodOwner.length; i++) {

            int d0 = eodDay0[i].trim().isEmpty() ? 0 : Integer.parseInt(eodDay0[i]);
            int d13 = eodDay1to3[i].trim().isEmpty() ? 0 : Integer.parseInt(eodDay1to3[i]);
            int d3 = eodDay3plus[i].trim().isEmpty() ? 0 : Integer.parseInt(eodDay3plus[i]);

            int total = d0 + d13 + d3;

            Map<String, Object> row = new HashMap<>();
            row.put("owner", eodOwner[i]);
            row.put("day0", d0);
            row.put("day1to3", d13);
            row.put("day3plus", d3);
            row.put("total", total);

            eodSummaryList.add(row);

            summaryGrand0 += d0;
            summaryGrand1to3 += d13;
            summaryGrand3Plus += d3;
            summaryGrandTotal += total;
        }

        // ================= SESSION =================

        session.setAttribute("eodDetailList", eodDetailList);
        session.setAttribute("eodSummaryList", eodSummaryList);

        session.setAttribute("detailGrand0", detailGrand0);
        session.setAttribute("detailGrand1to3", detailGrand1to3);
        session.setAttribute("detailGrand3Plus", detailGrand3Plus);
        session.setAttribute("detailGrandTotal", detailGrandTotal);

        session.setAttribute("summaryGrand0", summaryGrand0);
        session.setAttribute("summaryGrand1to3", summaryGrand1to3);
        session.setAttribute("summaryGrand3Plus", summaryGrand3Plus);
        session.setAttribute("summaryGrandTotal", summaryGrandTotal);

        // Action 7 Text
        session.setAttribute("pendingEodTotal", pendingEodTotal);
        session.setAttribute("rddTotal", rddTotal);

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    @GetMapping("/ExportFile")
    public void exportFile(HttpServletResponse response) throws Exception {

//        System.out.println("===== EXPORT START =====");

        summaryExportService.exportExcel(response);

//        System.out.println("===== EXPORT END =====");
    }
    
       
    @PostMapping("/saveSummaryExport")
    public String saveSummaryExport(
    		
    		

            // Opening Balance
            @RequestParam(value = "openingMwpa", defaultValue = "0") int openingMwpa,
            @RequestParam(value = "openingEft", defaultValue = "0") int openingEft,
            @RequestParam(value = "openingNre", defaultValue = "0") int openingNre,
            @RequestParam(value = "openingAssn", defaultValue = "0") int openingAssn,
            @RequestParam(value = "openingTof", defaultValue = "0") int openingTof,
            @RequestParam(value = "openingSdMed", defaultValue = "0") int openingSdMed,
            @RequestParam(value = "openingTpp", defaultValue = "0") int openingTpp,
            @RequestParam(value = "openingLegal", defaultValue = "0") int openingLegal,
            @RequestParam(value = "openingOmbudsman", defaultValue = "0") int openingOmbudsman,
            @RequestParam(value = "openingChequeNre", defaultValue = "0") int openingChequeNre,
            @RequestParam(value = "openingTotal", defaultValue = "0") int openingTotal,

         // Fresh Cases
            @RequestParam(value = "freshMwpa", defaultValue = "0") int freshMwpa,
            @RequestParam(value = "freshEft", defaultValue = "0") int freshEft,
            @RequestParam(value = "freshNre", defaultValue = "0") int freshNre,
            @RequestParam(value = "freshAssn", defaultValue = "0") int freshAssn,
            @RequestParam(value = "freshTof", defaultValue = "0") int freshTof,
            @RequestParam(value = "freshSdMed", defaultValue = "0") int freshSdMed,
            @RequestParam(value = "freshTpp", defaultValue = "0") int freshTpp,
            @RequestParam(value = "freshLegal", defaultValue = "0") int freshLegal,
            @RequestParam(value = "freshOmbudsman", defaultValue = "0") int freshOmbudsman,
            @RequestParam(value = "freshChequeNre", defaultValue = "0") int freshChequeNre,
            @RequestParam(value = "freshTotal", defaultValue = "0") int freshTotal,


         // Grand Total
            @RequestParam(value = "grandMwpa", defaultValue = "0") int grandMwpa,
            @RequestParam(value = "grandEft", defaultValue = "0") int grandEft,
            @RequestParam(value = "grandNre", defaultValue = "0") int grandNre,
            @RequestParam(value = "grandAssn", defaultValue = "0") int grandAssn,
            @RequestParam(value = "grandTof", defaultValue = "0") int grandTof,
            @RequestParam(value = "grandSdMed", defaultValue = "0") int grandSdMed,
            @RequestParam(value = "grandTpp", defaultValue = "0") int grandTpp,
            @RequestParam(value = "grandLegal", defaultValue = "0") int grandLegal,
            @RequestParam(value = "grandOmbudsman", defaultValue = "0") int grandOmbudsman,
            @RequestParam(value = "grandChequeNre", defaultValue = "0") int grandChequeNre,
            @RequestParam(value = "grandTotal", defaultValue = "0") int grandTotal,


         // Identified
            @RequestParam(value = "identifiedMwpa", defaultValue = "0") int identifiedMwpa,
            @RequestParam(value = "identifiedEft", defaultValue = "0") int identifiedEft,
            @RequestParam(value = "identifiedNre", defaultValue = "0") int identifiedNre,
            @RequestParam(value = "identifiedAssn", defaultValue = "0") int identifiedAssn,
            @RequestParam(value = "identifiedTof", defaultValue = "0") int identifiedTof,
            @RequestParam(value = "identifiedSdMed", defaultValue = "0") int identifiedSdMed,
            @RequestParam(value = "identifiedTpp", defaultValue = "0") int identifiedTpp,
            @RequestParam(value = "identifiedLegal", defaultValue = "0") int identifiedLegal,
            @RequestParam(value = "identifiedOmbudsman", defaultValue = "0") int identifiedOmbudsman,
            @RequestParam(value = "identifiedChequeNre", defaultValue = "0") int identifiedChequeNre,
            @RequestParam(value = "identifiedTotal", defaultValue = "0") int identifiedTotal,

         // Ok Case
            @RequestParam(value = "okMwpa", defaultValue = "0") int okMwpa,
            @RequestParam(value = "okEft", defaultValue = "0") int okEft,
            @RequestParam(value = "okNre", defaultValue = "0") int okNre,
            @RequestParam(value = "okAssn", defaultValue = "0") int okAssn,
            @RequestParam(value = "okTof", defaultValue = "0") int okTof,
            @RequestParam(value = "okSdMed", defaultValue = "0") int okSdMed,
            @RequestParam(value = "okTpp", defaultValue = "0") int okTpp,
            @RequestParam(value = "okLegal", defaultValue = "0") int okLegal,
            @RequestParam(value = "okOmbudsman", defaultValue = "0") int okOmbudsman,
            @RequestParam(value = "okChequeNre", defaultValue = "0") int okChequeNre,
            @RequestParam(value = "okTotal", defaultValue = "0") int okTotal,



         // Not Ok
            @RequestParam(value = "notOkMwpa", defaultValue = "0") int notOkMwpa,
            @RequestParam(value = "notOkEft", defaultValue = "0") int notOkEft,
            @RequestParam(value = "notOkNre", defaultValue = "0") int notOkNre,
            @RequestParam(value = "notOkAssn", defaultValue = "0") int notOkAssn,
            @RequestParam(value = "notOkTof", defaultValue = "0") int notOkTof,
            @RequestParam(value = "notOkSdMed", defaultValue = "0") int notOkSdMed,
            @RequestParam(value = "notOkTpp", defaultValue = "0") int notOkTpp,
            @RequestParam(value = "notOkLegal", defaultValue = "0") int notOkLegal,
            @RequestParam(value = "notOkOmbudsman", defaultValue = "0") int notOkOmbudsman,
            @RequestParam(value = "notOkChequeNre", defaultValue = "0") int notOkChequeNre,
            @RequestParam(value = "notOkTotal", defaultValue = "0") int notOkTotal,



         // Closing
            @RequestParam(value = "closingMwpa", defaultValue = "0") int closingMwpa,
            @RequestParam(value = "closingEft", defaultValue = "0") int closingEft,
            @RequestParam(value = "closingNre", defaultValue = "0") int closingNre,
            @RequestParam(value = "closingAssn", defaultValue = "0") int closingAssn,
            @RequestParam(value = "closingTof", defaultValue = "0") int closingTof,
            @RequestParam(value = "closingSdMed", defaultValue = "0") int closingSdMed,
            @RequestParam(value = "closingTpp", defaultValue = "0") int closingTpp,
            @RequestParam(value = "closingLegal", defaultValue = "0") int closingLegal,
            @RequestParam(value = "closingOmbudsman", defaultValue = "0") int closingOmbudsman,
            @RequestParam(value = "closingChequeNre", defaultValue = "0") int closingChequeNre,
            @RequestParam(value = "closingTotal", defaultValue = "0") int closingTotal,
            
            
            @RequestParam("action1") String action1,
            @RequestParam("action2") String action2,
            @RequestParam("action3") String action3,
            @RequestParam("action4") String action4,
            @RequestParam("action5") String action5,
            @RequestParam("action6") String action6,
            @RequestParam("action7") String action7,

@RequestParam(value = "actionDate", required = false) String actionDate,

            HttpSession session

    ) {
    	
    	
//    	System.out.println("===== SAVE BUTTON CLICKED =====");
//        System.out.println("Opening MWPA = " + openingMwpa);


        summaryExportService.saveSummaryExport(
                openingMwpa, openingEft, openingNre, openingAssn, openingTof,
                openingSdMed, openingTpp, openingLegal, openingOmbudsman, openingChequeNre,

                freshMwpa, freshEft, freshNre, freshAssn, freshTof,
                freshSdMed, freshTpp, freshLegal, freshOmbudsman, freshChequeNre,

                grandMwpa, grandEft, grandNre, grandAssn, grandTof,
                grandSdMed, grandTpp, grandLegal, grandOmbudsman, grandChequeNre,

                identifiedMwpa, identifiedEft, identifiedNre, identifiedAssn, identifiedTof,
                identifiedSdMed, identifiedTpp, identifiedLegal, identifiedOmbudsman, identifiedChequeNre,

                okMwpa, okEft, okNre, okAssn, okTof,
                okSdMed, okTpp, okLegal, okOmbudsman, okChequeNre,

                notOkMwpa, notOkEft, notOkNre, notOkAssn, notOkTof,
                notOkSdMed, notOkTpp, notOkLegal, notOkOmbudsman, notOkChequeNre,

                closingMwpa, closingEft, closingNre, closingAssn, closingTof,
                closingSdMed, closingTpp, closingLegal, closingOmbudsman, closingChequeNre,
                
                openingTotal,
                freshTotal,
                grandTotal,
                identifiedTotal,
                okTotal,
                notOkTotal,
                closingTotal
             
        );
        
     // Opening Balance - Session
        session.setAttribute("openingMwpa", openingMwpa);
        session.setAttribute("openingEft", openingEft);
        session.setAttribute("openingNre", openingNre);
        session.setAttribute("openingAssn", openingAssn);
        session.setAttribute("openingTof", openingTof);
        session.setAttribute("openingSdMed", openingSdMed);
        session.setAttribute("openingTpp", openingTpp);
        session.setAttribute("openingLegal", openingLegal);
        session.setAttribute("openingOmbudsman", openingOmbudsman);
        session.setAttribute("openingChequeNre", openingChequeNre);
        session.setAttribute("openingTotal", openingTotal);


        // Fresh Cases - Session
        session.setAttribute("freshMwpa", freshMwpa);
        session.setAttribute("freshEft", freshEft);
        session.setAttribute("freshNre", freshNre);
        session.setAttribute("freshAssn", freshAssn);
        session.setAttribute("freshTof", freshTof);
        session.setAttribute("freshSdMed", freshSdMed);
        session.setAttribute("freshTpp", freshTpp);
        session.setAttribute("freshLegal", freshLegal);
        session.setAttribute("freshOmbudsman", freshOmbudsman);
        session.setAttribute("freshChequeNre", freshChequeNre);
        session.setAttribute("freshTotal", freshTotal);


        // Identified - Session
        session.setAttribute("identifiedMwpa", identifiedMwpa);
        session.setAttribute("identifiedEft", identifiedEft);
        session.setAttribute("identifiedNre", identifiedNre);
        session.setAttribute("identifiedAssn", identifiedAssn);
        session.setAttribute("identifiedTof", identifiedTof);
        session.setAttribute("identifiedSdMed", identifiedSdMed);
        session.setAttribute("identifiedTpp", identifiedTpp);
        session.setAttribute("identifiedLegal", identifiedLegal);
        session.setAttribute("identifiedOmbudsman", identifiedOmbudsman);
        session.setAttribute("identifiedChequeNre", identifiedChequeNre);
        session.setAttribute("identifiedTotal", identifiedTotal);


        // OK Case - Session
        session.setAttribute("okMwpa", okMwpa);
        session.setAttribute("okEft", okEft);
        session.setAttribute("okNre", okNre);
        session.setAttribute("okAssn", okAssn);
        session.setAttribute("okTof", okTof);
        session.setAttribute("okSdMed", okSdMed);
        session.setAttribute("okTpp", okTpp);
        session.setAttribute("okLegal", okLegal);
        session.setAttribute("okOmbudsman", okOmbudsman);
        session.setAttribute("okChequeNre", okChequeNre);
        session.setAttribute("okTotal", okTotal);
        Integer total = (Integer) session.getAttribute("grandTotal");

        if (total != null) {
            action1 = "> 07 days " + total + " cases please refer below summary.";
        }
        
        summaryExportService.saveHeaderData(
        		
                action1,
                action2,
                action3,
                action4,
                action5,
                action6,
                action7,
                actionDate
        );

        return "redirect:/SummaryExport/SummaryExportPage";
    }
  
    
    @PostMapping("/saveTOFControl")
    public String saveTOFControl(

            @RequestParam("grandTotal") int grandTotal,
            @RequestParam("remark") String[] remark,
            @RequestParam("count") String[] count,
            @RequestParam("actionDate") String actionDate,
            HttpSession session) {

        // Database Save
        summaryExportService.saveTOFControl(remark, count,actionDate);

        // Dashboard List
        List<Map<String, Object>> tofControlList = new ArrayList<>();

        int total = 0;

        for (int i = 0; i < remark.length; i++) {

            int cnt = 0;

            if (count[i] != null && !count[i].trim().isEmpty()) {
                cnt = Integer.parseInt(count[i]);
            }

            Map<String, Object> row = new HashMap<>();
            row.put("remark", remark[i]);
            row.put("count", cnt);

            tofControlList.add(row);

            total += cnt;
        }

        // ===== Summary Values =====

        int totalCases = total;

        int tofDone = 0;
        int pending = 0;
        int callClosed = 0;

        if (count.length > 0)
            tofDone += Integer.parseInt(count[0].isEmpty() ? "0" : count[0]);

        if (count.length > 1)
            tofDone += Integer.parseInt(count[1].isEmpty() ? "0" : count[1]);

        if (count.length > 2)
            tofDone += Integer.parseInt(count[2].isEmpty() ? "0" : count[2]);

        if (count.length > 3)
            pending = Integer.parseInt(count[3].isEmpty() ? "0" : count[3]);

        if (count.length > 4)
            callClosed = Integer.parseInt(count[4].isEmpty() ? "0" : count[4]);

        // ===== Session =====

        session.setAttribute("tofControlList", tofControlList);
        session.setAttribute("grandTotal", total);

        session.setAttribute("totalCases", totalCases);
        session.setAttribute("tofDone", tofDone);
        session.setAttribute("pending", pending);
        session.setAttribute("callClosed", callClosed);

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    
    }