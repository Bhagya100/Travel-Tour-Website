package com.bhagu;

public class Palindrom {
	public static void main(String[] args) {
		String str = "madam";
		
		String temp ="";
		
		for(int i=str.length()-1; i>=0; i--) {
			char l = str.charAt(i);
			temp = temp+l;
			
			
		}
		
		if(str.equals(temp)) {
			System.out.println("True");
		}else {
			System.out.println("False");
		}
	}

}
