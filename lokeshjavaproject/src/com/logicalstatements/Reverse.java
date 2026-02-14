package com.logicalstatements;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Series:");
		int n = sc.nextInt();
		int r = 0;
		int rev = 0;
		int temp = n;
		
		while(n!=0) {
			r=n%10;
			n=n/10;
			rev=rev*10+r;
		}
		System.out.println("The reversed number is :"+ rev);
		if(rev==temp) {
			System.out.println("The given number is palindrome");
		}else {
			System.out.println("The given number is not palindrome");
		}
		
		sc.close();
	}

}
