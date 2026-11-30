package com.prodata.Payoutprocess.Assignmentbased;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.prodata.Payoutprocess.Service.ActivityTrackerUnclaimAdminService;
import com.prodata.Payoutprocess.Service.ActivityTrackerUnclaimUserService;

@Controller
@RequestMapping("/activityTracker/admin/unclaim")
public class ActivityTrackerUnclaimController {

    @Autowired
    private ActivityTrackerUnclaimAdminService unclaimService;

    @Autowired
    private ActivityTrackerUnclaimUserService unclaimUserService;

    private boolean isAdmin(HttpSession session) {
        return session != null
                && "ADMIN".equalsIgnoreCase(
                        String.valueOf(session.getAttribute("activityTrackerRole")));
    }

    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ADMIN PAGE
    @GetMapping
    public String unclaimAdminPage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute("activities", unclaimService.getActivities());
        model.addAttribute("employees", unclaimService.getEmployees());

        return "activityTrackerUnclaimAdmin";
    }

    // DATE-WISE DATA
    @GetMapping("/data")
    @ResponseBody
    public ResponseEntity<?> getUnclaimData(
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        if (!isValidDate(date)) {
            return ResponseEntity.badRequest().body("Invalid date");
        }

        Map<String, Object> result = new HashMap<String, Object>();

     // DATE-WISE DATA
        result.put("activities", unclaimService.getActivities());
        result.put("employees", unclaimService.getEmployees());
        result.put("entries", unclaimService.getEntries(date));

        return ResponseEntity.ok(result);
    }

    // USER HOURS
    @GetMapping("/user-hours")
    @ResponseBody
    public ResponseEntity<?> getUnclaimUserHours(
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        if (!isValidDate(date)) {
            return ResponseEntity.badRequest().body("Invalid date");
        }

        return ResponseEntity.ok(unclaimService.getUserHours(date));
    }

    // SAVE ADMIN CHANGES
    @PostMapping("/save")
    @ResponseBody
    public ResponseEntity<?> saveUnclaimEntry(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        try {
            if (request == null
                    || request.get("activityId") == null
                    || request.get("employeeId") == null
                    || request.get("activityDate") == null) {

                return ResponseEntity.badRequest().body("Missing required fields");
            }

            long activityId = Long.parseLong(
                    String.valueOf(request.get("activityId")));

            String employeeId = String.valueOf(request.get("employeeId"));
            String activityDate = String.valueOf(request.get("activityDate"));

            if (!isValidDate(activityDate)) {
                return ResponseEntity.badRequest().body("Invalid date");
            }

            BigDecimal employeeValue = toBigDecimal(request.get("employeeValue"));
            BigDecimal activityTime = toBigDecimal(request.get("activityTime"));

            String remarks = request.get("remarks") == null
                    ? null : String.valueOf(request.get("remarks"));

            unclaimService.saveEntry(
                    activityId,
                    employeeId,
                    activityDate,
                    employeeValue,
                    activityTime,
                    remarks
            );
            Map<String, Object> response = new HashMap<String, Object>();
            response.put("success", true);
            response.put("message", "Unclaim entry saved successfully");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // HISTORICAL EMPLOYEE PAGE
    @GetMapping("/employee-view")
    public String unclaimEmployeeView(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        if (!isValidDate(date)
                || !LocalDate.parse(date).isBefore(
                        LocalDate.now(ZoneId.of("Asia/Kolkata")))) {
            return "redirect:/activityTracker/admin/unclaim";
        }

        String employeeName =
                unclaimUserService.getHistoricalEmployeeName(employeeId);

        if (employeeName == null) {
            return "redirect:/activityTracker/admin/unclaim";
        }

        model.addAttribute("employeeId", employeeId);
        model.addAttribute("employeeName", employeeName);
        model.addAttribute("activityDate", date);
        model.addAttribute("selectedDate", date);
        model.addAttribute("readOnly", true);

        return "activityTrackerUnclaimUser";
    }

    // HISTORICAL EMPLOYEE DATA
    @GetMapping("/employee-view/data")
    @ResponseBody
    public ResponseEntity<?> getUnclaimHistoricalData(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        if (!isValidDate(date)
                || !LocalDate.parse(date).isBefore(
                        LocalDate.now(ZoneId.of("Asia/Kolkata")))) {
            return ResponseEntity.badRequest().body("Invalid historical date");
        }

        try {
            Map<String, Object> data =
                    unclaimUserService.getHistoricalTrackerData(
                            employeeId, Date.valueOf(date));

            data.put("employeeName",
                    unclaimUserService.getHistoricalEmployeeName(employeeId));
            data.put("date", date);
            data.put("readOnly", true);

            return ResponseEntity.ok(data);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // EXCEL DOWNLOAD
    @GetMapping("/download")
    public void downloadUnclaimExcel(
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
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date");
            return;
        }

        List<Map<String, Object>> activities = unclaimService.getActivities();
        List<Map<String, Object>> employees = unclaimService.getEmployees();
        List<Map<String, Object>> entries = unclaimService.getEntries(date);

        Map<String, Map<String, Object>> entryMap =
                new HashMap<String, Map<String, Object>>();

        for (Map<String, Object> entry : entries) {
            String key = excelValue(entry, "activity_id") + "|"
                    + excelValue(entry, "actual_employee_id");
            entryMap.put(key, entry);
        }

        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-Disposition",
                "attachment; filename=Unclaim_Tracker_" + date + ".xls");

        HSSFWorkbook workbook = new HSSFWorkbook();

        try {
            Sheet sheet = workbook.createSheet("Unclaim Tracker");

            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFillForegroundColor(IndexedColors.TEAL.getIndex());
            headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
            headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
            headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            headerStyle.setWrapText(true);

            Font font = workbook.createFont();
            font.setBoldweight(Font.BOLDWEIGHT_BOLD);
            font.setColor(IndexedColors.WHITE.getIndex());
            headerStyle.setFont(font);

            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
            dataStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
            dataStyle.setAlignment(CellStyle.ALIGN_CENTER);
            dataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            dataStyle.setWrapText(true);

            CellStyle totalStyle = workbook.createCellStyle();
            totalStyle.cloneStyleFrom(headerStyle);

            String[] headers = {
                    "Sr. No.", "Activities", "Productivity",
                    "Avg Volume", "Actual Processing Time (Min)", "Automation"
            };

            Row header = sheet.createRow(0);
            header.setHeightInPoints(35);

            int column = 0;
            for (String value : headers) {
                Cell cell = header.createCell(column++);
                cell.setCellValue(value);
                cell.setCellStyle(headerStyle);
            }

            for (Map<String, Object> employee : employees) {
                Cell nameCell = header.createCell(column++);
                nameCell.setCellValue(excelValue(employee, "employee_name"));
                nameCell.setCellStyle(headerStyle);

                Cell timeCell = header.createCell(column++);
                timeCell.setCellValue("Activity Time");
                timeCell.setCellStyle(headerStyle);
            }

            Map<String, Double> totals = new HashMap<String, Double>();

            for (Map<String, Object> employee : employees) {
                totals.put(excelValue(employee, "actual_employee_id"), 0.0);
            }

            int rowNumber = 1;

            for (Map<String, Object> activity : activities) {

                Row row = sheet.createRow(rowNumber++);

                String srNo = excelValue(activity, "source_sr_no");
                String activityId = excelValue(activity, "activity_id");
                String activityName = excelValue(activity, "activity_name");
                String activityType = excelValue(activity, "activity_type");
                String avgVolume = excelValue(activity, "average_volume");
                String standardTime = excelValue(activity, "standard_time_minutes");
                String automation = excelValue(activity, "automation");

                boolean isOther =
                        "other activity".equalsIgnoreCase(activityName.trim());

                boolean isManual = "-".equals(activityType.trim());

                int col = 0;

                setCell(row, col++, srNo, dataStyle);
                setCell(row, col++, activityName, dataStyle);
                setCell(row, col++, activityType, dataStyle);
                setCell(row, col++, avgVolume, dataStyle);
                setCell(row, col++, standardTime, dataStyle);
                setCell(row, col++, automation, dataStyle);

                for (Map<String, Object> employee : employees) {

                    String employeeId =
                            excelValue(employee, "actual_employee_id");

                    Map<String, Object> entry =
                            entryMap.get(activityId + "|" + employeeId);

                    String completedVolume = entry == null ? ""
                            : excelValue(entry, "completed_volume");

                    String savedTime = entry == null ? ""
                            : excelValue(entry, "actual_time_minutes");

                    String remarks = entry == null ? ""
                            : excelValue(entry, "remarks");

                    String employeeValue = "";
                    String activityTime = "";
                    double calculatedTime = 0.0;
                    boolean validTime = false;

                    if (isOther) {
                        employeeValue = remarks;
                        Double manualTime = parseNumber(savedTime);

                        if (manualTime != null) {
                            calculatedTime = manualTime;
                            activityTime = formatNumber(manualTime);
                            validTime = true;
                        }

                    } else if (isManual) {
                        Double manualTime = parseNumber(savedTime);

                        if (manualTime != null) {
                            calculatedTime = manualTime;
                            activityTime = formatNumber(manualTime);
                            validTime = true;
                        }

                    } else {
                        employeeValue = completedVolume;

                        Double volume = parseNumber(completedVolume);
                        Double standard = parseNumber(standardTime);
                        Double average = parseNumber(avgVolume);

                        if (volume != null && standard != null) {

                            // Bulk and Unclaim Bulk/Individual:
                            // both use fixed standard processing time.
                            if ("bulk".equalsIgnoreCase(activityType.trim())
                                    || "bulk/individual".equalsIgnoreCase(
                                            activityType.trim())) {

                                calculatedTime = standard;
                                activityTime = formatNumber(calculatedTime);
                                validTime = true;

                            } else if ("individual".equalsIgnoreCase(
                                    activityType.trim())
                                    && average != null && average > 0) {

                                calculatedTime = (standard / average) * volume;
                                calculatedTime = BigDecimal.valueOf(calculatedTime)
                                        .setScale(2, RoundingMode.HALF_UP)
                                        .doubleValue();

                                activityTime = formatNumber(calculatedTime);
                                validTime = true;
                            }
                        }
                    }

                    setCell(row, col++, employeeValue, dataStyle);
                    setCell(row, col++, activityTime, dataStyle);

                    if (validTime) {
                        totals.put(employeeId,
                                totals.get(employeeId) + calculatedTime);
                    }
                }
            }

            // TOTAL MINUTES
            int totalRowNo = rowNumber++;
            Row totalRow = sheet.createRow(totalRowNo);

            Cell totalLabel = totalRow.createCell(0);
            totalLabel.setCellValue("Total Minutes");
            totalLabel.setCellStyle(totalStyle);

            sheet.addMergedRegion(new CellRangeAddress(
                    totalRowNo, totalRowNo, 0, 5));

            int totalCol = 6;

            for (Map<String, Object> employee : employees) {
                String employeeId = excelValue(employee, "actual_employee_id");
                double total = BigDecimal.valueOf(totals.get(employeeId))
                        .setScale(2, RoundingMode.HALF_UP).doubleValue();

                Cell dash = totalRow.createCell(totalCol++);
                dash.setCellValue("-");
                dash.setCellStyle(totalStyle);

                Cell minutes = totalRow.createCell(totalCol++);
                minutes.setCellValue(total);
                minutes.setCellStyle(totalStyle);
            }

            // TOTAL HOURS
            int hoursRowNo = rowNumber;
            Row hoursRow = sheet.createRow(hoursRowNo);

            Cell hoursLabel = hoursRow.createCell(0);
            hoursLabel.setCellValue("Total Hours");
            hoursLabel.setCellStyle(totalStyle);

            sheet.addMergedRegion(new CellRangeAddress(
                    hoursRowNo, hoursRowNo, 0, 5));

            totalCol = 6;

            for (Map<String, Object> employee : employees) {
                String employeeId = excelValue(employee, "actual_employee_id");
                double total = totals.get(employeeId);
                long hours = (long) Math.ceil(total / 60.0);

                Cell dash = hoursRow.createCell(totalCol++);
                dash.setCellValue("-");
                dash.setCellStyle(totalStyle);

                Cell hourCell = hoursRow.createCell(totalCol++);
                hourCell.setCellValue(hours);
                hourCell.setCellStyle(totalStyle);
            }

            sheet.setColumnWidth(0, 12 * 256);
            sheet.setColumnWidth(1, 35 * 256);
            sheet.setColumnWidth(2, 16 * 256);
            sheet.setColumnWidth(3, 14 * 256);
            sheet.setColumnWidth(4, 24 * 256);
            sheet.setColumnWidth(5, 16 * 256);

            for (int i = 6; i < 6 + employees.size() * 2; i++) {
                sheet.setColumnWidth(i, 18 * 256);
            }

            sheet.createFreezePane(2, 1);
            workbook.write(response.getOutputStream());
            response.flushBuffer();

        } finally {
           
        }
    }

    // HELPERS
    private BigDecimal toBigDecimal(Object value) {
        if (value == null || String.valueOf(value).trim().isEmpty()) {
            return null;
        }
        return new BigDecimal(String.valueOf(value).trim());
    }

    private String excelValue(Map<String, Object> data, String key) {
        if (data == null) {
            return "";
        }

        for (Map.Entry<String, Object> entry : data.entrySet()) {
            if (entry.getKey() != null
                    && entry.getKey().equalsIgnoreCase(key)) {
                return entry.getValue() == null
                        ? "" : entry.getValue().toString().trim();
            }
        }
        return "";
    }

    private Double parseNumber(String value) {
        try {
            return value == null || value.trim().isEmpty()
                    ? null : Double.parseDouble(value.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private String formatNumber(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }

    private void setCell(
            Row row, int column, String value, CellStyle style) {

        Cell cell = row.createCell(column);
        cell.setCellValue(value == null ? "" : value);
        cell.setCellStyle(style);
    }
}
