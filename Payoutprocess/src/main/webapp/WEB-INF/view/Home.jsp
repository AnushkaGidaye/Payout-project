<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Payout</title>
<spring:url value="../css/bootstrap.min.css" var="bootstrapcssUrl" />
<link rel="stylesheet" href="${ bootstrapcssUrl }">
<spring:url value="../js/jquery.min.js" var="jqueryjsUrl" />
<script src="${ jqueryjsUrl }"></script>
<spring:url value="../js/bootstrap.min.js" var="bootstrapjsUrl" />
<script src="${ bootstrapjsUrl }"></script>
<link rel="stylesheet" href="${ bootstrapcssUrl }">
<spring:url value="/companyinitiated/css/font-awesome.min.css"
	var="fontawesome" />
<link href="/companyinitiated/css/bootstrap.min.css" rel='stylesheet'
	type='text/css' />
<link rel="stylesheet" href="${ fontawesome }">
</head>
<body>
	<c:set var="user" scope="session" value="${ user }" />
	<c:if test="${user.role =='TL' }">
	</c:if>
	<c:if test="${user.role !='TL' }">
		<jsp:include page="header.jsp"></jsp:include>
	</c:if>
</body>
</html>