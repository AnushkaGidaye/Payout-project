/**
 * 
 */

 /*$(document).ready(function() {
    $("#checkboxnocno").on("click", function() {
        if ($(this).is(":checked")) {
            $("#mAccountNumber").val().show();
            $("#vAccountNumber").val().show();
            $("#mifscCode").val().show();
        } 
         if ($(!this).is(":checked")) {
  			 $("#mAccountNumber").val('');
  			 $("#vAccountNumber").val('')
  			  $("#mifscCode").val('');
  } 
    });
});*/

 
    	 

$(document).ready(function () {
	
	 
	 $('#mAccount').change('click', function () {
   $(this).attr('type', 'password'); 
});


	 $("#showcnc").hide();
	 $("#showshowmedical").hide();
	 $("#showOneRupee").hide();
	 $("#showdis").hide();
	 $("#newadddiscr").hide();

					$("#reverse").click(function() {
						// $("#othercheckbox").show();
						if ($("input[name='checkName']").is(":checked")) {
							$("#newadddiscr").show();
							$("#adddiscr").hide();
							$("#Reason").hide();
						} else {
							$("#newadddiscr").hide();
						}

					});
	 
	 
	 
	 $("#Reason").hide();
	   $("#Namechecked").click(function() {
 						if ($("input[name='checkName']").is(":checked")) {
							$("#Reason").show();
							$("#newadddiscr").hide();
						} else {
							$("#Reason").hide();
						}

    });
    
    $('#selectchoice').change(function () {
        if ($(this).val() == "yes") {
            $('#reasonsdis').fadeIn('slow');
        } else if ($(this).val() == "no") {
            $('#reasonsdis').fadeOut('slow');
        }
    });
     $('#selectchoice').change(function () {
        if ($(this).val() == "yes") {
            $('#remarks').val('Discrepancy');
        } else if ($(this).val() == "no") {
            $('#remarks').val('Process');
        }
    });
    
     $('#paymentMode').change(function () {
         if ($(this).val() == "Cheque") {
			  $("#mAccountNumber").attr("readonly", true).val("");
			  $("#vPolicyNo").attr("readonly", true).val("");
			  $("#clientType").attr("readonly", true).val("");
			  $("#vAccountNumber").attr("readonly", true).val("");
			  $("#mifscCode").attr("readonly", true).val("");
			  $("#instructions").attr("readonly", true).val("");

         } else if ($(this).val() != "Cheque") {
             $("#mAccountNumber").attr("readonly", false);
             $("#vPolicyNo").attr("readonly", false);
             $("#clientType").attr("readonly", false);
             $("#vAccountNumber").attr("readonly", false);
             $("#mifscCode").attr("readonly", false);
             $("#instructions").attr("readonly", false);
             
        }
    });
    
});



$(document).ready(function() {
    $("#ICICIBank").click(function() {
        $("#mAccountNumber").attr("maxlength", 12);
        $("#vAccountNumber").attr("maxlength", 12);
        $("#mifscCode").val("ICIC0000001");
        $("#bankName").val("ICICI Bank");
        $("#mnmCode").val("000229000");
        $("#paymentMode").val("Direct Credit");
        $("#nrenroind").val("NRO");
         $("#branchname").val("ICICI main");
        
        

    });
    
    $("#vAccountNumber").on('input', function() {
    
    if( $("#vAccountNumber").val()== $("#mAccountNumber").val()){
		
		passwordMsg.innerText = "Account number is match";
		
	}
	else{
		
		passwordMsg.innerText = "Account number is different";
		
	}
    
    });
    
});

/* $(document).ready(function() {
    $("#vAccountNumber, #mAccount").on('input', function() {
        let acc = $("#vAccountNumber").val();
        let vacc = $("#mAccount").val();
        
        if (acc !== vacc) {
            $('#acmismatch').css('display', 'block');
        } else if(acc !== vacc) {
            $('#acmismatch').css('display', 'none');
        }
    });
});*/
 
 
 

/*function validatePassword() {
	
    var mAccount = document.getElementById("mAccount").value;
    var vAccountNumber = document.getElementById("vAccountNumber").value;
     var passwordMsg = document.getElementById("passwordMsg");
      var success = document.getElementById("success");

    if (mAccount != vAccountNumber) {
        passwordMsg.innerText = "Account number is different";
        return false;
    }  else if (mAccount == vAccountNumber){
        success.innerText = "Account Number Matched";
        return true;
    }
    
}*/





$(document).ready(function() {
    $("#refresh").click(function() {
        $("#mAccountNumber").val('');
        $("#vAccountNumber").val('');
        $("#mifscCode").val('');
        $("#bankName").val('');
        $("#mnmCode").val('');
        $("#paymentMode").val('');
        $("#nrenroind").val('');
//        $("#branchname").val('');
//        $("#assigneeId").val('');
//        $("assigneeName").val('');
//        $("clientId").val('');
        $("#mergeifsc").val('');
//        $("bankName").val('');
        $("#mnmCode").val('');
//        $("branchname").val('');
        
        
      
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
    $("#OtherBank").click(function() {
		$("#nrenroind").val("NRO");
        $("#paymentMode").val("NEFT");
        
         
    });
});


$(document).ready(function() {
    $("#OtherBankNRE").click(function() {
		$("#nrenroind").val("NRE");
        $("#paymentMode").val("NEFT-NRE");
         
    });
});




$(document).ready(function () {
    $('#checkbox').change(function () {
        if (!this.checked) 
            $('#showtablehold').fadeOut('slow');
        else 
            $('#showtablehold').fadeIn('slow');
    });
});


$(document).ready(function(){
  $('#checkboxnocno').change(function(){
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


$(document).ready(function () {
    $('#checkboxnoc').change(function () {
        if (!this.checked) 
            $('#showtablenoc').fadeOut('slow');
        else 
            $('#showtablenoc').fadeIn('slow');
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