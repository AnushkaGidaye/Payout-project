<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Totat Count Mis</title>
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

<spring:url value="../css/jquery-ui.min.css" var="jqueryuimincss" />
<link rel="stylesheet" href="${ jqueryuimincss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">

<link href="../css/style.css" rel='stylesheet' type='text/css' />
<spring:url value="../js/companyinitiated.js" var="companyinitiatedjs" />
<script src="${ companyinitiatedjs }"></script>

<spring:url value="../js/datePicker.js" var="datepickerjs" />
<script src="${ datepickerjs }"></script>


<jsp:include page="onlyheader.jsp"></jsp:include>
</head>
<body>
	<div class="container border" style="margin-top: -30px;">
		<div class="row ">

			<div class="col-md-12 col-sm-12">
				<table class="responsive-table" id="statusTable">

					<thead>
						<tr>
							<th align="center"><b>Status</b></th>
							<th align="center"><b>Apr-24</b></th>
							<th align="center"><b>May-24</b></th>
							<th align="center"><b>Jun-24</b></th>
							<th align="center"><b>Jul-24</b></th>
							<th align="center"><b>Aug-24</b></th>
							<th align="center"><b>Sep-24</b></th>
							<th align="center"><b>Oct-24</b></th>
							<th align="center"><b>Nov-24</b></th>
							<th align="center"><b>Dec-24</b></th>



							<th align="center"><b>Total</b></th>
							<!-- 							<th align="center"><b>Actionable</b></th> -->


						</tr>
					</thead>

					<tbody>
						<%-- 						<c:forEach var="marqueCount" items="${ marqueCount }"> --%>

						<tr>
							<td scope="row" style="background-color: yellow;" align="left"><b>PRODATA</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="1P">35353</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="2P">37286</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="3P">${proJunPro}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="4P">${proJulPro}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="5P">${proAugPro}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="6P">${proSepPro}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="7P">${proOctPro}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="8P">${proNovPro}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b
								id="9P">${proDecPro}</b></td>

							<td colspan="9" id="total" align="center"
								style="font-weight: bold; background-color: yellow;"></td>



							<%-- 								<td data-title="Released" align="center">${ marqueCount.getOkToProcessOneRs() }</td> --%>
							<!-- 								<td data-title="Studio" align="center"><a id="" -->
							<!-- 									href="../statusExportBaseFile/okToProcessExport">Download</a></td> -->

						</tr>

						<tr>
							<td scope="row" align="left"><b>OK To Process</b></td>
							<td scope="row" align="center"><b id="ok1">25478</b></td>
							<td scope="row" align="center"><b id="ok2">29703</b></td>
							<td scope="row" align="center"><b id="ok3">${proJunOKProcess}</b></td>
							<td scope="row" align="center"><b id="ok4">${proJulOKProcess}</b></td>
							<td scope="row" align="center"><b id="ok5">${proAugOKProcess}</b></td>
							<td scope="row" align="center"><b id="ok6">${proSepOKProcess}</b></td>
							<td scope="row" align="center"><b id="ok7">${proOctOKProcess}</b></td>
							<td scope="row" align="center"><b id="ok8">${proNovOKProcess}</b></td>
							<td scope="row" align="center"><b id="ok9">${proDecOKProcess}</b></td>
							<td colspan="9" id="totalok" align="center"
								style="font-weight: bold; background-color: yellow;"></td>




						</tr>
						<tr>
							<td scope="row" align="left"><b>No Mandate</b></td>
							<td scope="row" align="center"><b id="noman1">8271</b></td>
							<td scope="row" align="center"><b id="noman2">4582</b></td>
							<td scope="row" align="center"><b id="noman3">${proJunNoMandate}</b></td>
							<td scope="row" align="center"><b id="noman4">${proJulNoMandate}</b></td>
							<td scope="row" align="center"><b id="noman5">${proAugNoMandate}</b></td>
							<td scope="row" align="center"><b id="noman6">${proSepNoMandate}</b></td>
							<td scope="row" align="center"><b id="noman7">${proOctNoMandate}</b></td>
							<td scope="row" align="center"><b id="noman8">${proNovNoMandate}</b></td>
							<td scope="row" align="center"><b id="noman9">${proDecNoMandate}</b></td>
							<td colspan="9" id="totalnoman" align="center"
								style="font-weight: bold; background-color: yellow;"></td>


							<%-- 								<td data-title="Released" align="center">${ marqueCount.getCheckingDone() }</td> --%>

						</tr>
						
							<tr>
							<td scope="row" align="left"><b>Discrepancy</b></td>
							<td scope="row" align="center"><b id="dis1">0</b></td>
							<td scope="row" align="center"><b id="dis2">0</b></td>
							<td scope="row" align="center"><b id="dis3">${proJunDis}</b></td>
							<td scope="row" align="center"><b id="dis4">${proJulDis}</b></td>
							<td scope="row" align="center"><b id="dis5">${proAugDis}</b></td>
							<td scope="row" align="center"><b id="dis6">${proSepDis}</b></td>
							<td scope="row" align="center"><b id="dis7">${proOctDis}</b></td>
							<td scope="row" align="center"><b id="dis8">${proNovDis}</b></td>
							<td scope="row" align="center"><b id="dis9">${proDecDis}</b></td>
							<td colspan="9" id="totaldis" align="center"
								style="font-weight: bold; background-color: yellow;"></td>


							<%-- 								<td data-title="Released" align="center">${ marqueCount.getCheckingDone() }</td> --%>

						</tr>
						
						<tr>
							<td scope="row" align="left"><b>Detachment Done</b></td>
							<td scope="row" align="center"><b id="detach1">1604</b></td>
							<td scope="row" align="center"><b id="detach2">3001</b></td>
							<td scope="row" align="center"><b id="detach3">${proJunDeatDone}</b></td>
							<td scope="row" align="center"><b id="detach4">${proJulDeatDone}</b></td>
							<td scope="row" align="center"><b id="detach5">${proAugDeatDone}</b></td>
							<td scope="row" align="center"><b id="detach6">${proSepDeatDone}</b></td>
							<td scope="row" align="center"><b id="detach7">${proOctDeatDone}</b></td>
							<td scope="row" align="center"><b id="detach8">${proNovDeatDone}</b></td>
							<td scope="row" align="center"><b id="detach9">${proDecDeatDone}</b></td>
	<td colspan="9" id="totaldetach" align="center"
								style="font-weight: bold; background-color: yellow;"></td>


							<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOk() }</td> --%>

						</tr>
						<tr>
							<td scope="row" align="left"><b>Detachment Not Done Due
									To New EPM Request Received</b></td>
							<td scope="row" align="center"><b id="epm1">0</b></td>
							<td scope="row" align="center"><b id="epm2">0</b></td>
							<td scope="row" align="center"><b id="epm3">${proJunNoDeatEPMReq}</b></td>
							<td scope="row" align="center"><b id="epm4">${proJulNoDeatEPMReq}</b></td>
							<td scope="row" align="center"><b id="epm5">${proAugNoDeatEPMReq}</b></td>
							<td scope="row" align="center"><b id="epm6">${proSepNoDeatEPMReq}</b></td>
							<td scope="row" align="center"><b id="epm7">${proOctNoDeatEPMReq}</b></td>
							<td scope="row" align="center"><b id="epm8">${proNovNoDeatEPMReq}</b></td>
							<td scope="row" align="center"><b id="epm9">${proDecNoDeatEPMReq}</b></td>
								<td colspan="9" id="totalepmpen" align="center"
								style="font-weight: bold; background-color: yellow;"></td>
							


							<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOkPending() }</td> --%>

						</tr>
						<tr>
							<td scope="row" align="left"><b>Detachment Pending</b></td>
							<td scope="row" align="center"><b  id="detpen1">0</b></td>
							<td scope="row" align="center"><b  id="detpen2">0</b></td>
							<td scope="row" align="center"><b  id="detpen3">${proJunDeatPen}</b></td>
							<td scope="row" align="center"><b  id="detpen4">${proJulDeatPen}</b></td>
							<td scope="row" align="center"><b  id="detpen5">${proAugDeatPen}</b></td>
							<td scope="row" align="center"><b  id="detpen6">${proSepDeatPen}</b></td>
							<td scope="row" align="center"><b  id="detpen7">${proOctDeatPen}</b></td>
							<td scope="row" align="center"><b  id="detpen8">${proNovDeatPen}</b></td>
							<td scope="row" align="center"><b  id="detpen9">${proDecDeatPen}</b></td>
							<td colspan="9" id="totaldetpen" align="center"
								style="font-weight: bold; background-color: yellow;"></td>
							


							<%-- 								<td data-title="Released" align="center">${ marqueCount.getPartialOkPending() }</td> --%>

						</tr>

						<tr>
							<td scope="row" align="left"><b>Confirmation Pending
									From Repat Team</b></td>
							<td scope="row" align="center"><b  id="rep1">0</b></td>
							<td scope="row" align="center"><b id="rep2">0</b></td>
							<td scope="row" align="center"><b id="rep3">${proJunRepatPen}</b></td>
							<td scope="row" align="center"><b id="rep4">${proJulRepatPen}</b></td>
							<td scope="row" align="center"><b id="rep5">${proAugRepatPen}</b></td>
							<td scope="row" align="center"><b id="rep6">${proSepRepatPen}</b></td>
							<td scope="row" align="center"><b id="rep7">${proOctRepatPen}</b></td>
							<td scope="row" align="center"><b id="rep8">${proNovRepatPen}</b></td>
							<td scope="row" align="center"><b id="rep9">${proDecRepatPen}</b></td>
							<td colspan="9" id="totalreppen" align="center"
								style="font-weight: bold; background-color: yellow;"></td>



							<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheck() }</td> --%>

						</tr>
						<tr>
							<td scope="row" align="left"><b>Rectification Pending</b></td>
							<td scope="row" align="center"><b id="rec1">0</b></td>
							<td scope="row" align="center"><b id="rec2">0</b></td>
							<td scope="row" align="center"><b id="rec3">${proJunRectPen}</b></td>
							<td scope="row" align="center"><b id="rec4">${proJulRectPen}</b></td>
							<td scope="row" align="center"><b id="rec5">${proAugRectPen}</b></td>
							<td scope="row" align="center"><b id="rec6">${proSepRectPen}</b></td>
							<td scope="row" align="center"><b id="rec7">${proOctRectPen}</b></td>
							<td scope="row" align="center"><b id="rec8">${proNovRectPen}</b></td>
							<td scope="row" align="center"><b id="rec9">${proDecRectPen}</b></td>
							
								<td colspan="9" id="totalrecpen" align="center"
								style="font-weight: bold; background-color: yellow;"></td>
							

							<%-- 								<td data-title="Released" align="center">${ marqueCount.getNeedToBeCheckPending() }</td> --%>

						</tr>

						<tr>
							<td scope="row" align="left"><b>One Rs Not Found</b></td>
							<td scope="row" align="center"><b id="rsone1">0</b></td>
							<td scope="row" align="center"><b id="rsone2">0</b></td>
							<td scope="row" align="center"><b id="rsone3">${proJunOneRsNot}</b></td>
							<td scope="row" align="center"><b id="rsone4">${proJulOneRsNot}</b></td>
							<td scope="row" align="center"><b id="rsone5">${proAugOneRsNot}</b></td>
							<td scope="row" align="center"><b id="rsone6">${proSepOneRsNot}</b></td>
							<td scope="row" align="center"><b id="rsone7">${proOctOneRsNot}</b></td>
							<td scope="row" align="center"><b id="rsone8">${proNovOneRsNot}</b></td>
							<td scope="row" align="center"><b id="rsone9">${proDecOneRsNot}</b></td>

							<td colspan="9" id="totalrsone" align="center"
								style="font-weight: bold; background-color: yellow;"></td>
							

						</tr>
						<tr>
							<td scope="row" align="left" style="background-color: yellow;"><b>IPRU</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru1">0</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru2">0</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru3">${proJunIpru}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru4">${proJulIpru}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru5">${proAugIpru}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru6">${proSepIpru}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru7">${proOctIpru}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru8">${proNovIpru}</b></td>
							<td scope="row" align="center" style="background-color: yellow;"><b id="ipru9">${proDecIpru}</b></td>

							<td colspan="9" id="totalIpru" align="center"
								style="font-weight: bold; background-color: yellow;"></td>

							<%-- 								<td data-title="Released" align="center">${ marqueCount.getOneRsNotFound() }</td> --%>

						</tr>

						<tr>
							<td scope="row" align="left"><b>Pending From IPRU For
									Name Mismatch Confirmation </b></td>
							<td scope="row" align="center"><b id="namemis1">0</b></td>
							<td scope="row" align="center"><b id="namemis2">0</b></td>
							<td scope="row" align="center"><b id="namemis3">${proJunIpru}</b></td>
							<td scope="row" align="center"><b id="namemis4">${proJulIpru}</b></td>
							<td scope="row" align="center"><b id="namemis5">${proAugIpru}</b></td>
							<td scope="row" align="center"><b id="namemis6">${proSepIpru}</b></td>
							<td scope="row" align="center"><b id="namemis7">${proOctIpru}</b></td>
							<td scope="row" align="center"><b id="namemis8">${proNovIpru}</b></td>
							<td scope="row" align="center"><b id="namemis9">${proDecIpru}</b></td>

							<td colspan="9" id="totalNameMis" align="center"
								style="font-weight: bold; background-color: yellow;"></td>


						</tr>
						<tr>
							<td scope="row" align="left"><b>Grand Total (Total Base
									File Received )</b></td>
							<td scope="row" align="center"><b id="GT1">35,353</b></td>
							<td scope="row" align="center"><b id="GT2">37,286</b></td>
							<td scope="row" align="center"><b id="GT3">${proJun}</b></td>
							<td scope="row" align="center"><b id="GT4">${proJul}</b></td>
							<td scope="row" align="center"><b id="GT5">${proAug}</b></td>
							<td scope="row" align="center"><b id="GT6">${proSep}</b></td>
							<td scope="row" align="center"><b id="GT7">${proOct}</b></td>
							<td scope="row" align="center"><b id="GT8">${proNov}</b></td>
							<td scope="row" align="center"><b id="GT9">${proDec}</b></td>

							<td colspan="9" id="totalGT" align="center"
								style="font-weight: bold; background-color: yellow;"></td>


						</tr>


						<%-- 						</c:forEach> --%>
					</tbody>
				</table>

			</div>


		</div>
		<br> <br>
<!-- 		<div class="col-md-6 col-sm-6"> -->
<!-- 			<div class="form-outline"> -->
<%-- 				<form action="../baseFilePiovt/pivotExport" method="get"> --%>
<!-- 					<input type="submit" class="mybutton2" style="" -->
<!-- 						value="Download Report"> -->
<!-- 					        <a id="" href="../baseFilePiovt/pivotExport"></a> -->
<%-- 				</form> --%>
<!-- 			</div> -->
<!-- 		</div> -->


	</div>
</body>
</html>