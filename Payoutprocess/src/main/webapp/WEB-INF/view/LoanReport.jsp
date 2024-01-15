<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Loan Status</title>

    <spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
    <link rel="stylesheet" href="${ bootstrapmincss }">

    <spring:url value="../js/bootstrap.min.js" var="bootstrapminjs" />
    <script src="${ bootstrapminjs }"></script>

    <spring:url value="../js/jquery.min.js" var="jqueryminjs" />
    <script src="${ jqueryminjs }"></script>

    <spring:url value="../js/jquery-confirm.min.js" var="jqueryconfirmmin" />
    <script src="${ jqueryconfirmmin }"></script>

    <spring:url value="../js/jquery-ui.min.js" var="jqueryuimin" />
    <script src="${ jqueryuimin }"></script>

    <spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
    <link rel="stylesheet" href="${ jqueryconfirmcss }">

    <spring:url value="../css/font-awesome.min.css" var="fontawesome" />
    <link rel="stylesheet" href="${ fontawesome }">

    <spring:url value="../js/LoanDE.js" var="dejs" />
    <script src="${ dejs }"></script>

    <link rel="stylesheet" href="../css/Todolist.css">
</head>

<jsp:include page="onlyheader.jsp"></jsp:include>

<body>
    <div class="report">
        <form action="../LoanDE/loanStatus" method="post" style="text-align: center;">
            Start Date : <input type="date" name="sdate" value="${sdate }" id="form3Example1" class="datepicker" />
            End Date : <input type="date" name="edate" value="${edate }" id="form3Example1" class="datepicker" />
            Username : <select class="emp_choice1" name="employee">
                <option value="${user1 }">${user1}</option>
                <option value="">---Select---</option>
                <option value="all">All</option>
                <c:forEach var="username" items="${ulist }">
                    <option value="${username.empid}">${username.username}</option>
                </c:forEach>
            </select> <br></br>
            <br></br> <input class="btn btn-success expman" type="submit" name="exportExcel" value="Submit">
            <h2 style="color: red;">${error }</h2>
        </form>

        <input type="hidden" value="${report }" id="reportsum" />
        <center>

        <table class="table table-responsive table bordered report_tbl" style="text-align: center;">
            <tr>
                <th>Name</th>
                <th>No. of Allocated Task</th>
                <th>No. of Pending Task</th>
                <th>No. of Completed Task</th>
            </tr>

            <c:forEach var="list" items="${report}">
                <tr>
<%--                      <c:if test="${list.allocateTask > 0 || list.pendingTask > 0}"> --%>
                     
                        <td>${list.username}</td>
                        <td><span id="alct">${list.allocateTask }</span></td>
                        <td><span id="pendg">${list.pendingTask }</span></td>
                        <td><span id="done">${list.completedTask }</span></td>
                        <c:set var="totalalct" value="${totalalct + list.allocateTask}" />
                        <c:set var="totalpendg" value="${totalpendg + list.pendingTask}" />
                        <c:set var="totaldone" value="${totaldone + list.completedTask}" />
<%--                     </c:if> --%>
                </tr>
            </c:forEach>

            <c:if test="${totalalct >0}">
                <tr id="sum">
                    <th>SUM</th>
                    <th>${totalalct}</th>
                    <th>${totalpendg}</th>
                    <th>${totaldone}</th>
                </tr>
            </c:if>
        </table>
        </center>
    </div>
</body>
</html>
