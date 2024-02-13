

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


function checkROAmount() {
	if ($("#nROAmount").val() === '') {
		$("#splitPyament").hide();
	} else {
		$("#splitPyament").show();
	}
}


function getmaccountnopass(x) {
	x.type = "password";
}

function getmaccountnotest(x) {
	x.type = "text";
}

$(document).ready(function() {
	
	   $("#cheqdisbtn").hide();
	   $("#dropdownfiles").change(function() {

		var selectedValue = $("#dropdownfiles").val();
		if(selectedValue=='Cheque Disbursal Spool'){
			$("#choose, #upload").hide();
			 $("#cheqdisbtn").show();
			}
			else{
				$("#choose, #upload").show();
				$("#cheqdisbtn").hide();
			}

	});
	
	
//	$("#saveSearch").hide();
//	$("#savebtnSearch").click(function(){
//		$("#saveSearch").show();
//		
//	});

	$('#mAccountNumber').change('click', function() {
		$(this).attr('type', 'password');
	});

	$("#mifscCode").attr('maxlength', '11');
	$("#iFSC").attr('maxlength', '11');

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
							title: 'Error!',
							content: 'Please Enter clientType!!!',
							buttons: {
								OK: function() {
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
							title: 'Error!',
							content: 'Please Enter vPolicyNo!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});
					return false;
				}

				else if ($("#nrenroind").val() == ""
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter nrenroind!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				} else if ($("#directcredit").val() == "select"
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter directcredit!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				} 
				else if ($("#paymentMode").val() == "select"
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter Payment mode!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				}
				else if ($("#nMCode").val() === ""
					&& $("#selectchoice").val() === "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter NM Code mode!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				}else if ($("#vAccountNumber").val() == ""
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter vAccountNumber!!!',
							buttons: {
								OK: function() {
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
							title: 'Error!',
							content: 'Please Enter mifscCode!!!',
							buttons: {
								OK: function() {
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


	$("#splitPyament").hide();
	//$("#nROAmount").blur(function() {
	//    if ($("#nROAmount").val() === '') {
	//        $("#splitPyament").hide();
	//    } else {
	//        $("#splitPyament").show();
	//    }
	//});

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



	$('#selectdiscrpancy').change(function() {
		if ($(this).val() == "yes") {
			$('#reasonsdisRepat').fadeIn('slow');
		} else if ($(this).val() == "no") {
			$('#reasonsdisRepat').fadeOut('slow');
		}
	});

	$('#selectdiscrpancy').change(function() {
		if ($(this).val() == "yes") {
			$('#remarksRepat').val('Discrepancy');
		} else if ($(this).val() == "no") {
			$('#remarksRepat').val('Process');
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
		$("#mifscCode").val("ICIC0000001");
		$("#bankName").val("ICICI Bank");
		$("#mnmCode").val("000229000");
		$("#paymentMode").val("Direct Credit");
		$("#nrenroind").val("NRO");
		$("#branchname").val("ICICI main");
		$("#mifscCode").prop("readonly", true);  //loan


	});


	$("#ICICIBankRepat").click(function() {
		$("#mRepatAccountNumber").attr("maxlength", 12);
		$("#vRepatAccountNumber").attr("maxlength", 12);
		$("#mRepatifscCode").val("ICIC0000001");
		$("#RepatbankName").val("ICICI Bank");
		$("#mRepatnmCode").val("000229000");
		$("#RepatpaymentMode").val("Direct Credit");
		$("#Repatnrenroind").val("NRO");
		$("#Repatbranchname").val("ICICI main");



	});



	// var $input1 = $("#susAmount");
	//  var $input2 = $("#nREAmount");
	//  var $resultField = $("#nROAmount");
	//
	//  // Attach an event handler to the input fields
	//  $input1.on("input", calculateResult);
	//  $input2.on("input", calculateResult);
	//
	//  // Function to calculate and update the result
	//  function calculateResult() {
	//    var value1 = parseFloat($input1.val()); // Parse the value of id1
	//    var value2 = parseFloat($input2.val()); // Parse the value of id2
	//    var result = value1 - value2; // Calculate the result
	//    
	//    
	//
	//    $resultField.val(result);
	//    
	//  }

	var $input1 = $("#susAmount");
	var $input2 = $("#nREAmount");
	var $resultField = $("#nROAmount");

	// Attach an event handler to the input fields
	$input1.on("input", calculateResult);
	$input2.on("input", calculateResult);

	// Function to calculate and update the result
	function calculateResult() {
		var value1 = parseFloat($input1.val());
		var value2 = parseFloat($input2.val());

		if (isNaN(value1) && isNaN(value2)) {
			$resultField.val(""); // Both input fields are empty, set the result field to an empty string
		} else {
			var result = (isNaN(value1) ? 0 : value1) - (isNaN(value2) ? 0 : value2);
			$resultField.val(result);
		}

		if (value1 - value2 === 0) {
			$resultField.val(""); // Both input fields are empty, set the result field to an empty string
		}
	}







	$("#xyz").hide();

	$("#splitPyament").click(function() {
		$("#xyz").show();
	});
	$("#close1").click(function() {
		$("#xyz").hide();
	});





	$("#vAccountNumber").on('input', function() {

		if ($("#vAccountNumber").val() == $("#mAccountNumber").val()) {

			passwordMsg.innerText = "Account number is match";

		}
		else {

			passwordMsg.innerText = "Account number is different";

		}

	});




	$("#mifscCode").attr("maxlength", 11); //loan

	$("#vPolicyNo").on('input', function() {

		if ($("#vPolicyNo").val() == $("#rpolicyno").val()) {

			policyMsg.innerText = "Policy number is match";

		} else {

			policyMsg.innerText = "Policy number is different";

		}

	});

});



$(document).ready(function() {

	$("#mifscCode").blur(
		function() {
			var ifccode = $("#mifscCode").val();
			var Str = { "ifscCode": ifccode };   //name madhli value 
			$.ajax({
				type: "GET",
				dataType: 'json',
				url: "/Payoutprocess/Cheque/getIfscDetails",
				data: Str,
				cache: false,
				success: function(data) {
					$("#mergeifsc").val(data.mergeIfsc),
						$("#mnmCode").val(data.newNM),
						$("#bankName").val(data.bankName)


				},
				error: function(e) {
					$("#mergeifsc").val(''),
						$("#mnmCode").val(''),
						$("#bankName").val('')

					e
				}

			});
		});



	$("#savenext")
		.click(
			function() {




if ($("#clientType").val() == ""
					&& $("#selectchoice").val() == "no") {
					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter clientType!!!',
							buttons: {
								OK: function() {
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
							title: 'Error!',
							content: 'Please Enter vPolicyNo!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});
					return false;
				}

				else if ($("#nrenroind").val() == ""
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter nrenroind!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				} else if ($("#directcredit").val() == "select"
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter directcredit!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				} 
				else if ($("#paymentMode").val() == "select"
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter Payment mode!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});

					return false;
				}else if ($("#vAccountNumber").val() == ""
					&& $("#selectchoice").val() == "no") {

					$
						.confirm({
							title: 'Error!',
							content: 'Please Enter vAccountNumber!!!',
							buttons: {
								OK: function() {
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
							title: 'Error!',
							content: 'Please Enter mifscCode!!!',
							buttons: {
								OK: function() {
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



				if ($("#selectchoice").val() == 'yes') {
					//											$("#mAccountNumber").val("");
					//											$("#vAccountNumber").val("");
					//											$("#mifscCode").val("");
					$("#mmicrCode").val("");
					//											$("#bankName").val("");
					// $("#paymentMode").val("");
					//											$("#nrenroind").val("");
					//											$("#mnmCode").val("");
					//											$("#assigneeId").val("");
				}
				/*---------------------------- if v policy no field empty then show error  ----------------------------------*/
				var policyempty = $("#vPolicyNo").val();
				// alert("policyempty = "+policyempty);
				if (policyempty == "") {
					// alert("policy number should not
					// be empty");
					$
						.confirm({
							title: 'Error!',
							content: 'Policy Number Should Not Be Empty!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});
					return false;
				}


                                var branch = $("#branchname").val();

										if (branch != 'ICICI main' && $("#selectchoice".val() == "no")) {

											var mifscco = $("#mifscCode")
													.val().length !== 11;
											if (mifscco) {
												alert("IFSC should be 11 digits");
												return false;
											}
										}
				/*---------------------------- //if v policy no field empty then show error  -----------------------------------*/
//				var mifscco = $("#mifscCode").val().length !== 11;   //loan
//				if (mifscco) {
//					alert("IFSC should be 11 digits");
//					return false;
//				}
				var discrepancyremark = $(
					"#selectchoice").val();   //loan
				if (discrepancyremark == "no") {

					var ifscempt = $("#mifscCode")
						.val(); // Fetch the value
					// of the input
					// field


					if (ifscempt === "") {

						$
							.confirm({
								title: 'Error!',
								content: 'IFSC Number Should Not Be Empty!!!',
								buttons: {
									OK: function() {

									}
								}
							});
						return false; // Prevent
						// further
						// execution if
						// the field is
						// empty
					}


					var chequeSelected = $("input[name='chequeCopy']:checked").length > 0;
					var passbookSelected = $("input[name='passbook']:checked").length > 0;
					var bankSelected = $("input[name='bankStatement']:checked").length > 0;

					if (!chequeSelected
						&& !passbookSelected
						&& !bankSelected) {
						$
							.confirm({
								title: 'Error!',
								content: 'Please select an option for Cheque Copy, Passbook, or Bank Statement!!!',
								buttons: {
									OK: function() {
										return true;
									}
								}
							});
						return false;
					}
				}


				/*-------------------------- if v policy no not match with policy no then show error  -------------------------*/
				var rpolicy = $("#rpolicyno").val();
				// alert("rpolicy = "+rpolicy);
				if (policyempty.length != 8) {
					$
						.confirm({
							title: 'Error!',
							content: 'Policy Number should be 8 Digit!!!',
							buttons: {
								OK: function() {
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
							title: 'Error!',
							content: 'Policy Number is Wrong!!!',
							buttons: {
								OK: function() {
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
							"prnNo": prn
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
							"input[name='DiscrepancyTag']")
							.is(":checked")) {
						// return true;
					} else {
						// alert("error");
						alert("Please select Discrepancy");
						return false;
					}

				}

				/*	if ($("#remarks").val() == 'Process') {
						if ($("input[id='Namechecked']")
								.is(":checked")) {
							if ($("#Reason").val() == "") {
								alert("Reason cant be empty");
								return false;
							}

						}
					}

					if ($("#remarks").val() == 'Process') {
						if ($("input[id='reverse']").is(
								":checked")) {
							if ($("#newadddiscr").val() == "") {
								alert("Reason cant be empty");
								return false;
							}

						}
					}*/

				/*if ($("#remarks").val() == 'Process') {
					if ($("input[name='checkName']")
							.is(":checked")) {

					} else {
						// alert("error");
						alert("Please select  checkbox");
						return false;
					}
				}*/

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
								title: 'Error!',
								content: 'Account Number is not matched!!!',
								buttons: {
									OK: function() {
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

				if ($("#mAccountNumber").val() == '') {   //loan
					alert("m account number/v account number should not be empty");
					return false;
				}
				if ($("#vAccountNumber").val() == '') {  //loan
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

					
					return true;
				}

				return true;


			});



	$(".save")
		.click(
			function() {




				if ($("#selectchoice").val() == 'yes') {
					//											$("#mAccountNumber").val("");
					//											$("#vAccountNumber").val("");
					//											$("#mifscCode").val("");
					$("#mmicrCode").val("");
					//											$("#bankName").val("");
					// $("#paymentMode").val("");
					//											$("#nrenroind").val("");
					//											$("#mnmCode").val("");
					//											$("#assigneeId").val("");
				}
				/*---------------------------- if v policy no field empty then show error  ----------------------------------*/
				var policyempty = $("#vPolicyNo").val();
				// alert("policyempty = "+policyempty);
				if (policyempty == "") {
					// alert("policy number should not
					// be empty");
					$
						.confirm({
							title: 'Error!',
							content: 'Policy Number Should Not Be Empty!!!',
							buttons: {
								OK: function() {
									return true;
								}
							}
						});
					return false;
				}
				
								var branch = $("#branchname").val();

										if (branch != 'ICICI main' && $("#selectchoice").val() == "no") {

											var mifscco = $("#mifscCode")
													.val().length !== 11;
											if (mifscco) {
												alert("IFSC should be 11 digits");
												return false;
											}
										}


				/*---------------------------- //if v policy no field empty then show error  -----------------------------------*/



			

				var discrepancyremark = $(
					"#selectchoice").val();   //loan
				if (discrepancyremark == "no") {

					var ifscempt = $("#mifscCode")
						.val(); // Fetch the value
					// of the input
					// field


					if (ifscempt === "") {

						$
							.confirm({
								title: 'Error!',
								content: 'IFSC Number Should Not Be Empty!!!',
								buttons: {
									OK: function() {

									}
								}
							});
						return false; // Prevent
						// further
						// execution if
						// the field is
						// empty
					}


					var chequeSelected = $("input[name='chequeCopy']:checked").length > 0;
					var passbookSelected = $("input[name='passbook']:checked").length > 0;
					var bankSelected = $("input[name='bankStatement']:checked").length > 0;

					if (!chequeSelected
						&& !passbookSelected
						&& !bankSelected) {
						$
							.confirm({
								title: 'Error!',
								content: 'Please select an option for Cheque Copy, Passbook, or Bank Statement!!!',
								buttons: {
									OK: function() {
										return true;
									}
								}
							});
						return false;
					}
				}


				/*-------------------------- if v policy no not match with policy no then show error  -------------------------*/
				var rpolicy = $("#rpolicyno").val();
				// alert("rpolicy = "+rpolicy);
				if (policyempty.length != 8) {
					$
						.confirm({
							title: 'Error!',
							content: 'Policy Number should be 8 Digit!!!',
							buttons: {
								OK: function() {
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
							title: 'Error!',
							content: 'Policy Number is Wrong!!!',
							buttons: {
								OK: function() {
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
							"prnNo": prn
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
							"input[name='DiscrepancyTag']")
							.is(":checked")) {
						// return true;
					} else {
						// alert("error");
						alert("Please select Discrepancy");
						return false;
					}

				}

				/*	if ($("#remarks").val() == 'Process') {
						if ($("input[id='Namechecked']")
								.is(":checked")) {
							if ($("#Reason").val() == "") {
								alert("Reason cant be empty");
								return false;
							}

						}
					}

					if ($("#remarks").val() == 'Process') {
						if ($("input[id='reverse']").is(
								":checked")) {
							if ($("#newadddiscr").val() == "") {
								alert("Reason cant be empty");
								return false;
							}

						}
					}*/

				/*if ($("#remarks").val() == 'Process') {
					if ($("input[name='checkName']")
							.is(":checked")) {

					} else {
						// alert("error");
						alert("Please select  checkbox");
						return false;
					}
				}*/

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
								title: 'Error!',
								content: 'Account Number is not matched!!!',
								buttons: {
									OK: function() {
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

				if ($("#mAccountNumber").val() == '') {   //loan
					alert("m account number/v account number should not be empty");
					return false;
				}
				if ($("#vAccountNumber").val() == '') {  //loan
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

					//											if ($("#mifscCode").val().length != 11
					//													&& $("#remarks").val() == 'Process'
					//													&& !$("input[id='reverse']")
					//															.is(":checked")) {
					//												alert("IFSC Code Should be 11 digit!!!");
					//												document
					//														.getElementById("mifscCode").value = "";
					//												document
					//														.getElementById("mmicrCode").value = "";
					//												document
					//														.getElementById("bankName").value = "";
					//												document
					//														.getElementById("mnmCode").value = "";
					//												return false;
					//											}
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
		$("#branchname").val('');
		//        $("#assigneeId").val('');
		//        $("assigneeName").val('');
		//        $("clientId").val('');
		$("#mergeifsc").val('');
		$("#mnmCode").val('');







		$("#Repatrefresh").click(function() {
			$("#mRepatAccountNumber").val('');
			$("#vRepatAccountNumber").val('');
			$("#mRepatifscCode").val('');
			$("#RepatbankName").val('');
			$("#mRepatnmCode").val('');
			$("#RepatpaymentMode").val('');
			$("#Repatnrenroind").val('');
			//        $("#branchname").val('');
			//        $("#assigneeId").val('');
			//        $("assigneeName").val('');
			//        $("clientId").val('');
			//		$("#mergeifsc").val('');
			//		        $("bankName").val('');
			//		$("#mnmCode").val('');
			//		//        $("branchname").val('');





		});
	});








	$(document).ready(function() {
		$("#ICICIBankNRE").click(function() {
			$("#mAccountNumber").attr("maxlength", 12);
			$("#vAccountNumber").attr("maxlength", 12);
			$("#mifscCode").val("ICIC0000001");
			$("#bankName").val("ICICI Bank");
			$("#mnmCode").val("000229000");
			$("#paymentMode").val("Direct Credit-NRE");
			$("#nrenroind").val("NRE");



		});
	});


	$(document).ready(function() {
		$("#ICICIBankNRERepat").click(function() {
			$("#mRepatAccountNumber").attr("maxlength", 12);
			$("#vRepatAccountNumber").attr("maxlength", 12);
			$("#mRepatifscCode").val("ICIC0000001");
			$("#RepatbankName").val("ICICI Bank");
			$("#mRepatnmCode").val("000229000");
			$("#RepatpaymentMode").val("Direct Credit-NRE");
			$("#Repatnrenroind").val("NRE");



		});
	});


	$(document).ready(function() {
		$("#OtherBankRepat").click(function() {
			$("#Repatnrenroind").val("NRO");
			$("#RepatpaymentMode").val("NEFT");


		});
	});

	$(document).ready(function() {
		$("#OtherBank").click(function() {
			$("#nrenroind").val("NRO");
			$("#paymentMode").val("NEFT");
			$("#branchname").val('');
			$("#mifscCode").prop("readonly", false);


		});
	});


	$(document).ready(function() {
		$("#OtherBankNRERepat").click(function() {
			$("#Repatnrenroind").val("NRE");
			$("#RepatpaymentMode").val("NEFT-NRE");

		});
	});



	$(document).ready(function() {
		$("#OtherBankNRE").click(function() {
			$("#nrenroind").val("NRE");
			$("#paymentMode").val("NEFT-NRE");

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
	});

	/*
	$(document).ready(function(){
	   $('#checkboxnocno').change(function(){
		   if (this.checked) {
				   $("select").val("NRO");
				   $("#mAccountNumber").val().show();
	 }
	 if (!this.checked) {
				   $("select").val("");
				   $("#mAccountNumber").val("");
	 }
	  });
	 
	});*/


	$(document).ready(function() {
		$('#checkboxnoc').change(function() {
			if (!this.checked)
				$('#showtablenoc').fadeOut('slow');
			else
				$('#showtablenoc').fadeIn('slow');
		});
	});


	$(document).ready(function() {
		$('#checkboxnocRepat').change(function() {
			if (!this.checked)
				$('#showtablenocRepat').fadeOut('slow');
			else
				$('#showtablenocRepat').fadeIn('slow');
		});
	});


	$(document)        //loan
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



});