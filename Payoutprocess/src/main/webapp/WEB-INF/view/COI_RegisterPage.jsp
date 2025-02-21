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
<title>COI - Register</title>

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


<%-- <spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" /> --%>
<%-- <script src="${ companyinitiatedjs }"></script> --%>

<spring:url value="../js/COIRegister.js" var="COIRegisterjs" />
<script src="${ COIRegisterjs }"></script>


 <jsp:include page="freelookHeader.jsp"></jsp:include>

<!-- <link href="../css/style.css" rel='stylesheet' type='text/css' />
 -->

<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />



</head>
<body>
 	<section>
		<div class="container h-80">
			<div  class="row d-flex justify-content-center align-items-center h-80">
				<div class="col col-xl-10">
					<div class="card" style="border-radius: 1rem;">
						<div class="row g-0">
							<div class="col-md-6 col-lg-6 d-flex align-items-center">


								<div class="card-body p-4 p-lg-5 text-black">

									<form action="../UploadRegisterFile/uploadFile" name="excel"
										enctype="multipart/form-data" method="Post">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-upload fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Upload</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Upload
											Your Excel Files</h5>

										<div class="form-outline mb-4" >

											<select name="dropdownfiles" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="uploadList" items="${uploadList}">
													<option value="${uploadList}">${uploadList}</option>
												</c:forEach>
											</select> 
											<input type="submit" id="reUpload" class="upload"
												formaction="../register/reUpload" formmethod="get" value="Get Files" style="">
  										</div>

										<div class="form-outline ">

											<input type="file" name="file" id="choose"
												class="file form-control form-control-md " />
	  										<div class="row">
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="submit" class="mybutton2" id="executebtn"
														style="background-color: dodgerblue; margin-left: 5px; margin-top: 45px;"
														formaction="../register/exeQuery" formmethod="get"
														value="Execute Report">
												</div>
											</div>
											<div class="col-md-6 mb-4">
												<input type="submit" id="uplreport" class="mybutton2"
												style="margin-left: 50px; margin-top: 45px;"
												formmethod="post" formmethod="post" value="Upload Report">
											</div>
											
											<div class="col-md-12 mb-6">
													<button id="COIBaseFile" name="COIBaseFile" class="upload"
														formaction="../UploadRegisterFile/uplCOIBaseFile"
														formmethod="post" value="COIBaseFilebtn"
														style="text-align: center;">COI Base File</button>
													 </div>
													 
													 	<div class="col-md-12 mb-6">
													<button id="EpmCallLogFile" name="EpmCallLogFile" class="upload"
														formaction="../UploadRegisterFile/uplEpmCallLogFile"
														formmethod="post" value="EpmCallLogFile"
														style="text-align: center;">EPM CALL LOG File</button>
													 </div>
													 	<div class="col-md-12 mb-6">
													<button id="SamplingStatusConso" name="SamplingStatusConso" class="upload"
														formaction="../UploadRegisterFile/uplSamplingStatusConso"
														formmethod="post" value="SamplingStatusConso"
														style="text-align: center;">Sampling Status Conso File</button>
													 </div>
													 
													 <div class="col-md-12 mb-6">
													<button id="RegisterTOF" name="RegisterTOF" class="upload"
														formaction="../UploadRegisterFile/uplRegisterTOF"
														formmethod="post" value="RegisterTOF"
														style="text-align: center;">Register TOF File</button>
													 </div>
													  <div class="col-md-12 mb-6">
													<button id="RegisterYesData" name="RegisterMIS" class="upload"
														formaction="../UploadRegisterFile/uplRegisterMIS"
														formmethod="post" value="RegisterMIS"
														style="text-align: center;">Register MIS</button>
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

									<form action="../register/exportfile" name="excel"
										enctype="multipart/form-data" method="get">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-download fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Download</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Download
											Your Excel</h5>

										<div class="form-outline" style="margin-bottom: 20px;">

											<select name="registerdropdown" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="downloadlist" items="${downloadlist}">
													<option value="${downloadlist}">${downloadlist}</option>
												</c:forEach>
											</select> <input type="submit" id="reUpload" class="upload"
												formaction="../register/getFile" value="Get Files" style="">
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
 
		</div>
 	</section>

	 

</body>
</html>