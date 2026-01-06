package com.javadata;

import java.util.Scanner;

public class Methods {

	public static void main(String[] args) {
		Methods m = new Methods();
		Scanner sc = new Scanner(System.in);
//		Addition*******************************
		System.out.println("Enter a value:");
		int a = sc.nextInt();
		System.out.println("Enter b value:");
		int b = sc.nextInt();
		System.out.println("Addition:" + (a + b));
//		Subtraction****************************
		
		//System.out.println("Enter a1 value:");
//		int a1 = sc.nextint();
		int a1 = m.addition(a, b);
		int s=a1;
		
		System.out.println("Enter b1 value:");
		int b1 = sc.nextInt();
		System.out.println("Subtraction:" + (s - b1));
//		Multiplication**************************
//		System.out.println("Enter a2 value:");
//		int a2 = sc.nextInt();
		int a2 = m.subtraction(a1, b1);
		int r = a2;
		System.out.println("Enter b2 value:");
		int b2 = sc.nextInt();
		System.out.println("Multiplication:" + (r * b2));

		m.addition(a, b);
		m.subtraction(a1, b1);
		m.multiplication(a2, b2);

		sc.close();

	}

	int addition(int a, int b) {
		int add = a + b;
		return add;
	}

	int subtraction(int a, int b) { 
		int sub =  a - b;
		return sub;
	}

	int multiplication(int a, int b) {
		int mul = a * b;
		return mul;
	}

}
