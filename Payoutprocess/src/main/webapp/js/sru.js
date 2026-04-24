function getmaccountno(x) {
	x.type = "password";
}

function onChangeDisc() {

	var remarks = $("#remarks").val();

	if (remarks == "Stop Payment") {

		document.getElementById('myFirstDialog2').style.display = "block";

	} else if (remarks == "Unclaim") {

		document.getElementById('myFirstDialog1').style.display = "block";

	} else if (remarks == "otherRemarks") {

		document.getElementById('myFirstDialog3').style.display = "block";

	}

}

function dialogbox1_hide() {

	document.getElementById('show1').style.display = "none";

}

function dialogbox2_hide() {

	document.getElementById('show2').style.display = "none";

}

function dialogbox3_hide() {

	document.getElementById('show3').style.display = "none";

}

function onChangeDisc() {

	var remarks = $("#splitRemarks").val();

	if (remarks == "Stop Payment") {

		document.getElementById('myFirstDialog5').style.display = "block";

	} else if (remarks == "Unclaim") {

		document.getElementById('myFirstDialog4').style.display = "block";

	} else if (remarks == "splitotherRemarks") {

		document.getElementById('myFirstDialog6').style.display = "block";

	}

}

function dialogbox4_hide() {

	document.getElementById('show4').style.display = "none";

}

function dialogbox5_hide() {

	document.getElementById('show5').style.display = "none";

}

function dialogbox6_hide() {

	document.getElementById('show6').style.display = "none";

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

// -------------------------------------------------------------- Account Number
// Validation -------------------------------------------------------------
var paymentReasonMap = {

    // -------- LP S --------
    "EX": "LP S",
    "FLCFI": "LP S",
    "RP_FLCFI": "LP S",
    "RP_EX": "LP S",
    "CN": "LP S",
//	"CR": "LP S",
    "RP_CN": "LP S",
    "DECLNE": "LP S",
    "RP_DECLI": "LP S",
    "POSTPN": "LP S",

    // -------- LP PS --------
    "SU": "LP PS",
    "PW": "LP PS",
    "RP_SU": "LP PS",
    "RP_PW": "LP PS",
	"ISFC": "LP PS",
	"RP_ISFC": "LP PS",

    // -------- LP EO --------
   	"EO": "LP EO",
    "RP_EO": "LP EO",
	"SB":"LP EO",
	"RP_SB":"LP EO",
	"GCB":"LP EO",
	"RP_GCB":"LP EO",
	
	
	//----------------------LP_MU-----
	"MU":"LP MU",
	"RP_MU":"LP MU",
	
	//------------------LP_FR---
	
	"FRULIP":"LP FR",
	"RP_FRU":"LP FR",
	
	//--------------LP PL--------
	
	"LP":"LP PL",
	"RP_PL":"LP PL",
	
	
	//-------------------LE BR---------
	
	"AN":"LE BR",
	"RP_AN":"LE BR"
	
	
	
	
	
};

$(document)
		.ready(
				function() {

					$("#namePageremarks").hide();
					$("#trId").hide();
					$("#divOtherRemarks").hide();

					if ($("#holdCallId").val() == '') {

						$("#divHold").hide();

					} else {

						$("#divHold").show();
					}

					$("#search").click(function() {

						if ($("#policyno").val() == '') {
							$.confirm({
								title : 'Error !',
								content : 'Enter Policy Number',
								buttons : {
									OK : function() {
										return true;
									}
								}
							});
							return false;
						}

					});
					
					$("#paymentreason").change(function () {

					        var reason = $(this).val();
					        var type = paymentReasonMap[reason];

					        if (type) {
					            $("#paymenttype").val(type);
					        } else {
					            $("#paymenttype").val("");
					        }
							$("#paymenttype").prop("readonly", false);
					    });
						
						
						$("#splitPaymentReason").change(function () {

						    var reason = $(this).val();
						    var type = paymentReasonMap[reason];

						    if (type) {
						        $("#splitPaymentType").val(type);
						    } else {
						        $("#splitPaymentType").val("");
						    }
						});


					$("#vsavebtn")
							.click(
									function() {

										if ($("#yesAccSplit").is(":checked")) {

											if ($("#splitSelectChoice").val() == 'no'
													&& $('#splitNreNro').val() == 'select') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Select NRE/NRO Indication',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											else if ($('#splitNreNro').val() != 'select') {
												if ($("#splitPaymentMode")
														.val() == 'select'
														&& $(
																"#splitSelectChoice")
																.val() == 'no') {
													$
															.confirm({
																title : 'Error !',
																content : 'Please Select Payment Mode',
																buttons : {
																	OK : function() {
																		return true;
																	}
																}
															});
													return false;
												}
											}

											var splitaccno = $("#splitAccNo")
													.val();
											var splitvaccno = $("#splitVAccNo")
													.val();
											if (splitaccno != splitvaccno) {
												$
														.confirm({
															title : 'Error !',
															content : 'Account Number Not Matched',
															buttons : {
																OK : function() {
																	$(
																			'#splitAccNo')
																			.val(
																					'')
																	$(
																			'#splitVAccNo')
																			.val(
																					'')
																}
															}
														});
												return false;
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											if ($("#splitSelectChoice").val() == 'no'
													&& $('#splitAccNo').val() == '') {

												$
														.confirm({
															title : 'Error !',
															content : 'Account Number Should Not Be Empty',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;

											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											if ($('#splitPaymentMode').val() == '5'
													|| $('#splitPaymentMode')
															.val() == 'F') {
												if ($("#splitAccNo").val().length != 12
														&& $(
																"#splitSelectChoice")
																.val() == 'no') {
													$
															.confirm({
																title : 'Error !',
																content : 'Account Number must be 12 Digit',
																buttons : {
																	OK : function() {
																		$(
																				"#splitAccNo")
																				.val(
																						'');
																		$(
																				"#splitVAccNo")
																				.val(
																						'');
																	}
																}
															});
													return false;
												}
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------
											if ($("#splitSelectChoice").val() == 'no'
													&& $("#splitIfscCode")
															.val() == '') {
												$
														.confirm({
															title : 'Error !',
															content : 'IFSC Code Should Not Be Empty',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											if ($('#splitPaymentMode').val() == 'B'
													|| $('#splitPaymentMode')
															.val() == 'G') {
												if ($("#splitIfscCode").val().length != 11) {
													$
															.confirm({
																title : 'Error !',
																content : 'IFSC Code must be 11 Digit.',
																buttons : {
																	OK : function() {
																		return true;
																	}
																}
															});
													return false;
												}
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											if ($("#splitSelectChoice").val() == 'no'
													&& $("#splitFinalAmt")
															.val() == '') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Enter Final Amount',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											if ($("#splitSelectChoice").val() == 'no'
													&& $("#splitPaymentReason")
															.val() == '') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Enter Payment Reason',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											if ($("#splitBankProof").val() == 'select'
													&& $("#splitSelectChoice")
															.val() == 'no') {
												$
														.confirm({
															title : 'Error !',
															content : 'Plese Select Bank Proof',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											var splitPolicyNO = $("#policyno")
													.val();
											var splitNreNro = $("#splitNreNro")
													.val();
											var splitPaymentMode = $(
													"#splitPaymentMode").val();
											var splitAccNo = $("#splitAccNo")
													.val();
											var splitIfscCode = $(
													"#splitIfscCode").val();
											var splitFinalAmt = $(
													"#splitFinalAmt").val();
											var splitCallId = $("#callid")
													.val();
											var splitMicrCode = $(
													"#splitMicrCode").val();
											var splitMergeIfsc = $(
													"#splitMergeIfsc").val();
											var splitBankName = $(
													"#splitBankName").val();
											var splitNmCode = $("#splitNmCode")
													.val();
											var splitBranchName = $(
													"#splitBranchName").val();
											var splitProductCode = $(
													"#splitProductCode").val();
											var splitPaymentReason = $(
													"#splitPaymentReason")
													.val();
											var splitPaymentType = $(
													"#splitPaymentType").val();
											var splitRemarks = $(
													"#splitRemarks").val();
											var splitBankProof = $(
													"#splitBankProof").val();
											var Splitdiscripancytag = $(
													"#splitdiscripancytag")
													.val();
											var splitadddiscr = $(
													"#splitadddiscr").val();
											var splitlocation = $(
													"#splitlocation").val();
											var splitgroupname = $(
													"#splitgroupname").val();
											var splitassignee = $(
													"#splitassignee").val();
											var splitsubgroup = $(
													"#splitsubgroup").val();
											var splitTransactionNo = $(
													"#splitTransactionNo")
													.val();
											var splitPrnNO = $("#splitPrnNO")
													.val();
											var splitotherRemarks = $(
													"#splitotherRemarks").val();

											$
													.ajax({
														type : "GET",
														url : "/Payoutprocess/SruProcess/insertSplitPayment",
														data : {

															"splitPolicyNO" : splitPolicyNO,
															"splitNreNro" : splitNreNro,
															"splitPaymentMode" : splitPaymentMode,
															"splitAccNo" : splitAccNo,
															"splitIfscCode" : splitIfscCode,
															"splitFinalAmt" : splitFinalAmt,
															"splitCallId" : splitCallId,
															"splitMicrCode" : splitMicrCode,
															"splitMergeIfsc" : splitMergeIfsc,
															"splitBankName" : splitBankName,
															"splitNmCode" : splitNmCode,
															"splitBranchName" : splitBranchName,
															"splitProductCode" : splitProductCode,
															"splitPaymentReason" : splitPaymentReason,
															"splitPaymentType" : splitPaymentType,
															"splitRemarks" : splitRemarks,
															"splitBankProof" : splitBankProof,
															"splitdiscripancytag" : splitdiscripancytag,
															"splitadddiscr" : splitadddiscr,
															"splitlocation" : splitlocation,
															"splitgroupname" : splitgroupname,
															"splitassignee" : splitassignee,
															"splitsubgroup" : splitsubgroup,
															"splitTransactionNo" : splitTransactionNo,
															"splitPrnNO" : splitPrnNO,
															"splitotherRemarks" : splitotherRemarks

														},

														success : function(data) {

															$
																	.confirm({
																		title : 'Success',
																		content : data,
																		buttons : {
																			OK : function() {

																				document
																						.getElementById('xyz').style.display = "none";

																				return true;
																			}
																		}
																	});
															return false;
														}

													});

											return false;
										}

									});

					$('#nrenroind')
							.change(
									function() {

										if ($("#nrenroind").val() == 'select') {

											$(
													"#paymentmode option[value='select']")
													.remove();
											$("#paymentmode option[value='1']")
													.remove();
											$("#paymentmode option[value='B']")
													.remove();
											$("#paymentmode option[value='5']")
													.remove();
											$("#paymentmode option[value='E']")
													.remove();
											$("#paymentmode option[value='9']")
													.remove();
											$("#paymentmode option[value='F']")
													.remove();
											$("#paymentmode option[value='G']")
													.remove();
											$('#paymentmode')
													.append(
															'<option value="select">---- Select ----</option>');
										}

										if ($("#nrenroind").val() == 'NRE') {

											$("#paymentmode option[value='1']")
													.remove();
											$("#paymentmode option[value='B']")
													.remove();
											$("#paymentmode option[value='5']")
													.remove();
											$("#paymentmode option[value='E']")
													.remove();
											$("#paymentmode option[value='9']")
													.remove();
											$("#paymentmode option[value='F']")
													.remove();
											$("#paymentmode option[value='G']")
													.remove();
											$(
													"#paymentmode option[value='select']")
													.remove();
											$('#paymentmode')
													.append(
															'<option value="select">---- Select ----</option>');
											$('#paymentmode')
													.append(
															'<option value="F">DC-NRE</option>');
											$('#paymentmode')
													.append(
															'<option value="G">NEFT-NRE</option>');
										}

										if ($("#nrenroind").val() == 'NRO') {

											$("#paymentmode option[value='F']")
													.remove();
											$("#paymentmode option[value='G']")
													.remove();
											$("#paymentmode option[value='1']")
													.remove();
											$("#paymentmode option[value='B']")
													.remove();
											$("#paymentmode option[value='5']")
													.remove();
											$("#paymentmode option[value='E']")
													.remove();
											$("#paymentmode option[value='9']")
													.remove();
											$(
													"#paymentmode option[value='select']")
													.remove();
											$('#paymentmode')
													.append(
															'<option value="select">---- Select ----</option>');
											$('#paymentmode')
													.append(
															'<option value="1">CHEQUE</option>');
											$('#paymentmode')
													.append(
															'<option value="B">NEFT</option>');
											$('#paymentmode')
													.append(
															'<option value="5">Direct Credit</option>');
											$('#paymentmode')
													.append(
															'<option value="9">ECS</option>');
											$('#paymentmode')
													.append(
															'<option value="E">AADHAR</option>');
										}
										if ($("#nrenroind").val() == 'webReversal') {

											$("#paymentmode option[value='F']")
													.remove();
											$("#paymentmode option[value='G']")
													.remove();
											$("#paymentmode option[value='1']")
													.remove();
											$("#paymentmode option[value='B']")
													.remove();
											$("#paymentmode option[value='5']")
													.remove();
											$("#paymentmode option[value='E']")
													.remove();
											$("#paymentmode option[value='9']")
													.remove();
											$(
													"#paymentmode option[value='select']")
													.remove();
											$('#paymentmode')
													.append(
															'<option value="select">---- Select ----</option>');
											$('#paymentmode')
													.append(
															'<option value="A">EFT</option>');

										}

									});

					$('#splitNreNro')
							.change(
									function() {

										if ($("#splitNreNro").val() == 'select') {

											$(
													"#splitPaymentMode option[value='select']")
													.remove();
											$(
													"#splitPaymentMode option[value='1']")
													.remove();
											$(
													"#splitPaymentMode option[value='B']")
													.remove();
											$(
													"#splitPaymentMode option[value='5']")
													.remove();
											$(
													"#splitPaymentMode option[value='E']")
													.remove();
											$(
													"#splitPaymentMode option[value='9']")
													.remove();
											$(
													"#splitPaymentMode option[value='F']")
													.remove();
											$(
													"#splitPaymentMode option[value='G']")
													.remove();
											$('#splitPaymentMode')
													.append(
															'<option value="select">---- Select ----</option>');
										}

										if ($("#splitNreNro").val() == 'NRE') {

											$(
													"#splitPaymentMode option[value='1']")
													.remove();
											$(
													"#splitPaymentMode option[value='B']")
													.remove();
											$(
													"#splitPaymentMode option[value='5']")
													.remove();
											$(
													"#splitPaymentMode option[value='E']")
													.remove();
											$(
													"#splitPaymentMode option[value='9']")
													.remove();
											$(
													"#splitPaymentMode option[value='F']")
													.remove();
											$(
													"#splitPaymentMode option[value='G']")
													.remove();
											$(
													"#splitPaymentMode option[value='select']")
													.remove();
											$('#splitPaymentMode')
													.append(
															'<option value="select">---- Select ----</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="F">DC-NRE</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="G">NEFT-NRE</option>');
										}

										if ($("#splitNreNro").val() == 'NRO') {

											$(
													"#splitPaymentMode option[value='F']")
													.remove();
											$(
													"#splitPaymentMode option[value='G']")
													.remove();
											$(
													"#splitPaymentMode option[value='1']")
													.remove();
											$(
													"#splitPaymentMode option[value='B']")
													.remove();
											$(
													"#splitPaymentMode option[value='5']")
													.remove();
											$(
													"#splitPaymentMode option[value='E']")
													.remove();
											$(
													"#splitPaymentMode option[value='9']")
													.remove();
											$(
													"#splitPaymentMode option[value='select']")
													.remove();
											$('#splitPaymentMode')
													.append(
															'<option value="select">---- Select ----</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="1">CHEQUE</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="B">NEFT</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="5">Direct Credit</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="9">ECS</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="E">AADHAR</option>');
										}
										if ($("#splitNreNro").val() == 'webReversal') {

											$(
													"#splitPaymentMode option[value='F']")
													.remove();
											$(
													"#splitPaymentMode option[value='G']")
													.remove();
											$(
													"#splitPaymentMode option[value='1']")
													.remove();
											$(
													"#splitPaymentMode option[value='B']")
													.remove();
											$(
													"#splitPaymentMode option[value='5']")
													.remove();
											$(
													"#splitPaymentMode option[value='E']")
													.remove();
											$(
													"#splitPaymentMode option[value='9']")
													.remove();
											$(
													"#splitPaymentMode option[value='select']")
													.remove();
											$('#splitPaymentMode')
													.append(
															'<option value="select">---- Select ----</option>');
											$('#splitPaymentMode')
													.append(
															'<option value="A">EFT</option>');

										}

									});
					// --------------------------------------------------------------
					// Name match and Name not match
					// -------------------------------------------------------------

					$("#newadddiscr").hide();

					var onersName = $("#onersname").val();
					var clientName = $("#customername").val();

					$("input[name=checkName]").click(
							function() {
								if ($(this).val() == "Name Mismatch") {
									$("#newadddiscr").show();
									$("#newadddiscr").val(
											"As per client Name " + clientName
													+ " and as per oners Name "
													+ onersName
													+ " Name Mismatch.");
								} else {
									$("#newadddiscr").hide();
								}
							});

					// ------------------------------------------------Split
					// Payment----------------------------------------------------------------------------------------------------

					$("#xyz").hide();

					$("#splitPyament").click(function() {
						$("#xyz").show();
					});
					$("#close1").click(function() {
						$("#xyz").hide();
					});

					// ------------------------------------------------Radio Yes
					// No
					// Validation----------------------------------------------------------------------------------------------------

					var accountnumber = document
							.getElementById("accountnumber");
					accountnumber.type = "password";

					$("input[name='accNo']").click(function() {
						if ($("#yesAcc").is(":checked")) {
							$("#accountnumber").prop("readonly", false);
							$("#accountnumber").css("background", "#ffffff");
						} else if ($("#noAcc").is(":checked")) {
							$("#accountnumber").prop("readonly", true);
							$("#accountnumber").css("background", "#d9f6f6");
						}
					});
					$("input[name='accVNo']").click(function() {
						if ($("#yesVAcc").is(":checked")) {
							$("#Vaccountnumber").prop("readonly", false);
							$("#Vaccountnumber").css("background", "#ffffff");
						} else if ($("#noVAcc").is(":checked")) {
							$("#Vaccountnumber").prop("readonly", true);
							$("#Vaccountnumber").css("background", "#d9f6f6");
						}
					});
					$("input[name='ifsc']").click(function() {
						if ($("#yesifsc").is(":checked")) {
							$("#ifscCode").prop("readonly", false);
							$("#ifscCode").css("background", "#ffffff");
						} else if ($("#noifsc").is(":checked")) {
							$("#ifscCode").prop("readonly", true);
							$("#ifscCode").css("background", "#d9f6f6");
						}
					});
					$("input[name='finalA']").click(function() {
						if ($("#yesAmt").is(":checked")) {
							$("#finalamt").prop("readonly", false);
							$("#finalamt").css("background", "#ffffff");
						} else if ($("#noAmt").is(":checked")) {
							$("#finalamt").prop("readonly", true);
							$("#finalamt").css("background", "#d9f6f6");
						}
					});
					$("input[name='susAmt']").click(function() {
						if ($("#yesSusAmt").is(":checked")) {
							$("#suspenseamt").prop("readonly", false);
							$("#suspenseamt").css("background", "#ffffff");
						} else if ($("#noSusAmt").is(":checked")) {
							$("#suspenseamt").prop("readonly", true);
							$("#suspenseamt").css("background", "#d9f6f6");
						}
					});
					$("input[name='radioProductCode']").click(function() {
						if ($("#yesproductCode").is(":checked")) {
							$("#productcode").prop("readonly", false);
							$("#productcode").css("background", "#ffffff");
						} else if ($("#noproductCode").is(":checked")) {
							$("#productcode").prop("readonly", true);
							$("#productcode").css("background", "#d9f6f6");
						}
					});
					$("input[name='radioPaymentReason']").click(function() {
						if ($("#yesPaymentReason").is(":checked")) {
							$("#paymentreason").prop("readonly", false);
							$("#paymentreason").css("background", "#ffffff");
						} else if ($("#noPaymentReason").is(":checked")) {
							$("#paymentreason").prop("readonly", true);
							$("#paymentreason").css("background", "#d9f6f6");
						}
					});
					$("input[name='radioPaymentType']").click(function() {
						if ($("#yesPaymentType").is(":checked")) {
							$("#paymenttype").prop("readonly", false);
							$("#paymenttype").css("background", "#ffffff");
						} else if ($("#noPaymentType").is(":checked")) {
							$("#paymenttype").prop("readonly", true);
							$("#paymenttype").css("background", "#d9f6f6");
						}
					});

					$("input[name='nmCode']").click(function() {
						if ($("#yesNm").is(":checked")) {
							$("#nmcode").prop("readonly", false);
							$("#nmcode").css("background", "#ffffff");
						} else if ($("#noNm").is(":checked")) {
							$("#nmcode").prop("readonly", true);
							$("#nmcode").css("background", "#d9f6f6");
						}
					});
					// ------------------------------------------------Acc no is
					// null the all field data
					// entry----------------------------------------------------------------------------------------------------

					if ($("#accountnumber").val() == '') {

						$("#accountnumber").prop("readonly", false);
						$("#accountnumber").css("background", "#ffffff");
						$("#Vaccountnumber").prop("readonly", false);
						$("#Vaccountnumber").css("background", "#ffffff");
						$("#ifscCode").prop("readonly", false);
						$("#ifscCode").css("background", "#ffffff");
						$("#finalamt").prop("readonly", false);
						$("#finalamt").css("background", "#ffffff");
						$("#productcode").prop("readonly", false);
						$("#productcode").css("background", "#ffffff");
						$("#paymentreason").prop("readonly", false);
						$("#paymentreason").css("background", "#ffffff");
						$("#paymenttype").prop("readonly", false);
						$("#paymenttype").css("background", "#ffffff");
						$("#radiobtn").hide();
						// $("#radiobtnacc").hide();
						$("#radiobtnVacc").hide();
						$("#radiobtnifsc").hide();
						$("#radiobtnamt").hide();
						$("#radiobtncode").hide();
						$("#radiobtnreason").hide();
						$("#radiobtntype").hide();
						$("#suspenseamt").prop("readonly", false);
						$("#suspenseamt").css("background", "#ffffff");

					}

					// --------------------------------------------------------------
					// Discrepancy hide and show
					// -------------------------------------------------------------

					$("#lablediscripancy").hide();
					$("#discripancytag").hide();
					$("#othersreason").hide();
					$("#others").hide();
					$("#adddiscr").hide();
					$("#trlocation").hide();
					$("#trgrpname").hide();
					$("#trsubgrp").hide();
					$("#trassignee").hide();
					$("#onersstatus").hide();

					$("#selectchoice")
							.change(
									function() {
										if ($("#selectchoice").val() == 'yes') {
											$("#lablediscripancy").show();
											$("#discripancytag").show();
											$("#othersreason").show();
											$("#others").show();
											$("#trlocation").show();
											$("#trgrpname").show();
											$("#trsubgrp").show();
											$("#trassignee").show();
											document
													.getElementById("statusCase").value = "Discrepancy";

										} else if ($('#selectchoice').val() == 'no') {

											$("#lablediscripancy").hide();
											$("#discripancytag").hide();
											$("#othersreason").hide();
											$("#others").hide();
											$("#trlocation").hide();
											$("#trgrpname").hide();
											$("#trsubgrp").hide();
											$("#trassignee").hide();
											document
													.getElementById("statusCase").value = "Process";

										}

									});

					$("#others").click(function() {
						if ($("input[name='others']").is(":checked")) {
							$("#adddiscr").show();
						} else {
							$("#adddiscr").hide();
						}

					});

					// --------------------------------------------------------------
					// Split Discrepancy hide and show
					// -------------------------------------------------------------

					$("#splitlablediscripancy").hide();
					$("#splitdiscripancytag").hide();
					$("#splitothersreason").hide();
					$("#splitothers").hide();
					$("#splitadddiscr").hide();
					$("#splitTrlocation").hide();
					$("#splitTrgrpname").hide();
					$("#splitTrsubgrp").hide();
					$("#splitTrassignee").hide();
					// $("#onersstatus").hide();

					$("#splitSelectChoice").change(function() {
						if ($("#splitSelectChoice").val() == 'yes') {
							$("#splitlablediscripancy").show();
							$("#splitdiscripancytag").show();
							$("#splitothersreason").show();
							$("#splitothers").show();
							$("#splitTrlocation").show();
							$("#splitTrgrpname").show();
							$("#splitTrsubgrp").show();
							$("#splitTrassignee").show();
							// document.getElementById("statusCase").value =
							// "Discrepancy";

						} else if ($('#splitSelectChoice').val() == 'no') {

							$("#splitlablediscripancy").hide();
							$("#splitdiscripancytag").hide();
							$("#splitothersreason").hide();
							$("#splitothers").hide();
							$("#splitTrlocation").hide();
							$("#splitTrgrpname").hide();
							$("#splitTrsubgrp").hide();
							$("#splitTrassignee").hide();
							// document.getElementById("statusCase").value =
							// "Process";

						}

					});

					$("#splitothers").click(function() {
						if ($("input[name='splitothers']").is(":checked")) {
							$("#splitadddiscr").show();
						} else {
							$("#splitadddiscr").hide();
						}

					});

					// --------------------------------------------------------------
					// Assigned Id and Assigned name Validation
					// -------------------------------------------------------------

					$("#trlanno").hide();
					$("#tdnoc").hide();
					$("#trloandate").hide();

					$("#assigneeId").blur(function() {
						if ($('#assigneeId').val() != '') {
							$("#tdnoc").show();
						} else {
							$("#tdnoc").hide();
						}
					});

					$("input[name='noc']")
							.click(
									function() {
										if ($("#nocyes").is(":checked")) {

											$("#trlanno").show();
											$("#trloandate").show();

											$("#accountnumber").val('');
											$("#Vaccountnumber").val('');
											$("#ifscCode").val('');
											$("#mmicrCode").val('');
											$("#bankname").val('');
											$("#mergeifsc").val('');
											$("#nmcode").val('');
											$("#branchname").val('');
											$("#nrenroind").val('select');
											$("#paymentmode").val('select');

											$("#accountnumber").prop(
													"readonly", false);
											$("#accountnumber").css(
													"background", "#ffffff");
											$("#Vaccountnumber").prop(
													"readonly", false);
											$("#Vaccountnumber").css(
													"background", "#ffffff");
											$("#ifscCode").prop("readonly",
													false);
											$("#ifscCode").css("background",
													"#ffffff");

										} else if ($("#nocno").is(":checked")) {

											$("#accountnumber").prop(
													"readonly", true);
											$("#accountnumber").css(
													"background", "#d9f6f6");
											$("#Vaccountnumber").prop(
													"readonly", true);
											$("#Vaccountnumber").css(
													"background", "#d9f6f6");
											$("#ifscCode").prop("readonly",
													true);
											$("#ifscCode").css("background",
													"#d9f6f6");
											$("#nrenroind").val("NRO");

											var Str = {};
											Str["assigneeId"] = $("#assigneeId")
													.val();
											$
													.ajax({
														type : "GET",
														dataType : 'json',
														url : "/Payoutprocess/validation/fetchnonocdata",
														data : Str,
														catche : false,
														success : function(data) {
															for (var i = 0; i < data.length; i++) {

																		$(
																				"#accountnumber")
																				.val(
																						data[i].accountno),
																		$(
																				"#Vaccountnumber")
																				.val(
																						data[i].accountno),
																		$(
																				"#ifscCode")
																				.val(
																						data[i].ifsccode)
																$("#mmicrCode")
																		.val(
																				data[i].micrcode)
																$("#bankname")
																		.val(
																				data[i].bankname)
																$("#nmcode")
																		.val(
																				data[i].nmcode)
																$("#branchname")
																		.val(
																				data[i].branchname)
																$("#mergeifsc")
																		.val(
																				data[i].mergeifsc)

																let text = data[i].ifsccode;
																let ifsc = text
																		.substring(
																				0,
																				4);

																if (ifsc != "ICICI") {
																	$(
																			"#paymentmode")
																			.val(
																					"NEFT");
																} else {
																	$(
																			"#paymentmode")
																			.val(
																					"Direct Credit");
																}

															}
														}
													});
											$("#trlanno").hide();
											$("#trloandate").hide();
										}
									});

					// ================================================ Save
					// button validation
					// ================================================================================================================================================

					$("#save")
							.click(
									function() {
//										if ($("#yesAcc").is(":checked")) {
	
										if ($("#nrenroind").val() === "without Account") {
	        									return true;
	    										}

											if ($("#statusCase").val() == 'Process'
													&& $('#nrenroind').val() == 'select') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Select NRE/NRO Indication',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											if ($('#nrenroind').val() != 'select') {
												if ($("#paymentmode").val() == 'select') {
													$
															.confirm({
																title : 'Error !',
																content : 'Please Select Payment Mode',
																buttons : {
																	OK : function() {
																		return true;
																	}
																}
															});
													return false;
												}
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------
											var accno = $("#accountnumber")
																							.val();
																					var vaccno = $("#Vaccountnumber")
																							.val();
																							if ($("#statusCase").val() == 'Process'
																							    && $("#nrenroind").val() !== "without Account"
																							    && $('#accountnumber').val() == '') {

																							    $.confirm({
																							        title: 'Error !',
																							        content: 'Account Number Should Not Be Empty',
																							        buttons: {
																							            OK: function () { return true; }
																							        }
																							    });

																							    return false;
																							}
										
											if (accno != vaccno) {
												$
														.confirm({
															title : 'Error !',
															content : 'Account Number Not Matched',
															buttons : {
																OK : function() {
																	$(
																			'#accountnumber')
																			.val(
																					'')
																	$(
																			'#Vaccountnumber')
																			.val(
																					'')
																}
															}
														});
												return false;
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											if ($('#paymentmode').val() == '5'
													|| $('#paymentmode').val() == 'F') {
														if ($("#accountnumber").val().length != 12
														    && $("#statusCase").val() == 'Process'
														    && $("#nrenroind").val() !== "without Account") {
													$
															.confirm({
																title : 'Error !',
																content : 'Account Number must be 12 Digit',
																buttons : {
																	OK : function() {
																		$(
																				"#accountnumber")
																				.val(
																						'');
																		$(
																				"#Vaccountnumber")
																				.val(
																						'');
																	}
																}
															});
													return false;
												}
											}

											// ------------------------------------------------------------------------------------------------------------------------------------------------------

											if ($('#paymentmode').val() == 'B'
													|| $('#paymentmode').val() == 'G') {
												if ($("#ifscCode").val().length != 11) {
													$
															.confirm({
																title : 'Error !',
																content : 'IFSC Code must be 11 Digit.',
																buttons : {
																	OK : function() {
																		return true;
																	}
																}
															});
													return false;
												}
											}

											var ifscCode = $("#ifscCode")
													.val();

											// Check if the fifth character is
											// not
											// '0'
//											if ($("#statusCase").val() == 'Process'
//																								&& $("#ifscCode").val() == '') {
//																							$
//																									.confirm({
//																										title : 'Error !',
//																										content : 'IFSC Code Should Not Be Empty',
//																										buttons : {
//																											OK : function() {
//																												return true;
//																											}
//																										}
//																									});
//																							return false;
//																						}
//											// ------------------------------------------------------------------------------------------------------------------------------------------------------
//											                                 if (ifscCode.charAt(4) !== '0'
//																								&& $("#selectchoice").val() == "no") {
//																							$
//																									.confirm({
//																										title : 'Error!',
//																										content : 'IFSC Fifth letter should be ZERO !!',
//																										buttons : {
//																											OK : function() {
//																												return true;
//																											}
//																										}
//																									});
//
//																							return false;
//																						}
//
//											
//											                                   else if (!$("#ifscCode").val()
//																								&& $("#ifscCode").val() != '00000000000'
//																								&& $("#ifscCode").val() == "no") {
//																							$
//																									.confirm({
//																										title : 'Error!',
//																										content : 'Invalid IFSC Code!',
//																										buttons : {
//																											OK : function() {
//																												return true;
//																											}
//																										}
//																									});
//
//																							return false;
//																						}


																						if ($('#paymentmode').val() == '9') {
																							if ($("#mmicrCode").val() == '') {
																								$
																										.confirm({
																											title : 'Error !',
																											content : 'MICR Code Should Not Be Empty.',
																											buttons : {
																												OK : function() {
																													return true;
																												}
																											}
																										});
																								return false;
																							}
																							if ($("#mmicrCode").val().length != 9) {
																								$
																										.confirm({
																											title : 'Error !',
																											content : 'MICR Code Should be 9 Digit.',
																											buttons : {
																												OK : function() {
																													$(
																															"#ifscCode")
																															.val(
																																	'');
																													$(
																															"#mmicrCode")
																															.val(
																																	'');
																													$(
																															"#bankname")
																															.val(
																																	'');
																													$(
																															"#nmcode")
																															.val(
																																	'');
																												}
																											}
																										});
																								return false;
																							} 
																							else if ($("#mmicrCode")
																									.val().length == 11
																									&& $("#bankname").val() == '') {
																								$("#mmicrCode").next()
																										.focus();
																								return false;
																							}
																							return true;
																						}	

											// ------------------------------------------------------------------------------------------------------------------------------------------------------
													
											if ($("#statusCase").val() == 'Process'
													&& $("#finalamt").val() == '') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Enter Final Amount',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

											if ($("#statusCase").val() == 'Process'
													&& $("#paymentreason")
															.val() == '') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Enter Payment Reason',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if ($("#statusCase").val() == 'Process'
													&& $("#PaymentType")
															.val() == '') {
												$
														.confirm({
															title : 'Error !',
															content : 'Please Enter PaymentType',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

//											else if (!$("#mergeifsc").val()
//													&& $("#mergeifsc").val() != '00000000000'
//													&& $("#selectchoice").val() == "no") {
//												$
//														.confirm({
//															title : 'Error!',
//															content : 'Invalid Merge IFSC Code!',
//															buttons : {
//																OK : function() {
//																	return true;
//																}
//															}
//														});
//
//												return false;
//											}

//											else if ($("#mergeifsc").val().length != 11
//													&& $("#selectchoice").val() == "no") {
//
//												$
//														.confirm({
//															title : 'Error!',
//															content : 'Please enter valid Merge IFSC code it should be 11 digit!!!',
//															buttons : {
//																OK : function() {
//																	return true;
//																}
//															}
//														});
//
//												return false;
//											}
											// ------------------------------------------------------------------------------------------------------------------------------------------------------

//										}
									});

//					$("#chequeType")
//							.blur(
//									function() {
//										var chequetype = $("#chequeType").val();
//										var Str = {
//											"chequetype" : chequetype
//										}; // name madhli value
//										$
//												.ajax({
//													type : "GET",
//													dataType : 'json',
//													url : "/Payoutprocess/freelook/getchequeDetails",
//													data : Str,
//													cache : false,
//													success : function(data) {
//																$("#gateway")
//																		.val(
//																				data.gateway),
//																$("#nmcode")
//																		.val(
//																				data.nmcode)
//													},
//													error : function(e) {
//																$("#gateway")
//																		.val(''),
//																$("#nmcode")
//																		.val('')
//
//														e
//													}
//
//												});
//									});
//
//					$("#clientid").attr('maxlength', '8');
//					$("#assigneeId").attr('maxlength', '8');
//					$("#ifscCode").attr('maxlength', '11');
//
//				});


$("#chequeType").change(function () {

    var chequetype = $("#chequeType").val();

    if (!chequetype) {
        return;
    }

    var Str = {
        "chequetype": chequetype
    };

    $.ajax({
        type: "GET",
        dataType: 'json',
        url: "/Payoutprocess/freelook/getchequeDetails",
        data: Str,
        cache: false,

        success: function (data) {

            // gateway set karo (ye change ho sakta hai)
            if (data && data.gateway) {
                $("#gateway").val(data.gateway);
            }

            // 🔥 MAIN FIX: nmcode overwrite mat karo
            if (!$("#nmcode").val()) {
                if (data && data.nmcode) {
                    $("#nmcode").val(data.nmcode);
                }
            }

        },

        error: function (e) {
            console.log("API Error:", e);
        }
    });
});
    // Max length validations
    $("#clientid").attr('maxlength', '8');
    $("#assigneeId").attr('maxlength', '8');
    $("#ifscCode").attr('maxlength', '11');

});

function fetchlocation() {
	var Str = {};
	Str["location"] = $("#location").val();
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/Payoutprocess/validation/fetchlocation",
		data : Str,
		catche : false,
		success : function(data) {
			for (var i = 0; i < data.length; i++) {

				$("#groupname").val(data[i].groupname), $("#assigne").val(
						data[i].assignee), $("#subgroup").val(data[i].subgroup)

			}
		}
	});

}

function fetchlocation1() {
	var Str = {};
	Str["Splitlocation"] = $("#splitlocation").val();
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/Payoutprocess/SruProcess/fetchlocation",
		data : Str,
		catche : false,
		success : function(data) {
			for (var i = 0; i < data.length; i++) {

				$("#splitgroupname").val(data[i].splitgroupname), $(
						"#splitassignee").val(data[i].splitassignee), $(
						"#splitsubgroup").val(data[i].splitsubgroup)

			}
		}
	});

}

function getIfscDetails(x) {
	var ifsc = x.value;

	if (ifsc.length == 11) {

		$.get("/Payoutprocess/validation/getIfscDetails", {
			"ifsc" : ifsc
		}, function(data) {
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

				document.getElementById("mmicrCode").value = data.micrcode;
				document.getElementById("bankname").value = data.bankname;
				document.getElementById("nmcode").value = data.nmcode;
				document.getElementById("mergeifsc").value = data.mergeifsc;
				document.getElementById("branchname").value = data.branchname;

			}
		});

	}
}   




// function getIfscDetails(x) {
// var ifsc = x.value;
//
// // Check if IFSC code starts with "ICIC"
// if (ifsc.startsWith("ICIC")) {
// $("#mmicrCode").val('');
// $("#bankname").val('ICICI BANK');
// $("#nmcode").val('000229000');
// $("#mergeifsc").val('');
// $("#branchname").val('');
// } else if (ifsc.length == 11) {
// $.get("/Payoutprocess/validation/getIfscDetails", {
// "ifsc" : ifsc
// }, function(data) {
// if (!data) {
// $.confirm({
// title : 'Error !',
// content : 'Invalid Dc Mode',
// buttons : {
// OK : function() {
// $("#ifscCode").val('');
// $("#mmicrCode").val('');
// $("#bankname").val('');
// $("#nmcode").val('');
// $("#mergeifsc").val('');
// $("#branchname").val('');
// }
// }
// });
// return false;
// } else {
// $("#mmicrCode").val(data.micrcode);
// $("#bankname").val(data.bankname);
// $("#nmcode").val(data.nmcode);
// $("#mergeifsc").val(data.mergeifsc);
// $("#branchname").val(data.branchname);
// }
// });
// }
// }

function getsplitIfscCode(x) {
	var splitIfsc = x.value;

	if (splitIfsc.length == 11) {

		$
				.get(
						"/Payoutprocess/SruProcess/getIfscDetails",
						{
							"splitIfsc" : splitIfsc
						},
						function(data) {
							if (!data) {
								$.confirm({
									title : 'Error !',
									content : 'Invalid Dc Mode',
									buttons : {
										OK : function() {

											$("#splitIfscCode").val('');
											$("#splitMicrCode").val('');
											$("#splitBankName").val('');
											$("#splitNmCode").val('');
											$("#splitMergeIfsc").val('');
											$("#splitBranchName").val('');
										}
									}
								});
								return false;
							} else {

								document.getElementById("splitMicrCode").value = data.micrcode;
								document.getElementById("splitBankName").value = data.bankname;
								document.getElementById("splitNmCode").value = data.nmcode;
								document.getElementById("splitMergeIfsc").value = data.mergeifsc;
								document.getElementById("splitBranchName").value = data.branchname;
							}
						});

	}
}


var amountPopupShown = false;

function checkAmountMismatch() {

    var suspenseAmt = $("#suspenseamt").val();
    var finalAmt    = $("#finalamt").val();

    if (!suspenseAmt || !finalAmt) return;

    suspenseAmt = parseFloat(suspenseAmt);
    finalAmt    = parseFloat(finalAmt);

    if (isNaN(suspenseAmt) || isNaN(finalAmt)) return;

    if (suspenseAmt !== finalAmt && !amountPopupShown) {

        amountPopupShown = true;

        $.confirm({
            title: 'Error !',
            content: 'Suspense Amount and Final Amount mismatch',
            buttons: {
                OK: function () {
                    amountPopupShown = false;
                }
            }
        });
    }
}
$(document).ready(function () {
    checkAmountMismatch();
});
