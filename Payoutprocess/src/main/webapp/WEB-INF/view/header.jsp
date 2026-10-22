<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Home Page</title>
<!-- Bootstrap 5 CDN Links -->
<link rel="stylesheet" href="../css/bootstrap.min.css">
<link rel="stylesheet" href="../css/all.min.css">
<link rel="stylesheet" href="../css/font-awesome.min.css">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css">
<link rel="stylesheet" href="../css/header.css">
<script src="../js/popper.min.js"></script>
<script src="../js/bootstrap.min.js"></script>
<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>
<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfminjs" />
<script src="${ jqueryconfminjs }"></script>
<spring:url value="../js/jquery-ui.min.js" var="jqueryuiminjs" />
<script src="${ jqueryuiminjs }"></script>
<spring:url value="../js/validation.js" var="validationjs" />
<script src="${ validationjs }"></script>
<style type="text/css">
#msg {
	font-style: italic;
	color: green;
	font-size: 25px;
	font-style: bold;

	}
	.main-navbar {
	    margin-left: 0 !important;
	    width: 100%;
	}

	.main-navbar .container {
	    max-width: 100%;
	}

	/* Dropdown alignment */
	.dropdown-mega {
	    position: static;
	}

	.dropdown-mega > .dropdown-menu {
	    left: 0;
	    right: 0;
	    width: 100%;
	    max-width: 100%;
	    box-sizing: border-box;
	}

	/* Co Initiated dropdown content */
	.coi-dropdown-content {
	    margin-left: 0 !important;
	    min-width: 0 !important;
	    width: 100%;
	    box-sizing: border-box;
	}

	.coi-dropdown-content .navbar-nav {
	    display: flex;
	    flex-wrap: wrap;
	    justify-content: space-around;
	    gap: 8px;
	}

	.coi-dropdown-content .nav-item {
	    padding-right: 0 !important;
	}
	
</style>
<script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>
</head>


<body>
	<header>
		<nav class="navbar navbar-expand-lg">
			<div class="container">
				<div align="left">
					<a class="navbar-brand"> <img src="../image/logo.jpg"
						class="img" alt="logo"></a>
				</div>
				<div align="center" class="title">
					<b>Payout Process</b>
				</div>
				<div align="right">
					<i aria-hidden="true"></i> <b>Welcome ${user.empid }</b>
					<div class="collapse navbar-collapse" id="navbar-content">
						<form class="d-flex ms-auto">
							<div class="input-group">
								<a class="nav-link scroll" href="../user/main">
									<button type="button" class="btn btn-outline-primary">&#127969;
										Home</button>
								</a> <a class="nav-link scroll" href="/Payoutprocess/user/Logout">
									<button type="button" class="btn btn-outline-danger">&#128682;
										Logout</button>
								</a>
							</div>
						</form>
					</div>
				</div>
			</div>
		</nav>
	</header>




	<div class="main">
		<nav class="navbar navbar-expand-lg main-navbar">
			<div class="container">
				<button class="navbar-toggler collapsed" type="button"
					data-bs-toggle="collapse" data-bs-target="#navbar-content">
					<i class="fas fa-stream text-black"></i>
				</button>

				<div class="collapse navbar-collapse" id="navbar-content">
					<ul class="navbar-nav mx-auto mb-2 mb-lg-0">


						<!-- 						<li class="nav-item dropdown dropdown-mega position-static"> -->
						<!-- 							<a class="nav-link1 dropdown-toggle" href="#" -->
						<!-- 							data-bs-toggle="dropdown" data-bs-auto-close="outside">&#128183; -->
						<!-- 								<b>Branch</b> -->
						<!-- 						</a> -->

						<!-- 							<div class="dropdown-menu shadow" -->
						<!-- 								style="margin-left: 500px; width: -webkit-fill-available;"> -->
						<!-- 								<div class="border container-fluid"> -->
						<!-- 									<div class="row"> -->
						<!-- 										<div class="col-sm-4 col-md-4"> -->

						<!-- 											<a class="custom" href="../branch/ExportReport" -->
						<!-- 												data-bs-auto-close="outside">Export</a> -->

						<!-- 										</div> -->


						<!-- 									</div> -->
						<!-- 								</div> -->
						<!-- 							</div> -->
						<!-- 						</li> -->

						<li class="nav-item dropdown dropdown-mega position-static">
							<a class="nav-link1 dropdown-toggle" href="#"
							data-bs-toggle="dropdown" data-bs-auto-close="outside">&#128183;
								<b>Co Initiated</b>
						</a>
							<div class="dropdown-menu shadow">
								<div class="mega-content px-md-3">
									<div class="border container-fluid coi-dropdown-content">
										<div class="row">
											<ul class="navbar-nav mx-auto mb-2 mb-lg-0">
												<li class="nav-item" style="padding-right: 10%;"><a
													class="nav-link" href="../basefileprocess/basefile">SB-AM-FR</a>
												</li>
												<li class="nav-item" style="padding-right: 10%;"><a
													class="nav-link" href="../Comapny/coIniPage">Co
														Initiated MIS</a></li>
												<li class="nav-item" style="padding-right: 10%;"><a
													class="nav-link" href="../annuity/annuityPage">Annuity</a>
												</li>
												<li class="nav-item dropdown"><a
													class="nav-link dropdown-toggle" href="#"
													data-bs-toggle="dropdown" data-bs-auto-close="outside">
														Co-Initiated </a>
													<ul class="dropdown-menu">
														<li class="nav-item"><a class="nav-link"
															href="../register/registerPage">Register</a></li>
														<li class="nav-item"><a class="nav-link"
															href="../coiMISProcess/CoiMisPage">New COI MIS</a></li>
														<li class="nav-item"><a class="nav-link"
															href="../CoiClientMerger/CoiClietMergerPage">Client
																Merger</a></li></li>
												<li class="nav-item"><a class="nav-link"
													href="../recon/reconPage">Recon</a></li>
						</li>
						<li class="nav-item"><a class="nav-link"
							href="../autoSampling/autoSamplingPage">Auto Sampling</a></li>
                    </ul>
					</li>

					<li class="nav-item" style="padding-right: 10%;"><a
						class="nav-link" href="../CoiClientMerger/monitoringPage">Application
							Monitoring</a></li>
							
						<li class="nav-item" style="padding-right: 10%;">                                           <!-- added -->
						  <a class="nav-link" href="${pageContext.request.contextPath}/coiTracker/login">COI Tracker</a>
							 </li>
					</ul>
				</div>
			</div>
	</div>
	</div>
	</li>

<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>Assignment Based</b>
	</a>
		<div class="dropdown-menu shadow">
			<div class="mega-content px-md-4">
				<div class="container-fluid">
					<div class="border" style="margin-left: 471px;">
						<div class="row">

							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../SruProcess/SruPage"
									data-bs-auto-close="outside">SRU</a>

							</div>

							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../LoanProcess/LoanPage"
									data-bs-auto-close="outside">Loan</a>

							</div>

	                         <div class="col-sm-3 col-md-3">

								<a class="custom" href="../IncidentProcess/incidentReport"
									data-bs-auto-close="outside">IncidentReport</a>
								
							</div>


						</div>

					</div>
				</div>
			</div>
		</div></li>



	<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>CNC Based</b>
	</a>
		<div class="dropdown-menu shadow" style="margin-left: 500px;">
			<div class="mega-content px-md-4">
				<div class="container-fluid">
					<div class="border">
						<div class="row">

							<div class="col-sm-3 col-md-3">

								<!-- 													<a class="custom" href="../Cheque/Export" -->
								<a class="custom" href="../Cheque/chequePage"
									data-bs-auto-close="outside">Cheque Reprocessing</a>

							</div>

							<div class="col-sm-3 col-md-3">
								<a class="nav-link dropdown-toggle" href="#"
									data-bs-toggle="dropdown" data-bs-auto-close="outside">Co-Initiated</a>
								<div class="dropdown-menu shadow">
									<div class="mega-content px-md-4">
										<div class="container-fluid">
											<div class="border">
												<div class="row">
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">
														<div class="list-group">
															<a class="list-group-item" href="#"><b>Annuity
																	Regular payout </b></a> <a class="list-group-item" href="#"><b>Foreclosure
																	Payout</b></a> <a class="list-group-item" href="#"><b>Survival
																	benefit Payout</b></a> <a class="list-group-item" href="#"><b>Maturity
																	Payout</b></a>
														</div>
													</div>
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">
														<div class="list-gro'up">
															<form action="#" name="excel"
																enctype="multipart/form-data">
																<table>
																	<tr>
																		<td><b><input type="file" name="file"
																				class="subfile" /></b></td>
																		<td class="mytest"><b> <input type="submit"
																				class="subupload" formmethod="post"
																				value="Upload File"></b></td>
																	</tr>
																</table>
															</form>
															<br> <br>
															<div class="mycenter">
																<a href="../Cnc/cnccompanyinitiated">
																	<button class="mybutton2">Download Report</button>
																</a>
															</div>
														</div>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>



							<!-- 												<div class="col-sm-3 col-md-3"> -->
							<!-- 													<a class="nav-link dropdown-toggle" href="#" -->
							<!-- 														data-bs-toggle="dropdown" data-bs-auto-close="outside">SUPW</a> -->
							<!-- 													<div class="dropdown-menu shadow"> -->
							<!-- 														<div class="mega-content px-md-4"> -->
							<!-- 															<div class="container-fluid"> -->
							<!-- 																<div class="border"> -->
							<!-- 																	<div class="row"> -->
							<!-- 																		<div class="col-sm-6 col-md-6"> -->
							<%-- 																			<form action="../supw/Cncsupw" method="post"> --%>
							<!-- 																				<div class="list-group"> -->
							<!-- 																					<a class="list-group-item" href="#"><input -->
							<!-- 																						type="checkbox" id="partialwithdraw" name="supw" -->
							<!-- 																						class="largerCheckbox" value="Partial Withdrawal">&nbsp;&nbsp;<b>Partial -->
							<!-- 																							Withdrawal</b></a> <a class="list-group-item" href="#"><input -->
							<!-- 																						type="checkbox" id="Surrender" name="supw" -->
							<!-- 																						class="largerCheckbox" value="Surrender">&nbsp;&nbsp;<b>Surrender</b></a> -->
							<!-- 																					<a class="list-group-item" href="#"><input -->
							<!-- 																						type="checkbox" id="Surrenderreinstatement" -->
							<!-- 																						name="supw" class="largerCheckbox" -->
							<!-- 																						value="Surrender Reinstatement">&nbsp;&nbsp;<b>Surrender -->
							<!-- 																							Reinstatement</b></a> <a class="list-group-item" href="#"><input -->
							<!-- 																						type="checkbox" id="supwreversal" name="supw" -->
							<!-- 																						class="largerCheckbox" value="SU / PW Reversal">&nbsp;&nbsp;<b>SU -->
							<!-- 																							/ PW Reversal</b></a> -->
							<!-- 																				</div> -->
							<!-- 																				<br> -->
							<!-- 																				<button class="mybutton2">Download Report</button> -->
							<%-- 																			</form> --%>
							<!-- 																		</div> -->
							<!-- 																		<div class="col-sm-6 col-md-6"> -->
							<%-- 																			<form action="../Upload/uploadfile" name="excel" --%>
							<%-- 																				enctype="multipart/form-data"> --%>

							<!-- 																				<div class="list-gro'up"> -->
							<!-- 																					<table> -->
							<!-- 																						<tr> -->
							<!-- 																							<td><b><input type="file" name="file" -->
							<!-- 																									class="subfile" /></b></td> -->
							<!-- 																							<td class="mytest"><b> <input -->
							<!-- 																									type="submit" class="subupload" -->
							<!-- 																									formmethod="post" value="Upload File"></b></td> -->
							<!-- 																						</tr> -->
							<!-- 																					</table> -->
							<!-- 																				</div> -->

							<%-- 																			</form> --%>
							<!-- 																		</div> -->
							<!-- 																	</div> -->
							<!-- 																</div> -->
							<!-- 															</div> -->
							<!-- 														</div> -->
							<!-- 													</div> -->
							<!-- 												</div> -->



							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../tofprocess/tofpage"
									data-bs-auto-close="outside">TOF</a>

							</div>

							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../freelook/freelookpage"
									data-bs-auto-close="outside">FL-CFI</a>

							</div>

							<!-- 												<div class="col-sm-3 col-md-3"> -->
							<!-- 													<a class="nav-link dropdown-toggle" href="#" -->
							<!-- 														data-bs-toggle="dropdown" data-bs-auto-close="outside">FL-CFI</a> -->
							<!-- 													<div class="dropdown-menu shadow"> -->
							<!-- 														<div class="mega-content px-md-4"> -->
							<!-- 															<div class="container-fluid"> -->
							<!-- 																<div class="border"> -->
							<!-- 																	<div class="row"> -->
							<!-- 																		<div class="col-lg-6 col-sm-6 py-4 px-xl-5 px-4"> -->
							<!-- 																			<div class="list-group"> -->
							<!-- 																				<a class="list-group-item" href="#"> <b>Refund -->
							<!-- 																						of premiums</b></a> <a class="list-group-item" href="#"> -->
							<!-- 																					<b>Freelook Refund</b> -->
							<!-- 																				</a> <a class="list-group-item" href="#"> <b>Freelook -->
							<!-- 																						Misselling Refund</b></a> <a class="list-group-item" -->
							<!-- 																					href="#"> <b>Fraud Refund</b></a> <a -->
							<!-- 																					class="list-group-item" href="#"> <b>NPS -->
							<!-- 																						Freelook Refund</b></a> -->
							<!-- 																			</div> -->
							<!-- 																		</div> -->
							<!-- 																		<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4"> -->

							<!-- 																			<div class="list-gro'up"> -->
							<%-- 																				<form action="../Upload/uploadfile" name="excel" --%>
							<%-- 																					enctype="multipart/form-data"> --%>
							<!-- 																					<table> -->
							<!-- 																						<tr> -->
							<!-- 																							<td><b><input type="file" name="file" -->
							<!-- 																									class="subfile" /></b></td> -->
							<!-- 																							<td class="mytest"><b> <input -->
							<!-- 																									type="submit" class="subupload" -->
							<!-- 																									formmethod="post" value="Upload File"></b></td> -->
							<!-- 																						</tr> -->
							<!-- 																					</table> -->
							<%-- 																				</form> --%>
							<!-- 																				<br> <br> -->
							<!-- 																				<div class="mycenter"> -->
							<!-- 																					<a href="../Flcfi/Cncflcfi"> -->
							<!-- 																						<button class="mybutton2">Download Report</button> -->
							<!-- 																					</a> -->
							<!-- 																				</div> -->
							<!-- 																			</div> -->

							<!-- 																		</div> -->
							<!-- 																	</div> -->
							<!-- 																</div> -->
							<!-- 															</div> -->
							<!-- 														</div> -->
							<!-- 													</div> -->
							<!-- 												</div> -->

							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../Nbr/Nbrpage"
									data-bs-auto-close="outside">NBR</a>


								<div class="dropdown-menu shadow">
									<div class="mega-content px-md-4">
										<div class="container-fluid">
											<div class="border">
												<div class="row">
													<div class="col-lg-6 col-sm-6 py-4 px-xl-5 px-4">
														<div class="list-group">
															<a class="list-group-item" href="#"> <b>NPS New
																	Business Refund</b></a> <a class="list-group-item" href="#">
																<b>New Business Refund</b>
															</a>
														</div>
													</div>
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">

														<div class="list-gro'up">
															<form action="../Upload/uploadfile" name="excel"
																enctype="multipart/form-data">
																<table>
																	<tr>
																		<td><b><input type="file" name="file"
																				class="subfile" /></b></td>
																		<td class="mytest"><b> <input type="submit"
																				class="subupload" formmethod="post"
																				value="Upload File"></b></td>
																	</tr>
																</table>
															</form>
															<br> <br>
															<div class="mycenter">
																<a href="../NBR/CncNBR">
																	<button class="mybutton2">Download Report</button>
																</a>
															</div>
														</div>

													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>



							<!-- 												<div class="col-sm-3 col-md-3"> -->
							<!-- 													<a class="nav-link dropdown-toggle" href="#" -->
							<!-- 														data-bs-toggle="dropdown" data-bs-auto-close="outside"> -->
							<!-- 														Group and I-Bank</a> -->
							<!-- 													<div class="dropdown-menu shadow"> -->
							<!-- 														<div class="mega-content px-md-4"> -->
							<!-- 															<div class="container-fluid"> -->
							<!-- 																<div class="border"> -->
							<!-- 																	<div class="row"> -->
							<!-- 																		<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4"> -->
							<!-- 																			<div class="list-group"> -->
							<!-- 																				<a class="list-group-item" href="#"> <b>I-Bank -->
							<!-- 																						Refund of Premiums</b></a> <a class="list-group-item" -->
							<!-- 																					href="#"> <b>Surrender</b></a> <a -->
							<!-- 																					class="list-group-item" href="#"> <b>Excess -->
							<!-- 																						Refunds Pre Issuance</b></a> <a class="list-group-item" -->
							<!-- 																					href="#"> <b>New Business Refund</b></a> -->
							<!-- 																			</div> -->
							<!-- 																		</div> -->
							<!-- 																		<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4"> -->
							<!-- 																			<div class="list-group"> -->
							<!-- 																				<a class="list-group-item" href="#"> <b>Excess -->
							<!-- 																						Refunds post Issuance</b></a> <a class="list-group-item" -->
							<!-- 																					href="#"> <b>Freelook Refund</b></a> <a -->
							<!-- 																					class="list-group-item" href="#"> <b>Group -->
							<!-- 																						New Business Refund</b></a> <a class="list-group-item" -->
							<!-- 																					href="#"> <b>Refund of premiums</b></a> -->
							<!-- 																			</div> -->
							<!-- 																		</div> -->
							<!-- 																		<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4"> -->
							<!-- 																			<div class="list-gro'up"> -->
							<%-- 																				<form action="../Upload/uploadfile" name="excel" --%>
							<%-- 																					enctype="multipart/form-data"> --%>
							<!-- 																					<table> -->
							<!-- 																						<tr> -->
							<!-- 																							<td><b><input type="file" name="file" -->
							<!-- 																									class="subfile" /></b></td> -->
							<!-- 																							<td class="mytest"><b> <input -->
							<!-- 																									type="submit" class="subupload" -->
							<!-- 																									formmethod="post" value="Upload File"></b></td> -->
							<!-- 																						</tr> -->
							<!-- 																					</table> -->
							<%-- 																				</form> --%>
							<!-- 																				<br> <br> -->
							<!-- 																				<div class="mycenter"> -->
							<!-- 																					<a href="../Group_Ibank/CncGroup_Ibank"> -->
							<!-- 																						<button class="mybutton2">Download Report</button> -->
							<!-- 																					</a> -->
							<!-- 																				</div> -->
							<!-- 																			</div> -->

							<!-- 																		</div> -->
							<!-- 																	</div> -->
							<!-- 																</div> -->
							<!-- 															</div> -->
							<!-- 														</div> -->
							<!-- 													</div> -->
							<!-- 												</div> -->



							<div class="col-sm-3 col-md-3">
								<a class="nav-link dropdown-toggle" href="#"
									data-bs-toggle="dropdown" data-bs-auto-close="outside">EX
									Refund</a>
								<div class="dropdown-menu shadow">
									<div class="mega-content px-md-4">
										<div class="container-fluid">
											<div class="border">
												<div class="row">
													<div class="col-lg-6 col-sm-6 py-4 px-xl-5 px-4">
														<div class="list-group">
															<a class="list-group-item" href="#"> <b>Excess
																	Refunds Pre Issuance</b></a> <a class="list-group-item"
																href="#"> <b>Excess Refunds Post Issuance</b></a>
														</div>
													</div>
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">
														<div class="list-gro'up">
															<%-- 																				<form action="../Upload/uploadfile" name="excel" --%>
															<%-- 																					enctype="multipart/form-data"> --%>
															<!-- 																					<table> -->
															<!-- 																						<tr> -->
															<!-- 																							<td><b><input type="file" name="file" -->
															<!-- 																									class="subfile" /></b></td> -->
															<!-- 																							<td class="mytest"><b> <input -->
															<!-- 																									type="submit" class="subupload" -->
															<!-- 																									formmethod="post" value="Upload File"></b></td> -->
															<!-- 																						</tr> -->
															<!-- 																					</table> -->
															<%-- 																				</form> --%>
															<br> <br>
															<!-- 															<div class="mycenter"> -->
															<!-- 		
																<!-- 																					<a href="../ExRefund/CncExRefund"> -->
															<!-- 																						<button class="mybutton2">Download Report</button> -->
															<!-- 																					</a> -->

															<form action="../ExRefundP/exportfile" name="excel"
																enctype="multipart/form-data" method="get">
																<div class="row">
																	<div class="col-md-6 mb-4">
																		<div class="form-outline">
																			<input type="date" name="startdate"
																				id="form3Example1" class="form-control" /> <label
																				class="form-label" for="form3Example1">Start
																				Date</label>
																		</div>
																	</div>
																	<div class="col-md-6 mb-4">
																		<div class="form-outline">
																			<input type="date" name="enddate"
																				class="form-control" /> <label class="form-label"
																				for="form3Example2">End Date </label>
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
																				formaction="../ExRefundP/excuteQuery"
																				formmethod="get" value="Execute Report">
																		</div>
																	</div>
																	<div class="col-md-6 mb-4">
																		<div class="form-outline">
																			<input type="submit" class="mybutton2" style=""
																				name="dropdown" formmethod="post"
																				value="Download Report">
																		</div>
																	</div>

																</div>

															</form>

															<!-- 															</div> -->
														</div>

													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>



							<div class="col-sm-3 col-md-3">
								<a class="nav-link dropdown-toggle" href="#"
									data-bs-toggle="dropdown" data-bs-auto-close="outside">Legal</a>
								<div class="dropdown-menu shadow">
									<div class="mega-content px-md-4">
										<div class="container-fluid">
											<div class="border">
												<div class="row">
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">
														<div class="list-group">
															<a class="list-group-item" href="#"><b>Legal Case</b></a>
														</div>
													</div>
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">
														<div class="list-group">
															<form action="#" name="excel"
																enctype="multipart/form-data">
																<table>
																	<tr>
																		<td><b><input type="file" name="file"
																				class="subfile" /></b></td>
																		<td class="mytest"><b> <input type="submit"
																				class="subupload" formmethod="post"
																				value="Upload File"></b></td>
																	</tr>
																</table>
															</form>
															<br> <br>
															<div class="mycenter">
																<a href="#">
																	<button class="mybutton2">Download Report</button>
																</a>
															</div>
														</div>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>

							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../surrender/surrenderhomepage"
									data-bs-auto-close="outside">Surrender</a>

							</div>







							<div class="col-sm-6 col-md-6">
								<a class="nav-link dropdown-toggle" href="#"
									data-bs-toggle="dropdown" data-bs-auto-close="outside">Others</a>
								<div class="dropdown-menu shadow">
									<div class="mega-content px-md-4">
										<div class="container-fluid">
											<div class="border">
												<div class="row">
													<div class="col-sm-6 col-md-6">
														<form action="../other/Cncother" method="post">
															<div class="list-group">
																<a class="list-group-item" href="#"><input
																	type="checkbox" id="intersetpayout" name="others"
																	class="largerCheckbox" value="Interest Payout">&nbsp;&nbsp;<b>Interest
																		Payout </b></a> <a class="list-group-item" href="#"><input
																	type="checkbox" id="unclaimriskdecline" name="others"
																	class="largerCheckbox" value="Unclaimed Risk Decline">&nbsp;&nbsp;<b>Unclaimed
																		Risk Decline</b></a> <a class="list-group-item" href="#"><input
																	type="checkbox" id="dgpayout" name="others"
																	class="largerCheckbox" value="DG Payout">&nbsp;&nbsp;<b>DG
																		Payout </b></a> <a class="list-group-item"
																	href="/Payoutprocess/datapage/internal?status=internal"><input
																	type="checkbox" id="cheqinternal" name="others"
																	class="largerCheckbox"
																	value="Cheque Reprocessing/Revalidation">&nbsp;&nbsp;<b>Cheque
																		Reprocessing Internal</b></a> <a class="list-group-item"
																	href="#"><input type="checkbox" id="nritds"
																	name="others" class="largerCheckbox" value="NRI TDS">&nbsp;&nbsp;<b>NRI
																		TDS</b></a> <a class="list-group-item" href="#"><input
																	type="checkbox" id="repatletter" name="others"
																	class="largerCheckbox" value="Repat Letter for Payout">&nbsp;&nbsp;<b>Repat
																		Letter for Payout </b> </a>
															</div>
															<br>
															<button class="mybutton2" id="others">Download
																Report</button>
														</form>
													</div>
													<div class="col-sm-6 col-md-6">
														<form action="../Upload/uploadfile" name="excel"
															enctype="multipart/form-data">
															<div class="list-gro'up">
																<table>
																	<tr>
																		<td><b><input type="file" name="file"
																				class="subfile" /></b></td>
																		<td class="mytest"><b> <input type="submit"
																				class="upload" formmethod="post" value="Upload File"></b></td>
																	</tr>
																</table>
															</div>
														</form>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>









							<br> <br>
							<div align="center">

								<h2 class="successmsg">${validationMessage }</h2>
								<h2 class="notsuccessmsg">${notvalidationMessage }</h2>

								<div align="center">
									<form action="../Upload/uploadfilecncbased" name="excel"
										enctype="multipart/form-data">
										Select File: <select name="dropdownfiles" id="centralChoice">
											<option>select</option>
											<option>CNC</option>
											<option>CNC I Bank</option>
											<!-- 																<option>Vendor Bifurcation</option> -->
											<!-- 																<option>LPPS File</option> -->
											<!-- 																<option>Assign By me</option> -->
<!-- 											<option>Hold File</option> -->
											<!-- 																<option>Assign to Finops</option> -->
<!-- 											<option>TOT Cheque</option> -->
<!-- 											<option>TOT Electronic</option> -->
											<option>NewBankMergeList</option>
<!-- 											<option>DisbursalSpoolFile9AM</option> -->
<!-- 											<option>DisbursalSpoolFile4PM</option> -->
<!-- 											<option>DisbursalSpoolFile6PM</option> -->
<!-- 											<option>DisbursalSpoolFile8PM</option> -->
<!-- 											<option>DisbursalTotFile</option> -->
											<option>Aging</option>
											<option>CNCSPC</option>
											<option>Base file</option>



											<!-- 															    <option>NatureOfRefund</option> -->




										</select>



										<table>
											<tr>
												<td><b><input type="file" name="file" class="file"
														id="choose" /></b></td>

												<td><b> <!-- <input type="submit"  name="file" 
        																class="file" /> -->
												</b></td>
												<td class="mytest"><b> <input type="submit"
														id="upload" class="upload" formmethod="post"
														value="Upload File"></b></td>
											</tr>
										</table>
									</form>
<%-- 									<form action="../Upload/uplHdlFile" method="post"> --%>
<!-- 										<button id="holdbtn" name="btnVal" class="upload" -->
<!-- 											value="btnVal">Upload File</button> -->
<%-- 									</form> --%>

									<form action="../Upload/uplcncFile" method="post">
										<button id="cncbtn" name="cncVal" class="upload"
											value="cncVal">Upload File</button>
									</form>
									<form action="../Upload/uplcncSPCFile" method="post">
										<button id="cncspcbtn" name="cncSPCVal" class="upload"
											value="cncSPCVal">Upload File</button>
									</form>

									<form action="../Upload/uplIBankcncFile" method="post">
										<button id="IBankcncbtn" name="IBankcncVal" class="upload"
											value="IBankcncVal">Upload File</button>
									</form>

<%-- 									<form action="../Upload/upltotElectrFile" method="post"> --%>
<!-- 										<button id="totelcbtn" name="eleVal" class="upload" -->
<!-- 											value="eleVal">Upload File</button> -->
<%-- 									</form> --%>

<%-- 									<form action="../Upload/upltotChequeFile" method="post"> --%>
<!-- 										<button id="totcheqbtn" name="cheqVal" class="upload" -->
<!-- 											value="cheqVal">Upload File</button> -->
<%-- 									</form> --%>
<%-- 									<form action="../Upload/upldisSpoolFile" method="post" id="disbtn"> --%>


<!-- 										<button  name="dis9Val" class="upload" -->
<!-- 											value="dis9Val">Upload File</button> -->
											
<!-- 											<select id="disbursalTime" name="spool"> -->
<!-- 											<option value="">--Select--</option> -->
<!-- 											<option value="9AM">9 AM</option> -->
<!-- 										</select> -->
<!-- 									  <input type="date" name="disbursalDate" id="disbursalDate" /> -->


<%-- 									</form> --%>
									
<%-- 									<form action="../Upload/upldisSpool4PmFile" method="post" id="dis4btn"> --%>
<!-- 										<button  name="disVal" class="upload" -->
<!-- 											value="disVal">Upload File</button> -->
											
<!-- 											<select id="disbursalTime" name="spool"> -->
<!-- 											<option value="">--Select--</option> -->
<!-- 											<option value="4PM">4 PM</option> -->
<!-- 										</select> -->
<!-- 									  <input type="date" name="disbursalDate" id="disbursalDate" /> -->
<%-- 									</form> --%>
									
<%-- 									<form action="../Upload/upldisSpool6PmFile" method="post" id="dis6btn"> --%>
<!-- 										<button  name="disVal" class="upload" -->
<!-- 											value="disVal">Upload File</button> -->
											
<!-- 											<select id="disbursalTime" name="spool"> -->
<!-- 											<option value="">--Select--</option> -->
<!-- 											<option value="6PM">6 PM</option> -->
<!-- 										</select> -->
<!-- 									  <input type="date" name="disbursalDate" id="disbursalDate" /> -->
<%-- 									</form> --%>
									
									
<%-- 									<form action="../Upload/upldisSpool8PmFile" method="post" id="dis8btn"  > --%>
<!-- 										<button name="disVal" class="upload" -->
<!-- 											value="disVal">Upload File</button> -->
<!-- 											<select id="disbursalTime" name="spool"> -->
<!-- 											<option value="">--Select--</option> -->
<!-- 											<option value="8PM">8 PM</option> -->
<!-- 											</select> -->
<!--                                   <input type="date" name="disbursalDate" id="disbursalDate" /> -->
											
<%-- 									</form> --%>
									
									
									
<%-- 									<form action="../Upload/upldisTotFile" method="post"> --%>
<!-- 										<button id="distotbtn" name="distotVal" class="upload" -->
<!-- 											value="distotVal">Upload File</button> -->
<%-- 									</form> --%>
									<form action="../Upload/uplBaseFile" method="post">
										<button id="basebtn" name="recbaseVal" class="upload"
											value="recbaseVal">Upload File</button>
									</form>



								</div>

							</div>


						</div>
					</div>
				</div>
			</div>
		</div></li>
	<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>&#8377 1
				Authentication</b>
	</a>
		<div class="dropdown-menu shadow">
			<div class="mega-content px-md-4">
				<div class="border container-fluid" style="margin-left: 479px;">
					<div class="row">

						<div class="col-sm-6 col-md-6">

							<a class="custom"
								href="../reOneAuthentication/RsOneAuthentication"
								data-bs-auto-close="outside">&#8377 1 Authentication</a>

						</div>

						<div class="col-sm-6 col-md-6">

							<a class="custom" href="../reOneAuthentication/RsOneStatus"
								data-bs-auto-close="outside">&#8377 1 Status</a>

						</div>


					</div>
				</div>
			</div>
		</div></li>



	<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>Disbursal</b>
	</a>
		<div class="dropdown-menu shadow">
			<div class="mega-content px-md-4">
				<div class="container-fluid">
					<div class="border" style="margin-left: 474px;">
						<div class="row">



							<div class="col-sm-3 col-md-3">

								<a class="custom" href="../GroupAsia/groupAsiaPage"
									data-bs-auto-close="outside">Group Asia Disbursal</a>

							</div>


							<div class="col-sm-3 col-md-3">
								<a class="nav-link dropdown-toggle" href="#"
									data-bs-toggle="dropdown" data-bs-auto-close="outside">Electronic
									Disbursal</a>
								<div class="dropdown-menu shadow">
									<div class="mega-content px-md-4">
										<div class="container-fluid">
											<div class="border">
												<div class="row" style="margin-left: 500px;">
													<div class="col-lg-4 col-sm-4 py-4 px-xl-5 px-4">


														<div class="list-group">
															<a class="list-group-item"
																href="../disFileUpload/upldisbursalfile"><b>
																	Disbursal </b></a> <a class="list-group-item"
																href="../disFileUpload/seachData"><b>PRN Life
																	Cycle</b></a> <a class="list-group-item"
																href="../disFileUpload/disbursalsk"><b>DisbursalSK</b></a>

														</div>

													</div>

												</div>
											</div>
										</div>
									</div>
								</div>
							</div>





							<div class="col-sm-2 col-md-2">

								<a class="custom" href="../Exfileupload/uplexcepfile"
									data-bs-auto-close="outside">Exception</a>

							</div>


							<div class="col-sm-2 col-md-2">

								<a class="custom" href="#" data-bs-auto-close="outside">Hold</a>

							</div>



							<div class="col-sm-2 col-md-2">

								<a class="custom" href="../Webreversal/getwebreversalPage" data-bs-auto-close="outside">Web
									Refund</a>

							</div>
							
							
														<br> <br>
							<div align="center">

								<h2 class="successmsg">${validationMessage }</h2>
								<h2 class="notsuccessmsg">${notvalidationMessage }</h2>

								<div align="center">
									<form action="../Upload/uploadfilecncbased" name="excel"
										enctype="multipart/form-data">
										Select File: <select name="dropdownfiles" id="disChoice">
											<option>select</option>
                                            <option>Hold File</option>
											<option>TOT Cheque</option>
											<option>TOT Electronic</option>
<!-- 											<option>DisbursalSpoolFile9AM</option> -->
<!-- 											<option>DisbursalSpoolFile4PM</option> -->
<!-- 											<option>DisbursalSpoolFile6PM</option> -->
<!-- 											<option>DisbursalSpoolFile8PM</option> -->
											<option>DisbursalTotFile</option>







										</select>



										<table>
											<tr>
												<td><b><input type="file" name="file" class="file"
														id="choose" /></b></td>

												<td><b> <!-- <input type="submit"  name="file" 
        																class="file" /> -->
												</b></td>
												<td class="mytest"><b> <input type="submit"
														id="upload" class="upload" formmethod="post"
														value="Upload File"></b></td>
											</tr>
										</table>
									</form>
									
									<form action="../Upload/uplHdlFile" method="post">
										<button id="holdbtn" name="btnVal" class="upload"
											value="btnVal">Upload File</button>
									</form>

									<form action="../Upload/upltotElectrFile" method="post">
										<button id="totelcbtn" name="eleVal" class="upload"
											value="eleVal">Upload File</button>
									</form>

									<form action="../Upload/upltotChequeFile" method="post">
										<button id="totcheqbtn" name="cheqVal" class="upload"
											value="cheqVal">Upload File</button>
									</form>
									
									<form action="../Upload/upldisSpoolFile" method="post" id="disbtn">
                                            <button  name="dis9Val" class="upload"
											value="dis9Val">Upload File</button>
											
											<select id="disbursalTime" name="spool">
											<option value="">--Select--</option>
											<option value="9AM">9 AM</option>
										</select>
									  <input type="date" name="disbursalDate" id="disbursalDate" />
                                    </form>
                                    
									
									<form action="../Upload/upldisSpool4PmFile" method="post" id="dis4btn">
										<button  name="disVal" class="upload"
											value="disVal">Upload File</button>
											
											<select id="disbursalTime" name="spool">
											<option value="">--Select--</option>
											<option value="4PM">4 PM</option>
										</select>
									  <input type="date" name="disbursalDate" id="disbursalDate" />
									</form>
									
									
									<form action="../Upload/upldisSpool6PmFile" method="post" id="dis6btn">
										<button  name="disVal" class="upload"
											value="disVal">Upload File</button>
											
											<select id="disbursalTime" name="spool">
											<option value="">--Select--</option>
											<option value="6PM">6 PM</option>
										</select>
									  <input type="date" name="disbursalDate" id="disbursalDate" />
									</form>
									
									
									<form action="../Upload/upldisSpool8PmFile" method="post" id="dis8btn"  >
										<button name="disVal" class="upload"
											value="disVal">Upload File</button>
											<select id="disbursalTime" name="spool">
											<option value="">--Select--</option>
											<option value="8PM">8 PM</option>
											</select>
                                  <input type="date" name="disbursalDate" id="disbursalDate" />
								   </form>
									
									
									
									<form action="../Upload/upldisTotFile" method="post">
										<button id="distotbtn" name="distotVal" class="upload"
											value="distotVal">Upload File</button>
									</form>
						


								</div>

							</div>
						</div>
					</div>
				</div>
			</div>
		</div></li>
		
	<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>Reversal Reprocess </b>
	</a>
		<div class="dropdown-menu shadow">
			<div class="mega-content px-md-4">
				<div class="border container-fluid"
					style="margin-left: 469px; width: fit-content;">
					<div class="row">

						<div class="col-sm-6 col-md-6">

							<a class="custom" href="../Reversal/ReprocessPage"
								data-bs-auto-close="outside">Reversal Reprocess</a>

						</div>
						
									<div class="col-sm-6 col-md-6">

							<a class="custom" href="../COIReversal/COIReprocessPage"
								data-bs-auto-close="outside">COI Reversal Reprocess</a>

						</div>

						<!-- 											<div class="col-sm-6 col-md-6"> -->

						<!-- 												<a class="custom" href="../reOneAuthentication/RsOneStatus" -->
						<!-- 													data-bs-auto-close="outside">&#8377 1 Status</a> -->

						<!-- 											</div> -->


					</div>
				</div>
			</div>
		</div></li>

	<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>MIS</b>
	</a>
		<div class="dropdown-menu shadow">
			<div class="mega-content px-md-4">
				<div class="border container-fluid"
					style="margin-left: 469px; width: fit-content;">
					<div class="row">

<!--						<div class="col-sm-6 col-md-6">-->

<!--							<a class="custom" href="../Finops/FinopsPage"-->
<!--								data-bs-auto-close="outside">Finops Payout MIS</a>-->

<!--						</div>-->
<!--						<div class="col-sm-6 col-md-6">-->

<!--							<a class="custom" href="../PolicyBajar/PBPage"-->
<!--								data-bs-auto-close="outside">Policy Bazar</a>-->


<!--						</div>-->
						
<!--						<div class="col-sm-6 col-md-6">-->

<!--							<a class="custom" href="../Finops/FinopsPage"-->
<!--								data-bs-auto-close="outside">Summary export</a>-->

<!--						</div>-->


<div class="row">

    <div class="col-sm-4 col-md-4">
        <a class="custom" href="../Finops/FinopsPage"
           data-bs-auto-close="outside">
            Finops Payout MIS
        </a>
    </div>

    <div class="col-sm-4 col-md-4">
        <a class="custom" href="../PolicyBajar/PBPage"
           data-bs-auto-close="outside">
            Policy Bazar
        </a>
    </div>

	<div class="col-sm-4 col-md-4">
	    <a class="custom"
	       href="../SummaryExport/SummaryExportPage">
	       Summary Export
	    </a>
	</div>
</div>



						<!-- 											<div class="col-sm-6 col-md-6"> -->

						<!-- 												<a class="custom" href="../reOneAuthentication/RsOneStatus" -->
						<!-- 													data-bs-auto-close="outside">&#8377 1 Status</a> -->

						<!-- 											</div> -->


					</div>
				</div>
			</div>
		</div></li>

	<li class="nav-item dropdown dropdown-mega position-static"><a
		class="nav-link1 dropdown-toggle" href="#" data-bs-toggle="dropdown"
		data-bs-auto-close="outside">&#128183; <b>Recon</b>
	</a>
		<div class="dropdown-menu shadow">
			<div class="mega-content px-md-4">
				<div class="border container-fluid"
					style="margin-left: 469px; width: fit-content;">
					<div class="row">

						<div class="col-sm-6 col-md-6">

							<a class="custom" href="../BankRej/RcPage"
								data-bs-auto-close="outside">Bank Rejection Recon MIS</a>

						</div>
						<!-- 											<div class="col-sm-6 col-md-6"> -->

						<!-- 												<a class="custom" href="../PolicyBajar/PBPage" -->
						<!-- 													data-bs-auto-close="outside">Policy Bazar</a> -->


						<!-- 											</div> -->

						<!-- 											<div class="col-sm-6 col-md-6"> -->

						<!-- 												<a class="custom" href="../reOneAuthentication/RsOneStatus" -->
						<!-- 													data-bs-auto-close="outside">&#8377 1 Status</a> -->

						<!-- 											</div> -->


					</div>
				</div>
			</div>
		</div></li>	
	</ul>
	</div>
	</div>
	</nav>
	</div>

	<section class="my-5"></section>



</body>
</html>