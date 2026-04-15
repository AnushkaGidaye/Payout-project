<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.3.0/css/all.min.css">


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


<jsp:include page="onlyheader.jsp"></jsp:include>

<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />

<spring:url value="../js/surrender.js" var="dejs" />
<script src="${ dejs }"></script>
</head>
<body>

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



	<div class="allocationmaindiv container">
		<div class="panel panel-danger">

			<div class="panel-body">


				<form class="well form-horizontal"
					action="../surrender/submitManualRemark" method="post">

					<legend style="text-align: center;">Change Manually Remark
					</legend>

					<!-- Call ID -->
					<div class="form-group row">
						<label class="col-md-4 control-label">Call ID</label>
						<div class="col-md-6">
							<input name="callId" id="callId" placeholder="Call ID"
								class="form-control" type="text" onblur="getAutomationRemark()">
						</div>
					</div>

					<div class="form-group row">
						<label class="col-md-4 control-label">Policy No.</label>
						<div class="col-md-6">
							<input name="policyNo" id="policyNo" placeholder="Policy No."
								class="form-control" type="text" onblur="getAutomationRemark()">
						</div>
					</div>

					<div class="form-group row">
						<label class="col-md-4 control-label">Automation Remark</label>
						<div class="col-md-6">
							<input type="text" name="remark" id="remark" class="form-control"
								placeholder="Automation Remark" readonly>
						</div>
					</div>

					<div class="form-group row">
						<label class="col-md-4 control-label">Manual Remark</label>
						<div class="col-md-6">
							<input type="text" name="remarkManual" class="form-control"
								placeholder="Manual Remark">
						</div>
					</div>

					<h3 class="sucmsg">${succesmsg}</h3>
					<h3 class="errmsg">${errormsg}</h3>

					<!-- Button -->
					<div class="form-group">
						<div class="col-md-12 text-center">
							<button type="submit" class="btn btn-warning" name="submitid"
								id="submitid">
								Change Remark <span class="glyphicon glyphicon-send"></span>
							</button>
						</div>
					</div>
					<br>
					<div align="center">
						<button type="submit" formaction="../surrender/surrenderhomepage"
							name="back"
							style="margin-right: 45px; margin-right: 45px; color: black; background-color: cyan; width: 20%; margin-left: -10%"
							formmethod="get">Surrender Home</button>
					</div>



				</form>

			</div>
		</div>
	</div>

	<script>
		function getAutomationRemark() {

			var policyNo = $("#policyNo").val();
			var callId = $("#callId").val();

			if (policyNo == "" || callId == "") {
				return;
			}

			$.ajax({
				url : "../surrender/getAutomationRemark",
				type : "GET",
				data : {
					policyNo : policyNo,
					callId : callId
				},
				success : function(response) {

					$("#remark").val(response);

				},
				error : function() {
					alert("Error fetching remark");
				}
			});

		}
	</script>


</body>
</html>