<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Tof Cases</title>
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




<jsp:include page="onlyheader.jsp"></jsp:include>
<link rel="stylesheet" href="../css/dataentry1.css">
<link rel="stylesheet" href="../css/todolist.css">
<link rel="stylesheet" href="../css/Element1.css">

<spring:url value="../js/Tof.js" var="tofjs" />
<script src="${ tofjs }"></script>
</head>
<body>



	<div class="mainborder">
		<form action="/Payoutprocess/tofprocess/save" method="post">

			<c:forEach var="list" items="${ list }">


				<!-- 				<div class="panel panel-primary"> -->
				<!-- 					<div class="panel-mainheading" id="refont" align="center"> -->
				<!-- 						<b>:: Reassign Task ::</b> -->
				<!-- 					</div> -->
				<div class="mainborder">
					<div class="panel-body" id="border">
						<div class="panel-heading" align="center">
							<b>TOF PROCESS</b>
						</div>
						<div class="row scriteria" id="content">
							<input type="hidden" id="status" name="status"
								value="${list.getCurrentstatus() }">

							<div class="col-sm-3 col-md-3">
								<table class="tablerowspace1">

									<tr>
										<td><b>Source Contract No: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policyno" id="policyno" value="${list.getPolicyno() }"
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Callsource: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="assignee" id="assignee" value="${list.getAssignee() }"
											onDrag="return false" onDrop="return false" class="readonly"></td>

									</tr>






									<tr>
										<td><b>Name: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holddeptname" id="holddeptname"
											value="${list.getHolddeptname() }" onDrag="return false"
											onDrop="return false" class="readonly"></td>

									</tr>


									<tr>
										<td><b>Policy Status: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="policyStatus" id="policyStatus" onDrag="return false"
											onDrop="return false" value="${list.getPolicyStatus() }"
											class="readonly"></td>

									</tr>




								</table>
							</div>


							<div class="col-sm-3 col-md-3">
								<table class="tablerowspace1">

									<tr>
										<td><b>Call Id: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="callid" id="callid" onDrag="return false"
											onDrop="return false" value="${list.getCallid() }"
											class="readonly"></td>
									</tr>

									<tr>
										<td><b>Client Id: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="clientid" id="clientid" onDrag="return false"
											onDrop="return false" value="${list.getClientid() }"
											class="readonly"></td>

									</tr>



									<tr>
										<td><b>Hold Reason: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdreason" id="holdreason" onDrag="return false"
											onDrop="return false" value="${list.getHoldreason() }"
											class="readonly"></td>

									</tr>

									<tr>
										<td><b>Source of Business: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="sourceofbusiness" id="sourceofbusiness"
											onDrag="return false" onDrop="return false"
											value="${list.getSourceofbusiness() }" class="readonly"></td>

									</tr>

								</table>
							</div>
							<div class="col-sm-3 col-md-3">
								<table class="tablerowspace1">

									<!-- 									<tr> -->
									<!-- 										<td><b>Call Type: </b></td> -->
									<!-- 										<td style="padding-left: 10px;"><input type="text" -->
									<!-- 											name="calltype" id="calltype" onDrag="return false" -->
									<%-- 											onDrop="return false" value="${list.getCalltype() }" --%>
									<!-- 											class="readonly"></td> -->
									<!-- 									</tr> -->


									<!-- 									<tr> -->
									<!-- 										<td><b>Location: </b></td> -->
									<!-- 										<td style="padding-left: 10px;"><input type="text" -->
									<!-- 											name="location" id="location" onDrag="return false" -->
									<%-- 											onDrop="return false" value="${list.getLocation() }" --%>
									<!-- 											class="readonly"></td> -->
									<!-- 									</tr> -->


									<tr>
										<td><b>Hold Flag: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdflag" id="holdflag" value="${list.getHoldflag() }"
											onDrag="return false" onDrop="return false" class="readonly"></td>

									</tr>
									<tr>
										<td><b>Hold CallId: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdcallid" id="holdcallid" onDrag="return false"
											onDrop="return false" value="${list.getHoldcallid() }"
											class="readonly"></td>
									</tr>
									<tr>
										<td><b>Hold Discription: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holddesc" id="holddesc" onDrag="return false"
											onDrop="return false" value="${list.getHolddesc() }"
											class="readonly"></td>
									</tr>

									<c:if test="${status != 'ASSIGNEE'}">
										<tr>
											<td><b>Assignee Tag: </b></td>
											<td style="padding-left: 10px;"><input type="text"
												name="assigneetag" id="assigneetag" onDrag="return false"
												onDrop="return false" value="${list.getAssigneetag() }"
												class="readonly"></td>

										</tr>
									</c:if>

									<c:if test="${status == 'ASSIGNEE'}">

										<tr>
											<td><b>Assignee Tag: </b></td>
											<td style="padding-left: 10px;"><input type="text"
												name="assigneetag" id="assigneetag" onDrag="return false"
												onDrop="return false" value="${list.getAssigneetag() }"
												class="readonly"><img id="textdialog"
												src="../image/drop.png" onclick="div_show1()"></td>

										</tr>
										</c:if>
								</table>
							</div>


							<div class="col-sm-3 col-md-3">
								<table class="tablerowspace1">

									<tr>
										<td><b>Sub Type: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="subtype" id="subtype" onDrag="return false"
											onDrop="return false" value="${list.getSubtype() }"
											class="readonly"></td>
									</tr>



									<tr>
										<td><b>Call Decision: </b></td>
										<td style="padding-left: 10px;"><textarea rows="1"
												cols="18" name="calldecision" id="calldecision"
												onclick="make_big();" class="readonly">${list.getCalldecision() }</textarea>
											<img id="textdialog" src="../image/drop.png"
											onclick="dialogbox_show()"></td>
									</tr>



									<tr>
										<td><b>Hold Ownership: </b></td>
										<td style="padding-left: 10px;"><input type="text"
											name="holdownership" id="holdownership" onDrag="return false"
											onDrop="return false" value="${list.getHoldownership() }"
											class="readonly"></td>
									</tr>


								</table>
							</div>
						</div>

					</div>
				</div>



				<div class="panel-group">
					<div class="panel panel-primary">

						<div class="mainborder">


							<div class="panel-body">
								<div class="row mainrow">

									<div class="col-sm-6 col-md-6">

										<div id="border">
											<div class="panel-heading" id="refont" align="center">
												<b>SOURCE DETAILS</b>
											</div>

											<table id="t1" class="table niya">
												<thead>
													<tr class="clr" align="center">
														<th><b>Contract Number</b></th>
														<th><b>Application Number</b></th>
														<th><b>Suspense Amount</b></th>
														<th><b>Policy Holder Name</b></th>

													</tr>
												</thead>
												<tbody id="print">
													<c:forEach var="sourcelist" items="${list.sourcelist}">
														<tr align="center" id="UL">
															<td>${sourcelist.getSourcepolicyno() }</td>
															<td>${sourcelist.getSourceapplicationno	() }</td>

															<td contenteditable='true'><input type="text"
																id="lppsamt" name="lppsamt"
																value="${sourcelist.getSourceamoutfortof() }"
																style="text-align: center; border: none;"
																autocomplete="off"></td>
															<td>${sourcelist.getSourcepolicyholdername() }</td>

														</tr>



													</c:forEach>
												</tbody>
											</table>
											<table class="tablerowspace1">
												<tr>
													<td style="padding-left: 10px;"><b>GL Code: </b></td>
													<td style="padding-left: 10px;"><input type="password"
														name="glcode" id="glcode" value="${list.getGlcode() }"
														autocomplete="off"></td>

													<td style="padding-left: 40px;"><select
														id="userselectedglcode" name="userselectedglcode"
														class="naccountwidth" onchange="ongl()">
															<option value="select">--Select--</option>
															<c:forEach var="glcode" items="${glcode }">
																<option value="${glcode}">${glcode}</option>
															</c:forEach>
													</select></td>



													<td style="padding-left: 90px;"><b>Follow-ups: </b></td>
													<td style="padding-left: 20px;"><select
														id="discrepancydrop" name="discrepancydrop"
														class="naccountwidth" onchange="onchangedisc()">
															<option value="select">--Select--</option>
															<option value="No Money">No Money</option>
															<option value="Unclaim Amount">Unclaim Amount</option>
															<option value="Stop Payment">Stop Payment</option>
															<option value="SCWF">SCWF</option>
															<option value="Stale PRN Entry">Stale PRN Entry</option>
															<option value="Payment Reversal">Payment
																Reversal</option>
																<option value="LPPS Not generated ">LPPS Not generated </option>




													</select></td>

												</tr>
											</table>
										</div>
									</div>



									<div class="col-sm-6 col-md-6">

										<div id="border">
											<div class="panel-heading" id="refont" align="center">
												<b>NAME MATCHING</b>
											</div>


											<div id="content">
												<input type="hidden" id="namestatus" name="namestatus"
													value="${list.getNamecheck() }">


												<table class="tablerowspace1">

													<tr>
														<td><b>Source Client Id: </b></td>
														<td style="padding-left: 10px;"><input type="text"
															name="sourceClientId" id="sourceClientId"
															value="${list.getClientid() }" autocomplete="off"></td>


														<td style="padding-left: 60px;"><b>Target Client
																Id: </b></td>
														<td style="padding-left: 10px;"><input type="text"
															name="targetClientId" id="targetClientId"
															value="${list.getTargetclientid() }" autocomplete="off"></td>
													</tr>

													<tr>
														<td><b>Source Name: </b></td>
														<td style="padding-left: 10px;"><input type="text"
															name="sourcepolicyholdername" id="sourcepolicyholdername"
															value="${list.getSourcepolicyholdername() }"
															autocomplete="off"></td>


														<td style="padding-left: 60px;"><b>Target Name: </b></td>
														<td style="padding-left: 10px;"><input type="text"
															name="targetpolicyholdername" id="targetpolicyholdername"
															value="${list.getTargetpolicyholdername() }"
															autocomplete="off"></td>
													</tr>

												</table>
												<br>
												<div align="center">
													<input type="radio" id="namematch" name="namecheck"
														value="Name Match"><b>Name Match</b> <input
														type="radio" id="namemismatch" name="namecheck"
														value="Name Mismatch"><b>Name Mismatch</b>


													<div id="namemismatchdivshow"
														style="display: none; padding-top: 5px; padding-bottom: 10px;"
														align="center">

														<input type="text" name="nameMismatchReason"
															id="nameMismatchReason" onDrag="return false"
															onDrop="return false" value="">



													</div>


													<div id="namematchdivshow"
														style="display: none; padding-top: 5px; padding-bottom: 10px;"
														align="center">

														<input type="text" name="nameMatchReason"
															id="nameMatchReason" onDrag="return false"
															onDrop="return false" value="">



													</div>



												</div>








											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>

					<div class="panel-group">
						<div class="panel panel-primary">


							<div class="mainborder">

								<div class="panel-body">
									<div class="row mainrow">

										<div class="col-sm-6 col-md-6">

											<div id="border">
												<div class="panel-heading" id="refont" align="center">
													<b>TARGET DETAILS</b>
												</div>

												<table class="table niya">
													<thead>
														<tr class="clr" align="center">
															<th><b>Contract Number</b></th>
															<th><b>Application Number</b></th>
															<th><b>Amount for TOF</b></th>
															<th><b>Policy Holder Name</b></th>

														</tr>
													</thead>
													<tbody id="print">
														<c:forEach var="Targetlist" items="${list.targetlist}">
															<tr align="center" id="myUL">
																<td>${Targetlist.getTargetContractNo1() }</a></td>
																<td>${Targetlist.getTargetApplicatioNo1() }</td>
																<td>${Targetlist.getAmountForTof1() }</td>
																<td>${Targetlist.getPolicyHolderName() }</td>

															</tr>
														</c:forEach>
													</tbody>
												</table>

												<table class="tablerowspace1">
													<tr>
														<td style="padding-left: 10px;"><b>GL Code: </b></td>
														<td style="padding-left: 10px;"><input type="text"
															name="targetglcode" id="targetglcode"
															value="${list.getTargetglcode() }" autocomplete="off"></td>
													</tr>
												</table>

											</div>
										</div>


										<div class="col-sm-6 col-md-6">

											<div id="border">
												<div class="panel-heading" id="refont" align="center">
													<b> APPROVAL CHECKING <img id="open"
														src="../image/arrow1.png" onclick="div_show()">
													</b>
												</div>

												<div id="content" align="center">


													<table class="tablerowspace1">
														<tr>
															<td><b>Created By: </b></td>
															<td style="padding-left: 10px;"><input type="text"
																name="createdBy" id="createdBy"
																value="${list.getCreatedBy() }" autocomplete="off"></td>


															<td style="padding-left: 60px;"><b>Created Date:
															</b></td>
															<td style="padding-left: 10px;"><input type="date"
																name="CreatedDate" id="CreatedDate"
																value="${list.getCreatedDate() }" autocomplete="off"></td>
														</tr>





													</table>
													<br>

													<div align="center">
														<input type="radio" id="approvalok" name="approvalcheck"
															value="Approval OK"><b>Approval OK</b> <input
															type="radio" id="approvalrequired" name="approvalcheck"
															value="Approval Required"><b>Approval
															Required</b>






													</div>

													<!-- 													<div id="btnapp" align="center"> -->
													<!-- 														<input type="button" id="approvalok" value="Approval OK" -->
													<!-- 															formaction="" formmethod="get"> <input -->
													<!-- 															type="button" id="approvalrequired" -->
													<!-- 															value="Approval Required" formaction="" formmethod="post"> -->
													<!-- 													</div> -->















												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>

					<div id="show">
						<dialog id="myFirstDialog"> <img id="cl"
							src="../images/3.png" onclick="dialogbox_hide()">
						<p>${list.getCalldecision() }</p>

						<%-- 					<center> --%> <!-- 						<button id="hide" onclick="dialogbox_hide()">Close</button> -->
						<%-- 					</center> --%> </dialog>

					</div>



					<div id="show1">
						<dialog id="myFirstDialog1"> <img id="cl"
							src="../images/3.png" onclick="dialogbox1_hide()"> <!-- 																		<input type="hidden" -->
						<label><b>Transaction No.</b></label> <input type="text"
							id="transactionno" name="transactionno" autocomplete="off">

						</dialog>

					</div>


					<div id="show2">
						<dialog id="myFirstDialog2"> <img id="cl"
							src="../images/3.png" onclick="dialogbox2_hide()"> <!-- 																		<input type="hidden" -->
						<label><b>PRN No.</b></label> <input type="text" id="prnno"
							name="prnno" autocomplete="off"> </dialog>

					</div>

					<div align="center">
						<button type="submit" class="save" id="save" name="submit"
							value="Save and Next">Save and Next</button>

						<button type="submit" class="back backdata" id="backtof"
							name="back" formaction="../tofprocess/back">Back</button>


						<button type="submit" class="back backdata" id="backapproval"
							name="back" formaction="../tofprocess/backapproval">Back</button>

					</div>
		</form>

	</div>
	<!--------------------------------------------	approval Checking Popup ------------------------------------------------------------------------->

	<div id="xyz">
		<!-- Popup Div Starts Here -->
		<div id="popupContact1">
			<!-- Contact Us Form -->
			<form id="cvform" name="form">
				<img id="close" src="../images/3.png" onclick="div_hide()">

				<h2>APPROVAL CHECKING</h2>
				<hr>
				<div class="dropdownspace">

					<label id="a1" style="padding-left: 10px;"><b>Approver
							1 </b></label> <select id="approval1" name="approval1" class="naccountwidth"
						onchange="check()">
						<option value="select">----Select Name----</option>
						<c:if test="${list.getApproval1() != null}">
							<option value="${list.getApproval1() }" selected="selected">${list.getApproval1() }</option>
						</c:if>
						<c:forEach var="approverDBList1" items="${approverDBList1 }">
							<option value="${approverDBList1}">${approverDBList1}</option>
						</c:forEach>
					</select> <label id="state" style="padding-left: 30px;"><b>State
							Head Approver </b></label> <select id="stateheadapproval"
						name="stateheadapproval" class="naccountwidth">
						<option value="select">----Select Name----</option>
						<c:if test="${list.getStateheadapproval() != null}">
							<option value="${list.getStateheadapproval() }"
								selected="selected">${list.getStateheadapproval() }</option>
						</c:if>
						<c:forEach var="stateheadname" items="${stateheadname }">
							<option value="${stateheadname}">${stateheadname}</option>
						</c:forEach>

					</select>



					<hr>
					<div id="a">
						<label id="a2" style="padding-left: 10px;"><b>Approver
								2 </b></label> <select id="approvaltwo" name="approvaltwo"
							class="naccountwidth" onchange="check()">
							<option value="select">----Select Name----</option>
							<c:if test="${list.getApprovaltwo() != null}">
								<option value="${list.getApprovaltwo() }" selected="selected">${list.getApprovaltwo() }</option>
							</c:if>
							<c:forEach var="approverDBList2" items="${approverDBList2 }">
								<option value="${approverDBList2}">${approverDBList2}</option>
							</c:forEach>
						</select> <label id="dnp" style="padding-left: 10px;"><b>DNP
								Approver </b></label> <select id="dnpapproval1" name="dnpapproval1"
							class="naccountwidth" onchange="check()">
							<option value="select">----Select Name----</option>
							<c:if test="${list.getDnpapproval1() != null}">
								<option value="${list.getDnpapproval1() }" selected="selected">${list.getDnpapproval1() }</option>
							</c:if>
							<c:forEach var="dnpapproverDBList" items="${dnpapproverDBList }">
								<option value="${dnpapproverDBList}">${dnpapproverDBList}</option>
							</c:forEach>
						</select>
					</div>

					<hr>

					<label><b>Discrepancy Reamrk: </b></label> <select
						id="approvalreqreason" name="approvalreqreason"
						class="naccountwidth">
						<option value="select">----Select Remark----</option>
						<c:forEach var="DiscRemark" items="${DiscRemark }">
							<option value="${DiscRemark}">${DiscRemark}</option>
						</c:forEach>
					</select>

					<hr>
					<span class="classadd">Do you want to add Discrepancy Remark
						?</span> <input type="button" value="Yes" name="btnadd" /> <input
						type="button" value="No" name="btnadd" />


					<div id="divadd" style="display: none">

						<input type="text" id="discremark" name="discremark"
							placeholder="Enter Discrepancy Remark" autocomplete="off"
							oninput="this.value=this.value.toUpperCase()" /> <br> <br>
						<button a href="" id="Add" class="buttonclass">
							Add</a>
						</button>
					</div>


					<hr>
					<span class="classadd">Do you want to Delete Discrepancy
						Remark ?</span> <input type="button" value="Yes" name="btndlt" /> <input
						type="button" value="No" name="btndlt" />


					<div id="divadd2" style="display: none">

						<select id="dltdiscrepancymark" name="dltdiscrepancymark"
							class="naccountwidth">
							<option value="select">----Select Remark----</option>
							<c:forEach var="DiscRemark" items="${DiscRemark }">
								<option value="${DiscRemark}">${DiscRemark}</option>
							</c:forEach>
						</select> <br> <br>
						<button a href="" id="Delete" class="buttonclass">
							Delete</a>
						</button>
					</div>


					<!-- 						<br><span class="classadd">Do you want to -->
					<!-- 							Delete Originator Name ?</span> <input type="button" value="Yes" -->
					<!-- 							name="btndlt" /> <input type="button" value="No" name="btndlt" /> -->

					<!-- 						<div id="divadd2" style="display: none"> -->

					<!-- 							<select -->
					<!-- 							id="originator2" name="originator2" placeholder="Select Originator" -->
					<!-- 							class="originator1"> -->
					<!-- 							<option value="Select Originator" selected="selected">Select -->
					<!-- 								Originator</option> -->
					<%-- 							<c:forEach var="list" items="${ getoriginatorname }"> --%>
					<%-- 								<option value="${list.getOriginator() }">${list.getOriginator() }</option> --%>
					<%-- 							</c:forEach> --%>
					<!-- 						</select> -->
					<!-- 							 <br>  <a href="" id="Delete" class="buttonclass">Delete</a> -->
					<!-- 						</div> -->


					<!-- 												<label><b>Journal Description: </b></label> <input type="text" -->
					<!-- 													name="deptname" id="deptname" value=""> -->
					<!-- 												<img id="textdialog" src="../image/drop.png" -->
					<!-- 													onclick="dialogbox_show()"> -->

				</div>



				<input type="hidden" id="app1" name="app1"
					value="${list.getApproverti1() }"> <input type="hidden"
					id="app2" name="app2" value="${list.getApproverti2() }"> <input
					type="hidden" id="dnpapp" name="dnpapp"
					value="${list.getDnpApprover() }">

				<hr>


				<!-- 					<a href="" id="submit">Save</a> -->
				<center>
					<button class="buttonclass" id="vsavebtn" name="submitt"
						value="Save">Save</button>


				</center>
			</form>

		</div>
	</div>


	<!--------------------------------------------	Assignee cases Popup ------------------------------------------------------------------------->

	<div id="pqr">
		<!-- Popup Div Starts Here -->
		<div id="popupContact2">
			<!-- Contact Us Form -->
			<form id="cvform" name="form">
				<img id="close" src="../images/3.png" onclick="div_hide1()">

				<h2>ASSIGNEE CASES</h2>
				<hr>
				<div class="dropdownspace">
					<center>
						<label><b>NOC:</b></label> <input type="radio" id="nocy"
							name="noc" value="yes"><b>Yes</b> <input type="radio"
							id="nocn" name="noc" value="no"><b>No</b>

						<hr>

						<div id="nocyes">


							<label><b>LAN:</b></label> <input type="text" id="lanno"
								name="lanno" autocomplete="off" /> <br> <br> <label><b>DATE:</b></label>
							<input type="date" id="date" name="date" autocomplete="off" />
						</div>

					</center>


				</div>


				<hr>
				</c:forEach>
				<center>
					<button class="buttonclass" id="vsavebtn" name="submitt"
						value="Save">Save</button>


				</center>
			</form>

		</div>
	</div>

</body>
</html>