<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>DataEntry</title>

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

<spring:url value="../js/cheque.js" var="chequejs" />
<script src="${ chequejs }"></script>

<spring:url value="../js/DE.js" var="dejs" />
<script src="${ dejs }"></script>

<jsp:include page="onlyheader.jsp"></jsp:include>


<link rel="stylesheet" href="../css/DE.css">


<style type="text/css">
#hideshow {
	float: right;
}
</style>


</head>
<body id="mainbody">


	<div class="rightsidediv">

		<div class="panel-group cheprocess">
			<div class="panel mainheading" style="padding: 20px;">
				<div class="panel-heading" id="refont" align="center">::
					Reassign Task ::</div>


				<div class="panel-body" id="rstask">
					<h3 id="err_msg">${ error1 }</h3>


					<%-- 				  <spring:url value="/customerinit/save" var="chequeSaveUrl"/>
		<form:form action="${ chequeSaveUrl }" method="post" modelAttribute="cheque" id="form1">
	 --%>

					<%-- 							<spring:url value="../freelook/save" var="FreelookSaveUrl" />
 --%>
					<form action="../freelook/saveWeb" method="post">

						<div>
							<table id="POITable1" border="1">
								<tr>
									<td></td>
								</tr>
							</table>
						</div>

						<!-- CNC File FIelds -->


						<c:forEach var="policylist" items="${ policylist }">

							<div class="panel-group nidiv2">
								<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; background-color: #337ab7; padding: 13px;">
										CNC
										<button id="hideshow" type="button"
											class="btn btn-info btn-sm" onclick="myFunctioncnc()">show
											& hide</button>
									</div>
									<div class="panel-body" id="showcnc">

										<div class="hideshow">
											<div class="row readonlydata">

												<div class="col-sm-6 col-md-6 p-5">
													<table class="cncd">
														<tr>
															<!-- clientId in cheque reprocessing UI===custid in CNC file -->
															<td>Call Id :</td>
															<td><input type="text" name="callid" readonly
																tabindex=-1 value="${policylist.getCallid() }"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Policy No :</td>
															<td><input type="text" name="policyno"
																id="rpolicyno" onDrag="return false"
																onDrop="return false" readonly tabindex=-1
																value="${policylist.getPolicyno()}"></td>
														</tr>

														<tr>
															<td>Cross Ref. Policy :</td>
															<td><input type="text" name="crossRefPolicy"
																readonly tabindex=-1 value="" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>

														<tr>
															<!-- clientId in cheque reprocessing UI===custid in CNC file -->
															<td>Client Id :</td>
															<td><input type="text" name="callid" readonly
																tabindex=-1 value="${policylist.getCustid()}"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>
														<tr>
															<td>Cross Application No. :</td>
															<td><input type="text" name="capplicationNo"
																value="${policylist.getApplicationno() }" readonly
																tabindex=-1 onDrag="return false" onDrop="return false"
																onPaste="return false"></td>
														</tr>

														<tr>
															<td>Call Received Date. :</td>
															<td><input type="text" name="recvddatedateformat"
																value="${policylist.getRecvddatedateformat() }" readonly
																tabindex=-1 onDrag="return false" onDrop="return false"
																onPaste="return false"></td>
														</tr>


													</table>
												</div>
												<div class="col-sm-6 col-md-6 p-5 ">
													<table class="cncd">

														<tr>
															<td>Customer Name :</td>
															<td><input type="text" name="CustomerName" readonly
																tabindex=-1 value="${policylist.getCustomerFullName() }"
																onCopy="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Subtype :</td>
															<td><input type="text" name="holdsubtype"
																value="${policylist.getSubtype()}" readonly tabindex=-1
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Call Source :</td>
															<td><input type="text" name="callsource"
																value="${policylist.getCallsource()}" readonly
																tabindex=-1 onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>
														<!-- 														<tr> -->
														<!-- 															<td>Location :</td> -->
														<!-- 															<td><input type="text" name="location" readonly -->
														<%-- 																tabindex=-1 value="${policylist.getLocation1()}" --%>
														<!-- 																onCopy="return false" onDrag="return false" -->
														<!-- 																onDrop="return false" onPaste="return false"></td> -->
														<!-- 														</tr> -->

														<tr>
															<td>Hold Reason :</td>
															<td><input type="text" name="holdreason" readonly
																tabindex=-1 value=" ${policylist.getHoldReason()}"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>
														<tr>
															<td>Hold Flag :</td>
															<td><input type="text" name="holdflag" readonly
																tabindex=-1 value=" ${policylist.getHoldflag()}"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>
														<tr>
															<td>Click To View Hold Table : <!--  <select name="hold" id="holdSelect">
            <option value="select">---Select---</option>
            <option class="show" value="show">Yes</option>
            <option class="hide"  value="hide">NO</option>
        </select> --> <input type="checkbox" id="checkbox"></td>

															<td><table
																	class="table table-bordered border-primary"
																	id="showtablehold" style="display: none;">
																	<thead>
																		<tr>
																			<th style="text-align: center;">Hold Id</th>
																			<th style="text-align: center;">Hold Reason</th>
																			<th style="text-align: center;">Owner</th>
																		</tr>
																	</thead>
																	<tbody>
																		<tr>
																			<td style="text-align: left;">${policylist.getHoldcallid()}</td>
																			<td style="text-align: left;">${policylist.getHoldReason()}</td>
																			<td style="text-align: left;">${policylist.getHoldowner()}</td>
																		</tr>
																	</tbody>
																</table></td>
														</tr>

														<tr>
															<td>TAT :</td>
															<td><input type="text" name="tat" readonly
																tabindex=-1 value="" onCopy="return false"
																onDrag="return false" onDrop="return false"
																onPaste="return false"></td>
														</tr>

													</table>
												</div>
											</div>
										</div>
									</div>
								</div>


								<!-- Calculation of StampDuty And Medical Charges -->



								<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; margin-top: 10px; background-color: #337ab7; padding: 13px;">
										Calculation of StampDuty And Medical Charges
										<button id="hideshow" type="button"
											class="btn btn-info btn-sm" onclick="myFunctionmed()">show
											& hide</button>
									</div>
									<div class="panel-body" id="showshowmedical">
										<div class="row readonlydata">
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="fdetails">
													<tr>
														<td>Suspense Amount :</td>
														<td><input type="text" name="contractSuspence_amount"
															value="${policylist.getContractSuspence_amount()}"
															onCopy="return false" onDrag="return false"
															style="text-align: right;" onDrop="return false"
															onPaste="return false" readonly></td>
													</tr>

													<tr>
														<td>Sum Assured :</td>
														<td><input type="text" name="sumAssured"
															id="vPolicyNo" style="text-align: right;"
															value="${policylist.getSumAssured()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false" readonly></td>
													</tr>
													<tr>
														<td>StampDuty :</td>
														<td><input type="text" name="vPolicyNo"
															style="text-align: right;"
															value="${policylist.getStampDuty()}" id="vPolicyNo"
															onDrag="return false" onDrop="return false"
															autocomplete="off" readonly>
															<button type="button" class="btn btn-outline-secondary"
																id="splitPyament">Split Payment</button></td>
														</td>
													</tr>
													<tr>
														<td>Medical charges :</td>
														<td><input type="text" name="vPolicyNo"
															style="text-align: right;" id="vPolicyNo"
															onDrag="return false" onDrop="return false"
															autocomplete="off">
															<button type="button" class="btn btn-outline-secondary"
																onclick="myFunctioncharge()">Charges</button></td>
													</tr>


													<!-- 	<tr>  -->
													<!-- 															<td>Click To View Medical charges : -->

													<!--         <input type="" id="showcharge"></td> -->

													<td><table class="table table-bordered border-primary"
															id="showcharge" style="display: none;">
															<thead>
																<tr>
																	<th style="text-align: center;">Dr.Code</th>
																	<th style="text-align: center;">Test</th>
																	<th style="text-align: center;">Charges</th>
																</tr>
															</thead>
															<tbody>
																<tr>
																	<td style="text-align: left;">${policylist.getDrcode()}</td>
																	<td style="text-align: left;">${policylist.getTest()}</td>
																	<td style="text-align: left;">${policylist.getCharges()}</td>
																</tr>
															</tbody>
														</table></td>
													</tr>
												</table>
											</div>

										</div>
									</div>
								</div>



								<!-- Validation to EPM details -->





								<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; margin-top: 10px; background-color: #337ab7; padding: 13px;">
										Validation to EPM details
										<button id="hideshow" type="button"
											class="btn btn-info btn-sm" onclick="myFunctionemp()">show
											& hide</button>
									</div>



									<div class="panel-body" id="showemp">


										<div class="container table-responsive py-5">
											<table class="table table-bordered table-hover">
												<thead class="thead-dark">
													<tr>
														<th scope="col">Policy NO</th>
														<th scope="col">Receipt Number</th>
														<th scope="col">Pay Type</th>
														<th scope="col">Receipt Date</th>
														<th scope="col">Orig Amount</th>
														<th scope="col">Cheque Number</th>
														<th scope="col">Cheque Date</th>
														<th scope="col">Cheque Type</th>

													</tr>
												</thead>
												<tbody>
													<tr>
														<td>${policylist.getPolicyno()}</td>
														<td>${policylist.getCollectionReceipt_Number()}</td>
														<td>${policylist.getPAY_TYPE()}</td>
<%-- 													<td>	<c:set var="formattedDate"> --%>
<%-- 															<fmt:formatDate --%>
<%-- 																value="${policylist.collectionReceipt_Date}" --%>
<%-- 																pattern="dd/MM/yyyy" /> --%>
<%-- 														</c:set></td> --%>
														
<%-- 													 	<td><c:out value="${formattedDate}"/></td> --%>
														<td>${policylist.getCollectionReceipt_Date()}</td>
														<td>${policylist.getCollectionOrig_Amount()}</td>
														<td>${policylist.getCollection_cheque_number()}</td>
														<td>${policylist.getCollection_cheque_date()}</td>
														<td>${policylist.getCollectionCheque_Type()}</td>
													</tr>

												</tbody>
											</table>
										</div>

										<div class="row readonlydata">
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="fdetails">
													<tr>
														<td>Client Type :</td>
														<td><input type="text" id="clientType"
															name="clientType" value=" " onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>

													<tr>
														<td>NRE/NRO Indication :</td>
														<td><select name="nrenroind" id="nrenroind" >
																<option value="NRO" selected>NRO</option>
																</select></td>
													</tr>
													<tr>
														<td>Payment Mode :</td>
														<td><select name="paymentMode" id="paymentMode">
																<option value="Cheque" selected >Cheque</option>
																<option value="NEFT" id="neft">NEFT</option>
																<option value="Direct Credit" id="directcredit">Direct
																	Credit</option>
																<option value="Direct Credit-NRE" id="fmode">Direct
																	Credit-NRE</option>
																<option value="NEFT-NRE" id="gmode">NEFT-NRE</option>
																<option value="Cheque" id="cheque">cheque</option>
																</select></td>
													</tr>
													<tr>
														<!-- 														<input type="hidden" -->
														<%-- 															value="${policylist.getMasterBankAccount()}"> --%>

														<td>M-account No. :<span class="starmark"></span></td>
														<td><input type="hidden" id="mAccount"
															value="${policylist.getMasterBankAccount()}"><input
															type="text" id="mAccountNumber"
															value="${policylist.getMasterBankAccount()}"
															name="accountNumber" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"></td>
													</tr>
													<tr>


														<td>V-Account No. :<span class="starmark"></span></td>
														<td><input type="text" id="vAccountNumber"
															name="Vaccount" onkeypress="return IsAlphaNumeric(event)"
															value="${policylist.getMasterBankAccount()}"
															oninput="validatePassword()" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"><input
															type="hidden" id="vAccount"
															value="${policylist.getMasterBankAccount()}"></td>
													</tr>

													<tr>



														<td><small id="passwordMsg" class="text-danger"></small>
															<small id="success" style="color: green;"></small></td>
													</tr>

													<tr>


														<td>Cheque Type :<span class="starmark"></span></td>
														<td><input type="text" name="chequetype" value=""
															id="chequeType" onblur="getchequeDetails(this)"
															onkeypress="getchequeDetails(this)" onDrag="return false"
															onDrop="return false" autocomplete="off"></td>
													</tr>


													<tr>
														<td>Dispatched By :</td>
														<td><input type="text" name="dispatchedBy" readonly
															tabindex=-1 value=" " onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>Instructions :</td>
														<td colspan=2><input type="text" name="instructions"
															id="instructions" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
												</table>
											</div>
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="fdetails">
													<tr>
														<td>Assignee Id :</td>
														<td><input type="text" name="assigneeId"
															id="assigneeId" onblur="getAssigneeId(this)"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false" value=" "
															readonly></td>



														<td id="tdnoc">NOC <input type="checkbox"
															id="checkboxnoc">&nbsp;Yes <br> NOC <input
															type="checkbox" id="checkboxnocno">&nbsp;No
														</td>


														<td><table
																class="table table-bordered border-primary"
																id="showtablenoc" style="display: none;">
																<tbody>
																	<tr>
																		<td style="text-align: left;"><label>Lan
																				No.</label><input type="text" name="lanno"
																			onCopy="return false" onDrag="return false"
																			onDrop="return false" onPaste="return false"></td>
																	</tr>
																	<tr>
																		<td style="text-align: left;"><label>NOC
																				Date.</label><input type="date" id="nocDate"
																			placeholder="Date" name="nocDate"></td>
																	</tr>
																</tbody>
															</table></td>





														<!-- <td id="tdnoc">NOC <input type="radio" id="nocyes"
															name="noc" value="Yesnoc">&nbsp;Yes <br> NOC
															<input type="radio" id="nocno" name="noc" value="nonoc">&nbsp;No

														</td>
														
														
														
														
														
<td><table class="table table-bordered border-primary" id="showNOC" style="display: none;">
                <tbody>
                    <tr>
                        <td style="text-align: left;"><input type="text" id="lanno"/> <span>Lan No.</span></td>
                        <td style="text-align: left;"><input type="date" id="nocDate" name="nocDate"><span>Noc Date</span></td>
                     </tr>
                </tbody>
            </table></td> -->

													</tr>



													<td><table class="table table-bordered border-primary"
															id="showNOC" style="display: none;">
															<tbody>
																<tr>
																	<td style="text-align: left;"><input type="text"
																		id="lanno" /> <span>Lan No.</span></td>
																	<td style="text-align: left;"><input type="date"
																		id="nocDate" name="nocDate"><span>Noc
																			Date</span></td>
																</tr>
															</tbody>
														</table></td>


													<tr>
														<td>V Policy No. :</td>
														<td><input type="text" name="vPolicyNo" id="vPoli"
															style="text-align: left;" onPaste="return false"
															onDrag="return false" onDrop="return false"
															autocomplete="off" /></td>
													</tr>

													<!-- &nbsp;&nbsp;  -->
													<tr>
														<td>Assignee Name :</td>
														<td><input type="text" name="assigneename"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false" value=""
															readonly></td>
													</tr>


													<tr>
														<td>Cust Name :</td>
														<td><input type="text" name="custName" readonly
															tabindex=-1 value="${policylist.getCustomerFullName() } "
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Client Id :</td>
														<td><input type="text" name="clientId1" readonly
															tabindex=-1 value="${policylist.getClientId()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>

													<tr>
														<td>M-MICR Code :</td>
														<td><input type="text" name="mmicrCode"
															id="mmicrCode" value="${policylist.getMICRCode()}"
															onblur="getMicrDetails(this)"
															onkeypress="getMicrDetails(this)" readonly value=""
															onCopy="return false" onDrag="return false"
															autocomplete="off" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>Gateway :</td>
														<td><input type="text" name="gateway" id="gateway"
															value="" onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"
															autocomplete="off" readonly></td>
													</tr>
													<tr>
														<td>Bank Name :</td>
														<td><input type="text" name="bankName" id="bankName"
															readonly tabindex=-1 value="" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>M-NM Code:</td>
														<td><input type="text" name="nmcode" id="mnmCode"
															value=" " readonly tabindex=-1 onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>Branch Name :</td>
														<td><input type="text" name=branchName
															id="branchname" readonly tabindex=-1 value=""
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>

												</table>
											</div>
										</div>
									</div>
								</div>


								<!-- 								<div class="panel panel-primary"> -->
								<!-- 									<div class="panel-heading" align="center" -->
								<!-- 										style="color: white; margin-top: 10px; background-color: #337ab7; padding: 13px;"> -->
								<!-- 										One Rupee Credit -->
								<!-- 										<button id="hideshow" type="button" -->
								<!-- 											class="btn btn-info btn-sm" onclick="myFunctionOne()">show -->
								<!-- 											& hide</button> -->
								<!-- 									</div> -->
								<!-- 									<div class="panel-body" id="showOneRupee"> -->
								<!-- 										<div class="row readonlydata"> -->
								<!-- 											<div class="col-sm-6 col-md-6"> -->
								<!-- 												<table class="fdetails"> -->

								<!-- 													<tr> -->
								<!-- 														<td>Customer Name :</td> -->
								<!-- 														<td><input type="text" name="name1" readonly -->
								<%-- 															tabindex=-1 value="${policylist.getCustomerFullName() }" --%>
								<!-- 															onCopy="return false" onPaste="return false" -->
								<!-- 															style="width: 380px"></td> -->
								<!-- 													</tr> -->

								<!-- 													<tr> -->
								<!-- 														<td>Rupee one Account Number :</td> -->
								<!-- 														<td><input type="text" id="onersAccountNumber" -->
								<%-- 															readonly value="${ cheque.getmAccountNumber()}" --%>
								<!-- 															name="onersAccountNumber" onCopy="return false" -->
								<!-- 															onDrag="return false" onDrop="return false" -->
								<!-- 															onPaste="return false" autocomplete="off"></td> -->
								<!-- 													</tr> -->

								<!-- 													<tr> -->
								<!-- 														<td>Name matched <input type="radio" name="checkName" -->
								<!-- 															id="Namechecked" value="OkToProcess" class="fakeradio"> -->
								<!-- 														</td> -->

								<!-- 														<td><input type="text" name="reason" id="Reason" -->
								<!-- 															tabindex=-1 value="" autocomplete="off" -->
								<!-- 															style="width: 360px"></td> -->


								<!-- 													</tr> -->


								<!-- 													<tr> -->
								<!-- 														<td>Reverse <input type="radio" name="checkName" -->
								<!-- 															id="reverse" value="reverse" class="fakeradio"></td> -->


								<!-- 														<td><input type="text" name="adddiscr" -->
								<!-- 															id="newadddiscr" tabindex=-1 autocomplete="off" value="" -->
								<!-- 															style="width: 360px"></td> -->


								<!-- 													</tr> -->
								<!-- 												</table> -->
								<!-- 											</div> -->
								<!-- 											<div class="col-sm-6 col-md-6"> -->
								<!-- 												<table class="fdetails"> -->
								<!-- 													<tr> -->
								<!-- 														<td>One Rs Name :</td> -->
								<!-- 														<td class="nameradio"><input type="text" -->
								<!-- 															name="oneRsName" readonly tabindex=-1 -->
								<%-- 															value="${cheque.getOneRsName()}" onCopy="return false" --%>
								<!-- 															onPaste="return false" style="width: 360px"></td> -->
								<!-- 													</tr> -->


								<!-- 													<tr> -->
								<!-- 														<td>IFSC code :</td> -->
								<!-- 														<td><input type="text" name="onersifscCode" -->
								<!-- 															id="onersifscCode" readonly -->
								<%-- 															value="${cheque.getIfscCode()}" onCopy="return false" --%>
								<!-- 															onDrag="return false" onDrop="return false" -->
								<!-- 															onPaste="return false" autocomplete="off"></td> -->
								<!-- 													</tr> -->
								<!-- 												</table> -->
								<!-- 											</div> -->
								<!-- 										</div> -->
								<!-- 									</div> -->
								<!-- 								</div> -->


								<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; margin-top: 10px; margin-bottom: 10px; background-color: #337ab7; padding: 13px;">
										Discrepancy Details
										<button id="hideshow" type="button"
											class="btn btn-info btn-sm" onclick="myFunctiondis()">show
											& hide</button>
									</div>
									<div class="panel-body" id="showdis">
										<div class="row">
											<div class="col-sm-8 col-md-8 p-5 ">
												<table class="discdetails">
													<tr>
														<td width="18%">Discrepancy Raised Ind <span
															style="color: red;">*</span> :
														</td>
														<td><select id="selectchoice">

																<option value="yes">Yes</option>
																<option value="no" selected>No</option>
														</select></td>
													</tr>
													<tr>
													<tr>


														<td>Discrepancy Tag :</td>
														<td>
															<div class="disctag" id="reasonsdis"
																style="display: none;">

																<form:checkboxes var="displaydata" id="discripancytag"
																	name="discripancytag" items="${ displaydata }"
																	path="displaydata" />
																<!-- </br>  -->
																<input type="checkbox" name="othersreason"
																	value="${ displaydata }" id="othersreason"> <span
																	id="others">OTHER</span> <input type="text"
																	name="DiscrepancyTag" id="adddiscr" autocomplete="off">

															</div>
														</td>

														<%-- 
										 			<td>Discrepancy Tag :</td>
													<td>
														<div>
														 <select name="discripancytag" id="discripancytag">
									<option value="">----select Discrepancy----</option>
									<c:forEach var="displaydata" items="${displaydata }">
										<option value="${displaydata}">${displaydata}</option>
									</c:forEach> 
									</select><br> <br>
									
									<lable id="othersreason"> <b>Other Reason</b></lable>
								&nbsp;&nbsp;<input type="checkbox" id="others" name="others"
									class="largerCheckbox">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input
									type="text" name="adddiscr" id="adddiscr" autocomplete="off"
									style="width: 650px;"> <br> <br>
									
									
									
									
									</div>
													</td>  --%>



													</tr>



												</table>
											</div>
											<div class="col-sm-4 col-md-4 p-5 ">
												<table class="table righttable">
													<tr>
														<td>Cheque Copy :<span class="starmark"></span></td>
														<td><input type="radio" id="Cheque" name="Cheque"
															value="Yes">Yes <br> <input type="radio"
															id="Cheque" name="Cheque" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Passbook :<span class="starmark"></span></td>
														<td><input type="radio" id="Passbook" name="Passbook"
															value="Yes">Yes <br> <input type="radio"
															id="Passbook" name="Passbook" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Bank Statement :<span class="starmark"></span></td>
														<td><input type="radio" id="Bank" name="Bank"
															value="Yes">Yes <br> <input type="radio"
															id="Bank" name="Bank" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
												</table>
											</div>
										</div>
									</div>
								</div>
								<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; background-color: #337ab7; padding: 13px;">Other
										Remarks</div>
									<div class="panel-body">
										<div class="row readonlydata">
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="cncd">
													<tr>
														<td>Remarks By :</td>
														<td class="oremark"><input type="text" readonly
															tabindex=-1 value="${user.getEmpid() }" name="remarksBy"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Remarks :</td>
														<!-- <td class="oremark"><textarea cols="40" rows="3" name="remarks"></textarea></td> -->
														<td class="oremark"><input type="text" readonly
															tabindex=-1 name="remarks" id="remarks" value="Process"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<!-- <tr>
						      				<td>Maker Submitted On : </td>
						      				<td class="oremark"><input type="text" name="makerSubmittedOn"></td>
						      			</tr> -->
												</table>
											</div>
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="cncd">
													<tr>
														<td>Remark Date :</td>
														<td class="oremark"><input type="text" readonly
															name="remarkDate" id="remarkDate" onCopy="return false"
															onDrag="return false" onDrop="return false"
															value="${currentdate}" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Reference :</td>
														<td class="oremark"><input type="text"
															name="reference" autocomplete="off" onCopy="return false"
															onDrag="return false" onDrop="return false"></td>
													</tr>
												</table>
											</div>
										</div>
									</div>
								</div>
							</div>

						</c:forEach>


						<div class="chequebtndiv" align="center">
							<input type="submit" name="submit" value="Save" class="save"
								id="sav">
							<!-- <button>Save and Home</button> -->
							<input type="submit" name="submit" value="Save and Next"
								class="save" id="sav1">
							<button type="reset">Reset</button>
							<button type="button">
								<a href="/mainapp/${controller}/show">Back</a>
							</button>
						</div>

					</form>
				</div>
			</div>
		</div>
	</div>



	<div id="xyz">
		<div id="popupContact1">
			<form action="../freelook/savesplit" method="post" id="cvform"
				name="form">
				<img align="right" id="close1" src="../image/3.png" height="30px"
					onclick="div_hide()"> <br>

				<div class="panel panel-primary">
					<div class="panel-heading" align="center"
						style="color: white; margin-top: 10px; background-color: #337ab7; padding: 13px;">
						Validation to EPM details
						<!-- 						<button id="hideshow" type="button" class="btn btn-info btn-sm" -->
						<!-- 							onclick="myFunctionemp()">show & hide</button> -->
					</div>
					<c:forEach var="policylist" items="${ policylist }">

						<div class="example-button container wrap"
							style="text-align: center; margin-top: 14px;">

							<a class="btn btn-rounded btn-primary" id="ICICIBankxyz">ICICI
								Bank</a> <a class="btn btn-rounded btn-primary" id="ICICIBankNRExyz">ICICI
								Bank - NRE</a> <a class="btn btn-rounded btn-primary"
								id="OtherBankxyz" style="margin-left: 50px;">Other Bank</a> <a
								class="btn btn-rounded btn-primary" id="OtherBankNRExyz">Other
								Bank - NRE</a> <a class="btn btn-rounded btn-primary"
								id="refreshxyz">Refresh</a>

						</div>

						<div class="panel-body" id="showemp">
							<div class="row readonlydata">
								<div class="col-sm-6 col-md-6 p-5 ">
									<table class="fdetails">

										<tr>
											<!-- clientId in cheque reprocessing UI===custid in CNC file -->
											<td>Call Id :</td>
											<td><input type="text" name="callid" readonly
												tabindex=-1 value="${policylist.getCallid() }"
												onCopy="return false" onDrag="return false"
												onDrop="return false" onPaste="return false"></td>
										</tr>


										<tr>
											<td>Policy No :</td>
											<td><input type="text" name="policyno" id="rpolicyno"
												onDrag="return false" onDrop="return false" readonly
												tabindex=-1 value="${policylist.getPolicyno()}"></td>
										</tr>
										<tr>
											<br>
											<td>Client Type :</td>
											<td><input type="text" id="clientType"
												name="splitclientType" value="${policylist.getCalltype()} "
												onCopy="return false" onDrag="return false"
												onDrop="return false" onPaste="return false"></td>
										</tr>
										<tr>
											<td>V Policy No. :</td>
											<td><input type="text" name="splitVpolicy"
												id="splitvPolicyNo" style="text-align: left;"
												onPaste="return false" onDrag="return false"
												onDrop="return false" autocomplete="off" /></td>
										</tr>
										<td><small id="policyMsg" class="text-danger"></small> <small
											id="success" style="color: green;"></small></td>
										</tr>

										<tr>
											<td>NRE/NRO Indication :</td>
											<td><select name="splitNreNro" id="nrenroindxyz">
													<option value="select">---Select---</option>
													<option value="NRE">NRE</option>
													<option value="NRO">NRO</option>
											</select></td>
										</tr>
										<tr>
											<td>Payment Mode :</td>
											<td><select name="splitpaymentMode" id="paymentModexyz">


													<option value="select">---Select---</option>
													<option value="NEFT" id="neft">NEFT</option>
													<option value="Direct Credit" id="directcredit">Direct
														Credit</option>
													<option value="Direct-NRE" id="fmode">Direct
														Credit-NRE</option>
													<option value="NEFT-NRE" id="gmode">NEFT-NRE</option>
													<option value="Cheque" id="cheque">cheque</option>
											</select></td>
										</tr>
										<tr>

											<td>M-account No. :<span class="starmark"></span></td>
											<td><input type="hidden" id="mAccountxyz"
												value="${policylist.getMasterBankAccount()}"><input
												type="text" value="${policylist.getMasterBankAccount()}"
												name="splitaccountNumber" onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false" autocomplete="off"></td>
										</tr>
										<tr>


											<td>V-Account No. :<span class="starmark"></span></td>
											<td><input type="text" id="vAccountNumberxyz"
												name="splitVaccount"
												onkeypress="return IsAlphaNumeric(event)"
												value="${policylist.getMasterBankAccount()}"
												oninput="validatePassword()" onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false" autocomplete="off"><input
												type="hidden" id="vAccount"
												value="${policylist.getMasterBankAccount()}"></td>
										</tr>

										<tr>



											<td><small id="passwordMsg" class="text-danger"></small>
												<small id="success" style="color: green;"></small></td>
										</tr>

										<tr>


											<td>M-IFSC code :<span class="starmark"></span></td>
											<td><input type="text" name="splitifsc"
												value="${policylist.getMasterIFSC()}" id="mifscCodexyz"
												value="" onblur="getIfscDetails(this)"
												oninput="this.value=this.value.toUpperCase()"
												onkeypress="getIfscDetails(this)" onDrag="return false"
												onDrop="return false" autocomplete="off"><input
												type="hidden" id="mifsc"
												value="${policylist.getMasterIFSC()}"></td>
										</tr>


										<tr>
											<td>Dispatched By :</td>
											<td><input type="text" name="dispatchedBy" readonly
												tabindex=-1 value=" " onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false"></td>
										</tr>
										<tr>
											<td>Instructions :</td>
											<td colspan=2><input type="text"
												name="splitinstructions" id="instructions"
												onCopy="return false" onDrag="return false"
												onDrop="return false" onPaste="return false"></td>
										</tr>
									</table>
								</div>
								<div class="col-sm-6 col-md-6 p-5 ">
									<table class="fdetails">
										<tr>
											<td>Assignee Id :</td>
											<td><input type="text" name="assigneeId" id="assigneeId"
												onblur="getAssigneeId(this)" onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false" value=" " readonly></td>



											<!-- <td id="tdnoc">NOC <input type="checkbox"
												id="checkboxnocxyz">&nbsp;Yes <br> NOC <input
												type="checkbox" id="checkboxnocnoxyz">&nbsp;No
											</td>


											<td><table class="table table-bordered border-primary"
													id="showtablenocxyz" style="display: none;">
													<tbody>
														<tr>
															<td style="text-align: left;"><label>Lan No.</label><input
																type="text" name="lanno" onCopy="return false"
																onDrag="return false" onDrop="return false"
																onPaste="return false"></td>
														</tr>
														<tr>
															<td style="text-align: left;"><label>NOC
																	Date.</label><input type="date" id="nocDate" placeholder="Date"
																name="nocDate"></td>
														</tr>
													</tbody>
												</table></td>
 -->
											</td>





											<td><table class="table table-bordered border-primary"
													id="showNOCxyz" style="display: none;">
													<tbody>
														<tr>
															<td style="text-align: left;"><input type="text"
																id="lanno" /> <span>Lan No.</span></td>
															<td style="text-align: left;"><input type="date"
																id="nocDate" name="nocDate"><span>Noc
																	Date</span></td>
														</tr>
													</tbody>
												</table></td>

										</tr>



										<td><table class="table table-bordered border-primary"
												id="showNOC" style="display: none;">
												<tbody>
													<tr>
														<td style="text-align: left;"><input type="text"
															id="lanno" /> <span>Lan No.</span></td>
														<td style="text-align: left;"><input type="date"
															id="nocDate" name="nocDate"><span>Noc Date</span></td>
													</tr>
												</tbody>
											</table></td>



										<tr>
											<td>Assignee Name :</td>
											<td><input type="text" name="assigneename"
												onCopy="return false" onDrag="return false"
												onDrop="return false" onPaste="return false" value=""
												readonly></td>
										</tr>


										<tr>
											<td>Cust Name :</td>
											<td><input type="text" name="custName" readonly
												tabindex=-1 value=" " onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false"></td>
										</tr>
										<tr>
											<td>Client Id :</td>
											<td><input type="text" name="clientId1" readonly
												tabindex=-1 value=" " onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false"></td>
										</tr>
										<tr>
											<td>M-MICR Code :</td>
											<td><input type="text" name="mmicrCode"
												id="mmicrCodexyz" value=" " onblur="getMicrDetails(this)"
												onkeypress="getMicrDetails(this)" readonly value=""
												onCopy="return false" onDrag="return false"
												autocomplete="off" onDrop="return false"
												onPaste="return false"></td>
										</tr>
										<tr>
											<td>Merge-IFSC code :</td>
											<td><input type="text" name="mergeifsc"
												id="mergeifscxyz" value="" onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false" autocomplete="off" readonly></td>
										</tr>
										<tr>
											<td>Bank Name :</td>
											<td><input type="text" name="bankName" id="bankNamexyz"
												readonly tabindex=-1 value="" onCopy="return false"
												onDrag="return false" onDrop="return false"
												onPaste="return false"></td>
										</tr>
										<tr>
											<td>M-NM Code :</td>
											<td><input type="text" name="nmcode" id="mnmCodexyz"
												value=" " readonly tabindex=-1
												value="${policylist.getMasterNmCode()}"
												onCopy="return false" onDrag="return false"
												onDrop="return false" onPaste="return false"></td>
										</tr>
										<tr>
											<td>Branch Name :</td>
											<td><input type="text" name="branchname"
												id="branchnamexyz" readonly tabindex=-1 value=""
												onCopy="return false" onDrag="return false"
												onDrop="return false" onPaste="return false"></td>
										</tr>

									</table>
								</div>
							</div>
						</div>


						<div class="panel panel-primary">
							<div class="panel-heading" align="center"
								style="color: white; margin-top: 10px; margin-bottom: 10px; background-color: #337ab7; padding: 13px;">
								Discrepancy Details
								<button id="hideshow" type="button" class="btn btn-info btn-sm"
									onclick="myFunctiondisxyz()">show & hide</button>
							</div>
							<div class="panel-body" id="showdisxyz">
								<div class="row">
									<div class="col-sm-8 col-md-8 p-5 ">
										<table class="discdetails">
											<tr>
												<td width="18%">Discrepancy Raised Ind <span
													style="color: red;">*</span> :
												</td>
												<td><select id="selectchoicexyz">

														<option value="yes">Yes</option>
														<option value="no" selected>No</option>
												</select></td>
											</tr>
											<tr>
											<tr>
												<td>Discrepancy Tag :</td>
												<td>
													<div class="disctag" id="reasonsdisxyz"
														style="display: none;">

														<form:checkboxes var="displaydatadisc" id="discripancytag"
															name="splitdiscrepancy" items="${ displaydatadisc }"
															path="displaydatadisc" />
														<!-- </br>  -->
														<input type="checkbox" name="DiscrepancyTag"
															value="${ displaydatadisc }" id="othersreasonxyz">
														<span id="others">OTHER</span> <input type="text"
															name="splitdiscrepancy" id="adddiscr" autocomplete="off">

													</div>
												</td>

											</tr>

										</table>
									</div>
									<div class="col-sm-4 col-md-4 p-5 ">
										<table class="table righttable">
											<tr>
												<td>Cheque Copy :<span class="starmark"></span></td>
												<td><input type="radio" id="Cheque" name="Cheque"
													value="Yes">Yes <br> <input type="radio"
													id="Cheque" name="Cheque" value="Yes Discripant">Yes
													Discripant</td>
											</tr>
											<tr>
												<td>Passbook :<span class="starmark"></span></td>
												<td><input type="radio" id="Passbook" name="Passbook"
													value="Yes">Yes <br> <input type="radio"
													id="Passbook" name="Passbook" value="Yes Discripant">Yes
													Discripant</td>
											</tr>
											<tr>
												<td>Bank Statement :<span class="starmark"></span></td>
												<td><input type="radio" id="Bank" name="Bank"
													value="Yes">Yes <br> <input type="radio"
													id="Bank" name="Bank" value="Yes Discripant">Yes
													Discripant</td>
											</tr>
										</table>
									</div>
								</div>
							</div>
						</div>

						<hr>
						<div class="chequebtndiv" align="center">
							<centre> <input type="submit" name="submit" value="Save"
								class="savesplit"> </centre>
						</div>


					</c:forEach>
				</div>

			</form>

		</div>
	</div>




</body>
</html>