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
    public String SummaryExportPage() {

//        System.out.println("Summary Export Controller Hit");

        return "SummaryExportPage";
    }

    @GetMapping("/EditTable")
    public String editTable() {

//        System.out.println("Edit Table Controller Hit");

        return "editTable";
    }

    @GetMapping("/TOFControl")
    public String tofControl() {

//        System.out.println("TOF Control Page Opened");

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
            HttpSession session) {

        // Database Save
        summaryExportService.saveTatSummary(status, volume, note);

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
            @RequestParam("action7") String action7,
            HttpSession session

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
                action7
        );

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    @PostMapping("/saveTOFControl")
    public String saveTOFControl(

            @RequestParam("grandTotal") int grandTotal,
            @RequestParam("remark") String[] remark,
            @RequestParam("count") String[] count,
            HttpSession session) {

        // Database Save
        summaryExportService.saveTOFControl(remark, count);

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