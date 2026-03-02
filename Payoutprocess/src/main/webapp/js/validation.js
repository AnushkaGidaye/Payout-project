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
						$("#mnmCode").val(data.newNM)

				},
				error: function(e) {
					$("#mergeifsc").val(''),
						$("#mnmCode").val('')

					e
				}

			});
		});

	//$("#mifscCode1").blur(
	//		function() {
	//			var ifccode = $("#mifscCode1").val();
	//			var Str = { "ifscCode": ifccode };   //name madhli value 
	//			$.ajax({
	//				type: "GET",
	//				dataType: 'json',
	//				url: "/Payoutprocess/LoanDE/getIfscDetails",
	//			F	data: Str,
	//				cache: false,
	//				success: function(data) {
	//					$("#mergeifsc").val(data.mergeIfsc),
	//						$("#mnmCode").val(data.newNM),	
	//						$("#bankName").val(data.bankName)
	//
	//						
	//
	//
	//				},
	//				error: function(e) {
	//					$("#mergeifsc").val(''),
	//						$("#mnmCode").val(''),
	//						$("#bankName").val('')
	//
	//
	//					e
	//				}
	//
	//			});
	//		});





	
	$("#cncbtn").hide();
	$("#cncspcbtn").hide();
	$("#IBankcncbtn").hide();
	$("#basebtn").hide();
	


	$("#centralChoice").change(function() {

		var selectedValue = $("#centralChoice").val();

		if (selectedValue == 'CNC') {
			$("#choose, #upload").hide();
			$("#cncbtn").show();
			$("#holdbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();


		}

		else if (selectedValue == 'CNC I Bank') {
			$("#choose, #upload").hide();
			$("#IBankcncbtn").show();
			$("#holdbtn").hide();
			$("#totelcbtn").hide();
			$("#cncbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();
		}

//		else if (selectedValue == 'Hold File') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").show();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#disbtn").hide();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis4btn").hide();
//			$("#dis6btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").hide();
//			$("#disbursalTime").hide();
//
//		}
//		else if (selectedValue == 'TOT Electronic') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").show();
//			$("#IBankcncbtn").hide();
//			$("#disbtn").hide();
//			$("#totcheqbtn").hide();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis4btn").hide();
//			$("#dis6btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").hide();
//			$("#disbursalTime").hide();
//
//		}
//		else if (selectedValue == 'TOT Cheque') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#totcheqbtn").show();
//			$("#disbtn").hide();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis4btn").hide();
//			$("#dis6btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").hide();
//			$("#disbursalTime").hide();
//
//		} else if (selectedValue == 'DisbursalSpoolFile9AM') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#totcheqbtn").hide();
//			$("#disbtn").show();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis4btn").hide();
//			$("#dis6btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").show();
//			$("#disbursalTime").show();
//
//
//
//		} else if (selectedValue == 'DisbursalSpoolFile4PM') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#totcheqbtn").hide();
//			$("#disbtn").hide();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis4btn").show();
//			$("#dis6btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").show();
//			$("#disbursalTime").show();
//
//
//		} else if (selectedValue == 'DisbursalSpoolFile6PM') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#totcheqbtn").hide();
//			$("#disbtn").hide();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis6btn").show();
//			$("#dis4btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").show();
//			$("#disbursalTime").show();
//
//
//		} else if (selectedValue == 'DisbursalSpoolFile8PM') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#totcheqbtn").hide();
//			$("#disbtn").hide();
//			$("#distotbtn").hide();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis8btn").show();
//			$("#dis4btn").hide();
//			$("#dis6btn").hide();
//			$("#disbursalDate").show();
//			$("#disbursalTime").show();
//
//
//		}
//		else if (selectedValue == 'DisbursalTotFile') {
//			$("#choose, #upload").hide();
//			$("#holdbtn").hide();
//			$("#cncbtn").hide();
//			$("#totelcbtn").hide();
//			$("#IBankcncbtn").hide();
//			$("#totcheqbtn").hide();
//			$("#disbtn").hide();
//			$("#distotbtn").show();
//			$("#cncspcbtn").hide();
//			$("#basebtn").hide();
//			$("#dis4btn").hide();
//			$("#dis6btn").hide();
//			$("#dis8btn").hide();
//			$("#disbursalDate").hide();
//			$("#disbursalTime").hide();
//		}
		else if (selectedValue == 'CNCSPC') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#basebtn").hide();
			$("#cncspcbtn").show();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();

			$("#disbursalDate").hide();
			$("#disbursalTime").hide();
		}
		else if (selectedValue == 'Base file') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").show();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();
		}
		else {
			$("#choose, #upload").show();
			$("#cncbtn, #holdbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#disbtn").hide();
			$("#totcheqbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();

		}
	});


$("#holdbtn").hide();
$("#totelcbtn").hide();
$("#totcheqbtn").hide();
$("#disbtn").hide();
$("#distotbtn").hide();
$("#dis4btn").hide();
$("#dis6btn").hide();
$("#dis8btn").hide();
$("#disbursalDate").hide();
$("#disbursalTime").hide();
	
$("#disChoice").change(function() {
	
	var selectedValue = $("#disChoice").val();

	 if (selectedValue == 'Hold File') {
			$("#choose, #upload").hide();
			$("#holdbtn").show();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();

		}
		else if (selectedValue == 'TOT Electronic') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").show();
			$("#IBankcncbtn").hide();
			$("#disbtn").hide();
			$("#totcheqbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();

		}
		else if (selectedValue == 'TOT Cheque') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").show();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();

		} else if (selectedValue == 'DisbursalSpoolFile9AM') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").show();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").show();
			$("#disbursalTime").show();



		} else if (selectedValue == 'DisbursalSpoolFile4PM') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").show();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").show();
			$("#disbursalTime").show();


		} else if (selectedValue == 'DisbursalSpoolFile6PM') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis6btn").show();
			$("#dis4btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").show();
			$("#disbursalTime").show();


		} else if (selectedValue == 'DisbursalSpoolFile8PM') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis8btn").show();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#disbursalDate").show();
			$("#disbursalTime").show();


		}
		else if (selectedValue == 'DisbursalTotFile') {
			$("#choose, #upload").hide();
			$("#holdbtn").hide();
			$("#cncbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#totcheqbtn").hide();
			$("#disbtn").hide();
			$("#distotbtn").show();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();
		}

	
	
	else {
			$("#choose, #upload").show();
			$("#cncbtn, #holdbtn").hide();
			$("#totelcbtn").hide();
			$("#IBankcncbtn").hide();
			$("#disbtn").hide();
			$("#totcheqbtn").hide();
			$("#distotbtn").hide();
			$("#cncspcbtn").hide();
			$("#basebtn").hide();
			$("#dis4btn").hide();
			$("#dis6btn").hide();
			$("#dis8btn").hide();
			$("#disbursalDate").hide();
			$("#disbursalTime").hide();

		}
	
	
	});
	//----------------------------------------------------------- Payment Validation --------------------------------------------------------------


	$("#Vpolicyno").attr('maxlength', '8');
	$('#ifscCode').prop('readonly', true);
	$('#paymentmode').change(
		function() {
			if ($('#paymentmode').val() == '5') {
				var dc = $('#paymentmode').val();
				$.get("/Payoutprocess/validation/getpaymentmode",
					{
						"dc": dc
					},
					function(data) {
						if (!data) {
							$.confirm({
								title: 'Error !',
								content: 'Invalid Dc Mode',
								buttons: {
									OK: function() {
										$("#bankname").val('');
										$("#branchname").val('');
										$("#nmcode").val('');
										$("#ifscCode").val('');
										$("#mmicrCode").val('');
									}
								}
							});
							return false;
						} else {

							$("#bankname").val(data.bankname);
							$("#branchname").val(data.branchname);
							$("#nmcode").val(data.nmcode);
							$("#ifscCode").val(data.ifsccode);
							$("#mmicrCode").val(data.micrcode);
							$('#ifscCode').prop('readonly', true);
							$('#ifscCode').css('background', "#d9f6f6");
						}
					});
			} else {
				$("#accountnumber").attr('maxlength', '50');
				$("#Vaccountnumber").attr('maxlength', '50');
				$("#accountnumber").val('');
				$("#Vaccountnumber").val('');
				$("#bankname").val('');
				$("#nmcode").val('');
				$("#mmicrCode").val('');
				$("#ifscCode").val('');
			}

			//------------------------------------------------------------------------------------------------------------------------------------------------------

			if ($('#paymentmode').val() == 'F') {
				var dc = $('#paymentmode').val();
				$.get("/Payoutprocess/validation/getpaymentmode",
					{
						"dc": dc
					},
					function(data) {
						if (!data) {
							$.confirm({
								title: 'Error !',
								content: 'Invalid Dc Mode',
								buttons: {
									OK: function() {
										$("#bankname").val('');
										$("#nmcode").val('');
										$("#branchname").val('');
									}
								}
							});
							return false;
						} else {
							document.getElementById("bankname").value = data.bankName;
							document.getElementById("nmcode").value = data.mnmCode;
							document.getElementById("branchname").value = data.branchname;
						}
					});
			} else {
				$("#accountnumber").attr('maxlength', '50');
				$("#Vaccountnumber").attr('maxlength', '50');
				document.getElementById("accountnumber").value = "";
				document.getElementById("Vaccountnumber").value = "";
				document.getElementById("bankname").value = "";
				document.getElementById("nmcode").value = "";
				document.getElementById("mmicrCode").value = "";
				document.getElementById("ifscCode").value = "";
			}

			//------------------------------------------------------------------------------------------------------------------------------------------------------

			if ($('#paymentmode').val() == 'B' || $('#paymentmode').val() == 'G' || $('#paymentmode').val() == 'A') {
				$("#ifscCode").attr('maxlength', '11');
				$('#ifscCode').prop('readonly', false);
			} else {
				$("#ifscCode").attr('maxlength', '50');
				$('#ifscCode').prop('readonly', true);
			}

			if ($('#paymentmode').val() == '9') {
				$('#mmicrCode').prop('readonly', false);
				$("#mmicrCode").attr('maxlength', '9');
			} else {
				$('#mmicrCode').prop('readonly', true);
				document.getElementById("accountnumber").value = "";
				document.getElementById("Vaccountnumber").value = "";
				document.getElementById("bankname").value = "";
				document.getElementById("nmcode").value = "";
				document.getElementById("mmicrCode").value = "";
				document.getElementById("ifscCode").value = "";
			}

			if ($('#paymentmode').val() == '1') {
				$('#accountnumber').prop('readonly', true);
				$('#Vaccountnumber').prop('readonly', true);
			} else {
				$('#accountnumber').prop('readonly', false);
				$('#Vaccountnumber').prop('readonly', false);
			}
		});
});
//-------------------------------------------------------------- Fetch Ifsc Data -------------------------------------------------------------

function getIfscDetails(x) {
	var ifsc = x.value;
	if (ifsc.length == 11) {
		if ($('#paymentmode').val() == 'B' || $('#paymentmode').val() == 'G') {
			$.get("/Payoutprocess/validation/getIfscDetails",
				{
					"ifsc": ifsc
				},
				function(data) {
					if (!data) {
						$.confirm({
							title: 'Error !',
							content: 'Invalid Dc Mode',
							buttons: {
								OK: function() {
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
//------------------------------------------GetIFSC For Loan-----------------------------


//-------------------------------------------------------------- Fetch Micr Data -------------------------------------------------------------

function getMicrDetails(x) {
	var micr = x.value;

	if (micr.length == 9) {
		if ($('#paymentmode').val() == '9') {
			$.get("/Payoutprocess/validation/getIfscDetails", {
				"micr": micr
			}, function(data) {
				if (!data) {
					$.confirm({
						title: 'Error !',
						content: 'invalid MICR code',
						buttons: {
							OK: function() {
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



//-------------------------------------------------------------- Account Number Validation -------------------------------------------------------------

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
			title: 'Error !',
			content: 'Special Characters Not Allowed',
			buttons: {
				OK: function() {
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





