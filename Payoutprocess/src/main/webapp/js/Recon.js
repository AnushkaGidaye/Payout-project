$(document).ready(function() {
	
	
	
		$("#disSpoobtn").hide();
		$("#rcBasebtn").hide();
		$("#rcRegbtn").hide();


		
		
		$("#dropdownfiles").change(function(){
			
		var selectedValue = $("#dropdownfiles").val();
			
			
		if (selectedValue == 'Spool file conso') {
			$("#choose, #upload").hide();
			$("#disSpoobtn").show();
			$("#rcBasebtn").hide();
			$("#rcRegbtn").hide();


			

			
		}else if(selectedValue == 'Base file'){
			
		    $("#choose, #upload").hide();
			$("#disSpoobtn").hide();
			$("#rcBasebtn").show();
			$("#rcRegbtn").hide();


			
		}
		else if(selectedValue == 'Conso_Register'){
			
		    $("#choose, #upload").hide();
			$("#disSpoobtn").hide();
			$("#rcBasebtn").hide();
			$("#rcRegbtn").show();


			
		}
 
		

			else  {
			$("#choose, #upload").show();
			$("#disSpoobtn").hide();
			$("#rcBasebtn").hide();
			$("#rcRegbtn").hide();

			
		}
		}
		
		
		)
		
		
	});