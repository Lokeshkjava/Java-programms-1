package com.logicalstatements;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter Your Age:");
		int age = sc.nextInt();

		if (age >= 100 || age < 0) {
			System.out.println("Invalid Age");
		} else if (age >= 60) {
			System.out.println("You are older");
		} else if (age >= 50) {
			System.out.println("You are Middle Age");
		} else if (age >= 35) {
			System.out.println("You are Elder");
		} else if (age >= 25) {
			System.out.println("you are Younger");
		} else if (age >= 19) {
			System.out.println("you are Teenage");
		} else {
			System.out.println("you are a Kid");
		}
		sc.close();

	}

}
