package com.logicalstatements;

import java.util.Scanner;

public class TestDemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		
		while(n>=10) {
			System.out.println(n);
			int sum = 0;
			int r = 0;
			
			while(n>0) {
				r=n%10;
				n=n/10;
				sum=sum+r;
			}
			n=sum;
		}
		if(n==1) {
			System.out.println("The given number is a magic num");
		}else {
			System.out.println("The given number is not a magic num");
		}
	}

}
