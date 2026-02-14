package com.logicalstatements;

import java.util.Scanner;

public class JerseyNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Jersey Number:");
		int jno = sc.nextInt();

		switch (jno) {
		case 18:
			System.out.println("Virat Kohli");
			System.out.println("Most aggresive player and we call him as a King Kohli");
			break;

		case 7:
			System.out.println("Mahendra Singh Dhoni");
			System.out.println("Cool captain and we call him as a Thalaiva");
			break;

		case 45:
			System.out.println("Rohit Sharma");
			System.out.println("Briliant captain and we call him as a Hit-Man");
			break;

		case 1:
			System.out.println("KL Rahul");
			System.out.println("Batsman and good wicket keeping");
			break;

		default:
			System.out.println("Unknown Player");

			sc.close();
		}
	}

}
