package com.logicalstatements;

import java.util.Scanner;

public class Factorial1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int r = 0;
		int temp=n;
		int sum=0;
		
//		int fact=1;
		
		while(n!=0) {
			r=n%10;
			n=n/10;
			int fact=1;
			while(r>=1) {
			fact=fact*r;
			r--;
			}
			sum=sum+fact;
		}
		
		if(sum==temp) {
			System.out.println("The given number is strong");
		}else {
			System.out.println("the given number is not strong");
		}
	}

}
