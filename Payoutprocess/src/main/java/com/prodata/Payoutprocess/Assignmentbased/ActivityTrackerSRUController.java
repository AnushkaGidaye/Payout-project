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
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.prodata.Payoutprocess.Service.ActivityTrackerSRUService;
import com.prodata.Payoutprocess.Service.ActivityTrackerSRUUserService;

@Controller
@RequestMapping("/activityTracker/admin/sru")
public class ActivityTrackerSRUController {

    @Autowired
    private ActivityTrackerSRUService activityTrackerSRUService;

    @Autowired
    private ActivityTrackerSRUUserService sruUserService;

    private boolean isAdmin(HttpSession session) {
        Object role = session.getAttribute("activityTrackerRole");
        return role != null && "ADMIN".equalsIgnoreCase(role.toString());
    }

    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Existing standalone SRU page
    @GetMapping
    public String sruAdminPage(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        model.addAttribute("activities",
                activityTrackerSRUService.getSRUActivities());

        model.addAttribute("employees",
                activityTrackerSRUService.getSRUEmployees());

        return "activityTrackerSRUAdmin";
    }

    // Load activities, employees and saved entries for selected date
    @GetMapping("/data")
    @ResponseBody
    public ResponseEntity<?> getSRUData(
            @RequestParam("date") String activityDate,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        if (!isValidDate(activityDate)) {
            return ResponseEntity.badRequest().body("Invalid date");
        }

        Map<String, Object> response = new HashMap<String, Object>();

        response.put("activities",
                activityTrackerSRUService.getSRUActivities());

        response.put("employees",
                activityTrackerSRUService.getSRUEmployees());

        response.put("entries",
                activityTrackerSRUService.getSRUEntries(activityDate));

        return ResponseEntity.ok(response);
    }

    // Load employee-wise User Hours for selected date
    @GetMapping("/user-hours")
    @ResponseBody
    public ResponseEntity<?> getSRUUserHours(
            @RequestParam("date") String activityDate,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        if (!isValidDate(activityDate)) {
            return ResponseEntity.badRequest().body("Invalid date");
        }

        List<Map<String, Object>> userHours =
                activityTrackerSRUService.getSRUUserHours(activityDate);

        return ResponseEntity.ok(userHours);
    }

    // Save or update one employee's activity entry
    @PostMapping("/save")
    @ResponseBody
    public ResponseEntity<?> saveSRUEntry(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        try {
            long activityId = Long.parseLong(
                    request.get("activityId").toString());

            String employeeId =
                    request.get("employeeId").toString();

            String activityDate =
                    request.get("activityDate").toString();

            if (!isValidDate(activityDate)) {
                return ResponseEntity.badRequest().body("Invalid date");
            }

            BigDecimal employeeValue =
                    toBigDecimal(request.get("employeeValue"));

            BigDecimal activityTime =
                    toBigDecimal(request.get("activityTime"));

            String remarks = request.get("remarks") == null
                    ? null : request.get("remarks").toString();

            if (employeeId.trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body("Employee ID is required");
            }

            activityTrackerSRUService.saveSRUEntry(
                    activityId,
                    employeeId,
                    activityDate,
                    employeeValue,
                    activityTime,
                    remarks
            );

            Map<String, String> response =
                    new HashMap<String, String>();

            response.put("message", "SRU entry saved successfully");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Unable to save SRU entry: " + e.getMessage());
        }
    }

    private BigDecimal toBigDecimal(Object value) {

        if (value == null || value.toString().trim().isEmpty()) {
            return null;
        }

        return new BigDecimal(value.toString());
    }

    /*
     * Download SRU Admin tracker for the selected date.
     * Apache POI 3.9 compatible: creates an .xls workbook using HSSFWorkbook.
     */
    @GetMapping("/download")
    public void downloadSRUExcel(
            @RequestParam(value = "date", required = false) String date,
            HttpSession session,
            HttpServletResponse response) throws IOException {

        if (!isAdmin(session)) {
            response.sendRedirect(
                    session.getServletContext().getContextPath()
                            + "/activityTracker/login");
            return;
        }

        LocalDate selectedDate;

        try {
            selectedDate = (date == null || date.trim().isEmpty())
                    ? LocalDate.now(ZoneId.of("Asia/Kolkata"))
                    : LocalDate.parse(date.trim());
        } catch (Exception e) {
            response.sendRedirect(
                    session.getServletContext().getContextPath()
                            + "/activityTracker/admin/sru");
            return;
        }

        String selectedDateString = selectedDate.toString();

        List<Map<String, Object>> activities =
                activityTrackerSRUService.getSRUActivities();

        List<Map<String, Object>> employees =
                activityTrackerSRUService.getSRUEmployees();

        List<Map<String, Object>> entries =
                activityTrackerSRUService.getSRUEntries(selectedDateString);

        Map<String, Map<String, Object>> entryMap =
                new HashMap<String, Map<String, Object>>();

        for (Map<String, Object> entry : entries) {
            String activityId = getExcelValue(entry, "activity_id");
            String employeeId = getExcelValue(entry, "actual_employee_id");
            entryMap.put(activityId + "|" + employeeId, entry);
        }

        response.setContentType("application/vnd.ms-excel");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=SRU_Tracker_"
                        + selectedDateString + ".xls");

        HSSFWorkbook workbook = new HSSFWorkbook();

        try {
            Sheet sheet = workbook.createSheet("SRU Tracker");

            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFillForegroundColor(IndexedColors.TEAL.getIndex());
            headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
            headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
            headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            headerStyle.setWrapText(true);

            Font headerFont = workbook.createFont();
            headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            headerStyle.setFont(headerFont);

         // Light Parrot Green style for Activity Rows
            CellStyle dataStyle = workbook.createCellStyle();

            dataStyle.setFillForegroundColor(
                    IndexedColors.LIGHT_GREEN.getIndex());

            dataStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

            dataStyle.setAlignment(CellStyle.ALIGN_CENTER);
            dataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            dataStyle.setWrapText(true);

            CellStyle totalStyle = workbook.createCellStyle();
            totalStyle.cloneStyleFrom(headerStyle);

            Row headerRow = sheet.createRow(0);
            headerRow.setHeightInPoints(35);

            String[] fixedHeaders = {
                    "Sr. No.",
                    "Activities",
                    "Productivity",
                    "Avg Volume",
                    "Actual Processing Time (Min)",
                    "Automation"
            };

            int column = 0;

            for (String header : fixedHeaders) {
                Cell cell = headerRow.createCell(column++);
                cell.setCellValue(header);
                cell.setCellStyle(headerStyle);
            }

            for (Map<String, Object> employee : employees) {
                String employeeName = getExcelValue(employee, "employee_name");

                Cell employeeCell = headerRow.createCell(column++);
                employeeCell.setCellValue(employeeName);
                employeeCell.setCellStyle(headerStyle);

                Cell timeCell = headerRow.createCell(column++);
                timeCell.setCellValue("Activity Time");
                timeCell.setCellStyle(headerStyle);
            }

            Map<String, Double> employeeTotalMinutes =
                    new HashMap<String, Double>();

            for (Map<String, Object> employee : employees) {
                String employeeId =
                        getExcelValue(employee, "actual_employee_id");
                employeeTotalMinutes.put(employeeId, 0.0);
            }

            int rowNumber = 1;

            for (Map<String, Object> activity : activities) {
                Row row = sheet.createRow(rowNumber++);

                String activityId = getExcelValue(activity, "activity_id");
                String srNo = getExcelValue(activity, "source_sr_no");
                String activityName = getExcelValue(activity, "activity_name");
                String activityType = getExcelValue(activity, "activity_type");
                String averageVolume = getExcelValue(activity, "average_volume");
                String standardTime =
                        getExcelValue(activity, "standard_time_minutes");
                String automation = getExcelValue(activity, "automation");

                boolean isOther =
                        "other activity".equalsIgnoreCase(activityName.trim());

                boolean isManual = "-".equals(activityType.trim());

                int col = 0;
                setExcelCell(row, col++, srNo, dataStyle);
                setExcelCell(row, col++, activityName, dataStyle);
                setExcelCell(row, col++, activityType, dataStyle);
                setExcelCell(row, col++, averageVolume, dataStyle);
                setExcelCell(row, col++, standardTime, dataStyle);
                setExcelCell(row, col++, automation, dataStyle);

                for (Map<String, Object> employee : employees) {
                    String employeeId =
                            getExcelValue(employee, "actual_employee_id");

                    Map<String, Object> entry =
                            entryMap.get(activityId + "|" + employeeId);

                    String completedVolume = "";
                    String savedTime = "";
                    String remarks = "";

                    if (entry != null) {
                        completedVolume =
                                getExcelValue(entry, "completed_volume");
                        savedTime =
                                getExcelValue(entry, "actual_time_minutes");
                        remarks = getExcelValue(entry, "remarks");
                    }

                    String employeeValue = "";
                    String activityTime = "";
                    double calculatedTime = 0.0;
                    boolean validTime = false;

                    if (isOther) {
                        employeeValue = remarks;

                        Double manualTime = parseExcelNumber(savedTime);
                        if (manualTime != null) {
                            calculatedTime = manualTime;
                            activityTime = formatExcelNumber(manualTime);
                            validTime = true;
                        }

                    } else if (isManual) {
                        Double manualTime = parseExcelNumber(savedTime);
                        if (manualTime != null) {
                            calculatedTime = manualTime;
                            activityTime = formatExcelNumber(manualTime);
                            validTime = true;
                        }

                    } else {
                        employeeValue = completedVolume;

                        Double employeeVolume =
                                parseExcelNumber(completedVolume);
                        Double actualProcessingTime =
                                parseExcelNumber(standardTime);
                        Double avgVolume = parseExcelNumber(averageVolume);

                        if (employeeVolume != null) {
                            if ("bulk".equalsIgnoreCase(activityType.trim())) {
                                if (actualProcessingTime != null) {
                                    calculatedTime = actualProcessingTime;
                                    activityTime =
                                            formatExcelNumber(calculatedTime);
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
                                            .setScale(2, RoundingMode.HALF_UP)
                                            .doubleValue();

                                    if (calculatedTime != 0) {
                                        activityTime =
                                                formatExcelNumber(calculatedTime);
                                        validTime = true;
                                    }
                                }
                            }
                        }
                    }

                    setExcelCell(row, col++, employeeValue, dataStyle);
                    setExcelCell(row, col++, activityTime, dataStyle);

                    if (validTime) {
                        double previousTotal =
                                employeeTotalMinutes.get(employeeId);
                        employeeTotalMinutes.put(
                                employeeId, previousTotal + calculatedTime);
                    }
                }
            }

            int totalMinutesRowNumber = rowNumber++;
            Row totalMinutesRow = sheet.createRow(totalMinutesRowNumber);

            Cell totalMinutesLabel = totalMinutesRow.createCell(0);
            totalMinutesLabel.setCellValue("Total Minutes");
            totalMinutesLabel.setCellStyle(totalStyle);

            sheet.addMergedRegion(new CellRangeAddress(
                    totalMinutesRowNumber, totalMinutesRowNumber, 0, 5));

            int totalColumn = 6;

            for (Map<String, Object> employee : employees) {
                String employeeId =
                        getExcelValue(employee, "actual_employee_id");

                double totalMinutes = employeeTotalMinutes.get(employeeId);
                totalMinutes = BigDecimal.valueOf(totalMinutes)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();

                Cell dashCell = totalMinutesRow.createCell(totalColumn++);
                dashCell.setCellValue("-");
                dashCell.setCellStyle(totalStyle);

                Cell minutesCell = totalMinutesRow.createCell(totalColumn++);
                minutesCell.setCellValue(totalMinutes);
                minutesCell.setCellStyle(totalStyle);
            }

            int totalHoursRowNumber = rowNumber++;
            Row totalHoursRow = sheet.createRow(totalHoursRowNumber);

            Cell totalHoursLabel = totalHoursRow.createCell(0);
            totalHoursLabel.setCellValue("Total Hours");
            totalHoursLabel.setCellStyle(totalStyle);

            sheet.addMergedRegion(new CellRangeAddress(
                    totalHoursRowNumber, totalHoursRowNumber, 0, 5));

            totalColumn = 6;

            for (Map<String, Object> employee : employees) {
                String employeeId =
                        getExcelValue(employee, "actual_employee_id");

                double totalMinutes = employeeTotalMinutes.get(employeeId);
                long totalHours = (long) Math.ceil(totalMinutes / 60.0);

                Cell dashCell = totalHoursRow.createCell(totalColumn++);
                dashCell.setCellValue("-");
                dashCell.setCellStyle(totalStyle);

                Cell hoursCell = totalHoursRow.createCell(totalColumn++);
                hoursCell.setCellValue(totalHours);
                hoursCell.setCellStyle(totalStyle);
            }

            sheet.setColumnWidth(0, 12 * 256);
            sheet.setColumnWidth(1, 35 * 256);
            sheet.setColumnWidth(2, 16 * 256);
            sheet.setColumnWidth(3, 14 * 256);
            sheet.setColumnWidth(4, 24 * 256);
            sheet.setColumnWidth(5, 16 * 256);

            for (int i = 6; i < 6 + (employees.size() * 2); i++) {
                sheet.setColumnWidth(i, 18 * 256);
            }

            sheet.createFreezePane(2, 1);

            workbook.write(response.getOutputStream());
            response.flushBuffer();

        } finally {
            
        }
    }

    private String getExcelValue(
            Map<String, Object> data,
            String key) {

        if (data == null || key == null) {
            return "";
        }

        for (Map.Entry<String, Object> entry : data.entrySet()) {
            if (entry.getKey() != null
                    && entry.getKey().equalsIgnoreCase(key)) {
                Object value = entry.getValue();
                return value == null ? "" : value.toString().trim();
            }
        }

        return "";
    }

    private Double parseExcelNumber(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String formatExcelNumber(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }

    private void setExcelCell(
            Row row,
            int column,
            String value,
            CellStyle style) {

        Cell cell = row.createCell(column);
        cell.setCellValue(value == null ? "" : value);
        cell.setCellStyle(style);
    }

    // Open historical SRU tracker page in read-only mode
    @GetMapping("/employee-view")
    public String viewHistoricalEmployee(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        try {
            LocalDate selectedDate = LocalDate.parse(date);

            LocalDate today = LocalDate.now(
                    ZoneId.of("Asia/Kolkata"));

            if (!selectedDate.isBefore(today)) {
                return "redirect:/activityTracker/admin";
            }

            if (employeeId == null || employeeId.trim().isEmpty()) {
                return "redirect:/activityTracker/admin";
            }

            Date activityDate = Date.valueOf(selectedDate);

            String employeeName =
                    sruUserService.getHistoricalEmployeeName(employeeId);

            if (employeeName == null) {
                return "redirect:/activityTracker/admin";
            }

            Map<String, Object> trackerData =
                    sruUserService.getHistoricalTrackerData(
                            employeeId, activityDate);

            model.addAllAttributes(trackerData);

            model.addAttribute("employeeId", employeeId);
            model.addAttribute("employeeName", employeeName);
            model.addAttribute("selectedDate", date);
            model.addAttribute("readOnly", true);

            return "activityTrackerSRUUser";

        } catch (Exception ex) {
            ex.printStackTrace();
            return "redirect:/activityTracker/admin";
        }
    }

    @GetMapping("/employee-view/data")
    @ResponseBody
    public ResponseEntity<?> getHistoricalEmployeeData(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        try {
            LocalDate selectedDate = LocalDate.parse(date);

            LocalDate today = LocalDate.now(
                    ZoneId.of("Asia/Kolkata"));

            if (!selectedDate.isBefore(today)) {
                return ResponseEntity.badRequest()
                        .body("Only historical dates are allowed.");
            }

            Date activityDate = Date.valueOf(selectedDate);

            Map<String, Object> data =
                    sruUserService.getHistoricalTrackerData(
                            employeeId, activityDate);

            data.put("employeeName",
                    sruUserService.getHistoricalEmployeeName(employeeId));

            return ResponseEntity.ok(data);

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
