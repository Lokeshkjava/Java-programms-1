package com.logicalstatements;

import java.util.Scanner;

public class SumandProduct {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		int r = 0;
		int sum = 0;
		int product = 1;
		
		
		while(n!=0) {
			
			r = n%10;
			n = n/10;
			
			sum = sum+r;
			product = product*r;
			
		}
		if(sum==product) {
			System.out.println("The given number is a Spy");
		}else {
			System.out.println("The given number is not a Spy");
		}
		sc.close();
	}

}
