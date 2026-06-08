package com.prodata.Payoutprocess.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/SummaryExport")
public class SummaryExportController {

    @GetMapping("/SummaryExportPage")
    public String SummaryExportPage() {

        System.out.println("Summary Export Controller Hit");

        return "SummaryExportPage";
    }

    // TAT Summary Page
    @GetMapping("/EditTable")
    public String editTable() {

        System.out.println("Edit Table Controller Hit");

        return "editTable";
    }

    // TOF Control Page
    @GetMapping("/TOFControl")
    public String tofControl() {

        System.out.println("TOF Control Page Opened");

        return "TOFControl";
    }

    // D1 & D2 Control Page
    @GetMapping("/D1D2Control")
    public String d1d2Control() {

        System.out.println("D1 D2 Control Page Opened");

        return "D1D2Control";
    }

    // Save TAT Summary
    @PostMapping("/saveTatSummary")
    public String saveTatSummary(
            @RequestParam("grandTotal") int grandTotal,
            RedirectAttributes redirectAttributes) {

        System.out.println("TAT Grand Total : " + grandTotal);

        redirectAttributes.addFlashAttribute("grandTotal", grandTotal);

        return "redirect:/SummaryExport/SummaryExportPage";
    }

    // Save TOF Control
    @PostMapping("/saveTOFControl")
    public String saveTOFControl(
            @RequestParam("totalCases") int totalCases,
            @RequestParam("tofDone") int tofDone,
            @RequestParam("pending") int pending,
            RedirectAttributes redirectAttributes) {

        System.out.println("TOF Total Cases : " + totalCases);
        System.out.println("TOF Done : " + tofDone);
        System.out.println("Pending : " + pending);

        redirectAttributes.addFlashAttribute("totalCases", totalCases);
        redirectAttributes.addFlashAttribute("tofDone", tofDone);
        redirectAttributes.addFlashAttribute("pending", pending);

        return "redirect:/SummaryExport/SummaryExportPage";
    }

    // Save D1 D2 Control
    @PostMapping("/saveD1D2Control")
    public String saveD1D2Control(
            @RequestParam("d1Count") int d1Count,
            @RequestParam("d2Count") int d2Count,
            @RequestParam("totalCount") int totalCount,
            RedirectAttributes redirectAttributes) {

        System.out.println("D1 Count : " + d1Count);
        System.out.println("D2 Count : " + d2Count);
        System.out.println("Total Count : " + totalCount);

        redirectAttributes.addFlashAttribute("d1Count", d1Count);
        redirectAttributes.addFlashAttribute("d2Count", d2Count);
        redirectAttributes.addFlashAttribute("totalCount", totalCount);

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    @GetMapping("/IPRUFollowUp")
    public String ipruFollowUp() {

        System.out.println("IPRU Follow Up Page Opened");

        return "IPRUFollowUp";
    }
    
    @PostMapping("/saveIPRUFollowUp")
    public String saveIPRUFollowUp(
            @RequestParam("lessThan3") int lessThan3,
            @RequestParam("greaterThan3") int greaterThan3,
            RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute("lessThan3", lessThan3);
        redirectAttributes.addFlashAttribute("greaterThan3", greaterThan3);

        return "redirect:/SummaryExport/SummaryExportPage";
    }
    
    @GetMapping("/EODPendingStatus")
    public String eodPendingStatus() {

        System.out.println("EOD Pending Status Page Opened");

        return "EODPendingStatus";
    }
    
    @PostMapping("/saveEODPendingStatus")
    public String saveEODPendingStatus(
            @RequestParam("rddTotal") int rddTotal,
            @RequestParam("pendingEodTotal") int pendingEodTotal,
            RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute("rddTotal", rddTotal);
        redirectAttributes.addFlashAttribute("pendingEodTotal", pendingEodTotal);

        return "redirect:/SummaryExport/SummaryExportPage";
    }}