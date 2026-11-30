
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Surrender Activity Tracker - Admin</title>
<style>
* { box-sizing: border-box; }
body {
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg,#d7eee9,#b9ded5,#0f5268);
    margin: 0;
    padding: 20px;
}
.container {
    width: 98%;
    margin: 15px auto;
    background: white;
    padding: 22px;
    border-radius: 12px;
    box-shadow: 0 5px 18px rgba(0,0,0,.15);
}
h2 { color: #0f5268; text-align: center; }
.toolbar {
    display: flex;
    align-items: center;
    gap: 12px;
    flex-wrap: wrap;
    margin: 15px 0;
}
input, button {
    padding: 7px;
    border: 1px solid #aaa;
    border-radius: 4px;
}
button {
    background: #0f5268;
    color: white;
    border: 0;
    padding: 8px 15px;
    cursor: pointer;
    font-weight: bold;
}
.table-wrapper { overflow-x: auto; }
table {
    border-collapse: collapse;
    width: 100%;
    min-width: 1100px;
}
th, td {
    border: 1px solid #b8ceca;
    padding: 8px;
    text-align: center;
    font-size: 13px;
}
th { background: #0f5268; color: white; }
.employee-heading { background: #d7eee9; color: #0f5268; }
.activity-name { text-align: left; min-width: 280px; }
td input { width: 90px; text-align: center; }
td input.remarks { width: 150px; }
.summary-row { background: #e4f1ed; font-weight: bold; }
.message { margin: 12px 0; font-weight: bold; }
.success { color: green; }
.error { color: #b00020; }
a.back {
    display: inline-block;
    color: white;
    background: #0f5268;
    padding: 7px 13px;
    border-radius: 5px;
    text-decoration: none;
    font-size: 13px;
}
</style>
</head>
<body>
<div class="container">

    <a class="back" href="${pageContext.request.contextPath}/activityTracker/admin">
        Back to Admin
    </a>

    <h2>Surrender Activity Tracker - Admin</h2>

    <div><strong>Process:</strong> Surrender</div>

    <div class="toolbar">
        <strong>Activity Date:</strong>
        <input type="date" id="activityDate">
        <button type="button" onclick="loadSurrenderData()">Load Data</button>
        <button type="button" onclick="loadUserHours()">User Hours</button>
    </div>

    <div id="message" class="message"></div>
    <div id="userHours"></div>

    <div class="table-wrapper">
        <table id="surrenderTable">
            <thead id="tableHead"></thead>
            <tbody id="tableBody">
                <tr><td>Loading...</td></tr>
            </tbody>
        </table>
    </div>
</div>

<script>
var contextPath = "${pageContext.request.contextPath}";
var activities = [];
var employees = [];
var entries = [];

document.addEventListener("DOMContentLoaded", function() {
    document.getElementById("activityDate").value =
        new Date().toLocaleDateString("en-CA");
    loadSurrenderData();
});

function escapeHtml(value) {
    if (value === null || value === undefined) return "";
    return String(value)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}

function numberValue(value) {
    var n = parseFloat(value);
    return isNaN(n) ? 0 : n;
}

function showMessage(message, type) {
    var el = document.getElementById("message");
    el.textContent = message;
    el.className = "message " + type;
}

function loadSurrenderData() {
    var date = document.getElementById("activityDate").value;
    if (!date) {
        showMessage("Please select activity date.", "error");
        return;
    }

    fetch(contextPath +
        "/activityTracker/admin/surrender/data?date=" +
        encodeURIComponent(date))
    .then(function(response) {
        if (!response.ok) throw new Error("Unable to load Surrender data.");
        return response.json();
    })
    .then(function(data) {
        activities = data.activities || [];
        employees = data.employees || [];
        entries = data.entries || [];
        renderTable();
        showMessage("Surrender data loaded successfully.", "success");
    })
    .catch(function(error) {
        showMessage(error.message, "error");
    });
}

function findEntry(activityId, employeeId) {
    return entries.find(function(e) {
        return Number(e.activity_id) === Number(activityId) &&
            String(e.actual_employee_id) === String(employeeId);
    }) || null;
}

function renderTable() {
    var head = document.getElementById("tableHead");
    var body = document.getElementById("tableBody");

    var h1 = '<tr>' +
        '<th rowspan="2">Sr. No.</th>' +
        '<th rowspan="2">Activity</th>' +
        '<th rowspan="2">Type</th>' +
        '<th rowspan="2">Automation</th>' +
        '<th rowspan="2">Average Volume</th>' +
        '<th rowspan="2">Processing Time</th>';

    employees.forEach(function(emp) {
        h1 += '<th colspan="2" class="employee-heading">' +
            escapeHtml(emp.employee_name) + '</th>';
    });
    h1 += '</tr><tr>';

    employees.forEach(function() {
        h1 += '<th>Employee Value</th><th>Activity Time</th>';
    });
    h1 += '</tr>';
    head.innerHTML = h1;

    body.innerHTML = "";

    activities.forEach(function(activity) {
        if (String(activity.source_sr_no) === "22") return;

        var tr = document.createElement("tr");
        tr.setAttribute("data-activity-id", activity.activity_id);

        var html =
            '<td>' + escapeHtml(activity.source_sr_no) + '</td>' +
            '<td class="activity-name">' + escapeHtml(activity.activity_name) + '</td>' +
            '<td>' + escapeHtml(activity.activity_type) + '</td>' +
            '<td>' + escapeHtml(activity.automation) + '</td>' +
            '<td>' + escapeHtml(activity.average_volume) + '</td>' +
            '<td>' + escapeHtml(activity.standard_time_minutes) + '</td>';

        var isOther =
            String(activity.activity_name || "").trim().toLowerCase() === "other activity";
			var isManual =
			    String(activity.activity_type || "").trim() === "-";

        employees.forEach(function(emp) {
            var old = findEntry(activity.activity_id, emp.actual_employee_id);
            var oldValue = old ? old.completed_volume : "";
            var oldTime = old ? old.actual_time_minutes : "";
            var oldRemarks = old ? old.remarks : "";

            var key = activity.activity_id + "_" + emp.actual_employee_id;

            if (isOther) {
                html += '<td><input class="remarks" id="remarks_' + key +
                    '" value="' + escapeHtml(oldRemarks) +
                    '" onchange="saveCell(' + activity.activity_id + ',' +
                    JSON.stringify(String(emp.actual_employee_id)) + ')"></td>';

                html += '<td><input id="time_' + key +
                    '" value="' + escapeHtml(oldTime) +
                    '" onchange="saveCell(' + activity.activity_id + ',' +
                    JSON.stringify(String(emp.actual_employee_id)) + ')"></td>';

            } else if (isManual) {
                html += '<td class="blank-cell"></td>';
                html += '<td><input id="time_' + key +
                    '" value="' + escapeHtml(oldTime) +
                    '" onchange="saveCell(' + activity.activity_id + ',' +
                    JSON.stringify(String(emp.actual_employee_id)) + ')"></td>';

            } else {
                html += '<td><input class="value" id="value_' + key +
                    '" value="' + escapeHtml(oldValue) +
                    '" oninput="calculateRow(' + activity.activity_id + ',' +
                    JSON.stringify(String(emp.actual_employee_id)) + ')" ' +
                    'onchange="saveCell(' + activity.activity_id + ',' +
                    JSON.stringify(String(emp.actual_employee_id)) + ')"></td>';

                html += '<td><span id="time_' + key + '">' +
                    escapeHtml(oldTime) + '</span></td>';
            }
        });

        tr.innerHTML = html;
        body.appendChild(tr);

        employees.forEach(function(emp) {
            if (!isOther && !isManual) {
                calculateRow(activity.activity_id, String(emp.actual_employee_id));
            }
        });
    });

    renderTotals();
}

function getActivity(activityId) {
    return activities.find(function(a) {
        return Number(a.activity_id) === Number(activityId);
    });
}

function calculateRow(activityId, employeeId) {
    var activity = getActivity(activityId);
    if (!activity) return;

    var key = activityId + "_" + employeeId;
    var input = document.getElementById("value_" + key);
    var output = document.getElementById("time_" + key);
    if (!input || !output) return;

    if (input.value.trim() === "") {
        output.textContent = "";
        renderTotals();
        return;
    }

    var type = String(activity.activity_type || "").trim().toLowerCase();
    var standard = numberValue(activity.standard_time_minutes);
    var average = numberValue(activity.average_volume);
    var volume = numberValue(input.value);

    var result = null;

    if (type === "bulk") {
        result = standard;
    } else if (type === "individual" && average > 0) {
        result = (standard / average) * volume;
    }

    output.textContent = result === null ? "" : result.toFixed(2);
    renderTotals();
}

function renderTotals() {
    var body = document.getElementById("tableBody");
    var oldTotals = body.querySelectorAll(".summary-row");
    oldTotals.forEach(function(row) { row.remove(); });

    var minutesRow = document.createElement("tr");
    minutesRow.className = "summary-row";
    var hoursRow = document.createElement("tr");
    hoursRow.className = "summary-row";

    var minutesHtml = '<td colspan="6">Total Minutes</td>';
    var hoursHtml = '<td colspan="6">Total Hours</td>';

    employees.forEach(function(emp) {
        var total = 0;

        activities.forEach(function(a) {
            var key = a.activity_id + "_" + emp.actual_employee_id;
            var isOther =
                String(a.activity_name || "").trim().toLowerCase() === "other activity";
				var isManual =
				    String(activity.activity_type || "").trim() === "-";

            var timeEl = document.getElementById("time_" + key);
            if (!timeEl) return;

            if (isOther || isManual) {
                total += numberValue(timeEl.value);
            } else {
                total += numberValue(timeEl.textContent);
            }
        });

        minutesHtml += '<td colspan="2">' + total.toFixed(2) + '</td>';
        hoursHtml += '<td colspan="2">' +
            (total === 0 ? "0" : Math.ceil(total / 60)) + '</td>';
    });

    minutesRow.innerHTML = minutesHtml;
    hoursRow.innerHTML = hoursHtml;
    body.appendChild(minutesRow);
    body.appendChild(hoursRow);
}

function saveCell(activityId, employeeId) {
    var date = document.getElementById("activityDate").value;
    var activity = getActivity(activityId);
    if (!activity) return;

    var key = activityId + "_" + employeeId;
    var isOther =
        String(activity.activity_name || "").trim().toLowerCase() === "other activity";
		var isManual =
		    String(activity.activity_type || "").trim() === "-";

    var valueInput = document.getElementById("value_" + key);
    var timeEl = document.getElementById("time_" + key);
    var remarksInput = document.getElementById("remarks_" + key);

    var employeeValue = valueInput ? valueInput.value : "";
    var activityTime = timeEl ?
        (timeEl.tagName === "INPUT" ? timeEl.value : timeEl.textContent) : "";
    var remarks = remarksInput ? remarksInput.value : "";

    if (employeeValue.trim() !== "" && !isFinite(Number(employeeValue))) {
        showMessage("Please enter a valid Employee Value.", "error");
        return;
    }
    if (activityTime.trim() !== "" && !isFinite(Number(activityTime))) {
        showMessage("Please enter a valid Activity Time.", "error");
        return;
    }

    fetch(contextPath + "/activityTracker/admin/surrender/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            activityId: activityId,
            employeeId: employeeId,
            activityDate: date,
            employeeValue: isManual || isOther ? "" : employeeValue,
            activityTime: activityTime,
            remarks: remarks
        })
    })
    .then(function(response) {
        if (!response.ok) {
            return response.text().then(function(t) { throw new Error(t); });
        }
        return response.json();
    })
    .then(function() {
        showMessage("Entry saved successfully.", "success");
        loadSurrenderData();
    })
    .catch(function(error) {
        showMessage(error.message, "error");
    });
}

function loadUserHours() {
    var date = document.getElementById("activityDate").value;
    fetch(contextPath +
        "/activityTracker/admin/surrender/user-hours?date=" +
        encodeURIComponent(date))
    .then(function(response) {
        if (!response.ok) throw new Error("Unable to load User Hours.");
        return response.json();
    })
    .then(function(data) {
        var html = "<h3>User Hours - " + escapeHtml(date) + "</h3>" +
            "<table><tr><th>Employee</th><th>Total Minutes</th><th>Total Hours</th></tr>";

        data.forEach(function(row) {
            html += "<tr><td>" + escapeHtml(row.employee_name) +
                "</td><td>" + escapeHtml(row.total_minutes) +
                "</td><td>" + escapeHtml(row.total_hours) + "</td></tr>";
        });

        html += "</table>";
        document.getElementById("userHours").innerHTML = html;
    })
    .catch(function(error) {
        showMessage(error.message, "error");
    });
}
</script>
</body>
</html>
