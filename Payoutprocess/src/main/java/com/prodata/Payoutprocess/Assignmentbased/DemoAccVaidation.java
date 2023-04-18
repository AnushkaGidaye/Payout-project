package com.prodata.Payoutprocess.Assignmentbased;

public class DemoAccVaidation {

	public static void main(String[] args) {

		String regex = "[0-9]+";
		String value = "ICIC000";

		System.out.println(value.substring(0, 4).equalsIgnoreCase("ICIC"));

	}

}
