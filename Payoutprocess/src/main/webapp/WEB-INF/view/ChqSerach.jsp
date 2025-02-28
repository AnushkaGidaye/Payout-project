<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Search Case</title>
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
		<form action="/Payoutprocess/Cheque/SearchhData" method="post">

			Policy No :<input type="text" name="policyNo" id="searchpolicyNo">

			Call id :<input type="text" name="callId" id="callidno"> 
			<input
				name=submitpol id="savebtnSearch" type="submit" value="submit">
		</form>
	</center>

	<form action="/Payoutprocess/Cheque/saveSearchPull" method="post">
		<input type="hidden" name="status" id="status" value="${ status }">
		<c:forEach var="searchlist" items="${ searchlist }">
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
										value="${searchlist.getPolicyno()}" class="readonly"></td>
								</tr>

								<tr>
									<td><b>Call ID</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="callId" id="clientId" readonly
										value="${searchlist.getCallid()}" onDrag="return false"
										onDrop="return false" class="readonly"></td>
								</tr>

								<tr>
									<td><b>Amount</b></td>
									<td style="padding-left: 10px;"><input type="text"
									value="${searchlist.getAmount()}"
										name="amount" id="epmRecevDate" onDrag="return false"
										onDrop="return false" ></td>
								</tr>

								<tr>
									<td><b>Hold Flag</b></td>
									<td style="padding-left: 10px;"><input type="text"
									value="${searchlist.getHoldflag()} "
										name="holdFlag" id="dueDate" onDrag="return false"
										onDrop="return false" class=""></td>
								</tr>

								<tr>
									<td><b>One Rupee Flag</b></td>
									<td style="padding-left: 10px;"><input type="text"
									value="${searchlist.getOneRupeeFlag()}" id="status" name="oneRupeeFlag" class=""></td>
								</tr>

								<tr>
									<td><b>Status</b></td>
									<td style="padding-left: 10px;"><input type="text"
										value="${searchlist.getStatus()}" id="status">
										<select id="serachstatus" name="status">
                                                                 <option>Select</option>
																<option >Assigned to branch</option>
																<option >Assigned to CSU</option>
																<option>Assigned to CSU Closure</option>
																	<option>Awaiting drisk decision</option>
																		<option>Call Closed</option>
																			<option>Irisk Decision Pending</option>
																				<option>To be send Unclaim</option>
																					<option>To be send StopPayment</option>
																					<option>Policy on hold</option>
																					<option>Waiting For 1rs Output</option>
																					<option>Payment process, Disbursal Pending</option>
																					<option>Payment Creation pending</option>
																					<option>Follow Up with claim</option>
																					<option>SCWF Reversal Pending</option>
																						<option>Stale reversal pending</option>
																					
														</select></td>
								</tr>


								<tr>
									<td><b>Status2</b></td>
									<td style="padding-left: 10px;"><input type="text"
										value="${searchlist.getStatus2()}" id="status2">
										<select name="status2" >
										<option>Select</option>
										<option>Open</option>
										<option>SCWF</option>
										<option>STALE</option>
										<option>UNCLAIM</option>
										<option>Payment creation</option>
										<option></option>
										<option></option>
										
										</select></td>
								</tr>

								<tr>
									<td><b>Base PRN</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="basePrn" id="name" class="" value="${searchlist.getBasePrn()} "></td>
								</tr>


								<tr>
									<td><b>Old PRN</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="oldPrnRecon" id="name" class="" value="${searchlist.getOldPrn()} "></td>
								</tr>



								<tr>
									<td><b>Discrpancy Reason</b></td>
									<td>
<!-- 									<td style="padding-left: 10px;"><input type="text" -->
<!-- 										name="discrepancyTag" id="epmRecevDate" onDrag="return false" -->
<%-- 										onDrop="return false" class="" value="${searchlist.getDiscrepancyTag() }"></td> --%>
										
										 <textarea rows="4"  id="discrepancyTag" name="discrepancyTag" cols="50"> "${searchlist.getDiscrepancyTag()}"
														
														</textarea>
														</td>
								</tr>


							</table>
						</div>
						<div class="col-sm-6 col-md-6">
							<table class="">


                                 <tr>
 									<td><b>Call Source </b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="callSource" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getCallsource()} "></td>
								</tr>

								<tr>
									<td><b>Aging </b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="ageing" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getAgeing()} "></td>
								</tr>

								<tr>
									<td><b>location</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="location1" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getLocation1()} "></td>
								</tr>
								<tr>
									<td><b>Account No</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="accountNo" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getAccountNo()}"></td>
								</tr>
								<tr>
									<td><b>Ifsc Code</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="ifscCode" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getIfscCode()} "></td>
								</tr>
								<tr>
									<td><b>Mode</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="mode" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getMode()}"></td>
								</tr>

								<tr>
									<td><b>Client No</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="clientNumber" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getClientNumber() } "></td>
								</tr>
								<tr>
									<td><b>Customer Name </b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="custFullName" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getCustomerFullName() }"></td>
								</tr>
								<tr>
									<td><b>Assignee Name</b></td>
									<td style="padding-left: 10px;"><input type="text"
										name="assigneeName" id="epmRecevDate" onDrag="return false"
										onDrop="return false" class="" value="${searchlist.getAssigneeName()}"></td>
								</tr>
								<tr>
									<td><b>Remarks By</b></td>
									<td style="padding-left: 10px;" class="oremark"><input
										type="text" name="unclaimRemarkBy" readonly tabindex=-1
										value="${user.getEmpid() }" class="readonly"></td>
								</tr>


								<tr>
									<td><b>Remark Date</b></td>
									<td style="padding-left: 10px;" class="oremark"><input
										type="text" readonly value="${currentdate}"
										name="unclaimRemarkDate" id="remarkDate" onDrag="return false"
										onDrop="return false" class="readonly"></td>
								</tr>
							</table>
							<div class="col-sm-6 col-md-6">
<!-- 							<button type="submit" class="save savedata" id="save" name="submit" -->
<!-- 							value="Save" formaction="../Cheque/saveSearchPull" formmethod="post">Save</button> -->
                                 <button type="submit" class="save savedata" id="save" name="submit"
							value="Save" formmethod="post">Save</button>
							</div>
						</div>
						
					</div>
				</div>
			</div>


		</c:forEach>



					<div align="center">
<!-- 						<button type="submit" class="save savedata" id="saveSearch" name="submit" -->
<!-- 							value="Save" formaction="../Cheque/saveSearchPull" formmethod="post">Save</button> -->

						<button type="submit" class="back backdata" id="back" name="back"
							formaction="../Cheque/back" formmethod="post">Back</button>

					</div>


	</form>
	<%-- 				</c:if> --%>
	<!-- 				<div align="center"> -->
	<%-- 					<c:if test="${getData == null}"> --%>
	<!-- 						<h2 id="noData">No Data Available</h2> -->
	<!-- 						<form action="../Cheque/back" method="post"> -->
	<!-- 							<button type="submit" class="back backdata" id="back" name="back">Back</button> -->
	<!-- 						</form> -->
	<%-- 					</c:if> --%>
	</div>
	</div>

</body>
</html>