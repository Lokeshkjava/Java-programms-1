package com.arrays;

public class Array4 {

	public static void main(String[] args) {
		int[] n = { 1, 2, 21, 125 };

		for (int i = 0; i < n.length; i++) {
//	        	System.out.println(n[i]);
			int result = n[i] * 10 + (i);
			System.out.print(result + " ");
		}
		System.out.println();
		System.out.println("************************");

		int[] n1 = { 1, 2, 3, 44, 754, 256 };

		for (int i = 0; i < n1.length; i++) {
			int count = n1[i] * 10 + (i + 1);
			System.out.print(count + " ");
		}

	}

}
