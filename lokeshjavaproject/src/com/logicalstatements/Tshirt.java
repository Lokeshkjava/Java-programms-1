package com.logicalstatements;

import java.util.Scanner;

public class Tshirt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter T-Shirt size:");
		int tshirt = sc.nextInt();

		switch (tshirt) {
		case 36:
			System.out.println("T-Shirt size is small");
			break;

		case 38:
			System.out.println("T-Shirt size is medium");
			break;

		case 40:
			System.out.println("T-Shirt size is Large");
			break;

		case 42:
			System.out.println("T-Shirt size is X-Large");
			break;

		case 44:
			System.out.println("T-Shirt size is XX-Large");
			break;

		case 46:
			System.out.println("T-Shirt size is XXX-Large");
			break;

		default:
			System.out.println("Entered size is not available");

			sc.close();
		}
	}

}
