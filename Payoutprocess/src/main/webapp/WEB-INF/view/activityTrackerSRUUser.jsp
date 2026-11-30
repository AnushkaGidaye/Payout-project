<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SRU Activity Tracker</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 20px;
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg, #d7eee9, #b9ded5, #0f5268);
    min-height: 100vh;
}

.container {
    width: 98%;
    max-width: 1600px;
    margin: 15px auto;
    background: white;
    padding: 22px;
    border-radius: 12px;
    box-shadow: 0 5px 18px rgba(0,0,0,0.15);
}

.header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    flex-wrap: wrap;
    gap: 10px;
    border-bottom: 2px solid #0f5268;
    padding-bottom: 15px;
    margin-bottom: 20px;
}

.header h2 {
    color: #0f5268;
    margin: 0;
}

.employee-info {
    color: #333;
    font-weight: bold;
}

.logout {
    background: #0f5268;
    color: white;
    padding: 8px 16px;
    text-decoration: none;
    border-radius: 5px;
    font-size: 13px;
}

.date-row {
    display: flex;
    align-items: center;
    gap: 12px;
    margin-bottom: 18px;
    flex-wrap: wrap;
}

.date-row input {
    padding: 7px;
    border: 1px solid #aaa;
    border-radius: 4px;
}

.table-wrapper {
    width: 100%;
    overflow-x: auto;
}

table {
    width: 100%;
    min-width: 1050px;
    border-collapse: collapse;
}

th {
    background: #0f5268;
    color: white;
    padding: 11px 8px;
    font-size: 13px;
    border: 1px solid #ddd;
}

td {
    padding: 8px;
    border: 1px solid #ddd;
    font-size: 13px;
    text-align: center;
}

td.activity-name {
    text-align: left;
    min-width: 280px;
}

input.value-input,
input.time-input,
input.remarks-input {
    width: 100%;
    min-width: 85px;
    padding: 7px;
    border: 1px solid #aaa;
    border-radius: 4px;
    text-align: center;
}

input.remarks-input {
    min-width: 200px;
    text-align: left;
}

input:disabled {
    background: #eee;
    color: #555;
}

.total-row {
    background: #e5f2ef;
    font-weight: bold;
}

.submit-row {
    text-align: right;
    margin-top: 18px;
}

button {
    border: none;
    background: #0f5268;
    color: white;
    padding: 10px 22px;
    border-radius: 5px;
    cursor: pointer;
    font-weight: bold;
}

button:disabled {
    background: #999;
    cursor: not-allowed;
}

.message {
    margin: 12px 0;
    font-weight: bold;
}

.success {
    color: green;
}

.error {
    color: #b00020;
}

.blank-cell {
    background: #fafafa;
}

.back-admin-btn {
    display: inline-block;
    padding: 7px 14px;
    background: #0f5268;
    color: white;
    text-decoration: none;
    border-radius: 5px;
    font-size: 13px;
    font-weight: 600;
    margin-bottom: 10px;
}

.back-admin-btn:hover {
    background: #0d6b5e;
    color: white;
}
</style>
</head>

<body>

<div class="container">

    <div class="header">
        <div>
			
			<c:if test="${readOnly}">
			    <a href="${pageContext.request.contextPath}/activityTracker/admin"
			       class="back-admin-btn">
			        ← Back
			    </a>
			</c:if>
			
            <h2>SRU Activity Tracker</h2>
            <div class="employee-info">
                Welcome, <c:out value="${employeeName}"/>
            </div>
        </div>

        <a class="logout"
           href="${pageContext.request.contextPath}/activityTracker/logout">
            Logout
        </a>
    </div>

    <div class="date-row">
        <strong>Activity Date:</strong>
        <span id="activityDate"></span>
    </div>

    <div id="message" class="message"></div>

    <div class="table-wrapper">
        <table id="sruTable">
            <thead>
                <tr>
                    <th>Sr. No.</th>
                    <th>Activities</th>
                    <th>Productivity</th>
                    <th>Avg Volume</th>
                    <th>Actual Processing Time (Min)</th>
                    <th>Automation</th>
                    <th>Employee Value</th>
                    <th>Activity Time (Min)</th>
                </tr>
            </thead>

            <tbody id="sruTableBody">
                <tr>
                    <td colspan="8">Loading SRU activities...</td>
                </tr>
            </tbody>

            <tfoot>
                <tr class="total-row">
                    <td colspan="7">Total Minutes</td>
                    <td id="totalMinutes">0.00</td>
                </tr>
                <tr class="total-row">
                    <td colspan="7">Total Hours</td>
                    <td id="totalHours">0</td>
                </tr>
            </tfoot>
        </table>
    </div>

	<c:if test="${not readOnly}">
	    <div class="submit-row">
	        <button type="button" id="submitButton" onclick="submitSRU()">
	            Submit
	        </button>
	    </div>
	</c:if>

	<c:if test="${readOnly}">
	    <div class="message success">
	        This is a historical tracker. Editing and submission are disabled.
	    </div>
	</c:if>

</div>

<script>
var contextPath = "${pageContext.request.contextPath}";
var sruActivities = [];
var sruEntries = [];
var isSubmitted = false;
var readOnly = ${readOnly == true ? 'true' : 'false'};
var historicalEmployeeId = "${employeeId}";
var historicalDate = "${selectedDate}";

document.addEventListener("DOMContentLoaded", function() {
    loadSRUTracker();
});

function escapeHtml(value) {
    if (value === null || value === undefined) {
        return "";
    }

    return String(value)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}

function numberValue(value) {
    if (value === null || value === undefined || value === "") {
        return 0;
    }

    var parsed = parseFloat(value);
    return isNaN(parsed) ? 0 : parsed;
}

function loadSRUTracker() {

    var dataUrl;

    if (readOnly) {
        dataUrl = contextPath +
            "/activityTracker/admin/sru/employee-view/data" +
            "?employeeId=" + encodeURIComponent(historicalEmployeeId) +
            "&date=" + encodeURIComponent(historicalDate);
    } else {
        dataUrl = contextPath + "/activityTracker/user/sru/data";
    }

    fetch(dataUrl)
        .then(function(response) {
            if (!response.ok) {
                throw new Error("Unable to load SRU tracker data.");
            }
            return response.json();
        })
        .then(function(data) {

            sruActivities = data.activities || [];
            sruEntries = data.entries || [];
            isSubmitted = data.submitted === true;

            document.getElementById("activityDate").textContent =
                data.date || "";

            renderSRUTable();
            calculateUserTotals();

            if (readOnly) {
                lockForm();
                showMessage(
                    "Historical tracker – Read Only",
                    "success"
                );
            } else if (isSubmitted) {
                lockForm();
                showMessage(
                    "Your SRU tracker has already been submitted for today.",
                    "success"
                );
            }
        })
        .catch(function(error) {
            showMessage(error.message, "error");
        });
}

function findEntry(activityId) {

    for (var i = 0; i < sruEntries.length; i++) {
        if (Number(sruEntries[i].activity_id) === Number(activityId)) {
            return sruEntries[i];
        }
    }

    return null;
}

function renderSRUTable() {

    var tbody = document.getElementById("sruTableBody");
    tbody.innerHTML = "";

    sruActivities.forEach(function(activity) {

        var id = activity.activity_id;
        var name = activity.activity_name || "";
        var type = activity.activity_type || "";
        var oldEntry = findEntry(id);

        var oldValue = oldEntry ? oldEntry.completed_volume : "";
        var oldTime = oldEntry ? oldEntry.actual_time_minutes : "";
        var oldRemarks = oldEntry ? oldEntry.remarks : "";

        var isOther = name.trim().toLowerCase() === "other activity";
        var isSpecial = type.trim() === "-";

        var tr = document.createElement("tr");
        tr.setAttribute("data-activity-id", id);

        var employeeValueHtml = "";
        var activityTimeHtml = "";

        if (isOther) {

            employeeValueHtml =
                '<input type="text" class="remarks-input" ' +
                'data-field="remarks" ' +
                'value="' + escapeHtml(oldRemarks) + '" ' +
                ((isSubmitted || readOnly) ? "disabled" : "") + '>';

            activityTimeHtml =
                '<input type="text" inputmode="decimal" ' +
                'class="time-input" data-field="manual-time" ' +
                'value="' + escapeHtml(oldTime) + '" ' +
                'oninput="calculateUserTotals()" ' +
                ((isSubmitted || readOnly) ? "disabled" : "") + '>';

        } else if (isSpecial) {

            // Meeting / Hold / System Issue / Training:
            // Employee Value intentionally remains blank.
            employeeValueHtml = '<span></span>';

            activityTimeHtml =
                '<input type="text" inputmode="decimal" ' +
                'class="time-input" data-field="manual-time" ' +
                'value="' + escapeHtml(oldTime) + '" ' +
                'oninput="calculateUserTotals()" ' +
                ((isSubmitted || readOnly) ? "disabled" : "") + '>';

        } else {

            employeeValueHtml =
                '<input type="text" inputmode="decimal" ' +
                'class="value-input" data-field="employee-value" ' +
                'value="' + escapeHtml(oldValue) + '" ' +
                'oninput="calculateActivityTime(this)" ' +
                ((isSubmitted || readOnly) ? "disabled" : "") + '>';

            activityTimeHtml =
                '<span class="calculated-time">' +
                (oldTime === null ? "" : escapeHtml(oldTime)) +
                '</span>';
        }

        tr.innerHTML =
            '<td>' + escapeHtml(activity.source_sr_no) + '</td>' +
            '<td class="activity-name">' + escapeHtml(name) + '</td>' +
            '<td>' + escapeHtml(type) + '</td>' +
            '<td>' + escapeHtml(activity.average_volume) + '</td>' +
            '<td>' + escapeHtml(activity.standard_time_minutes) + '</td>' +
            '<td>' + escapeHtml(activity.automation) + '</td>' +
            '<td class="' + (isSpecial ? "blank-cell" : "") + '">' +
                employeeValueHtml +
            '</td>' +
            '<td>' + activityTimeHtml + '</td>';

        tbody.appendChild(tr);

		if (!isOther && !isSpecial && !readOnly) {
		    var input = tr.querySelector(".value-input");

		    if (input && input.value.trim() !== "") {
		        calculateActivityTime(input);
		    }
		}
    });
}

function calculateActivityTime(input) {

    var row = input.closest("tr");
    var activityId = Number(row.getAttribute("data-activity-id"));

    var activity = sruActivities.find(function(item) {
        return Number(item.activity_id) === activityId;
    });

    if (!activity) {
        return;
    }

    var employeeValue = numberValue(input.value);
    var output = row.querySelector(".calculated-time");

    if (input.value.trim() === "") {
        output.textContent = "";
        calculateUserTotals();
        return;
    }

    var type = (activity.activity_type || "").trim();
    var standardTime = numberValue(activity.standard_time_minutes);
    var averageVolume = numberValue(activity.average_volume);

    var result = 0;

    if (type.toLowerCase() === "bulk") {

        result = standardTime;

    } else if (type.toLowerCase() === "individual") {

        if (averageVolume === 0) {
            output.textContent = "";
            calculateUserTotals();
            return;
        }

        result = (standardTime / averageVolume) * employeeValue;

    } else {
        output.textContent = "";
        calculateUserTotals();
        return;
    }

    output.textContent = result.toFixed(2);
    calculateUserTotals();
}

function calculateUserTotals() {

    var total = 0;

    document.querySelectorAll("#sruTableBody tr").forEach(function(row) {

        var manualInput = row.querySelector(
            'input[data-field="manual-time"]'
        );

        if (manualInput) {
            total += numberValue(manualInput.value);
            return;
        }

        var calculated = row.querySelector(".calculated-time");

        if (calculated && calculated.textContent.trim() !== "") {
            total += numberValue(calculated.textContent);
        }
    });

    document.getElementById("totalMinutes").textContent = total.toFixed(2);
    document.getElementById("totalHours").textContent =
        total === 0 ? "0" : Math.ceil(total / 60);
}

function submitSRU() {

    if (isSubmitted) {
        showMessage("Tracker already submitted.", "error");
        return;
    }

    var entries = [];
    var valid = true;

    document.querySelectorAll("#sruTableBody tr").forEach(function(row) {

        var activityId = Number(row.getAttribute("data-activity-id"));

        var valueInput = row.querySelector(
            'input[data-field="employee-value"]'
        );

        var manualTimeInput = row.querySelector(
            'input[data-field="manual-time"]'
        );

        var remarksInput = row.querySelector(
            'input[data-field="remarks"]'
        );

        var calculated = row.querySelector(".calculated-time");

        var employeeValue = valueInput ? valueInput.value.trim() : "";
        var activityTime = manualTimeInput
            ? manualTimeInput.value.trim()
            : (calculated ? calculated.textContent.trim() : "");

        var remarks = remarksInput ? remarksInput.value.trim() : "";

        if (employeeValue !== "" && !isFinite(Number(employeeValue))) {
            valid = false;
        }

        if (manualTimeInput && activityTime !== ""
                && !isFinite(Number(activityTime))) {
            valid = false;
        }

        entries.push({
            activityId: activityId,
            employeeValue: employeeValue,
            activityTime: activityTime,
            remarks: remarks
        });
    });

    if (!valid) {
        showMessage("Please enter valid numeric values.", "error");
        return;
    }

    var submitButton = document.getElementById("submitButton");
    submitButton.disabled = true;

    fetch(contextPath + "/activityTracker/user/sru/submit", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            entries: entries
        })
    })
    .then(function(response) {
        return response.text().then(function(text) {
            if (!response.ok) {
                throw new Error(text);
            }
            return text;
        });
    })
    .then(function() {
        isSubmitted = true;
        lockForm();
        calculateUserTotals();
        showMessage("SRU Tracker submitted successfully.", "success");
    })
    .catch(function(error) {
        submitButton.disabled = false;
        showMessage(error.message, "error");
    });
}

function lockForm() {

    document.querySelectorAll("#sruTableBody input")
        .forEach(function(input) {
            input.disabled = true;
        });

    var submitButton = document.getElementById("submitButton");

    if (submitButton) {
        submitButton.disabled = true;
    }
}

function showMessage(message, type) {

    var element = document.getElementById("message");
    element.textContent = message;
    element.className = "message " + type;
}
</script>

</body>
</html>