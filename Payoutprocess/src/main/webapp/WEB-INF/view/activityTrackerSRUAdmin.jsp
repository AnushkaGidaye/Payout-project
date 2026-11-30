<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SRU Activity Tracker</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #eef5f3;
    margin: 0;
    padding: 20px;
}

.container {
    background: white;
    padding: 20px;
    border-radius: 12px;
    box-shadow: 0 3px 12px rgba(0,0,0,0.12);
}

h2 {
    color: #0f5268;
    text-align: center;
}

.table-container {
    overflow-x: auto;
    margin-top: 20px;
}

table {
    border-collapse: collapse;
    width: 100%;
    min-width: 900px;
}

th, td {
    border: 1px solid #b8ceca;
    padding: 8px;
    text-align: center;
    font-size: 13px;
}

th {
    background: #0f5268;
    color: white;
}

.activity-name {
    text-align: left;
    min-width: 260px;
}

input {
    width: 85px;
    padding: 6px;
    box-sizing: border-box;
}

.employee-heading {
    background: #d7eee9;
    color: #0f5268;
}

.summary-row {
    background: #e4f1ed;
    font-weight: bold;
}

.other-description {
    width: 150px;
}
</style>
</head>

<body>

<div class="container">

<h2>SRU Activity Tracker</h2>

<div>
    <strong>Process:</strong> SRU
</div>

<div class="table-container">

<table>

<thead>

<tr>
    <th rowspan="2">Sr. No.</th>
    <th rowspan="2">Activity</th>
    <th rowspan="2">Type</th>
    <th rowspan="2">Automation</th>
    <th rowspan="2">Average Volume</th>
    <th rowspan="2">Processing Time</th>

    <c:forEach items="${employees}" var="emp">
        <th colspan="2" class="employee-heading">
            <c:out value="${emp.employee_name}"/>
        </th>
    </c:forEach>
</tr>

<tr>
    <c:forEach items="${employees}" var="emp">
        <th>Employee Value</th>
        <th>Activity Time</th>
    </c:forEach>
</tr>

</thead>

<tbody>

<c:forEach items="${activities}" var="activity">

<tr>

    <td><c:out value="${activity.source_sr_no}"/></td>

    <td class="activity-name">
        <c:out value="${activity.activity_name}"/>
    </td>

    <td><c:out value="${activity.activity_type}"/></td>

    <td><c:out value="${activity.automation}"/></td>

    <td><c:out value="${activity.average_volume}"/></td>

    <td><c:out value="${activity.standard_time_minutes}"/></td>

    <c:forEach items="${employees}" var="emp">

        <td>
			<c:choose>

			   
			    <%-- Row 19: Other Activity description --%>
			    <c:when test="${activity.source_sr_no == '19'}">
			        <input type="text"
			               class="other-description"
			               name="description_${activity.activity_id}_${emp.actual_employee_id}"
			               placeholder="Description"/>
			    </c:when>

			    <%-- Normal activities --%>
			    <c:otherwise>
			        <input type="text"
			               inputmode="decimal"
			               name="value_${activity.activity_id}_${emp.actual_employee_id}"
			               placeholder="Value"/>
			    </c:otherwise>

			</c:choose>
        </td>

        <td>
			<input type="text"
			       inputmode="decimal"
			       name="time_${activity.activity_id}_${emp.actual_employee_id}"
			       placeholder="Minutes"
				   <c:if test="${activity.activity_type != '-'}">
				       readonly="readonly"
				   </c:if>
			/>
        </td>

    </c:forEach>

</tr>

</c:forEach>

<tr class="summary-row">
    <td colspan="6">Total Minutes</td>
    <c:forEach items="${employees}" var="emp">
        <td colspan="2">-</td>
    </c:forEach>
</tr>

<tr class="summary-row">
    <td colspan="6">Total Hours</td>
    <c:forEach items="${employees}" var="emp">
        <td colspan="2">-</td>
    </c:forEach>
</tr>

</tbody>
</table>

</div>
</div>

</body>
</html>
