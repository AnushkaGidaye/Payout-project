
package com.prodata.Payoutprocess.Assignmentbased;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Service.ActivityTrackerSurrenderService;
import com.prodata.Payoutprocess.Service.ActivityTrackerSurrenderUserService;

@Controller
@RequestMapping("/activityTracker/admin/surrender")
public class ActivityTrackerSurrenderController {

    @Autowired
    private ActivityTrackerSurrenderService surrenderService;

    @Autowired
    private ActivityTrackerSurrenderUserService surrenderUserService;

    private boolean isAdmin(HttpSession session) {
        Object role = session.getAttribute("activityTrackerRole");

        return role != null
                && "ADMIN".equalsIgnoreCase(String.valueOf(role).trim());
    }

    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Admin Surrender page
    @GetMapping
    public String surrenderAdminPage(
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute(
                "activities",
                surrenderService.getSurrenderActivities());

        model.addAttribute(
                "employees",
                surrenderService.getSurrenderEmployees());

        return "activityTrackerSurrenderAdmin";
    }

    // Selected date data for Admin page
    @GetMapping("/data")
    @ResponseBody
    public ResponseEntity<?> getSurrenderData(
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        if (!isValidDate(date)) {
            return ResponseEntity.badRequest().body("Invalid date");
        }

        Map<String, Object> result =
                new HashMap<String, Object>();

        result.put(
                "activities",
                surrenderService.getSurrenderActivities());

        result.put(
                "employees",
                surrenderService.getSurrenderEmployees());

        result.put(
                "entries",
                surrenderService.getSurrenderEntries(date));

        return ResponseEntity.ok(result);
    }

    // Employee-wise User Hours
    @GetMapping("/user-hours")
    @ResponseBody
    public ResponseEntity<?> getSurrenderUserHours(
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        if (!isValidDate(date)) {
            return ResponseEntity.badRequest().body("Invalid date");
        }

        return ResponseEntity.ok(
                surrenderService.getSurrenderUserHours(date));
    }

    // Save Admin changes
    @PostMapping("/save")
    @ResponseBody
    public ResponseEntity<?> saveSurrenderEntry(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        try {
            long activityId =
                    Long.parseLong(
                            String.valueOf(request.get("activityId")));

            String employeeId =
                    String.valueOf(request.get("employeeId"));

            String activityDate =
                    String.valueOf(request.get("activityDate"));

            if (!isValidDate(activityDate)) {
                return ResponseEntity.badRequest().body("Invalid date");
            }

            BigDecimal employeeValue =
                    toBigDecimal(request.get("employeeValue"));

            BigDecimal activityTime =
                    toBigDecimal(request.get("activityTime"));

            String remarks = request.get("remarks") == null
                    ? null
                    : String.valueOf(request.get("remarks"));

            surrenderService.saveSurrenderEntry(
                    activityId,
                    employeeId,
                    activityDate,
                    employeeValue,
                    activityTime,
                    remarks
            );

            Map<String, Object> response =
                    new HashMap<String, Object>();

            response.put("success", true);
            response.put(
                    "message",
                    "Surrender entry saved successfully");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Admin: View employee's saved historical tracker
    @GetMapping("/employee-view")
    public String surrenderEmployeeView(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        if (!isValidDate(date)
                || !LocalDate.parse(date).isBefore(
                        LocalDate.now(java.time.ZoneId.of("Asia/Kolkata")))) {

            return "redirect:/activityTracker/admin/surrender";
        }

        String employeeName =
                surrenderUserService.getHistoricalEmployeeName(employeeId);

        if (employeeName == null) {
            return "redirect:/activityTracker/admin/surrender";
        }

        model.addAttribute("employeeId", employeeId);
        model.addAttribute("employeeName", employeeName);
        model.addAttribute("selectedDate", date);
        model.addAttribute("readOnly", true);

        return "activityTrackerSurrenderUser";
    }

    // Historical employee data for read-only User JSP
    @GetMapping("/employee-view/data")
    @ResponseBody
    public ResponseEntity<?> getSurrenderHistoricalData(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        if (!isValidDate(date)
                || !LocalDate.parse(date).isBefore(
                        LocalDate.now(java.time.ZoneId.of("Asia/Kolkata")))) {

            return ResponseEntity.badRequest()
                    .body("Invalid historical date");
        }

        try {
            Map<String, Object> data =
                    surrenderUserService.getHistoricalTrackerData(
                            employeeId,
                            Date.valueOf(date));

            data.put(
                    "employeeName",
                    surrenderUserService.getHistoricalEmployeeName(employeeId));

            return ResponseEntity.ok(data);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Convert value to BigDecimal
    private BigDecimal toBigDecimal(Object value) {

        if (value == null) {
            return null;
        }

        String text = String.valueOf(value).trim();

        if (text.isEmpty() || "null".equalsIgnoreCase(text)) {
            return null;
        }

        return new BigDecimal(text);
    }

    // =========================================================
    // DOWNLOAD SURRENDER TRACKER EXCEL - SAME DESIGN AS SRU
    // =========================================================

    @GetMapping("/download")
    public void downloadSurrenderExcel(
            @RequestParam("date") String date,
            HttpSession session,
            HttpServletResponse response) throws IOException {

        if (!isAdmin(session)) {
            response.sendRedirect(
                    session.getServletContext().getContextPath()
                            + "/activityTracker/login");
            return;
        }

        if (!isValidDate(date)) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid date");
            return;
        }

        List<Map<String, Object>> activities =
                surrenderService.getSurrenderActivities();

        List<Map<String, Object>> employees =
                surrenderService.getSurrenderEmployees();

        List<Map<String, Object>> entries =
                surrenderService.getSurrenderEntries(date);

        // Entry lookup: activity_id + employee_id
        Map<String, Map<String, Object>> entryMap =
                new HashMap<String, Map<String, Object>>();

        for (Map<String, Object> entry : entries) {

            String activityId =
                    getSurrenderExcelValue(entry, "activity_id");

            String employeeId =
                    getSurrenderExcelValue(entry, "actual_employee_id");

            entryMap.put(
                    activityId + "|" + employeeId,
                    entry);
        }

        response.setContentType("application/vnd.ms-excel");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Surrender_Tracker_"
                        + date + ".xls");

        HSSFWorkbook workbook = new HSSFWorkbook();

        try {

            Sheet sheet =
                    workbook.createSheet("Surrender Tracker");

            // Header style - Same as SRU
            CellStyle headerStyle =
                    workbook.createCellStyle();

            headerStyle.setFillForegroundColor(
                    IndexedColors.TEAL.getIndex());

            headerStyle.setFillPattern(
                    CellStyle.SOLID_FOREGROUND);

            headerStyle.setAlignment(
                    CellStyle.ALIGN_CENTER);

            headerStyle.setVerticalAlignment(
                    CellStyle.VERTICAL_CENTER);

            headerStyle.setWrapText(true);

            Font headerFont = workbook.createFont();

            headerFont.setBoldweight(
                    Font.BOLDWEIGHT_BOLD);

            headerFont.setColor(
                    IndexedColors.WHITE.getIndex());

            headerStyle.setFont(headerFont);

            // Light Parrot Green activity row - Same as SRU
            CellStyle dataStyle =
                    workbook.createCellStyle();

            dataStyle.setFillForegroundColor(
                    IndexedColors.LIGHT_GREEN.getIndex());

            dataStyle.setFillPattern(
                    CellStyle.SOLID_FOREGROUND);

            dataStyle.setAlignment(
                    CellStyle.ALIGN_CENTER);

            dataStyle.setVerticalAlignment(
                    CellStyle.VERTICAL_CENTER);

            dataStyle.setWrapText(true);

            // Total style - Same as SRU
            CellStyle totalStyle =
                    workbook.createCellStyle();

            totalStyle.cloneStyleFrom(headerStyle);

            // Fixed headers
            String[] fixedHeaders = {
                    "Sr. No.",
                    "Activities",
                    "Productivity",
                    "Avg Volume",
                    "Actual Processing Time (Min)",
                    "Automation"
            };

            Row headerRow = sheet.createRow(0);

            headerRow.setHeightInPoints(35);

            int column = 0;

            for (String header : fixedHeaders) {

                Cell cell = headerRow.createCell(column++);

                cell.setCellValue(header);

                cell.setCellStyle(headerStyle);
            }

            // Dynamic employee name headers + Activity Time
            for (Map<String, Object> employee : employees) {

                String employeeName =
                        getSurrenderExcelValue(
                                employee,
                                "employee_name");

                Cell employeeCell =
                        headerRow.createCell(column++);

                employeeCell.setCellValue(employeeName);
                employeeCell.setCellStyle(headerStyle);

                Cell timeCell =
                        headerRow.createCell(column++);

                timeCell.setCellValue("Activity Time");
                timeCell.setCellStyle(headerStyle);
            }

            // Employee-wise total minutes
            Map<String, Double> employeeTotalMinutes =
                    new HashMap<String, Double>();

            for (Map<String, Object> employee : employees) {

                String employeeId =
                        getSurrenderExcelValue(
                                employee,
                                "actual_employee_id");

                employeeTotalMinutes.put(employeeId, 0.0);
            }

            int rowNumber = 1;

            // Activity rows
            for (Map<String, Object> activity : activities) {

                String srNo =
                        getSurrenderExcelValue(
                                activity,
                                "source_sr_no");

                // Sr. No. 22 must not appear
                if ("22".equals(srNo)) {
                    continue;
                }

                Row row = sheet.createRow(rowNumber++);

                String activityId =
                        getSurrenderExcelValue(
                                activity,
                                "activity_id");

                String activityName =
                        getSurrenderExcelValue(
                                activity,
                                "activity_name");

                String activityType =
                        getSurrenderExcelValue(
                                activity,
                                "activity_type");

                String averageVolume =
                        getSurrenderExcelValue(
                                activity,
                                "average_volume");

                String standardTime =
                        getSurrenderExcelValue(
                                activity,
                                "standard_time_minutes");

                String automation =
                        getSurrenderExcelValue(
                                activity,
                                "automation");

                boolean isOther =
                        "other activity".equalsIgnoreCase(
                                activityName.trim());

                // Sr. No. 19 is manual time only
                boolean isManual =
                        "19".equals(srNo)
                        || "-".equals(activityType.trim());

                int col = 0;

                setSurrenderExcelCell(
                        row, col++, srNo, dataStyle);

                setSurrenderExcelCell(
                        row, col++, activityName, dataStyle);

                setSurrenderExcelCell(
                        row, col++, activityType, dataStyle);

                setSurrenderExcelCell(
                        row, col++, averageVolume, dataStyle);

                setSurrenderExcelCell(
                        row, col++, standardTime, dataStyle);

                setSurrenderExcelCell(
                        row, col++, automation, dataStyle);

                for (Map<String, Object> employee : employees) {

                    String employeeId =
                            getSurrenderExcelValue(
                                    employee,
                                    "actual_employee_id");

                    Map<String, Object> entry =
                            entryMap.get(
                                    activityId + "|" + employeeId);

                    String completedVolume = "";
                    String savedTime = "";
                    String remarks = "";

                    if (entry != null) {

                        completedVolume =
                                getSurrenderExcelValue(
                                        entry,
                                        "completed_volume");

                        savedTime =
                                getSurrenderExcelValue(
                                        entry,
                                        "actual_time_minutes");

                        remarks =
                                getSurrenderExcelValue(
                                        entry,
                                        "remarks");
                    }

                    String employeeValue = "";
                    String activityTime = "";

                    double calculatedTime = 0.0;
                    boolean validTime = false;

                    if (isOther) {

                        // Other Activity: description + manual time
                        employeeValue = remarks;

                        Double manualTime =
                                parseSurrenderExcelNumber(savedTime);

                        if (manualTime != null) {

                            calculatedTime = manualTime;

                            activityTime =
                                    formatSurrenderExcelNumber(
                                            manualTime);

                            validTime = true;
                        }

                    } else if (isManual) {

                        // Sr. No. 19: only manual Activity Time
                        Double manualTime =
                                parseSurrenderExcelNumber(savedTime);

                        if (manualTime != null) {

                            calculatedTime = manualTime;

                            activityTime =
                                    formatSurrenderExcelNumber(
                                            manualTime);

                            validTime = true;
                        }

                    } else {

                        employeeValue = completedVolume;

                        Double employeeVolume =
                                parseSurrenderExcelNumber(
                                        completedVolume);

                        Double actualProcessingTime =
                                parseSurrenderExcelNumber(
                                        standardTime);

                        Double avgVolume =
                                parseSurrenderExcelNumber(
                                        averageVolume);

                        if (employeeVolume != null) {

                            if ("bulk".equalsIgnoreCase(
                                    activityType.trim())) {

                                if (actualProcessingTime != null) {

                                    calculatedTime =
                                            actualProcessingTime;

                                    activityTime =
                                            formatSurrenderExcelNumber(
                                                    calculatedTime);

                                    validTime = true;
                                }

                            } else if ("individual".equalsIgnoreCase(
                                    activityType.trim())) {

                                if (actualProcessingTime != null
                                        && avgVolume != null
                                        && avgVolume > 0) {

                                    calculatedTime =
                                            (actualProcessingTime / avgVolume)
                                                    * employeeVolume;

                                    calculatedTime = BigDecimal
                                            .valueOf(calculatedTime)
                                            .setScale(
                                                    2,
                                                    RoundingMode.HALF_UP)
                                            .doubleValue();

                                    if (calculatedTime != 0) {

                                        activityTime =
                                                formatSurrenderExcelNumber(
                                                        calculatedTime);

                                        validTime = true;
                                    }
                                }
                            }
                        }
                    }

                    // Employee Value column
                    setSurrenderExcelCell(
                            row,
                            col++,
                            employeeValue,
                            dataStyle);

                    // Activity Time column
                    setSurrenderExcelCell(
                            row,
                            col++,
                            activityTime,
                            dataStyle);

                    if (validTime) {

                        double previousTotal =
                                employeeTotalMinutes.get(employeeId);

                        employeeTotalMinutes.put(
                                employeeId,
                                previousTotal + calculatedTime);
                    }
                }
            }

            // Total Minutes row - Same as SRU
            int totalMinutesRowNumber = rowNumber++;

            Row totalMinutesRow =
                    sheet.createRow(totalMinutesRowNumber);

            Cell totalMinutesLabel =
                    totalMinutesRow.createCell(0);

            totalMinutesLabel.setCellValue("Total Minutes");
            totalMinutesLabel.setCellStyle(totalStyle);

            sheet.addMergedRegion(
                    new CellRangeAddress(
                            totalMinutesRowNumber,
                            totalMinutesRowNumber,
                            0,
                            5));

            int totalColumn = 6;

            for (Map<String, Object> employee : employees) {

                String employeeId =
                        getSurrenderExcelValue(
                                employee,
                                "actual_employee_id");

                double totalMinutes =
                        employeeTotalMinutes.get(employeeId);

                totalMinutes = BigDecimal.valueOf(totalMinutes)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();

                Cell dashCell =
                        totalMinutesRow.createCell(totalColumn++);

                dashCell.setCellValue("-");
                dashCell.setCellStyle(totalStyle);

                Cell minutesCell =
                        totalMinutesRow.createCell(totalColumn++);

                minutesCell.setCellValue(totalMinutes);
                minutesCell.setCellStyle(totalStyle);
            }

            // Total Hours row - Same as SRU
            int totalHoursRowNumber = rowNumber++;

            Row totalHoursRow =
                    sheet.createRow(totalHoursRowNumber);

            Cell totalHoursLabel =
                    totalHoursRow.createCell(0);

            totalHoursLabel.setCellValue("Total Hours");
            totalHoursLabel.setCellStyle(totalStyle);

            sheet.addMergedRegion(
                    new CellRangeAddress(
                            totalHoursRowNumber,
                            totalHoursRowNumber,
                            0,
                            5));

            totalColumn = 6;

            for (Map<String, Object> employee : employees) {

                String employeeId =
                        getSurrenderExcelValue(
                                employee,
                                "actual_employee_id");

                double totalMinutes =
                        employeeTotalMinutes.get(employeeId);

                long totalHours =
                        (long) Math.ceil(totalMinutes / 60.0);

                Cell dashCell =
                        totalHoursRow.createCell(totalColumn++);

                dashCell.setCellValue("-");
                dashCell.setCellStyle(totalStyle);

                Cell hoursCell =
                        totalHoursRow.createCell(totalColumn++);

                hoursCell.setCellValue(totalHours);
                hoursCell.setCellStyle(totalStyle);
            }

            // Column widths - Same as SRU
            sheet.setColumnWidth(0, 12 * 256);
            sheet.setColumnWidth(1, 35 * 256);
            sheet.setColumnWidth(2, 16 * 256);
            sheet.setColumnWidth(3, 14 * 256);
            sheet.setColumnWidth(4, 24 * 256);
            sheet.setColumnWidth(5, 16 * 256);

            for (int i = 6;
                    i < 6 + (employees.size() * 2);
                    i++) {

                sheet.setColumnWidth(i, 18 * 256);
            }

            // Freeze first two columns and header row
            sheet.createFreezePane(2, 1);

            workbook.write(response.getOutputStream());

            response.flushBuffer();

        } finally {
            // Workbook response has been written.
        }
    }

    // =========================================================
    // EXCEL HELPER METHODS
    // =========================================================

    private String getSurrenderExcelValue(
            Map<String, Object> data,
            String key) {

        if (data == null || key == null) {
            return "";
        }

        for (Map.Entry<String, Object> entry : data.entrySet()) {

            if (entry.getKey() != null
                    && entry.getKey().equalsIgnoreCase(key)) {

                Object value = entry.getValue();

                return value == null
                        ? ""
                        : value.toString().trim();
            }
        }

        return "";
    }

    private Double parseSurrenderExcelNumber(String value) {

        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        try {
            return Double.parseDouble(value.trim());

        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String formatSurrenderExcelNumber(double value) {

        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }

    private void setSurrenderExcelCell(
            Row row,
            int column,
            String value,
            CellStyle style) {

        Cell cell = row.createCell(column);

        cell.setCellValue(
                value == null ? "" : value);

        cell.setCellStyle(style);
    }
}
