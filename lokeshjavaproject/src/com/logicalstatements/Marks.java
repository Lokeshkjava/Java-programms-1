package com.logicalstatements;

import java.util.Scanner;

public class Marks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter your marks:");
		int marks = sc.nextInt();
		
		if(marks>=100 || marks<0) {
			System.out.println("invalid marks");
		}else if(marks>=90) {
			System.out.println("Grade A");
		}else if(marks>=80) {
			System.out.println("Grade B");
		}else if(marks>=70) {
			System.out.println("Grade C");
		}else if(marks>=60) {
			System.out.println("Grade D");
		}else if(marks>=50) {
			System.out.println("Grade E");
		}else if(marks>=40) {
			System.out.println("Grade F");
		}else if(marks>=30) {
			System.out.println("Just Passed");
		}else {
			System.out.println("Failed");
		}
		sc.close();
	}

}
