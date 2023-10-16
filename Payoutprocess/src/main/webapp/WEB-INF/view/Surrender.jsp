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



</head>
<body>


	<div class="navigationn" id="left">
		<ul>
			<li><a href="../surrender/SurrenderCases"> <span
					class="icon"><i class="fa-solid fa-desktop"></i></span> <span
					class="title" id="lef">Surrender Data Entry</span>
			</a></li>

			<li><a href="../freelook/OneRupeeCases"> <span class="icon"><i
						class="fa-solid fa-rupee-sign"></i></span> <span class="title" id="lef">&#8377
						1 Authentication</span>
			</a></li>
			<li><a href="../freelook/NeedToCheck"> <span class="icon"><i
						class="fa-solid fa-check-circle" style="color: red;"></i></span> <span
					class="title" id="lef">Need To Check Cases</span>
			</a></li>
			<li><a href="../freelook/PartialCheck"> <span class="icon"><i
						class="fa-solid fa-check-circle"></i></span> <span class="title" id="lef">Partial
						Check Cases</span>
			</a></li>
			<li><a href="../freelook/FreelookDiscCases"> <span
					class="icon"><i class="fa-solid fa-window-close "></i></span> <span
					class="title" id="lef">Discrepancy Cases</span>
			</a></li>
			<li><a href="#"> <span class="icon"><i
						class="fa-solid fa-handshake-o"></i></span> <span class="title" id="lef">Assignment
						Resolved</span>
			</a></li>
			<li><a href="../freelook/FreelookWebEftCases"> <span
					class="icon"><i class="fa-solid fa-globe"></i></span> <span
					class="title" id="lef">WEB-EFT</span>
			</a></li>
			<li><a href="../freelook/TppCases"> <span class="icon"><i
						class="fa-solid fa-external-link"></i></span> <span class="title"
					id="lef">TPP Cases</span>
			</a></li>

			<li><a href="../freelook/FreelookMedicalTab"> <span
					class="icon"><i class="fa-solid fa-medkit"></i></span> <span
					class="title" id="lef">Medical TAB</span>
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

									<form action="/Payoutprocess/UploadsurrenderFile/uploadFile" name="excel"
										enctype="multipart/form-data" method="get">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-upload fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Upload</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Upload
											Required Excel Files</h5>

										<div class="form-outline mb-4">

											<select name="dropdownfiles" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="uploadList" items="${uploadList}">
													<option value="${uploadList}">${uploadList}</option>
												</c:forEach>
											</select> <input type="submit" id="reUpload" class="upload"
												formaction="../surrender/reUpload" value="Get Files" style="">
											<!--                     <input type="email" id="form2Example17" class="form-control form-control-md" />
 -->
										</div>

										<div class="form-outline ">

											<input type="file" name="file"
												class="file form-control form-control-md " />
											<!-- 				 <input type="submit" id="upload" class="upload" formmethod="post" value="Upload File">
 -->
											<input type="submit" class="mybutton2"
												style="margin-left: 100px; margin-top: 45px;"
												formmethod="post" formmethod="post" value="Upload Report">
										</div>


										<h4 class="successmsg">${validationMessage }</h4>
										<h4 class="notsuccessmsg">${notvalidationMessage }</h4>



									</form>

								</div>





							</div>
							<div class="col-md-6 col-lg-6 d-flex align-items-center">
								<div class="card-body p-4 p-lg-5 text-black">

									<form action="../exportfreelook/exportfile" name="excel"
										enctype="multipart/form-data" method="get">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-download fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Download</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Download
											Your Excel</h5>

										<div class="form-outline" style="margin-bottom: 20px;">

											<select name="surrenderdropdown" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="downloadlist" items="${downloadlist}">
													<option value="${downloadlist}">${downloadlist}</option>
												</c:forEach>
											</select> <input type="submit" id="reUpload" class="upload"
												formaction="../freelook/getFile" value="Get Files" style="">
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
										<!--   <div class="form-outline mb-2">
                 Start Date : <input type="date" name="startdate" class="form-control form-control-sm " />
                
                 End Date : <input type="date" name="enddate" class="form-control form-control-sm " />
                 
                 </div>  -->
										<!--                  	<div class="col-md-6 col-sm-6"> -->
										<!-- 				    <form action="../exportcheque/exportfreelook" method="post"> -->
										<!-- 					<div style="margin-left: 71px"> -->
										<!-- 						<b>Select File:</b> <select name="freelookdropdown" -->
										<!-- 							class="selectpicker show-menu-arrow"> -->
										<!-- 							<option>---- Select File ----</option> -->
										<!-- 						 	<option>BulkAssignmentCreationformat</option> -->
										<!-- 							<option>BulkAssignmentClosureformat</option> -->

										<!-- 						</select> -->
										<!-- 					</div> -->

										<!--                  <input type="submit" class="mybutton2" -->
										<!-- 						style="margin-left: 160px" formmethod="post" -->
										<!-- 						value="Download Report"> -->


										<div class="row">
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="submit" class="mybutton2"
														style="background-color: dodgerblue; margin-left: 20px;"
														formaction="../surrender/exeQuery" formmethod="get"
														value="Execute Report">
												</div>
											</div>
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
		</div>
	</section>

	<%-- 


<div class="container border" style="width: 1000px">
 		
	 
		<br> <br> <br> <br> <br>
		<div class="row ">
			<div class="col-md-6 col-sm-6">
				<h2 class="successmsg">${validationMessage }</h2>
				<h2 class="notsuccessmsg">${notvalidationMessage }</h2>
 


	               <form action="../UploadfreelookFile/uploadFile" name="excel"
					enctype="multipart/form-data" method="get">
					<b>Select File:</b> <select name="dropdownfiles" id="dropdownfiles"
						class="selectpicker show-menu-arrow">
						
						<option>--------select--------</option>
						<c:forEach var="uploadList" items="${uploadList}">
							<option value="${uploadList}">${uploadList}</option>
						</c:forEach>
					</select> <input type="submit" id="reUpload" class="upload"
						formaction="../freelook/reUpload" value="Re Upload" >
					<table>
						<tr>
							<td><b><input type="file" name="file" class="file" /></b></td>
							<td class="mytest"><b> <input type="submit" id="upload"
									class="upload" formmethod="post" value="Upload File"></b></td>
						</tr>
					</table>
				</form>
			
			</div>
			<br> <br>
			<div class="col-md-6 col-sm-6">
				<form action="../exportcheque/exportfile" method="post">
					<div style="margin-left: 71px">
						<b>Select File:</b> <select name="freelookdropdown"
							class="selectpicker show-menu-arrow">
							<option>---- Select File ----</option>
						 	<option>Stop_payment_01072023_New ac</option>
							<option>Stop_payment_01072023_New ac</option>
							<option>Payment Authourization</option>
							<option>Payment Creation</option>
							
						</select>
					</div>
					<br> <b>Start Date :</b> <input type="date" name="startdate">
					<br>
					<br>
					<b>End Date :</b> <input type="date" name="enddate"> <br>
					<br> <input type="submit" class="mybutton2"
						style="margin-left: 160px" formmethod="post"
						value="Download Report">
				</form>
			</div>
		</div>
	</div> --%>



</body>
</html>