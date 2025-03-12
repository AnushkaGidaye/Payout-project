$(document).ready(function() {
	
	
	
		$("#disSpoobtn").hide();
		$("#rcBasebtn").hide();

		
		
		$("#dropdownfiles").change(function(){
			
		var selectedValue = $("#dropdownfiles").val();
			
			
		if (selectedValue == 'Spool file conso') {
			$("#choose, #upload").hide();
			$("#disSpoobtn").show();
			$("#rcBasebtn").hide();

			

			
		}else if(selectedValue == 'Base file'){
			
		    $("#choose, #upload").hide();
			$("#disSpoobtn").hide();
			$("#rcBasebtn").show();

			
		}
 
		

			else  {
			$("#choose, #upload").show();
			$("#disSpoobtn").hide();
			$("#rcBasebtn").hide();
			
		}
		}
		
		
		)
		
		
	});