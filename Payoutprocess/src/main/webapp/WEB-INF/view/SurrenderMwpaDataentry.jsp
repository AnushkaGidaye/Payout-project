<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Surrender MWPA</title>



<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/1.11.3/jquery.min.js"></script>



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

<spring:url value="../js/validation.js" var="validationjs" />
<script src="${ validationjs }"></script>

<%-- <spring:url value="../js/cheque.js" var="chequejs" /> --%>
<%-- <script src="${ chequejs }"></script> --%>

<spring:url value="../js/surrender.js" var="dejs" />
<script src="${ dejs }"></script>


<link rel="stylesheet" href="../css/DE.css">
<link rel="stylesheet" href="../css/Element.css">



<style type="text/css">
#hideshow {
	float: right;
}
</style>


</head>
<jsp:include page="onlyheader.jsp"></jsp:include>

<body>
	<div class="mainborder"
		style="margin-top: -30px; margin-left: 20px; margin-right: 20px;">
		<%-- 		<c:if test="${getData != null}"> --%>

		<div align="center" style="margin: 12px;">
			<b>Policy No : </b><input type="text" name="searchpolicyNo"
				id="searchpolicyNo">
			<button type="submit" class="search searchData" name="search"
				id="search">Search</button>

			<%-- 				<button disabled class="User userCount" style="float: right;">${ countOfuser }</button> --%>
		</div>

		<form action="/Payoutprocess/Cheque/mwpaDE" method="get">
			<input type="hidden" name="status" id="status" value="${ status }">
			<c:forEach var="mwpalist" items="${ mwpalist }">
				<div class="panel panel-primary">

					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>Data Entry</b>
						</div>
						<div class="row scriteria" id="content">
							<div class="col-sm-6 col-md-6">

								<table class="">
									<tr>
										<td><b>Policy No</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policyNo" id="policyNo" onDrag="return false"
											onDrop="return false" readonly
											value="${mwpalist.getPolicyNo() }" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Call ID</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="clientId" id="clientId" readonly
											value="${mwpalist.getCallId() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>



									<tr>
										<td><b>MWPA Client Id</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="mWPAClientId" id="mWPAClientId" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${mwpalist.getClntnumMWPA()}"></td>
									</tr>

									<tr>
										<td><b>MWPA Name</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${mwpalist.getMWPAName()}" id="mWPAName"
											name="mWPAName" readonly class="readonly"></td>
									</tr>

									<tr>
										<td><b>Customer Name</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${mwpalist.getCustFullName()}" id="customerName"
											name="customerName" readonly class="readonly"></td>

									</tr>

									<tr>
										<td><b>Client Id</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${mwpalist.getClientNumber()}" id="ClientId"
											name="clientId" readonly class="readonly"></td>

									</tr>
									<tr>
										<td><b>Account Number</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="accountNo" id="accountNumber" tabindex=-1
											onDrag="return false" onDrop="return false" class="" value=""></td>
									</tr>



								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>IFSC Code</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="ifscCode" id="iFSCCode" tabindex=-1
											onDrag="return false" onDrop="return false" class="" value=""></td>
									</tr>

									<tr>
										<td><b>NM Code</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="nMCode" id="nMCode" tabindex=-1 onDrag="return false"
											onDrop="return false" class="" value=""></td>
									</tr>

									<tr>
										<td><b>Mode</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="mode" id="mode" onDrag="return false"
											onDrop="return false" class="" value=""></td>
									</tr>
									<tr>
										<td><b>Status</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="status" id="status" onDrag="return false"
											onDrop="return false" class="" value=""></td>
									</tr>
									<tr>
										<td><b>Reason</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="reason" id="reason" onDrag="return false"
											onDrop="return false" class="" value=""></td>
									</tr>
									<tr>
										<td><b>Ownership</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="ownershhip" id="ownership" onDrag="return false"
											onDrop="return false" class="" value=""></td>
									</tr>
									<tr>
										<td><b>Remarks By</b></td>
										<td style="padding-left: 10px;" class="oremark"><input
											type="text" name="mWPARemarkBy" readonly tabindex=-1
											value="${user.getEmpid() }" class="readonly"></td>
									</tr>


									<tr>
										<td><b>Remark Date</b></td>
										<td style="padding-left: 10px;" class="oremark"><input
											type="text" readonly value="${currentdate}"
											name="mWPARemarkDate" id="remarkDate" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>


								</table>
							</div>
						</div>
					</div>
				</div>


			</c:forEach>



			<div align="center">
				<button type="submit" class="save savedata" id="save" name="submit"
					value="Save and Next" formaction="../Cheque/saveMwpaPull"
					formmethod="post">Save and Next</button>

				<button type="submit" class="back backdata" id="back" name="back"
					formaction="../Cheque/backMwpa" formmethod="post">Back</button>



			</div>


		</form>
		<%-- 		</c:if> --%>
		<!-- 		<div align="center"> -->
		<%-- 			<c:if test="${getData == null}"> --%>
		<!-- 				<h2 id="noData">No Data Available</h2> -->
		<!-- 				<form action="../Cheque/back" method="post"> -->
		<!-- 					<button type="submit" class="back backdata" id="back" name="back">Back</button> -->
		<!-- 				</form> -->
		<%-- 			</c:if> --%>
	</div>
	</div>

</body>
</html>