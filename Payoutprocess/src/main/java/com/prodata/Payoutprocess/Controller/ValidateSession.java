package com.prodata.Payoutprocess.Controller;

import javax.servlet.http.HttpSession;

public class ValidateSession {

	public static boolean validateUser(HttpSession s) {
		if (s.getAttribute("user") == null) {
			return false;
		} else {
			return true;
		}
	}

}
