<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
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

<link rel="stylesheet" href="../css/Todolist.css">
</head>
 <jsp:include page="freelookHeader.jsp"></jsp:include>

<body>
	<div class="mainborder">
		<div class="nidiv1">
			<div class="panel-heading" id="refont" align="center"
				style="margin-top: -2rem !important;">
				<b>:: Reassign Task ::</b>
			</div>
			<br>
			<form action="../exportfreelook/exportfile" name="excel"
				enctype="multipart/form-data" method="get">


 <div class="row">
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="date" name="startdate" id="form3Example1"
														class="form-control" style="display: none;"/> <label class="form-label" style="display: none;"
														for="form3Example1" style="display: none;">Start Date</label>
												</div>
											</div>
											<div class="col-md-6 mb-4">
												<div class="form-outline">
													<input type="date" name="enddate" class="form-control" style="display: none;" />
													<label class="form-label" style="display:none;" for="form3Example2" >End
														Date </label>
												</div>
											</div>
										</div>
				<div class="row task">
					<div class="col-sm-10 col-md-10">
						<div align="right">
							<label style="margin-left: 100px"><b>Export :</b></label> 
							<select name="freelookdropdown" id="dropdownuser">
								<option>--select--</option>
								<c:forEach var="downloadlist" items="${downloadlist}">
									<option value="${downloadlist}">${downloadlist}</option>
								</c:forEach>
							</select> <br> <br> <label style="margin-left: 100px"></label>
 
					 
					
							<button type="submit" id="reUpload" class="upload"
								formaction="../freelook/getDisFile" value="Get Files"
								style="margin-right: 45px;" formmethod="get">get file</button>

							<button type="submit" formmethod="post"
								class="btn btn-outline-success" id="allocate" name="allocate">Download</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
	<br>
		<div class="nidiv1">
			<div class="panel-group">
				<div class="panel panel-primary">
					<div class="panel-heading" id="refont" align="center">
						<b>Discrepancy Count (${count })</b>
					</div>
					<div class="panel-body">
						<div class="row mainrow">
							<table class="table niya">
								<thead>
									<tr class="clr" align="center">
										<th><b>Serial No.</b></th>
										<th><b>Policy no</b></th>
										<th><b>Call id</b></th>
										<th><b>Status</b></th>
									</tr>
								</thead>
								 	 
								
								  <tbody id="print">
									<c:forEach var="list" items="${ list }">
										<tr align="center" id="myUL">
											<td>${list.getSrno() }</td> 
											<td> <a
												href="/Payoutprocess/freelook/DiscrepancyDE?policyno=${list.getPolicyno()}&callid=${list.getCallid()}">${list.getPolicyno() }</a>
											</td>
											<td>${list.getCallid() }</td>
											<td>${list.getRemark() }</td>
<%-- 											<td>${list.getCallsource() }</td> --%>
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