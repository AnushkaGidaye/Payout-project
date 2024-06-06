package com.prodata.Payoutprocess.model;

public class decrypt {

	 	    public static void main(String[] args) {

	        String encryptedPassword = "KOYA2XvhuC5357";

 	        String decryptedPassword = PasswordEncryption.decryptPassword(encryptedPassword);

	        System.out.println("Ori pass: " + decryptedPassword);
	    }
	}
	
 