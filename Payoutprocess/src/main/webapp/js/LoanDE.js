$(document).ready(function() {

	$('#selectchoice').change(function() {
		if ($(this).val() == "yes") {
			$('#reasonsdis').fadeIn('slow');
		} else if ($(this).val() == "no") {
			$('#reasonsdis').fadeOut('slow');
		}
	});
	$('#selectchoice').change(function() {
		if ($(this).val() == "yes") {
			$('#remarks').val('Discrepancy');
		} else if ($(this).val() == "no") {
			$('#remarks').val('Process');
		}
	});

	$("#xyz").hide();

	$("#splitPyament").click(function() {
		$("#xyz").show();
	});
	$("#close1").click(function() {
		$("#xyz").hide();
	});

	$('#selectchoicexyz').change(function() {
		if ($(this).val() == "yes") {
			$('#reasonsdisxyz').fadeIn('slow');
		} else if ($(this).val() == "no") {
			$('#reasonsdisxyz').fadeOut('slow');
		}
	});

	$('#selectchoice').change(function() {
		if ($(this).val() == "yes") {
			$('#reasonsdis').fadeIn('slow');
		} else if ($(this).val() == "no") {
			$('#reasonsdis').fadeOut('slow');
		}
	});
	$('#selectchoicexyz').change(function() {
		if ($(this).val() == "yes") {
			$('#remarks').val('Discrepancy');
		} else if ($(this).val() == "no") {
			$('#remarks').val('Process');
		}
	});

	$('#mAccount').change('click', function() {
		$(this).attr('type', 'password');
	});

	$("#showcnc").hide();
	$("#showshowmedical").hide();
	$("#showOneRupee").hide();
	$("#showdis").hide();
	$("#newadddiscr").hide();

	$("#ICICIBank").click(function() {
		$("#mAccountNumber").attr("maxlength", 12);
		$("#vAccountNumber").attr("maxlength", 12);
		$("#mifscCode1").val("ICIC0000001");
		$("#bankName").val("ICICI Bank");
		$("#mnmCode").val("000229000");
		$("#paymentMode").val("Direct Credit");
		$("#nrenroind").val("NRO");
		$("#branchname").val("ICICI main");
		$("#mifscCode1").prop("readonly", true);

	});

	$("#vAccountNumber").on('input', function() {

		if ($("#vAccountNumber").val() == $("#mAccountNumber").val()) {

			passwordMsg.innerText = "Account number is match";

		} else {

			passwordMsg.innerText = "Account number is different";

		}

	});
	$("#mifscCode1").attr("maxlength", 11);

});

function getmaccountnopass(x) {  
	x.type = "password";
}

function getmaccountnotest(x) {
	x.type = "text";
}

$(document)
		.ready(
				function() {

					// $('#mAccountNumber').keydown(function(e) {
					// if (e.keyCode == 9) { // Check if Tab key is pressed
					// e.preventDefault(); // Prevent default tab behavior
					// $('#mAccountNumber').attr('type', 'password'); // Change
					// input type to password
					// $('#mAccountNumber').next().focus(); // Focus on the next
					// input element
					// }
					// });

					// $('#mAccountNumber').keydown(function(e) {
					// if (e.keyCode === 9) { // Check if Tab key is pressed
					// if (!$(this).data('converted')) { // Check if not already
					// converted
					// e.preventDefault(); // Prevent default tab behavior
					//
					// // Save the entered details
					// var enteredDetails = $(this).val();
					//
					// // Replace the current input with a new password input
					// var newPasswordInput = $('<input type="password"
					// id="mAccountNumber" name="accountNo"
					// onblur="getmaccountno(this)" onCopy="return false"
					// onDrag="return false" onDrop="return false"
					// onPaste="return false" autocomplete="off">');
					// newPasswordInput.val(enteredDetails);
					//
					// // Replace the existing input with the new password input
					// $(this).replaceWith(newPasswordInput);
					//
					// // Set flag to indicate conversion has occurred
					// newPasswordInput.data('converted', true);
					//
					// // Focus on the next input element
					// newPasswordInput.closest('tr').find('input[name="nextInput"]').focus();
					// }
					// }
					// });

					$("#mifscCode1")
							.blur(
									function() {
										var ifccode = $("#mifscCode1").val();
										var Str = {
											"ifscCode" : ifccode
										}; // name madhli value
										$
												.ajax({
													type : "GET",
													dataType : 'json',
													url : "/Payoutprocess/LoanDE/getIfscDetails",
													data : Str,
													cache : false,
													success : function(data) {
																$("#mergeifsc")
																		.val(
																				data.mergeIfsc),
																$("#mnmCode")
																		.val(
																				data.newNM),
																$("#bankName")
																		.val(
																				data.bankName)

													},
													error : function(e) {
																$("#mergeifsc")
																		.val(''),
																$("#mnmCode")
																		.val(''),
																$("#bankName")
																		.val('')
														e
													}

												});
									});

					$("#chequeType")
							.blur(
									function() {
										var chequetype = $("#chequeType").val();
										var Str = {
											"chequetype" : chequetype
										}; // name madhli value
										$
												.ajax({
													type : "GET",
													dataType : 'json',
													url : "/Payoutprocess/freelook/getchequeDetails",
													data : Str,
													cache : false,
													success : function(data) {
																$("#gateway")
																		.val(
																				data.gateway),
																$("#mnmCode")
																		.val(
																				data.nmcode)
													},
													error : function(e) {
																$("#gateway")
																		.val(''),
																$("#mnmCode")
																		.val('')

														e
													}

												});
									});

					$("#savenext")
							.click(
									function() {

										if ($("#selectchoice").val() == 'yes') {
											$("#mAccountNumber").val("");
											$("#vAccountNumber").val("");
											$("#mifscCode1").val("");
											$("#mmicrCode").val("");
											$("#bankName").val("");
											// $("#paymentMode").val("");
											$("#nrenroind").val("");
											$("#mnmCode").val("");
											$("#assigneeId").val("");
										}
										/*---------------------------- if v policy no field empty then show error  ----------------------------------*/
										var policyempty = $("#vPoli").val();
										// alert("policyempty = "+policyempty);
										if (policyempty == "") {
											// alert("policy number should not
											// be empty");
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Number Should Not Be Empty!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										var branch = $("#branchname").val();

										if (branch != 'ICICI main' && $('#selectchoice').val() == 'no') {

											var mifscco = $("#mifscCode1")
													.val().length !== 11;
											if (mifscco && $('#selectchoice').val() == 'no') {
												alert("IFSC should be 11 digits");
												return false;
											}
										}
										var discrepancyremark = $(
												"#selectchoice").val();
										if (discrepancyremark == "no") {

											var ifscempt = $("#mifscCode1")
													.val(); // Fetch the value
											// of the input
											// field

											var branch = $("#branchname").val();

											if (branch != 'ICICI main') {

												if (ifscempt === "") {

													$
															.confirm({
																title : 'Error!',
																content : 'IFSC Number Should Not Be Empty!!!',
																buttons : {
																	OK : function() {

																	}
																}
															});
													return false; // Prevent
													// further
													// execution if
													// the field is
													// empty
												}
											}

											var chequeSelected = $("input[name='chequeCopy']:checked").length > 0;
											var passbookSelected = $("input[name='passbook']:checked").length > 0;
											var bankSelected = $("input[name='bankStatement']:checked").length > 0;

											if (!chequeSelected
													&& !passbookSelected
													&& !bankSelected) {
												$
														.confirm({
															title : 'Error!',
															content : 'Please select an option for Cheque Copy, Passbook, or Bank Statement!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
										}

										/*---------------------------- //if v policy no field empty then show error  -----------------------------------*/

										/*-------------------------- if v policy no not match with policy no then show error  -------------------------*/
										var rpolicy = $("#rpolicyno").val();
										// alert("rpolicy = "+rpolicy);
										if (policyempty.length != 8) {
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Number should be 8 Digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}
										/*-------------------------- //if v policy no not match with policy no then show error  -------------------------*/

										/*
										 * if(parseInt(policyempty) !=
										 * parseInt(rpolicy)) {
										 * alert("innnnnn"); $.confirm({ title:
										 * 'Error!', content: 'Policy Number is
										 * Wrong!!!', buttons: { OK: function () {
										 * return true; } } }); return false; }
										 */

										if (policyempty != rpolicy) {
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Number is Wrong!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										/*------------------------- SRU CASE ALERT VALIDATION ---------------------------*/

//										var prn = $('#prnNo').val();
//										// alert("prn" +prn );
//										$
//												.get(
//														"/spsv1/cheque/getSruCase",
//														{
//															"prnNo" : prn
//														},
//														function(data) {
//
//															var descr = (data.descr);
//															if (descr
//																	.match(/SRU CASE.*/)) {
//
//																alert(data.descr
//																		+ "Do you want to continue?");
//
//															}
//														});

										/*------------------------- if discrepency yes then check discrepency checked or not ---------------------------*/
										if ($('#selectchoice').val() == 'yes') {

											if ($(
													"input[name='discrepancyRemark']")
													.is(":checked")
													|| $(
															"input[name='DiscrepancyTag']")
															.is(":checked")) {
												// return true;
											} else {
												// alert("error");
												alert("Please select Discrepancy");
												return false;
											}

										}

										/*
										 * if ($("#remarks").val() == 'Process') {
										 * if ($("input[id='Namechecked']")
										 * .is(":checked")) { if
										 * ($("#Reason").val() == "") {
										 * alert("Reason cant be empty"); return
										 * false; } } }
										 * 
										 * if ($("#remarks").val() == 'Process') {
										 * if ($("input[id='reverse']").is(
										 * ":checked")) { if
										 * ($("#newadddiscr").val() == "") {
										 * alert("Reason cant be empty"); return
										 * false; } } }
										 */

										/*
										 * if ($("#remarks").val() == 'Process') {
										 * if ($("input[name='checkName']")
										 * .is(":checked")) { } else { //
										 * alert("error"); alert("Please select
										 * checkbox"); return false; } }
										 */

										if ($("input[name='discrepancyRemark']")
												.is(":checked")
												|| $("input[name='othercheck']")
														.is(":checked")) {
											if ($('#selectchoice').val() == 'yes') {
												// return true;
											} else {
												alert("select discrepancy indication");
												return false;
											}

										}

										/*
										 * else
										 * if($("input[name='othercheck']").is(":checked")){
										 * if($('#selectchoice').val() ==
										 * 'yes'){ return true; } else{
										 * alert("select discrepancy
										 * indication"); } return false; }
										 */

										/*------------------------- //if discrepency yes then check discrepency checked or not ---------------------------*/

										/*---------------------------- if mAccountNo & vAccountNo not match then show error ------------------------------*/
										var x = document
												.getElementById("mAccountNumber");
										var y = document
												.getElementById("vAccountNumber");

										if (!$("input[id='reverse']").is(
												":checked")
												&& $("#remarks").val() == 'Process') {
											if (x.value == y.value) {

												x.type = "password";
											} else {

												$
														.confirm({
															title : 'Error!',
															content : 'Account Number is not matched!!!',
															buttons : {
																OK : function() {
																	// alert('Confirmed!');
																	x.type = "text";
																	// $("#mAccountNumber").val("");
																	// $("#vAccountNumber").val("");
																}
															}
														});
												// x.type = "text";
												return false;
											}
										}

										/*---------------------------- //if mAccountNo & vAccountNo not match then show error ------------------------------*/
										if ($("#remarks").val() == 'Process') {
											/* alert("remarks in"); */
											if ($("#paymentMode").val() == 'select') {
												alert("payment mode should not be empty");
												return false;
											}
											/*
											 * if($("#mAccountNumber").val()==''){
											 * alert("m account number/v account
											 * number should not be empty");
											 * return false; }
											 */
										}

										if ($("#remarks").val() == 'Process'
												&& $('#paymentMode').val() != '1'
												&& !$("input[id='reverse']")
														.is(":checked")) {
											if ($("#mAccountNumber").val() == '' && $('#selectchoice').val() == 'no') {
												alert("m account number/v account number should not be empty");
												return false;
											}
										}

										if ($('#paymentMode').val() == "Direct Credit"
												|| $('#paymentMode').val() == "F") {
											if ($("#mAccountNumber").val().length != 12
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("Account No. must be 12 digit.");
												document
														.getElementById("mAccountNumber").value = "";
												document
														.getElementById("vAccountNumber").value = "";
												return false;
											}
											return true;
										}
										if ($("#mAccountNumber").val() == '' && $('#selectchoice').val() == 'no') {
											alert("m account number/v account number should not be empty");
											return false;
										}
										if ($("#vAccountNumber").val() == '' && $('#selectchoice').val() == 'no') {
											alert("m account number/v account number should not be empty");
											return false;
										}

										if ($('#paymentMode').val() == "ECS") {
											if ($("#mmicrCode").val() == ''
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("M-MICR Code Should Not Be Empty!!!");
												return false;
											}
											// if(!$("input[id='reverse']").is(":checked")){
											if ($("#mmicrCode").val().length != 9
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("M-MICR Code Should be 9 digit!!!");
												document
														.getElementById("mifscCode1").value = "";
												document
														.getElementById("mmicrCode").value = "";
												document
														.getElementById("bankName").value = "";
												document
														.getElementById("mnmCode").value = "";
												return false;
											}
											return true;
										}

										if ($('#paymentMode').val() == "NEFT"
												|| $('#paymentMode').val() == "G"
												|| $('#paymentMode').val() == "RTGS") {
											if ($("#mifscCode1").val() == ''
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("IFSC Code Should Not Be Empty!!!");
												return false;
											}

											// if ($("#mifscCode1").val().length
											// == 11
											// && $("#remarks").val() ==
											// 'Process'
											// && !$("input[id='reverse']")
											// .is(":checked")) {
											// // alert("IFSC Code Should be 11
											// digit!!!");
											// document
											// .getElementById("mifscCode1").value
											// = "";
											// document
											// .getElementById("mmicrCode").value
											// = "";
											// document
											// .getElementById("bankName").value
											// = "";
											// document
											// .getElementById("mnmCode").value
											// = "";
											// return false;
											// }
											return true;
										}

										return true;

									});

					$("#save")
							.click(
									function() {

										if ($("#selectchoice").val() == 'yes') {
											$("#mAccountNumber").val("");
											$("#vAccountNumber").val("");
											$("#mifscCode1").val("");
											$("#mmicrCode").val("");
											$("#bankName").val("");
											// $("#paymentMode").val("");
											$("#nrenroind").val("");
											$("#mnmCode").val("");
											$("#assigneeId").val("");
										}
										/*---------------------------- if v policy no field empty then show error  ----------------------------------*/
										var policyempty = $("#vPoli").val();
										// alert("policyempty = "+policyempty);
										if (policyempty == "") {
											// alert("policy number should not
											// be empty");
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Number Should Not Be Empty!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										var branch = $("#branchname").val();

										if (branch != 'ICICI main' && $('#selectchoice').val() == 'no') {

											var mifscco = $("#mifscCode1")
													.val().length !== 11;
											if (mifscco && $('#selectchoice').val() == 'no') {
												alert("IFSC should be 11 digits");
												return false;
											}
										}

										var discrepancyremark = $(
												"#selectchoice").val();
										if (discrepancyremark == "no") {

											var ifscempt = $("#mifscCode1")
													.val(); // Fetch the value
											// of the input
											// field
											var branch = $("#branchname").val();

											if (branch != 'ICICI main') {

												if (ifscempt === "") {

													$
															.confirm({
																title : 'Error!',
																content : 'IFSC Number Should Not Be Empty!!!',
																buttons : {
																	OK : function() {

																	}
																}
															});
													return false; // Prevent
													// further
													// execution if
													// the field is
													// empty
												}
											}

											var chequeSelected = $("input[name='chequeCopy']:checked").length > 0;
											var passbookSelected = $("input[name='passbook']:checked").length > 0;
											var bankSelected = $("input[name='bankStatement']:checked").length > 0;

											if (!chequeSelected
													&& !passbookSelected
													&& !bankSelected) {
												$
														.confirm({
															title : 'Error!',
															content : 'Please select an option for Cheque Copy, Passbook, or Bank Statement!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
										}

										/*---------------------------- //if v policy no field empty then show error  -----------------------------------*/

										/*-------------------------- if v policy no not match with policy no then show error  -------------------------*/
										var rpolicy = $("#rpolicyno").val();
										// alert("rpolicy = "+rpolicy);
										if (policyempty.length != 8) {
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Number should be 8 Digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}
										/*-------------------------- //if v policy no not match with policy no then show error  -------------------------*/

										/*
										 * if(parseInt(policyempty) !=
										 * parseInt(rpolicy)) {
										 * alert("innnnnn"); $.confirm({ title:
										 * 'Error!', content: 'Policy Number is
										 * Wrong!!!', buttons: { OK: function () {
										 * return true; } } }); return false; }
										 */

										if (policyempty != rpolicy) {
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Number is Wrong!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										/*------------------------- SRU CASE ALERT VALIDATION ---------------------------*/

										var prn = $('#prnNo').val();
										// alert("prn" +prn );
										$
												.get(
														"/spsv1/cheque/getSruCase",
														{
															"prnNo" : prn
														},
														function(data) {

															var descr = (data.descr);
															if (descr
																	.match(/SRU CASE.*/)) {

																alert(data.descr
																		+ "Do you want to continue?");

															}
														});

										/*------------------------- if discrepency yes then check discrepency checked or not ---------------------------*/
										if ($('#selectchoice').val() == 'yes') {

											if ($(
													"input[name='discrepancyRemark']")
													.is(":checked")
													|| $(
															"input[name='DiscrepancyTag']")
															.is(":checked")) {
												// return true;
											} else {
												// alert("error");
												alert("Please select Discrepancy");
												return false;
											}

										}

										/*
										 * if ($("#remarks").val() == 'Process') {
										 * if ($("input[id='Namechecked']")
										 * .is(":checked")) { if
										 * ($("#Reason").val() == "") {
										 * alert("Reason cant be empty"); return
										 * false; } } }
										 * 
										 * if ($("#remarks").val() == 'Process') {
										 * if ($("input[id='reverse']").is(
										 * ":checked")) { if
										 * ($("#newadddiscr").val() == "") {
										 * alert("Reason cant be empty"); return
										 * false; } } }
										 */

										/*
										 * if ($("#remarks").val() == 'Process') {
										 * if ($("input[name='checkName']")
										 * .is(":checked")) { } else { //
										 * alert("error"); alert("Please select
										 * checkbox"); return false; } }
										 */

										if ($("input[name='discrepancyRemark']")
												.is(":checked")
												|| $("input[name='othercheck']")
														.is(":checked")) {
											if ($('#selectchoice').val() == 'yes') {
												// return true;
											} else {
												alert("select discrepancy indication");
												return false;
											}

										}

										/*
										 * else
										 * if($("input[name='othercheck']").is(":checked")){
										 * if($('#selectchoice').val() ==
										 * 'yes'){ return true; } else{
										 * alert("select discrepancy
										 * indication"); } return false; }
										 */

										/*------------------------- //if discrepency yes then check discrepency checked or not ---------------------------*/

										/*---------------------------- if mAccountNo & vAccountNo not match then show error ------------------------------*/
										var x = document
												.getElementById("mAccountNumber");
										var y = document
												.getElementById("vAccountNumber");

										if (!$("input[id='reverse']").is(
												":checked")
												&& $("#remarks").val() == 'Process') {
											if (x.value == y.value) {

												x.type = "password";
											} else {

												$
														.confirm({
															title : 'Error!',
															content : 'Account Number is not matched!!!',
															buttons : {
																OK : function() {
																	// alert('Confirmed!');
																	x.type = "text";
																	// $("#mAccountNumber").val("");
																	// $("#vAccountNumber").val("");
																}
															}
														});
												// x.type = "text";
												return false;
											}
										}

										/*---------------------------- //if mAccountNo & vAccountNo not match then show error ------------------------------*/
										if ($("#remarks").val() == 'Process') {
											/* alert("remarks in"); */
											if ($("#paymentMode").val() == 'select') {
												alert("payment mode should not be empty");
												return false;
											}
											/*
											 * if($("#mAccountNumber").val()==''){
											 * alert("m account number/v account
											 * number should not be empty");
											 * return false; }
											 */
										}

										if ($("#remarks").val() == 'Process'
												&& $('#paymentMode').val() != '1'
												&& !$("input[id='reverse']")
														.is(":checked")) {
											if ($("#mAccountNumber").val() == '' && $('#selectchoice').val() == 'no') {
												alert("m account number/v account number should not be empty");
												return false;
											}
										}

										if ($('#paymentMode').val() == "Direct Credit"
												|| $('#paymentMode').val() == "F") {
											if ($("#mAccountNumber").val().length != 12
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("Account No. must be 12 digit.");
												document
														.getElementById("mAccountNumber").value = "";
												document
														.getElementById("vAccountNumber").value = "";
												return false;
											}
											return true;
										}
										if ($("#mAccountNumber").val() == '' && $('#selectchoice').val() == 'no') {
											alert("m account number/v account number should not be empty");
											return false;
										}
										if ($("#vAccountNumber").val() == '' && $('#selectchoice').val() == 'no') {
											alert("m account number/v account number should not be empty");
											return false;
										}

										if ($('#paymentMode').val() == "ECS") {
											if ($("#mmicrCode").val() == ''
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("M-MICR Code Should Not Be Empty!!!");
												return false;
											}
											// if(!$("input[id='reverse']").is(":checked")){
											if ($("#mmicrCode").val().length != 9
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("M-MICR Code Should be 9 digit!!!");
												document
														.getElementById("mifscCode1").value = "";
												document
														.getElementById("mmicrCode").value = "";
												document
														.getElementById("bankName").value = "";
												document
														.getElementById("mnmCode").value = "";
												return false;
											}
											return true;
										}

										if ($('#paymentMode').val() == "NEFT"
												|| $('#paymentMode').val() == "G"
												|| $('#paymentMode').val() == "RTGS") {
											if ($("#mifscCode1").val() == ''
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("IFSC Code Should Not Be Empty!!!");
												return false;
											}

											// if ($("#mifscCode1").val().length
											// == 11
											// && $("#remarks").val() ==
											// 'Process'
											// && !$("input[id='reverse']")
											// .is(":checked")) {
											// // alert("IFSC Code Should be 11
											// digit!!!");
											// document
											// .getElementById("mifscCode1").value
											// = "";
											// document
											// .getElementById("mmicrCode").value
											// = "";
											// document
											// .getElementById("bankName").value
											// = "";
											// document
											// .getElementById("mnmCode").value
											// = "";
											// return false;
											// }
											return true;
										}

										return true;

									});

					$("#refresh").click(function() {
						$("#mAccountNumber").val('');
						$("#vAccountNumber").val('');
						$("#mifscCode1").val('');
						$("#bankName").val('');
						$("#mnmCode").val('');
						$("#paymentMode").val('');
						$("#nrenroind").val('');
						$("#mergeifsc").val('');
						$("#mnmCode").val('');
						$("#branchname").val('');

					})

				});

$(document).ready(function() {
	$("#ICICIBankNRE").click(function() {
		$("#mAccountNumber").attr("maxlength", 12);
		$("#vAccountNumber").attr("maxlength", 12);
		$("#mifscCode1").val("ICIC0000001");
		$("#bankName").val("ICICI Bank");
		$("#mnmCode").val("000229000");
		$("#paymentMode").val("Direct Credit-NRE");
		$("#nrenroind").val("NRE");
		$("#branchname").val("ICICI main");
	});

	$("#refreshxyz").click(function() {
		$("#mAccountxyz").val('');
		$("#vAccountNumberxyz").val('');
		$("#mifscCodexyz").val('');
		$("#bankNamexyz").val('');
		$("#mnmCodexyz").val('');
		$("#paymentModexyz").val('');
		$("#nrenroindxyz").val('');
		$("#mergeifscxyz").val('');
		$("#mnmCodexyz").val('');
	});

	$("#ICICIBankxyz").click(function() {
		$("#mAccountxyz").attr("maxlength", 12);
		$("#vAccountNumberxyz").attr("maxlength", 12);
		$("#mifscCodexyz").val("ICIC0000001");
		$("#bankNamexyz").val("ICICI Bank");
		$("#mnmCodexyz").val("000229000");
		$("#paymentModexyz").val("Direct Credit");
		$("#nrenroindxyz").val("NRO");
		$("#branchnamexyz").val("ICICI main");

		$("#Repatrefresh").click(function() {
			$("#mRepatAccountNumber").val('');
			$("#vRepatAccountNumber").val('');
			$("#mRepatifscCode").val('');
			$("#RepatbankName").val('');
			$("#mRepatnmCode").val('');
			$("#RepatpaymentMode").val('');
			$("#Repatnrenroind").val('');

		});

		$("#ICICIBankNRExyz").click(function() {
			$("#mAccountxyz").attr("maxlength", 12);
			$("#vAccountNumberxyz").attr("maxlength", 12);
			$("#mifscCodexyz").val("ICIC0000001");
			$("#bankNamexyz").val("ICICI Bank");
			$("#mnmCodexyz").val("000229000");
			$("#paymentModexyz").val("Direct Credit-NRE");
			$("#nrenroindxyz").val("NRE");
		});

	});

});

$(document).ready(function() {

	$("#OtherBankxyz").click(function() {
		$("#nrenroindxyz").val("NRO");
		$("#paymentModexyz").val("NEFT");

	});
	$("#OtherBank").click(function() {
		$("#nrenroind").val("NRO");
		$("#paymentMode").val("NEFT");
		$("#branchname").val('');
		$("#mifscCode1").prop("readonly", false);

	});

	$("#ICICIBankNRE").click(function() {
		$("#mAccountNumber").attr("maxlength", 12);
		$("#vAccountNumber").attr("maxlength", 12);
		$("#mifscCode1").val("ICIC0000001");
		$("#bankName").val("ICICI Bank");
		$("#mnmCode").val("000229000");
		$("#paymentMode").val("Direct Credit-NRE");
		$("#nrenroind").val("NRE");
		$("#mifscCode1").prop("readonly", true);
		$("#branchname").val("ICICI main");


	});

	$("#ICICIBankNRERepat").click(function() {
		$("#mRepatAccountNumber").attr("maxlength", 12);
		$("#vRepatAccountNumber").attr("maxlength", 12);
		$("#mRepatifscCode").val("ICIC0000001");
		$("#RepatbankName").val("ICICI Bank");
		$("#mRepatnmCode").val("000229000");
		$("#RepatpaymentMode").val("Direct Credit-NRE");
		$("#Repatnrenroind").val("NRE");

	});

	$("#OtherBankRepat").click(function() {
		$("#Repatnrenroind").val("NRO");
		$("#RepatpaymentMode").val("NEFT");

	});
	$("#OtherBankNRExyz").click(function() {
		$("#nrenroindxyz").val("NRE");
		$("#paymentModexyz").val("NEFT-NRE");

	});

	$("#OtherBankNRERepat").click(function() {
		$("#Repatnrenroind").val("NRE");
		$("#RepatpaymentMode").val("NEFT-NRE");

	});

	$("#OtherBankNRE").click(function() {
		$("#nrenroind").val("NRE");
		$("#paymentMode").val("NEFT-NRE");
		$("#branchname").val('');

	});
	$('#checkbox').change(function() {
		if (!this.checked)
			$('#showtablehold').fadeOut('slow');
		else
			$('#showtablehold').fadeIn('slow');
	});

	$('#checkboxnocno').change(function() {
		if (this.checked) {
			$("select").val("NRO");
			$("#mAccountName").val().show();
			$("#vAccountNumber").val().show();
			$("#mifscCode1").val().show();
		} else {
			$("select").val("");
			$("#mAccountName").val('');
		}
	});

	$('#checkboxnocnoRepat').change(function() {
		if (this.checked) {
			$("select").val("NRO");
			$("#mRepatAccountNumber").val().show();
			$("#vRepatAccountNumber").val().show();
			$("#mRepatifscCode").val().show();
		} else {
			$("select").val("");
			$("#mRepatAccountNumber").val('');
		}
	});

	$('#checkboxnoc').change(function() {
		if (!this.checked)
			$('#showtablenoc').fadeOut('slow');
		else
			$('#showtablenoc').fadeIn('slow');
	});

	$('#checkboxnocRepat').change(function() {
		if (!this.checked)
			$('#showtablenocRepat').fadeOut('slow');
		else
			$('#showtablenocRepat').fadeIn('slow');
	});

});

$(document)
		.ready(
				function() {
					$("#allocate").show();

					$("#allocate")
							.click(
									function() {
										if ($("#newassignee").val() == ''
												|| $("#transfer").val() == ''
												|| $("#employee").val() == '') {
											alert("please enter all mandatory fields");
											return false;
										} else if ($("#newassignee").val() == $(
												"#employee").val()) {
											alert("Employee field & New Assignee field can't be same.");
											return false;
										} else {
											$("#allocate").hide();
										}
									});
				});

function myFunctioncharge() {
	var charge = document.getElementById("showcharge");

	if (charge.style.display === "none") {
		charge.style.display = "block";
	} else {
		charge.style.display = "none";
	}
}

function myFunctioncnc() {
	var cnc = document.getElementById("showcnc");

	if (cnc.style.display === "none") {
		cnc.style.display = "block";
	} else {
		cnc.style.display = "none";
	}
}

function myFunctionOne() {
	var cnc = document.getElementById("showOneRupee");

	if (cnc.style.display === "none") {
		cnc.style.display = "block";
	} else {
		cnc.style.display = "none";
	}
}

function myFunctionmed() {
	var med = document.getElementById("showshowmedical");

	if (med.style.display === "none") {
		med.style.display = "block";
	} else {
		med.style.display = "none";
	}
}

function myFunctionemp() {
	var emp = document.getElementById("showemp");

	if (emp.style.display === "none") {
		emp.style.display = "block";
	} else {
		emp.style.display = "none";
	}
}

function myFunctiondis() {
	var dis = document.getElementById("showdis");

	if (dis.style.display === "none") {
		dis.style.display = "block";
	} else {
		dis.style.display = "none";
	}
}
