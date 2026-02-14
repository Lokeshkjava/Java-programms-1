package com.logicalstatements;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int r = 0;
		int sum = 0;
//		int count = 0;
		int temp = n;
		
		while(n!=0) {
			r = n%10;
			n = n/10;
//			count++;
			sum = sum+r*r*r;
		}
		if(sum==temp) {
			System.out.println("The given number is Armstrong");
		}else {
			System.out.println("The given number is not a Armstrong");
		}
		sc.close();
	}

}
