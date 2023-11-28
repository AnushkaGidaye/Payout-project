package com.prodata.Payoutprocess.model;

import java.util.Random;

public class PasswordEncryption {
	
      private static String generateRandomPrefix() {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_-+=<>?/";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }
        return sb.toString();
	}/*
		 * public static String encryptPassword(String password) { String prefix =
		 * generateRandomPrefix(); StringBuilder encryptedPassword = new
		 * StringBuilder();
		 * 
		 * for (int i = 0; i < password.length(); i++) { char originalChar =
		 * password.charAt(i); char encryptedChar = (char) (originalChar + 3);
		 * encryptedPassword.append(encryptedChar); }
		 * 
		 * return prefix + encryptedPassword.toString(); }
		 */
      public static String decryptPassword(String encryptedPassword) {
  //      String prefix = encryptedPassword.substring(0, 5);
        String encryptedPart = encryptedPassword.substring(5);

        StringBuilder decryptedPassword = new StringBuilder();

         for (int i = 0; i < encryptedPart.length(); i++) {
            char encryptedChar = encryptedPart.charAt(i);
            char decryptedChar = (char) (encryptedChar - 3); 
            decryptedPassword.append(decryptedChar);
        }

        return decryptedPassword.toString();
    }

  
      
      
}
