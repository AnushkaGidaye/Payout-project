
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Base File Page</title>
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

<jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/style.css" rel='stylesheet' type='text/css' />

<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>

<link href="../css/style.css" rel='stylesheet' type='text/css' />

<style>
.exebtn {
	text-decoration: none;
	border: none;
	padding: 12px 40px;
	font-size: 16px;
	background-color: blue;
	color: #fff;
	border-radius: 5px;
	box-shadow: 7px 6px 28px 1px rgba(0, 0, 0, 0.24);
	cursor: pointer;
	outline: none;
	transition: 0.2s all;
}

.exebtn:active {
	transform: scale(0.98);
	box-shadow: 3px 2px 22px 1px rgba(0, 0, 0, 0.24);
}

.navigation {
	position: relative;
	left: 0px;
	top: 0px;
	z-index: -1;
	z-index: 1;
}
</style>
</head>
<body>

	<!-- 		<marquee width="100%" direction="left" height="100px" -->
	<!-- 			scrollamount="16"> -->
	<%-- 			<c:forEach var="marqueCount" items="${ marqueCount }"> --%>
	<%-- 				<b> T-180 -- OK TO PROCESS ONE RS = "${ marqueCount.getOkToProcessOneRs() }" --%>
	<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
	<%-- 					"${ marqueCount.getNeedToBeCheck() }" ONE RS NOT FOUND = "${ marqueCount.getOneRsNotFound() }" --%>
	<%-- 					DISCREPANCY CASES = "${ marqueCount.getDiscrepancyCases() }" </b> --%>
	<!-- 				<br> -->
	<%-- 				<b>T-04 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }" --%>
	<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
	<%-- 					"${ marqueCount.getNeedToBeCheck() }" </b> --%>
	<!-- 				<br> -->
	<%-- 				<b>T-01 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }" --%>
	<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
	<%-- 					"${ marqueCount.getNeedToBeCheck() }" </b> --%>
	<%-- 			</c:forEach> --%>
	<!-- 		</marquee> -->


	<%-- 
<div class="timeline">
    <div class="marquee">
        <c:forEach var="allcount" items="${allcount}">
            <h2>${allcount.getRemarkStatus()}</h2>
        </c:forEach>
    </div>
</div>  --%>

	<nav class="navigation">
		<ul class="menu">
			<li>T - 180
				<ul class="sub-menu">

					<li><a href="../basefileprocess/dataEntry?status=dataEntry">
							Data Entry </a></li>

					<li><a href="../basefileprocess/partialOk?status=partialOk">Partial
							Ok</a></li>
					<li><a
						href="../basefileprocess/NeedToBeCheck?status=NeedToBeCheck">Need
							To Be Check</a></li>
					<li><a
						href="../basefileprocess/discrepancyCase?status=discrepancyCase">Discrepancy
							Pool</a></li>
					<li><a href="../basefileprocess/UploadFIleT180">Upload
							FIle</a></li>

				</ul>
			</li>
			<!-- 
			<li>T - 90
				<ul class="sub-menu">

					<li><a href="../baseFileT_90/DataEntry?status=dataEntry">
							Data Entry </a></li>

					<li><a href="../baseFileT_90/partialOk?status=partialOk">Partial
							Ok</a></li>
					<li><a
						href="../baseFileT_90/NeedToBeCheck?status=NeedToBeCheck">Need
							To Be Check</a></li>
					<li><a
						href="../baseFileT_90/Discrepancy?status=Discrepancy">Discrepancy
							Pool</a></li>
					<li><a href="../basefileprocess/UploadFIleT90">Upload FIle</a></li>

				</ul>
			</li> -->

			<li>T - 30
				<ul class="sub-menu">
					<li><a href="../baseFileT_30/DataEntry?status=DataEntry">Data
							Entry Pool</a></li>

					<li><a href="../baseFileT_30/partialOk?status=partialOk">Partial
							Ok</a></li>
					<li><a
						href="../baseFileT_30/NeedToBeCheck?status=NeedToBeCheck">Need
							To Be Check</a></li>
					<li><a href="../baseFileT_30/Discrepancy?status=Discrepancy">Discrepancy</a></li>

					<li><a href="../basefileprocess/UploadFIleT30">Upload FIle</a></li>

				</ul>
			</li>

			<li>T - 04
				<ul class="sub-menu">
					<li><a href="../baseFileT_04/DataEntry?status=DataEntry">Data
							Entry Pool</a></li>

					<li><a href="../baseFileT_04/partialOk?status=partialOk">Partial
							Ok</a></li>
					<li><a
						href="../baseFileT_04/NeedToBeCheck?status=NeedToBeCheck">Need
							To Be Check</a></li>
					<li><a href="../baseFileT_04/Discrepancy?status=Discrepancy">Discrepancy</a></li>
					<li><a href="../basefileprocess/UploadFIleT04">Upload FIle</a></li>


				</ul>
			</li>
			<li>T - 01
				<ul class="sub-menu">
					<li><a href="../baseFileT_01/dataEntryT1?status=dataEntryT1">Data
							Entry</a></li>

					<li><a href="../baseFileT_01/partialOk?status=partialOk">Partial
							Ok</a></li>
					<li><a
						href="../baseFileT_01/NeedToBeCheck?status=NeedToBeCheck">Need
							To Be Check</a></li>

					<li><a href="../baseFileT_01/Discrepancy?status=Discrepancy">Discrepancy</a></li>

					<li><a href="../basefileprocess/UploadFIleT01">Upload FIle</a></li>

				</ul>
			</li>

			<li>Dashboard
				<ul class="sub-menu">

					<li><a href="../basefileprocess/baseFileStatus">T - 180</a></li>
					<li><a href="../baseFileT_30/baseFileStatus">T - 30</a></li>
					<li><a href="../baseFileT_04/baseFileStatus">T - 04</a></li>
					<li><a href="../baseFileT_01/baseFileStatus">T - 01</a></li>

				</ul>
			</li>

			<li>Base File
				<ul class="sub-menu">

					<li><a href="../basefileprocess/baseFileSummeryStatus">Summary</a></li>
				</ul>
			</li>


			<!-- 				<li><a href="../basefileprocess/status">Status</a></li> -->
			<!-- 				<li><a href="../basefileprocess/baseFileStatus">Dashboard</a></li> -->
		</ul>
	</nav>

	<section>
		<div class="container h-80">
			<div
				class="row d-flex justify-content-center align-items-center h-80">
				<div class="col col-xl-10">
					<div class="card" style="border-radius: 1rem;">
						<div class="row g-0">
							<div class="col-md-6 col-lg-6 d-flex align-items-center">


								<div class="card-body p-4 p-lg-5 text-black">

									<form action="../uploadBaseFile/uploadFile" name="excel"
										enctype="multipart/form-data">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-upload fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Upload</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Upload
											Your Excel Files</h5>


										<div class="row">
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<select name="dropdownfiles" id="dropdownfilesupl" onchange="handleDropdown(this.value)"
														class="selectpicker show-menu-arrow form-control form-control-md ">

														<option value="Upload">-----Upload-----</option>

														<c:forEach var="uploadList" items="${uploadList}">
															<option value="${uploadList}">${uploadList}</option>
														</c:forEach>
													</select>
<!-- 													<div id="boSheetMsg" -->
<!-- 														style="display: none; margin-top: 10px;"> -->
<!-- 														<label style="font-weight: bold; color: red;"> -->
<!-- 															Paste BO 2nd Sheet? </label><br> <input type="radio" -->
<!-- 															name="boSheet" value="Y"> Yes <input type="radio" -->
<!-- 															name="boSheet" value="N" checked> No -->
<!-- 													</div> -->
												</div>
											</div>
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="submit" id="reUpload" class="mybutton2"
														formaction="../uploadBaseFile/reUpload" value="Re Upload">

												</div>
											</div>
										</div>



										<!-- 											<div class="form-outline mb-4"> -->

										<!-- 												<select name="dropdownfiles" id="dropdownfiles" -->
										<!-- 													class="selectpicker show-menu-arrow form-control form-control-md "> -->

										<!-- 													<option>--------select--------</option> -->
										<%-- 													<c:forEach var="uploadList" items="${uploadList}"> --%>
										<%-- 														<option value="${uploadList}">${uploadList}</option> --%>
										<%-- 													</c:forEach> --%>
										<!-- 												</select><input type="submit" id="reUpload" class="upload" -->
										<!-- 													formaction="../uploadBaseFile/reUpload" value="Re Upload"> -->
										<!--  										</div> -->


										<div class="form-outline ">

											<input type="file" name="file"
												class="file form-control form-control-md " />
											<div class="row">
												<div class="col-md-6 mb-4">
													<input type="submit" class="mybutton2"
														style="margin-top: 45px;" formmethod="post"
														formmethod="post" value="Upload Report">
												</div>

												<div class="col-md-6 mb-4">

													<div class="form-outline" style="margin-top: 18px;">
														<input type="date" name="dateT01" id="dateT01"
															class="form-control" />

														<button class="mybutton2"
															style="background-color: dodgerblue; margin-left: 5px; margin-top: 5px;"
															formaction="../basefileprocess/exeQuery"
															formmethod="post">Execute Files</button>
													</div>

												</div>

											</div>

										</div>

										<h5 class="successmsg">${validationMessageass }</h5>
										<h5 class="notsuccessmsg">${notvalidationMessageass }</h5>

									</form>

								</div>

							</div>
							<div class="col-md-6 col-lg-6 d-flex align-items-center"
								style="height: fit-content;">

								<div class="card-body p-4 p-lg-5 text-black">

									<form action="../exportcoinitiated/exportfile" method="post">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-download fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Download</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Download
											Your Excel</h5>

										<div class="form-outline" style="margin-bottom: 20px;">
											<select name="coinitiateddropdown" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">
												<option value="Download">-----Download-----</option>
												<!--         									
<!--         										<option value="MandateVerificationFile">Mandate Verification File</option> -->
												<!--         										<option value="PaymentCreationFile">Payment Creation File</option> -->
												<!--         										<option value="Re1AuthenticationFile">Re1 Authentication File</option> -->
												<!--         										<option value="IBankManualFile">IBank Manual File</option> -->
												<!--         										<option value="HoldBifurcationFile">Hold Bifurcation File</option> -->
												<!--        											<option value="BulkCallCreationFile">Bulk Call Creation File</option> -->
												<!--         										<option value="BaseFileReport">Base File Report</option> -->
												<!--         										<option value="DiscrepancyCheckingStatus">Discrepancy Checking Status</option> -->
												<!-- 	<option >180 Summary File</option>
        										<option >180 Daily Status</option> -->
												<option>180 Conso Report</option>

												<option>T30 Co-initiated Payoutfile</option>
												<!-- 												<option>T90 Co-initiated Payoutfile</option> -->
												<option>T04 Co-initiated Payoutfile</option>
												<option>T01 Co-initiated Epm Payoutfile</option>
												<!-- <option>T180 Mis Report</option> -->
												<option value="MandateAttach">Mandate Attach</option>
												<!--         										<option value="MandateAttachT180Cases">Mandate Attach T180 Cases</option> -->
												<option value="MandateDetach">Mandate Detach</option>
												<option value="Mandate Detach T90">Mandate Detach
													T90</option>
												<option>Mandate Attach T90 Cases</option>
												<option>Repat Team ReportT180</option>

												<!--         										<option value="BulkCallCreationFormat">Bulk Call Creation Format</option> -->
												<!--         										<option value="CoinitiatedMisSummery">Coinitiated Mis Summery</option> -->
											</select>
										</div>

										<!-- 										<div class="form-outline" style="margin-bottom: 20px;"> -->

										<!-- 											<select name="coinitiateddropdown" id="dropdownfiles" -->
										<!-- 												class="selectpicker show-menu-arrow form-control form-control-md "> -->

										<!-- 												<option>Mandate Verification File</option> -->
										<!-- 												<option>Payment Creation File</option> -->
										<!-- 												<option>Re1 Authentication File</option> -->
										<!-- 												<option>I Bank Manual File</option> -->
										<!-- 												<option>Hold Bifurcation File</option> -->
										<!-- 												<option>Bulk call Creation File</option> -->
										<!-- 												<option>180 Summary File</option> -->
										<!-- 												<option>Base File Report</option> -->
										<!-- 												<option>180 Daily Status</option> -->
										<!-- 												<option>180 Conso Report</option> -->
										<!-- 												<option>Discrepancy Checking Status</option> -->
										<!-- 												<option>Co-initiated Payoutfile</option> -->
										<!-- 												<option>Co-initiated Epm Payoutfile</option> -->
										<!-- 												<option>Mandate Attach</option> -->
										<!-- 												<option>Mandate Attach T180 Cases</option> -->
										<!-- 												<option>Mandate Detach</option> -->
										<!-- 												<option>Bulk Call Creation Format</option> -->
										<!-- 												<option>Coinitiated Mis Summery</option> -->
										<!-- 											</select> -->
										<!-- 										</div> -->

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
													<input type="submit" class="mybutton2" style=""
														formmethod="post" value="Download Report">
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

		</div>
	</section>


	<!-- 		<div class="row "> -->
	<!-- 			<div class="col-md-6 col-sm-6"> -->
	<%-- 				<h2 class="successmsg">${validationMessageass }</h2> --%>
	<%-- 				<h2 class="notsuccessmsg">${notvalidationMessageass }</h2> --%>

	<!-- 				<form action="../uploadBaseFile/uploadFile" name="excel" -->
	<!-- 					enctype="multipart/form-data"> -->
	<!-- 					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles" -->
	<!-- 						style="width: 200px; height: 30px" -->
	<!-- 						class="selectpicker show-menu-arrow"> -->
	<!-- 						<option>--------select--------</option> -->
	<%-- 						<c:forEach var="uploadList" items="${uploadList }"> --%>
	<%-- 							<option value="${uploadList}">${uploadList}</option> --%>
	<%-- 						</c:forEach> --%>
	<!-- 					</select> <input type="submit" id="reUpload" class="upload" -->
	<!-- 						formaction="../uploadBaseFile/reUpload" value="Re Upload"> -->
	<!-- 					<table> -->
	<!-- 						<tr> -->
	<!-- 							<td><b><input type="file" name="file" class="file" /></b></td> -->
	<!-- 							<td class="mytest"><b> <input type="submit" id="upload" -->
	<!-- 									class="upload" formmethod="post" value="Upload File"></b></td> -->
	<!-- 						</tr> -->
	<!-- 					</table> -->
	<!-- 					<br> <b>Select Date : </b><input type="text" -->
	<!-- 						class="datepicker2" name="dateT01" id="dateT01" autocomplete="off"> -->

	<!-- 					<button formaction="../basefileprocess/exeQuery" formmethod="post" -->
	<!-- 						class="exebtn">Execute Files</button> -->


	<!-- 					<button formaction="../basefileprocess/updateRemark" formmethod="post" -->
	<!-- 						class="exebtn">update remark</button>	 -->
	<!-- 				</form> -->
	<!-- 			</div> -->
	<!-- 			<br> <br> -->
	<!-- 			<div class="col-md-6 col-sm-6"> -->
	<!-- 				<form action="../exportcoinitiated/exportfile" method="post"> -->
	<!-- 					<div align="center"> -->
	<!-- 						<b>Select File:</b> <select name="coinitiateddropdown" -->
	<!-- 							style="width: 250px; height: 30px" -->
	<!-- 							class="selectpicker show-menu-arrow"> -->
	<!-- 							<option>Mandate Verification File</option> -->
	<!-- 							<option>Payment Creation File</option> -->
	<!-- 							<option>Re1 Authentication File</option> -->
	<!-- 							<option>I Bank Manual File</option> -->
	<!-- 							<option>Hold Bifurcation File</option> -->
	<!-- 							<option>Bulk call Creation File</option> -->
	<!-- 							<option>180 Summary File</option> -->
	<!-- 							<option>Base File Report</option> -->
	<!-- 							<option>180 Daily Status</option> -->
	<!-- 							<option>180 Conso Report</option> -->
	<!-- 							<option>Co-initiated Payoutfile</option> -->
	<!-- 							<option>Co-initiated Epm Payoutfile</option> -->
	<!-- 						</select> -->
	<!-- 					</div> -->
	<!-- 					<br> <b>Start Date : </b><input type="text" -->
	<!-- 						class="datepicker1" name="startdate" autocomplete="off"> <b>End -->
	<!-- 						Date : </b><input type="text" class="datepicker1" name="enddate" -->
	<!-- 						autocomplete="off"> <br> <br> -->
	<!-- 					<div align="center"> -->
	<!-- 						<input type="submit" class="mybutton2" style="margin-left: 160px" -->
	<!-- 							formmethod="post" value="Download Report"> -->
	<!-- 					</div> -->
	<!-- 				</form> -->
	<!-- 			</div> -->
	<!-- 		</div> -->
	

	

</body>
</html>