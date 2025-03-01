$(document).ready(function() {
	
	
	
		$("#disSpoobtn").hide();
		
		
		$("#dropdownfiles").change(function(){
			
		var selectedValue = $("#dropdownfiles").val();
			
			
		if (selectedValue == 'Spool file conso') {
			$("#choose, #upload").hide();
			$("#disSpoobtn").show();
			

			
		}
 
		

			else  {
			$("#choose, #upload").show();
			$("#disSpoobtn").hide();
			
		}
		}
		
		
		)
		
		
	});