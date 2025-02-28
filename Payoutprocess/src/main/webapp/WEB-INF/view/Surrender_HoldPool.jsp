<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Surrender Hold Pool</title>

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

<spring:url value="../js/surrender.js" var="dejs" />
<script src="${ dejs }"></script>


<link rel="stylesheet" href="../css/Todolist.css">
</head>
<jsp:include page="onlyheader.jsp"></jsp:include>
<body>
	<div class="mainborder">
		<div class="nidiv1">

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

			<br>

			<div class="nidiv1">
				<div class="panel-heading" id="refont" align="center"
					style="margin-top: -2rem !important;">
					<b>:: Reassign Task ::</b>
				</div>
				<br>
				<form action="#" method="post">
					<div class="row task">



						<div class="col-sm-6 col-md-6" style="text-align: center;">
							<label><b>Policy No :</b></label> <input type="text"
								name="policyno" id="policyno">
							<button type="submit"
								formaction="../surrender/searchHoldCase" name="search">Search</button>
							<br> <br>
							<div align="center">
								<button type="submit"
									formaction="../surrender/surrenderhomepage" name="back"
									style="margin-right: 45px;" formmethod="get">Surrender
									Home</button>

							</div>
						</div>

						<div class="col-sm-6 col-md-6" style="text-align: center;">
							<div>
								<label style="margin-left: 100px"><b>Export :</b></label> <select
									name="surrenderdropdown" id="dropdownfiles">
									<option>--select--</option>
									<c:forEach var="downloadlist" items="${downloadlist}">
										<option value="${downloadlist}">${downloadlist}</option>
									</c:forEach>
								</select> 
								
								<button type="submit" formaction="../surrender/searchHold"
									name="search1">Search</button>
								<br> <br> <label style="margin-left: 100px"></label>

								<button type="submit" id="reUpload" class="upload"
									formaction="../surrender/HoldFile" value="Get Files"
									style="margin-right: 45px;" formmethod="get">get file</button>


								<input type="hidden" name="startdate" id="form3Example1"
									class="form-control" /> <input type="hidden" name="enddate"
									class="form-control" />



								<button type="submit" formmethod="post"
									formaction="../exportsurrender/exportfile"
									class="btn btn-outline-success" id="allocate" name="allocate">Download</button>
							</div>
						</div>
					</div>
				</form>
			</div>
			<div class="nidiv1">
				<div class="panel-group">
					<div class="panel panel-primary">
						<div class="panel-heading" id="refont" align="center">
							<b>Count (${count })</b>
						</div>
						<div class="panel-body">
							<div class="row mainrow">
								<table class="table niya">
									<thead>
										<tr class="clr" align="center">
											<th><b>Serial No.</b></th>
											<th><b>Policy no</b></th>
											<th><b>Call id</b></th>
											<th><b>Remark</b></th>
											<th><b>Hold Reason</b></th>
											<th><b>Aging</b></th>

										</tr>
									</thead>



									<tbody id="print">
										<c:forEach var="list" items="${ list }">
											<tr align="center" id="myUL">
												<td>${list.getSrno() }</td>
												<td><a
													href="/Payoutprocess/surrender/fetchResolvedData?policyno=${list.getPolicyno()}&callid=${list.getCallid()}">${list.getPolicyno() }</a>
												</td>
												<td>${list.getCallid() }</td>
												<td>${list.getCurrentStatus() }</td>

												<td id="subtype"
													style="text-align: left; padding-left: 13px; width: 300px;">${list.getSubtype()}</td>
												<td class="ageingValue" data-ageing="${list.getAgeing()}">${list.getAgeing()}</td>
												<%-- 												<td>${list.getAgeing()}</td> --%>

											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
</body>
</html>