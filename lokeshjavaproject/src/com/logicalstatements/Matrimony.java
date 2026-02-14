package com.logicalstatements;

import java.util.Scanner;

public class Matrimony {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Name:");
		String name = sc.nextLine();

		System.out.println("Hello Mr.:" + name);
		System.out.println("Enter you Salary:");
		double salary = sc.nextDouble();

		System.out.println("Enter your assets:");
		double assets = sc.nextDouble();

		if (salary >= 2500000.00 && assets >= 50000000.00) {
			System.out.println("Oh Ok !! we will proceed furthe...");

			System.out.println("Enter your Age:");
			int age = sc.nextInt();

			if (age >= 27 && age <= 29) {
				System.out.println("Okay to continue !!");

				System.out.println("Enter your weight:");
				double weight = sc.nextDouble();

				if (weight >= 60 && weight <= 70) {
					System.out.println("Ok to proceed further..");

					System.out.println("Enter your Height:");
					float height = sc.nextFloat();

					if (height >= 5.5f && height <= 6.2f) {
						System.out.println("Ok to proceed further...");

						System.out.println("Do you have any Siblings:");
						boolean status = sc.nextBoolean();

						if (status) {
							System.out.println("Yes !! we will get back to you..");
						} else {
							System.out.println("OMG Sorry..");
						}
					} else {
						System.out.println("You are to short Or You are to long..");
					}
				} else {
					System.out.println("You may go to the gym to build body...");
				}
			} else {
				System.out.println("Sorry your profile is not matching..");
			}
		} else {
			System.out.println("Sorry !! you can leave for the day...");
		}
		sc.close();

	}

}
