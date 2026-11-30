<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Unclaim Activity Tracker - Admin</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 20px;
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg, #d7eee9, #b9ded5);
    color: #174b50;
}

.container {
    max-width: 1450px;
    margin: auto;
    background: #ffffff;
    padding: 22px;
    border-radius: 12px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.12);
}

.header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    flex-wrap: wrap;
    gap: 12px;
    margin-bottom: 20px;
}

.header h2 {
    margin: 0;
    color: #0f5268;
}

.header p {
    margin: 5px 0 0;
    color: #568078;
}

.btn {
    border: none;
    padding: 9px 16px;
    border-radius: 6px;
    cursor: pointer;
    font-weight: bold;
    text-decoration: none;
    display: inline-block;
    font-size: 13px;
}

.btn-primary {
    background: #0f6872;
    color: white;
}

.btn-secondary {
    background: #477f78;
    color: white;
}

.btn-success {
    background: #29965b;
    color: white;
}

.btn-warning {
    background: #e6a23c;
    color: white;
}

.btn-danger {
    background: #bd4545;
    color: white;
}

.controls {
    display: flex;
    align-items: center;
    gap: 10px;
    flex-wrap: wrap;
    margin-bottom: 18px;
}

.controls input,
.controls select {
    padding: 9px;
    border: 1px solid #b6d5cd;
    border-radius: 5px;
}

.section-title {
    margin: 20px 0 10px;
    color: #0f5268;
}

.table-wrapper {
    overflow-x: auto;
    border: 1px solid #d1e4df;
    border-radius: 8px;
}

table {
    width: 100%;
    border-collapse: collapse;
    min-width: 950px;
    font-size: 13px;
}

th {
    background: #0f6872;
    color: white;
    padding: 11px 8px;
    text-align: center;
    position: sticky;
    top: 0;
}

td {
    border: 1px solid #dce9e5;
    padding: 8px;
    text-align: center;
}

.activity-name {
    text-align: left;
    min-width: 250px;
    font-weight: 600;
}

.activity-row {
    background: #e4f3e9;
}

.manual-row {
    background: #fff5dc;
}

.other-row {
    background: #f1edff;
}

td input {
    width: 85px;
    padding: 6px;
    border: 1px solid #b8d3cc;
    border-radius: 4px;
}

td input.remarks {
    width: 130px;
}

.total-row {
    background: #d5ebe3;
    font-weight: bold;
}

.message {
    margin: 12px 0;
    padding: 10px;
    border-radius: 5px;
    display: none;
}

.success {
    background: #d9f2df;
    color: #176b36;
}

.error {
    background: #f9dddd;
    color: #a32d2d;
}

#hoursSection {
    display: none;
    margin-top: 20px;
}

.hidden {
    display: none;
}

@media(max-width: 700px) {
    body {
        padding: 8px;
    }

    .container {
        padding: 12px;
    }
}
</style>
</head>

<body>

<div class="container">

    <div class="header">
        <div>
            <h2>Activity Tracker - Unclaim</h2>
            <p>Admin Dashboard</p>
        </div>

        <div>
            <a href="${pageContext.request.contextPath}/activityTracker/admin"
               class="btn btn-secondary">Back to Admin</a>

            <a href="${pageContext.request.contextPath}/activityTracker/login"
               class="btn btn-danger">Logout</a>
        </div>
    </div>

    <div class="controls">

        <label><b>Select Date:</b></label>

        <input type="date" id="trackerDate">

        <button class="btn btn-primary" onclick="loadTracker()">
            View Tracker
        </button>

        <button class="btn btn-success" onclick="downloadExcel()">
            Download Excel
        </button>

        <button class="btn btn-warning" onclick="toggleUserHours()">
            User Hours
        </button>

    </div>

    <div id="message" class="message"></div>

    <h3 class="section-title">Unclaim Activity Details</h3>

    <div class="table-wrapper">
        <table id="trackerTable">

            <thead id="tableHead">
                <tr>
                    <th>Sr. No.</th>
                    <th>Activity Name</th>
                </tr>
            </thead>

            <tbody id="tableBody">
                <tr>
                    <td colspan="2">Select date and click View Tracker.</td>
                </tr>
            </tbody>

        </table>
    </div>

    <div id="hoursSection">

        <h3 class="section-title">Employee User Hours</h3>

        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>Sr. No.</th>
                        <th>Employee ID</th>
                        <th>Employee Name</th>
                        <th>Total Minutes</th>
                        <th>Total Hours</th>
                    </tr>
                </thead>

                <tbody id="hoursBody">
                </tbody>
            </table>
        </div>

    </div>

</div>

<script>
const contextPath = "${pageContext.request.contextPath}";

let activities = [];
let employees = [];
let entries = [];

document.addEventListener("DOMContentLoaded", function() {

    const today = new Date();
    const localDate = new Date(
        today.getTime() - today.getTimezoneOffset() * 60000
    ).toISOString().split("T")[0];

    document.getElementById("trackerDate").value = localDate;
});

function showMessage(message, type) {

    const box = document.getElementById("message");

    box.innerText = message;
    box.className = "message " + type;
    box.style.display = "block";

    setTimeout(function() {
        box.style.display = "none";
    }, 4000);
}

async function loadTracker() {

    const date = document.getElementById("trackerDate").value;

    if (!date) {
        showMessage("Please select a date.", "error");
        return;
    }

    try {

        const response = await fetch(
            contextPath + "/activityTracker/admin/unclaim/data?date=" +
            encodeURIComponent(date)
        );

        if (!response.ok) {
            throw new Error("Unable to load tracker data.");
        }

        const data = await response.json();

        activities = data.activities || [];
        employees = data.employees || [];
        entries = data.entries || [];

        renderTracker();

        document.getElementById("hoursSection").style.display = "none";

    } catch (error) {

        showMessage(error.message, "error");
    }
}

function getEntry(activityId, employeeId) {

    return entries.find(function(entry) {

        return Number(entry.activity_id) === Number(activityId)
            && String(entry.actual_employee_id) === String(employeeId);

    });
}

function isManual(activity) {

    return String(activity.activity_type || "").trim() === "-";
}

function isOtherActivity(activity) {

    return String(activity.activity_name || "").trim()
        .toLowerCase() === "other activity";
}

function renderTracker() {

    const head = document.getElementById("tableHead");
    const body = document.getElementById("tableBody");

    head.innerHTML = "";
    body.innerHTML = "";

    const headerRow = document.createElement("tr");

    addHeader(headerRow, "Sr. No.");
    addHeader(headerRow, "Activity Name");

    employees.forEach(function(employee) {

        const employeeName =
            employee.employee_name || employee.username ||
            employee.actual_employee_id;

        addHeader(headerRow, employeeName + " - Employee Value");

        addHeader(headerRow, employeeName + " - Activity Time (Min)");

        addHeader(headerRow, employeeName + " - Remarks");

        addHeader(headerRow, "Save");
    });

    head.appendChild(headerRow);

    if (activities.length === 0) {

        const row = document.createElement("tr");
        const cell = document.createElement("td");

        cell.colSpan = 2 + employees.length * 4;
        cell.innerText = "No activities found.";

        row.appendChild(cell);
        body.appendChild(row);
        return;
    }

    activities.forEach(function(activity, index) {

        const row = document.createElement("tr");

        if (isOtherActivity(activity)) {
            row.className = "other-row";
        } else if (isManual(activity)) {
            row.className = "manual-row";
        } else {
            row.className = "activity-row";
        }

        addCell(row, index + 1);

        const nameCell = document.createElement("td");
        nameCell.className = "activity-name";
        nameCell.innerText = activity.activity_name || "";
        row.appendChild(nameCell);

        employees.forEach(function(employee) {

            const employeeId = employee.actual_employee_id;

            const entry = getEntry(activity.activity_id, employeeId);

            const manual = isManual(activity) || isOtherActivity(activity);

            const employeeValue = entry
                ? (entry.completed_volume ?? "")
                : "";

            const activityTime = entry
                ? (entry.actual_time_minutes ?? "")
                : "";

            const remarks = entry
                ? (entry.remarks ?? "")
                : "";

            const valueCell = document.createElement("td");

			const valueInput = document.createElement("input");
			valueInput.className = "employee-value";
			valueInput.value = manual ? "" : employeeValue;
			valueInput.disabled = manual;

            valueCell.appendChild(valueInput);
            row.appendChild(valueCell);

            const timeCell = document.createElement("td");

            const timeInput = document.createElement("input");

            timeInput.type = "number";
            timeInput.min = "0";
            timeInput.step = "any";
            timeInput.className = "activity-time";

            timeInput.value = activityTime;

            // Bulk, Individual and Bulk/Individual time is calculated by backend.
            // Manual and Other Activity time can be entered by admin.
            timeInput.disabled = !manual;

            timeCell.appendChild(timeInput);
            row.appendChild(timeCell);

            const remarksCell = document.createElement("td");

            const remarksInput = document.createElement("input");

            remarksInput.type = "text";
            remarksInput.className = "remarks";
            remarksInput.value = remarks;

            remarksCell.appendChild(remarksInput);
            row.appendChild(remarksCell);

            const saveCell = document.createElement("td");

            const saveButton = document.createElement("button");

            saveButton.className = "btn btn-primary";
            saveButton.innerText = "Save";

            saveButton.onclick = function() {

                saveEntry(
                    activity,
                    employeeId,
                    valueInput.value,
                    timeInput.value,
                    remarksInput.value
                );
            };

            saveCell.appendChild(saveButton);
            row.appendChild(saveCell);
        });

        body.appendChild(row);
    });
}

function addHeader(row, text) {

    const cell = document.createElement("th");
    cell.innerText = text;
    row.appendChild(cell);
}

function addCell(row, value) {

    const cell = document.createElement("td");
    cell.innerText = value;
    row.appendChild(cell);
}

async function saveEntry(
    activity,
    employeeId,
    employeeValue,
    activityTime,
    remarks) {

    const date = document.getElementById("trackerDate").value;

    const manual = isManual(activity) || isOtherActivity(activity);

    const payload = {

        activityId: Number(activity.activity_id),

        employeeId: String(employeeId),

        activityDate: date,

        employeeValue: manual || employeeValue === ""
            ? null : Number(employeeValue),

        activityTime: activityTime === ""
            ? null : Number(activityTime),

        remarks: remarks
    };

    try {

        const response = await fetch(
            contextPath + "/activityTracker/admin/unclaim/save",
            {
                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(payload)
            }
        );

        if (!response.ok) {

            const errorText = await response.text();

            throw new Error(errorText || "Unable to save entry.");
        }

        showMessage("Entry saved successfully.", "success");

        await loadTracker();

    } catch (error) {

        showMessage(error.message, "error");
    }
}

function downloadExcel() {

    const date = document.getElementById("trackerDate").value;

    if (!date) {
        showMessage("Please select a date.", "error");
        return;
    }

    window.location.href =
        contextPath +
        "/activityTracker/admin/unclaim/download?date=" +
        encodeURIComponent(date);
}

async function toggleUserHours() {

    const section = document.getElementById("hoursSection");

    if (section.style.display === "block") {

        section.style.display = "none";
        return;
    }

    const date = document.getElementById("trackerDate").value;

    if (!date) {
        showMessage("Please select a date.", "error");
        return;
    }

    try {

        const response = await fetch(
            contextPath +
            "/activityTracker/admin/unclaim/user-hours?date=" +
            encodeURIComponent(date)
        );

        if (!response.ok) {
            throw new Error("Unable to load User Hours.");
        }

        const data = await response.json();

        renderUserHours(data);

        section.style.display = "block";

    } catch (error) {

        showMessage(error.message, "error");
    }
}

function renderUserHours(data) {

    const body = document.getElementById("hoursBody");

    body.innerHTML = "";

    data.forEach(function(item, index) {

        const row = document.createElement("tr");

        addCell(row, index + 1);
        addCell(row, item.employeeId || item.actual_employee_id || "");
        addCell(row, item.employeeName || item.employee_name || "");
        addCell(row, item.totalMinutes ?? "");
        addCell(row, item.totalHours ?? "");

        body.appendChild(row);
    });

    if (data.length === 0) {

        const row = document.createElement("tr");
        const cell = document.createElement("td");

        cell.colSpan = 5;
        cell.innerText = "No User Hours data found.";

        row.appendChild(cell);
        body.appendChild(row);
    }
}
</script>

</body>
</html>
