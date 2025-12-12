<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Tof Cases</title>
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
<link rel="stylesheet" href="../css/dataentry.css">
<link rel="stylesheet" href="../css/todolist.css">

<spring:url value="../js/Tof.js" var="tofjs" />
<script src="${ tofjs }"></script>
</head>
<body>



	<div class="mainborder">
		<form action="#" method="post">
			<div class="panel-body" id="border">
				<div class="panel-mainheading" id="refont" align="center">
					<b>TOF Manager Queue  Cases Search Filter</b>
				</div>
				<div class="row scriteria" id="content">
					<div class="col-sm-4 col-md-4">
						<table class="tablerowspace1">

							<tr>
								<td><b>Sub Type<span class="starmark"></span></b></td>
								<td style="padding-left: 10px;"><select name="subtype"
									id="subtype" style="width: 250px;">
										<option value="">----Select Subtype----</option>
										<c:forEach var="subtypelist" items="${subtypelist }">
											<option value="${subtypelist}">${subtypelist}</option>
										</c:forEach>
								</select></td>
							</tr>

							<tr>
								<td><b>Call Type</b></td>
								<td style="padding-left: 10px;"><input type="text"
									name="calltype" id="calltype" value="Transfer Of Funds"
									onDrag="return false" onDrop="return false" class="readonly"
									readonly></td>
							</tr>

						</table>
					</div>

					<div class="col-sm-4 col-md-4">
						<table class="tablerowspace1">

							<tr>
								<td><b>Policy No</b></td>
								<td style="padding-left: 10px;"><input type="text"
									name="policyno" id="policyno" onDrag="return false"
									onDrop="return false"></td>
							</tr>

							<tr>
								<td><b>Status<span class="starmark"></span></b></td>
								<td style="padding-left: 10px;"><select name="status"
									id="status" style="width: 180px;">
										<option value="">----Select Status----</option>
										<option>OK TO PROCESS</option>
										<option>DISCREPANCY</option>
								</select></td>
							</tr>




						</table>
					</div>
					<div class="col-sm-4 col-md-4">
						<table class="tablerowspace1">

							<tr>
								<td><b>Call Id</b></td>
								<td style="padding-left: 10px;"><input type="text"
									name="callid" id="callid" onDrag="return false"
									onDrop="return false"></td>
							</tr>

							<tr>
								<td><input type="submit" value="Reset" id="b1"
									formaction="../tofprocess/approvalcases" formmethod="get"></td>
								<td><input type="submit" value="Search" id="b1"
									formaction="../tofprocess/searchapprovercase" formmethod="post"> 
<!-- 									<input type="button" value="Download" formaction="">  -->
									<input
									type="submit" value="Back" id="b1" formaction="../tofprocess/tofpage" formmethod="get"></td>
							</tr>	


						</table>
					</div>
				</div>
			</div>
		</form>

		<div class="mainborder">
			<div class="panel-group">
				<div class="panel panel-primary">
					<div class="panel-heading" id="refont" align="center">
						<b>Reassign Task (${ countmanagerqueue })</b>  
					</div>
					<div class="panel-body">
						<div class="row mainrow">
							<table class="table niya">
								<thead>
									<tr class="clr" align="center">
										<th><b>Policy No</b></th>
										<th><b>Call Id</b></th>
										<th><b>Call Type</b></th>
										<th><b>Sub Type</b></th>
										<th><b>Recevied Date</b></th>
										<th><b>Ageing</b></th>
									</tr>
								</thead>
<!-- 								//change list Manger -->
								<tbody id="print">
									<c:forEach var="listofmanagerqueue" items="${listofmanagerqueue}">
										<tr align="center" id="myUL">

											<td id="a"><a
												href="../tofprocess/displaytofdetails?policyNo=${listofmanagerqueue.getPolicyno() }&Callid=${listofapproval.getCallid() }&nameRemark=${listofapproval.getNamecheck() }"
												id="myHref">${listofmanagerqueue.getPolicyno() }</a></td>
											<td>${listofmanagerqueue.getCallid() }</td>
											<td>${listofmanagerqueue.getCalltype() }</td>
											<td>${listofmanagerqueue.getSubtype() }</td>
											<td>${listofmanagerqueue.getRecevieddate() }</td>
											<td>${listofmanagerqueue.getAgeing() }</td>
										</tr>
										<input type="hidden" id="nameRemark" value="${listofmanagerqueue.getNamecheck() }">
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