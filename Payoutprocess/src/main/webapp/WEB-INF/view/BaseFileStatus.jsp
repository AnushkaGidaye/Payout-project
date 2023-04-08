<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Status Of Company Initiated</title>

<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>

<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../js/bootstrap.min.js" var="bootstrapminjs" />
<script src="${ bootstrapminjs }"></script>

<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfirmmin" />
<script src="${ jqueryconfirmmin }"></script>

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<link rel="stylesheet" href="../css/Status.css">
<link
	href="https://maxcdn.bootstrapcdn.com/font-awesome/4.3.0/css/font-awesome.min.css"
	rel="stylesheet">
<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
<body>


	<div class="container">
		<div class="row">
			<div class="col-md-4 col-xl-3">
				<div class="card bg-c-blue order-card" id="idT180">
					<div class="card-block">
						<c:forEach var="total_T180" items="${ total_T180 }">
							<h6 class="m-b-20">T - 180</h6>
							<p class="m-b-0">
								Partial Ok<span class="f-right">${total_T180.getTotalPartialOk_T180() }</span>
							</p>
							<p class="m-b-0">
								Need To Be Check<span class="f-right">${total_T180.getTotalNeedToBeCheck_T180() }</span>
							</p>
							<p class="m-b-0">
								Total<span class="f-right">${total_T180.getTotalCount_T180() }</span>
							</p>
						</c:forEach>
					</div>
				</div>
			</div>

			<div class="col-md-4 col-xl-3">
				<div class="card bg-c-green order-card" id="idT04">
					<div class="card-block">
						<c:forEach var="total_T04" items="${ total_T04 }">
							<h6 class="m-b-20">T - 04</h6>
							<p class="m-b-0">
								Partial Ok<span class="f-right">${total_T04.getTotalPartialOk_T04() }</span>
							</p>
							<p class="m-b-0">
								Need To Be Check<span class="f-right">${total_T04.getTotalNeedToBeCheck_T04() }</span>
							</p>
							<p class="m-b-0">
								Total<span class="f-right">${total_T04.getTotalCount_T04() }</span>
							</p>
						</c:forEach>
					</div>
				</div>
			</div>

			<div class="col-md-4 col-xl-3">
				<div class="card bg-c-yellow order-card" id="idT01">
					<div class="card-block">
						<c:forEach var="total_T01" items="${ total_T01 }">
							<h6 class="m-b-20">T - 01</h6>
							<p class="m-b-0">
								Partial Ok<span class="f-right">${total_T01.getTotalPartialOk_T01() }</span>
							</p>
							<p class="m-b-0">
								Need To Be Check<span class="f-right">${total_T01.getTotalNeedToBeCheck_T01() }</span>
							</p>
							<p class="m-b-0">
								Total<span class="f-right">${total_T01.getTotalCount_T01() }</span>
							</p>
						</c:forEach>
					</div>
				</div>
			</div>

		</div>

		<div class="border border-dark" id="showtable180" align="center">
			<h2>Dashboard T-180</h2>
			<table class="table">
				<thead>
					<tr class="clr" align="center">
						<th scope="col">Type</th>
						<th scope="col">Total</th>
						<th scope="col">Done</th>
						<th scope="col">Pending</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="listOfCount" items="${ listOfCount }">
						<tr align="center" id="myUL">
							<td>${listOfCount.getType()}</td>
							<td>${listOfCount.getTotal_T180()}</td>
							<td>${listOfCount.getDone_T180()}</td>
							<td>${listOfCount.getPending_T180()}</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
		<div class="border border-dark" id="showtable04" align="center">
			<h2>Dashboard T-04</h2>
			<table class="table">
				<thead>
					<tr class="clr" align="center">
						<th scope="col">Type</th>
						<th scope="col">Total</th>
						<th scope="col">Done</th>
						<th scope="col">Pending</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="listOfCountl1" items="${ listOfCountl1 }">
						<tr align="center" id="myUL">
							<td>${listOfCountl1.getType()}</td>
							<td>${listOfCountl1.getTotal_T04()}</td>
							<td>${listOfCountl1.getDone_T04()}</td>
							<td>${listOfCountl1.getPending_T04()}</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
		<div class="border border-dark" id="showtable01" align="center">
			<h2>Dashboard T-01</h2>
			<table class="table">
				<thead>
					<tr class="clr" align="center">
						<th scope="col">Type</th>
						<th scope="col">Total</th>
						<th scope="col">Done</th>
						<th scope="col">Pending</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="listOfCountl2" items="${ listOfCountl2 }">
						<tr align="center" id="myUL">
							<td>${listOfCountl2.getType()}</td>
							<td>${listOfCountl2.getTotal_T01()}</td>
							<td>${listOfCountl2.getDone_T01()}</td>
							<td>${listOfCountl2.getPending_T01()}</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>
</body>
</html>