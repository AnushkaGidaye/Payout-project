<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Policy List DE</title>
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

<spring:url value="../js/sru.js" var="srujs" />
<script src="${ srujs }"></script>

<link rel="stylesheet" href="../css/Todolist.css">

</head>
<jsp:include page="onlyheader.jsp"></jsp:include>
<body>
	<div class="mainborder" style="margin-left: 40px; margin-right: 40px;">
		<div class="nidiv1">
			<div class="panel-heading" id="refont" align="center"
				style="margin-top: -2rem !important;">
				<b>:: Reassign Task ::</b>
			</div>
			<input type="hidden" name="status" id="status" value="${ status }">
			<form action="#" method="post">
				<div align="center">
					<label><b>Policy No :</b></label> <input type="text"
						name="policyno" id="policyno">

					<c:if test="${ status == 'dePool'}">
						<button type="submit" formaction="../SruProcess/searchSru"
							name="search" id="search" class="search searchData">Search</button>
					</c:if>
					<c:if test="${ status == 'discrepancyPool'}">
						<button type="submit" formaction="../SruProcess/searchDiscrepancy"
							name="search" id="search" class="search searchData">Search</button>
					</c:if>
					<c:if test="${ status == 'others'}">
						<button type="submit" formaction="../SruProcess/searchOthers"
							name="search" id="search" class="search searchData">Search</button>
					</c:if>

					<button type="submit" formaction="../SruProcess/toDoListSru"
						name="reset" style="margin-right: 20px;" formmethod="get"
						class="reset resetData">Reset</button>
						
						
						<button type="submit" class="back backdata" id="back" name="back"
						  formmethod="post" formaction="../SruProcess/backSruSohel">Back</button>
				</div>
			</form>

		</div>
		<div class="nidiv1">
			<div class="panel-group">
				<div class="panel panel-primary">
					<div class="panel-heading" id="refont" align="center">
						<b>Reassign Task (${count })</b>
					</div>
					<div class="panel-body">
						<div class="row mainrow">
							<table class="table niya">
								<thead>
									<tr class="clr" align="center">
										<th><b>Serial Number</b></th>
										<th><b>Policy Number</b></th>
										<th><b>Call id</b></th>
										<th><b>Remarks</b></th>
									</tr>
								</thead>
								<tbody id="print">
									<c:forEach var="list" items="${ list }">
										<tr align="left" id="myUL">
											<td>${list.getSrno() }</td>
											<td><a
												href="/Payoutprocess/SruProcess/policyDetailsSru?policyno=${list.getPolicyno()}&callid=${list.getCallid()}&Id=${list.getId()}&split=${list.getSplitPayment()}">${list.getPolicyno() }</a>
											</td>
											<td>${list.getCallid() }</td>
											<td>${list.getRemarks() }</td>
										</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<script>
	function goBackToSru() {
	    window.location.href = 
	        "<c:url value='/SruProcess/SruPage'/>";
	}
	</script>

</body>
</html>