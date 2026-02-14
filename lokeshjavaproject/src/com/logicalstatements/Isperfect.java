package com.logicalstatements;

import java.util.Scanner;

public class Isperfect {
	static boolean isPerfect(int n) {
		if (n <= 1) {
			return false;
		}
		int sum = 0;

		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		return sum == n;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number between 1 and 1000 are:");
		int n = sc.nextInt();

//		boolean status = isPerfect(n);
		for (int i = 1; i <= n; i++) {
			if (isPerfect(i)) {
				System.out.println(i);
			}

		}
	}

}
