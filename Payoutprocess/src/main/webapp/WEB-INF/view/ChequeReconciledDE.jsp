<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Cheque Reconsiled Dashboard</title>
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

		<form action="/Payoutprocess/Cheque/reconsileDE" method="get">
<%-- 			<input type="hidden" name="status" id="status" value="${ status }"> --%>
			<c:forEach var="reconsilelist" items="${ reconsilelist }">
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
											value="${reconsilelist.getPolicyNo() }" class="readonly"></td>
									</tr>

									<tr>
										<td><b>Call ID</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="callId" id="clientId" readonly
											value="${reconsilelist.getCallId() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>
									</tr>



									<tr>
										<td><b>PRN</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="prn" id="dueDate" readonly onDrag="return false"
											onDrop="return false" class="readonly"
											value="${reconsilelist.getPrn()}"></td>
									</tr>

									<tr>
										<td><b>Recon Status</b></td>
										<td style="padding-left: 10px;"><input type="text"
											value="${reconsilelist.getReconStatus()}"
											id="mainPaymentMode" name="reconStatus" readonly
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Status</b></td>
										<td style="padding-left: 10px;"><select name="status"
											id="applicationno" onDrag="return false"
											onDrop="return false" class="readonly">
												<option value="">----select Status----</option>
												<c:forEach var="displayReconsile"
													items="${displayReconsile }">
													<option value="${displayReconsile}">${displayReconsile}</option>
												</c:forEach>
										</select></td>
									</tr>
									<tr>
										<td><b>Other Status</b></td>
										<td style="padding-left: 10px;"><input type="checkbox"
											id="others" name="status" class="largerCheckbox">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input
											type="text" name="adddiscr" id="adddiscr" autocomplete="off"
											style="width: 650px;"></td>
									</tr>
									<tr>
										<td><b>Old PRN</b></td>
										<td style="padding-left: 10px;"><input type="text"
											style="width: 308px" name="oldPrnRecon" id="name"
											class="readonly" value=""></td>
									</tr>



								</table>
							</div>
							<div class="col-sm-6 col-md-6">
								<table class="">

									<tr>
										<td><b>Cheque Date</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="chequeDate" id="deathDate" tabindex=-1
											onDrag="return false" onDrop="return false" class="readonly"
											value=""></td>
									</tr>

									<tr>
										<td><b>Amount</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="amt" id="type" tabindex=-1 onDrag="return false"
											onDrop="return false" class="readonly" value=""></td>
									</tr>

									<tr>
										<td><b>Base PRN</b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="basePrn" id="epmRecevDate" onDrag="return false"
											onDrop="return false" class="readonly" value=""></td>
									</tr>


									<tr>
										<td><b>Remarks By</b></td>
										<td style="padding-left: 10px;" class="oremark"><input type="text" name="remarksBy"
										 readonly
											tabindex=-1 value="${user.getEmpid() }" 
											 class="readonly"></td>
									</tr>

									<tr>
										<td><b>Remarks</b></td>
										<td style="padding-left: 10px;" class="oremark"><input type="text" readonly
										style="width: 270px"	tabindex=-1 name="remarks" id="remarks" value="Only send for unclaimed Reinstatment"
											onDrag="return false" onDrop="return false" class="readonly"></td>

									</tr>
									<tr>
										<td><b>Remark Date</b></td>
										<td style="padding-left: 10px;" class="oremark"><input type="text" readonly
											value="${currentdate}" name="remarkDate" id="remarkDate"
											onDrag="return false" onDrop="return false" class="readonly"></td>
									</tr>

								</table>
							</div>
						</div>
					</div>
				</div>


			</c:forEach>



			<div align="center">
				<button type="submit" class="save savedata" id="save" name="submit"
					formaction="../Cheque/saveReconsile" formmethod="post"
					value="Save and Next">Save and Next</button>

				<button type="submit" class="back backdata" id="back" name="back"
					formaction="../Cheque/back" formmethod="post">Back</button>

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