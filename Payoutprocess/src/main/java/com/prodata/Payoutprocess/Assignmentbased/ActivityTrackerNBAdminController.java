package com.prodata.Payoutprocess.Assignmentbased;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.math.RoundingMode;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.prodata.Payoutprocess.Service.ActivityTrackerNBAdminService;

import java.sql.Date;
import org.springframework.ui.Model;
import com.prodata.Payoutprocess.Service.ActivityTrackerNBUserService;

@Controller
@RequestMapping("/activityTracker/admin/nb")
public class ActivityTrackerNBAdminController {

    @Autowired
    private ActivityTrackerNBAdminService service;
    
    @Autowired
    private ActivityTrackerNBUserService userService;

    // ADMIN LOGIN CHECK
    private boolean isAdmin(HttpSession session) {
        Object role = session.getAttribute("activityTrackerRole");

        return role != null
                && "ADMIN".equalsIgnoreCase(role.toString());
    }

    // DATE VALIDATION
    private boolean validDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // CHECK EMPLOYEE BELONGS TO NEW BUSINESS
    private boolean isNBEmployee(String employeeId) {

        if (employeeId == null || employeeId.trim().isEmpty()) {
            return false;
        }

        List<Map<String, Object>> employees = service.getEmployees();

        for (Map<String, Object> employee : employees) {

            Object id = employee.get("actual_employee_id");

            if (id != null
                    && employeeId.trim().equals(id.toString().trim())) {
                return true;
            }
        }

        return false;
    }

    // CHECK ACTIVITY BELONGS TO NEW BUSINESS
    private boolean isNBActivity(long activityId) {

        List<Map<String, Object>> activities = service.getActivities();

        for (Map<String, Object> activity : activities) {

            Object id = activity.get("activity_id");

            if (id != null
                    && activityId == Long.parseLong(id.toString())) {
                return true;
            }
        }

        return false;
    }

    // GET NB TRACKER DATA
    @GetMapping("/data")
    @ResponseBody
    public ResponseEntity<?> getNBData(
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required.");
        }

        if (!validDate(date)) {
            return ResponseEntity.badRequest()
                    .body("Invalid date.");
        }

        Map<String, Object> response =
                new HashMap<String, Object>();

        response.put("activities", service.getActivities());
        response.put("employees", service.getEmployees());
        response.put("entries", service.getEntries(date));

        return ResponseEntity.ok(response);
    }

    // GET USER HOURS
    @GetMapping("/user-hours")
    @ResponseBody
    public ResponseEntity<?> getNBUserHours(
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required.");
        }

        if (!validDate(date)) {
            return ResponseEntity.badRequest()
                    .body("Invalid date.");
        }

        return ResponseEntity.ok(service.getUserHours(date));
    }

    // SAVE NB ENTRY
    @PostMapping("/save")
    @ResponseBody
    public ResponseEntity<?> saveNBEntry(
            @RequestBody Map<String, Object> request,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required.");
        }

        try {

            if (request == null
                    || request.get("activityId") == null
                    || request.get("employeeId") == null
                    || request.get("activityDate") == null) {

                return ResponseEntity.badRequest()
                        .body("Required entry details are missing.");
            }

            long activityId = Long.parseLong(
                    request.get("activityId").toString());

            String employeeId =
                    request.get("employeeId").toString().trim();

            String date =
                    request.get("activityDate").toString().trim();

            if (!validDate(date)) {
                return ResponseEntity.badRequest()
                        .body("Invalid date.");
            }

            // VALIDATE NB EMPLOYEE
            if (!isNBEmployee(employeeId)) {
                return ResponseEntity.badRequest()
                        .body("Invalid New Business employee.");
            }

            // VALIDATE NB ACTIVITY
            if (!isNBActivity(activityId)) {
                return ResponseEntity.badRequest()
                        .body("Invalid New Business activity.");
            }

            BigDecimal employeeValue =
                    toDecimal(request.get("employeeValue"));

            BigDecimal activityTime =
                    toDecimal(request.get("activityTime"));

            String remarks = request.get("remarks") == null
                    ? null
                    : request.get("remarks").toString();

            service.saveEntry(
                    activityId,
                    employeeId,
                    date,
                    employeeValue,
                    activityTime,
                    remarks
            );

            Map<String, String> result =
                    new HashMap<String, String>();

            result.put(
                    "message",
                    "New Business entry saved successfully."
            );

            return ResponseEntity.ok(result);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest()
                    .body("Unable to save NB entry: " + e.getMessage());
        }
    }

    // DECIMAL CONVERSION
    private BigDecimal toDecimal(Object value) {

        if (value == null || value.toString().trim().isEmpty()) {
            return null;
        }

        return new BigDecimal(value.toString().trim());
    }

    // DOWNLOAD NB EXCEL

@GetMapping("/download")
public void downloadNBExcel(
        @RequestParam(value = "date", required = false) String date,
        HttpSession session,
        HttpServletResponse response) throws IOException {

    if (!isAdmin(session)) {
        response.sendRedirect(
                session.getServletContext().getContextPath()
                + "/activityTracker/login"
        );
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
                + "/activityTracker/admin"
        );
        return;
    }

    String selectedDateString = selectedDate.toString();

    List<Map<String, Object>> activities =
            service.getActivities();

    List<Map<String, Object>> employees =
            service.getEmployees();

    List<Map<String, Object>> entries =
            service.getEntries(selectedDateString);

    // ENTRY MAP
    Map<String, Map<String, Object>> entryMap =
            new HashMap<String, Map<String, Object>>();

    for (Map<String, Object> entry : entries) {

        String key = entry.get("activity_id") + "|"
                + entry.get("actual_employee_id");

        entryMap.put(key, entry);
    }

    response.setContentType("application/vnd.ms-excel");

    response.setHeader(
            "Content-Disposition",
            "attachment; filename=New_Business_Tracker_"
            + selectedDateString + ".xls"
    );

    HSSFWorkbook workbook = new HSSFWorkbook();

    try {

        Sheet sheet = workbook.createSheet("New Business");

        // HEADER STYLE - SAME AS SRU / SURRENDER
        CellStyle headerStyle = workbook.createCellStyle();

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

        headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);

        headerFont.setColor(
                IndexedColors.WHITE.getIndex());

        headerStyle.setFont(headerFont);

        // ACTIVITY ROW STYLE - LIGHT GREEN
        CellStyle dataStyle = workbook.createCellStyle();

        dataStyle.setFillForegroundColor(
                IndexedColors.LIGHT_GREEN.getIndex());

        dataStyle.setFillPattern(
                CellStyle.SOLID_FOREGROUND);

        dataStyle.setAlignment(
                CellStyle.ALIGN_CENTER);

        dataStyle.setVerticalAlignment(
                CellStyle.VERTICAL_CENTER);

        dataStyle.setWrapText(true);

        // TOTAL STYLE
        CellStyle totalStyle = workbook.createCellStyle();

        totalStyle.cloneStyleFrom(headerStyle);

        // HEADER ROW
        Row header = sheet.createRow(0);

        header.setHeightInPoints(35);

        String[] fixedHeaders = {
            "Sr. No.",
            "Activities",
            "Productivity",
            "Avg Volume",
            "Actual Processing Time (Min)",
            "Automation"
        };

        int col = 0;

        for (String heading : fixedHeaders) {

            Cell cell = header.createCell(col++);

            cell.setCellValue(heading);

            cell.setCellStyle(headerStyle);
        }

        // DYNAMIC EMPLOYEE HEADERS
        for (Map<String, Object> employee : employees) {

            Cell valueCell = header.createCell(col++);

            valueCell.setCellValue(
                    employee.get("employee_name") == null
                    ? ""
                    : employee.get("employee_name").toString()
            );

            valueCell.setCellStyle(headerStyle);

            Cell timeCell = header.createCell(col++);

            timeCell.setCellValue("Activity Time");

            timeCell.setCellStyle(headerStyle);
        }

        // INITIALIZE EMPLOYEE TOTALS
        Map<String, Double> totals =
                new HashMap<String, Double>();

        for (Map<String, Object> employee : employees) {

            String id =
                    employee.get("actual_employee_id").toString();

            totals.put(id, 0.0);
        }

        int rowNo = 1;

        // ACTIVITY ROWS
        for (Map<String, Object> activity : activities) {

            Row row = sheet.createRow(rowNo++);

            String activityId =
                    activity.get("activity_id").toString();

            String name = activity.get("activity_name") == null
                    ? ""
                    : activity.get("activity_name").toString();

            String type = activity.get("activity_type") == null
                    ? ""
                    : activity.get("activity_type").toString();

            Object[] fixedValues = {
                activity.get("source_sr_no"),
                name,
                type,
                activity.get("average_volume"),
                activity.get("standard_time_minutes"),
                activity.get("automation")
            };

            // FIXED ACTIVITY COLUMNS
            for (int i = 0; i < fixedValues.length; i++) {

                Cell cell = row.createCell(i);

                cell.setCellValue(
                        fixedValues[i] == null
                        ? ""
                        : fixedValues[i].toString()
                );

                cell.setCellStyle(dataStyle);
            }

            col = 6;

            // EMPLOYEE VALUES AND ACTIVITY TIME
            for (Map<String, Object> employee : employees) {

                String employeeId =
                        employee.get("actual_employee_id").toString();

                Map<String, Object> entry =
                        entryMap.get(activityId + "|" + employeeId);

                String employeeValue = "";
                String time = "";

                if (entry != null) {

                    Object volume =
                            entry.get("completed_volume");

                    Object savedTime =
                            entry.get("actual_time_minutes");

                    Object remarks =
                            entry.get("remarks");

                    // OTHER ACTIVITY
                    if ("other activity".equalsIgnoreCase(name.trim())) {

                        employeeValue = remarks == null
                                ? ""
                                : remarks.toString();

                        time = savedTime == null
                                ? ""
                                : savedTime.toString();

                        if (savedTime != null
                                && !savedTime.toString().trim().isEmpty()) {

                            double manualMinutes =
                                    Double.parseDouble(
                                            savedTime.toString());

                            totals.put(
                                    employeeId,
                                    totals.get(employeeId) + manualMinutes
                            );
                        }

                    } else {

                        // NORMAL ACTIVITIES
                        employeeValue = volume == null
                                ? ""
                                : volume.toString();

                        BigDecimal calculated =
                                calculateExcelTime(activity, volume);

                        if (calculated != null) {

                            time = calculated.toPlainString();

                            totals.put(
                                    employeeId,
                                    totals.get(employeeId)
                                    + calculated.doubleValue()
                            );
                        }
                    }
                }

                // EMPLOYEE VALUE
                Cell valueCell = row.createCell(col++);

                valueCell.setCellValue(employeeValue);

                valueCell.setCellStyle(dataStyle);

                // ACTIVITY TIME
                Cell timeCell = row.createCell(col++);

                timeCell.setCellValue(time);

                timeCell.setCellStyle(dataStyle);
            }
        }

        // TOTAL MINUTES ROW
        int totalRowNo = rowNo++;

        Row totalRow = sheet.createRow(totalRowNo);

        Cell totalLabel = totalRow.createCell(0);

        totalLabel.setCellValue("Total Minutes");

        totalLabel.setCellStyle(totalStyle);

        sheet.addMergedRegion(
                new CellRangeAddress(
                        totalRowNo, totalRowNo, 0, 5
                )
        );

        col = 6;

        for (Map<String, Object> employee : employees) {

            String id =
                    employee.get("actual_employee_id").toString();

            double totalMinutes = BigDecimal.valueOf(totals.get(id))
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();

            Cell dash = totalRow.createCell(col++);

            dash.setCellValue("-");

            dash.setCellStyle(totalStyle);

            Cell minutes = totalRow.createCell(col++);

            minutes.setCellValue(totalMinutes);

            minutes.setCellStyle(totalStyle);
        }

        // TOTAL HOURS ROW
        Row hoursRow = sheet.createRow(rowNo);

        Cell hoursLabel = hoursRow.createCell(0);

        hoursLabel.setCellValue("Total Hours");

        hoursLabel.setCellStyle(totalStyle);

        sheet.addMergedRegion(
                new CellRangeAddress(
                        rowNo, rowNo, 0, 5
                )
        );

        col = 6;

        for (Map<String, Object> employee : employees) {

            String id =
                    employee.get("actual_employee_id").toString();

            long totalHours =
                    (long) Math.ceil(totals.get(id) / 60.0);

            Cell dash = hoursRow.createCell(col++);

            dash.setCellValue("-");

            dash.setCellStyle(totalStyle);

            Cell hours = hoursRow.createCell(col++);

            hours.setCellValue(totalHours);

            hours.setCellStyle(totalStyle);
        }

        // COLUMN WIDTHS 
        sheet.setColumnWidth(0, 12 * 256);

        sheet.setColumnWidth(1, 35 * 256);

        sheet.setColumnWidth(2, 16 * 256);

        sheet.setColumnWidth(3, 14 * 256);

        sheet.setColumnWidth(4, 24 * 256);

        sheet.setColumnWidth(5, 16 * 256);

        for (int i = 6; i < 6 + (employees.size() * 2); i++) {

            sheet.setColumnWidth(i, 18 * 256);
        }

        // FREEZE FIRST TWO COLUMNS AND HEADER
        sheet.createFreezePane(2, 1);

        // WRITE EXCEL
        workbook.write(response.getOutputStream());

        response.flushBuffer();

    } finally {
        // Workbook response has been written.
    }
}


    // CALCULATE ACTIVITY TIME
    private BigDecimal calculateExcelTime(
            Map<String, Object> activity,
            Object employeeValue) {

        if (employeeValue == null
                || employeeValue.toString().trim().isEmpty()) {

            return null;
        }

        BigDecimal value =
                new BigDecimal(employeeValue.toString());

        String type = activity.get("activity_type") == null
                ? ""
                : activity.get("activity_type").toString();

        BigDecimal standard =
                activity.get("standard_time_minutes") == null
                ? null
                : new BigDecimal(
                        activity.get("standard_time_minutes").toString()
                );

        // BULK
        if ("bulk".equalsIgnoreCase(type.trim())) {
            return standard;
        }

        // INDIVIDUAL
        if ("individual".equalsIgnoreCase(type.trim())) {

            BigDecimal average =
                    activity.get("average_volume") == null
                    ? null
                    : new BigDecimal(
                            activity.get("average_volume").toString()
                    );

            if (standard == null
                    || average == null
                    || average.compareTo(BigDecimal.ZERO) <= 0) {

                return null;
            }

            return standard.divide(
                    average,
                    6,
                    BigDecimal.ROUND_HALF_UP
            )
            .multiply(value)
            .setScale(2, BigDecimal.ROUND_HALF_UP);
        }

        return null;
    }
    


    // OPEN HISTORICAL NB EMPLOYEE TRACKER
    @GetMapping("/employee-view")
    public String viewNBEmployeeTracker(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/activityTracker/login";
        }

        if (!validDate(date) || !isNBEmployee(employeeId)) {
            return "redirect:/activityTracker/admin";
        }

        String employeeName = "";

        List<Map<String, Object>> employees = service.getEmployees();

        for (Map<String, Object> employee : employees) {

            Object id = employee.get("actual_employee_id");

            if (id != null
                    && employeeId.trim().equals(id.toString().trim())) {

                Object name = employee.get("employee_name");

                employeeName = name == null ? "" : name.toString();
                break;
            }
        }

        model.addAttribute("employeeName", employeeName);

        // JSP uses ${employeeId}, so keep this exact attribute name.
        model.addAttribute("employeeId", employeeId.trim());

        model.addAttribute("selectedDate", date);
        model.addAttribute("readOnly", true);

        return "activityTrackerNBUser";
    }


    // GET HISTORICAL NB EMPLOYEE TRACKER DATA
    @GetMapping("/employee-view/data")
    @ResponseBody
    public ResponseEntity<?> getNBHistoricalEmployeeData(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("date") String date,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required.");
        }

        if (!validDate(date)) {
            return ResponseEntity.badRequest()
                    .body("Invalid date.");
        }

        if (!isNBEmployee(employeeId)) {
            return ResponseEntity.badRequest()
                    .body("Invalid New Business employee.");
        }

        try {

            Map<String, Object> result = userService.getTrackerData(
                    employeeId.trim(),
                    Date.valueOf(date)
            );

            result.put("date", date);

            return ResponseEntity.ok(result);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unable to load historical New Business tracker.");
        }
    }
    
}
