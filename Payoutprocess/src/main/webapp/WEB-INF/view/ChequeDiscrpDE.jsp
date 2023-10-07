<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Cheque Discrpancy Dashboard</title>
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

<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link href="../css/dataentry.css" rel='stylesheet' type='text/css' />

<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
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

		<form action="/Payoutprocess/Cheque/discrpancyDE" method="get">
			<input type="hidden" name="status" id="status" value="${ status }">
			<c:forEach var="discrplist" items="${ discrplist }">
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
											name="policyNo" id="policyno" onDrag="return false"
											onDrop="return false" readonly
											value="${discrplist.getPolicyNo() }" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Call ID</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="callId" id="clientId" readonly
											value="${discrplist.getCallId() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>



									<tr>
										<td><b>Call Source</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="ownershhip" id="dueDate" onDrag="return false"
											onDrop="return false" class="readonly"
											value="${discrplist.getCallSource() }"></td>
									</tr>

									<tr>
										<td><b>Location</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${discrplist.getLocation1() }" id="status"
											name="status" class="readonly" class=""></td>
									</tr>

									<tr>
										<td><b>Days</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${discrplist.getDays() }" id="status2"
											name="mainPaymentMode" readonly class="readonly"></td>
									</tr>

									<tr>
										<td><b>Account No</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="accountNo" id="name" class=""
											value="${discrplist.getAccountNo() } "></td>
									</tr>

									<tr>
										<td><b>IFSC Code</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="ifscCode" id="deathDate" tabindex=-1
											onDrag="return false" onDrop="return false" class=""
											value="${discrplist.getIfscCode() }"></td>
									</tr>

									<tr>
										<td><b>NM Code</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="nMCode" id="type" tabindex=-1 onDrag="return false"
											onDrop="return false" class=""
											value="${discrplist.getnMCode() }"></td>
									</tr>


								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">



									<tr>
										<td><b>Mode</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="mode" id="" onDrag="return false"
											onDrop="return false" class="" value=""></td>
									</tr>
									<tr>
										<td><b>Client Id</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="clientNumber" id="epmRecevDate" onDrag="return false"
											onDrop="return false" class=""
											value="${discrplist.getClientNumber() }"></td>
									</tr>
									<tr>
										<td><b>Customer Name</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="sparcPrn" id="epmRecevDate" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${discrplist.getCustFullName() }"></td>
									</tr>
									<tr>
										<td><b>Assignee Name</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="sparcPrn" id="epmRecevDate" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${discrplist.getAssigneeName() }"></td>
									</tr>
									<tr>
										<td><b>Indicator</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="sparcPrn" id="epmRecevDate" readonly
											onDrag="return false" onDrop="return false" class="readonly"
											value="${discrplist.getIndicator() }"></td>
									</tr>
									<tr>
										<td><b>Reason</b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 570px" name="sparcPrn" id="epmRecevDate"
											readonly onDrag="return false" onDrop="return false"
											class="readonly" value="${discrplist.getDiscrepancyTag() }"></td>
									</tr>

									<tr>
										<td><b>Remarks</b></td>
										<td style="padding-left: 10px;">
											<!-- 										<input type="radio" name="remarks"  --> <!-- 											value="ok">OK<br><input type="radio"  name="remarks" value="Not Ok"> -->
											<!-- 											Not Ok</td> --> 
											<label><input type="radio" name="remarks" value="ok"> OK</label>
											 <label><input type="radio" name="remarks" value="Not ok"> Not OK</label>
									</tr>
									<tr>
										<td><b>Remarks By</b></td>
										<td style="padding-left: 10px;" class="oremark"><input
											type="text" name="discrpancyRemarkby" readonly tabindex=-1
											value="${user.getEmpid() }" class="readonly"></td>
									</tr>


									<tr>
										<td><b>Remark Date</b></td>
										<td style="padding-left: 10px;" class="oremark"><input
											type="text" readonly value="${currentdate}" name="discrpancyRemarkDate"
											id="remarkDate" onDrag="return false" onDrop="return false"
											class="readonly"></td>
									</tr>
								</table>
							</div>
						</div>
					</div>
				</div>


			</c:forEach>



			<div align="center">
				<button type="submit" class="save savedata" id="save" name="submit"
					value="Save and Next" formaction="../Cheque/saveDiscrpPull"
					formmethod="post">Save and Next</button>

				<button type="submit" class="back backdata" id="back" name="back"
					formaction="../Cheque/backDiscrp" formmethod="post">Back</button>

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