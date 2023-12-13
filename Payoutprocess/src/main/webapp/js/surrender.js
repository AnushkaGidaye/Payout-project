$(document)
		.ready(
				function() {

					$("#executebtn").hide();

					if ($("#dropdownfiles").length === '2') {
						$("#executebtn").show();

					}

					$("#mifscCode").attr('maxlength', '11');
					$("#iFSC").attr('maxlength', '11');
					$("#vPolicyNo").attr('maxlength', '8');

					$("#sav")
							.click(
									function() {

										var status = $("#currentstatus").val();

										// alert("status" +

										var x = document
												.getElementById("accNoNominee");
										var y = document
												.getElementById("vaccnumber");

										var mobNumber = $('#mobileno').val();
										var emailid = $("#emailid").val();
										var rege = /^([A-Za-z0-9_\-\.\*])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;

										var partneramount = parseInt($(
												"#payablePartner").val());
										var payableNomineeamount = parseInt($(
												"#payableNominee").val());

										var a = document
												.getElementById("payableNominee");
										var b = document
												.getElementById("reverifypayableNominee");
										var policyno = $("#policyNo").val();
										var reg1 = /^[A-Z]{4}0[A-Z0-9]{6}$/;

										if ($("#clientType").val() == ""
												&& $("#selectchoice").val() == "no") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter clientType!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#vPolicyNo").val() == ""
												&& $("#selectchoice").val() == "no") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter vPolicyNo!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#vPolicyNo").val().length != 8
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please enter valid Policy No it should be 8 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										} else if ($("#nrenroind").val() == ""
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter nrenroind!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										} else if ($("#directcredit").val() == "select"
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter directcredit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										} else if ($("#vAccountNumber").val() == ""
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter vAccountNumber!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

										else if ($("#mifscCode").val() == ""
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter mifscCode!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

										else if ($("#mifscCode").val().length != 11
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please enter valid IFSC code it should be 11 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

										else if (!$("#mifscCode").val()
												&& $("#mifscCode").val() != '00000000000'
												&& $("#selectchoice").val() == "no") {
											$.confirm({
												title : 'Error!',
												content : 'Invalid IFSC Code!',
												buttons : {
													OK : function() {
														return true;
													}
												}
											});

											return false;
										}

										else if ($("#vPolicyNo").val() != $(
												"#rpolicyno").val()
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Policy number is Not Match !!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

										else if ($("#mAccountNumber").val() != $(
												"#vAccountNumber").val()
												&& $("#selectchoice").val() == "no") {

											$
													.confirm({
														title : 'Error!',
														content : 'Account No. is Not Match !!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

										var ifscCode = $("#mifscCode").val();

										// Check if the fifth character is not
										// '0'
										if (ifscCode.charAt(4) !== '0'
												&& $("#selectchoice").val() == "no") {
											$
													.confirm({
														title : 'Error!',
														content : 'IFSC Fifth letter should be ZERO !!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

									});

					$("#mifscCode")
							.blur(
									function() {
										var ifccode = $("#mifscCode").val();
										var Str = {
											"ifscCode" : ifccode
										}; // name madhli value
										$
												.ajax({
													type : "GET",
													dataType : 'json',
													url : "/Payoutprocess/Cheque/getIfscDetails",
													data : Str,
													cache : false,
													success : function(data) {
																$("#mergeifsc")
																		.val(
																				data.mergeIfsc),
																$("#mnmCode")
																		.val(
																				data.newNM)

													},
													error : function(e) {
																$("#mergeifsc")
																		.val(''),
																$("#mnmCode")
																		.val('')

														e
													}

												});
									});

					$("#holdbtn").hide();
					$("#cncbtn").hide();
					$("#totelcbtn").hide();
					$("#centralChoice").change(function() {

						var selectedValue = $("#centralChoice").val();

						if (selectedValue == 'CNC') {
							$("#choose, #upload").hide();
							$("#cncbtn").show();
							$("#holdbtn").hide();
							$("#totelcbtn").hide();
						} else if (selectedValue == 'Hold File') {
							$("#choose, #upload").hide();
							$("#holdbtn").show();
							$("#cncbtn").hide();
							$("#totelcbtn").hide();
						} else if (selectedValue == 'TOT Electronic') {
							$("#choose, #upload").hide();
							$("#holdbtn").hide();
							$("#cncbtn").hide();
							$("#totelcbtn").show();
						} else {
							$("#choose, #upload").show();
							$("#cncbtn, #holdbtn").hide();
							$("#totelcbtn").hide();
						}
					});

					// -----------------------------------------------------------
					// Payment Validation
					// --------------------------------------------------------------

					$("#Vpolicyno").attr('maxlength', '8');
					$('#ifscCode').prop('readonly', true);
					$('#paymentmode')
							.change(
									function() {
										if ($('#paymentmode').val() == '5') {
											var dc = $('#paymentmode').val();
											$
													.get(
															"/Payoutprocess/validation/getpaymentmode",
															{
																"dc" : dc
															},
															function(data) {
																if (!data) {
																	$
																			.confirm({
																				title : 'Error !',
																				content : 'Invalid Dc Mode',
																				buttons : {
																					OK : function() {
																						$(
																								"#bankname")
																								.val(
																										'');
																						$(
																								"#branchname")
																								.val(
																										'');
																						$(
																								"#nmcode")
																								.val(
																										'');
																						$(
																								"#ifscCode")
																								.val(
																										'');
																						$(
																								"#mmicrCode")
																								.val(
																										'');
																					}
																				}
																			});
																	return false;
																} else {

																	$(
																			"#bankname")
																			.val(
																					data.bankname);
																	$(
																			"#branchname")
																			.val(
																					data.branchname);
																	$("#nmcode")
																			.val(
																					data.nmcode);
																	$(
																			"#ifscCode")
																			.val(
																					data.ifsccode);
																	$(
																			"#mmicrCode")
																			.val(
																					data.micrcode);
																	$(
																			'#ifscCode')
																			.prop(
																					'readonly',
																					true);
																	$(
																			'#ifscCode')
																			.css(
																					'background',
																					"#d9f6f6");
																}
															});
										} else {
											$("#accountnumber").attr(
													'maxlength', '50');
											$("#Vaccountnumber").attr(
													'maxlength', '50');
											$("#accountnumber").val('');
											$("#Vaccountnumber").val('');
											$("#bankname").val('');
											$("#nmcode").val('');
											$("#mmicrCode").val('');
											$("#ifscCode").val('');
										}

										// ------------------------------------------------------------------------------------------------------------------------------------------------------

										if ($('#paymentmode').val() == 'F') {
											var dc = $('#paymentmode').val();
											$
													.get(
															"/Payoutprocess/validation/getpaymentmode",
															{
																"dc" : dc
															},
															function(data) {
																if (!data) {
																	$
																			.confirm({
																				title : 'Error !',
																				content : 'Invalid Dc Mode',
																				buttons : {
																					OK : function() {
																						$(
																								"#bankname")
																								.val(
																										'');
																						$(
																								"#nmcode")
																								.val(
																										'');
																						$(
																								"#branchname")
																								.val(
																										'');
																					}
																				}
																			});
																	return false;
																} else {
																	document
																			.getElementById("bankname").value = data.bankName;
																	document
																			.getElementById("nmcode").value = data.mnmCode;
																	document
																			.getElementById("branchname").value = data.branchname;
																}
															});
										} else {
											$("#accountnumber").attr(
													'maxlength', '50');
											$("#Vaccountnumber").attr(
													'maxlength', '50');
											document
													.getElementById("accountnumber").value = "";
											document
													.getElementById("Vaccountnumber").value = "";
											document.getElementById("bankname").value = "";
											document.getElementById("nmcode").value = "";
											document
													.getElementById("mmicrCode").value = "";
											document.getElementById("ifscCode").value = "";
										}

										// ------------------------------------------------------------------------------------------------------------------------------------------------------

										if ($('#paymentmode').val() == 'B'
												|| $('#paymentmode').val() == 'G'
												|| $('#paymentmode').val() == 'A') {
											$("#ifscCode").attr('maxlength',
													'11');
											$('#ifscCode').prop('readonly',
													false);
										} else {
											$("#ifscCode").attr('maxlength',
													'50');
											$('#ifscCode').prop('readonly',
													true);
										}

										if ($('#paymentmode').val() == '9') {
											$('#mmicrCode').prop('readonly',
													false);
											$("#mmicrCode").attr('maxlength',
													'9');
										} else {
											$('#mmicrCode').prop('readonly',
													true);
											document
													.getElementById("accountnumber").value = "";
											document
													.getElementById("Vaccountnumber").value = "";
											document.getElementById("bankname").value = "";
											document.getElementById("nmcode").value = "";
											document
													.getElementById("mmicrCode").value = "";
											document.getElementById("ifscCode").value = "";
										}

										if ($('#paymentmode').val() == '1') {
											$('#accountnumber').prop(
													'readonly', true);
											$('#Vaccountnumber').prop(
													'readonly', true);
										} else {
											$('#accountnumber').prop(
													'readonly', false);
											$('#Vaccountnumber').prop(
													'readonly', false);
										}
									});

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

					$('#selectchoicexyz').change(function() {
						if ($(this).val() == "yes") {
							$('#reasonsdisxyz').fadeIn('slow');
						} else if ($(this).val() == "no") {
							$('#reasonsdisxyz').fadeOut('slow');
						}
					});
					$('#selectchoicexyz').change(function() {
						if ($(this).val() == "yes") {
							$('#remarksxyz').val('Discrepancy');
						} else if ($(this).val() == "no") {
							$('#remarksxyz').val('Process');
						}
					});

					$('#mAccount').change('click', function() {
						$(this).attr('type', 'password');
					});

					$("#showcnc").hide();
					$("#showshowmedical").hide();
					$("#showOneRupee").hide();
					$("#showdis").hide();
					$("#showdisxyz").hide();

					$("#newadddiscr").hide();

					$("#ICICIBank").click(function() {
						$("#mAccountNumber").attr("maxlength", 12);
						$("#vAccountNumber").attr("maxlength", 12);
						$("#mifscCode").val("ICIC0000001");
						$("#bankname").val("ICICI Bank");
						$("#mnmCode").val("000229000");
						$("#paymentMode").val("Direct Credit");
						$("#nrenroind").val("NRO");
						$("#branchname").val("ICICI main");

					});

					$("#ICICIBankxyz").click(function() {
						$("#mAccountNumberxyz").attr("maxlength", 12);
						$("#vAccountNumberxyz").attr("maxlength", 12);
						$("#mifscCodexyz").val("ICIC0000001");
						$("#banknamexyz").val("ICICI Bank");
						$("#mnmCodexyz").val("000229000");
						$("#paymentModexyz").val("Direct Credit");
						$("#nrenroindxyz").val("NRO");
						$("#branchnamexyz").val("ICICI main");

					});

					$("#vAccountNumber")
							.on(
									'input',
									function() {

										if ($("#vAccountNumber").val() == $(
												"#mAccountNumber").val()) {

											passwordMsg.innerText = "Account number is match";

										} else {

											passwordMsg.innerText = "Account number is different";

										}

									});

					$("#vPolicyNo").on('input', function() {

						if ($("#vPolicyNo").val() == $("#rpolicyno").val()) {

							policyMsg.innerText = "Policy number is match";

						} else {

							policyMsg.innerText = "Policy number is different";

						}

					});

					$("#vAccountNumberxyz")
							.on(
									'input',
									function() {

										if ($("#vAccountNumberxyz").val() == $(
												"#mAccountNumberxyz").val()) {

											passwordMsgxyz.innerText = "Account number is match";

										} else {

											passwordMsgxyz.innerText = "Account number is different";

										}

									});

					$("#vPolicyNoxyz")
							.on(
									'input',
									function() {

										if ($("#vPolicyNoxyz").val() == $(
												"#rpolicynoxyz").val()) {

											policyMsgxyz.innerText = "Policy number is match";

										} else {

											policyMsgxyz.innerText = "Policy number is different";

										}

									});

					var $input1 = $("#lppsAmount");
					var $input2 = $("#nREAmountss");
					var $resultField = $("#nROAmountss");

					// Attach an event handler to the input fields
					$input1.on("input", calculateResult);
					$input2.on("input", calculateResult);

					// Function to calculate and update the result
					function calculateResult() {
						var value1 = parseFloat($input1.val());
						var value2 = parseFloat($input2.val());

						if (isNaN(value1) && isNaN(value2)) {
							$resultField.val(""); // Both input fields are
							// empty, set the result
							// field to an empty string
						} else {
							var result = (isNaN(value1) ? 0 : value1)
									- (isNaN(value2) ? 0 : value2);
							$resultField.val(result);
						}

						if (value1 - value2 === 0) {
							$resultField.val(""); // Both input fields are
							// empty, set the result
							// field to an empty string
						}
					}

					// ////////////////////////////////////////////////////

					$("#xyz").hide();

					$("#splitPyament").click(function() {
						$("#xyz").show();
					});
					$("#close1").click(function() {
						$("#xyz").hide();
					});

					// /////////////////////////////////////////////
					$("#splitPyament").on('input', function() {

						if ($("#lppsAmount").val() == $("#nREAmountss").val()) {

							$("#splitPyament").hide();

						} else {

							$("#splitPyament").show();

						}
					});

					// ////////////////////////
					$("#nROAmountss").change(function() {
						if ($("#nROAmountss").val() === '') {
							$("#splitPyament").hide();
						} else {
							$("#splitPyament").show();
						}
					});

				});

function getIfscDetails(x) {
	var ifsc = x.value;
	if (ifsc.length == 11) {
		if ($('#paymentmode').val() == 'B' || $('#paymentmode').val() == 'G') {
			$
					.get(
							"/Payoutprocess/validation/getIfscDetails",
							{
								"ifsc" : ifsc
							},
							function(data) {
								if (!data) {
									$.confirm({
										title : 'Error !',
										content : 'Invalid Dc Mode',
										buttons : {
											OK : function() {
												$("#ifscCode").val('');
												$("#mmicrCode").val('');
												$("#bankname").val('');
												$("#nmcode").val('');
												$("#mergeifsc").val('');
												$("#branchname").val('');
											}
										}
									});
									return false;
								} else {
									$('#mmicrCode').prop('readonly', true);
									document.getElementById("mmicrCode").value = data.micrcode;
									document.getElementById("bankname").value = data.bankname;
									document.getElementById("nmcode").value = data.nmcode;
									document.getElementById("mergeifsc").value = data.mergeifsc;
									document.getElementById("branchname").value = data.branchname;
								}
							});
		}
	}
}
// ------------------------------------------GetIFSC For
// Loan-----------------------------

// -------------------------------------------------------------- Fetch Micr
// Data -------------------------------------------------------------

function getMicrDetails(x) {
	var micr = x.value;

	if (micr.length == 9) {
		if ($('#paymentmode').val() == '9') {
			$.get("/Payoutprocess/validation/getIfscDetails", {
				"micr" : micr
			}, function(data) {
				if (!data) {
					$.confirm({
						title : 'Error !',
						content : 'invalid MICR code',
						buttons : {
							OK : function() {
								$("#mmicrCode").val('');
								$("#bankname").val('');
								$("#nmcode").val('');
								$("#branchname").val('');
							}
						}
					});
					return false;
				} else {
					$("#bankname").val(data.bankName);
					$("#nmcode").val(data.mnmCode);
					$("#branchname").val(data.branchname);
				}

			});
		}
	}
}

// -------------------------------------------------------------- Account Number
// Validation -------------------------------------------------------------

var specialKeys = new Array();
specialKeys.push(8); // Backspace
specialKeys.push(9); // Tab
specialKeys.push(46); // Delete
specialKeys.push(36); // Home
specialKeys.push(35); // End
specialKeys.push(37); // Left
specialKeys.push(39); // Right

function IsAlphaNumeric(e) {
	var keyCode = e.keyCode == 0 ? e.charCode : e.keyCode;
	var ret = ((keyCode >= 48 && keyCode <= 57)
			|| (keyCode >= 65 && keyCode <= 90)
			|| (keyCode >= 97 && keyCode <= 122) || (specialKeys
			.indexOf(e.keyCode) != -1 && e.charCode != e.keyCode));
	if (ret == false) {
		$.confirm({
			title : 'Error !',
			content : 'Special Characters Not Allowed',
			buttons : {
				OK : function() {
					return true;
				}
			}
		});
		return false;
	}
}

function getmaccountno(x) {
	x.type = "password";
}

$(document)
		.ready(
				function() {

					$("#mifscCode")
							.blur(
									function() {
										var ifccode = $("#mifscCode").val();
										var Str = {
											"ifscCode" : ifccode
										}; // name madhli value
										$
												.ajax({
													type : "GET",
													dataType : 'json',
													url : "/Payoutprocess/Cheque/getIfscDetails",
													data : Str,
													cache : false,
													success : function(data) {
																$("#mergeifsc")
																		.val(
																				data.mergeIfsc),
																$("#mnmCode")
																		.val(
																				data.newNM)

													},
													error : function(e) {
																$("#mergeifsc")
																		.val(''),
																$("#mnmCode")
																		.val('')

														e
													}

												});
									});

					$(".save")
							.click(
									function() {

										if ($("#selectchoice").val() == 'yes') {
											$("#mAccountNumber").val("");
											$("#vAccountNumber").val("");
											$("#mifscCode").val("");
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
													"input[name='discrepancyTag']")
													.is(":checked")
													|| $(
															"input[name='othersreason']")
															.is(":checked")) {
												// return true;
											} else {
												// alert("error");
												alert("Please select Discrepancy");
												return false;
											}

										}

										if ($('#selectchoicexyz').val() == 'yes') {

											if ($(
													"input[name='discrepancyTagxyz']")
													.is(":checked")
													|| $(
															"input[name='othersreasonxyz']")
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

										if ($("input[name='discrepancyTag']")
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

										if ($("input[name='discrepancyTagxyz']")
												.is(":checked")
												|| $("input[name='othercheck']")
														.is(":checked")) {
											if ($('#selectchoicexyz').val() == 'yes') {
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
											if ($("#mAccountNumber").val() == '') {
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
														.getElementById("mifscCode").value = "";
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
											if ($("#mifscCode").val() == ''
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("IFSC Code Should Not Be Empty!!!");
												return false;
											}

											if ($("#mifscCode").val().length != 11
													&& $("#remarks").val() == 'Process'
													&& !$("input[id='reverse']")
															.is(":checked")) {
												alert("IFSC Code Should be 11 digit!!!");
												document
														.getElementById("mifscCode").value = "";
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

										return true;
									});

					$("#refresh").click(function() {
						$("#mAccountNumber").val('');
						$("#vAccountNumber").val('');
						$("#mifscCode").val('');
						$("#bankName").val('');
						$("#mnmCode").val('');
						$("#paymentMode").val('');
						$("#nrenroind").val('');
						// $("#branchname").val('');
						// $("#assigneeId").val('');
						// $("assigneeName").val('');
						// $("clientId").val('');
						$("#mergeifsc").val('');
						// $("bankName").val('');
						$("#mnmCode").val('');
						// $("branchname").val('');

					});
				});

$(document).ready(function() {
	$("#ICICIBankNRE").click(function() {
		$("#mAccountNumber").attr("maxlength", 12);
		$("#vAccountNumber").attr("maxlength", 12);
		$("#nrenroind").val("NRE");
		$("#paymentMode").val("Direct-NRE");
		$("#mifscCode").val("ICIC0000001");
		$("#bankname").val("ICICI Bank");
		$("#mnmCode").val("000229000");
		$("#branchname").val("ICICI main");

	});
});

$(document).ready(function() {
	$("#OtherBank").click(function() {
		$("#nrenroind").val("NRO");
		$("#paymentMode").val("NEFT");
		$("#branchname").val("");
		$("#mnmCode").val("");
		$("#bankname").val("");
		$("#mifscCode").val("");

	});
});

$(document).ready(function() {
	$("#OtherBankNRE").click(function() {
		$("#nrenroind").val("NRE");
		$("#paymentMode").val("NEFT-NRE");
		$("#branchname").val("");
		$("#mnmCode").val("");
		$("#bankName").val("");
		$("#mifscCode").val("");

	});
});

$(document).ready(function() {
	$("#ICICIBankNRExyz").click(function() {
		$("#mAccountNumberxyz").attr("maxlength", 12);
		$("#vAccountNumberxyz").attr("maxlength", 12);
		$("#nrenroindxyz").val("NRE");
		$("#paymentModexyz").val("Direct-NRE");
		$("#mifscCodexyz").val("ICIC0000001");
		$("#bankNamexyz").val("ICICI Bank");
		$("#mnmCodexyz").val("000229000");
		$("#branchnamexyz").val("ICICI main");

	});
});

$(document).ready(function() {
	$("#OtherBankxyz").click(function() {
		$("#nrenroindxyz").val("NRO");
		$("#paymentModexyz").val("NEFT");
		$("#branchnamexyz").val("");
		$("#mnmCodexyz").val("");
		$("#bankNamexyz").val("");
		$("#mifscCodexyz").val("");

	});
});

$(document).ready(function() {
	$("#OtherBankNRExyz").click(function() {
		$("#nrenroindxyz").val("NRE");
		$("#paymentModexyz").val("NEFT-NRE");
		$("#branchnamexyz").val("");
		$("#mnmCodexyz").val("");
		$("#bankNamexyz").val("");
		$("#mifscCodexyz").val("");

	});
});

$(document).ready(function() {
	$('#checkbox').change(function() {
		if (!this.checked)
			$('#showtablehold').fadeOut('slow');
		else
			$('#showtablehold').fadeIn('slow');
	});
});

$(document).ready(function() {
	$('#checkboxnocno').change(function() {
		if (this.checked) {
			$("select").val("NRO");
			$("#mAccountName").val().show();
			$("#vAccountNumber").val().show();
			$("#mifscCode").val().show();
		} else {
			$("select").val("");
			$("#mAccountName").val('');
		}
	});
});

$(document).ready(function() {
	$('#checkboxnocnoxyz').change(function() {
		if (this.checked) {
			$("select").val("NRO");
			$("#mAccountName").val().show();
			$("#vAccountNumber").val().show();
			$("#mifscCode").val().show();
		} else {
			$("select").val("");
			$("#mAccountName").val('');
		}
	});
});

// $(document).ready(function() {
// $('#checkboxnocxyz').change(function() {
// if (this.checked) {
// $("select").val("NRO");
// $("#mAccountName").val().show();
// $("#vAccountNumber").val().show();
// $("#mifscCode").val().show();
// } else {
// $("select").val("");
// $("#mAccountName").val('');
// }
// });
// });

/*
 * $(document).ready(function(){ $('#checkboxnocno').change(function(){ if
 * (this.checked) { $("select").val("NRO"); $("#mAccountNumber").val().show(); }
 * if (!this.checked) { $("select").val(""); $("#mAccountNumber").val(""); } });
 * 
 * });
 */

$(document).ready(function() {
	$('#checkboxnoc').change(function() {
		if (!this.checked)
			$('#showtablenoc').fadeOut('slow');
		else
			$('#showtablenoc').fadeIn('slow');
	});
});

$(document).ready(function() {
	$('#checkboxnocxyz').change(function() {
		if (!this.checked)
			$('#showNOCxyz').fadeOut('slow');
		else
			$('#showNOCxyz').fadeIn('slow');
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

function myFunctiondisxyz() {
	var dis = document.getElementById("showdisxyz");

	if (dis.style.display === "none") {
		dis.style.display = "block";
	} else {
		dis.style.display = "none";
	}
}
