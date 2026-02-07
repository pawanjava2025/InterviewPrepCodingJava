package javaInterviewCoding.java09_11;

import java.util.List;
import java.util.Scanner;

public class Test3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string : ");
		
		String str = sc.nextLine();
		String rev="";
		for(int i = str.length()-1; i >= 0; i--) {
			rev += str.charAt(i);
		}
		
		System.out.println("Reversed string :" + rev);
		
		
				  
	

	}

}
