<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Annuity Page</title>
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
<link href="../css/style.css" rel='stylesheet' type='text/css' />

<spring:url value="../js/Annuity.js" var="Annuity" />
<script src="${ Annuity }"></script>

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
          z-index: 1;  
    }
</style>
</head>
<body>
	<div class="container border" style="margin-top: -30px;">
		<marquee width="100%" direction="left" height="40px" scrollamount="16">
			<%-- 			<c:forEach var="marqueCount" items="${ marqueCount }"> --%>
			<b> T-180 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }"
				PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK =
				"${ marqueCount.getNeedToBeCheck() }" ONE RS NOT FOUND = "${ marqueCount.getOneRsNotFound() }"
			</b>
			 				<br> 
			<%-- 				<b>T-04 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }" --%>
			<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
			<%-- 					"${ marqueCount.getNeedToBeCheck() }" ONE RS NOT FOUND = "${ marqueCount.getOneRsNotFound() }" --%>
			 				</b> 
			 				<br> 
			<%-- 				<b>T-01 -- OK TO PROCESS = "${ marqueCount.getOkToProcess() }" --%>
			<%-- 					PARTIAL OK = "${ marqueCount.getPartialOk() }" NEED TO BE CHECK = --%>
			<%-- 					"${ marqueCount.getNeedToBeCheck() }" ONE RS NOT FOUND = "${ marqueCount.getOneRsNotFound() }" --%>
			 				</b> 
			<%-- 			</c:forEach> --%>
		</marquee>
		<nav class="navigation">
			<ul class="menu">
				<li>Annuity DE
					<ul class="sub-menu">
						<li><a href="../annuity/partialOk?status=partialOk">Partial
								Ok</a></li>
						<li><a href="../annuity/needToBeCheck?status=NeedToBeCheck">Need
								To Be Check</a></li>
						<li><a
							href="../basefileprocess/discrepancyCase?status=discrepancyCase">Discrepancy
								Pool</a></li>
					</ul>
				</li> 
				<li><a href="#">Status</a></li>
			</ul>
		</nav>
	 		<section style="margin-top: 30px;">
			<div class="container h-80">
				<div
					class="row d-flex justify-content-center align-items-center h-80">
					<div class="col col-xl-10">
						<div class="card" style="border-radius: 1rem;">
							<div class="row g-0">
								<div class="col-md-6 col-lg-6 d-flex align-items-center">


									<div class="card-body p-4 p-lg-5 text-black">

										<form action="../annuityupload/uploadAnnutyFile" name="excel"
											enctype="multipart/form-data">

											<div class="d-flex align-items-center mb-3 pb-1">
												<i class="fas fa-upload fa-2x me-3" style="color: #ff6219;"></i>
												<span class="h1 fw-bold mb-0">Upload</span>
											</div>

											<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Upload
												Your Excel Files</h5>


<!--											<div class="row">-->
<!--												<div class="col-md-6 mb-4">-->
<!--													<div class="form-outline">-->
<!--														<select name="dropdownfiles" id="dropdownfiles"-->
<!--															class="selectpicker show-menu-arrow form-control form-control-md ">-->

<!--															<option>--------select--------</option>-->
<!--															<c:forEach var="uploadList" items="${uploadList}">-->
<!--																<option value="${uploadList}">${uploadList}</option>-->
<!--															</c:forEach>-->
<!--														</select>-->
<!--													</div>-->
<!--												</div>-->
<!--												<div class="col-md-6 mb-4">-->
<!--													<div class="form-outline">-->
<!--														<input type="submit" id="reUpload" class="mybutton2"-->
<!--															formaction="../annuityupload/reUpload" value="Re Upload">-->

<!--													</div>-->
<!--												</div>-->
<!--											</div>-->

<!--<div class="row">-->
<!--	<div class="col-md-6 mb-4">-->
<!--		<div class="form-outline">-->
<!--			<select name="dropdownfiles" id="dropdownfiles"-->
<!--				class="form-control form-control-md">-->

<!--				<option>--------select--------</option>-->
<!--				<c:forEach var="uploadList" items="${uploadList}">-->
<!--					<option value="${uploadList}">${uploadList}</option>-->
<!--				</c:forEach>-->

<!--			</select>-->
<!--		</div>-->
<!--	</div>-->
<!--</div>-->

<!--											<div class="form-outline ">-->

<!--												<input type="file" name="file" id="choose"-->
<!--													class="file form-control form-control-md " />-->
<!--												<div class="row">-->
<!--													<div class="col-md-6 mb-4">-->
<!--														<input type="submit" class="mybutton2"  id="upload"-->
<!--															style="margin-top: 45px;" formmethod="post"-->
<!--															formmethod="post" value="Upload Report">-->
<!--													</div>-->
<!--													<div class="col-md-6 mb-4">-->
<!--														<button class="mybutton2"-->
<!--															style="background-color: dodgerblue;margin-top: 45px;"-->
<!--															formaction="../annuity/exeQuery" formmethod="post">Execute-->
<!--															Files</button>-->
<!--													</div>-->

<!-- 													<div class="form-outline "> -->

<!-- 														<input type="file" name="file" id="choose" -->
<!-- 															class="file form-control form-control-md " /> <input -->
<!-- 															type="submit" class="mybutton2" -->
<!-- 															style="margin-left: 100px; margin-top: 45px;" -->
<!-- 															formmethod="post" id="upload" formmethod="post" -->
<!-- 															value="Upload Report"> -->
<!-- 													</div> -->
<!--													 <div class="col-md-6 mb-4">-->

<!--														<div class="form-outline" style="margin-top: 18px;">-->
<!--															<input type="date" name="dateT01" id="dateT01"-->
<!--																class="form-control" />-->

<!--															<button class="mybutton2"-->
<!--																style="background-color: dodgerblue; margin-left: 5px; margin-top: 5px;"-->
<!--																formaction="../annuity/exeQuery" formmethod="post">Execute-->
<!--																Files</button>-->
<!--														</div>-->

<!--													</div> -->

<!--												</div>-->

<!--											</div>-->


<!--<div class="form-outline">-->

<!--	 File Input -->
<!--	<input type="file" name="file" id="choose"-->
<!--		class="form-control form-control-md mb-3" />-->

<!--	 Buttons Row -->
<!--	<div class="row">-->
<!--		<div class="col-md-6">-->
<!--			<input type="submit"-->
<!--				class="btn btn-primary w-100"-->
<!--				id="upload"-->
<!--				formmethod="post"-->
<!--				value="Upload Report">-->
<!--		</div>-->

<!--		<div class="col-md-6">-->
<!--			<button class="btn btn-success w-100"-->
<!--				formaction="../annuity/exeQuery"-->
<!--				formmethod="post">-->
<!--				Execute Files-->
<!--			</button>-->
<!--		</div>-->
<!--	</div>-->

<!--</div>-->

<div class="form-outline mb-4 d-flex align-items-center">

    <!-- Dropdown -->
    <select name="dropdownfiles" id="dropdownfiles"
        class="form-control form-control-md"
        style="width: 70%; margin-right: 10px;">

        <option>--------select--------</option>
        <c:forEach var="uploadList" items="${uploadList}">
            <option value="${uploadList}">${uploadList}</option>
        </c:forEach>

    </select>

    <!-- Get Files Button -->
<!--    <input type="submit"-->
<!--        class="upload"-->
<!--        value="Get Files"-->
<!--        formaction="../annuity/annuityPage"-->
<!--        formmethod="get"-->
<!--        style="height: 38px;">-->

<!-- Get Files Button -->
<input type="submit"
       class="upload"
       value="Get Files"
       formaction="../annuity/annuityPage"
       formmethod="get"
       style="height: 38px;"
       onclick="resetForm()">

<script>
function resetForm() {

    // thoda delay taki submit pehle ho jaye
    setTimeout(function () {

        // saare input clear
        document.getElementById("yourFormId").reset();

    }, 100);
}
</script>

</div>


<!-- File Upload -->
<div class="form-outline mb-3">
    <input type="file" name="file" id="choose"
        class="file form-control form-control-md" />
</div>


<!-- Buttons Row -->
<div class="row">

    <!-- Upload -->
    <div class="col-md-6 mb-4">
        <input type="submit"
            class="mybutton2"
            id="upload"
            formmethod="post"
            value="Upload Report">
    </div>
	
	

    <!-- Execute -->
    <div class="col-md-6 mb-4">
        <input type="submit"
            class="mybutton2"
            style="background-color: dodgerblue;"
            formaction="../annuity/exeQuery"
            formmethod="post"
            value="Execute Files">
    </div>

</div>

											<h2 class="successmsg">${validationMessageass }</h2>
											<h2 class="notsuccessmsg">${notvalidationMessageass }</h2>



										</form>
										
										    	<form action="../anuuityupload/uplSamplingConso" method="post">
															<button id="cheqdisbtn" name="cheqdis" class="mybutton2"
																value="cheqdis">Upload File</button>
														</form>
														
														<form action="../annuityupload/uplAnnuityCallDetails" method="post">

															    <button id="annuitycallbtn"
															        name="annuitycall"
															        class="mybutton2"
															        value="annuitycall">

															        Upload File

															    </button>

															</form>
										

									</div>

								</div>
								<div class="col-md-6 col-lg-6 d-flex align-items-center"
									style="height: fit-content;">

									<div class="card-body p-4 p-lg-5 text-black">

										<form action="../annuityExport/exportFileAnnuity"
											method="post">

											<div class="d-flex align-items-center mb-3 pb-1">
												<i class="fas fa-download fa-2x me-3"
													style="color: #ff6219;"></i> <span class="h1 fw-bold mb-0">Download</span>
											</div>

											<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Download
												Your Excel</h5>

											<div class="form-outline" style="margin-bottom: 20px;">

												<select name="annuityDropDown" id="dropdownfiles"
													class="selectpicker show-menu-arrow form-control form-control-md ">

													<option>FC24 File</option>
													<option>Annuity File</option>
													<option>Annuity EPM FIle</option>
													<option>Annuity MIS Exportfile</option>

												</select>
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

		<%-- 		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<h2 class="successmsg">${validationMessageass }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessageass }</h2>

				<form action="../annuityupload/uploadAnnutyFile" name="excel"
					enctype="multipart/form-data">
					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles"
						class="selectpicker show-menu-arrow">
						<option>--------select--------</option>
						<c:forEach var="uploadList" items="${uploadList }">
							<option value="${uploadList}">${uploadList}</option>
						</c:forEach>
					</select> <input type="submit" id="reUpload" class="upload"
						formaction="../annuityupload/reUpload" value="Re Upload">
					<table>
						<tr>
							<td><b><input type="file" name="file" class="file" /></b></td>
							<td class="mytest"><b> <input type="submit" id="upload"
									class="upload" formmethod="post" value="Upload File"></b></td>
						</tr>
					</table>
					<br>
					<button formaction="../annuity/exeQuery" formmethod="post"
						class="exebtn">Execute Files</button>
				</form>
			</div>
			<br> <br>
			<div class="col-md-6 col-sm-6">
				<form action="../annuityExport/exportFileAnnuity" method="post">
					<div style="margin-left: 71px">
						<b>Select File:</b> <select name="annuityDropDown"
							class="selectpicker show-menu-arrow">
							<option>FC24 File</option>
							<option>Annuity File</option>
						</select>
					</div>
					<br> <b>Start Date :</b> <input type="date" name="startdate">
					<b>End Date :</b> <input type="date" name="enddate"> <br>
					<br> <input type="submit" class="mybutton2"
						style="margin-left: 160px" formmethod="post"
						value="Download Report">
				</form>
			</div>
		</div> --%>
	</div>
</body>
</html>


