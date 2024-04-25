package com.prodata.Payoutprocess.model;

public class decrypt {

	 	    public static void main(String[] args) {

	        String encryptedPassword = "7Lv8aXvhuC4343";

 	        String decryptedPassword = PasswordEncryption.decryptPassword(encryptedPassword);

	        System.out.println("Ori pass: " + decryptedPassword);
	    }
	}
	
 