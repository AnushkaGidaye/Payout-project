<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>


<!doctype html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.3.0/css/all.min.css">

<meta charset="ISO-8859-1">
<title>Client Merger Activity</title>
<meta name="description"
	content="This is an example dashboard created using build-in elements and components.">
<meta name="msapplication-tap-highlight" content="no">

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

<%-- <spring:url value="../css/activityMonitor.css" var="activityMonitorcss" /> --%>
<%-- <link rel="stylesheet" href="${ activityMonitorcss }"> --%>

<style>
@keyframes fadeIn {
    0% { opacity: 0; transform: translateY(-20px); }
    100% { opacity: 1; transform: translateY(0); }
}
</style>

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">
<jsp:include page="freelookHeader.jsp"></jsp:include>

<!-- <link href="../css/style.css" rel='stylesheet' type='text/css' />
 -->
<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />


<link
	href="https://demo.dashboardpack.com/architectui-html-free/main.css"
	rel="stylesheet">
</head>
<body>
	<div
		class="app-container app-theme-white body-tabs-shadow fixed-sidebar fixed-header">
		<div class="app-main" style="padding-top: 0px;">
			<div class="app-main__outer" style="padding-left: 0px;">
				<p
					style="text-align: center; font-size: 50px; color: darkgoldenrod; font-weight: bold; text-shadow: 2px 2px 5px rgba(0, 0, 0, 0.3); animation: fadeIn 2s ease-in-out;">
					Application Usage Tracking System</p>
					
					 
				<div class="app-main__inner">
				        <c:forEach var="entry" items="${countMap}">
				        <c:set var="trackingKeys" value="T180,T30,T04,T01" />
				        
				        <c:forEach var="key" items="${fn:split(trackingKeys, ',')}">
				        
				<div class="row">
				
				        
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">T180 Total Count:</div>
											<br>
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-success">${entry.key}</div>
											<div class="widget-numbers text-success">${entry.value}</div>
										</div>
										 
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">T130 Total Count:</div>
											<br>
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
										<!-- 	<div class="widget-numbers text-success">938</div>
											<div class="widget-numbers text-success">40</div> -->

												<div class="widget-numbers text-success">${entry.key}</div>
												<div class="widget-numbers text-success">${entry.value}</div>

											</div>
 									</div>
								</div>
							</div>
						</div>
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">T04 Total Count:</div>
											<br>
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
<!-- 											<div class="widget-numbers text-success">583</div> -->
<!-- 											<div class="widget-numbers text-success">55</div> -->
											<div class="widget-numbers text-success">${entry.key}</div>
											<div class="widget-numbers text-success">${entry.value}</div>


										</div>
 									</div>
								</div>
							</div>
						</div>
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">T01 Total Count:</div>
											<br>
											
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
<!-- 											<div class="widget-numbers text-success">948</div> -->
<!-- 											<div class="widget-numbers text-success">43</div> -->
											<div class="widget-numbers text-success">${entry.key}</div>
											<div class="widget-numbers text-success">${entry.value}</div>

										</div>
 									</div>
								</div>
							</div>
						</div>

					</div>
					<div class="row">
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Register MIS:</div>
											<br>
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-success">17432</div>
											<div class="widget-numbers text-success">17432</div>
										</div>
 									</div>
								</div>
							</div>
						</div>
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">COI MIS</div>
											<br>
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-success">5302</div>
											<div class="widget-numbers text-success">5302</div>
										</div>
 									</div>
								</div>
							</div>
						</div>
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Client Merger</div>
											<br>
											
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-success">16732</div>
											<div class="widget-numbers text-success">358</div>
										</div>
 									</div>
								</div>
							</div>
						</div>
						<div class="col-md-4 col-xl-3">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Recon:</div>
											<br>
											<div class="widget-subheading">Total work done today</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-danger">0</div>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>
					
					<div class="row">
						<div class="col-md-6 col-lg-3">
							<div
								class="card-shadow-danger mb-3 widget-chart widget-chart2 text-left card">
								<div class="widget-content">
									<div class="widget-content-outer">
										<div class="widget-content-wrapper">
											<div class="widget-content-left pr-2 fsize-1">
												<div class="widget-numbers mt-0 fsize-3 text-danger">71%</div>
											</div>
											<div class="widget-content-right w-100">
												<div class="progress-bar-xs progress">
													<div class="progress-bar bg-danger" role="progressbar"
														aria-valuenow="71" aria-valuemin="0" aria-valuemax="100"
														style="width: 71%;"></div>
												</div>
											</div>
										</div>
										<div class="widget-content-left fsize-1">
											<div class="text-muted opacity-6">File Upload In Client Merger</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-lg-3">
							<div
								class="card-shadow-success mb-3 widget-chart widget-chart2 text-left card">
								<div class="widget-content">
									<div class="widget-content-outer">
										<div class="widget-content-wrapper">
											<div class="widget-content-left pr-2 fsize-1">
												<div class="widget-numbers mt-0 fsize-3 text-success">54%</div>
											</div>
											<div class="widget-content-right w-100">
												<div class="progress-bar-xs progress">
													<div class="progress-bar bg-success" role="progressbar"
														aria-valuenow="54" aria-valuemin="0" aria-valuemax="100"
														style="width: 54%;"></div>
												</div>
											</div>
										</div>
										<div class="widget-content-left fsize-1">
											<div class="text-muted opacity-6">File Upload In Register</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-lg-3">
							<div
								class="card-shadow-warning mb-3 widget-chart widget-chart2 text-left card">
								<div class="widget-content">
									<div class="widget-content-outer">
										<div class="widget-content-wrapper">
											<div class="widget-content-left pr-2 fsize-1">
												<div class="widget-numbers mt-0 fsize-3 text-warning">32%</div>
											</div>
											<div class="widget-content-right w-100">
												<div class="progress-bar-xs progress">
													<div class="progress-bar bg-warning" role="progressbar"
														aria-valuenow="32" aria-valuemin="0" aria-valuemax="100"
														style="width: 32%;"></div>
												</div>
											</div>
										</div>
										<div class="widget-content-left fsize-1">
											<div class="text-muted opacity-6">File Upload In COI MIS</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-lg-3">
							<div
								class="card-shadow-info mb-3 widget-chart widget-chart2 text-left card">
								<div class="widget-content">
									<div class="widget-content-outer">
										<div class="widget-content-wrapper">
											<div class="widget-content-left pr-2 fsize-1">
												<div class="widget-numbers mt-0 fsize-3 text-info">20%</div>
											</div>
											<div class="widget-content-right w-100">
												<div class="progress-bar-xs progress">
													<div class="progress-bar bg-info" role="progressbar"
														aria-valuenow="20" aria-valuemin="0" aria-valuemax="100"
														style="width: 20%;"></div>
												</div>
											</div>
										</div>
										<div class="widget-content-left fsize-1">
											<div class="text-muted opacity-6">File Upload In Recon</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
					
					<div class="row">
						<div class="col-md-12">
							<div class="main-card mb-3 card">
								<div class="card-header">
									Active Users
									<div class="btn-actions-pane-right">
										<div role="group" class="btn-group-sm btn-group">
											<button class="active btn btn-focus">Last Week</button>
											<button class="btn btn-focus">All Month</button>
										</div>
									</div>
								</div>
								<div class="table-responsive">
									<table
										class="align-middle mb-0 table table-borderless table-striped table-hover">
										<thead>
											<tr>
												<th class="text-center">Sr No</th>
												<th>Name</th>
												<th class="text-center">Team</th>
												<th class="text-center">Process</th>
												<th class="text-center">Count</th>
											</tr>
										</thead>
<!-- 										<tbody> -->
<!-- 											<tr> -->
<!-- 												<td class="text-center text-muted">#345</td> -->
<!-- 												<td> -->
<!-- 													<div class="widget-content p-0"> -->
<!-- 														<div class="widget-content-wrapper"> -->
<!-- 															<div class="widget-content-left mr-3"> -->
<!-- 																<div class="widget-content-left"> -->
<!-- 																	<img width="40" class="rounded-circle" -->
<!-- 																		src="assets/images/avatars/4.jpg" alt=""> -->
<!-- 																</div> -->
<!-- 															</div> -->
<!-- 															<div class="widget-content-left flex2"> -->
<!-- 																<div class="widget-heading">John Doe</div> -->
<!-- 																<div class="widget-subheading opacity-7">Web -->
<!-- 																	Developer</div> -->
<!-- 															</div> -->
<!-- 														</div> -->
<!-- 													</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center">Madrid</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<div class="badge badge-warning">Pending</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<button type="button" id="PopoverCustomT-1" -->
<!-- 														class="btn btn-primary btn-sm">Details</button> -->
<!-- 												</td> -->
<!-- 											</tr> -->
<!-- 											<tr> -->
<!-- 												<td class="text-center text-muted">#347</td> -->
<!-- 												<td> -->
<!-- 													<div class="widget-content p-0"> -->
<!-- 														<div class="widget-content-wrapper"> -->
<!-- 															<div class="widget-content-left mr-3"> -->
<!-- 																<div class="widget-content-left"> -->
<!-- 																	<img width="40" class="rounded-circle" -->
<!-- 																		src="assets/images/avatars/3.jpg" alt=""> -->
<!-- 																</div> -->
<!-- 															</div> -->
<!-- 															<div class="widget-content-left flex2"> -->
<!-- 																<div class="widget-heading">Ruben Tillman</div> -->
<!-- 																<div class="widget-subheading opacity-7">Etiam sit -->
<!-- 																	amet orci eget</div> -->
<!-- 															</div> -->
<!-- 														</div> -->
<!-- 													</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center">Berlin</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<div class="badge badge-success">Completed</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<button type="button" id="PopoverCustomT-2" -->
<!-- 														class="btn btn-primary btn-sm">Details</button> -->
<!-- 												</td> -->
<!-- 											</tr> -->
<!-- 											<tr> -->
<!-- 												<td class="text-center text-muted">#321</td> -->
<!-- 												<td> -->
<!-- 													<div class="widget-content p-0"> -->
<!-- 														<div class="widget-content-wrapper"> -->
<!-- 															<div class="widget-content-left mr-3"> -->
<!-- 																<div class="widget-content-left"> -->
<!-- 																	<img width="40" class="rounded-circle" -->
<!-- 																		src="assets/images/avatars/2.jpg" alt=""> -->
<!-- 																</div> -->
<!-- 															</div> -->
<!-- 															<div class="widget-content-left flex2"> -->
<!-- 																<div class="widget-heading">Elliot Huber</div> -->
<!-- 																<div class="widget-subheading opacity-7">Lorem -->
<!-- 																	ipsum dolor sic</div> -->
<!-- 															</div> -->
<!-- 														</div> -->
<!-- 													</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center">London</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<div class="badge badge-danger">In Progress</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<button type="button" id="PopoverCustomT-3" -->
<!-- 														class="btn btn-primary btn-sm">Details</button> -->
<!-- 												</td> -->
<!-- 											</tr> -->
<!-- 											<tr> -->
<!-- 												<td class="text-center text-muted">#55</td> -->
<!-- 												<td> -->
<!-- 													<div class="widget-content p-0"> -->
<!-- 														<div class="widget-content-wrapper"> -->
<!-- 															<div class="widget-content-left mr-3"> -->
<!-- 																<div class="widget-content-left"> -->
<!-- 																	<img width="40" class="rounded-circle" -->
<!-- 																		src="assets/images/avatars/1.jpg" alt=""> -->
<!-- 																</div> -->
<!-- 															</div> -->
<!-- 															<div class="widget-content-left flex2"> -->
<!-- 																<div class="widget-heading">Vinnie Wagstaff</div> -->
<!-- 																<div class="widget-subheading opacity-7">UI -->
<!-- 																	Designer</div> -->
<!-- 															</div> -->
<!-- 														</div> -->
<!-- 													</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center">Amsterdam</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<div class="badge badge-info">On Hold</div> -->
<!-- 												</td> -->
<!-- 												<td class="text-center"> -->
<!-- 													<button type="button" id="PopoverCustomT-4" -->
<!-- 														class="btn btn-primary btn-sm">Details</button> -->
<!-- 												</td> -->
<!-- 											</tr> -->
<!-- 										</tbody> -->
									</table>
								</div>
								<div class="d-block text-center card-footer">
									<button
										class="mr-2 btn-icon btn-icon-only btn btn-outline-danger">
										<i class="pe-7s-trash btn-icon-wrapper"> </i>
									</button>
									<button class="btn-wide btn btn-success">Save</button>
								</div>
							</div>
						</div>
					</div>
					</c:forEach>
					</c:forEach>
					
				</div>

			</div>
			<script src="http://maps.google.com/maps/api/js?sensor=true"></script>
		</div>
	</div>
	<script type="text/javascript"
		src="https://demo.dashboardpack.com/architectui-html-free/assets/scripts/main.js"></script>
</body>
</html>
