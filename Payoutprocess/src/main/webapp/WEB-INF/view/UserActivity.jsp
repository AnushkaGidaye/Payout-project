<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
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

<spring:url value="../css/activityMonitor.css" var="activityMonitorcss" />
<link rel="stylesheet" href="${ activityMonitorcss }">


<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">
<jsp:include page="freelookHeader.jsp"></jsp:include>

<!-- <link href="../css/style.css" rel='stylesheet' type='text/css' />
 -->
<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />


<!-- <link -->
<!-- 	href="https://demo.dashboardpack.com/architectui-html-free/main.css" -->
<!-- 	rel="stylesheet"> -->
</head>
<body>
	<div
		class="app-container app-theme-white body-tabs-shadow fixed-sidebar fixed-header">
		<div class="app-main">
			<div class="app-main__outer" style="padding-left: 0px;">
				<div class="app-main__inner">
					<div class="row">
						<div class="col-md-6 col-xl-4">
							<div class="card mb-3 widget-content bg-midnight-bloom">
								<div class="widget-content-wrapper text-white">
									<div class="widget-content-left">
										<div class="widget-heading">Total Orders</div>
										<div class="widget-subheading">Last year expenses</div>
									</div>
									<div class="widget-content-right">
										<div class="widget-numbers text-white">
											<span>1896</span>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-xl-4">
							<div class="card mb-3 widget-content bg-arielle-smile">
								<div class="widget-content-wrapper text-white">
									<div class="widget-content-left">
										<div class="widget-heading">Clients</div>
										<div class="widget-subheading">Total Clients Profit</div>
									</div>
									<div class="widget-content-right">
										<div class="widget-numbers text-white">
											<span>$ 568</span>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-xl-4">
							<div class="card mb-3 widget-content bg-grow-early">
								<div class="widget-content-wrapper text-white">
									<div class="widget-content-left">
										<div class="widget-heading">Followers</div>
										<div class="widget-subheading">People Interested</div>
									</div>
									<div class="widget-content-right">
										<div class="widget-numbers text-white">
											<span>46%</span>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="d-xl-none d-lg-block col-md-6 col-xl-4">
							<div class="card mb-3 widget-content bg-premium-dark">
								<div class="widget-content-wrapper text-white">
									<div class="widget-content-left">
										<div class="widget-heading">Products Sold</div>
										<div class="widget-subheading">Revenue streams</div>
									</div>
									<div class="widget-content-right">
										<div class="widget-numbers text-warning">
											<span>$14M</span>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-md-6 col-xl-4">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Total Orders</div>
											<div class="widget-subheading">Last year expenses</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-success">1896</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-xl-4">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Products Sold</div>
											<div class="widget-subheading">Revenue streams</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-warning">$3M</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-6 col-xl-4">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Followers</div>
											<div class="widget-subheading">People Interested</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-danger">45,9%</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="d-xl-none d-lg-block col-md-6 col-xl-4">
							<div class="card mb-3 widget-content">
								<div class="widget-content-outer">
									<div class="widget-content-wrapper">
										<div class="widget-content-left">
											<div class="widget-heading">Income</div>
											<div class="widget-subheading">Expected totals</div>
										</div>
										<div class="widget-content-right">
											<div class="widget-numbers text-focus">$147</div>
										</div>
									</div>
									<div class="widget-progress-wrapper">
										<div
											class="progress-bar-sm progress-bar-animated-alt progress">
											<div class="progress-bar bg-info" role="progressbar"
												aria-valuenow="54" aria-valuemin="0" aria-valuemax="100"
												style="width: 54%;"></div>
										</div>
										<div class="progress-sub-label">
											<div class="sub-label-left">Expenses</div>
											<div class="sub-label-right">100%</div>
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
												<th class="text-center">#</th>
												<th>Name</th>
												<th class="text-center">City</th>
												<th class="text-center">Status</th>
												<th class="text-center">Actions</th>
											</tr>
										</thead>
										<tbody>
											<tr>
												<td class="text-center text-muted">#345</td>
												<td>
													<div class="widget-content p-0">
														<div class="widget-content-wrapper">
															<div class="widget-content-left mr-3">
																<div class="widget-content-left">
																	<img width="40" class="rounded-circle"
																		src="assets/images/avatars/4.jpg" alt="">
																</div>
															</div>
															<div class="widget-content-left flex2">
																<div class="widget-heading">John Doe</div>
																<div class="widget-subheading opacity-7">Web
																	Developer</div>
															</div>
														</div>
													</div>
												</td>
												<td class="text-center">Madrid</td>
												<td class="text-center">
													<div class="badge badge-warning">Pending</div>
												</td>
												<td class="text-center">
													<button type="button" id="PopoverCustomT-1"
														class="btn btn-primary btn-sm">Details</button>
												</td>
											</tr>
											<tr>
												<td class="text-center text-muted">#347</td>
												<td>
													<div class="widget-content p-0">
														<div class="widget-content-wrapper">
															<div class="widget-content-left mr-3">
																<div class="widget-content-left">
																	<img width="40" class="rounded-circle"
																		src="assets/images/avatars/3.jpg" alt="">
																</div>
															</div>
															<div class="widget-content-left flex2">
																<div class="widget-heading">Ruben Tillman</div>
																<div class="widget-subheading opacity-7">Etiam sit
																	amet orci eget</div>
															</div>
														</div>
													</div>
												</td>
												<td class="text-center">Berlin</td>
												<td class="text-center">
													<div class="badge badge-success">Completed</div>
												</td>
												<td class="text-center">
													<button type="button" id="PopoverCustomT-2"
														class="btn btn-primary btn-sm">Details</button>
												</td>
											</tr>
											<tr>
												<td class="text-center text-muted">#321</td>
												<td>
													<div class="widget-content p-0">
														<div class="widget-content-wrapper">
															<div class="widget-content-left mr-3">
																<div class="widget-content-left">
																	<img width="40" class="rounded-circle"
																		src="assets/images/avatars/2.jpg" alt="">
																</div>
															</div>
															<div class="widget-content-left flex2">
																<div class="widget-heading">Elliot Huber</div>
																<div class="widget-subheading opacity-7">Lorem
																	ipsum dolor sic</div>
															</div>
														</div>
													</div>
												</td>
												<td class="text-center">London</td>
												<td class="text-center">
													<div class="badge badge-danger">In Progress</div>
												</td>
												<td class="text-center">
													<button type="button" id="PopoverCustomT-3"
														class="btn btn-primary btn-sm">Details</button>
												</td>
											</tr>
											<tr>
												<td class="text-center text-muted">#55</td>
												<td>
													<div class="widget-content p-0">
														<div class="widget-content-wrapper">
															<div class="widget-content-left mr-3">
																<div class="widget-content-left">
																	<img width="40" class="rounded-circle"
																		src="assets/images/avatars/1.jpg" alt="">
																</div>
															</div>
															<div class="widget-content-left flex2">
																<div class="widget-heading">Vinnie Wagstaff</div>
																<div class="widget-subheading opacity-7">UI
																	Designer</div>
															</div>
														</div>
													</div>
												</td>
												<td class="text-center">Amsterdam</td>
												<td class="text-center">
													<div class="badge badge-info">On Hold</div>
												</td>
												<td class="text-center">
													<button type="button" id="PopoverCustomT-4"
														class="btn btn-primary btn-sm">Details</button>
												</td>
											</tr>
										</tbody>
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
											<div class="text-muted opacity-6">Income Target</div>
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
											<div class="text-muted opacity-6">Expenses Target</div>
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
											<div class="text-muted opacity-6">Spendings Target</div>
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
												<div class="widget-numbers mt-0 fsize-3 text-info">89%</div>
											</div>
											<div class="widget-content-right w-100">
												<div class="progress-bar-xs progress">
													<div class="progress-bar bg-info" role="progressbar"
														aria-valuenow="89" aria-valuemin="0" aria-valuemax="100"
														style="width: 89%;"></div>
												</div>
											</div>
										</div>
										<div class="widget-content-left fsize-1">
											<div class="text-muted opacity-6">Totals Target</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

			</div>
			<script src="http://maps.google.com/maps/api/js?sensor=true"></script>
		</div>
	</div>
	<script type="text/javascript"
		src="https://demo.dashboardpack.com/architectui-html-free/assets/scripts/main.js"></script>
</body>
</html>
