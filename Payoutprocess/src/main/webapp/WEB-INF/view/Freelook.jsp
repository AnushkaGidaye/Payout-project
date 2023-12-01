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
<title>Freelook Refund</title>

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
 <jsp:include page="freelookHeader.jsp"></jsp:include>

<!-- <link href="../css/style.css" rel='stylesheet' type='text/css' />
 -->

<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />



</head>
<body>


	<div class="navigationn" id="left">
		<ul>
			<li><a href="../freelook/FreelookCases"> <span class="icon"><i
						class="fa-solid fa-desktop"></i></span> <span class="title" id="lef">Data
						Entry</span>
			</a></li>
			
			<li><a href="../freelook/DataEntryReserve"> <span class="icon"><i
						class="fa fa-get-pocket"></i></span> <span class="title" id="lef">Data
						Entry Reserve</span>
			</a></li>

			<li><a href="../freelook/OneRupeeCases"> <span class="icon"><i
						class="fa-solid fa-rupee-sign"></i></span> <span class="title" id="lef">1rs
						Authentication</span>
			</a></li>
	
			<li><a href="../freelook/FreelookDiscCases"> <span
					class="icon"><i class="fa-solid fa-window-close "></i></span> <span
					class="title" id="lef">Discrepancy Cases</span>
			</a></li>
			<li><a href="../freelook/AssignmentResolve"> <span class="icon"><i
						class="fa-solid fa-handshake-o"></i></span> <span class="title" id="lef">Assignment
						Resolved</span>
			</a></li>
			<li><a href="../freelook/FreelookWebEftCases"> <span
					class="icon"><i class="fa-solid fa-globe"></i></span> <span
					class="title" id="lef">WEB-EFT</span>
			</a></li>
			<li><a href="../freelook/FreelookWebEftResolve"> <span
					class="icon"><i class="fa fa-calendar-check-o"></i></span> <span
					class="title" id="lef">EFT-Resolve Cases</span>
			</a></li>
			<li><a href="../freelook/TppCases"> <span class="icon"><i
						class="fa-solid fa-external-link"></i></span> <span class="title"
					id="lef">TPP Cases</span>
			</a></li>
			
			<li><a href="../freelook/TppResolve"> <span class="icon"><i
						class="fa-solid fa-external-link"></i></span> <span class="title"
					id="lef">TPP Resolve Cases</span>
			</a></li>
			

<!-- 			<li><a href="../freelook/FreelookMedicalTab"> <span -->
<!-- 					class="icon"><i class="fa-solid fa-medkit"></i></span> <span -->
<!-- 					class="title" id="lef">Medical TAB</span> -->
<!-- 			</a></li> -->

		</ul>
	</div>


	<section>
		<div class="container h-80">
			<div  class="row d-flex justify-content-center align-items-center h-80">
				<div class="col col-xl-10">
					<div class="card" style="border-radius: 1rem;">
						<div class="row g-0">
							<div class="col-md-6 col-lg-6 d-flex align-items-center">


								<div class="card-body p-4 p-lg-5 text-black">

									<form action="../UploadfreelookFile/uploadFile" name="excel"
										enctype="multipart/form-data" method="get">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-upload fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Upload</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Upload
											Your Excel Files</h5>

										<div class="form-outline mb-4">

											<select name="dropdownfiles" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="uploadList" items="${uploadList}">
													<option value="${uploadList}">${uploadList}</option>
												</c:forEach>
											</select> <input type="submit" id="reUpload" class="upload"
												formaction="../freelook/reUpload" value="Get Files" style="">
											<!--                     <input type="email" id="form2Example17" class="form-control form-control-md" />
 -->
										</div>

										<div class="form-outline ">

											<input type="file" name="file"
												class="file form-control form-control-md " />
											<!-- 				 <input type="submit" id="upload" class="upload" formmethod="post" value="Upload File">
 -->
 
											
											<div class="row">
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="submit" class="mybutton2" id="executebtn"
														style="background-color: dodgerblue; margin-left: 5px; margin-top: 45px;"
														formaction="../freelook/exeQuery" formmethod="get"
														value="Execute Report">
												</div>
											</div>
											<div class="col-md-6 mb-4">
												<input type="submit" class="mybutton2"
												style="margin-left: 50px; margin-top: 45px;"
												formmethod="post" formmethod="post" value="Upload Report">
											</div>

										</div>
										
											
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

											<select name="freelookdropdown" id="dropdownfiles"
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
			
				<div  class="row d-flex justify-content-center align-items-center h-80">
				<div class="col col-xl-10">
					<div class="card" style="border-radius: 1rem;">
						<div class="row g-0">
							<div class="col-md-12 col-lg-12 d-flex align-items-center">


								<div class="card-body p-4 p-lg-5 text-black">

										<form action="../UploadfreelookFile/reuploadFile" name="excel"
										enctype="multipart/form-data" method="get">
										
										<div class="align-items-center mb-3 pb-1" style="text-align:center;">
											<i class="fas fa-upload fa-2x me-3" style="color: #ff6219; text-align: center;"></i>
											<span class="h1 fw-bold mb-0">Re-Upload</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px; text-align: center;">Upload
											Your Excel Files</h5>

										<div class="form-outline mb-4" style="text-align: center;">

											<select name="dropdownfiles" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="uploadList" items="${uploadList}">
													<option value="${uploadList}">${uploadList}</option>
												</c:forEach>
											</select> <input type="submit" id="reUpload" class="upload"
												formaction="../freelook/reUploadfile" value="Get Files" style="">
											<!--                     <input type="email" id="form2Example17" class="form-control form-control-md" />
 -->
										</div>

										<div class="row justify-content-center"
											style="text-align: center;">
											 
											<div class="col-md-12" style="margin-bottom: 20px;">
												<div class="form-outline" style="text-align: center;">
													<input type="file" name="file" class="file form-control-md">
												</div>
											</div>
											<div class="col-md-12" style="margin-left: 296px;">
												<div class="row">
													<div class="col-md-4 mb-2" style="text-align: end;">
														<div class="form-outline">
															<input type="submit" class="mybutton2" id="executebtn"
																style="background-color: dodgerblue;"
																formaction="../freelook/exeReupload" formmethod="get"
																value="Execute Report">
														</div>
													</div>
													<div class="col-md-6 mb-2">
														<div class="form-outline" style="text-align: justify;">
															<input type="submit" class="mybutton2"
																style="margin-left: 0;" formmethod="post"
																value="Upload Report">
														</div>
													</div>
												</div>
											</div>
 										</div>

										<h4 class="successmsg">${validationMessage }</h4>
										<h4 class="notsuccessmsg">${notvalidationMessage }</h4>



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

	 

</body>
</html>