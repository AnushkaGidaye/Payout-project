package com.prodata.Payoutprocess.model;

public class decrypt {

	 	    public static void main(String[] args) {
	        String encryptedPassword = "1wJxpRVL6]PGTF868;";
 

 	        String decryptedPassword = PasswordEncryption.decryptPassword(encryptedPassword);

	         System.out.println("Ori pass: " + decryptedPassword);
	    }
	}
	
 