package com.prodata.Payoutprocess.model;

public class decrypt {

	 	    public static void main(String[] args) {
	        String encryptedPassword = "PDEttVkulpdqwC5356";

 	        String decryptedPassword = PasswordEncryption.decryptPassword(encryptedPassword);

	        System.out.println("Ori pass: " + decryptedPassword);
	    }
	}
	
 