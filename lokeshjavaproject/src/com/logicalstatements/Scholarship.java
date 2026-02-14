package com.logicalstatements;

import java.util.Scanner;

public class Scholarship {

	public static void main(String[] args) {   
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks:");
		int marks = sc.nextInt();
		System.out.println("Enter the percentage:");
		int percentage = sc.nextInt();
		
		if(marks>50 && marks<100 && percentage>80 && percentage < 100) {
			System.out.println("you are eligible for Scholarship of 10000");
		}else {
			System.out.println("you are not eligible for Scholarship of 10000");
		}
		sc.close();

	}

}
