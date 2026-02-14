package com.logicalstatements;

import java.util.Scanner;

public class Factorial2 {

	static boolean ifFactorial(int n) {
		boolean status = false;
		int r = 0;
		int temp = n;
		int sum = 0;

		while (n != 0) {
			r = n % 10;
			n = n / 10;
			
			int fact = 1;
			
			while (r >= 1) {
				fact = fact * r;
				r--;
			}
			sum = sum + fact;
			
		}
		return temp==sum; 
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();

		boolean status = ifFactorial(n);

		if (status) {
			System.out.println("The given number is a perfect number");
		} else {
			System.out.println("The given number is not a perfect number");
		}
		sc.close();
	}

}
