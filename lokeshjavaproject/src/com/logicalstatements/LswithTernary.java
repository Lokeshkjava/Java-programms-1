package com.logicalstatements;

import java.util.Scanner;

public class LswithTernary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age:");
		int age = sc.nextInt();
		
		String status = (age>=18)? "Eligible to vote" : "Not Eligible to vote";
		System.out.println(status);
		sc.close();
	}

}
