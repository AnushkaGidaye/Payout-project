
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Repat Activity Tracker</title>

<style>
*{box-sizing:border-box}

body{
    margin:0;
    padding:20px;
    font-family:Arial,sans-serif;
    background:linear-gradient(135deg,#d7eee9,#b9ded5,#0f5268);
    min-height:100vh;
    color:#333
}

.container{
    width:98%;
    max-width:1600px;
    margin:15px auto;
    background:#fff;
    padding:22px;
    border-radius:12px;
    box-shadow:0 5px 18px rgba(0,0,0,.15)
}

.header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    flex-wrap:wrap;
    gap:10px;
    border-bottom:2px solid #0f5268;
    padding-bottom:15px;
    margin-bottom:20px
}

.header h2{
    color:#0f5268;
    margin:0 0 8px
}

.employee-info{
    color:#333;
    font-weight:bold
}

.header-actions{
    display:flex;
    gap:8px;
    align-items:center
}

.logout,.back-admin-btn{
    display:inline-block;
    background:#0f5268;
    color:#fff;
    padding:8px 15px;
    text-decoration:none;
    border-radius:5px;
    font-size:13px
}

.info-row{
    margin-bottom:18px;
    line-height:1.8
}

.table-wrapper{
    width:100%;
    overflow-x:auto
}

table{
    width:100%;
    min-width:1100px;
    border-collapse:collapse
}

th{
    background:#0f5268;
    color:#fff;
    padding:11px 8px;
    font-size:13px;
    border:1px solid #ddd
}

td{
    padding:8px;
    border:1px solid #ddd;
    font-size:13px;
    text-align:center
}

td.activity-name{
    text-align:left;
    min-width:280px
}

input.value-input,
input.time-input,
input.remarks-input{
    width:100%;
    min-width:80px;
    padding:7px;
    border:1px solid #aaa;
    border-radius:4px;
    text-align:center
}

input.remarks-input{
    min-width:180px;
    text-align:left
}

input:disabled{
    background:#eee;
    color:#555
}

.total-row{
    background:#e5f2ef;
    font-weight:bold
}

.submit-row{
    text-align:right;
    margin-top:18px
}

button{
    border:0;
    background:#0f5268;
    color:#fff;
    padding:10px 22px;
    border-radius:5px;
    cursor:pointer;
    font-weight:bold
}

button:disabled{
    background:#999;
    cursor:not-allowed
}

.message{
    margin:12px 0;
    font-weight:bold
}

.success{color:green}
.error{color:#b00020}
.blank-cell{background:#fafafa}

.historical-banner{
    background:#e5f2ef;
    border-left:4px solid #0f5268;
    padding:10px 12px;
    margin-bottom:15px;
    font-weight:bold;
    color:#0f5268
}

@media(max-width:700px){
    body{padding:8px}
    .container{padding:12px}
}

input[type="number"]::-webkit-inner-spin-button,
input[type="number"]::-webkit-outer-spin-button {
    -webkit-appearance: none;
    margin: 0;
}

input[type="number"] {
    -moz-appearance: textfield;
    appearance: textfield;
}

</style>
</head>

<body>

<div class="container">

    <!-- HEADER -->
    <div class="header">

        <div>
            <h2>Repat Activity Tracker</h2>

            <div class="employee-info">
                <c:choose>
                    <c:when test="${readOnly == true}">
                        Welcome, <c:out value="${requestScope.employeeName}"/>
                    </c:when>
                    <c:otherwise>
                        Welcome, <c:out value="${sessionScope.activityTrackerEmployeeName}"/>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <div class="header-actions">

            <c:choose>
                <c:when test="${readOnly == true}">
					<a class="back-admin-btn"
					   href="${pageContext.request.contextPath}/activityTracker/admin">
					    Back to Admin
					</a>
                </c:when>

                <c:otherwise>
                    <a class="logout"
                       href="${pageContext.request.contextPath}/activityTracker/logout">
                        Logout
                    </a>
                </c:otherwise>
            </c:choose>

        </div>
    </div>

    <!-- HISTORICAL BANNER -->
    <c:if test="${readOnly == true}">
        <div class="historical-banner">
            Historical Tracker - Read Only
        </div>
    </c:if>

    <!-- EMPLOYEE INFORMATION -->
    <div class="info-row">

        <strong>Employee ID:</strong>

        <c:choose>
            <c:when test="${readOnly == true}">
                <c:out value="${requestScope.employeeId}"/>
            </c:when>

            <c:otherwise>
                <c:out value="${sessionScope.activityTrackerActualEmployeeId}"/>
            </c:otherwise>
        </c:choose>

        &nbsp; | &nbsp;

        <strong>Activity Date:</strong>
        <span id="trackerDate"></span>

        <br>

        <strong>Status:</strong>
        <span id="statusText">Loading...</span>

    </div>

    <div id="message" class="message"></div>

    <!-- TRACKER TABLE -->
    <div class="table-wrapper">

        <table id="repatTable">

            <thead>
                <tr>
                    <th>Sr. No.</th>
                    <th>Activity List</th>
                    <th>Productivity</th>
                    <th>Avg. Volume</th>
                    <th>Actual Processing Time (Min)</th>
                    <th>Automation</th>
                    <th>Employee Value</th>
                    <th>Activity Time (Min)</th>
                </tr>
            </thead>

            <tbody id="trackerBody">
                <tr>
                    <td colspan="8">Loading Repat activities...</td>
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

    <!-- SUBMIT ONLY FOR NORMAL USER -->
    <c:if test="${readOnly != true}">
        <div class="submit-row">
            <button type="button"
                    id="submitBtn"
                    onclick="submitTracker()">
                Submit Tracker
            </button>
        </div>
    </c:if>

</div>


<script>

const contextPath = "${pageContext.request.contextPath}";

const isHistoricalView =
    ${readOnly == true ? "true" : "false"};

const employeeId =
    "${requestScope.employeeId}";

const selectedDate =
    "${requestScope.selectedDate}";


/*
 * HISTORICAL VIEW:
 * Admin employee-view/data endpoint
 *
 * NORMAL USER VIEW:
 * User data endpoint
 */

const DATA_URL = isHistoricalView

    ? contextPath + "/activityTracker/admin/repat/employee-view/data?employeeId="
        + encodeURIComponent(employeeId)
        + "&date=" + encodeURIComponent(selectedDate)

    : contextPath + "/activityTracker/user/repat/data";


const SUBMIT_URL =
    contextPath + "/activityTracker/user/repat/submit";


let readOnly = isHistoricalView;

let activities = [];
let savedEntries = [];
let submitted = false;


document.addEventListener("DOMContentLoaded", loadTracker);


function showMessage(message, type) {

    const box = document.getElementById("message");

    box.textContent = message;

    box.className = "message " + type;
}


function val(v) {

    if(v === null || v === undefined || v === "") {
        return 0;
    }

    const n = Number(v);

    return Number.isFinite(n) ? n : 0;
}


function isOther(a) {

    return String(a.activity_name || "")
        .trim()
        .toLowerCase() === "other activity";
}


function isDashManual(a) {

    return String(a.activity_type || "").trim() === "-";
}


function findEntry(id) {

    return savedEntries.find(e =>
        Number(e.activity_id ?? e.activityId) === Number(id)
    ) || null;

}


// LOAD TRACKER DATA

async function loadTracker() {

    try {

        const response = await fetch(DATA_URL, {
            method: "GET",
            credentials: "same-origin",
            headers: {
                "Accept": "application/json"
            }
        });

        const responseText = await response.text();

        let data;

        try {

            data = responseText
                ? JSON.parse(responseText)
                : {};

        } catch(e) {

            throw new Error(
                responseText || "Unable to read tracker response."
            );

        }

        if(!response.ok) {

            throw new Error(
                typeof data === "string"
                    ? data
                    : (data.message || "Unable to load tracker data. HTTP " + response.status)
            );

        }

        activities = data.activities || [];

        savedEntries = data.entries || [];

        submitted =
            data.submitted === true ||
            data.submitted === "true";

        readOnly =
            isHistoricalView ||
            readOnly ||
            submitted ||
            data.readOnly === true ||
            data.readOnly === "true";


        document.getElementById("trackerDate").textContent =
            data.date ||
            data.activityDate ||
            selectedDate ||
            "";


        if(isHistoricalView) {

            document.getElementById("statusText").textContent =
                "Historical - Read Only";

        } else if(submitted) {

            document.getElementById("statusText").textContent =
                "Submitted - Read Only";

        } else {

            document.getElementById("statusText").textContent =
                "Pending Submission";

        }


        renderTracker();


        const btn = document.getElementById("submitBtn");

        if(btn) {
            btn.disabled = readOnly;
        }


        if(isHistoricalView) {

            showMessage(
                "Historical tracker - Read Only",
                "success"
            );

        } else if(submitted) {

            showMessage(
                "Tracker already submitted. It is now read-only.",
                "success"
            );

        }

    } catch(err) {

        showMessage(err.message, "error");

        document.getElementById("statusText").textContent =
            "Unable to load";

        document.getElementById("trackerBody").innerHTML =
            '<tr><td colspan="8">Unable to load tracker.</td></tr>';

    }

}


// CALCULATION

function calculateTime(activity, rawValue) {

    if(
        rawValue === null ||
        rawValue === undefined ||
        String(rawValue).trim() === ""
    ) {
        return "";
    }

    const qty = Number(rawValue);

    if(!Number.isFinite(qty) || qty < 0) {
        return "";
    }

    const type =
        String(activity.activity_type || "")
            .trim()
            .toLowerCase();

    const standard =
        Number(activity.standard_time_minutes);

    const average =
        Number(activity.average_volume);


    // BULK AND BULK/INDIVIDUAL

    if(type === "bulk" || type === "bulk/individual") {

        return Number.isFinite(standard)
            ? standard.toFixed(2)
            : "";

    }


    // INDIVIDUAL

    if(type === "individual") {

        if(
            !Number.isFinite(standard) ||
            !Number.isFinite(average) ||
            average <= 0
        ) {
            return "";
        }

        return ((standard / average) * qty).toFixed(2);

    }

    return "";

}


// RENDER TRACKER

function renderTracker() {

    const body = document.getElementById("trackerBody");

    body.innerHTML = "";


    if(!activities.length) {

        body.innerHTML =
            '<tr><td colspan="8">No activities available.</td></tr>';

        return;

    }


    activities.forEach((activity, index) => {

        const entry = findEntry(activity.activity_id);

        const other = isOther(activity);

        const dashManual = isDashManual(activity);


        const oldValue = entry
            ? (entry.completed_volume ?? entry.employeeValue ?? "")
            : "";


        const oldTime = entry
            ? (entry.actual_time_minutes ?? entry.activityTime ?? "")
            : "";


        const oldRemarks = entry
            ? (entry.remarks || "")
            : "";


        const row = document.createElement("tr");

        row.dataset.activityId = activity.activity_id;


        const employeeCell = document.createElement("td");

        const timeCell = document.createElement("td");


        // OTHER ACTIVITY

        if(other) {

            const desc = document.createElement("input");

            desc.type = "text";
            desc.className = "remarks-input";
            desc.dataset.field = "remarks";
            desc.placeholder = "Description";
            desc.value = oldRemarks;
            desc.disabled = readOnly;

            employeeCell.appendChild(desc);


            const t = document.createElement("input");

            t.type = "number";
            t.min = "0";
            t.step = "any";
            t.className = "time-input";
            t.dataset.field = "manual-time";
            t.value = oldTime;
            t.disabled = readOnly;

            t.addEventListener("input", calculateTotals);

            timeCell.appendChild(t);

        }


        // MANUAL ROW TYPE '-'

        else if(dashManual) {

            employeeCell.className = "blank-cell";


            const t = document.createElement("input");

            t.type = "number";
            t.min = "0";
            t.step = "any";
            t.className = "time-input";
            t.dataset.field = "manual-time";
            t.value = oldTime;
            t.disabled = readOnly;

            t.addEventListener("input", calculateTotals);

            timeCell.appendChild(t);

        }


        // BULK / INDIVIDUAL

        else {

			const v = document.createElement("input");
			v.type = "text";
			v.className = "value-input";
			v.dataset.field = "employee-value";
			v.value = oldValue;
			v.disabled = readOnly;
			employeeCell.appendChild(v);


            const output = document.createElement("span");

            output.className = "calculated-time";

            output.textContent =
                oldValue !== ""
                    ? calculateTime(activity, oldValue)
                    : "";

            timeCell.appendChild(output);


            v.addEventListener("input", () => {

                output.textContent =
                    calculateTime(activity, v.value);

                calculateTotals();

            });

        }


        row.innerHTML =

            '<td>' +
                escapeHtml(activity.source_sr_no || (index + 1)) +
            '</td>' +

            '<td class="activity-name">' +
                escapeHtml(activity.activity_name || "") +
            '</td>' +

            '<td>' +
                escapeHtml(activity.activity_type || "") +
            '</td>' +

            '<td>' +
                escapeHtml(activity.average_volume) +
            '</td>' +

            '<td>' +
                escapeHtml(activity.standard_time_minutes) +
            '</td>' +

            '<td>' +
                escapeHtml(activity.automation) +
            '</td>';


        row.appendChild(employeeCell);

        row.appendChild(timeCell);

        body.appendChild(row);

    });


    calculateTotals();

}


// HTML ESCAPE

function escapeHtml(v) {

    if(v === null || v === undefined) {
        return "";
    }

    return String(v)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");

}


// TOTAL CALCULATION

function calculateTotals() {

    let total = 0;


    document.querySelectorAll("#trackerBody tr").forEach(row => {

        const manual =
            row.querySelector('input[data-field="manual-time"]');


        if(manual) {

            total += val(manual.value);

            return;

        }


        const calculated =
            row.querySelector(".calculated-time");


        if(calculated) {

            total += val(calculated.textContent);

        }

    });


    document.getElementById("totalMinutes").textContent =
        total.toFixed(2);


    document.getElementById("totalHours").textContent =
        total === 0 ? "0" : Math.ceil(total / 60);

}


// SUBMIT TRACKER

async function submitTracker() {

    if(readOnly || submitted) {
        return;
    }


    const rows =
        document.querySelectorAll("#trackerBody tr");

    const entries = [];

    let hasData = false;


    for(const row of rows) {

        const activityId =
            Number(row.dataset.activityId);

        if(!activityId) {
            continue;
        }


        const valueInput =
            row.querySelector('input[data-field="employee-value"]');

        const manualInput =
            row.querySelector('input[data-field="manual-time"]');

        const remarksInput =
            row.querySelector('input[data-field="remarks"]');

        const calculated =
            row.querySelector(".calculated-time");


        const employeeValue =
            valueInput ? valueInput.value.trim() : "";


        const activityTime =
            manualInput
                ? manualInput.value.trim()
                : (calculated ? calculated.textContent.trim() : "");


        const remarks =
            remarksInput ? remarksInput.value.trim() : "";


        if(
            employeeValue !== "" ||
            activityTime !== "" ||
            remarks !== ""
        ) {
            hasData = true;
        }


        if(
            employeeValue !== "" &&
            (
                !Number.isFinite(Number(employeeValue)) ||
                Number(employeeValue) < 0
            )
        ) {

            showMessage(
                "Please enter a valid non-negative Employee Value.",
                "error"
            );

            return;

        }


        if(
            manualInput &&
            activityTime !== "" &&
            (
                !Number.isFinite(Number(activityTime)) ||
                Number(activityTime) < 0
            )
        ) {

            showMessage(
                "Please enter a valid non-negative Activity Time.",
                "error"
            );

            return;

        }


        entries.push({

            activityId: activityId,

            employeeValue:
                employeeValue === ""
                    ? null
                    : Number(employeeValue),

            activityTime:
                activityTime === ""
                    ? null
                    : Number(activityTime),

            remarks: remarks

        });

    }


    if(!hasData) {

        showMessage(
            "Please enter at least one activity before submitting.",
            "error"
        );

        return;

    }


    const button =
        document.getElementById("submitBtn");

    button.disabled = true;


    try {

        const response = await fetch(SUBMIT_URL, {

            method: "POST",

            credentials: "same-origin",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                entries: entries
            })

        });


        const responseText = await response.text();


        if(!response.ok) {

            throw new Error(
                responseText || "Unable to submit tracker."
            );

        }


        try {

            const result = JSON.parse(responseText);

            if(result && result.success === false) {

                throw new Error(
                    result.message || "Unable to submit tracker."
                );

            }

        } catch(parseError) {

            if(!(parseError instanceof SyntaxError)) {
                throw parseError;
            }

            // Plain text success response.

        }


        submitted = true;

        readOnly = true;


        document.querySelectorAll("#trackerBody input").forEach(input => {

            input.disabled = true;

        });


        button.disabled = true;


        document.getElementById("statusText").textContent =
            "Submitted - Read Only";


        showMessage(
            "Repat Tracker submitted successfully.",
            "success"
        );


    } catch(err) {

        button.disabled = false;

        showMessage(err.message, "error");

    }

}

</script>

</body>
</html>
