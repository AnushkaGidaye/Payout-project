<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.3.0/css/all.min.css">
<%-- <jsp:include page="onlyheader.jsp"></jsp:include> --%>


<meta charset="ISO-8859-1">
<title>Surrender</title>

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


<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>
<jsp:include page="onlyheader.jsp"></jsp:include>

<!-- <link href="../css/style.css" rel='stylesheet' type='text/css' />
 -->

<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />

<spring:url value="../js/surrender.js" var="dejs" />
<script src="${ dejs }"></script>

</head>

<body>
	<div class="mainborder">
		<div class="nidiv1">
			<br>
			<div class="panel-group">

				<script type="text/javascript">
					function stopRKey(evt) {
						var evt = (evt) ? evt : ((event) ? event : null);
						var node = (evt.target) ? evt.target
								: ((evt.srcElement) ? evt.srcElement : null);
						if ((evt.keyCode == 13) && (node.type == "text")) {
							return false;
						}
					}
					document.onkeypress = stopRKey;
				</script>


				<div class="navigationn" id="left">
					<ul>
						<li><a href="../surrender/SurrenderCases"> <span
								class="icon"><i class="fa-solid fa-desktop"></i></span> <span
								class="title" id="lef">Surrender Data Entry</span>
						</a></li>

						<li><a href="../surrender/SurrenderMWPACases"> <span
								class="icon"><i class="fa-solid fa-desktop"></i></span> <span
								class="title" id="lef">MWPA Data Entry</span>
						</a></li>

						<li><a href="../surrender/OneRupeeCases"> <span
								class="icon"><i class="fa-solid fa-rupee-sign"></i></span> <span
								class="title" id="lef">&#8377 1 Authentication</span>
						</a></li>


						<li><a href="../surrender/SurrenderDiscCases"> <span
								class="icon"><i class="fa-solid fa-window-close "></i></span> <span
								class="title" id="lef">Discrepancy Cases</span>
						</a></li>

						<li><a href="../surrender/SurrenderAssignmentResolved"> <span
								class="icon"><i class="fa-solid fa-handshake-o"></i></span> <span
								class="title" id="lef">Assignment Resolved</span>
						</a></li>

						<!-- 						<li><a href="../surrender/SurrenderReservedPool"> <span -->
						<!-- 								class="icon"><i class="fa-solid fa-handshake-o"></i></span> <span -->
						<!-- 								class="title" id="lef">Reserved Pool</span> -->
						<!-- 						</a></li> -->

						<li><a href="../surrender/SurrenderTOTReverseCases"> <span
								class="icon"><i class="fa-solid fa-handshake-o"></i></span> <span
								class="title" id="lef">TOT Reversal Pool</span>
						</a></li>

						<li><a href="../surrender/SurrenderHoldPool"> <span
								class="icon"><i class="fa-solid fa-handshake-o"></i></span> <span
								class="title" id="lef">Hold Pool</span>
						</a></li>

						<li><a href="../surrender/ManualRemark"> <span
								class="icon"><i class="fa-solid fa-handshake-o"></i></span> <span
								class="title" id="lef">Manual Remark Update</span>
						</a></li>

					</ul>
				</div>


				<section>
					<div class="container h-80">
						<div
							class="row d-flex justify-content-center align-items-center h-80">
							<div class="col col-xl-10">
								<div class="card" style="border-radius: 1rem;">
									<div class="row g-0">
										<div class="col-md-6 col-lg-6 d-flex align-items-center">


											<div class="card-body p-4 p-lg-5 text-black">

												<form
													action="/Payoutprocess/UploadsurrenderFile/uploadFile1"
													name="excel" enctype="multipart/form-data" method="get">

													<div class="d-flex align-items-center mb-3 pb-1">
														<i class="fas fa-upload fa-2x me-3"
															style="color: #ff6219;"></i> <span
															class="h1 fw-bold mb-0">Upload</span>
													</div>

													<h5 class="fw-normal mb-3 pb-3"
														style="letter-spacing: 1px;">Upload Required Excel
														Files</h5>

													<div class="form-outline mb-4" style="margin-bottom: 20px;">

														<select name="dropdownfiles" id="dropdownfiles"
															class="selectpicker show-menu-arrow form-control form-control-md ">

															<option>--------select--------</option>
															<c:forEach var="uploadList1" items="${uploadList1}">
																<option value="${uploadList1}">${uploadList1}</option>
															</c:forEach>
														</select> <input type="submit" id="reUpload" class="upload"
															formaction="../surrender/reUpload" value="Get Files"
															style="">
													</div>
													<div class="row">
														<div class="form-outline ">

															<input type="file" name="file"
																class="file form-control form-control-md " /> <input
																type="submit" class="mybutton2"
																style="margin-left: 10px; margin-top: 35px;"
																formmethod="post" formmethod="post"
																value="Upload Report">
														</div>

														<!-- 														<div class="form-outline"> -->
														<!-- 															<input type="submit" class="mybutton2" -->
														<!-- 																style="background-color: blue; margin-left: -10px; margin-top: 35px" -->
														<!-- 																formaction="../surrender/exeQuery" formmethod="get" -->
														<!-- 																value="Execute Report" id="executebtn"> -->
														<!-- 														</div> -->
													</div>



													<%-- 													<h4 class="successmsg">${validationMessage }</h4> --%>
													<%-- 													<h4 class="notsuccessmsg">${notvalidationMessage }</h4> --%>



												</form>

											</div>





										</div>
										<div class="col-md-6 col-lg-6 d-flex align-items-center">
											<div class="card-body p-4 p-lg-5 text-black">

												<form action="../exportsurrender/exportfile" name="excel"
													enctype="multipart/form-data" method="get">

													<div class="d-flex align-items-center mb-3 pb-1">
														<i class="fas fa-download fa-2x me-3"
															style="color: #ff6219;"></i> <span
															class="h1 fw-bold mb-0">Download</span>
													</div>

													<h5 class="fw-normal mb-3 pb-3"
														style="letter-spacing: 1px;">Download Your Excel</h5>

													<div class="form-outline" style="margin-bottom: 20px;"
														Style="margin-left: -80px;">

														<select name="surrenderdropdown" id="dropdownfiles"
															class="selectpicker show-menu-arrow form-control form-control-md ">

															<option>--------select--------</option>
															<c:forEach var="downloadlist" items="${downloadlist}">
																<option value="${downloadlist}">${downloadlist}</option>
															</c:forEach>
														</select> <input type="submit" id="reUpload" class="upload"
															formaction="../surrender/getFile" value="Get Files"
															style="">
														<!--                     <input type="email" id="form2Example17" class="form-control form-control-md" />
 -->
													</div>


													<div class="row">
														<div class="col-md-6 mb-4">
															<div class="form-outline">
																<input type="date" name="startdate" id="form3Example1"
																	class="form-control" /> <label class="form-label"
																	for="form3Example1">Start Date</label>
															</div>
														</div>
														<div class="col-md-6 mb-4">
															<div class="form-outline">
																<input type="date" name="enddate" class="form-control" />
																<label class="form-label" for="form3Example2">End
																	Date </label>
															</div>
														</div>
													</div>

													<div class="row">
														<div class="col-md-6 mb-4">
															<div class="form-outline">
																<input type="submit" class="mybutton2"
																	style="background-color: blue; margin-left: -300px;"
																	formaction="../surrender/exeQuery" formmethod="get"
																	value="Execute Report" id="executebtn">
															</div>
														</div>
														<div class="col-md-6 mb-4">
															<div class="form-outline">
																<input type="submit" class="mybutton2"
																	style="margin-left: -150px;" formmethod="post"
																	value="Download Report">
															</div>
														</div>

													</div>

												</form>
											</div>

										</div>
									</div>

								</div>

							</div>

						</div>
						<h4 class="successmsg"
							style="margin-left: 500px; margin-top: 10px;">${validationMessage }
						</h4>
						<h4 class="notsuccessmsg"
							style="margin-left: 500px; margin-top: 10px;">${notvalidationMessage }</h4>

						<div
							class="row d-flex justify-content-center align-items-center h-80">
							<div class="col col-xl-10">
								<div class="card" style="border-radius: 1rem;">
									<div class="row g-0">
										<div class="col-md-12 col-lg-12 d-flex align-items-center">


											<div class="card-body p-4 p-lg-5 text-black">

												<form
													action="/Payoutprocess/ReUploadsurrenderFile/uploadFile"
													name="excel" enctype="multipart/form-data" method="get"
													style="text-align: center;">

													<div class=" align-items-center pb-1"
														style="text-align: center;">
														<i class="fas fa-upload fa-2x me-3"
															style="color: #ff6219;"></i> <span
															class="h1 fw-bold mb-0">ReUpload</span>
													</div>

													<h5 class="fw-normal pb-3"
														style="letter-spacing: 1px; text-align: center; margin-top: 10px;">ReUpload
														Excel Files</h5>

													<div class="form-outline mb-4"
														style="margin-bottom: 20px; text-align: center;">

														<select name="dropdownfiles" id="dropdownfilesRe"
															class="selectpicker show-menu-arrow form-control-sm">

															<option>--------select--------</option>

															<c:forEach var="uploadList2" items="${uploadList2}">
																<option value="${uploadList2}">${uploadList2}</option>
															</c:forEach>
														</select> <input type="submit" id="reUpload" class="upload"
															formaction="../surrender/reUpload2" value="Get Files"
															style="">
													</div>
													<div class="row" id="hide">
														<div class="form-outline"
															style="text-align: center; margin-top: -20px;">

															<input type="file" name="file" id="choose"
																class="file form-control-md  " /> <input type="submit"
																class="mybutton2"
																style="margin-left: 10px; margin-top: 35px;"
																formmethod="post" formmethod="post"
																value="Upload Report" id="uploadRE">
														</div>

													</div>



													<button id="spoolbtn" name="spoolbtn" class="upload"
														style="text-align: center;" formmethod="post"
														formaction="../ReUploadsurrenderFile/uplSpoolDisbursal"
														value="spoolbtn">Upload File</button>


													<button id="clientbtn" name="btnclientVal" class="upload"
														formaction="../ReUploadsurrenderFile/uplClientLevel"
														formmethod="post" value="btnclientVal"
														style="text-align: center;">Upload File</button>

													<button id="holdbtn" name="holdbtn" class="upload"
														formaction="../ReUploadsurrenderFile/uplHdlFile"
														formmethod="post" value="holdbtn"
														style="text-align: center;">Upload File</button>

													<button id="cncIbanktn" name="cncIbanktn" class="upload"
														formaction="../ReUploadsurrenderFile/uplIBankcncFile"
														formmethod="post" value="cncIbanktn"
														style="text-align: center;">Upload File</button>

													<button id="assigntome" name="assigntome" class="upload"
														formaction="../ReUploadsurrenderFile/uplIAssignTomeFile"
														formmethod="post" value="assigntome"
														style="text-align: center;">Upload File</button>

												</form>


											</div>





										</div>

									</div>

								</div>

							</div>

						</div>

					</div>

				</section>
				<%-- 				<h4 class="successmsg" style="margin-left: 500px; margin-top: 10px;">${validationMessage } --%>
				<!-- 				</h4> -->
				<!-- 				<h4 class="notsuccessmsg" -->
				<%-- 					style="margin-left: 500px; margin-top: 10px;">${notvalidationMessage }</h4> --%>


			</div>
		</div>
	</div>

</body>
</html>