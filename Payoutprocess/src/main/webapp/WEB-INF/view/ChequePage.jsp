<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Cheque Processing</title>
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

<spring:url value="../js/RepatDE.js" var="repatDEjs" />
<script src="${ repatDEjs }"></script>

<jsp:include page="onlyheader.jsp"></jsp:include>
<!-- <link href="../css/style.css" rel='stylesheet' type='text/css' /> -->

<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />

</head>
<body>





	<div class="navigationn" id="left">
		<ul>
		    <li><a href="../Cheque/allocate"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">Allocation</span>
			</a></li>
			<li><a href="../Cheque/ChequeCases"> <span class="icon">&#128187;</span> <span class="title" id="lef">Data
						Entry</span>
			</a></li>
			<li><a href="../Cheque/dataEntryReserve"> <span class="icon">&#128187;</span> <span class="title" id="lef">Data
						Entry Reserve</span>
			</a></li>

<!-- 			<li><a href="#"> <span class="icon"><i -->
<!-- 						class="fa-solid fa-rupee-sign"></i></span> <span class="title" id="lef">1rs -->
<!-- 						Authentication</span> -->
<!-- 			</a></li> -->


<!--             <li><a href="../Cheque/chequeOneRsPull"> <span class="icon"><i -->
<!-- 						class="fa-solid fa-rupee-sign"></i></span> <span class="title" id="lef">1rs -->
<!-- 						Authentication</span> -->
<!-- 			</a></li> -->
<!-- 			<li><a href="../Cheque/NeedToCheck"> <span -->
<!-- 					class="icon"><i class="fa-solid fa-check-circle" style="color: red;"></i></span> <span -->
<!-- 					class="title" id="lef">Need To Check Cases</span> -->
<!-- 			</a></li> -->
<!-- 			<li><a href="../Cheque/PartialCheck"> <span -->
<!-- 					class="icon"><i class="fa-solid fa-check-circle"></i></span> <span -->
<!-- 					class="title" id="lef">Partial Check Cases</span> -->
<!-- 			</a></li>  -->
			<li><a href="../Cheque/ChequeDiscrp"> <span class="icon">&#129534;</span> <span class="title"
					id="lef">Discrepancy Cases</span>
			</a></li>
			<li><a href="../Cheque/ChequeAssigneeResolve"> <span class="icon">&#xf170;</span> 
			<span class="title" id="lef">Assignment Resolved</span> 
			</a></li>
			<li><a href="../Cheque/chequePrnPull"> <span class="icon">&#128188;</span> <span class="title"
					id="lef">PRN Pullout</span>
			</a></li>
			<li><a href="../Cheque/ChequeReconcile"> <span class="icon">&#128179;</span> <span class="title"
					id="lef">Cheque Reconciled</span>
			</a></li>
			<li><a href="../Cheque/chequeMWPAPull"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">MWPA Checking</span>
			</a></li>
				<li><a href="../Cheque/repatPull"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">Repat Pullout</span>
			</a></li>
					<li><a href="../Cheque/cheqMultiTransPull"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">Multiple  Transaction </span>
			</a></li>
			<li><a href="../Cheque/cheqTotReversalPull"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">TOT Reversal Pool</span>
			</a></li>
			<li><a href="../Cheque/cheqUnclaimCasesPull"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">Unclaim Cases</span>
			</a></li>
				<li><a href="../Cheque/searchSubmPol"> <span class="icon">&#128203;</span> <span class="title"
					id="lef">Search Cases</span>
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

									<form action="../UploadChequeFile/uploadFile" name="excel"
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
												formaction="../Cheque/chequePage" value="Get Files"  style="">

										</div>

										<div class="form-outline ">

											<input type="file" name="file"  id="choose"
												class="file form-control form-control-md " /> <input
												type="submit" class="mybutton2"
												style="margin-left: 100px; margin-top: 45px;"
												formmethod="post"  id="upload" formmethod="post" value="Upload Report">
										</div>


										<h4 class="successmsg">${validationMessage }</h4>
										<h4 class="notsuccessmsg">${notvalidationMessage }</h4>



									</form>
									
		                                            	<form action="../UploadChequeFile/uplChequeDisbursal" method="post">
															<button id="cheqdisbtn" name="cheqdis" class="upload"
																value="cheqdis">Upload File</button>
														</form>

								</div>





							</div>
							<div class="col-md-6 col-lg-6 d-flex align-items-center">
								<div class="card-body p-4 p-lg-5 text-black">

									<form action="../exportcheque/exportfile" name="excel"
										enctype="multipart/form-data" method="get">

										<div class="d-flex align-items-center mb-3 pb-1">
											<i class="fas fa-download fa-2x me-3" style="color: #ff6219;"></i>
											<span class="h1 fw-bold mb-0">Download</span>
										</div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Download
											Your Excel</h5>

										<div class="form-outline" style="margin-bottom: 20px;">

											<select name="chequeddropdown" id="dropdownfiles"
												class="selectpicker show-menu-arrow form-control form-control-md ">

												<option>--------select--------</option>
												<c:forEach var="downloadfile" items="${downloadfile}">
													<option value="${downloadfile}">${downloadfile}</option>
												</c:forEach>
											</select> <input type="submit" id="reUpload" class="upload"
												formaction="../Cheque/exportfile" value="Get Files" style="">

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


										<!--                  <input type="submit" class="mybutton2" -->
										<!-- 						style="margin-left: 160px" formmethod="post" -->
										<!-- 						value="Download Report"> -->

										<div class="row">
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="submit" class="mybutton2"
														style="background-color: dodgerblue; margin-left: 20px;"
														formaction="../Cheque/excuteQuery" formmethod="get"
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

</body>
</html>