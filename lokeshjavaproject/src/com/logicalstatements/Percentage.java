package com.logicalstatements;

import java.util.Scanner;

public class Percentage {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your marks:");
		int marks = sc.nextInt();
		
		String status =	(marks >= 100 || marks < 0) ? "invalid marks":
						(marks >= 90) ? "Grade A":
						(marks >= 80) ? "Grade B":
						(marks >= 70) ? "Grade C":
						(marks >= 60) ? "Grade D":
						(marks >= 50) ? "Grade E":
						(marks >= 40) ? "Grade F":
						(marks >= 30) ? "Just Passed":
						 "failed";
		System.out.println(status);
		sc.close();
							
	}

}
