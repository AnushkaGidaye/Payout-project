$(document)
		.ready(
				function() {

					$("input[name='accidental']").click(function() {
						if ($("#accidentalno").is(":checked")) {

							// alert("You have selected Non-Accidental Death
							// Cause !!!");

							$("#MAHC").hide();
							$("#MAHC1").hide();
							$("#MAHC2").hide();
							$("#FirPmr").hide();
							$("#FirPmr1").hide();
							$("#FirPmrr2").hide();
							$("#OtherDocs").hide();
							$("#OtherDocs1").hide();
							$("#OtherDocs2").hide();

						} else {

							// alert("You have selected Accidental Death Cause
							// !!!");

							$("#MAHC").show();
							$("#MAHC1").show();
							$("#MAHC2").show();
							$("#FirPmr").show();
							$("#FirPmr1").show();
							$("#FirPmrr2").show();
							$("#OtherDocs").show();
							$("#OtherDocs1").show();
							$("#OtherDocs2").show();
						}
					});

					// document.getElementById('ldrdoc').style.display = "none";

					$("#ldrdoc").hide();
					$("#ss").attr("disabled", true);
					$("#clientIdNominee").attr('maxlength', '8');
					$("#ifscNominee").attr('maxlength', '11');
					$("#iFSC").attr('maxlength', '11');
					$("#mobileno").attr('maxlength', '10');
					$("#verifiedifscNominee").attr('maxlength', '11');
					$("#postcode").attr('maxlength', '6');
					$("#clientid").attr('maxlength', '8');

					$("#dob").datepicker({
						changeMonth : true,
						changeYear : true,
						dateFormat : 'dd-M-yy',
						yearRange : '1940:2022',
					});

					$("#vsavebtn").click(function() {
						var today = new Date();
						var nowyear = today.getFullYear();
						var nowmonth = today.getMonth();
						var nowday = today.getDate();
						var b = document.getElementById('dob').value;
						// alert(b);

						var birth = new Date(b);

						var birthyear = birth.getFullYear();
						var birthmonth = birth.getMonth();
						var birthday = birth.getDate();

						var age = nowyear - birthyear;
						var age_month = nowmonth - birthmonth;
						var age_day = nowday - birthday;

						if (age < 18) {
							alert("MINOR nominee need apointee")
							return false;
						}

					});

					$("#vsavebtn")
							.click(
									function() {
										var policyno = $("#policyno").val();
										var salutation = $("#salutation").val();
										// var gender =
										// $("input[name='gender']").val();
										var gender = $(
												"input[type='radio'][name='gender']:checked")
												.val();
										var Mstatus = $(
												"input[type='radio'][name='mstatus']:checked")
												.val();

										// var Mstatus =
										// $("input[name='Mstatus']").val();
										var gname = $("#gname").val();
										var sname = $("#sname").val();
										var dob = $("#dob").val();
										var natinality = $("#natinality").val();
										var road = $("#road").val();
										var area = $("#area").val();
										var Landmark = $("#Landmark").val();
										var postcode = $("#postcode").val();
										var city = $("#city").val();
										var country = $("#country").val();
										var busres = $("#busres").val();
										var resstate = $("#resstate").val();
										var cdoctor = $("#cdoctor").val();
										var emailpref = $("#emailpref").val();
										var soe = $("#soe").val();
										var clientid = $("#clientid").val();
										// var mobileno = $("#mobileno").val();
										// var emailid = $("#emailid").val();

										if ($("#postcode").val().length != '6'
												&& $("#postcode").val() != "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Post Code should be 6 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;

										}

										else if ($("#clientid").val().length != '8'
												&& $("#clientid").val() != "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Client Id should be 8 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;

										}

										else if (policyno == ""
												|| salutation == ""
												|| gender == ""
												|| Mstatus == "" || gname == ""
												|| sname == "" || dob == ""
												|| natinality == ""
												|| road == "" || area == ""
												|| Landmark == ""
												|| postcode == "" || city == ""
												|| country == ""
												|| busres == ""
												|| resstate == ""
												|| cdoctor == ""
												|| emailpref == "" || soe == ""
												|| clientid == "") {
											$
													.confirm({
														title : 'Error!',
														content : "Fields Can't Be Empty!!!",
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else {
											$
													.ajax({
														type : "GET",
														url : "/partnerclaim/otherpartner/clientidverify",
														data : {
															"policyno" : policyno,
															"salutation" : salutation,
															"gender" : gender,
															"Mstatus" : Mstatus,
															"gname" : gname,
															"sname" : sname,
															"dob" : dob,
															"natinality" : natinality,
															"road" : road,
															"area" : area,
															"Landmark" : Landmark,
															"postcode" : postcode,
															"city" : city,
															"country" : country,
															"busres" : busres,
															"resstate" : resstate,
															"cdoctor" : cdoctor,
															"emailpref" : emailpref,
															"soe" : soe,
															"clientid" : clientid
														},

														success : function(data) {
															// alert(data);
															$
																	.confirm({
																		title : 'Success',
																		content : data,
																		buttons : {
																			OK : function() {

																				document
																						.getElementById('xyz').style.display = "none";
																				var cid = $(
																						"#clientid")
																						.val();

																				$(
																						"#clientIdNominee")
																						.val(
																								cid);
																				// location.reload();

																				return true;
																			}
																		}
																	});
															return false;
														}

													});
										}
										return false;
									});

					$('#road')
							.blur(
									function() {

										var gname = $("#gname").val();
										var sname = $("#sname").val();

										var Nname = gname + ' ' + sname;

										var dob = $("#dob").val();

										$
												.ajax({
													type : "GET",
													dataType : 'json',
													url : "/partnerclaim/otherpartner/getNname",
													data : {
														"gname" : gname,
														"sname" : sname,
														"Nname" : Nname,
														"dob" : dob
													},
													catche : false,
													success : function(data) {

														for (var i = 0; i < data.length; i++) {

															var Nname1 = data[i].gname

															var dob1 = data[i].dob

															if (Nname1 == Nname
																	&& dob1 == dob) {
																// alert("hii");

																var policyno = {};
																policyno["policyno"] = $(
																		"#policyno")
																		.val();

																$
																		.ajax({
																			type : "GET",
																			dataType : 'json',
																			url : "/partnerclaim/otherpartner/getquery",
																			data : policyno,
																			catche : false,
																			success : function(
																					data) {
																				alert(data);

																				$
																						.confirm({
																							title : 'Success',
																							content : data,
																							buttons : {
																								OK : function() {

																									return true;
																								}
																							}
																						});
																				return false;
																				// if
																				// (data
																				// ==
																				// "Record
																				// Updated
																				// Duplicate
																				// Successfully...!!!")
																				// {
																				//
																				// $.confirm({
																				// title:
																				// 'Error!',
																				// content:
																				// "Same
																				// record
																				// already
																				// inserted!",
																				// buttons:
																				// {
																				// OK:
																				// function()
																				// {
																				//
																				// return
																				// true;
																				//
																				// }
																				// }
																				// });
																				// return
																				// false;
																				//
																				// }
																			}

																		});

															}
														}

													},

												});

									});

					// ==================================================================================/////////////////////////////////////////////////LDR
					// DOCUMENT CHECKLIST

					$("#vvsavebtn")
							.click(
									function() {
										var policyno = $("#policyno").val();
										var accidental = $(
												'input[name="accidental"]:checked')
												.val();
										alert(accidental)
										var claimForm = $("#ClaimForm").val();
										var deathCertificate = $(
												"#DeathCertificate").val();
										var mahc = $("#MAHC").val();
										var firPmr = $("#FirPmr").val();
										var otherDocs = $("#OtherDocs").val();
										var bankProof = $("#BankProof").val();
										var nomineeKYC = $("#NomineeKYC").val();
										var cdf = $("#CDF").val();
										var cas = $("#CAS").val();
										var intimatedNotified = $(
												"#intimatedNotified").val();

										if ($("#standardRemark").val() != 'select'
												&& $("#stdyes").is(':checked')) {

											if ($("#ClaimForm").val() == 'Select'
													|| $("#DeathCertificate")
															.val() == 'Select'

													|| $("#DeathCertificate")
															.val() == 'Select'
													|| $("#MAHC").val() == 'Select'
													&& $("#accidentalyes").is(
															':checked')
													|| $("#FirPmr").val() == 'Select'
													&& $("#accidentalyes").is(
															':checked')
													|| $("#OtherDocs").val() == 'Select'
													&& $("#accidentalyes").is(
															':checked')
													|| $("#BankProof").val() == 'Select'
													|| $("#NomineeKYC").val() == 'Select'
													|| $("#CDF").val() == 'Select'
													|| $("#CAS").val() == 'Select')

											{
												$
														.confirm({
															title : 'Error!',
															content : 'Please Select All Document checklist verification!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

										}

										else {
											$
													.ajax({
														type : "GET",
														url : "/partnerclaim/otherpartner/ldrchecklistverify",
														data : {
															"policyNo" : policyno,
															"accidental" : accidental,
															"ClaimForm" : claimForm,
															"DeathCertificate" : deathCertificate,
															"MAHC" : mahc,
															"FirPmr" : firPmr,
															"OtherDocs" : otherDocs,
															"BankProof" : bankProof,
															"NomineeKYC" : nomineeKYC,
															"CDF" : cdf,
															"CAS" : cas,
															"intimatedNotified" : intimatedNotified,

														},

														success : function(data) {
															// alert(data);
															$
																	.confirm({
																		title : 'Success',
																		content : data,
																		buttons : {
																			OK : function() {

																				document
																						.getElementById('ldrdoc').style.display = "none";
																				var ldrd = $(
																						"#intimatedNotified")
																						.val();

																				$(
																						"#doccheckldr")
																						.val(
																								ldrd);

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

					// $('#ldrdoc')
					// .blur(
					// function() {
					//
					// var policyno = $("#policyno").val();
					// var accidentalyes = $("#accidentalyes")
					// .val();
					// var ClaimForm = $("#ClaimForm").val();
					// var DeathCertificate = $(
					// "#DeathCertificate").val();
					// var MAHC = $("#MAHC").val();
					// var FirPmr = $("#FirPmr").val();
					// var OtherDocs = $("#OtherDocs").val();
					// var BankProof = $("#BankProof").val();
					// var NomineeKYC = $("#NomineeKYC").val();
					// var CDF = $("#CDF").val();
					// var CAS = $("#CAS").val();
					// var intimatedNotified = $(
					// "#intimatedNotified").val();
					//
					// $
					// .ajax({
					// type : "GET",
					// dataType : 'json',
					// url : "/partnerclaim/otherpartner/getldrchecklistdata",
					// data : {
					// "policyno" : policyno,
					// "accidentalyes" : accidentalyes,
					// "ClaimForm" : ClaimForm,
					// "DeathCertificate" : DeathCertificate,
					// "MAHC" : MAHC,
					// "#FirPmr" : FirPmr,
					// "OtherDocs" : OtherDocs,
					// "BankProof" : BankProof,
					// "NomineeKYC" : NomineeKYC,
					// "CDF" : CDF,
					// "CAS" : CAS,
					// "intimatedNotified" : intimatedNotified
					// },
					// catche : false,
					// success : function(data) {
					//
					// for (var i = 0; i < data.length; i++) {
					//
					// var Nname1 = data[i].gname
					//
					// var dob1 = data[i].dob
					//
					// if (Nname1 == Nname
					// && dob1 == dob) {
					// // alert("hii");
					//
					// var policyno = {};
					// policyno["policyno"] = $(
					// "#policyno")
					// .val();
					//
					// $
					// .ajax({
					// type : "GET",
					// dataType : 'json',
					// url : "/partnerclaim/otherpartner/getchecklistquery",
					// data : policyno,
					// catche : false,
					// success : function(
					// data) {
					// alert(data);
					//
					// $
					// .confirm({
					// title : 'Success',
					// content : data,
					// buttons : {
					// OK : function() {
					//
					// return true;
					// }
					// }
					// });
					// return false;
					// // if
					// // (data
					// // ==
					// // "Record
					// // Updated
					// // Duplicate
					// // Successfully...!!!")
					// // {
					// //
					// // $.confirm({
					// // title:
					// // 'Error!',
					// // content:
					// // "Same
					// // record
					// // already
					// // inserted!",
					// // buttons:
					// // {
					// // OK:
					// // function()
					// // {
					// //
					// // return
					// // true;
					// //
					// // }
					// // }
					// // });
					// // return
					// // false;
					// //
					// // }
					// // }
					// }
					//
					// });
					//
					// }
					// }
					//
					// },

					// });
					//
					// });

					// ==================================================================================/////////////////////////////////////////////////

					/*------------------- allocation -----------------------------------*/
					$(".allocate")
							.click(
									function() {
										// alert("agjgjhdg");

										if ($("#selectbucket").val() == 'select'
												&& $("#selectageing").val() == 'select' /*
																						 * &&
																						 * $("#selectteamleader").val()==''
																						 */
												&& $("#allocatecount").val() == ''
												&& $("#selectuser").val() == 'select') {
											$
													.confirm({
														title : 'Error!',
														content : 'Please first select all fields...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if ($("#selectbucket").val() == 'select') {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select bucket...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if ($("#selectageing").val() == 'select') {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select ageing...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#allocatecount").val() == '') {
											$
													.confirm({
														title : 'Error!',
														content : 'Please choose count...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if ($("#selectuser").val() == 'select') {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select user...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										return true;
									});
					/*------------------- allocation -----------------------------------*/

					$("#selectageing option[value='all']").hide();
					$('#selectuser').change(function() {
						var username = $('#selectuser').val();
						// alert("username..... "+username);
						$.get("/partnerclaim/otherpartner/getroledetails", {
							"username" : username
						}, function(data) {
							// alert("data........... "+data);
							if (data == 'TL') {
								$("#selectageing option[value='all']").show();
							} else {
								$("#selectageing option[value='all']").hide();
							}
						});
					});

					$("#dcsearch")
							.click(
									function() {
										var policy = $("#searchpolicy").val();
										var selectoption = $("#dropdownlist")
												.val();
										var status = $("#currentstatus").val();
										var managerqueuestatus = $(
												"#managerqueuestatus").val();

										// alert("status"+status);

										if (selectoption == "select") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select option!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if (selectoption == "policy_no") {
											if (policy == "") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please Enter Policy Number!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy.length != 8) {
												$
														.confirm({
															title : 'Error!',
															content : 'Policy Number Should Be 8 Digit!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy != "") {
												$
														.ajax({
															type : "GET",
															url : "/partnerclaim/otherpartner/searchpolicy",
															cache : true,
															data : {
																"policy" : policy
															},
															success : function(
																	data) {
																// alert(data);
																if (data == 'exist') {
																	$
																			.ajax({
																				type : "GET",
																				url : "/partnerclaim/otherpartner/searchpolicydata",
																				cache : true,
																				data : {
																					"policysearch" : policy
																				},
																				success : function(
																						data) {
																					// alert(data.lanNo);
																					$(
																							"#lanNo")
																							.val(
																									data.lanNo);
																					$(
																							"#policyNo")
																							.val(
																									data.policyNo);

																					$(
																							"#mobileno")
																							.val(
																									data.mobileno);
																					// alert
																					// (data.mobileno)
																					$(
																							"#policyStatus")
																							.val(
																									data.policyStatus);
																					$(
																							"#intimationDate")
																							.val(
																									data.intimationDate);
																					$(
																							"#intimatedDate")
																							.val(
																									data.intimationDate);
																					// alert("intimatedDate1"
																					// +data.intimatedDate);
																					$(
																							"#riskCommDate")
																							.val(
																									data.riskCommDate);
																					$(
																							"#dod")
																							.val(
																									data.dod);
																					$(
																							"#partnerName")
																							.val(
																									data.partnerName);
																					$(
																							"#memberDeceasedName")
																							.val(
																									data.memberDeceasedName);
																					if (data.standardRemark == null) {
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																					} else {
																						$(
																								"#standardRemark")
																								.val(
																										data.standardRemark);
																						// $("#previousremark").val(data.standardRemark);
																						// alert("standardRemark"
																						// +data.standardRemark);
																					}
																					$(
																							"#status")
																							.val(
																									data.status);
																					if (status == 'DISCREPANCY POOL'
																							&& $("#status").val != null
																							|| status == 'LDR POOL'
																							&& $("#status").val != null) {
																						alert("Pending status -"
																								+ data.status);
																					}

																					if (status == 'REVERSAL POOL'
																							&& $("#standardRemark").val != null) {
																						// alert("reversal
																						// pool"+status);
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																					}
																					$(
																							"#clientIdNominee")
																							.val(
																									data.clientIdNominee);

																					$(
																							"#subStandardReason")
																							.val(
																									data.subStandardReason);
																					$(
																							"#sumAssured")
																							.val(
																									data.sumAssured);
																					$(
																							"#nomineeName")
																							.val(
																									data.nomineeName);
																					$(
																							"#payablePartner")
																							.val(
																									data.payablePartner);
																					$(
																							"#accNoNominee")
																							.val(
																									data.accNoNominee);

																					$(
																							"#payableNominee")
																							.val(
																									data.payableNominee);
																					$(
																							"#ifscNominee")
																							.val(
																									data.ifscNominee);

																					$(
																							"#ldrDate")
																							.val(
																									data.ldrDate);
																					$(
																							"#ldrDocument")
																							.val(
																									data.ldrDocument);
																					$(
																							"#ldrrecvdDate")
																							.val(
																									data.ldrrecvdDate);
																					$(
																							"#calldiscription")
																							.val(
																									data.calldiscription);
																					if (data.claimApplicable == null) {
																						$(
																								"#claimApplicable")
																								.val(
																										"select");
																					} else {
																						$(
																								"#claimApplicable")
																								.val(
																										data.claimApplicable);
																					}

																					if (data.naturalAccidental == null) {
																						$(
																								"#naturalAccidental")
																								.val(
																										"select");
																					} else {
																						$(
																								"#naturalAccidental")
																								.val(
																										data.naturalAccidental);
																					}

																					$(
																							"input[type='radio'][name='accidental']:checked")
																							.val(
																									data.accidental);

																					if (data.accidental = "Yes") {

																						$(
																								"#accidentalyes")
																								.attr(
																										"checked",
																										"checked");
																					} else {
																						$(
																								"#accidentalno")
																								.attr(
																										"checked",
																										"checked");

																					}

																					if (data.claimForm == null) {
																						// alert("ClaimForm0
																						// "+
																						// data.claimForm);
																						$(
																								"#ClaimForm")
																								.val(
																										"select");
																					} else {
																						$(
																								"#ClaimForm")
																								.val(
																										data.claimForm);
																					}

																					if (data.deathCertificate == null) {
																						$(
																								"#DeathCertificate")
																								.val(
																										"select");
																					} else {
																						$(
																								"#DeathCertificate")
																								.val(
																										data.deathCertificate);
																					}

																					if (data.mahc == null) {
																						$(
																								"#MAHC")
																								.val(
																										"select");
																					} else {
																						$(
																								"#MAHC")
																								.val(
																										data.mahc);
																					}

																					if (data.firPmr == null) {
																						$(
																								"#FirPmr")
																								.val(
																										"select");
																					} else {
																						$(
																								"#FirPmr")
																								.val(
																										data.firPmr);
																					}

																					if (data.otherDocs == null) {
																						$(
																								"#OtherDocs")
																								.val(
																										"select");
																					} else {
																						$(
																								"#OtherDocs")
																								.val(
																										data.otherDocs);
																					}

																					if (data.bankProof == null) {
																						$(
																								"#BankProof")
																								.val(
																										"select");
																					} else {
																						$(
																								"#BankProof")
																								.val(
																										data.bankProof);
																					}

																					if (data.nomineeKYC == null) {
																						$(
																								"#NomineeKYC")
																								.val(
																										"select");
																					} else {
																						$(
																								"#NomineeKYC")
																								.val(
																										data.nomineeKYC);
																					}

																					if (data.cdf == null) {
																						$(
																								"#CDF")
																								.val(
																										"select");
																					} else {
																						$(
																								"#CDF")
																								.val(
																										data.cdf);
																					}

																					if (data.cas == null) {
																						$(
																								"#CAS")
																								.val(
																										"select");
																					} else {
																						$(
																								"#CAS")
																								.val(
																										data.cas);
																					}

																					$(
																							"#intimatedNotified")
																							.val(
																									data.intimatedNotified);

																					$(
																							"#intimatedDate")
																							.val(
																									data.intimatedDate);

																					$(
																							"#prnReversalReason")
																							.val(
																									data.prnReversalReason);
																					$(
																							"#mphprnReversalReason")
																							.val(
																									data.mphprnReversalReason);

																					$(
																							"#managerqueuestatus")
																							.val(
																									data.managerqueuestatus);
																					if (status == 'MANAGER QUEUE'
																							&& data.managerqueuestatus == "Ac No. Mismatch") {
																						// alert(data.managerqueuestatus);
																						$(
																								"#accNoNominee")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								"#ifscNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#sumAssured")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payablePartner")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payableNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#subStandardReason")
																								.css(
																										"border",
																										"1px solid grey");

																						$(
																								"#verifiedaccNoNominee")
																								.removeClass(
																										"readonly");
																						$(
																								"#verifiedaccNoNominee")
																								.focus();
																						$(
																								"#verifiedaccNoNominee")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedifscNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedifscNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedsumAssured")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedsumAssured")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedpayablePartner")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayablePartner")
																								.addClass(
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#subStandardReason")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#subStandardReason")
																								.addClass(
																										"readonly");

																						$(
																								"#clientIdNominee")
																								.hide();
																						$(
																								".buttonclass")
																								.hide();
																						$(
																								"#i")
																								.hide();
																						$(
																								"#j")
																								.hide();

																					} else if (status == 'MANAGER QUEUE'
																							&& data.managerqueuestatus == "IFSC Mismatch") {
																						$(
																								"#ifscNominee")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								"#sumAssured")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payablePartner")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payableNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#accNoNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#subStandardReason")
																								.css(
																										"border",
																										"1px solid grey");

																						$(
																								"#verifiedifscNominee")
																								.removeClass(
																										"readonly");
																						$(
																								"#verifiedifscNominee")
																								.focus();
																						$(
																								"#verifiedifscNominee")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedaccNoNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedaccNoNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedsumAssured")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedsumAssured")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedpayablePartner")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayablePartner")
																								.addClass(
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#subStandardReason")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#subStandardReason")
																								.addClass(
																										"readonly");

																						$(
																								"#clientIdNominee")
																								.hide();
																						$(
																								".buttonclass")
																								.hide();
																						$(
																								"#i")
																								.hide();
																						$(
																								"#j")
																								.hide();

																					} else if (status == 'MANAGER QUEUE'
																							&& data.managerqueuestatus == "Sum Assured Mismatch"
																							|| data.managerqueuestatus == "Partner Amt. Mismatch"
																							|| data.managerqueuestatus == "Nominee Amt. Mismatch") {
																						$(
																								"#sumAssured")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								"#payablePartner")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								"#payableNominee")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								"#ifscNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#accNoNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#subStandardReason")
																								.css(
																										"border",
																										"1px solid grey");

																						$(
																								"#verifiedsumAssured")
																								.removeClass(
																										"readonly");
																						$(
																								"#verifiedsumAssured")
																								.focus();
																						$(
																								"#verifiedsumAssured")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedpayablePartner")
																								.removeClass(
																										"readonly");
																						$(
																								"#verifiedpayablePartner")
																								.focus();
																						$(
																								"#verifiedpayablePartner")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedpayableNominee")
																								.removeClass(
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.focus();
																						$(
																								"#verifiedpayableNominee")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedaccNoNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedaccNoNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedifscNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedifscNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#subStandardReason")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#subStandardReason")
																								.addClass(
																										"readonly");

																						$(
																								"#clientIdNominee")
																								.hide();
																						$(
																								".buttonclass")
																								.hide();
																						$(
																								"#i")
																								.hide();
																						$(
																								"#j")
																								.hide();

																					}

																					else if (status == 'MANAGER QUEUE'
																							&& data.managerqueuestatus == "Indusind Partner acc blocked/frozen.") {
																						$(
																								"#subStandardReason")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								"#sumAssured")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payablePartner")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payableNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#accNoNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#ifscNominee")
																								.css(
																										"border",
																										"1px solid grey");

																						$(
																								"#subStandardReason")
																								.removeClass(
																										"readonly");
																						// $("#subStandardReason").focus();
																						$(
																								"#subStandardReason")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedaccNoNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedaccNoNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedsumAssured")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedsumAssured")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedpayablePartner")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayablePartner")
																								.addClass(
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedifscNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedifscNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#clientIdNominee")
																								.hide();
																						$(
																								".buttonclass")
																								.hide();
																						$(
																								"#i")
																								.hide();
																						$(
																								"#j")
																								.hide();

																					}

																					else if (status == 'MANAGER QUEUE'
																							&& data.managerqueuestatus == "Duplicate Record found in Client Id Verification") {
																						$(
																								"#clientIdNominee")
																								.css(
																										"border",
																										"3px solid red");
																						$(
																								".buttonclass")
																								.css(
																										"border",
																										"3px solid red");

																						$(
																								"#sumAssured")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payablePartner")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#payableNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#accNoNominee")
																								.css(
																										"border",
																										"1px solid grey");
																						$(
																								"#ifscNominee")
																								.css(
																										"border",
																										"1px solid grey");

																						$(
																								"#subStandardReason")
																								.removeClass(
																										"readonly");
																						// $("#subStandardReason").focus();
																						$(
																								"#subStandardReason")
																								.prop(
																										'readonly',
																										false);

																						$(
																								"#verifiedaccNoNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedaccNoNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedsumAssured")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedsumAssured")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedpayablePartner")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayablePartner")
																								.addClass(
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedpayableNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#verifiedifscNominee")
																								.attr(
																										"readonly",
																										"readonly");
																						$(
																								"#verifiedifscNominee")
																								.addClass(
																										"readonly");

																						$(
																								"#clientIdNominee")
																								.show();
																						$(
																								".buttonclass")
																								.show();
																						$(
																								"#i")
																								.show();
																						$(
																								"#j")
																								.show();

																					}

																				}
																			});
																	return false;
																} else {
																	$
																			.confirm({
																				title : 'Error!',
																				content : data,
																				buttons : {
																					OK : function() {
																						return true;
																					}
																				}
																			});
																	return false;
																}
															}
														});
												return false;
											}
										}

										else if (selectoption == "lan_no") {
											if (policy == "") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please Enter Lan Number!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy != "") {
												$
														.ajax({
															type : "GET",
															url : "/partnerclaim/otherpartner/searchlan",
															cache : true,
															data : {
																"lan" : policy
															},
															success : function(
																	data) {
																// alert(data);
																if (data == 'exist') {
																	$
																			.ajax({
																				type : "GET",
																				url : "/partnerclaim/otherpartner/searchlandata",
																				cache : true,
																				data : {
																					"searchlan" : policy
																				},
																				success : function(
																						data) {
																					// alert(data.lanNo);
																					$(
																							"#lanNo")
																							.val(
																									data.lanNo);
																					$(
																							"#policyNo")
																							.val(
																									data.policyNo);
																					$(
																							"#policyStatus")
																							.val(
																									data.policyStatus);
																					$(
																							"#intimationDate")
																							.val(
																									data.intimationDate);
																					$(
																							"#intimatedDate")
																							.val(
																									data.intimationDate);
																					// alert("intimatedDate1"
																					// +data.intimatedDate);
																					$(
																							"#riskCommDate")
																							.val(
																									data.riskCommDate);
																					$(
																							"#dod")
																							.val(
																									data.dod);
																					$(
																							"#partnerName")
																							.val(
																									data.partnerName);
																					$(
																							"#memberDeceasedName")
																							.val(
																									data.memberDeceasedName);
																					$(
																							"#standardRemark")
																							.val(
																									data.standardRemark);
																					// $("#previousremark").val(data.standardRemark);
																					// alert("standardRemark"
																					// +data.standardRemark);

																					if (status == 'REVERSAL POOL'
																							&& $("#standardRemark").val != null) {
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																					}
																					$(
																							"#clientIdNominee")
																							.val(
																									data.clientIdNominee);
																					$(
																							"#subStandardReason")
																							.val(
																									data.subStandardReason);
																					$(
																							"#sumAssured")
																							.val(
																									data.sumAssured);
																					$(
																							"#nomineeName")
																							.val(
																									data.nomineeName);
																					$(
																							"#payablePartner")
																							.val(
																									data.payablePartner);
																					$(
																							"#accNoNominee")
																							.val(
																									data.accNoNominee);
																					$(
																							"#payableNominee")
																							.val(
																									data.payableNominee);
																					$(
																							"#ifscNominee")
																							.val(
																									data.ifscNominee);
																					$(
																							"#ldrDate")
																							.val(
																									data.ldrDate);
																					$(
																							"#ldrDocument")
																							.val(
																									data.ldrDocument);
																					$(
																							"#ldrrecvdDate")
																							.val(
																									data.ldrrecvdDate);

																					$(
																							"#calldiscription")
																							.val(
																									data.calldiscription);
																					$(
																							"#claimApplicable")
																							.val(
																									data.claimApplicable);
																					$(
																							"#naturalAccidental")
																							.val(
																									data.naturalAccidental);

																					$(
																							"#prnReversalReason")
																							.val(
																									data.prnReversalReason);
																					$(
																							"#mphprnReversalReason")
																							.val(
																									data.mphprnReversalReason);

																				}
																			});
																	return false;
																} else {
																	$
																			.confirm({
																				title : 'Error!',
																				content : data,
																				buttons : {
																					OK : function() {
																						return true;
																					}
																				}
																			});
																	return false;
																}
															}
														});
												return false;
											}
										}

									});

					// ====================================================
					// Search One Rs Policy
					// ===========================================================================

					$("#search1")
							.click(
									function() {
										// alert("Checkkkk");
										var policy = $("#searchonerspolicy")
												.val();
										var selectoption = $("#dropdownlist")
												.val();

										// alert("select....."+selectoption);
										if (selectoption == "select") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select option!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if (selectoption == "policy_no") {
											if (policy == "") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please Enter Policy Number!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy.length != 8) {
												$
														.confirm({
															title : 'Error!',
															content : 'Policy Number Should Be 8 Digit!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy != "") {
												$
														.ajax({
															type : "GET",
															url : "/partnerclaim/otherpartner/searchonerspolicy",
															cache : true,
															data : {
																"onerspolicy" : policy
															},
															success : function(
																	data) {
																// alert(data);
																if (data == 'exist') {
																	$
																			.ajax({
																				type : "GET",
																				url : "/partnerclaim/otherpartner/searchonerspolicydata",
																				cache : true,
																				data : {
																					"onerspolicysearch" : policy
																				},
																				success : function(
																						data) {
																					// alert(data.lanNo);
																					$(
																							"#lanNo")
																							.val(
																									data.lanno);
																					$(
																							"#policyNo")
																							.val(
																									data.policyno);
																					$(
																							"#policyStatus")
																							.val(
																									data.policystatus);
																					$(
																							"#intimationDate")
																							.val(
																									data.intimationdate);
																					$(
																							"#dod")
																							.val(
																									data.dod);
																					$(
																							"#riskCommDate")
																							.val(
																									data.rcd);
																					$(
																							"#memberDeceasedName")
																							.val(
																									data.memberdeceasedname);
																					$(
																							"#partnerName")
																							.val(
																									data.partnername);
																					if (data.standardremark == null) {
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																						// alert($("#standardRemark").val());
																					} else {
																						$(
																								"#standardRemark")
																								.val(
																										data.standardremark);
																					}

																					$(
																							"#subStandardReason")
																							.val(
																									data.substandardreason);
																					$(
																							"#clientIdNominee")
																							.val(
																									data.clientidofnominee);
																					$(
																							"#nomineeName")
																							.val(
																									data.cname);
																					$(
																							"#onersnomineename")
																							.val(
																									data.bankbennamere1);
																					$(
																							"#accNoNominee")
																							.val(
																									data.acnoofnominee);
																					$(
																							"#onersaccNo")
																							.val(
																									data.accountno);
																					$(
																							"#ifscNominee")
																							.val(
																									data.ifscofnominee);
																					$(
																							"#onersifscNominee")
																							.val(
																									data.ifsccode);
																					$(
																							"#sumAssured")
																							.val(
																									data.sumassured);
																					$(
																							"#payableNominee")
																							.val(
																									data.payabletonominee);
																					$(
																							"#payablePartner")
																							.val(
																									data.payabletopartner);
																					$(
																							"#calldiscription")
																							.val(
																									data.calldesc);
																					$(
																							"#callsource")
																							.val(
																									data.callsource);
																					if (data.claimapplicable == null) {
																						$(
																								"#claimApplicable")
																								.val(
																										"select");
																					} else {
																						$(
																								"#claimApplicable")
																								.val(
																										data.claimapplicable);
																					}

																					if (data.naturalaccidental == null) {
																						$(
																								"#naturalAccidental")
																								.val(
																										"select");
																					} else {
																						$(
																								"#naturalAccidental")
																								.val(
																										data.naturalaccidental);
																					}

																				}
																			});
																	return false;
																} else {
																	$
																			.confirm({
																				title : 'Error!',
																				content : data,
																				buttons : {
																					OK : function() {
																						return true;
																					}
																				}
																			});
																	return false;
																}
															}
														});
												return false;
											}
										} else if (selectoption == "lan_no") {
											if (policy == "") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please Enter Lan Number!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy != "") {
												$
														.ajax({
															type : "GET",
															url : "/partnerclaim/otherpartner/searchonerslan",
															cache : true,
															data : {
																"lan" : policy
															},
															success : function(
																	data) {
																// alert(data);
																if (data == 'exist') {
																	$
																			.ajax({
																				type : "GET",
																				url : "/partnerclaim/otherpartner/searchonerslandata",
																				cache : true,
																				data : {
																					"searchlan" : policy
																				},
																				success : function(
																						data) {
																					alert("data");
																					alert(data.lanNo);
																					$(
																							"#lanNo")
																							.val(
																									data.lanno);
																					$(
																							"#policyNo")
																							.val(
																									data.policyno);
																					$(
																							"#policyStatus")
																							.val(
																									data.policystatus);
																					$(
																							"#intimationDate")
																							.val(
																									data.intimationdate);
																					$(
																							"#dod")
																							.val(
																									data.dod);
																					$(
																							"#riskCommDate")
																							.val(
																									data.rcd);
																					$(
																							"#memberDeceasedName")
																							.val(
																									data.memberdeceasedname);
																					$(
																							"#partnerName")
																							.val(
																									data.partnername);
																					if (data.standardremark == null) {
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																					} else {
																						$(
																								"#standardRemark")
																								.val(
																										data.standardremark);
																					}

																					$(
																							"#subStandardReason")
																							.val(
																									data.substandardreason);
																					$(
																							"#clientIdNominee")
																							.val(
																									data.clientidofnominee);
																					$(
																							"#nomineeName")
																							.val(
																									data.cname);
																					$(
																							"#onersnomineename")
																							.val(
																									data.bankbennamere1);
																					$(
																							"#accNoNominee")
																							.val(
																									data.acnoofnominee);
																					$(
																							"#onersaccNo")
																							.val(
																									data.accountno);
																					$(
																							"#ifscNominee")
																							.val(
																									data.ifscofnominee);
																					$(
																							"#onersifscNominee")
																							.val(
																									data.ifsccode);
																					$(
																							"#sumAssured")
																							.val(
																									data.sumassured);
																					$(
																							"#payableNominee")
																							.val(
																									data.payabletonominee);
																					$(
																							"#payablePartner")
																							.val(
																									data.payabletopartner);
																					$(
																							"#calldiscription")
																							.val(
																									data.calldesc);
																					$(
																							"#callsource")
																							.val(
																									data.callsource);
																					if (data.claimapplicable == null) {
																						$(
																								"#claimApplicable")
																								.val(
																										"select");
																					} else {
																						$(
																								"#claimApplicable")
																								.val(
																										data.claimapplicable);
																					}

																					if (data.naturalaccidental == null) {
																						$(
																								"#naturalAccidental")
																								.val(
																										"select");
																					} else {
																						$(
																								"#naturalAccidental")
																								.val(
																										data.naturalaccidental);
																					}

																				}
																			});
																	return false;
																} else {
																	$
																			.confirm({
																				title : 'Error!',
																				content : data,
																				buttons : {
																					OK : function() {
																						return true;
																					}
																				}
																			});
																	return false;
																}
															}
														});
												return false;
											}
										}

									});

					// ====================================================
					// Search GLS One Rs Policy
					// ===========================================================================

					$("#search2")
							.click(
									function() {
										var policy = $("#searchglsonerspolicy")
												.val();
										var selectoption = $("#dropdownlist")
												.val();

										// alert("select....."+selectoption);
										if (selectoption == "select") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select option!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if (selectoption == "policy_no") {
											if (policy == "") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please Enter Policy Number!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy.length != 8) {
												$
														.confirm({
															title : 'Error!',
															content : 'Policy Number Should Be 8 Digit!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy != "") {
												$
														.ajax({
															type : "GET",
															url : "/partnerclaim/otherpartner/searchglsonerspolicy",
															cache : true,
															data : {
																"glsonerspolicy" : policy
															},
															success : function(
																	data) {
																// alert(data);
																if (data == 'exist') {
																	$
																			.ajax({
																				type : "GET",
																				url : "/partnerclaim/otherpartner/searchglsonerspolicydata",
																				cache : true,
																				data : {
																					"glsonerspolicysearch" : policy
																				},
																				success : function(
																						data) {
																					// alert(data.lanNo);
																					$(
																							"#lanNo")
																							.val(
																									data.lanno);
																					$(
																							"#policyNo")
																							.val(
																									data.policyno);
																					$(
																							"#policyStatus")
																							.val(
																									data.policystatus);
																					$(
																							"#intimationDate")
																							.val(
																									data.intimationdate);
																					$(
																							"#dod")
																							.val(
																									data.dod);
																					$(
																							"#riskCommDate")
																							.val(
																									data.rcd);
																					$(
																							"#memberDeceasedName")
																							.val(
																									data.memberdeceasedname);
																					$(
																							"#partnerName")
																							.val(
																									data.partnername);
																					if (data.standardremark == null) {
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																						// alert($("#standardRemark").val());
																					} else {
																						$(
																								"#standardRemark")
																								.val(
																										data.standardremark);
																					}

																					$(
																							"#subStandardReason")
																							.val(
																									data.substandardreason);
																					$(
																							"#clientIdNominee")
																							.val(
																									data.clientidofnominee);
																					$(
																							"#nomineeName")
																							.val(
																									data.cname);
																					$(
																							"#onersnomineename")
																							.val(
																									data.bankbennamere1);
																					$(
																							"#accNoNominee")
																							.val(
																									data.acnoofnominee);
																					$(
																							"#onersaccNo")
																							.val(
																									data.accountno);
																					$(
																							"#ifscNominee")
																							.val(
																									data.ifscofnominee);
																					$(
																							"#onersifscNominee")
																							.val(
																									data.ifsccode);
																					$(
																							"#sumAssured")
																							.val(
																									data.sumassured);
																					// $("#payableNominee").val(data.payabletonominee);
																					// $("#payablePartner").val(data.payabletopartner);
																					// $("#calldiscription").val(data.calldesc);
																					$(
																							"#callsource")
																							.val(
																									data.callsource);
																					if (data.claimapplicable == null) {
																						$(
																								"#claimApplicable")
																								.val(
																										"select");
																					} else {
																						$(
																								"#claimApplicable")
																								.val(
																										data.claimapplicable);
																					}
																					//
																					// if
																					// (data.naturalaccidental
																					// ==
																					// null)
																					// {
																					// $("#naturalAccidental").val("select");
																					// }
																					// else
																					// {
																					// $("#naturalAccidental").val(data.naturalaccidental);
																					// }
																					//

																				}
																			});
																	return false;
																} else {
																	$
																			.confirm({
																				title : 'Error!',
																				content : data,
																				buttons : {
																					OK : function() {
																						return true;
																					}
																				}
																			});
																	return false;
																}
															}
														});
												return false;
											}
										} else if (selectoption == "lan_no") {
											if (policy == "") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please Enter Lan Number!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											if (policy != "") {
												$
														.ajax({
															type : "GET",
															url : "/partnerclaim/otherpartner/searchglsonerslan",
															cache : true,
															data : {
																"lan" : policy
															},
															success : function(
																	data) {
																// alert(data);
																if (data == 'exist') {
																	$
																			.ajax({
																				type : "GET",
																				url : "/partnerclaim/otherpartner/searchglsonerslandata",
																				cache : true,
																				data : {
																					"searchlan" : policy
																				},
																				success : function(
																						data) {
																					alert("data");
																					alert(data.lanNo);
																					$(
																							"#lanNo")
																							.val(
																									data.lanno);
																					$(
																							"#policyNo")
																							.val(
																									data.policyno);
																					$(
																							"#policyStatus")
																							.val(
																									data.policystatus);
																					$(
																							"#intimationDate")
																							.val(
																									data.intimationdate);
																					$(
																							"#dod")
																							.val(
																									data.dod);
																					$(
																							"#riskCommDate")
																							.val(
																									data.rcd);
																					$(
																							"#memberDeceasedName")
																							.val(
																									data.memberdeceasedname);
																					$(
																							"#partnerName")
																							.val(
																									data.partnername);
																					if (data.standardremark == null) {
																						$(
																								"#standardRemark")
																								.val(
																										"select");
																					} else {
																						$(
																								"#standardRemark")
																								.val(
																										data.standardremark);
																					}

																					$(
																							"#subStandardReason")
																							.val(
																									data.substandardreason);
																					$(
																							"#clientIdNominee")
																							.val(
																									data.clientidofnominee);
																					$(
																							"#nomineeName")
																							.val(
																									data.cname);
																					$(
																							"#onersnomineename")
																							.val(
																									data.bankbennamere1);
																					$(
																							"#accNoNominee")
																							.val(
																									data.acnoofnominee);
																					$(
																							"#onersaccNo")
																							.val(
																									data.accountno);
																					$(
																							"#ifscNominee")
																							.val(
																									data.ifscofnominee);
																					$(
																							"#onersifscNominee")
																							.val(
																									data.ifsccode);
																					$(
																							"#sumAssured")
																							.val(
																									data.sumassured);
																					$(
																							"#payableNominee")
																							.val(
																									data.payabletonominee);
																					$(
																							"#payablePartner")
																							.val(
																									data.payabletopartner);
																					$(
																							"#calldiscription")
																							.val(
																									data.calldesc);
																					$(
																							"#callsource")
																							.val(
																									data.callsource);
																					if (data.claimapplicable == null) {
																						$(
																								"#claimApplicable")
																								.val(
																										"select");
																					} else {
																						$(
																								"#claimApplicable")
																								.val(
																										data.claimapplicable);
																					}

																					if (data.naturalaccidental == null) {
																						$(
																								"#naturalAccidental")
																								.val(
																										"select");
																					} else {
																						$(
																								"#naturalAccidental")
																								.val(
																										data.naturalaccidental);
																					}

																				}
																			});
																	return false;
																} else {
																	$
																			.confirm({
																				title : 'Error!',
																				content : data,
																				buttons : {
																					OK : function() {
																						return true;
																					}
																				}
																			});
																	return false;
																}
															}
														});
												return false;
											}
										}

									});

					$("#savebtn1")
							.click(
									function() {

										var status = $("#currentstatus").val();
										// alert(status);

										if (status == 'REVERSAL POOL'
												&& $("#reversaltype").val() == "select") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select Reversal Type !!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#policyStatus").val() == "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Policy Status!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#clientIdNominee").val() == ""
												&& $("#stdno").is(':checked')
												&& ($("#reversaltype").val()) != "MPH Reversal") {
											// alert("status" +
											// $("#currentstatus").val());
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Client ID of Nominee!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if (status == 'REVERSAL POOL'
												&& $("#clientIdNominee").val().length != 8
												&& $("#stdno").is(':checked')
												&& ($("#reversaltype").val()) != "MPH Reversal") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Client Id should be 8 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#nomineeName").val() == ""
												&& $("#stdno").is(':checked')
												&& ($("#reversaltype").val()) != "MPH Reversal"
												&& ($("#nominee_PaymentMethod")
														.val()) != "1") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Nominee Name!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#accNoNominee").val() == ""
												&& $("#stdno").is(':checked')
												&& ($("#reversaltype").val()) != "MPH Reversal"
												&& ($("#nominee_PaymentMethod")
														.val()) != "1") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Account No!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#iFSC").val() == ""
												&& $("#reversaltype").val() != "MPH Reversal"
												&& $('#nominee_PaymentMethod')
														.val() != "1"
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Enter Nominee IFSC Code..!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#iFSC").val().length != 11
												&& $("#reversaltype").val() != "MPH Reversal"
												&& $('#nominee_PaymentMethod')
														.val() != "1"
												&& $("#stdno").is(':checked')) {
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
											disabled
										}

										else if (status == 'REVERSAL POOL'
												&& $("#nominee_PaymentMethod")
														.val() == "select"
												&& $("#reversaltype").val() != "MPH Reversal"
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Payment Mode!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REVERSAL POOL'
												&& $("#bankkey").val() == ""
												&& $("#reversaltype").val() != "MPH Reversal"
												&& $('#nominee_PaymentMethod')
														.val() != "1"
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'NM code of Nominee should not be Blank!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
											disabled
										}

										else if (status == 'REVERSAL POOL'
												&& $('#nominee_PaymentMethod')
														.val() == "5") {
											var nomineeifsc = $("#iFSC").val();
											var reg = /[ICIC]{4}[0][0-9]{6}$/;
											if (nomineeifsc.match(reg)) {
												return true;
											} else {
												$("#nominee_PaymentMethod").val == "";
												alert("You entered invalid Payment Mode 5. Please re-enter the valid Payment Mode!!");
												// document.getElementById("txtifsc").focus();
												return false;
											}

										}

										else if (status == 'REVERSAL POOL'
												&& $("#reversaltype").val() == "Nominee & MPH Reversal"
												&& $("#assignee_Code").val() == "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please complete account details of both Nominee & MPH  !!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#clientIdNominee").val() != ""
												&& ($("#reversaltype").val()) == "Nominee Reversal") {

											if (confirm("Please Recheck the Nominee Account Details!! Are you sure you want to proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if ($("#assignee_Code").val() != ""
												&& ($("#reversaltype").val()) == "MPH Reversal") {

											if (confirm("Please Recheck the MPH Account Details!! Are you sure you want to proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if ($("#clientIdNominee").val() != ""
												&& $("#assignee_Code").val() != ""
												&& ($("#reversaltype").val()) == "Nominee & MPH Reversal") {

											if (confirm("Please Recheck the Account Details!! Are you sure you want to proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if (status == 'REVERSAL POOL'
												&& $("#assignee_Code").val() == ""
												&& $("#stdno").is(':checked')
												&& ($("#reversaltype").val()) == "MPH Reversal") {
											// alert("status" +
											// $("#currentstatus").val());
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Client ID of Partner!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

									});

					// ===============================================================One
					// rs Save
					// =================================================================

					$("#savebtn2")
							.click(
									function() {

										var status = $("#currentstatus").val();
										var ac = $("#accNoNominee").val();
										var onersac = $("#onersaccNo").val();
										var ifs = $("#ifscNominee").val();
										var onersifsc = $("#onersifscNominee")
												.val();

										if (status == 'NEED TO CHECK'
												|| status == 'PARTIAL OK') {
											if ($("#namematchreason").val() == 'Select'
													&& $("#stdno").is(
															':checked')) {
												$
														.confirm({
															title : 'Error!',
															content : 'Please select Name Match Reason!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

										}

										if (status == 'NEED TO CHECK'
												|| status == 'PARTIAL OK') {
											if ((ac != onersac)
													&& $("#stdno").is(
															':checked')) {
												$
														.confirm({
															title : 'Error!',
															content : 'Account Number is not matched!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

										}

										if (status == 'NEED TO CHECK'
												|| status == 'PARTIAL OK') {
											if ((ifs != onersifsc)
													&& $("#stdno").is(
															':checked')) {
												$
														.confirm({
															title : 'Error!',
															content : 'IFSC Code is not matched!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
										}

										if (status == 'NEED TO CHECK'
												|| status == 'PARTIAL OK') {
											if ($("#remark").val() == ""
													&& $("#stdno").is(
															':checked')) {
												$
														.confirm({
															title : 'Error!',
															content : 'Remark should not be empty!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

										}

										if (status == 'NEED TO CHECK'
												|| status == 'PARTIAL OK') {
											if ($("#remark").val() != "OK TO PROCESS"
													&& $("#stdno").is(
															':checked')) {
												$
														.confirm({
															title : 'Error!',
															content : 'Remark should be OK TO PROCESS!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}

										}

									});

					/*--------------------------- Data Entry Validation ---------------------------------------*/

					$("#clientIdNominee").attr('maxlength', '8'); // pending
					// for
					// adding in
					// server

					$("#savebtn")
							.click(
									function() {

										var status = $("#currentstatus").val();

										// alert("status" +
										// $("#currentstatus").val());

										var x = document
												.getElementById("accNoNominee");
										var y = document
												.getElementById("vaccnumber");

										// var standardremark =
										// $("#standardRemark").val();
										// var previousremark =
										// $("#previousremark").val();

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

										if ($("#policyStatus").val() == "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Policy Status!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#policyStatus").val() != ""
												&& $("#policyStatus").val() == "MA") {
											$
													.confirm({
														title : 'Error!',
														content : 'Policy Status Matured please change the Policy status!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#riskCommDate").val() == "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Risk Commencement date!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										// if ($("#intimationDate").val() == ""
										// && $("#standardRemark").val() ==
										// "Intimation Date Required") {
										// return true;
										// }

										else if ($("#intimationDate").val() == "") {

											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Intimation Date if it is not found then select Standard Remark!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});

											return false;
										}

										else if ($("#dod").val() == "Yes"
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Death of Date!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;

										} else if ($("#dod").val() == ""
												&& $("#dodyes").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Death of Date!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#standardRemark").val() == "select"
												&& $("#stdyes").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Standard Remark !!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#stdyes").is(':checked')
												&& $("#subStandardReason")
														.val() == "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Substandarad Reason!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										// ///////////////////////////////////////////////////////////////POOOJA///////////////////////////////////////////////////////////

										else if ($("#DeathCertificate").val() == "Yes"
												&& $("#dod").val() == '')

										// && $("#dodyes").is(
										// ':checked'))

										{

											$("#dodyes").attr("checked",
													"checked");
											$("#dod").removeAttr("readonly");
											$("#dod").removeClass("readonly");

											$
													.confirm({
														title : 'Error!',
														content : 'Death Certificate Available Please Enter DOD!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#BankProof").val() == "Yes"
												&& $("#accNoNominee").val() == '') {

											$("#naccyes").attr("checked",
													"checked");
											$("#accNoNominee").removeAttr(
													"readonly");
											$("#accNoNominee").removeClass(
													"readonly");

											$
													.confirm({
														title : 'Error!',
														content : 'Bank Proof Available Please Enter Acc. No. and IFSC!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#CAS").val() == "Yes"
												&& $("#sumAssured").val() == '') {

											$("#naccyes").attr("checked",
													"checked");
											$("#sumAssured").removeAttr(
													"readonly");
											$("#sumAssured").removeClass(
													"readonly");

											$
													.confirm({
														title : 'Error!',
														content : 'CAS Available Please Enter Sum Assured!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#CAS").val() == "Yes"
												&& $("#payablePartner").val() == '') {

											$("#payablePartner").removeAttr(
													"readonly");
											$("#payablePartner").removeClass(
													"readonly");

											$
													.confirm({
														title : 'Error!',
														content : 'CAS Available Please Enter payablePartner!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#CAS").val() == "Yes"
												&& $("#payableNominee").val() == '') {

											$("#payableNominee").removeAttr(
													"readonly");
											$("#payableNominee").removeClass(
													"readonly");

											$
													.confirm({
														title : 'Error!',
														content : 'CAS Available Please Enter payableNominee!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("NomineeKYC").val() == "Yes"
												&& $("#nomineeName").val() == '') {

											$("#nomineeName").removeAttr(
													"readonly");
											$("#nomineeName").removeClass(
													"readonly");

											$
													.confirm({
														title : 'Error!',
														content : 'Nominee KYC Available Please Enter NomineeName!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#standardRemark").val() != 'select'
												&& $("#stdyes").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {

											if ($("#ClaimForm").val() == 'Select'
													|| $("#DeathCertificate")
															.val() == 'Select'

													|| $("#DeathCertificate")
															.val() == 'Select'
													|| $("#MAHC").val() == 'Select'
													&& $("#accidentalyes").is(
															':checked')
													|| $("#FirPmr").val() == 'Select'
													&& $("#accidentalyes").is(
															':checked')
													|| $("#OtherDocs").val() == 'Select'
													&& $("#accidentalyes").is(
															':checked')
													|| $("#BankProof").val() == 'Select'
													|| $("#NomineeKYC").val() == 'Select'
													|| $("#CDF").val() == 'Select'
													|| $("#CAS").val() == 'Select')

											{
												$
														.confirm({
															title : 'Error!',
															content : 'Please Select All Document checklist!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
											// ///////////////////////////////////////////////////////////////POOOJA///////////////////////////////////////////////////////////

											if (confirm("Discripency Data . Are you sure you want to proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										// if (ClaimForm == 'Yes - Discrepant'
										// || ClaimForm == 'No'
										// || DeathCertificate == 'Yes -
										// Discrepant'
										// || DeathCertificate == 'No' || mahc
										// == 'Yes - Discrepant'
										// || mahc == 'No' || FirPmr == 'Yes -
										// Discrepant' || FirPmr == 'No'
										// || OtherDocs == 'Yes - Discrepant' ||
										// OtherDocs == 'No'
										// || BankProof == 'Yes - Discrepant' ||
										// BankProof == 'No'
										// || NomineeKYC == 'Yes - Discrepant'
										// || NomineeKYC == 'No') {

										else if ($("#memberDeceasedName").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Member Deceased Name!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#clientIdNominee").val() == ""
												&& $("#stdno").is(':checked')) {
											// alert("status" +
											// $("#currentstatus").val());
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Client ID of Nominee!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else if ($("#clientIdNominee").val().length != 8
												&& $("#stdno").is(':checked')

										) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Client Id should be 8 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#nomineeName").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Nominee Name!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										// ************************************************************///Poooja
										// Validations///**********************************************************

										else if ($("#ClaimForm").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Claim Form!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#DeathCertificate").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Death Certificate!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#MAHC").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& $("#accidentalyes").is(
														':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select MAHC!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;

										} else if ($("#FirPmr").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& $("#accidentalyes").is(
														':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Fir/Pmr!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;

										} else if ($("#OtherDocs").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& $("#accidentalyes").is(
														':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Other Docs!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;

										} else if ($("#BankProof").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Bank Proof!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#NomineeKYC").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Nominee KYC!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#CDF").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select CDF!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#CAS").val() == 'Select'
												&& $("#stdno").is(':checked')
												&& status == "LDR POOL"
												&& status == "DC & DE"
												&& status == "CNC") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select CAS!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										// ************************************************************///Poooja
										// Validations///**********************************************************

										if ($("#accNoNominee").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Account No!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'REGISTRATION POOL'
												|| status == 'DECISION POOL') {
											if ((x.value) != (y.value)) {
												$
														.confirm({
															title : 'Error!',
															content : 'Account Number is not matched!!!',
															buttons : {
																OK : function() {
																	x.type = 'text';
																}
															}
														});
												return false;
											}

										}

										else if ($("#ifscNominee").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter IFSC Code!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#ifscNominee").val().length != 11
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter IFSC code should be 11 digit!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
											disabled
										}

										else if (!$("#ifscNominee").val()
												.match(reg1)
												&& $("#ifscNominee").val() != '00000000000'
												&& $("#stdno").is(':checked')) {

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

										else if ($("#claimApplicable").val() == 'select'
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Option for ClaimApplicable Y/N!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#naturalAccidental").val() == 'select'
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Select Cause of Death!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#sumAssured").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Sum Assured !!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#payablePartner").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Partner Amount!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if ($("#payableNominee").val() == ""
												&& $("#stdno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Nominee Amount!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'CNC'
												&& $("#stdno").is(':checked')
												&& payableNomineeamount > partneramount
												&& partneramount != '0.00') {

											if (confirm("Nominee Amt Greater than Partner Amt.,recheck the CAS! Do you want to Proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if (status == 'CNC'
												&& partneramount == '0'
												&& $("#stdno").is(':checked')) {
											// alert("statuscnc" +status);
											if (confirm("Only Nominee Amt, recheck the CAS! Do you want to Proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if (status == 'DISCREPANCY POOL'
												&& $("#stdno").is(':checked')
												&& $("#ldrDate").val() == "") {
											// alert("status" + status);
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter LDR Date!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}
										// /////////////////////////////////////////////////////////////////////////////POOOOOOOOOOOOOOOOOO////////////////////////////////////////

										else if (status == 'LDR POOL'
												&& $("#stdno").is(':checked')
												&& $("#ldrDate").val() == "") {
											// alert("status" + status);
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter LDR Date!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										// else if ($("#ldrDate").val() == ''
										// && $("#stdno").is(':checked')) {
										// $
										// .confirm({
										// title : 'Error!',
										// content : 'Please Select Documents
										// LDR Date!!!',
										// buttons : {
										// OK : function() {
										// return true;
										// }
										// }
										// });
										// return false;
										// }

										// /////////////////////////////////////////////////////////////////////////////POOOOOOOOOOOOOOOOOO////////////////////////////////////////

										else if (status == 'DC & DE'
												&& $("#mobileno").val() == ""
												&& $("#stdno").is(':checked')) {
											// alert("mobileno" +
											// $("#mobileno").val().length);
											$
													.confirm({
														title : 'Error!',
														content : 'Mobile No. should not be blank!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'DC & DE'
												&& $("#mobileno").val().length != 10
												&& $("#mobileno").val() != '0'
												&& $("#stdno").is(':checked')) {
											// alert("mobileno" +
											// $("#mobileno").val().length);
											$
													.confirm({
														title : 'Error!',
														content : 'Mobile No. should be 10 digit!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'DC & DE'
												&& $("#stdno").is(':checked')
												&& mobNumber
														.match("0000000000")
												|| mobNumber.match("111111111")
												|| mobNumber
														.match("2222222222")
												|| mobNumber
														.match("3333333333")
												|| mobNumber
														.match("4444444444")
												|| mobNumber
														.match("5555555555")
												|| mobNumber
														.match("6666666666")
												|| mobNumber
														.match("7777777777")
												|| mobNumber
														.match("8888888888")
												|| mobNumber
														.match("9999999999")) {
											alert('Please enter valid Mobile number');
											return false;
										}

										else if (status == 'DC & DE'
												&& $("#emailid").val() == ""
												&& $("#stdno").is(':checked')) {
											// alert("mobileno" +
											// $("#mobileno").val().length);
											$
													.confirm({
														title : 'Error!',
														content : 'Email Id should not be blank!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										else if (status == 'DC & DE'
												&& (!emailid.match(rege))
												&& emailid != 'NA'
												&& $("#stdno").is(':checked')) {

											$
													.confirm({
														title : 'Error!',
														content : 'Invalid Email Address!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										//		
										// else if (status == 'DC & DE' &&
										// $("#stdno").is(':checked')) {
										// // var Str = {};
										// // Str["accNoNominee"] =
										// $("#accNoNominee").val();
										// // alert("accNoNominee"+Str);
										//	
										//	
										// var policyNo = {};
										// policyNo["policyNo"] =
										// $("#policyNo").val();
										//	
										// var accNoNominee =
										// $("#accNoNominee").val();
										//	
										// alert("policyNo"+policyNo);
										// alert("accNoNominee"+accNoNominee);
										//
										//
										// $.ajax({
										// type: "GET",
										// dataType: 'json',
										// url:
										// "/partnerclaim/otherpartner/checkaccno",
										// data: policyNo,
										// catche: false,
										// success: function(data) {
										//			
										// for (var i = 0; i < data.length; i++)
										// {
										// var acno = data[i].accNoNominee;
										//			
										// if (acno != accNoNominee) {
										// $.confirm({
										// title: 'Confirm!',
										// content: "Account no. not match
										// Policy moved in MANAGER QUEUE",
										// buttons: {
										// OK: function() {
										// return true;
										// }
										// }
										// });
										// return false;
										// }
										// // else {
										// // location.reload();
										// // return true;
										// // }
										//
										// }
										// },
										//
										// error: function(e) {
										// e
										// }
										//		
										//
										// });
										//
										//
										//
										// }
										//		

										else if (status == 'DC & DE'
												&& payableNomineeamount > partneramount
												&& partneramount != '0.00'
												&& $("#stdno").is(':checked')) {

											if (confirm("Nominee Amt Greater than Partner Amt.,recheck the CAS! Do you want to Proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if (status == 'DC & DE'
												&& partneramount == '0'
												&& $("#stdno").is(':checked')) {
											// alert("statuscnc" +status);
											if (confirm("Only Nominee Amt, recheck the CAS! Do you want to Proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										else if ($("#accidentalyes").is(
												':checked')) {
											if ($("#ClaimForm").val() == "Select"
													|| $("#DeathCertificate")
															.val() == "Select"
													|| $("#MAHC").val() == "Select"
													|| $("#FirPmr").val() == "Select"
													|| $("#OtherDocs").val() == "Select"
													|| $("#BankProof").val() == "Select"
													|| $("#NomineeKYC").val() == "Select"
													|| $("#CDF").val() == "Select"
													|| $("#CAS").val() == "Select") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please select all Document Flag !!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
										}

										else if ($("#accidentalno").is(
												':checked')) {
											if ($("#ClaimForm").val() == "Select"
													|| $("#DeathCertificate")
															.val() == "Select"
													|| $("#BankProof").val() == "Select"
													|| $("#NomineeKYC").val() == "Select"
													|| $("#CDF").val() == "Select"
													|| $("#CAS").val() == "Select") {
												$
														.confirm({
															title : 'Error!',
															content : 'Please select all Document Flag !!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
										}

										if (status == 'REGISTRATION POOL'
												&& (a.value) != (b.value)) {

											// alert("policyno" +policyno);

											$
													.confirm({
														title : 'Error!',
														content : 'Nominee Amt is not Matched! ',
														buttons : {
															OK : function() {
																a.type = 'text';
																$(
																		'#hiddenpolicy')
																		.val(
																				policyno);
																// alert("hiddenpolicy"+hiddenpolicy);
															}
														}
													});
											return false;
										}

										var Strn = {};
										Strn["policyNo"] = $("#policyNo").val();
										// alert("policyNo"+Strn);
										var status = $("#currentstatus").val();

										if (status == 'DECISION POOL'
												&& $("#stdno").is(':checked')) {
											$
													.ajax({
														type : "GET",
														dataType : 'json',
														url : "/partnerclaim/otherpartner/gethiddenpolicy",
														data : Strn,
														catche : false,
														success : function(data) {
															// alert(data.policyNo);
															for (var i = 0; i < data.length; i++) {
																// alert(data[i].policyNo);
																var abc = data[i].policyNo;
																// $("#reverifypayableNominee").val(data[i].reverifypayableNominee)
																// alert("abc" +
																// abc);

																// $.confirm({
																// title:
																// 'Confirm!',
																// content:
																// 'Amount
																// modified at
																// Regn. Kindly
																// re-verify!',
																// buttons: {
																// OK:
																// function() {
																// return true;
																// }
																// }
																// });

																if (abc != ''
																		|| abc != 'NULL') {

																	if (confirm("Amount modified at Regn. Kindly re-verify!")) {
																		return true;
																	} else {
																		return false;

																	}

																}
															}

														},

													});

										}

										if (status == 'REGISTRATION POOL'
												|| status == 'DECISION POOL') {
											if (!$("#ifscNominee").val().match(
													reg1)
													&& $("#ifscNominee").val() != '00000000000'
													&& $("#stdno").is(
															':checked')) {

												$
														.confirm({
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

										}

										// else if ($("#nomineeName").val() ==
										// "" && (status != 'REVERSAL POOL')) {
										// $.confirm({
										// title: 'Error!',
										// content: 'Please Enter Nominee
										// Name!!!',
										// buttons: {
										// OK: function() {
										// return true;
										// }
										// }
										// });
										// return false;
										// }
										//		
										//		
										// else if ($("#accNoNominee").val() ==
										// "" &&
										// parseInt($("#payableNominee").val())
										// != 0 && (status != 'REVERSAL POOL'))
										// {
										// $.confirm({
										// title: 'Error!',
										// content: 'Please Enter Nominee
										// Account!!!',
										// buttons: {
										// OK: function() {
										// return true;
										// }
										// }
										// });
										// return false;
										// }
										//		
										//		
										// else if ($("#ifscNominee").val() ==
										// "" &&
										// parseInt($("#payableNominee").val())
										// != 0) {
										// $.confirm({
										// title: 'Error!',
										// content: 'Please Enter IFSC Code!!!',
										// buttons: {
										// OK: function() {
										// return true;
										// }
										// }
										// });
										// return false;
										// }
										//	

										// else if ($("#payablePartner").val()
										// == "" && $("#pyes").is(':checked')) {
										// $.confirm({
										// title: 'Error!',
										// content: 'Please Enter Partner
										// Amount!!!',
										// buttons: {
										// OK: function() {
										// return true;
										// }
										// }
										// });
										// return false;
										// }

										/*
										 * if (status == 'DISCREPANCY POOL') {
										 * alert("hii" + status); if
										 * ($("#stdyes").is(':checked') &&
										 * $("#standardRemark").val() !=
										 * "select") { alert("Standard remark11" +
										 * standardRemark);
										 * alert(data.standardRemark);
										 * $.confirm({ title: 'Error!', content:
										 * 'Please Recheck the case!!!',
										 * buttons: { OK: function() { return
										 * true; } } }); return false; } } /*
										 * else if (($("#standardRemark").val() ==
										 * "Life assured name mismatch" ||
										 * $("#standardRemark").val() ==
										 * "Nominee name mismatch " ||
										 * $("#standardRemark").val() == "RCD
										 * date mismatch " ||
										 * $("#standardRemark").val() == "LAN no
										 * mismatch" ||
										 * $("#standardRemark").val() == "Amount
										 * mismatch in Claim form & Excel") &&
										 * $("#subStandardReason").val() == "" &&
										 * $("#stdyes").is(':checked')) {
										 * $.confirm({ title: 'Error!', content:
										 * 'Please Enter Sub Standard Reason
										 * !!!', buttons: { OK: function() {
										 * return true; } } }); return false; }
										 * 
										 * 
										 * else if (($("#stdyes").is(':checked') &&
										 * $("#standardRemark").val() == "Claim
										 * Form/ Loan Application Form Required" ||
										 * $("#standardRemark").val() == "Cdf
										 * Form Or Member Consent Form Required" ||
										 * $("#standardRemark").val() ==
										 * "Nominee Kyc Required" ||
										 * $("#standardRemark").val() == "Bank
										 * Details Required" ||
										 * $("#standardRemark").val() == "DC
										 * Required" ||
										 * $("#standardRemark").val() == "LA
										 * Name Mismatch" ||
										 * $("#standardRemark").val() ==
										 * "Nominee Name Mismatch" ||
										 * $("#standardRemark").val() == "Rcd
										 * Required On Claim Form" ||
										 * $("#standardRemark").val() == "Lan
										 * Mismatch" ||
										 * $("#standardRemark").val() == "All
										 * Documents Required" ||
										 * $("#standardRemark").val() == "Bank
										 * Details Required" ||
										 * $("#standardRemark").val() == "LA
										 * Alive" || $("#standardRemark").val() ==
										 * "Dod Is Prior To Rcd" ||
										 * $("#standardRemark").val() == "Call
										 * Need To be Close" ||
										 * $("#standardRemark").val() == "Policy
										 * Not Issued" ||
										 * $("#standardRemark").val() == "All
										 * Documents Required" ||
										 * $("#standardRemark").val() ==
										 * "Lifeassured Need To Attach" ||
										 * $("#standardRemark").val() == "CAS
										 * Required" ||
										 * $("#standardRemark").val() == "Other" ||
										 * $("#standardRemark").val() == "risk
										 * cessation date is prior to DOD" &&
										 * $("#riskCommDate").val() == "" &&
										 * $("#intimationDate").val() == "" &&
										 * $("#dod").val() == "" &&
										 * $("#memberDeceasedName").val() == "" &&
										 * $("#clientIdNominee").val() == "" &&
										 * $("#sumAssured").val() == "" &&
										 * $("#payablePartner").val() == "" &&
										 * $("#payableNominee").val() == "" &&
										 * $("#nomineeName").val() == "" &&
										 * $("#accNoNominee").val() == "" &&
										 * $("#ifscNominee").val() == "")) {
										 * 
										 * return true; }
										 */

										var startDate = new Date($('#dod')
												.val());
										var endDate = new Date($(
												'#riskCommDate').val());
										// alert("dod is........ "+startDate);
										// alert("risk comm date.....
										// "+endDate);

										if ($("#stdno").is(':checked')
												&& Date.parse(startDate) < Date
														.parse(endDate)) {
											$
													.confirm({
														title : 'Error!',
														content : 'Date Of Death Should be Greater Than Risk Commencement Date...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}
										// alert($("#amtmsg").text());
										if ($("#amtmsg").text() != ""
												&& $("#amtmsg").text() == "Amount Not Matched.") {
											$
													.confirm({
														title : 'Error!',
														content : 'Amount Not Matched!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}
										var startDate1 = new Date($(
												'#intimationDate').val());
										var endDate1 = new Date($('#ldrDate')
												.val());
										startDate1
												.setDate(startDate1.getDate() + 30);

										if (Date.parse(endDate1) > Date
												.parse(startDate1)
												&& $('#ldrDate').val() != ''
												&& $("#ldrno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'LDR Date Select But Aprovel rquired...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										var intidate = new Date($(
												'#intimationDate').val());
										if (Date.parse(startDate) > Date
												.parse(intidate)
												&& $('#intimationDate').val() != ''
												&& $("#dodyes").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Intimation date Should be Greater than Death of Date ...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										var nomineename = $("#nomineeName")
												.val();
										var nomineeaccno = $("#accNoNominee")
												.val();
										var nomineeifsc = $("#ifscNominee")
												.val();
										var policy = $("#policyNo").val();
										var status = $("#currentstatus").val();

										// alert("status.......... "+status);

										if (nomineename != ''
												&& $("#nyes").is(':checked')
												&& status != 'CNC') {
											$
													.ajax({
														type : "GET",
														url : "/partnerclaim/otherpartner/checknomineename",
														cache : true,
														data : {
															"nomineename" : nomineename,
															"policy" : policy
														},
														success : function(data) {
															// alert(data);
															if (data == "Nominee name not matched") {
																$
																		.confirm({
																			title : 'Error!',
																			content : data,
																			buttons : {
																				OK : function() {
																					return true;
																				}
																			}
																		});
																return false;
															} else {
																location
																		.reload();
																return true;
															}

														} // end success

													});
											return false;
										} // end if

										if (nomineeaccno != ''
												&& $("#naccyes").is(':checked')
												&& status != 'CNC') {
											$
													.ajax({
														type : "GET",
														url : "/partnerclaim/otherpartner/checknomineeaccno",
														cache : true,
														data : {
															"nomineeaccno" : nomineeaccno,
															"policy" : policy
														},
														success : function(data) {
															// alert(data);
															if (data == "Nominee A/C No. not matched") {
																$
																		.confirm({
																			title : 'Error!',
																			content : data,
																			buttons : {
																				OK : function() {
																					return true;
																				}
																			}
																		});
																return false;
															} else {
																location
																		.reload();
																return true;
															}

														} // end success

													});
											return false;
										} // end if

										if (nomineeifsc != ''
												&& $("#nifscyes")
														.is(':checked')
												&& status != 'CNC') {
											$
													.ajax({
														type : "GET",
														url : "/partnerclaim/otherpartner/checknomineeifsc",
														cache : true,
														data : {
															"nomineeifsc" : nomineeifsc,
															"policy" : policy
														},
														success : function(data) {
															// alert(data);
															if (data == "Nominee IFSC not matched") {
																$
																		.confirm({
																			title : 'Error!',
																			content : data,
																			buttons : {
																				OK : function() {
																					return true;
																				}
																			}
																		});
																return false;
															} else {
																location
																		.reload();
																return true;
															}

														} // end success

													});
											return false;
										} // end if

										/*
										 * var partneramount=
										 * $("#payablePartner").val(); var
										 * payableNomineeamount=
										 * $("#payableNominee").val();
										 * if(partneramount
										 * <=payableNomineeamount) {$.confirm({
										 * title: 'Error!', content: 'Parnter
										 * amount should be Greater than Nominee
										 * amount. Are you sure you want to
										 * proceed?', buttons: { OK: function () {
										 * return true; } } }); return false; }
										 */

										/*
										 * if (
										 * parseInt($("#payableNominee").val())=="0" <
										 * parseInt($("#accNoNominee").val() == "" &&
										 * $("#ifscNominee").val()=="" &&
										 * $("#nomineeName").val()=="")) {
										 * $.confirm({ title: 'Error!', content:
										 * 'Please enter Nominee1
										 * Details...!!!', buttons: { OK:
										 * function () {
										 * 
										 * return true; } } }); return false; }
										 */

										// if
										// (parseInt($("#payableNominee").val())!="0"
										// > parseInt($("#accNoNominee").val()
										// == "" && $("#ifscNominee").val()==""
										// && $("#nomineeName").val()==""))
										var payableNomineeamount = parseInt($(
												"#payableNominee").val());
										var sumAssured = parseInt($(
												'#sumAssured').val());

										if (sumAssured < payableNomineeamount) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please check Nominee amount and sumAssured Details...!!!',
														buttons : {
															OK : function() {

																return true;
															}
														}
													});
											return false;
										}

										// var partneramount =
										// parseInt($("#payablePartner").val());
										// var payableNomineeamount =
										// parseInt($("#payableNominee").val());
										//
										// if (partneramount <
										// payableNomineeamount) {
										// if (confirm("Parnter amount should be
										// Greater than Nominee amount. Are you
										// sure you want to proceed?")) {
										// return true;
										// }
										// else {
										// return false;
										// }
										//
										// }

										// if
										// (parseInt($("#payablePartner").val())
										// <
										// parseInt($("#payableNominee").val()))
										// {
										// if (confirm("Parnter amount should be
										// Greater than Nominee amount. Are you
										// sure you want to proceed?")) {
										// return true;
										// }
										// else {
										// return false;
										// }
										//
										// }

										if ($("#standardRemark").val() != 'select'
												&& $("#stdyes").is(':checked')) {

											if (confirm("Discripency Data . Are you sure you want to proceed?")) {
												return true;
											} else {
												return false;
											}

										}

										if ($('#ldrDate').val() != ''
												&& $('#intimationDate').val() != ''
												& $("#ldrno").is(':checked')) {
											$
													.confirm({
														title : 'Error!',
														content : 'Please select Approval option...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

										/*
										 * if ($('#ldrDate').val() != '' &&
										 * Date.parse(endDate1) >
										 * Date.parse(startDate1) &&
										 * $("#ldryes").is(':checked')){
										 * $.confirm({ title: 'Error!', content:
										 * 'Please select Approval
										 * option...!!!', buttons: { OK:
										 * function () { return true; } } });
										 * return false; }
										 */

										/*
										 * var d = new Date(); var n =
										 * d.toDateString();
										 * 
										 * var startDate1 = new
										 * Date($('#intimationDate').val());
										 * startDate1.setDate(startDate1.getDate()+
										 * 30);
										 * 
										 * 
										 * if ($('#intimationDate').val() != '' &&
										 * $('#ldrDate').val() == '' &&
										 * startDate1 > 0)
										 * 
										 * 
										 * if ( d > startDate1) { $.confirm({
										 * title: 'Error!', content: 'LDR Date
										 * rquired...!!!', buttons: { OK:
										 * function () { return true; } } });
										 * return false; }
										 */

										function dateDiffInDays(
												intimationDatecount, d) {

											return Math
													.round((d - intimationDatecount)
															/ (1000 * 60 * 60 * 24));
										}

																			});

					$("#statusbtn")
							.click(
									function() {
										var policyno = $("#statusno").val();
										// alert("policyno........."+policyno);

										if (policyno == "") {
											$
													.confirm({
														title : 'Error!',
														content : 'Please Enter Policy No. or Lan No. First...!!!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										} else {
											$
													.ajax({
														type : "GET",
														url : "/partnerclaim/otherpartner/checklanstatus",
														cache : true,
														data : {
															"statusno" : policyno
														},
														Sucess : function(data) {
															alert(data);
														}
													});
										}

									});

					var policy = $("#policyNo").val();
					var lanno = $("#lanNo").val();
					var nomineeamt = $("#payableNominee").val();
					var nomineename = $("#nomineeName").val();
					var nomineeaccno = $("#accNoNominee").val();
					var nomineeifsc = $("#ifscNominee").val();
					var partneraccno = $("#accNoPartner").val();
					var partnerifsc = $("#ifscPartner").val();
					var nomineeNM = $("#NMcodeNominee").val();
					var prnreversalreason = $("#prnReversalReason").val();
					var paymentmode = $("#nominee_PaymentMethod").val();
					var mphpaymentmode = $("#mPH_PaymentMethod").val();
					var mphprnreversalreason = $("#mphprnReversalReason").val();
					// $('#dod').attr('disabled',true);
					// $('#ldrDate').attr('disabled',true);

					$("input[name='pstatus']").click(function() {
						if ($("#yes").is(":checked")) {
							$("#policyStatus").removeAttr("readonly");
							$("#policyStatus").removeClass("readonly");
							$("#policyStatus").focus();
						} else {
							$("#policyStatus").attr("readonly", "readonly");
							$("#policyStatus").addClass("readonly");
						}
					});
					$("input[name='dedod']").click(function() {
						if ($("#dodyes").is(":checked")) {
							// $("#dod").removeAttr("readonly");
							$("#dod").removeClass("readonly");
							// $('#dod').removeAttr('disabled');
							$("#dod").focus();
						} else {
							// $("#dod").attr("readonly", "readonly");
							// $('#dod').attr('disabled',true);
							$("#dod").addClass("readonly");
						}
					});
					$("input[name='pamount']").click(function() {
						if ($("#pyes").is(":checked")) {
							$("#payablePartner").removeAttr("readonly");
							$("#payablePartner").removeClass("readonly");
							$("#payablePartner").focus();
						} else {
							$("#payablePartner").attr("readonly", "readonly");
							$("#payablePartner").addClass("readonly");
						}
					});
					$("input[name='namount']")
							.click(
									function() {
										if ($("#nyes").is(":checked")
												&& $("#nnameno").is(":checked")) {
											$("#payableNominee").removeAttr(
													"readonly");
											$("#payableNominee").removeClass(
													"readonly");
											/*
											 * $("#nomineeName").removeAttr("readonly");
											 * $("#nomineeName").removeClass("readonly");
											 * $("#accNoNominee").removeAttr("readonly");
											 * $("#accNoNominee").removeClass("readonly");
											 * $("#ifscNominee").removeAttr("readonly");
											 * $("#ifscNominee").removeClass("readonly");
											 */
											$("#payableNominee").focus();
										} else {
											$("#payableNominee").attr(
													"readonly", "readonly");
											$("#payableNominee").addClass(
													"readonly");
											/*
											 * $("#nomineeName").attr("readonly",
											 * "readonly");
											 * $("#nomineeName").addClass("readonly");
											 * $("#accNoNominee").attr("readonly",
											 * "readonly");
											 * $("#accNoNominee").addClass("readonly");
											 * $("#ifscNominee").attr("readonly",
											 * "readonly");
											 * $("#ifscNominee").addClass("readonly");
											 */
										}
									});
					$("input[name='sumamount']").click(function() {
						if ($("#syes").is(":checked")) {
							$("#sumAssured").removeAttr("readonly");
							$("#sumAssured").removeClass("readonly");
							$("#sumAssured").focus();
						} else {
							$("#sumAssured").attr("readonly", "readonly");
							$("#sumAssured").addClass("readonly");
						}
					});
					$("input[name='sremark']")
							.click(
									function() {
										if ($("#stdyes").is(":checked")) {
											$("#standardRemark").removeAttr(
													"readonly");
											$("#standardRemark").removeClass(
													"readonly");
											$("#subStandardReason").removeAttr(
													"readonly");
											$("#subStandardReason")
													.removeClass("readonly");
											$("#standardRemark").focus();
											// $("#standardRemark").removeAttr("disabled");
										} else {
											$("#standardRemark").attr(
													"readonly", "readonly");
											$("#standardRemark").addClass(
													"readonly");
											$("#subStandardReason").attr(
													"readonly", "readonly");
											$("#subStandardReason").addClass(
													"readonly");
											// $("#standardRemark").attr("disabled","disabled");
											$("#standardRemark").val("select");
										}
									});
					$("input[name='ldrdate']").click(function() {
						if ($("#ldrno").is(":checked")) {
							// $("#ldrDate").removeAttr("readonly");
							$("#ldrDate").removeClass("readonly");
							$("#ldrDocument").removeAttr("readonly");
							$("#ldrDocument").removeClass("readonly");
							// $('#ldrDate').removeAttr('disabled');
							$("#ldrDate").focus();
						} else {
							// $("#ldrDate").attr("readonly", "readonly");
							$("#ldrDate").addClass("readonly");
							$("#ldrDocument").attr("readonly", "readonly");
							$("#ldrDocument	").addClass("readonly");
							// $('#ldrDate').attr('disabled',true);
						}

					});
					$("input[name='denname']").click(function() {
						if ($("#nnameyes").is(":checked")) {
							$("#nomineeName").removeAttr("readonly");
							$("#nomineeName").removeClass("readonly");
							$("#nomineeName").focus();
						} else {
							$("#nomineeName").attr("readonly", "readonly");
							$("#nomineeName").addClass("readonly");
						}
					});
					$("input[name='deacc']").click(function() {
						if ($("#naccyes").is(":checked")) {
							$("#accNoNominee").removeAttr("readonly");
							$("#accNoNominee").removeClass("readonly");
							$("#accNoNominee").focus();
						} else {
							$("#accNoNominee").attr("readonly", "readonly");
							$("#accNoNominee").addClass("readonly");
						}
					});
					$("input[name='vacc']").click(function() {
						if ($("#vaccyes").is(":checked")) {
							$("#vaccnumber").removeAttr("readonly");
							$("#vaccnumber").removeClass("readonly");
							$("#vaccnumber").focus();
						} else {
							$("#vaccnumber").attr("readonly", "readonly");
							$("#vaccnumber").addClass("readonly");
						}
					});
					$("input[name='deifsc']").click(function() {
						if ($("#nifscyes").is(":checked")) {
							$("#ifscNominee").removeAttr("readonly");
							$("#ifscNominee").removeClass("readonly");
							$("#ifscNominee").focus();
						} else {
							$("#ifscNominee").attr("readonly", "readonly");
							$("#ifscNominee").addClass("readonly");
						}
					});

					$("input[name='renname']").click(
							function() {
								if ($("#reasonyes").is(":checked")) {
									$("#prnReversalReason").removeAttr(
											"readonly");
									$("#prnReversalReason").removeClass(
											"readonly");
									$("#prnReversalReason").focus();
								} else {
									$("#prnReversalReason").attr("readonly",
											"readonly");
									$("#prnReversalReason")
											.addClass("readonly");
								}
							});

					$("input[name='mphrenname']").click(
							function() {
								if ($("#mphreasonyes").is(":checked")) {
									$("#mphprnReversalReason").removeAttr(
											"readonly");
									$("#mphprnReversalReason").removeClass(
											"readonly");
									$("#mphprnReversalReason").focus();
								} else {
									$("#mphprnReversalReason").attr("readonly",
											"readonly");
									$("#mphprnReversalReason").addClass(
											"readonly");
								}
							});
					if ($("#standardRemark").val() != 'select') {
						$("#stdyes").attr("checked", "checked");
						$("#standardRemark").removeAttr("readonly");
						$("#standardRemark").removeClass("readonly");
						$("#subStandardReason").removeAttr("readonly");
						$("#subStandardReason").removeClass("readonly");
						// $("#standardRemark").removeAttr("disabled");
					} else {
						$("#stdno").attr("checked", "checked");
						$("#standardRemark").attr("readonly", "readonly");
						$("#standardRemark").addClass("readonly");
						$("#subStandardReason").attr("readonly", "readonly");
						$("#subStandardReason").addClass("readonly");
						// $("#standardRemark").attr("disabled","disabled");
						$("#standardRemark").val("select");
					}

					// ===================================One rs changes
					// ===========================================================

					$("input[name='deonersnname']")
							.click(
									function() {
										if ($("#onersnameyes").is(":checked")) {
											$("#onersnomineename").removeAttr(
													"readonly");
											$("#onersnomineename").removeClass(
													"readonly");
											$("#onersnomineename").focus();
										} else {
											$("#onersnomineename").attr(
													"readonly", "readonly");
											$("#onersnomineename").addClass(
													"readonly");
										}
									});

					$("input[name='onersdeacc']").click(function() {
						if ($("#onersnaccyes").is(":checked")) {
							$("#onersaccNo").removeAttr("readonly");
							$("#onersaccNo").removeClass("readonly");
							$("#onersaccNo").focus();
						} else {
							$("#onersaccNo").attr("readonly", "readonly");
							$("#onersaccNo").addClass("readonly");
						}
					});

					$("input[name='onersdeifsc']")
							.click(
									function() {
										if ($("#onersnifscyes").is(":checked")) {
											$("#onersifscNominee").removeAttr(
													"readonly");
											$("#onersifscNominee").removeClass(
													"readonly");
											$("#onersifscNominee").focus();
										} else {
											$("#onersifscNominee").attr(
													"readonly", "readonly");
											$("#onersifscNominee").addClass(
													"readonly");
										}
									});

					// ==========================================Added new field
					// in pc
					// tracker============================================================

					$("input[name='mobno']").click(function() {
						if ($("#mobyes").is(":checked")) {
							$("#mobileno").removeAttr("readonly");
							$("#mobileno").removeClass("readonly");
							$("#mobileno").focus();
						} else {
							$("#mobileno").attr("readonly", "readonly");
							$("#mobileno").addClass("readonly");
						}
					});

					$("input[name='email']").click(function() {
						if ($("#emailyes").is(":checked")) {
							$("#emailid").removeAttr("readonly");
							$("#emailid").removeClass("readonly");
							$("#emailid").focus();
						} else {
							$("#emailid").attr("readonly", "readonly");
							$("#emailid").addClass("readonly");
						}
					});

					$("input[name='reverifynamount']").click(
							function() {
								if ($("#reverifynyes").is(":checked")) {
									$("#reverifypayableNominee").removeAttr(
											"readonly");
									$("#reverifypayableNominee").removeClass(
											"readonly");
									$("#reverifypayableNominee").focus();
								} else {
									$("#reverifypayableNominee").attr(
											"readonly", "readonly");
									$("#reverifypayableNominee").addClass(
											"readonly");

								}
							});

					// ============================Ac no
					// control=====================================================

					$("input[name='vac']").click(
							function() {
								if ($("#vacyes").is(":checked")) {
									$("#verifiedaccNoNominee").removeAttr(
											"readonly");
									$("#verifiedaccNoNominee").removeClass(
											"readonly");
									$("#verifiedaccNoNominee").focus();
								} else {
									$("#verifiedaccNoNominee").attr("readonly",
											"readonly");
									$("#verifiedaccNoNominee").addClass(
											"readonly");

								}
							});

					$("input[name='vifsc']").click(
							function() {
								if ($("#vifscyes").is(":checked")) {
									$("#verifiedifscNominee").removeAttr(
											"readonly");
									$("#verifiedifscNominee").removeClass(
											"readonly");
									$("#verifiedifscNominee").focus();
								} else {
									$("#verifiedifscNominee").attr("readonly",
											"readonly");
									$("#verifiedifscNominee").addClass(
											"readonly");

								}
							});

					$("input[name='verifiedsumamount']").click(
							function() {
								if ($("#vsyes").is(":checked")) {
									$("#verifiedsumAssured").removeAttr(
											"readonly");
									$("#verifiedsumAssured").removeClass(
											"readonly");
									$("#verifiedsumAssured").focus();
								} else {
									$("#verifiedsumAssured").attr("readonly",
											"readonly");
									$("#verifiedsumAssured").addClass(
											"readonly");
								}
							});

					$("input[name='verifiedpamount']").click(
							function() {
								if ($("#vpyes").is(":checked")) {
									$("#verifiedpayablePartner").removeAttr(
											"readonly");
									$("#verifiedpayablePartner").removeClass(
											"readonly");
									$("#verifiedpayablePartner").focus();
								} else {
									$("#verifiedpayablePartner").attr(
											"readonly", "readonly");
									$("#verifiedpayablePartner").addClass(
											"readonly");
								}
							});

					$("input[name='verifiednamount']").click(
							function() {
								if ($("#vnyes").is(":checked")) {
									$("#verifiedpayableNominee").removeAttr(
											"readonly");
									$("#verifiedpayableNominee").removeClass(
											"readonly");
									$("#verifiedpayableNominee").focus();
								} else {
									$("#verifiedpayableNominee").attr(
											"readonly", "readonly");
									$("#verifiedpayableNominee").addClass(
											"readonly");
								}
							});

					$('#intimationDate')
							.blur(
									function() {
										if ($('#intimationDate').val() != "") {
											if (ValidateDate() == false) {
												$
														.confirm({
															title : 'Error!',
															content : 'Date Format Of Intimation Date Is Wrong!!!',
															buttons : {
																OK : function() {
																	return true;
																}
															}
														});
												return false;
											}
										}
									});

					// alert ("daysDiff"+daysDiff)
					var dd = 31;
					$('#intimationDate')
							.change(
									function() {

										var d = new Date();
										var n = d.toDateString();
										// alert("today date...."+d);
										var intimationDatecount = new Date($(
												'#intimationDate').val());

										// /alert("intimationDatecount date
										// is..... "+intimationDatecount)
										// var daysDiff=dateDiffInDays(new
										// Date(intimationDatecount), new
										// Date(d));
										d.setDate(d.getDate() - 30);
										// alert("new date is..... "+d);

										if (intimationDatecount < d) {
											$
													.confirm({
														title : 'Error!',
														content : 'PLEASE CHECK LDR DATE AND INTIMATION DATE!!!!!!',
														buttons : {
															OK : function() {

																$('#ldrDate')
																		.val('');
																return true;
															}
														}
													});
											return false;
										}
									});

					// $('#dod').blur(function() {
					// if ($('#dod').val() != "") {
					// if (ValidateDate1() == false) {
					// $.confirm({
					// title: 'Error!',
					// content: 'Date Format Of Death Of Date Is Wrong!!!',
					// buttons: {
					// OK: function() {
					// return true;
					// }
					// }
					// });
					// return false;
					// }
					// }
					// });
					// $('#riskCommDate').blur(function() {
					// if ($('#riskCommDate').val() != "") {
					// if (ValidateDate2() == false) {
					// $.confirm({
					// title: 'Error!',
					// content: 'Date Format of Risk Commencement Date Is
					// Wrong!!!',
					// buttons: {
					// OK: function() {
					// return true;
					// }
					// }
					// });
					// return false;
					// }
					// }
					// });
					// $('#ldrDate')
					// .blur(
					// function() {
					// if ($('#ldrDate').val() != "") {
					// if (ValidateDate3() == false) {
					// $
					// .confirm({
					// title : 'Error!',
					// content : 'Date Format Of LDR Date Is Wrong!!!',
					// buttons : {
					// OK : function() {
					// return true;
					// }
					// }
					// });
					// return false;
					// }
					// }
					// });

					$('#payableNominee').blur(function() {
						var payamount = $('#payableNominee').val();
						var policy = $('#policyNo').val();
						if (payamount != "") {
							if (payamount.indexOf(".") < 0) {
								// alert("hiii");
								var newamout = payamount + ".00";
								// alert("success..."+newamout);
								$('#payableNominee').val(newamout);
							} else {
								if (payamount.length == 4) {
									var newamout = differ + "0";
									$('#payableNominee').val(newamout);
								} else {
									$('#payableNominee').val(payamount);
								}
							}

							var amount;
							if (payamount.indexOf(".") < 0) {
								amount = newamout;
							} else {
								amount = payamount;
							}

						}

					});

					$('#payablePartner').blur(function() {
						var payamount = $('#payablePartner').val();
						if (payamount != "") {
							if (payamount.indexOf(".") < 0) {
								// alert("hiii");
								var newamout = payamount + ".00";
								// alert("success..."+newamout);
								$('#payablePartner').val(newamout);
							} else {
								if (payamount.length == 4) {
									var newamout = differ + "0";
									$('#payablePartner').val(newamout);
								} else {
									$('#payablePartner').val(payamount);
								}
							}
						}
					});

					$('#sumAssured').blur(function() {
						var payamount = $('#sumAssured').val();
						if (payamount != "") {
							if (payamount.indexOf(".") < 0) {
								// alert("hiii");
								var newamout = payamount + ".00";
								// alert("success..."+newamout);
								$('#sumAssured').val(newamout);
							} else {
								if (payamount.length == 4) {
									var newamout = differ + "0";
									$('#sumAssured').val(newamout);
								} else {
									$('#sumAssured').val(payamount);
								}
							}
						}
					});

					$('#payableNominee12').blur(
							function() {
								var partneramount = $("#payablePartner").val();
								var sumAssured = $("#sumAssured").val();
								var nomineeamount = $("#payableNominee").val();

								var totalamt = parseFloat(partneramount)
										+ parseFloat(nomineeamount);
								// alert("totalamt........... "+totalamt);
								if (sumAssured == totalamt) {
									$("#amtmsg").html("Amount Matched.");
									$("#amtmsg").css({
										"margin" : "0",
										"font-size" : "15px",
										"color" : "green",
										"font-weight" : "bold",
										"float" : "right"
									});

								} else {
									$("#amtmsg").html("Amount Not Matched.");
									$("#amtmsg").css({
										"margin" : "0",
										"font-size" : "15px",
										"color" : "red",
										"font-weight" : "bold",
										"float" : "right"
									});
								}

							});

					$('#payablePartner')
							.blur(
									function() {
										var partneramount = $("#payablePartner")
												.val();
										var sumAssured = $("#sumAssured").val();
										var differ = 0;
										if ((partneramount != null || partneramount != "")
												&& (sumAssured != null || sumAssured != "")) {
											differ = parseFloat(sumAssured)
													- parseFloat(partneramount);
											// alert("differ.... "+differ);
											if (!isNaN(differ)) {
												$('#sumamt').val(differ);
												var sumamount = $("#sumamt")
														.val();
												// alert("sumamount.........
												// "+sumamount);
												if (sumamount.indexOf(".") < 0) {
													var newamout = differ
															+ ".00";
													// alert("newamout.....
													// "+newamout);
													$('#payableNominee').val(
															newamout);
													// $("#amtmsg").html("Amount
													// Matched.");
													// $("#amtmsg").css({"margin":
													// "0", "font-size": "15px",
													// "color" : "green",
													// "font-weight" :
													// "bold","float":"right"});
												} else {
													// alert("sumamount.length........
													// "+sumamount.length);
													if (sumamount.length == 4) {
														var newamout = differ
																+ "0";
														$('#payableNominee')
																.val(newamout);
														// $("#amtmsg").html("Amount
														// Matched.");
														// $("#amtmsg").css({"margin":
														// "0", "font-size":
														// "15px", "color" :
														// "green",
														// "font-weight" :
														// "bold","float":"right"});
													} else {
														$('#payableNominee')
																.val(
																		differ
																				.toFixed(2));
														// $("#amtmsg").html("Amount
														// Matched.");
														// $("#amtmsg").css({"margin":
														// "0", "font-size":
														// "15px", "color" :
														// "green",
														// "font-weight" :
														// "bold","float":"right"});
													}
												}
											} else {
												document
														.getElementById('payableNominee').value = "";
												// $('#payableNominee').val() ==
												// '';
											}
										}

									});

					$('#reverifypayableNominee')
							.blur(
									function() {
										// var status =
										// $("#currentstatus").val();
										var partneramount = parseInt($(
												"#payablePartner").val());
										var payableNomineeamount = parseInt($(
												"#payableNominee").val());

										if (payableNomineeamount > partneramount) {
											$
													.confirm({
														title : 'Error!',
														content : 'Nominee Amt is greater than MPH, Amount to be verified!',
														buttons : {
															OK : function() {
																return true;
															}
														}
													});
											return false;
										}

									});

					$('#verifiedpayablePartner').blur(
							function() {
								var vpayamount = $('#verifiedpayablePartner')
										.val();
								if (vpayamount != "") {
									if (vpayamount.indexOf(".") < 0) {
										// alert("hiii");
										var vnewamout = vpayamount + ".00";
										// alert("success..."+newamout);
										$('#verifiedpayablePartner').val(
												vnewamout);
									} else {
										if (vpayamount.length == 4) {
											var vnewamout = differ + "0";
											$('#verifiedpayablePartner').val(
													vnewamout);
										} else {
											$('#verifiedpayablePartner').val(
													vpayamount);
										}
									}
								}
							});

					$('#verifiedpayablePartner')
							.blur(
									function() {
										var vpartneramount = $(
												"#verifiedpayablePartner")
												.val();
										var vsumAssured = $(
												"#verifiedsumAssured").val();
										var differ = 0;
										if ((vpartneramount != null || vpartneramount != "")
												&& (vsumAssured != null || vsumAssured != "")) {
											differ = parseFloat(vsumAssured)
													- parseFloat(vpartneramount);
											// alert("differ.... "+differ);
											if (!isNaN(differ)) {
												$('#vsumamt').val(differ);
												var vsumamount = $("#vsumamt")
														.val();
												// alert("sumamount.........
												// "+sumamount);
												if (vsumamount.indexOf(".") < 0) {
													var vvnewamout = differ
															+ ".00";
													// alert("newamout.....
													// "+newamout);
													$('#verifiedpayableNominee')
															.val(vvnewamout);
													// $("#amtmsg").html("Amount
													// Matched.");
													// $("#amtmsg").css({"margin":
													// "0", "font-size": "15px",
													// "color" : "green",
													// "font-weight" :
													// "bold","float":"right"});
												} else {
													// alert("sumamount.length........
													// "+sumamount.length);
													if (vsumamount.length == 4) {
														var vvnewamout = differ
																+ "0";
														$(
																'#verifiedpayableNominee')
																.val(vvnewamout);
														// $("#amtmsg").html("Amount
														// Matched.");
														// $("#amtmsg").css({"margin":
														// "0", "font-size":
														// "15px", "color" :
														// "green",
														// "font-weight" :
														// "bold","float":"right"});
													} else {
														$(
																'#verifiedpayableNominee')
																.val(
																		differ
																				.toFixed(2));
														// $("#amtmsg").html("Amount
														// Matched.");
														// $("#amtmsg").css({"margin":
														// "0", "font-size":
														// "15px", "color" :
														// "green",
														// "font-weight" :
														// "bold","float":"right"});
													}
												}
											} else {
												document
														.getElementById('verifiedpayableNominee').value = "";
												// $('#payableNominee').val() ==
												// '';
											}
										}

									});

					$('#verifiedsumAssured').blur(function() {
						var spayamount = $('#verifiedsumAssured').val();
						if (spayamount != "") {
							if (spayamount.indexOf(".") < 0) {
								// alert("hiii");
								var snewamout = spayamount + ".00";
								// alert("success..."+newamout);
								$('#verifiedsumAssured').val(snewamout);
							} else {
								if (spayamount.length == 4) {
									var snewamout = differ + "0";
									$('#verifiedsumAssured').val(snewamout);
								} else {
									$('#verifiedsumAssured').val(spayamount);
								}
							}
						}
					});

					// $('#vaccnumber').blur(function() {
					// var Strn = {};
					// Strn["policyNo"] = $("#policyNo").val();
					// //alert("policyNo"+Strn);
					// var status = $("#currentstatus").val();
					//		
					// if (status = 'DECISION POOL' &&
					// $("#vaccyes").is(':checked') ) {
					// $.ajax({
					// type: "GET",
					// dataType: 'json',
					// url: "/partnerclaim/otherpartner/gethiddenpolicy",
					// data: Strn,
					// catche: false,
					// success: function(data) {
					// // alert(data.policyNo);
					// for (var i = 0; i < data.length; i++) {
					// //alert(data[i].policyNo);
					// var abc = data[i].policyNo;
					// //$("#reverifypayableNominee").val(data[i].reverifypayableNominee)
					// // alert("abc" + abc);
					//              
					// if (abc != '' || abc != 'NULL'){
					//	
					//	
					// $.confirm({
					// title: 'Confirm!',
					// content: 'Amount modified at Regn. Kindly re-verify!',
					// buttons: {
					// OK: function() {
					// return true;
					// }
					// }
					// });
					// // if (confirm("Amount modified at Regn. Kindly
					// re-verify!")) {
					// // return true;
					// // }
					// // else {
					// return false;
					// // }
					//	          
					//	          
					//	          
					//	          
					//	      
					// }
					//           
					// //
					// }
					// },
					//
					// error: function(e) {
					// e
					// }
					//
					// });
					//
					// }
					//	
					// });

					// $('#payablePartner').blur(function() {
					//
					// var partneramount = parseInt($("#payablePartner").val());
					// var payableNomineeamount =
					// parseInt($("#payableNominee").val());
					//
					// if (partneramount < payableNomineeamount) {
					// $.confirm({
					// title: 'Error!',
					// content: 'Parnter amount should be Greater than Nominee
					// amount. Are you sure you want to proceed?',
					// buttons: {
					// OK: function() {
					// return true;
					// }
					// }
					// });
					// return false;
					// }
					//
					// });

					$('#nomineeName').blur(function() {
						$("#nnameno").prop("checked", true);
					});

					$('#accNoNominee').blur(function() {
						$("#naccno").prop("checked", true);
					});

					$('#ifscNominee').blur(function() {
						$("#nifscno").prop("checked", true);
					});

					$('#sumAssured').blur(function() {
						$("#sno").prop("checked", true);
					});

					$('#payablePartner').blur(function() {
						$("#pno").prop("checked", true);
					});

					$('#payableNominee').blur(function() {
						$("#nno").prop("checked", true);
					});

					$('#ldrDate').blur(function() {
						$("#ldrno").prop("checked", true);
					});

					$('#prnReversalReason').blur(function() {
						$("#reasonno").prop("checked", true);
					});

					$('#mphprnReversalReason').blur(function() {
						$("#mphrenname").prop("checked", true);
					});

					$('#mobileno').blur(function() {
						$("#mobino").prop("checked", true);
					});

					$('#emailid').blur(function() {
						$("#emailno").prop("checked", true);
					});

					/*
					 * var d = new Date(); var n = d.toDateString(); alert(d);
					 * var startDate1 = new Date($('#intimationDate').val());
					 * startDate1.setDate(startDate1.getDate()+ 30);
					 * alert("startDate1............"+startDate1)
					 */

					/*
					 * $('#payablePartner').blur(function(){ var sumAssured=
					 * $("#sumAssured").val(); var partneramount=
					 * $("#payablePartner").val();
					 * 
					 * 
					 * if(sumAssured <= partneramount) {$.confirm({ title:
					 * 'Error!', content: 'Please Check sumAssured And
					 * partneramount Amount!!!. Are you sure you want to
					 * proceed?', buttons: { OK: function () { return true; } }
					 * }); return false;}
					 * 
					 * });
					 * 
					 */

					/*--------------------------- //Data Entry Validation ---------------------------------------*/

					$("#searchpolicy1").keyup(function() {
						var value = $(this).val();
						// alert("value........ "+value);

						$(".todolistmaindiv table tr").each(function(index) {
							if (index !== 0) {
								$row = $(this);
								var id = $row.find("td:eq(2)").text();
								if (id.indexOf(value) !== 0) {
									$row.hide();
								} else {
									$row.show();
								}
							}
						});

					});

					$("#riskCommDate").datepicker({
						changeMonth : true,
						changeYear : true,
						dateFormat : 'dd-M-yy'
					});

					$("#intimationDate").datepicker({
						changeMonth : true,
						changeYear : true,
						dateFormat : 'dd-M-yy'
					});

					$("#dod").datepicker({
						changeMonth : true,
						changeYear : true,
						dateFormat : 'dd-M-yy'
					});

					$("#ldrDate").datepicker({
						changeMonth : true,
						changeYear : true,
						dateFormat : 'dd-M-yy'
					});

				});

/*------------------------------- only numeric values allowed -------------------------------------------*/
var specialKeys = new Array();
specialKeys.push(8); // Backspace
specialKeys.push(9); // Tab
specialKeys.push(46); // Delete
specialKeys.push(36); // Home
specialKeys.push(35); // End
specialKeys.push(37); // Left
specialKeys.push(39); // Right

function IsNumeric(e) {
	var keyCode = e.keyCode == 0 ? e.charCode : e.keyCode;
	var ret = ((keyCode >= 48 && keyCode <= 57) || (specialKeys
			.indexOf(e.keyCode) != -1 && e.charCode != e.keyCode));
	// document.getElementById("error").style.display = ret ? "none" : "inline";

	if (ret == false) {
		alert("Only Numeric Values are Allowed");
		return false;
	}

}
function IsAlphaCharacter(e) {
	var keyCode = e.keyCode == 0 ? e.charCode : e.keyCode;
	var ret = ((keyCode >= 65 && keyCode <= 90)
			|| (keyCode >= 97 && keyCode <= 122) || (specialKeys
			.indexOf(e.keyCode) != -1 && e.charCode != e.keyCode));
	// document.getElementById("error").style.display = ret ? "none" : "inline";
	// alert("heeeyyy"+keyCode);
	if (keyCode == 32 || keyCode == 188 || keyCode == 44 || keyCode == 46
			|| keyCode == 47 || keyCode == 38) {
		return true;
	}

	if (ret == false) {
		alert("Only Text are Allowed");
		return false;
	}
}

/*------------------------------- //only numeric values allowed -------------------------------------------*/

function ValidateDate() {
	var dtValue = $('#intimationDate').val();
	var dtRegex = new RegExp(
			"^([0]?[1-9]|[1-2]\\d|3[0-1])-(JAN|FEB|MAR|APR|MAY|JUN|JULY|AUG|SEP|OCT|NOV|DEC)-[1-2]\\d{3}$",
			'i');
	return dtRegex.test(dtValue);
}
function ValidateDate1() {
	var dtValue = $('#dod').val();
	var dtRegex = new RegExp(
			"^([0]?[1-9]|[1-2]\\d|3[0-1])-(JAN|FEB|MAR|APR|MAY|JUN|JULY|AUG|SEP|OCT|NOV|DEC)-[1-2]\\d{3}$",
			'i');
	return dtRegex.test(dtValue);
}
function ValidateDate2() {
	var dtValue = $('#riskCommDate').val();
	var dtRegex = new RegExp(
			"^([0]?[1-9]|[1-2]\\d|3[0-1])-(JAN|FEB|MAR|APR|MAY|JUN|JULY|AUG|SEP|OCT|NOV|DEC)-[1-2]\\d{3}$",
			'i');
	return dtRegex.test(dtValue);
}
function ValidateDate3() {
	var dtValue = $('#ldrDate').val();
	var dtRegex = new RegExp(
			"^([0]?[1-9]|[1-2]\\d|3[0-1])-(JAN|FEB|MAR|APR|MAY|JUN|JULY|AUG|SEP|OCT|NOV|DEC)-[1-2]\\d{3}$",
			'i');
	return dtRegex.test(dtValue);
}

/*
 * $("#searchpolicy").blur(function(){ if($("#searchpolicy").val() == ''){
 * //$("#policyStatus").focus();
 * 
 * $.confirm({ title: 'Error!', content: 'Please enter policy status...!!!',
 * buttons: { OK: function () { return true; } } }); return false; } });
 */

/*
 * else if($("#selectteamleader").val()==''){ $.confirm({ title: 'Error!',
 * content: 'Please select employee...!!!', buttons: { OK: function () { return
 * true; } } }); return false; }
 */

/*
 * $("#payableNominee").click(function(){ var nomineeamnt = $("#namount").val();
 * var select= $("#nyes").val(); //alert("select....."+selectoption);
 * if(selectoption == "select") { $.confirm({ title: 'Error!', content: 'Please
 * select option!!!', buttons: { OK: function () { return true; } } }); return
 * false; } else if(select == "nyes"){ if(nomineeamnt == "") { $.confirm({
 * title: 'Error!', content: 'Please Enter Nominee amount!!!', buttons: { OK:
 * function () { return true; } } }); return false; } if(nomineeamnt !=
 * $("#namount").val()) { $.confirm({ title: 'Error!', content: 'Amount not
 * matched!!!', buttons: { OK: function () { return true; } } }); return false; }
 * if(nomineeamnt != "") { $.ajax({ type: "GET", url:
 * "/partnerclaim/otherpartner/payableNominee", cache:true, data:
 * {"payableNominee":payableNominee}, success: function(getdata) {
 * //alert(data); if(data == 'exist') { $.ajax({ type: "GET", url:
 * "/partnerclaim/otherpartner/payableNominee", cache:true, data:
 * {"payableNominee":payableNominee}, success: function(data) {
 * //alert(data.payableNominee); $("#sumAssured").val(data.sumAssured);
 * $("#nomineeName").val(data.nomineeName);
 * $("#accNoNominee").val(data.accNoNominee);
 * $("#payableNominee").val(data.payableNominee);
 * $("#ifscNominee").val(data.ifscNominee); } }); return false; } else {
 * $.confirm({ title: 'Error!', content: data, buttons: { OK: function () {
 * return true; } } }); return false; } } }); return false; } } });
 */

/*
 * var startDate3 = new Date($('#dod').val()); var endDate3 = new
 * Date($('#intimationDate').val()); //alert("dod is........ "+startDate);
 * //alert("intimationDate..... "+endDate);
 * 
 * if (Date.parse(startDate3) > Date.parse(endDate3)){ $.confirm({ title:
 * 'Error!', content: 'Intimation date Should be Greater than Death of Date
 * ...!!!', buttons: { OK: function () { return true; } } }); return false; }
 * 
 * if ($('#ldrDate').val() != '' && Date.parse(endDate1) >
 * Date.parse(startDate1) && $("#ldrno").is(':checked')){ $.confirm({ title:
 * 'Error!', content: 'Please select Approval option...!!!', buttons: { OK:
 * function () { return true; } } }); return false; }
 */

// alert("payamount.... "+amount);
/*
 * $.ajax({ type: "GET", url: "/partnerclaim/otherpartner/checkpayablenominee",
 * cache:true, data: {"payamount":amount, "policy":policy}, success:
 * function(data) { //alert("msg is....... "+data);
 * 
 * if(data == 'Amount Matched.') { $.confirm({ title: 'Success!', content: data,
 * buttons: { OK: function () { return true; } } }); return false; } else {
 * $.confirm({ title: 'Error!', content: data, buttons: { OK: function () {
 * return true; } } }); return false; } } });
 */
// return false;
/*
 * $('#nnameno').blur(function() { if($('#nnameno').val() != "") { if
 * (ValidateDate4() == false) { $.confirm({ title: 'Error!', content: 'Enter
 * Nominee name!!!', buttons: { OK: function () { return true; } } }); return
 * false; } } });
 */

/*
 * $('#payableNominee').blur(function(){ var partneramount=
 * $("#payablePartner").val(); var nomineeamount= $("#payableNominee").val();
 * var differ = 0; if((partneramount != null || partneramount != "") &&
 * (nomineeamount != null || nomineeamount != "")) { differ =
 * parseFloat(partneramount) + parseFloat(nomineeamount); //alert("differ....
 * "+differ); $('#sumamt').val(differ); var sumamount= $("#sumamt").val();
 * //alert("sumamount......... "+sumamount); if(sumamount.indexOf(".") < 0) {
 * var newamout = differ+".00"; //alert("newamout..... "+newamout);
 * $('#sumAssured').val(newamout); } else { //alert("sumamount.length........
 * "+sumamount.length); if(sumamount.length == 4) { var newamout = differ+"0";
 * $('#sumAssured').val(newamout); } else { $('#sumAssured').val(differ); } } }
 * });
 * 
 * $('#payablePartner').blur(function(){ var partneramount=
 * $("#payablePartner").val(); var nomineeamount= $("#payableNominee").val();
 * var differ = 0; if((partneramount != null || partneramount != "") &&
 * (nomineeamount != null || nomineeamount != "")) { differ =
 * parseFloat(partneramount) + parseFloat(nomineeamount); //alert("differ....
 * "+differ); $('#sumamt').val(differ); var sumamount= $("#sumamt").val();
 * //alert("sumamount......... "+sumamount); if(sumamount.indexOf(".") < 0) {
 * var newamout = differ+".00"; //alert("newamout..... "+newamout);
 * $('#sumAssured').val(newamout); } else { //alert("sumamount.length........
 * "+sumamount.length); if(sumamount.length == 4) { var newamout = differ+"0";
 * $('#sumAssured').val(newamout); } else { $('#sumAssured').val(differ); } } }
 * });
 */

// function getMphDetails(x) {
// var mphclientid = x.value;
//
// // if(mphclientid.length==8)
// {
// if($('#clientIdPartner').val()=='8') {
// $.get("/partnerclaim/otherpartner/getMphDetails", function(data){
// alert(data);
// if(!data){
// alert("Invalid Client Id of Partner");
// document.getElementById("clientIdPartner").value = "";
// document.getElementById("accNoPartner").value = "";
// document.getElementById("ifscPartner").value = "";
// document.getElementById("micrPartner").value = "";
// document.getElementById("mPH_PaymentMethod").value = "";
//				
// return false;
// }
// else {
// document.getElementById("accNoPartner").value = data.accNoPartner;
// document.getElementById("ifscPartner").value = data.ifscPartner;
// document.getElementById("micrPartner").value = data.micrPartner;
// document.getElementById("mPH_PaymentMethod").value = data.mPH_PaymentMethod;
// }
//			
// });
// }
//	
// }
function fn() {
	// var Str = document.getElementById("clientIdPartner").value;

	var Str = {};
	Str["assignee_Code"] = $("#assignee_Code").val();
	// alert("client id"+Str);
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/partnerclaim/otherpartner/getMphDetails",
		data : Str,
		catche : false,
		success : function(data) {

			for (var i = 0; i < data.length; i++) {
				$("#bank_account_no").val(data[i].bank_account_no), $(
						"#iFSC_code").val(data[i].ifsc_code), $("#nM_Code")
						.val(data[i].nm_Code), $("#paymentMethod").val(
						data[i].paymentMethod);

				// $("#bank_account_no").val = data.bank_account_no;
				// $("#iFSC_code").val = data.iFSC_code;
				// $("#nM_Code").val = data.nM_Code;
				// $("#paymentMethod").val = data.paymentMethod;

			}
		},

		error : function(e) {
			e
		}

	});

}

function getSelectedValue() {
	// var index = document.getElementById('dropdown').selectedIndex;
	// alert("Reversal Type is : "+document.getElementById('dropdown').value);
	// alert("Reversal Type is
	// :"+document.getElementById('dropdown').options[index].text);

	var policyNo = {};
	policyNo["policyNo"] = $("#policyNo").val();
	// alert( "policyNo"+policyNo);
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/partnerclaim/otherpartner/getreversalreason",
		data : policyNo,
		catche : false,
		success : function(data) {

			for (var i = 0; i < data.length; i++) {
				$("#prnReversalReason").val(data[i].prnReversalReason);
				$("#mphprnReversalReason").val(data[i].mPHprnReversalReason);
				// document.getElementById("bankkey").value = data[i].bankkey;

			}
		},

		error : function(e) {
			e
		}

	});

	if ($("#reversaltype").val() == "Nominee Reversal") {
		$.confirm({
			title : 'Confirm!',
			content : 'You have selected Reversal Type : Nominee Reversal!!!',
			buttons : {
				OK : function() {
					$('#payablePartner').val('');
					return true;
				}
			}
		});
		return false;
	}

	else if ($("#reversaltype").val() == "MPH Reversal") {
		$.confirm({
			title : 'Confirm!',
			content : 'You have selected Reversal Type : MPH Reversal!!!',
			buttons : {
				OK : function() {
					$('#clientIdNominee').val('');
					$('#nomineeName').val('');
					$('#accNoNominee').val('');
					$('#nominee_PaymentMethod').val('');
					$('#prnReversalReason').val('');
					$('#payableNominee').val('');
					return true;
				}
			}
		});
		return false;
	} else if ($("#reversaltype").val() == "Nominee & MPH Reversal") {
		$
				.confirm({
					title : 'Confirm!',
					content : 'You have selected Reversal Type : Nominee & MPH Reversal!!!',
					buttons : {
						OK : function() {

							return true;
						}
					}
				});
		return false;
	}

}

function getValue() {
	if ($('#nominee_PaymentMethod').val() == "1") {

		$.confirm({
			title : 'Confirm!',
			content : 'Cheue Payment!!!',
			buttons : {
				OK : function() {

					$('#accNoNominee').val('');
					$('#iFSC').val('');
					$('#bankkey').val('');

					return true;
				}
			}
		});
		return false;

	}

	else if ($('#nominee_PaymentMethod').val() == "B") {

		$.confirm({
			title : 'Confirm!',
			content : 'You have selected the Payment Mode is B (NEFT).!!!',
			buttons : {
				OK : function() {

					return true;
				}
			}
		});
		return false;

	}

	else if ($('#nominee_PaymentMethod').val() == "5") {

		$
				.confirm({
					title : 'Confirm!',
					content : 'You have selected the Payment Mode is 5 (Direct Credit).!!!',
					buttons : {
						OK : function() {

							return true;
						}
					}
				});
		return false;

	}

}

function ifsc() {
	// var Str = document.getElementById("clientIdPartner").value;

	var ifsc = {};
	ifsc["iFSC"] = $("#iFSC").val();
	// alert("Nominee IFSC"+ifsc);
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/partnerclaim/otherpartner/getnmcode",
		data : ifsc,
		catche : false,
		success : function(data) {

			for (var i = 0; i < data.length; i++) {
				$("#bankkey").val(data[i].bankkey);
				// document.getElementById("bankkey").value = data[i].bankkey;

			}
		},

		error : function(e) {
			e
		}

	});

}
function fn1() {
	var Str = {};
	Str["ifscNominee"] = $("#ifscNominee").val();

	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/partnerclaim/otherpartner/getfetchifsc",
		data : Str,
		catche : false,
		success : function(data) {
			for (var i = 0; i < data.length; i++) {
				$("#mergeifsc").val(data[i].mergeifsc), $("#nmcode").val(
						data[i].nmcode), $("#bankname").val(data[i].bankname),
						$("#branchname").val(data[i].branchname);
			}
		},
		error : function(e) {
			e
		}
	});
}

function accidentalCheck() {

}

function getchoice() {
	// var index = document.getElementById('ClaimForm').selectedIndex;
	// alert("You have selected : "+document.getElementById('ClaimForm').value);
	// alert("Revsersal Type is
	// :"+document.getElementById('dropdown').options[index].text);

	var ClaimForm = document.getElementById("ClaimForm").value;
	var DeathCertificate = document.getElementById("DeathCertificate").value;
	var mahc = document.getElementById("MAHC").value;
	var FirPmr = document.getElementById("FirPmr").value;
	var OtherDocs = document.getElementById("OtherDocs").value;
	var BankProof = document.getElementById("BankProof").value;
	var NomineeKYC = document.getElementById("NomineeKYC").value;
	var intimationDate = document.getElementById("intimationDate").value;
	// alert("intimationDate" + intimationDate);

	// if(ClaimForm == 'Yes' || ClaimForm == 'Not Applicable' &&
	// DeathCertificate == 'Yes' || DeathCertificate == 'Not Applicable' && mahc
	// == 'Yes' || mahc == 'Not Applicable' && FirPmr == 'Yes' || FirPmr == 'Not
	// Applicable' && OtherDocs == 'Yes' || OtherDocs == 'Not Applicable' &&
	// BankProof == 'Yes' || BankProof == 'Not Applicable' && NomineeKYC ==
	// 'Yes' || NomineeKYC == 'Not Applicable')
	// if (ClaimForm == 'Yes - Discrepant' || ClaimForm == 'No' ||
	// DeathCertificate == 'Yes - Discrepant' || DeathCertificate == 'No' ||
	// mahc == 'Yes - Discrepant' || mahc == 'No' || FirPmr == 'Yes -
	// Discrepant' || FirPmr == 'No' || OtherDocs == 'Yes - Discrepant' ||
	// OtherDocs == 'No' || BankProof == 'Yes - Discrepant' || BankProof == 'No'
	// || NomineeKYC == 'Yes - Discrepant' || NomineeKYC == 'No')

	if (ClaimForm == 'Yes - Discrepant' || ClaimForm == 'No'
			|| DeathCertificate == 'Yes - Discrepant'
			|| DeathCertificate == 'No' || mahc == 'Yes - Discrepant'
			|| mahc == 'No' || FirPmr == 'Yes - Discrepant' || FirPmr == 'No'
			|| OtherDocs == 'Yes - Discrepant' || OtherDocs == 'No'
			|| BankProof == 'Yes - Discrepant' || BankProof == 'No'
			|| NomineeKYC == 'Yes - Discrepant' || NomineeKYC == 'No') {

		$('#intimatedNotified').val('NOTIFIED');
		$('#intimatedDate').val('');
		$("#stdyes").attr("checked", "checked");
		$("#standardRemark").removeAttr("readonly");
		$("#standardRemark").removeClass("readonly");
		$("#subStandardReason").removeAttr("readonly");
		$("#subStandardReason").removeClass("readonly");
		$("#standardRemark").focus();
		$("#subStandardReason").focus();

	}

	else {
		$('#intimatedNotified').val('INTIMATED');
		document.getElementById("intimatedDate").value = intimationDate;
		$("#stdno").prop("checked", true);
		$("#standardRemark").attr("readonly", "readonly");
		$("#standardRemark").addClass("readonly");
		$("#subStandardReason").attr("readonly", "readonly");
		$("#subStandardReason").addClass("readonly");
		// $("#standardRemark").attr("disabled","disabled");
		$("#standardRemark").val("select");
	}

}

// if (DeathCertificate == 'Yes'
// ) {
//
// $("#dodyes").attr("checked", "checked");
// $("#dod").removeAttr("readonly");
// $("#dod").removeClass("readonly");
//
// }
//
// else {
//
// $("#dodno").prop("checked", true);
// $("#dod").attr("readonly", "readonly");
// $("#dod").addClass("readonly");
// }

function getdisc() {

	var cdf = document.getElementById("CDF").value;
	var cas = document.getElementById("CAS").value;

	if (cdf == 'Yes - Discrepant' || cdf == 'No' || cas == 'Yes - Discrepant'
			|| cas == 'No') {

		$("#subStandardReason").removeAttr("readonly");
		$("#subStandardReason").removeClass("readonly");

		$("#subStandardReason").focus();
	}

}

function fnacc() {
	// var Str = document.getElementById("clientIdPartner").value;

	var Str = {};
	Str["vaccnumber"] = $("#vaccnumber").val();
	// alert("vaccnumber"+Str);
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/partnerclaim/otherpartner/getVccDetails",
		data : Str,
		catche : false,
		success : function(data) {

			for (var i = 0; i < data.length; i++) {
				$("#vaccnumber").val(data[i].vaccnumber)

				// alert("vaccnumber00011111"+vaccnumber);

			}
		},

		error : function(e) {
			e
		}

	});

}

function validateEmail() {

	var emailid = $("#emailid").val();
	var rege = /^([A-Za-z0-9_\-\.\*])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;

	if ($("#stdno").is(':checked')) {
		if (emailid.match(rege) || emailid == 'NA') {
			// if (rege.test(emailid.value) == false)
			// alert('valid Email Address');
			return true;
		} else {
			alert('Invalid Email Address');
			return false;
		}

	}
}

function validateMobile() {
	var mobNumber = $("#mobileno").val();

	if (mobNumber.match("0000000000") || mobNumber.match("111111111")
			|| mobNumber.match("2222222222") || mobNumber.match("3333333333")
			|| mobNumber.match("4444444444") || mobNumber.match("5555555555")
			|| mobNumber.match("6666666666") || mobNumber.match("7777777777")
			|| mobNumber.match("8888888888") || mobNumber.match("9999999999")) {
		alert('Please enter valid Mobile No.!');
		return false;

	} else {
		return true;
	}

}

function reverifyNomineeAmt() {

	var Str = {};
	Str["hiddenpolicy"] = $("#hiddenpolicy").val();
	// alert("hiddenpolicy"+Str);

	// var policyNo = {};
	// policyNo["policyNo"] = $("#policyNo").val();
	// alert( "policyNo"+policyNo);
	//	
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : "/partnerclaim/otherpartner/getreverifyamt",
		data : Str,
		catche : false,
		success : function(data) {

			// for (var i = 0; i < data.length; i++) {
			// //$("#reverifypayableNominee").val(data[i].reverifypayableNominee)

			//
			//
			// }
		},

		error : function(e) {
			e
		}

	});

}

function reverifyACNO() {
	// var Str = {};
	// Str["accNoNominee"] = $("#accNoNominee").val();
	// alert("accNoNominee"+Str);

	var policyNo = {};
	policyNo["policyNo"] = $("#policyNo").val();

	var accNoNominee = $("#accNoNominee").val();
	var ifscNominee = $("#ifscNominee").val();
	var sumassured = $("#sumAssured").val();
	var payablepartner = $("#payablePartner").val();
	var payablenominee = $("#payableNominee").val();

	$
			.ajax({
				type : "GET",
				dataType : 'json',
				url : "/partnerclaim/otherpartner/checkaccno",
				data : policyNo,
				catche : false,
				success : function(data) {

					for (var i = 0; i < data.length; i++) {
						var acno = data[i].accNoNominee;
						var ifsc = data[i].ifscNominee;
						var sum = data[i].sumAssured;
						var partneramt = data[i].payablePartner;
						var nomineeamt = data[i].payableNominee;

						if (acno != accNoNominee && acno != null
								&& $("#stdno").is(':checked')) {
							$
									.confirm({
										title : 'Confirm!',
										content : "Account no. not match Policy moved in MANAGER QUEUE",
										buttons : {
											OK : function() {
												return true;
											}
										}
									});
							return false;
						}

						else if (ifsc != ifscNominee && ifsc != null
								&& $("#stdno").is(':checked')) {
							$
									.confirm({
										title : 'Confirm!',
										content : "IFSC not match Policy moved in MANAGER QUEUE",
										buttons : {
											OK : function() {
												return true;
											}
										}
									});
							return false;
						}

						else if (sum != sumassured && sum != null
								&& $("#stdno").is(':checked')) {
							$
									.confirm({
										title : 'Confirm!',
										content : "Amount not match Policy moved in MANAGER QUEUE",
										buttons : {
											OK : function() {
												return true;
											}
										}
									});
							return false;
						}

						else if (partneramt != payablepartner
								&& partneramt != null
								&& nomineeamt != payablenominee
								&& nomineeamt != null
								&& $("#stdno").is(':checked')) {
							$
									.confirm({
										title : 'Confirm!',
										content : "Amount not match Policy moved in MANAGER QUEUE",
										buttons : {
											OK : function() {
												return true;
											}
										}
									});
							return false;
						}

					}
				},

				error : function(e) {
					e
				}

			});

}

// $('#verifiedpayablePartner').blur(function() {
// var payamount1 = $('#verifiedpayablePartner').val();
// if (payamount1 != "") {
// if (payamount1.indexOf(".") < 0) {
// //alert("hiii");
// var newamout1 = payamount1 + ".00";
// //alert("success..."+newamout);
// $('#verifiedpayablePartner').val(newamout1);
// }
// else {
// if (payamount1.length == 4) {
// var newamout1 = differ + "0";
// $('#verifiedpayablePartner').val(newamout1);
// }
// else {
// $('#verifiedpayablePartner').val(payamount1);
// }
// }
// }
// });
//

function save() {

	var status = $("#currentstatus").val();
	// alert("status" + status);
	var policyStatus = $("#policyStatus").val();
	var riskCommDate = $("#riskCommDate").val();
	var dod = $("#dod").val();
	var memberDeceasedName = $("#memberDeceasedName").val();
	var sumAssured = $("#sumAssured").val();

	var claimApplicable = $("#claimApplicable").val();
	var naturalAccidental = $("#naturalAccidental").val();
	var clientIdNominee = $("#clientIdNominee").val();

	var ldrdate = $("#ldrDate").val();
	var vaccno = $("#vaccnumber").val();
	var payablePartner = $("#payablePartner").val();
	var payabletoniminee = $("#payableNominee").val();
	var nomineename = $("#nomineeName").val();
	var accno = $("#accNoNominee").val();
	var ifsc = $("#ifscNominee").val();
	var accidentalyes = $("#accidentalyes").val();
	var accidentalno = $("#accidentalno").val();
	var ClaimForm = $("#ClaimForm").val();
	var DeathCertificate = $("#DeathCertificate").val();
	var mahc = $("#MAHC").val();
	var FirPmr = $("#FirPmr").val();
	var OtherDocs = $("#OtherDocs").val();
	var BankProof = $("#BankProof").val();
	var NomineeKYC = $("#NomineeKYC").val();
	var cdf = $("#CDF").val();
	var cas = $("#CAS").val();
	var mobileno = $("#mobileno").val();
	var emailid = $("#emailid").val();
	var rege = /^([A-Za-z0-9_\-\.\*])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;
	var startDate = new Date($('#dod').val());
	var endDate = new Date($('#riskCommDate').val());
	var reg1 = /^[A-Z]{4}0[A-Z0-9]{6}$/;

	var reverifypayableNominee = document
			.getElementById("reverifypayableNominee");

	if (status == 'DE2 POOL') {
		if ($("#stdno").is(':checked') && policyStatus != ""
				&& policyStatus != "MA" && riskCommDate != "" && dod != ""
				&& (Date.parse(startDate) > Date.parse(endDate))
				&& memberDeceasedName != "" && clientIdNominee != ""
				&& clientIdNominee.length == 8 && nomineename != ""
				&& accno != "" && ifsc != "" && ifsc.length == 11
				&& (ifsc.match(reg1) || ifsc == '00000000000')
				&& claimApplicable != 'select' && naturalAccidental != 'select'
				&& sumAssured != "" && payablePartner != ""
				&& payabletoniminee != "") {
			// alert("hiii "+ status);
			$("#savebtn").hide();
		}

	}

	// else if (status == 'DC & DE') {
	// if ($("#stdno").is(':checked') && mobileno != "" && emailid != "" &&
	// (emailid.match(rege)|| emailid =='NA') && policyStatus != "" &&
	// policyStatus != "MA" && riskCommDate != "" && dod != "" &&
	// (Date.parse(startDate) > Date.parse(endDate)) && memberDeceasedName != ""
	// && clientIdNominee != "" && clientIdNominee.length == 8 && nomineename !=
	// "" && accno != "" && ifsc != "" && ifsc.length == 11 && claimApplicable
	// != 'select' && naturalAccidental != 'select' && sumAssured != "" &&
	// payablePartner != "" && payabletoniminee != "" && accidentalyes == "Yes"
	// && ClaimForm != 'Select' && DeathCertificate != 'Select' && mahc !=
	// 'Select' && FirPmr != 'Select' && OtherDocs != 'Select' && BankProof !=
	// 'Select' && NomineeKYC != 'Select' && cdf != 'Select' && cas != 'Select')
	// {
	// // alert("hiiidcyes "+ status);
	// $("#savebtn").hide();
	// }
	//
	// else if ($("#stdno").is(':checked') && mobileno != "" && emailid != "" &&
	// (emailid.match(rege) || emailid =='NA') && policyStatus != "" &&
	// policyStatus != "MA" && riskCommDate != "" && dod != "" &&
	// (Date.parse(startDate) > Date.parse(endDate)) && memberDeceasedName != ""
	// && clientIdNominee != "" && clientIdNominee.length == 8 && nomineename !=
	// "" && accno != "" && ifsc != "" && ifsc.length == 11 && claimApplicable
	// != 'select' && naturalAccidental != 'select' && sumAssured != "" &&
	// payablePartner != "" && payabletoniminee != "" && accidentalno == "No" &&
	// ClaimForm != 'Select' && DeathCertificate != 'Select' && BankProof !=
	// 'Select' && NomineeKYC != 'Select' && cdf != 'Select' && cas != 'Select')
	// {
	// // alert("hiiidcno "+ status);
	// $("#savebtn").hide();
	// }
	//
	// }

	else if (status == 'REGISTRATION POOL') {

		// alert("reg "+ status);
		if ($("#stdno").is(':checked') && policyStatus != ""
				&& policyStatus != "MA" && riskCommDate != "" && dod != ""
				&& (Date.parse(startDate) > Date.parse(endDate))
				&& memberDeceasedName != "" && clientIdNominee != ""
				&& clientIdNominee.length == 8 && nomineename != ""
				&& accno != "" && vaccno != "" && vaccno == accno && ifsc != ""
				&& ifsc.length == 11
				&& (ifsc.match(reg1) || ifsc == '00000000000')
				&& claimApplicable != 'select' && naturalAccidental != 'select'
				&& sumAssured != "" && payablePartner != ""
				&& payabletoniminee != "" && reverifypayableNominee != ""
				&& payabletoniminee == reverifypayableNominee) {
			// alert("hiii111 "+ status);
			$("#savebtn").hide();
		}

	}

	else if (status == 'DISCREPANCY POOL') {

		// alert("Disc "+ status);
		if ($("#stdno").is(':checked') && policyStatus != ""
				&& policyStatus != "MA" && riskCommDate != "" && dod != ""
				&& (Date.parse(startDate) > Date.parse(endDate))
				&& memberDeceasedName != "" && clientIdNominee != ""
				&& clientIdNominee.length == 8 && nomineename != ""
				&& accno != "" && ifsc != "" && ifsc.length == 11
				&& (ifsc.match(reg1) || ifsc == '00000000000')
				&& claimApplicable != 'select' && naturalAccidental != 'select'
				&& sumAssured != "" && payablePartner != ""
				&& payabletoniminee != "" && ldrdate != "") {
			// alert("hii2222 "+ status);
			$("#savebtn").hide();
		}

	}

	else {

		$("#savebtn").show();

	}

}

function div_show() {
	document.getElementById('xyz').style.display = "block";
	var policynumber = $("#policyNo").val();

	$("#policyno").val(policynumber);

	var policynno = $("#policyno").val();

	if (policynno != "") {

		$.ajax({
			type : "GET",
			url : "/partnerclaim/otherpartner/clientidverifydata",
			cache : true,
			data : {
				"policynno" : policynno
			},
			success : function(data) {
				// alert(data.lanNo);
				$("#salutation").val(data.salutation);
				$("input[type='radio'][name='gender']:checked")
						.val(data.gender);

				if (data.gender = "M") {

					$("#m").attr("checked", "checked");
				} else {
					$("#f").attr("checked", "checked");

				}

				$("input[type='radio'][name='Mstatus']:checked").val(
						data.Mstatus);

				if (data.Mstatus = "M") {

					$("#married").attr("checked", "checked");
				} else {
					$("#unmarried").attr("checked", "checked");

				}

				$("#gname").val(data.gname);
				$("#sname").val(data.sname);
				$("#dob").val(data.dob);
				$("#road").val(data.road);
				$("#area").val(data.area);
				$("#Landmark").val(data.landmark);
				// alert(data.Landmark);
				$("#postcode").val(data.postcode);
				$("#city").val(data.city1);
				$("#clientid").val(data.clientid);

			}
		});
		return false;
	}
}

function div_hide() {
	document.getElementById('xyz').style.display = "none";

	// location.reload();
}

function div_show2() {

	document.getElementById('ldrdoc').style.display = "block";
	var policynumber = $("#policyNo").val();

	$("#policyno").val(policynumber);

	var policynnno = $("#policyno").val();

	if (policynnno != "") {

		$.ajax({
			type : "GET",
			url : "/partnerclaim/otherpartner/documentcheclistldrdata",
			cache : true,
			data : {
				"policynnno" : policynnno
			},
			success : function(data) {
				// alert(data.lanNo);
				data.accidental == "Yes" ? $("#accidentalyes").prop("checked",
						true) : $("#accidentalno").prop("checked", true)
				$("#ClaimForm").val(data.claimForm);
				$("#DeathCertificate").val(data.deathCertificate);
				$("#MAHC").val(data.mahc);
				$("#FirPmr").val(data.firPmr);
				$("#OtherDocs").val(data.otherDocs);
				$("#BankProof").val(data.bankProof);
				// alert(data.Landmark);
				$("#NomineeKYC").val(data.nomineeKYC);
				$("#CDF").val(data.cdf);
				$("#CAS").val(data.cas);
				$("#intimatedNotified").val(data.intimatedNotified);

			}
		});
		return false;
	}
}

function div_hide2() {
	document.getElementById('ldrdoc').style.display = "none";

}
