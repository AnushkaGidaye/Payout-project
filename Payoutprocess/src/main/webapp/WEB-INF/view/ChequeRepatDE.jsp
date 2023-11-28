<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Cheque Data Entry</title>

<script>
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

<%-- <spring:url value="../js/validation.js" var="validationjs" /> --%>
<%-- <script src="${ validationjs }"></script> --%>

<%-- <spring:url value="../js/cheque.js" var="chequejs" /> --%>
<%-- <script src="${ chequejs }"></script> --%>

<%-- <spring:url value="../js/DE.js" var="dejs" /> --%>
<%-- <script src="${ dejs }"></script> --%>


<spring:url value="../js/RepatDE.js" var="repatedejs" />
<script src="${ repatedejs }"></script>


<link rel="stylesheet" href="../css/DE.css">
<link rel="stylesheet" href="../css/Element.css">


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
					<form action="../Cheque/saveRepatPull" method="post">

						<div>
							<table id="POITable1" border="1">
								<tr>
									<td></td>
								</tr>
							</table>
						</div>

						<!-- CNC File FIelds -->


						<c:forEach var="repatlist" items="${ repatlist }">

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
																tabindex=-1 value="${repatlist.getCallid() }"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Policy No :</td>
															<td><input type="text" name="policyNo"
																id="rpolicyno" onDrag="return false"
																onDrop="return false" readonly tabindex=-1
																value="${repatlist.getPolicyno()}"></td>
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
															<td><input type="text" name="callId" readonly
																tabindex=-1 value="${repatlist.getCustid()}"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>
														<tr>
															<td>Cross Application No. :</td>
															<td><input type="text" name="capplicationNo"
																value="${repatlist.getApplicationno() }" readonly
																tabindex=-1 onDrag="return false" onDrop="return false"
																onPaste="return false"></td>
														</tr>

														<tr>
															<td>Call Received Date. :</td>
															<td><input type="text" name="recvddatedateformat"
																value="${repatlist.getRecvddatedateformat() }" readonly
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
																tabindex=-1 value="${repatlist.getCustomerFullName() }"
																onCopy="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Subtype :</td>
															<td><input type="text" name="holdsubtype"
																value="${repatlist.getSubtype()}" readonly tabindex=-1
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Call Source :</td>
															<td><input type="text" name="callsource"
																value="${repatlist.getCallsource()}" readonly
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

														<!-- 														<tr> -->
														<!-- 															<td>Hold Reason :</td> -->
														<!-- 															<td><input type="text" name="holdreason" readonly -->
														<%-- 																tabindex=-1 value=" ${policylist.getHoldReason()}" --%>
														<!-- 																onCopy="return false" onDrag="return false" -->
														<!-- 																onDrop="return false" onPaste="return false"></td> -->
														<!-- 														</tr> -->
														<tr>
															<td>Hold Flag :</td>
															<td><input type="text" name="holdflag" readonly
																tabindex=-1 value=" ${repatlist.getHoldflag()}"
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
																			<td style="text-align: left;">${repatlist.getHoldcallid()}</td>
																			<td style="text-align: left;">${repatlist.getHoldReason()}</td>
																			<td style="text-align: left;">${repatlist.getHoldowner()}</td>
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
														<td><input type="text" name="clientType"
															value="${repatlist.getContractSuspence_amount()}"
															onCopy="return false" onDrag="return false"
															style="text-align: right;" onDrop="return false"
															onPaste="return false" readonly></td>
													</tr>

													<tr>
														<td>Sum Assured :</td>
														<td><input type="text" name="SumAssured"
															id="SumAssured" style="text-align: right;"
															value="${repatlist.getSumAssured()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false" readonly></td>
													</tr>
													<tr>
														<td>StampDuty :</td>
														<td><input type="text" name="StampDuty"
															style="text-align: right;"
															value="${repatlist.getStampDuty()}" id="StampDuty"
															onDrag="return false" onDrop="return false"
															autocomplete="off" readonly></td>
													</tr>
													<tr>
														<td>Medical charges :</td>
														<td><input type="text" name="Medicalcharges"
															style="text-align: right;" id="Medicalcharges"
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
																	<td style="text-align: left;">${repatlist.getDrcode()}</td>
																	<td style="text-align: left;">${repatlist.getTest()}</td>
																	<td style="text-align: left;">${repatlist.getCharges()}</td>
																</tr>
															</tbody>
														</table></td>
													</tr>
												</table>
											</div>

										</div>
									</div>
								</div>








								<!--                          Repat split  -->





								<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; background-color: #337ab7; padding: 13px;">Calculation of Repat 
								Spilt Payment</div>
									<div class="panel-body">
										<div class="row readonlydata">
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="cncd">
													<tr>
														<td>Suspence Amount :</td>
														<td class="oremark"><input type="text"  id="susAmount"
														 name="repatSusAmount" style="text-align: left;"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false" autocomplete="off"></td>
													</tr>
													<tr>
														<td>NRE Amount:</td>
														<td class="oremark"><input type="text" id="nREAmount" onblur="checkROAmount()"
															tabindex=-1 name="repatNREAmount"  
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													
													<tr>
														<td>NRO Amount :</td>
														<td class="oremark"><input type="text" id="nROAmount" 
															tabindex=-1  name="repatNROAmount"  readonly
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false">
															<button type="button" class="btn btn-outline-secondary" id="splitPyament"  >Split Payment</button>
															
															</td>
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

									<div class="example-button container wrap"
										style="text-align: center; margin-top: 14px;">

										<a class="btn btn-rounded btn-primary" id="ICICIBank">ICICI
											Bank</a> <a class="btn btn-rounded btn-primary" id="ICICIBankNRE">ICICI
											Bank - NRE</a> <a class="btn btn-rounded btn-primary"
											id="OtherBank" style="margin-left: 50px;">Other Bank</a> <a
											class="btn btn-rounded btn-primary" id="OtherBankNRE">Other
											Bank - NRE</a> <a class="btn btn-rounded btn-primary"
											id="refresh">Refresh</a>

									</div>

									<div class="panel-body" id="showemp">
										<div class="row readonlydata">
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="fdetails">
													<tr>
														<td>Client Type :</td>
														<td><input type="text" name="clientType" value=" "
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>V Policy No :</td>
														<td><input type="text" name="vPolicyNo"
															id="vPolicyNo" style="text-align: left;"
															onPaste="return false" onDrag="return false"
															onDrop="return false" autocomplete="off" /></td>
													</tr>
													<tr>
														<td>NRE/NRO Indication :</td>
														<td><select name="nreNroIndication" id="Repatnrenroind">
																<option value="select">---Select---</option>
																<option value="NRE">NRE</option>
																<option value="NRO">NRO</option>
														</select></td>
													</tr>
													<tr>
														<td>Payment Mode :</td>
														<td><select name="paymentMode" id="paymentMode">
																<option value="select">---Select---</option>
																<option value="NEFT" id="neft">NEFT</option>
																<option value="Direct Credit" id="directcredit">Direct
																	Credit</option>
																<option value="Direct-NRE" id="fmode">Direct
																	Credit-NRE</option>
																<option value="NEFT-NRE" id="gmode">NEFT-NRE</option>
																<option value="Cheque" id="cheque">cheque</option>
																<select></td>
													</tr>
													<tr>
														<input type="hidden"
															value="${repatlist.getMasterBankAccount()}">

														<td>M-account No :<span class="starmark"></span></td>
														<td><input type="text" id="mAccountNumber" value=""
															name="accountNo" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"></td>
													</tr>
													<tr>


														<td>V-Account No :<span class="starmark"></span></td>
														<td><input type="text" id="vAccountNumber"
															name="vaccount" onkeypress="return IsAlphaNumeric(event)"
															value="" oninput="validatePassword()"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"
															autocomplete="off"><input type="hidden"
															id="vAccount" value=""></td>
													</tr>

													<tr>



														<td><small id="passwordMsg" class="text-danger"></small>
															<small id="success" style="color: green;"></small></td>
													</tr>

													<tr>


														<td>M-IFSC code :</td>
														<td><input type="text" name="ifscCode" value=""
															id="mifscCode" onkeypress="fn1()" onDrag="return false"
															onDrop="return false" autocomplete="off"> <!-- 															<input type="hidden" id="mifsc"  value="" > -->
														</td>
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
															id="assigneeId" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"
															value="${repatlist.getAssigneeId() }" readonly></td>



														<td id="tdnoc">NOC <input type="checkbox" name="noc" value="Yes"
															id="checkboxnoc">&nbsp;Yes <br> NOC <input
															type="checkbox" name="noc" value="No" id="checkboxnocno">&nbsp;No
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



													<!-- &nbsp;&nbsp;  -->
													<tr>
														<td>Assignee Name :</td>
														<td><input type="text" name="assigneeName"
															id="assigneeName" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"
															value="${repatlist.getAssigneeName() }" readonly></td>
													</tr>


													<tr>
														<td>Cust Name :</td>
														<td><input type="text" name="custFullName"
															tabindex=-1 value="${repatlist.getCustomerFullName() }"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Client Id :</td>
														<td><input type="text" name="clientId1"
															id="clientId1" readonly tabindex=-1
															value="${repatlist.getCustid()}" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>M-MICR Code :</td>
														<td><input type="text" name="mmicrCode"
															id="mmicrCode" value=" " onblur="getMicrDetails(this)"
															onkeypress="getMicrDetails(this)" readonly value=""
															onCopy="return false" onDrag="return false"
															autocomplete="off" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>Merge-IFSC code :</td>
														<td><input type="text" name="mergeIfsc"
															id="mergeifsc" value="${repatlist.getMergeIfsc()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"
															autocomplete="off" readonly></td>
													</tr>
													<tr>
														<td>Bank Name :</td>
														<td><input type="text" name="bankName" id="bankName"
															tabindex=-1 value="" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>M-NM Code :</td>
														<td><input type="text" name="nMCode" id="mnmCode"
															value=" " tabindex=-1 value="${repatlist.getNewNM()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Branch Name :</td>
														<td><input type="text" name="branchname"
															id="branchname" tabindex=-1
															value="${repatlist.getLocation1()}" value=""
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>

												</table>
											</div>
										</div>
									</div>
								</div>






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
														<td><select id="selectchoice"
															name="discrepancyRaised">

																<option value="yes" id="Discrepancy">Yes</option>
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
																	name="discrepancyTag" items="${ displaydata }"
																	path="displaydata" />
																<!-- </br>  -->
																<input type="checkbox" name="DiscrepancyTag"
																	value="${ displaydata }" id="othersreason"> <span
																	id="others">OTHER</span> <input type="text"
																	name="discrepancyTag" id="adddiscr" autocomplete="off">

															</div>
														</td>





													</tr>



												</table>
											</div>
											<div class="col-sm-4 col-md-4 p-5 ">
												<table class="table righttable">
													<tr>
														<td>Cheque Copy :<span class="starmark"></span></td>
														<td><input type="radio" id="Cheque" name="chequeCopy"
															value="Yes">Yes <br> <input type="radio"
															id="Cheque" name="chequeCopy" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Passbook :<span class="starmark"></span></td>
														<td><input type="radio" id="Passbook" name="passbook"
															value="Yes">Yes <br> <input type="radio"
															id="Passbook" name="passbook" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Bank Statement :<span class="starmark"></span></td>
														<td><input type="radio" id="Bank"
															name="bankStatement" value="Yes">Yes <br> <input
															type="radio" id="Bank" name="bankStatement"
															value="Yes Discripant">Yes Discripant</td>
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
															value="${currentdate}" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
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
<!-- 							<input type="submit" name="submit" value="Save and Next" -->
<!-- 								class="save" id="sav1"> -->
<!-- 							<button type="reset">Reset</button> -->
							<!-- <button type="button"> -->
							<%--<a href="/mainapp/${controller}/show">Back</a> --%>
							<!--</button> -->
							<button type="submit" class="back backdata" id="back" name="back"
								formaction="../Cheque/backrepat" formmethod="post">Back</button>
                       </div>

					</form>
					
		  
		

		 		</div>
			</div>
		</div>
	</div>











<%-- <form action="../Cheque/saveRepatPull" method="post"> --%>

<div id="xyz">
<div id="popupContact1">
				<form action="../Cheque/saveRepatAddDetails" method="post" id="cvform" name="form">
					<img id="close1" src="../image/3.png" onclick="div_hide()">

	<div class="panel panel-primary">
									<div class="panel-heading" align="center"
										style="color: white; margin-top: 10px; background-color: #337ab7; padding: 13px;">
										Validation to EPM details
<!-- 										<button id="hideshow" type="button" -->
<!-- 											class="btn btn-info btn-sm" onclick="myFunctionemp()">show -->
<!-- 											& hide</button> -->
									</div>
<c:forEach var="repatlist" items="${ repatlist }">
									<div class="example-button container wrap"
										style="text-align: center; margin-top: 14px;">

										<a class="btn btn-rounded btn-primary" id="ICICIBankRepat">ICICI
											Bank</a> <a class="btn btn-rounded btn-primary" id="ICICIBankNRERepat">ICICI
											Bank - NRE</a> <a class="btn btn-rounded btn-primary"
											id="OtherBankRepat" style="margin-left: 50px;">Other Bank</a> <a
											class="btn btn-rounded btn-primary" id="OtherBankNRERepat">Other
											Bank - NRE</a> <a class="btn btn-rounded btn-primary"
											id="Repatrefresh">Refresh</a>

									</div>
									
									
	

									<div class="panel-body" id="showemp">
										<div class="row readonlydata">
											<div class="col-sm-6 col-md-6 p-5 ">
												<table class="fdetails">
													
														<tr>
															<!-- clientId in cheque reprocessing UI===custid in CNC file -->
															<td>Call Id :</td>
															<td><input type="text" name="Callid" readonly
																tabindex=-1 value="${repatlist.getCallid() }"
																onCopy="return false" onDrag="return false"
																onDrop="return false" onPaste="return false"></td>
														</tr>


														<tr>
															<td>Policy No :</td>
															<td><input type="text" name="policyNo"
																id="rnroDepolicyno" onDrag="return false"
																onDrop="return false" readonly tabindex=-1
																value="${repatlist.getPolicyno()}"></td>
														</tr>
													<tr>
														<td>Client Type :</td>
														<td><input type="text" name="clientType" value=" "
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>V Policy No :</td>
														<td><input type="text" name="nroDeVpolicy"
															id="nroDevPolicyNo" style="text-align: left;"
															onPaste="return false" onDrag="return false"
															onDrop="return false" autocomplete="off" /></td>
													</tr>
													<tr>
														<td>NRE/NRO Indication :</td>
														<td><select name="dENroNreNroIndication" id="nrenroind">
																<option value="select">---Select---</option>
																<option value="NRE">NRE</option>
																<option value="NRO">NRO</option>
														</select></td>
													</tr>
													<tr>
														<td>Payment Mode :</td>
														<td><select name="dENropaymentMode" id="RepatpaymentMode">
																<option value="select">---Select---</option>
																<option value="NEFT" id="neft">NEFT</option>
																<option value="Direct Credit" id="directcredit">Direct
																	Credit</option>
																<option value="Direct-NRE" id="fmode">Direct
																	Credit-NRE</option>
																<option value="NEFT-NRE" id="gmode">NEFT-NRE</option>
																<option value="Cheque" id="cheque">cheque</option>
																<select></td>
													</tr>
													<tr>
														<input type="hidden"
															value="${repatlist.getMasterBankAccount()}">

														<td>M-account No. :<span class="starmark"></span></td>
														<td><input type="text" id="mRepatAccountNumber" value=""
															name="dENroAccountNo" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false" autocomplete="off"></td>
													</tr>
													<tr>


														<td>V-Account No. :<span class="starmark"></span></td>
														<td><input type="text" id="vRepatAccountNumber"
															name="dENroVaccount" onkeypress="return IsAlphaNumeric(event)"
															value="" oninput="validatePassword()"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"
															autocomplete="off"><input type="hidden"
															id="vAccount" value=""></td>
													</tr>

													<tr>



														<td><small id="passwordMsg" class="text-danger"></small>
															<small id="success" style="color: green;"></small></td>
													</tr>

													<tr>


														<td>M-IFSC code :</td>
														<td><input type="text" name="dENroIFSCCode" value=""
															id="mRepatifscCode" onkeypress="fn1()" onDrag="return false"
															onDrop="return false" autocomplete="off"> <!-- 															<input type="hidden" id="mifsc"  value="" > -->
														</td>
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
															id="assigneeId" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"
															value="${repatlist.getAssigneeId() }" readonly></td>



														<td id="tdnoc">NOC <input type="checkbox" name="dENroNOc" value="Yes"
															id="checkboxnocRepat">&nbsp;Yes <br> NOC <input
															type="checkbox" name="noc" value="No" id="checkboxnocnoRepat">&nbsp;No
														</td>


														<td><table
																class="table table-bordered border-primary"
																id="showtablenocRepat" style="display: none;">
																<tbody>
																	<tr>
																		<td style="text-align: left;"><label>Lan
																				No.</label><input type="text" name="dENroLanNO"
																			onCopy="return false" onDrag="return false"
																			onDrop="return false" onPaste="return false"></td>
																	</tr>
																	<tr>
																		<td style="text-align: left;"><label>NOC
																				Date.</label><input type="date" id="nocDate"
																			placeholder="Date" name="dENroNocDate"></td>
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

	

													<!-- &nbsp;&nbsp;  -->
													<tr>
														<td>Assignee Name :</td>
														<td><input type="text" name="assigneeName"
															id="assigneeName" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"
															value="${repatlist.getAssigneeName() }" readonly></td>
													</tr>


													<tr>
														<td>Cust Name :</td>
														<td><input type="text" name="deNroCustomerName"
															tabindex=-1 value="${repatlist.getCustomerFullName() }"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Client Id :</td>
														<td><input type="text" name="clientId1"
															id="clientId1" readonly tabindex=-1
															value="${repatlist.getCustid()}" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>M-MICR Code :</td>
														<td><input type="text" name="mmicrCode"
															id="mmicrCode" value=" " onblur="getMicrDetails(this)"
															onkeypress="getMicrDetails(this)" readonly value=""
															onCopy="return false" onDrag="return false"
															autocomplete="off" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>Merge-IFSC code :</td>
														<td><input type="text" name="dENroMergeIfsc"
															id="mergeifsc" value="${repatlist.getMergeIfsc()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"
															autocomplete="off" readonly></td>
													</tr>
													<tr>
														<td>Bank Name :</td>
														<td><input type="text" name="dENroBankName" id="RepatbankName"
															tabindex=-1 value="" onCopy="return false"
															onDrag="return false" onDrop="return false"
															onPaste="return false"></td>
													</tr>
													<tr>
														<td>M-NM Code :</td>
														<td><input type="text" name="dENroNMCode" id="mRepatnmCode"
															value=" " tabindex=-1 value="${repatlist.getNewNM()}"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
													<tr>
														<td>Branch Name :</td>
														<td><input type="text" name="dENroBranchName"
															id="Repatbranchname" tabindex=-1
															value="${repatlist.getLocation1()}" value=""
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
<!-- 										<button id="hideshow" type="button" -->
<!-- 											class="btn btn-info btn-sm" onclick="myFunctiondis()">show -->
<!-- 											& hide</button> -->
									</div>
									<div class="panel-body" id="showdis">
										<div class="row">
											<div class="col-sm-8 col-md-8 p-5 ">
												<table class="discdetails">
													<tr>
														<td width="18%">Discrepancy Raised Ind <span
															style="color: red;">*</span> :
														</td>
														<td><select id="selectdiscrpancy"
															name="dENroDiscrepancyRaised">

																<option value="yes" id="Discrepancy">Yes</option>
																<option value="No" selected>No</option>
														</select></td>
													</tr>
													<tr>
													<tr>


														<td>Discrepancy Tag :</td>
														<td>
															<div class="disctag" id="reasonsdisRepat"
																style="display: none;">

																<form:checkboxes var="displaydisc" id="discripancytag"
																	name="dENroDiscrepancyTag" items="${ displaydisc }"
																	path="displaydisc" />
																<!-- </br>  -->
																<input type="checkbox" name="DiscrepancyTag"
																	value="${ displaydisc }" id="othersreason"> <span
																	id="others">OTHER</span> <input type="text"
																	name="dENroDiscrepancyTag" id="adddiscr" autocomplete="off">

															</div>
														</td>





													</tr>



												</table>
											</div>
											<div class="col-sm-4 col-md-4 p-5 ">
												<table class="table righttable">
													<tr>
														<td>Cheque Copy :<span class="starmark"></span></td>
														<td><input type="radio" id="Cheque" name="dENroChequeCopy"
															value="Yes">Yes <br> <input type="radio"
															id="Cheque" name="dENroChequeCopy" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Passbook :<span class="starmark"></span></td>
														<td><input type="radio" id="Passbook" name="dENroPassbook"
															value="Yes">Yes <br> <input type="radio"
															id="Passbook" name="dENroPassbook" value="Yes Discripant">Yes
															Discripant</td>
													</tr>
													<tr>
														<td>Bank Statement :<span class="starmark"></span></td>
														<td><input type="radio" id="Bank"
															name="dENroBankStatement" value="Yes">Yes <br> <input
															type="radio" id="Bank" name="dENroBankStatement"
															value="Yes Discripant">Yes Discripant</td>
													</tr>
													
														<tr>
														<td>Remarks :</td>
														<!-- <td class="oremark"><textarea cols="40" rows="3" name="remarks"></textarea></td> -->
														<td class="oremark"><input type="text" readonly
															tabindex=-1 name="deNroRemarks" id="remarksRepat" value="Process"
															onCopy="return false" onDrag="return false"
															onDrop="return false" onPaste="return false"></td>
													</tr>
				
												</table>
											</div>
										</div>
									</div>
								</div>
								
									<hr>
										<div class="chequebtndiv" align="center">
									<centre>
										<input type="submit" name="submit" value="Save" class="save"
								id="">
									</centre>
									</div>
									</c:forEach>
									</form>
								</div>
</div>
</div>


</body>
</html>