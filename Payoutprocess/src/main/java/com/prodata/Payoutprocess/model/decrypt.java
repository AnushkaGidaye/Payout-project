package com.prodata.Payoutprocess.model;

public class decrypt {

	 	    public static void main(String[] args) {
	        String encryptedPassword = "d05SqXvhuC456";

 	        String decryptedPassword = PasswordEncryption.decryptPassword(encryptedPassword);

	        System.out.println("Ori pass: " + decryptedPassword);
	    }
	}
	
 