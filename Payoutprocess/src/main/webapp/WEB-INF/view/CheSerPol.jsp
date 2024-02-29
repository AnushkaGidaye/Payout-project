<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Submit Policy</title>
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

<spring:url value="../css/jquery-ui.min.css" var="jqueryuimincss" />
<link rel="stylesheet" href="${ jqueryuimincss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<spring:url value="../js/RepatDE.js" var="RepatDEjs" />
<script src="${ RepatDEjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link href="../css/dataentry.css" rel='stylesheet' type='text/css' />

<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
<body>
	<!-- 	<div class="mainborder" -->
	<!-- 		style="margin-top: -30px; margin-left: 20px; margin-right: 20px;"> -->
	<%-- 				<c:if test="${getData != null}"> --%>

	<!-- 		<div align="center" style="margin: 12px;"> -->
	<!-- 			<b>Policy No : </b><input type="text" name="searchpolicyNo"  -->
	<!-- 				id="searchpolicyNo"> -->
	<!-- 			<button type="submit" class="search searchData" name="search" -->
	<!-- 				id="search">Search</button> -->
	<%-- 			 				<button disabled class="User userCount" style="float: right;">${ countOfuser }</button>  --%>
	<!-- 		</div> -->

	<center>
		<form action="/Payoutprocess/Cheque/searchSubmPol" method="get">

			Policy No :<input type="text" name="policyNo" id="searchpolicyNo">

			Call id :<input type="text" name="Callid" id="callidno"> 
			<input
				name=submitpol id="savebtnSearch" type="submit" value="submit">
		</form>
	</center>

	
</body>
</html>