/**
 * 
 */


 

$(document).ready(function () {
    $('#checkbox').change(function () {
        if (!this.checked) 
            $('#showtablehold').fadeOut('slow');
        else 
            $('#showtablehold').fadeIn('slow');
    });
});


/* 
$(document).ready(function () {
    $('#checkboxnocno').change(function () {
        if (!this.checked) {
            $('#nrenroind').val('NRO');
        } else {
            $('#nrenroind').val('SRU');
        }
    });
});*/

$(document).ready(function(){
	 $("#mAccountNumber").val('');
         $("#vAccountNumber").val('');
        $("#mifscCode").val('');
  $('#checkboxnocno').change(function(){
    if (this.checked) {
      $("select").val("NRO");
         $("#mAccountNumber").val($("#mAccount").val());
         $("#vAccountNumber").val($("#vAccount").val());
         $("#mifscCode").val($("#mifsc").val());
        $("#vAccountNumber").show();
        $("#mifscCode").show();
    } else {
      $("select").val("");
        $("#mAccountNumber").val('');
         $("#vAccountNumber").val('');
        $("#mifscCode").val('');
       
         
        
    }
  });
}); 


$(document).ready(function () {
    $('#checkboxnoc').change(function () {
        if (!this.checked) 
            $('#showtablenoc').fadeOut('slow');
        else 
            $('#showtablenoc').fadeIn('slow');
    });
});

$(document).ready(function () {
    $('#selectchoice').change(function () {
        if ($(this).val() == "yes") {
            $('#reasonsdis').fadeIn('slow');
        } else if ($(this).val() == "no") {
            $('#reasonsdis').fadeOut('slow');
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
 

/*
$("#selectchoice").change(function() {
		if ($("#selectchoice").val()=='yes') {
			
			alert("yes");
			$("#adddiscr").show();
			$("#discripancytag").show();
			$("#othersreason").show();
			$("#others").show();
			 
		
		} 
		else if ($('#selectchoice').val() == 'no') {
			
			alert("no");
			
			
			$("#discripancytag").hide();
			$("#adddiscr").hide();
			$("#othersreason").hide();
			$("#others").hide();
			 
			
		}

	});
*/

 