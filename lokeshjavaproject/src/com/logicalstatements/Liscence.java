package com.logicalstatements;

import java.util.Scanner;

public class Liscence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		
		String status = (age >= 18) ? "Eligible for Driving" : "Not Eligible for Driving";
		System.out.println(status);
		sc.close();
	}

}
