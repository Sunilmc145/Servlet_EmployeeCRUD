package com.rcb.models;

public class ExceptionHandling {
	public static void main(String[] args) {
		String s = "twelvethousand";
		Double d = Double.parseDouble(s);
		System.out.println(d);
		System.out.println(d instanceof Double);
	}
}
