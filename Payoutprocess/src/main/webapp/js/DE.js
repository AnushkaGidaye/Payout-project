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



 