package com.arrays;

public class Array3 {

	public static void main(String[] args) {
		int[] n = { 1, 0, 0, 3, 5, 0, 9 };

		for (int i = 0; i < n.length; i++) {
			for (int j = i + 1; j < n.length; j++) {
				if (n[i] == 0) {
					int temp = n[i];
					n[i] = n[j];
					n[j] = temp;

				}
			}

		}
		for (int i = 0; i < n.length; i++) {
			System.out.print(n[i] + " ");
		}
	}

}
