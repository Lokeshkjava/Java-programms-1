package com.javadata;

import java.util.Scanner;

public class TestOp {
	int a;
	int b;
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter A value:");
		int a = sc.nextInt();
		System.out.println("Enter B value:");
		int b = sc.nextInt();
		
		System.out.println("******************************");
		
		System.out.println(a&b);
		System.out.println(a/b);
		System.out.println(a^b);
		
		System.out.println("******************************");
		
		System.out.println(a>>b);
		System.out.println(a<<b);
		
		sc.close();
		
		
	}

}
