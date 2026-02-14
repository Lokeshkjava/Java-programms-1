package com.logicalstatements;

import java.util.Scanner;

public class TestDemo {
	public static int sumofdigits(int n) {
		int sum=0;
		while(n>0) {
			int r=n%10;
			sum=sum+r;
			n=n/10;
		}
	return sum;	
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int dup=num;
		while(num>=10) {
			num=sumofdigits(num);
			System.out.println(num);
			
		}
		if(num==1) {
			System.out.println("Given number is Magic number:"+dup);
		}
		else {
			System.out.println("Given number is not Magic number:"+dup);
		}
//		
//		for(int i =1;i<=n;i++) {
//			sum=sum+i;
//			
//		}
		sc.close();
	}

}
