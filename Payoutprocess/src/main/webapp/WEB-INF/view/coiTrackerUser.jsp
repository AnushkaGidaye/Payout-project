<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>COI Tracker User</title>

<style>

* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 20px;
    font-family: Arial, sans-serif;
    background: #f5f9fb;
}

.header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
}

.header h2 {
    margin: 0;
    color: #0d6b5e;
}

.header-right {
    display: flex;
    align-items: center;
    gap: 15px;
}

.welcome {
    font-size: 14px;
    font-weight: bold;
    color: #333;
}

.logout-btn {
    text-decoration: none;
    color: white;
    padding: 8px 15px;
    border-radius: 5px;
    border: none;
    cursor: pointer;
    font-weight: bold;
    background: linear-gradient(135deg, #0f5268, #0d6b5e);
}

.logout-btn:hover {
    opacity: 0.9;
}

.table-container {
    width: 99%;
    margin: 0 auto;
    background: white;
    border: 1px solid #ddd;
    overflow-x: hidden;
}

table {
    border-collapse: collapse;
    width: max-content;
    min-width: 100%;
    font-size: 12px;
}

th {
    background: linear-gradient(135deg, #0f5268, #0d6b5e);
    color: white;
    padding: 8px;
    border: 1px solid #ddd;
    white-space: nowrap;
}

.total-row td {
    background: linear-gradient(135deg, #0f5268, #0d6b5e);
    color: white;
    font-weight: bold;
}

.faint-col {
    background: linear-gradient(135deg, #d7eee9, #d3e8c9);
}

.indprod-col {
    background: linear-gradient(135deg, #b9ded5, #b9d9c2);
    font-weight: 600;
}

.processing-highlight {
    background: linear-gradient(135deg, #f2df9d, #c9dfb8);
    font-weight: 600;
}

td {
    padding: 6px 8px;
    border: 1px solid #ddd;
    white-space: nowrap;
    text-align: center;
}

td.activity {
    text-align: left;
    min-width: 280px;
}

tr:nth-child(even) {
    background: #f7fcff;
}

.employee-input {
    width: 75px;
    padding: 4px;
    border: 1px solid #888;
    border-radius: 4px;
    text-align: center;
    background: white;
}

.ind-prod-value {
    display: inline-block;
    min-width: 70px;
}

.submit-container {
    width: 99%;
    margin: 20px auto 0 auto;
    text-align: right;
    display: block;
}

.submit-btn {
    text-decoration: none;
    color: white;
    padding: 9px 20px;
    border-radius: 5px;
    border: none;
    cursor: pointer;
    font-weight: bold;
    font-size: 14px;
    background: linear-gradient(135deg, #2f7d32, #4c9a4f);
}

.submit-btn:hover {
    opacity: 0.9;
}

</style>

</head>

<body>

<div class="header">

    <div>

        <h2>COI Tracker</h2>

        <div class="welcome">
            Welcome, ${employeeName}
        </div>

    </div>

    <div class="header-right">

        <a href="${pageContext.request.contextPath}/coiTracker/logout"
           class="logout-btn">
            Logout
        </a>
		
		<c:if test="${role == 'ADMIN'}">

		    <a href="${pageContext.request.contextPath}/coiTracker/admin?date=${selectedDate}"
		       class="logout-btn">
		        Back to Admin
		    </a>

		</c:if>

    </div>

</div>

<form action="${pageContext.request.contextPath}/coiTracker/newUser/submit"
      method="post">

<div class="table-container">

<table>

<thead>

<tr>

    <th>Sr No</th>
    <th>Activities</th>
    <th>Productivity</th>
    <th>Ave Vol</th>
    <th>Processing Time (mins)</th>
    <th>Actual Time</th>
    <th>Automation</th>
    <th>${employeeName}</th>
    <th>Ind Prod</th>

</tr>

</thead>

<tbody>

<c:forEach var="row" items="${trackerData}">

<tr class="${row.activities == 'Total min' || row.activities == 'Total working Hrs' ? 'total-row' : ''}">

    <td>

        ${row.srNo}

        <c:if test="${role == 'USER'}">

            <input type="hidden"
                   name="trackerId"
                   value="${row.trackerId}">

            <input type="hidden"
                   name="activity"
                   value="${row.activities}">

        </c:if>

    </td>

    <td class="activity">

        ${row.activities}

    </td>

    <td>

        ${row.productivity}

    </td>

    <td class="${row.activities != 'Total min' && row.activities != 'Total working Hrs' ? 'faint-col' : ''}">

        ${row.aveVol}

    </td>

    <td class="${row.srNo == '4'
                || row.srNo == '5'
                || row.srNo == '6'
                || row.srNo == '17'
                || row.srNo == '20'
                || row.srNo == '22'
                || row.srNo == '23'
                || row.srNo == '24'
                ? 'processing-highlight'
                : (row.activities != 'Total min'
                   && row.activities != 'Total working Hrs'
                   ? 'faint-col' : '')}">

        ${row.processingTimeMins}

    </td>

    <td class="${row.activities != 'Total min' && row.activities != 'Total working Hrs' ? 'faint-col' : ''}">

        ${row.actualTime}

    </td>

    <td>

        ${row.automation}

    </td>

    <td>

        <c:choose>

            <c:when test="${row.activities == 'Total min'}">
            </c:when>

            <c:when test="${row.activities == 'Total working Hrs'}">
            </c:when>

            <c:when test="${role == 'ADMIN'}">

                <input type="text"
                       class="employee-input"
                       value="${row.employeeValue}"
                       readonly>

            </c:when>

            <c:otherwise>

                <c:choose>

                    <c:when test="${alreadySubmitted}">

                        <input type="text"
                               name="employeeValue"
                               class="employee-input"
                               value="${row.employeeValue}"
                               disabled>

                    </c:when>

                    <c:otherwise>

                        <input type="text"
                               name="employeeValue"
                               class="employee-input"
                               value="${row.employeeValue}"
                               oninput="calculateIndProd(this)">

                    </c:otherwise>

                </c:choose>

            </c:otherwise>

        </c:choose>

    </td>

    <td class="indprod-col">

        <c:choose>

            <c:when test="${row.activities == 'Total min'}">

                <span id="totalIndProd2"
                      class="ind-prod-value">

                    ${row.employeeIndProd}

                </span>

                <c:if test="${role == 'USER'}">

                    <input type="hidden"
                           name="employeeValue"
                           value="">

                    <input type="hidden"
                           name="employeeIndProd"
                           id="hiddenTotalIndProd2"
                           value="${row.employeeIndProd}">

                </c:if>

            </c:when>

            <c:when test="${row.activities == 'Total working Hrs'}">

                <span id="totalWorkingHrs2"
                      class="ind-prod-value">

                    ${row.employeeIndProd}

                </span>

                <c:if test="${role == 'USER'}">

                    <input type="hidden"
                           name="employeeValue"
                           value="">

                    <input type="hidden"
                           name="employeeIndProd"
                           id="hiddenTotalWorkingHrs2"
                           value="${row.employeeIndProd}">

                </c:if>

            </c:when>

            <c:when test="${row.activities == 'Other Activity'}">

                <c:choose>

                    <c:when test="${role == 'ADMIN'}">

                        <input type="text"
                               name="employeeIndProd"
                               class="employee-input"
                               value="${row.employeeIndProd}"
                               readonly>

                    </c:when>

                    <c:otherwise>

                        <input type="text"
                               name="employeeIndProd"
                               class="employee-input"
                               value="${row.employeeIndProd}"
                               oninput="calculateTotals()">

                    </c:otherwise>

                </c:choose>

            </c:when>

            <c:otherwise>

                <span class="ind-prod-value">

                    ${row.employeeIndProd}

                </span>

                <c:if test="${role == 'USER'}">

                    <input type="hidden"
                           name="employeeIndProd"
                           value="${row.employeeIndProd}">

                </c:if>

            </c:otherwise>

        </c:choose>

    </td>

</tr>

</c:forEach>

</tbody>

</table>

</div>

<c:if test="${role == 'USER'}">

<div class="submit-container">

    <c:choose>

        <c:when test="${alreadySubmitted}">

            <button type="button"
                    disabled>

                Already Submitted Today

            </button>

        </c:when>

        <c:otherwise>

            <button type="submit"
                    class="submit-btn">

                Submit

            </button>

        </c:otherwise>

    </c:choose>

</div>

</c:if>

</form>

<script>

function calculateIndProd(input) {

    var row = input.closest("tr");

    if (!row) {

        return;

    }

    var processingTimeCell = row.cells[4];

    var aveVolCell = row.cells[3];

    var actualTimeCell = row.cells[5];

    var employeeValue = parseFloat(input.value);

    var processingTime =
        parseFloat(processingTimeCell.innerText);

    var aveVol =
        parseFloat(aveVolCell.innerText);

    var actualTime =
        actualTimeCell.innerText.trim();

    var productivity =
        row.cells[2].innerText.trim();

    var indProd = "";

    if (isNaN(employeeValue)) {

        indProd = "";

    }

    else if (productivity
            && productivity.toLowerCase() === "bulk") {

        indProd = actualTime;

    }

    else if (!isNaN(processingTime)
            && !isNaN(aveVol)
            && aveVol != 0) {

        indProd =
            (processingTime / aveVol)
            * employeeValue;

    }

    var indProdCell =
        row.cells[8];

    var visibleValue =
        indProdCell.querySelector(
            ".ind-prod-value"
        );

    var hiddenInput =
        indProdCell.querySelector(
            'input[name="employeeIndProd"]'
        );

    if (visibleValue) {

        if (indProd === "") {

            visibleValue.innerText = "";

        } else {

            visibleValue.innerText = indProd;

        }

    }

    if (hiddenInput) {

        if (indProd === "") {

            hiddenInput.value = "";

        } else {

            hiddenInput.value =
                parseFloat(indProd).toFixed(2);

        }

    }

    calculateTotals();

}

function calculateTotals() {

    var total = 0;

    document.querySelectorAll("tbody tr")
        .forEach(function(row) {

            var activityElement =
                row.querySelector(".activity");

            if (!activityElement) {

                return;

            }

            var activity =
                activityElement.textContent.trim();

            if (activity === "Total min"
                || activity === "Total working Hrs") {

                return;

            }

            if (activity === "Other Activity") {

                var otherInput =
                    row.querySelector(
                        'input[name="employeeIndProd"]'
                    );

                if (otherInput) {

                    var otherValue =
                        parseFloat(otherInput.value);

                    if (!isNaN(otherValue)) {

                        total += otherValue;

                    }

                }

                return;

            }

            var indProd =
                row.querySelector(
                    ".ind-prod-value"
                );

            if (indProd) {

                var value =
                    parseFloat(
                        indProd.textContent.trim()
                    );

                if (!isNaN(value)) {

                    total += value;

                }

            }

        });

    var totalIndProd =
        document.getElementById(
            "totalIndProd"
        );

    if (totalIndProd) {

        totalIndProd.textContent =
            total.toFixed(2);

    }

    var totalIndProd2 =
        document.getElementById(
            "totalIndProd2"
        );

    if (totalIndProd2) {

        totalIndProd2.textContent =
            total.toFixed(2);

    }

    var hiddenTotalIndProd2 =
        document.getElementById(
            "hiddenTotalIndProd2"
        );

    if (hiddenTotalIndProd2) {

        hiddenTotalIndProd2.value =
            total.toFixed(2);

    }

    var totalWorkingHrs =
        Math.ceil(total / 60);

    var workingHoursElement2 =
        document.getElementById(
            "totalWorkingHrs2"
        );

    if (workingHoursElement2) {

        workingHoursElement2.textContent =
            totalWorkingHrs;

    }

    var hiddenTotalWorkingHrs2 =
        document.getElementById(
            "hiddenTotalWorkingHrs2"
        );

    if (hiddenTotalWorkingHrs2) {
        hiddenTotalWorkingHrs2.value =
            totalWorkingHrs;

    }

}  	// Page load hone par saved data ke totals calculate karo
	window.addEventListener("load", function () {
	    calculateTotals();
	});

</script>

</body>
</html>