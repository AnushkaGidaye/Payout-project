/**
 * 
 */

 
$(document).ready(function() {
   
    $('#submit').click(function(){
		
		
		if($('#password').val() == ''){
				 
				   alert('PLEASE INSERT NEW PASSWORD');
				 		return false;
				}
		//alert('hiii');
		
		const characters ='ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
		let result = '';
	    const charactersLength = characters.length;
	    for ( let i = 0; i < 5; i++ ) {
	        result += characters.charAt(Math.floor(Math.random() * charactersLength));
	    }
		
		let pass = $('#password').val();
		let encrypass = '';
		 for ( let i = 0; i < pass.length; i++ ) {
			 
        encrypass += String.fromCharCode($('#password').val().charCodeAt(i)+3);
        
    	}
		console.log('EncrPass: ' + encrypass);
		
		
		let finalPass = result + encrypass;
		$('#password').val(finalPass);
		
		return true;
	});
    
});



function validatePassword() {
    var password = document.getElementById("password").value;
    var passwordPattern = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z]).{8,}$/;
    var passwordMsg = document.getElementById("passwordMsg");

    if (!passwordPattern.test(password)) {
        passwordMsg.innerText = "Password must contain at least 8 characters,including one uppercase letter, one lowercase letter, and one digit.";
        return false;
    } else {
        passwordMsg.innerText = "";
        return true;
    }
}
 

 