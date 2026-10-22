<%@ page language="java" contentType="text/html; charset=UTF-8"

    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>COI Tracker - Admin</title>

<style>

body { margin: 0; padding: 20px; font-family: Arial, sans-serif; background: #f5f9fb; }

.header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }

.header h2 { margin: 0; color: #0d6b5e; }

.header-buttons { display: flex; flex-wrap: wrap; justify-content: flex-end; gap: 10px; }

.logout, .edit-btn, .save-btn, .cancel-btn { text-decoration: none; color: white; padding: 8px 15px; border-radius: 5px; border: none; cursor: pointer; font-weight: bold; }

.logout, .edit-btn { background: linear-gradient(135deg, #0f5268, #0d6b5e); }

.save-btn { background: linear-gradient(135deg, #2f7d32, #4c9a4f); }

.cancel-btn { background: linear-gradient(135deg, #777, #555); }

.table-container { width: 99%; margin: 0 auto; background: white; border: 1px solid #ddd; overflow-x: auto; }

table { border-collapse: collapse; width: max-content; min-width: 100%; font-size: 12px; }

th { background: linear-gradient(135deg, #0f5268, #0d6b5e); color: white; padding: 8px; border: 1px solid #ddd; white-space: nowrap; }

.total-row td { background: linear-gradient(135deg, #0f5268, #0d6b5e); color: white; font-weight: bold; }

.faint-col { background: linear-gradient(135deg, #d7eee9, #d3e8c9); }

.indprod-col { background: linear-gradient(135deg, #b9ded5, #b9d9c2); font-weight: 600; }

.processing-highlight { background: linear-gradient(135deg, #f2df9d, #c9dfb8); font-weight: 600; }

td { padding: 6px 8px; border: 1px solid #ddd; white-space: nowrap; text-align: center; }

td.activity { text-align: left; min-width: 280px; }

tr:nth-child(even) { background: #f7fcff; }

.admin-input { width: 75px; padding: 4px; border: 1px solid #888; border-radius: 4px; text-align: center; background: white; }

.edit-mode { display: none; }

.user-hours-panel { display: none; width: 99%; margin: 0 auto 15px auto; padding: 10px; background: white; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; flex-direction: row; flex-wrap: nowrap; gap: 8px; overflow-x: auto; }

.user-hours-item { display: flex; flex-direction: column; align-items: center; justify-content: center; min-width: 105px; padding: 8px 12px; background: linear-gradient(135deg, #d7eee9, #d3e8c9); border: 1px solid #b9d9c2; border-radius: 5px; }

.user-name { font-weight: bold; color: #0d6b5e; font-size: 12px; margin-bottom: 4px; cursor: pointer; text-decoration: none; }

.user-name:hover { text-decoration: underline; }

.user-hours { font-weight: bold; color: #333; font-size: 13px; }

.employee-management { width: 99%; margin: 0 auto 15px auto; padding: 12px; background: white; border: 1px solid #ddd; border-radius: 5px; }

.employee-management-title { font-size: 14px; font-weight: bold; color: #0d6b5e; margin-bottom: 10px; }

.employee-add-form { display: flex; align-items: center; gap: 8px; margin-bottom: 15px; }

.employee-add-form input { width: 180px; padding: 7px; border: 1px solid #888; border-radius: 4px; }

.employee-add-btn { color: white; padding: 7px 14px; border: none; border-radius: 5px; cursor: pointer; font-weight: bold; background: linear-gradient(135deg, #2f7d32, #4c9a4f); }

.employee-list { display: flex; flex-wrap: wrap; gap: 8px; }

.employee-item { display: flex; align-items: center; gap: 8px; padding: 7px 10px; border: 1px solid #ddd; border-radius: 5px; background: #f7fcff; }

.employee-item-name { font-weight: bold; color: #333; }

.employee-status { font-size: 11px; font-weight: bold; }

.employee-status.active { color: #2f7d32; }

.employee-status.inactive { color: #c62828; }

.employee-action-btn { color: white; border: none; padding: 5px 9px; border-radius: 4px; cursor: pointer; font-size: 11px; font-weight: bold; background: linear-gradient(135deg, #0f5268, #0d6b5e); }

.edit-btn:disabled {

    opacity: 0.45;

    cursor: not-allowed;

}

.employee-management-actions {

    display: flex;

    flex-wrap: wrap;

    gap: 8px;

    margin-bottom: 10px;

}

.employee-subpanel {

    display: none;

    margin-top: 10px;

    padding-top: 10px;

    border-top: 1px solid #d7e8e2;

}

.employee-status-note {

    margin: 0 0 10px 0;

    color: #0d6b5e;

    font-size: 12px;

}

.date-filter-panel {

    width: 99%;

    margin: 0 auto 15px auto;

    padding: 12px;

    background: white;

    border: 1px solid #ddd;

    border-radius: 5px;

}

.date-filter-form {

    display: flex;

    align-items: center;

    flex-wrap: wrap;

    gap: 8px;

}

.date-filter-form label {

    color: #0d6b5e;

    font-weight: bold;

}

.date-filter-form input[type="date"] {

    padding: 7px;

    border: 1px solid #888;

    border-radius: 4px;

}

.download-btn {

    display: inline-block;

    text-decoration: none;

    color: white;

    padding: 8px 15px;

    border-radius: 5px;

    border: none;

    cursor: pointer;

    font-weight: bold;

    background: linear-gradient(135deg, #2f7d32, #4c9a4f);

}

</style>

</head>

<body>

<div class="header">

    <div><h2>COI Tracker - Admin</h2></div>

    <div class="header-buttons">

        <button type="button" id="editBtn" class="edit-btn" onclick="enableEdit()">Edit</button>

        <button type="button" id="saveBtn" class="save-btn edit-mode" onclick="saveChanges()">Save</button>

        <button type="button" id="cancelBtn" class="cancel-btn edit-mode" onclick="cancelEdit()">Cancel</button>

        <button type="button" id="employeeManagementBtn" class="edit-btn" onclick="toggleEmployeeManagement()">Employee Management</button>

        <c:choose>

            <c:when test="${not userHoursEnabled}">

                <button type="button" id="userHoursBtn" class="edit-btn" disabled="disabled" aria-disabled="true" title="User Hours is available only when a previous date is selected">User Hours</button>

            </c:when>

            <c:otherwise>

                <button type="button" id="userHoursBtn" class="edit-btn" onclick="toggleUserHours()">User Hours</button>

            </c:otherwise>

        </c:choose>

        <a class="logout" href="${pageContext.request.contextPath}/coiTracker/logout">Logout</a>

    </div>

</div>

<div class="date-filter-panel">

    <form class="date-filter-form" method="get"

          action="${pageContext.request.contextPath}/coiTracker/admin">

        <label for="trackerDate">Tracker Date:</label>

        <input type="date" id="trackerDate" name="date"

               value="${selectedDate}" required>

        <button type="submit" class="edit-btn">View Tracker</button>

        <a class="download-btn"

           href="${pageContext.request.contextPath}/coiTracker/admin/download?date=${selectedDate}">Download Excel</a>

    </form>

</div>

<div id="employeeManagementPanel" class="employee-management" style="display:none;">

    <div class="employee-management-title">Employee Management</div>

    <div class="employee-management-actions">

        <button type="button" class="edit-btn" onclick="toggleEmployeeSection('employeeAddPanel')">Add Employee</button>

        <button type="button" class="edit-btn" onclick="toggleEmployeeSection('employeeStatusPanel')">Employee Status</button>

    </div>

    <div id="employeeAddPanel" class="employee-subpanel">

        <form class="employee-add-form" action="${pageContext.request.contextPath}/coiTracker/admin/employee/add" method="post">

            <input type="text" name="actualEmployeeId" placeholder="Actual Employee ID" required>

            <input type="text" name="employeeName" placeholder="Employee Name" required>

            <input type="password" name="password" placeholder="Initial Password" autocomplete="new-password" required>

            <button type="submit" class="employee-add-btn">Add Employee</button>

        </form>

    </div>

    <div id="employeeStatusPanel" class="employee-subpanel">    

        <div class="employee-list">      
				
			<c:forEach var="employee" items="${employees}">

                <div class="employee-item">

                    <span class="employee-item-name">${employee.employeeName}</span>

                    <c:choose>

                        <c:when test="${employee.status == 'ACTIVE'}">

                            <span class="employee-status active">ACTIVE</span>

                            <form action="${pageContext.request.contextPath}/coiTracker/admin/employee/deactivate" method="post">

                                <input type="hidden" name="id" value="${employee.id}">

                                <button type="submit" class="employee-action-btn">Deactivate</button>

                            </form>

                        </c:when>

                        <c:otherwise>

                            <span class="employee-status inactive">INACTIVE</span>

                        </c:otherwise>

                    </c:choose>

                </div>

            </c:forEach>

        </div>

    </div>

</div>

<div id="userHoursPanel" class="user-hours-panel">

    <c:forEach var="employee" items="${employees}">

        <div class="user-hours-item">

            <a class="user-name" href="${pageContext.request.contextPath}/coiTracker/admin/viewEmployee?employeeId=${employee.id}&amp;date=${selectedDate}">${employee.employeeName}</a>

            <span class="user-hours" id="${employee.employeeName}HoursDisplay" data-employee="${employee.employeeName}">0 Hrs</span>

        </div>

    </c:forEach>

</div>

<div class="table-container">

<table>

<thead>

<tr>

    <th>Sr No</th><th>Activities</th><th>Productivity</th><th>Ave Vol</th><th>Processing Time (In Mins)</th><th>Actual Time</th><th>Automation</th>

    <c:forEach var="employee" items="${employees}"><th>${employee.employeeName}</th><th>Ind Prod</th></c:forEach>

</tr>

</thead>

<tbody>

<c:forEach var="row" items="${trackerData}">

<tr class="${row.activities == 'Total min' || row.activities == 'Total working Hrs' ? 'total-row' : ''}">

    <td>${row.srNo}</td>

    <td class="activity">${row.activities}</td>

    <td>${row.productivity}</td>

    <td class="${row.activities != 'Total min' && row.activities != 'Total working Hrs' ? 'faint-col' : ''}">${row.aveVol}</td>

    <td class="${row.srNo == '4' || row.srNo == '5' || row.srNo == '6' || row.srNo == '17' || row.srNo == '20' || row.srNo == '22' || row.srNo == '23' || row.srNo == '24' ? 'processing-highlight' : (row.activities != 'Total min' && row.activities != 'Total working Hrs' ? 'faint-col' : '')}">${row.processingTimeMins}</td>

    <td class="${row.activities != 'Total min' && row.activities != 'Total working Hrs' ? 'faint-col' : ''}">${row.actualTime}</td>

    <td>${row.automation}</td>

    <c:forEach var="employee" items="${employees}">

        <c:set var="newEmployeeData" value="${adminEmployeeDataBySrNo[row.srNo][employee.employeeName]}" />

        <!-- Employee Value column -->

        <td>

            <c:choose>

                <c:when test="${row.activities == 'Total min' || row.activities == 'Total working Hrs'}">

                    <!-- Totals are calculated on screen; total rows are not edited. -->

                </c:when>

                <c:otherwise>

                    <span class="display-value">${newEmployeeData.employeeValue}</span>

                    <input type="text"

                           class="admin-input edit-mode employee-input"

                           value="${newEmployeeData.employeeValue}"

                           data-employee="${employee.employeeName}"

                           data-productivity="${row.productivity}"

                           data-processing-time="${row.processingTimeMins}"

                           data-ave-vol="${row.aveVol}"

                           data-actual-time="${row.actualTime}"

                           oninput="calculateAdminIndProd(this)">

                </c:otherwise>

            </c:choose>

        </td>

        <!-- Ind Prod column: all employees, including the original 11, read from tbl_CoiEmployeeTracker for the selected date. -->

        <td class="indprod-col">

            <c:choose>

                <c:when test="${row.activities == 'Total min'}">

                    <span class="ind-prod-value"

                          data-employee="${employee.employeeName}"

                          id="${employee.employeeName}TotalMin">${newEmployeeData.employeeIndProd}</span>

                </c:when>

                <c:when test="${row.activities == 'Total working Hrs'}">

                    <span class="ind-prod-value"

                          data-employee="${employee.employeeName}"

                          id="${employee.employeeName}TotalHrs">${newEmployeeData.employeeIndProd}</span>

                </c:when>

                <c:when test="${row.activities == 'Other Activity'}">

                    <span class="display-value ind-prod-value"

                          data-employee="${employee.employeeName}">${newEmployeeData.employeeIndProd}</span>

                    <input type="text"

                           class="admin-input edit-mode other-indprod"

                           data-employee="${employee.employeeName}"

                           value="${newEmployeeData.employeeIndProd}"

                           oninput="calculateOtherActivity(this)">

                </c:when>

                <c:otherwise>

                    <span class="display-value ind-prod-value"

                          data-employee="${employee.employeeName}">${newEmployeeData.employeeIndProd}</span>

                </c:otherwise>

            </c:choose>

        </td>

    </c:forEach>

</tr>

</c:forEach>

</tbody>

</table>

</div>

<script>

var userHoursEnabled = ${userHoursEnabled};

function toggleEmployeeManagement() {

    var panel = document.getElementById("employeeManagementPanel");

    if (!panel) return;

    panel.style.display = (panel.style.display === "block") ? "none" : "block";

}

function toggleEmployeeSection(panelId) {

    var addPanel = document.getElementById("employeeAddPanel");

    var statusPanel = document.getElementById("employeeStatusPanel");

    var target = document.getElementById(panelId);

    if (!target) return;

    var shouldOpen = target.style.display !== "block";

    if (addPanel) addPanel.style.display = "none";

    if (statusPanel) statusPanel.style.display = "none";

    if (shouldOpen) target.style.display = "block";

}

function enableEdit() {

    document.querySelectorAll(".employee-input").forEach(function(input) {

        input.style.display = "inline-block";

        var display = input.parentElement.querySelector(".display-value");

        if (display) display.style.display = "none";

    });

    document.querySelectorAll(".other-indprod").forEach(function(input) {

        input.style.display = "inline-block";

        var display = input.parentElement.querySelector(".display-value");

        if (display) display.style.display = "none";

    });

    document.getElementById("editBtn").style.display = "none";

    document.getElementById("saveBtn").style.display = "inline-block";

    document.getElementById("cancelBtn").style.display = "inline-block";

}

function calculateAdminIndProd(input) {

    var row = input.closest("tr");

    var employeeName = input.getAttribute("data-employee");

    if (!employeeName) return;

    var activity = row.querySelector(".activity").textContent.trim();

    if (activity === "Other Activity") { calculateAdminTotals(employeeName); return; }

    var productivity = input.getAttribute("data-productivity");

    var processingTime = parseFloat(input.getAttribute("data-processing-time"));

    var aveVol = parseFloat(input.getAttribute("data-ave-vol"));

    var actualTime = input.getAttribute("data-actual-time");

    var employeeValue = parseFloat(input.value);

    var indProd = row.querySelector('.ind-prod-value[data-employee="' + employeeName + '"]');

    if (!indProd) return;

    if (isNaN(employeeValue)) {

        indProd.textContent = "";

        calculateAdminTotals(employeeName);

        return;

    }

    if (productivity && productivity.trim().toLowerCase() === "bulk") {

        indProd.textContent = actualTime;

    } else if (!isNaN(processingTime) && !isNaN(aveVol) && aveVol != 0) {

        var result = (processingTime / aveVol) * employeeValue;

        indProd.textContent = result;

    } else {

        indProd.textContent = "";

    }

    calculateAdminTotals(employeeName);

}

function calculateOtherActivity(input) {

    var employeeName = input.getAttribute("data-employee");

    var row = input.closest("tr");

    var display = row.querySelector('.ind-prod-value[data-employee="' + employeeName + '"]');

    if (display) display.textContent = input.value;

    calculateAdminTotals(employeeName);

}

function calculateAdminTotals(employeeName) {

    if (!employeeName) return;

    var total = 0;

    document.querySelectorAll("tbody tr").forEach(function(row) {

        var activity = row.querySelector(".activity").textContent.trim();

        if (activity === "Total min" || activity === "Total working Hrs") return;

        if (activity === "Other Activity") {

            var otherInput = row.querySelector('.other-indprod[data-employee="' + employeeName + '"]');

            if (otherInput) {

                var otherValue = parseFloat(otherInput.value);

                if (!isNaN(otherValue)) total += otherValue;

            }

            return;

        }

        var indProd = row.querySelector('.ind-prod-value[data-employee="' + employeeName + '"]');

        if (indProd) {

            var value = parseFloat(indProd.textContent.trim());

            if (!isNaN(value)) total += value;

        }

    });

    var totalMinElement = document.getElementById(employeeName + "TotalMin");

    if (totalMinElement) totalMinElement.textContent = total;

    var totalWorkingHrs = Math.ceil(total / 60);

    var totalHrsElement = document.getElementById(employeeName + "TotalHrs");

    if (totalHrsElement) totalHrsElement.textContent = totalWorkingHrs;

}

function cancelEdit() { window.location.reload(); }

function saveChanges() {

    var employees = [];

    document.querySelectorAll("#userHoursPanel .user-hours").forEach(function(element) {

        var employee = element.getAttribute("data-employee");

        if (employee) employees.push(employee);

    });

    employees.forEach(function(employee) { calculateAdminTotals(employee); });

    var form = document.createElement("form");

    form.method = "post";

    form.action = "${pageContext.request.contextPath}/coiTracker/admin/save";

    var dateInput = document.createElement("input");

    dateInput.type = "hidden";

    dateInput.name = "date";

    dateInput.value = "${selectedDate}";

    form.appendChild(dateInput);

    document.querySelectorAll("tbody tr").forEach(function(row) {

        var srNo = row.cells[0].textContent.trim();

        if (!srNo) return;

        var activity = row.querySelector(".activity").textContent.trim();

        employees.forEach(function(employee) {

            var employeeInput = row.querySelector('.employee-input[data-employee="' + employee + '"]');

            var employeeValue = employeeInput ? employeeInput.value : "";

            var indProdValue = "";

            if (activity === "Total min") {

                var totalMin = document.getElementById(employee + "TotalMin");

                if (totalMin) indProdValue = totalMin.textContent.trim();

            } else if (activity === "Total working Hrs") {

                var totalHrs = document.getElementById(employee + "TotalHrs");

                if (totalHrs) indProdValue = totalHrs.textContent.trim();

            } else {

                var otherInput = row.querySelector('.other-indprod[data-employee="' + employee + '"]');

                var indProd = row.querySelector('.ind-prod-value[data-employee="' + employee + '"]');

                if (otherInput) indProdValue = otherInput.value;

                else if (indProd) indProdValue = indProd.textContent.trim();

            }

            [["srNo", srNo], ["employeeName", employee], ["employeeValue", employeeValue], ["employeeIndProd", indProdValue]].forEach(function(entry) {

                var input = document.createElement("input");

                input.type = "hidden";

                input.name = entry[0];

                input.value = entry[1];

                form.appendChild(input);

            });

        });

    });

    document.body.appendChild(form);

    form.submit();

}

function toggleUserHours() {

    // User detail/hour panel is available only when a previous date is selected.

    if (!userHoursEnabled) {

        return;

    }

    var panel = document.getElementById("userHoursPanel");

    if (panel.style.display === "flex") {

        panel.style.display = "none";

    } else {

        panel.style.display = "flex";

        updateUserHours();

    }

}

function updateUserHours() {

    var userHourItems = document.querySelectorAll("#userHoursPanel .user-hours-item");

    userHourItems.forEach(function(item) {

        var displayElement = item.querySelector(".user-hours");

        if (!displayElement) return;

        var employee = displayElement.getAttribute("data-employee");

        var totalHrsElement = document.getElementById(employee + "TotalHrs");

        if (totalHrsElement) {

            var hours = totalHrsElement.textContent.trim();

            if (hours === "") hours = "0";

            displayElement.textContent = hours + " Hrs";

        }

    });

}

window.addEventListener("load", function () {

    var userHoursButton = document.getElementById("userHoursBtn");

    if (userHoursButton && !userHoursEnabled) {

        userHoursButton.disabled = true;

        userHoursButton.setAttribute("aria-disabled", "true");

        var hoursPanel = document.getElementById("userHoursPanel");

        if (hoursPanel) hoursPanel.style.display = "none";

    }

    document.querySelectorAll("#userHoursPanel .user-hours").forEach(function (element) {

        var employee = element.getAttribute("data-employee");

        if (employee) {

            calculateAdminTotals(employee);

        }

    });

    updateUserHours();

});

</script>

</body>

</html>
