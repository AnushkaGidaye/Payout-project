$(document).ready(function(){

$('#nrenroind').change(function(){	
	
	$('#accountnumber').prop('readonly',true);
	$('#Vaccountnumber').prop('readonly',true);
		
		if($("#nrenroind").val() == 'select') {
			document.getElementById("accountnumber").value = "";
			document.getElementById("Vaccountnumber").value = "";
			$("#paymentmode option[value='select']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$('#paymentmode').append('<option value="select">Select</option>');
		}
		
		if($("#nrenroind").val() == 'NRE') {
			
			document.getElementById("instructions").value = "";
			document.getElementById("accountnumber").value = "";
			document.getElementById("Vaccountnumber").value = "";
			document.getElementById("bankname").value = "";
			document.getElementById("nmcode").value = "";
			document.getElementById("mmicrCode").value = "";
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="F">DC-NRE</option>');
			$('#paymentmode').append('<option value="G">NEFT-NRE</option>');
		}
		
		if($("#nrenroind").val() == 'NRO') {
			
			document.getElementById("instructions").value = "";
			document.getElementById("accountnumber").value = "";
			document.getElementById("Vaccountnumber").value = "";
			document.getElementById("bankname").value = "";
			document.getElementById("nmcode").value = "";
			document.getElementById("mmicrCode").value = "";
			$("#paymentmode option[value='F']").remove();
			$("#paymentmode option[value='G']").remove();
			$("#paymentmode option[value='1']").remove();
			$("#paymentmode option[value='B']").remove();
			$("#paymentmode option[value='5']").remove();
			$("#paymentmode option[value='E']").remove();
			$("#paymentmode option[value='9']").remove();
			$("#paymentmode option[value='select']").remove();
			$('#paymentmode').append('<option value="1">CHEQUE</option>');
			$('#paymentmode').append('<option value="B">NEFT</option>');
			$('#paymentmode').append('<option value="5">Direct Credit</option>');
		}
		
            if($("#nrenroind").val() == 'webReversal') {
			
            	$('#paymentmode').append('<option value="A">A</option>');
            	$('#ifscCode').prop('readonly',false);
			
		}
		
		
	});

$('#paymentmode').change(function(){
	if($('#paymentmode').val()=='F'){
		document.getElementById("instructions").value = "I BANK NRE REPAT CASE";
	}
	else if($('#paymentmode').val()=='G') {
			document.getElementById("instructions").value = "NEFT NRE REPAT CASE";
	}	
	else{
		document.getElementById("instructions").value = "";
	}
	
	
	if($('#paymentmode').val()=='5' || $('#paymentmode').val()=='F'){
		$("#accountnumber").attr('maxlength','12');
		$("#Vaccountnumber").attr('maxlength','12');
	}
	
	
	if($('#paymentmode').val()=='1' || $('#paymentmode').val()=='K' || $('#paymentmode').val()=='B' || $('#paymentmode').val()=='8'  || $('#paymentmode').val()=='G'){
		$("#accountnumber").attr('maxlength','50');
		$("#Vaccountnumber").attr('maxlength','50');
	}
	
	if($('#paymentmode').val()=='1' && $('#subtypeteam').val()=='New Business Refund'){
		
		$("#creason").show();
		
	}
	else {
		$("#creason").hide();
		
	}
	
});



if($('#paymentmode').val() !='select') {
	$('#accountnumber').prop('readonly',false);
	$('#Vaccountnumber').prop('readonly',false);
	
}
else {
	$('#accountnumber').prop('readonly',true);
	$('#Vaccountnumber').prop('readonly',true);
	
}


$("#accountnumber").focus(function(){
	var x = document.getElementById("accountnumber");
	x.type = "text";                             
	if($("#Vaccountnumber").val() != "" && $("#assignneList").val() == "select") {
		document.getElementById("accountnumber").value = "";
		document.getElementById("Vaccountnumber").value = "";
	}
});

});