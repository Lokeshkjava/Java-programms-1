package com.logicalstatements;

import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Telugu Marks:");
		int Telugu = sc.nextInt();
		System.out.println("Enter Hindi Marks:");
		int Hindi = sc.nextInt();
		System.out.println("Enter English Marks:");
		int English = sc.nextInt();
		System.out.println("Enter Maths Marks:");
		int Maths = sc.nextInt();
		System.out.println("Enter Science Marks:");
		int Science = sc.nextInt();
		System.out.println("Enter Social Marks:");
		int Social = sc.nextInt();

		int total = Telugu + Hindi + English + Maths + Science + Social;
		System.out.println("Total marks:" + total);

		if (total > 600 || total < 0) {
			System.out.println("invalid marks");
		} else if (total >= 540) {
			System.out.println("Grade is A+");
		} else if (total >= 539) {
			System.out.println("Grade is A");
		} else if (total >= 449) {
			System.out.println("Grade is B");
		} else if (total >= 359) {
			System.out.println("Grade is C");
		} else if (total >= 270) {
			System.out.println("Grade is D");
		}else {
			System.out.println("Fail");
		}
		sc.close();

	}

}
