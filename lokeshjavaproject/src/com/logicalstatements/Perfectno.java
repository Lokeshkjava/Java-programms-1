package com.logicalstatements;

import java.util.Scanner;

public class Perfectno {

	static boolean isPerfect(int n) {
		if(n<=1) {
			return false;
		}
//		boolean status = false;
		int sum = 0;

		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}  
		}
		return sum==n;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		boolean status = isPerfect(n);

		if (status) {
			System.out.println("The given number is perfect number");
		} else {
			System.out.println("The given number is not perfect number");
		}

		sc.close();
	}

}
