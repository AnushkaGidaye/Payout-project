package com.prodata.Payoutprocess.Controller;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.CoiTrackerService;
import com.prodata.Payoutprocess.Service.EmployeeService;
import com.prodata.Payoutprocess.Service.EmployeeTrackerService;
import com.prodata.Payoutprocess.model.AdminEmployeeData;
import com.prodata.Payoutprocess.model.AdminTrackerRow;
import com.prodata.Payoutprocess.model.CoiTracker;
import com.prodata.Payoutprocess.model.CoiTrackerView;
import com.prodata.Payoutprocess.model.Employee;

@Controller
public class CoiTrackerController {

    @Autowired
    private CoiTrackerService coiTrackerService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeTrackerService employeeTrackerService;

    @GetMapping("/coiTracker/user")
    public String userPage(
            @RequestParam(value = "employee", required = false) String employee,
            HttpSession session,
            Model model) {

        String role = (String) session.getAttribute("coiTrackerRole");

        // Normal USER login
        if ("USER".equalsIgnoreCase(role) && employee == null) {
            employee = (String) session.getAttribute("coiTrackerEmployee");
        }
        // ADMIN employee name ke through User UI open kar raha hai
        else if ("ADMIN".equalsIgnoreCase(role) && employee != null) {
            // employee already available
        } else {
            return "redirect:/coiTracker/login";
        }

        List<CoiTracker> trackerData = coiTrackerService.getTrackerData(employee);
        model.addAttribute("trackerData", trackerData);
        model.addAttribute("employeeName", employee);
        model.addAttribute("role", role);

        return "coiTrackerUser";
    }

    @GetMapping("/coiTracker/admin")
    public String admin(
            @RequestParam(value = "date", required = false) String date,
            HttpSession session,
            Model model) {

        String role = (String) session.getAttribute("coiTrackerRole");
        if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
            return "redirect:/coiTracker/login";
        }

        Date selectedDate;
        if (date == null || date.trim().isEmpty()) {
            selectedDate = Date.valueOf(LocalDate.now());
        } else {
            selectedDate = Date.valueOf(date);
        }

        List<Employee> activeEmployees = employeeService.getActiveEmployees();
        for (Employee employee : activeEmployees) {
            employeeTrackerService.ensureDailyTrackerRows(employee.getId(), selectedDate);
        }

        List<AdminTrackerRow> adminTrackerRows =
                employeeTrackerService.getAdminTrackerRows(selectedDate);

        Map<String, Map<String, AdminEmployeeData>> adminEmployeeDataBySrNo =
                new HashMap<String, Map<String, AdminEmployeeData>>();
        for (AdminTrackerRow adminRow : adminTrackerRows) {
            adminEmployeeDataBySrNo.put(adminRow.getSrNo(), adminRow.getEmployeeData());
        }

        // Employee values are read from the normalized table for selectedDate.
        model.addAttribute("trackerData", adminTrackerRows);
        model.addAttribute("employees", activeEmployees);
        model.addAttribute("allEmployees", employeeService.getAllEmployees());
        model.addAttribute("selectedDate", selectedDate.toString());
        Date today = Date.valueOf(LocalDate.now());
        model.addAttribute("todayDate", today.toString());
        // User Hours is enabled only for dates strictly before today.
        model.addAttribute("userHoursEnabled", selectedDate.before(today));
        model.addAttribute("adminTrackerData",
                employeeTrackerService.getAdminTrackerData(selectedDate));
        model.addAttribute("adminTrackerRows", adminTrackerRows);
        model.addAttribute("adminEmployeeDataBySrNo", adminEmployeeDataBySrNo);
        model.addAttribute("role", role);

        return "coiTrackerAdmin";
    }

    @PostMapping("/coiTracker/user/submit")
    public String submitUserData(
            @RequestParam("srNo") String[] srNo,
            @RequestParam("employeeValue") String[] employeeValue,
            @RequestParam("employeeIndProd") String[] employeeIndProd,
            HttpSession session) {

        String role = (String) session.getAttribute("coiTrackerRole");
        String employeeName = (String) session.getAttribute("coiTrackerEmployee");

        if (!"USER".equalsIgnoreCase(role) || employeeName == null) {
            return "redirect:/coiTracker/login";
        }

        if (srNo.length != employeeValue.length || srNo.length != employeeIndProd.length) {
            System.out.println("COI Tracker submit array mismatch: "
                    + "srNo=" + srNo.length
                    + ", employeeValue=" + employeeValue.length
                    + ", employeeIndProd=" + employeeIndProd.length);
            return "redirect:/coiTracker/user";
        }

        for (int i = 0; i < srNo.length; i++) {
            coiTrackerService.updateEmployeeData(
                    srNo[i], employeeName, employeeValue[i], employeeIndProd[i]);
        }

        return "redirect:/coiTracker/user";
    }

    @PostMapping("/coiTracker/admin/save")
    public String saveAdminData(
            @RequestParam("srNo") String[] srNo,
            @RequestParam("employeeName") String[] employeeName,
            @RequestParam("employeeValue") String[] employeeValue,
            @RequestParam("employeeIndProd") String[] employeeIndProd,
            @RequestParam(value = "date", required = false) String date,
            HttpSession session) {

        String role = (String) session.getAttribute("coiTrackerRole");
        if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
            return "redirect:/coiTracker/login";
        }

        Date selectedDate;
        try {
            selectedDate = (date == null || date.trim().isEmpty())
                    ? Date.valueOf(LocalDate.now())
                    : Date.valueOf(date.trim());
        } catch (IllegalArgumentException ex) {
            return "redirect:/coiTracker/admin";
        }

        if (srNo.length != employeeName.length
                || srNo.length != employeeValue.length
                || srNo.length != employeeIndProd.length) {
            System.out.println("COI Admin save array mismatch");
            return "redirect:/coiTracker/admin?date=" + selectedDate;
        }

        // Ensure selected-date rows exist for every currently active employee.
        List<Employee> activeEmployees = employeeService.getActiveEmployees();
        for (Employee employee : activeEmployees) {
            employeeTrackerService.ensureDailyTrackerRows(employee.getId(), selectedDate);
        }

        List<AdminTrackerRow> trackerRows =
                employeeTrackerService.getAdminTrackerRows(selectedDate);

        for (int i = 0; i < srNo.length; i++) {
            String rowNumber = srNo[i] == null ? "" : srNo[i].trim();
            String name = employeeName[i] == null ? "" : employeeName[i].trim();
            if (rowNumber.isEmpty() || name.isEmpty()) {
                continue;
            }

            Employee selectedEmployee = null;
            for (Employee employee : activeEmployees) {
                if (employee.getEmployeeName().equalsIgnoreCase(name)) {
                    selectedEmployee = employee;
                    break;
                }
            }
            if (selectedEmployee == null) {
                // Ignore a person not currently shown as an active employee.
                continue;
            }

            AdminTrackerRow selectedRow = null;
            for (AdminTrackerRow row : trackerRows) {
                if (row.getSrNo() != null && row.getSrNo().trim().equals(rowNumber)) {
                    selectedRow = row;
                    break;
                }
            }
            if (selectedRow == null) {
                System.out.println("Admin save row not found: " + name + ", Sr No: " + rowNumber);
                continue;
            }

            String activity = selectedRow.getActivities() == null
                    ? "" : selectedRow.getActivities().trim();
            // Totals are calculated in the JSP; do not save totals as activity values.
            if ("Total min".equalsIgnoreCase(activity)
                    || "Total working Hrs".equalsIgnoreCase(activity)) {
                continue;
            }

            String value = employeeValue[i] == null ? "" : employeeValue[i];
            String indProd = employeeIndProd[i] == null ? "" : employeeIndProd[i];

            employeeTrackerService.updateEmployeeData(
                    selectedEmployee.getId(), selectedRow.getTrackerId(),
                    value, indProd, selectedDate);
        }

        return "redirect:/coiTracker/admin?date=" + selectedDate;
    }

    // Kept for compatibility with the earlier controller logic.
    private boolean isLegacyEmployee(String employeeName) {
        return "Prathami".equalsIgnoreCase(employeeName)
                || "Gauri".equalsIgnoreCase(employeeName)
                || "Vina".equalsIgnoreCase(employeeName)
                || "Meghana".equalsIgnoreCase(employeeName)
                || "Diksha".equalsIgnoreCase(employeeName)
                || "Reeya".equalsIgnoreCase(employeeName)
                || "Jagdish".equalsIgnoreCase(employeeName)
                || "Bhoomi".equalsIgnoreCase(employeeName)
                || "Satish".equalsIgnoreCase(employeeName)
                || "Seema".equalsIgnoreCase(employeeName)
                || "Riya".equalsIgnoreCase(employeeName);
    }

    @GetMapping("/coiTracker/admin/download")
    public void downloadAdminTracker(
            @RequestParam(value = "date", required = false) String date,
            HttpSession session,
            HttpServletResponse response) throws IOException {

        String role = (String) session.getAttribute("coiTrackerRole");
        if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
            response.sendRedirect(session.getServletContext().getContextPath() + "/coiTracker/login");
            return;
        }

        Date selectedDate;
        try {
            selectedDate = (date == null || date.trim().isEmpty())
                    ? Date.valueOf(LocalDate.now())
                    : Date.valueOf(date.trim());
        } catch (IllegalArgumentException ex) {
            response.sendRedirect(session.getServletContext().getContextPath() + "/coiTracker/admin");
            return;
        }

        List<Employee> activeEmployees = employeeService.getActiveEmployees();
        for (Employee employee : activeEmployees) {
            employeeTrackerService.ensureDailyTrackerRows(employee.getId(), selectedDate);
        }

        List<AdminTrackerRow> rows = employeeTrackerService.getAdminTrackerRows(selectedDate);

        // Calculate Total min from the selected date's saved activity rows.
        Map<String, Double> totals = new HashMap<String, Double>();
        for (Employee employee : activeEmployees) {
            totals.put(employee.getEmployeeName(), 0.0);
        }
        for (AdminTrackerRow trackerRow : rows) {
            String activity = trackerRow.getActivities() == null
                    ? "" : trackerRow.getActivities().trim();
            if ("Total min".equalsIgnoreCase(activity)
                    || "Total working Hrs".equalsIgnoreCase(activity)) {
                continue;
            }
            for (Employee employee : activeEmployees) {
                AdminEmployeeData data = trackerRow.getEmployeeData().get(employee.getEmployeeName());
                String savedIndProd = data == null ? null : data.getEmployeeIndProd();
                double value = parseNumericPrefix(savedIndProd);
                totals.put(employee.getEmployeeName(), totals.get(employee.getEmployeeName()) + value);
            }
        }

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition",
                "attachment; filename=COI_Tracker_" + selectedDate + ".xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("COI Tracker");
        int columnCount = 7 + (activeEmployees.size() * 2);

        CellStyle headerStyle = createExcelCellStyle(
                workbook, IndexedColors.DARK_TEAL.getIndex(), true);
        headerStyle.setWrapText(true);
        CellStyle commonStyle = createExcelCellStyle(
                workbook, IndexedColors.PALE_BLUE.getIndex(), false);
        CellStyle employeeStyle = createExcelCellStyle(
                workbook, IndexedColors.LIGHT_TURQUOISE.getIndex(), false);
        CellStyle indProdStyle = createExcelCellStyle(
                workbook, IndexedColors.LIGHT_GREEN.getIndex(), false);
        CellStyle totalStyle = createExcelCellStyle(
                workbook, IndexedColors.DARK_TEAL.getIndex(), true);

        Row header = sheet.createRow(0);
        String[] commonHeaders = {
                "Sr No", "Activities", "Productivity", "Ave Vol",
                "Processing Time (In Mins)", "Actual Time", "Automation"
        };
        int col = 0;
        for (String heading : commonHeaders) {
            header.createCell(col++).setCellValue(heading);
        }
        for (Employee employee : activeEmployees) {
            header.createCell(col++).setCellValue(employee.getEmployeeName());
            header.createCell(col++).setCellValue("Ind Prod");
        }
        for (int i = 0; i < columnCount; i++) {
            if (header.getCell(i) != null) {
                header.getCell(i).setCellStyle(headerStyle);
            }
        }
        header.setHeightInPoints(30);

        int excelRowNumber = 1;
        for (AdminTrackerRow trackerRow : rows) {
            Row excelRow = sheet.createRow(excelRowNumber++);
            col = 0;
            setExcelText(excelRow, col++, trackerRow.getSrNo());
            setExcelText(excelRow, col++, trackerRow.getActivities());
            setExcelText(excelRow, col++, trackerRow.getProductivity());
            setExcelText(excelRow, col++, trackerRow.getAveVol());
            setExcelText(excelRow, col++, trackerRow.getProcessingTimeMins());
            setExcelText(excelRow, col++, trackerRow.getActualTime());
            setExcelText(excelRow, col++, trackerRow.getAutomation());

            String activity = trackerRow.getActivities() == null
                    ? "" : trackerRow.getActivities().trim();

            for (Employee employee : activeEmployees) {
                AdminEmployeeData data = trackerRow.getEmployeeData().get(employee.getEmployeeName());
                if ("Total min".equalsIgnoreCase(activity)) {
                    excelRow.createCell(col++).setCellValue("");
                    excelRow.createCell(col++).setCellValue(totals.get(employee.getEmployeeName()));
                } else if ("Total working Hrs".equalsIgnoreCase(activity)) {
                    excelRow.createCell(col++).setCellValue("");
                    double total = totals.get(employee.getEmployeeName());
                    excelRow.createCell(col++).setCellValue(Math.ceil(total / 60.0));
                } else {
                    setExcelText(excelRow, col++, data == null ? null : data.getEmployeeValue());
                    setExcelText(excelRow, col++, data == null ? null : data.getEmployeeIndProd());
                }
            }

            String rowActivity = trackerRow.getActivities() == null
                    ? "" : trackerRow.getActivities().trim();
            boolean totalRow = "Total min".equalsIgnoreCase(rowActivity)
                    || "Total working Hrs".equalsIgnoreCase(rowActivity);
            applyExportRowStyles(excelRow, columnCount, totalRow,
                    commonStyle, employeeStyle, indProdStyle, totalStyle);
        }

        for (int i = 0; i < columnCount; i++) {
            sheet.autoSizeColumn(i);
        }
        workbook.write(response.getOutputStream());
        response.flushBuffer();
    }

    private double parseNumericPrefix(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0.0;
        }
        Matcher matcher = Pattern.compile("^[-+]?(?:\\d+\\.?\\d*|\\.\\d+)")
                .matcher(value.trim());
        if (!matcher.find()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(matcher.group());
        } catch (NumberFormatException ex) {
            return 0.0;
        }
    }

    private void setExcelText(Row row, int column, String value) {
        row.createCell(column).setCellValue(value == null ? "" : value);
    }

    @GetMapping("/coiTracker/admin/viewEmployee")
    public String viewEmployeeForAdmin(
            @RequestParam("employeeId") int employeeId,
            @RequestParam(value = "date", required = false) String date,
            HttpSession session,
            Model model) {

        String role = (String) session.getAttribute("coiTrackerRole");
        if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
            return "redirect:/coiTracker/login";
        }

        Date selectedDate;
        try {
            selectedDate = (date == null || date.trim().isEmpty())
                    ? Date.valueOf(LocalDate.now())
                    : Date.valueOf(date.trim());
        } catch (IllegalArgumentException ex) {
            return "redirect:/coiTracker/admin";
        }

        // User Hours employee detail is available only for historical (past) dates.
        Date today = Date.valueOf(LocalDate.now());
        if (!selectedDate.before(today)) {
            // Block today's date and any future date.
            return "redirect:/coiTracker/admin?date=" + selectedDate;
        }

        Employee selectedEmployee = null;
        for (Employee employee : employeeService.getActiveEmployees()) {
            if (employee.getId() == employeeId) {
                selectedEmployee = employee;
                break;
            }
        }
        if (selectedEmployee == null) {
            return "redirect:/coiTracker/admin?date=" + today;
        }

        // Ensure that the selected employee has rows for this date, just as the Admin page does.
        employeeTrackerService.ensureDailyTrackerRows(employeeId, selectedDate);

        // Build the detail page from the SAME selected-date Admin rows used by the Admin table.
        // This keeps the employee page in User Hours consistent with the Admin page values.
        List<AdminTrackerRow> selectedDateRows =
                employeeTrackerService.getAdminTrackerRows(selectedDate);
        List<CoiTrackerView> trackerData = new ArrayList<CoiTrackerView>();

        for (AdminTrackerRow adminRow : selectedDateRows) {
            CoiTrackerView viewRow = new CoiTrackerView();
            viewRow.setTrackerId(adminRow.getTrackerId());
            viewRow.setSrNo(adminRow.getSrNo());
            viewRow.setActivities(adminRow.getActivities());
            viewRow.setProductivity(adminRow.getProductivity());
            viewRow.setAveVol(adminRow.getAveVol());
            viewRow.setProcessingTimeMins(adminRow.getProcessingTimeMins());
            viewRow.setActualTime(adminRow.getActualTime());
            viewRow.setAutomation(adminRow.getAutomation());

            AdminEmployeeData employeeData = adminRow.getEmployeeData()
                    .get(selectedEmployee.getEmployeeName());
            viewRow.setEmployeeValue(
                    employeeData == null ? null : employeeData.getEmployeeValue());
            viewRow.setEmployeeIndProd(
                    employeeData == null ? null : employeeData.getEmployeeIndProd());

            trackerData.add(viewRow);
        }

        model.addAttribute("trackerData", trackerData);
        model.addAttribute("employeeName", selectedEmployee.getEmployeeName());
        model.addAttribute("employeeId", employeeId);
        model.addAttribute("selectedDate", selectedDate.toString());
        model.addAttribute("todayDate", today.toString());
        model.addAttribute("alreadySubmitted",
                employeeTrackerService.hasSubmitted(employeeId, selectedDate));
        model.addAttribute("role", role);

        return "coiTrackerUser";
    }

    private CellStyle createExcelCellStyle(
            XSSFWorkbook workbook, short fillColor, boolean boldWhiteFont) {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(fillColor);
        style.setFillPattern(CellStyle.SOLID_FOREGROUND);
        style.setAlignment(CellStyle.ALIGN_CENTER);
        style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
        style.setBorderTop(CellStyle.BORDER_THIN);
        style.setBorderBottom(CellStyle.BORDER_THIN);
        style.setBorderLeft(CellStyle.BORDER_THIN);
        style.setBorderRight(CellStyle.BORDER_THIN);
        style.setTopBorderColor(IndexedColors.LIGHT_GREEN.getIndex());
        style.setBottomBorderColor(IndexedColors.LIGHT_GREEN.getIndex());
        style.setLeftBorderColor(IndexedColors.LIGHT_GREEN.getIndex());
        style.setRightBorderColor(IndexedColors.LIGHT_GREEN.getIndex());

        if (boldWhiteFont) {
            Font font = workbook.createFont();
            font.setBoldweight(Font.BOLDWEIGHT_BOLD);
            font.setColor(IndexedColors.WHITE.getIndex());
            style.setFont(font);
        }
        return style;
    }

    private void applyExportRowStyles(
            Row row,
            int columnCount,
            boolean totalRow,
            CellStyle commonStyle,
            CellStyle employeeStyle,
            CellStyle indProdStyle,
            CellStyle totalStyle) {

        for (int i = 0; i < columnCount; i++) {
            Cell cell = row.getCell(i);
            if (cell == null) {
                continue;
            }
            if (totalRow) {
                cell.setCellStyle(totalStyle);
            } else if (i < 7) {
                cell.setCellStyle(commonStyle);
            } else if ((i - 7) % 2 == 0) {
                cell.setCellStyle(employeeStyle);
            } else {
                cell.setCellStyle(indProdStyle);
            }
        }
    }
}
