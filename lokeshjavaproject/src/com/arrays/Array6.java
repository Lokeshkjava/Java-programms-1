package com.arrays;

public class Array6 {

	public static void main(String[] args) {
		int[][] arr = new int[3][3];
		int temp = 0;
		arr[0][0] = 10;
		arr[0][1] = 11;
		arr[0][2] = 12;

		arr[1][0] = 13;
		arr[1][1] = 14;
		arr[1][2] = 15;

		arr[2][0] = 16;
		arr[2][1] = 17;
		arr[2][2] = 18;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp;
							}
			
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");

			}
			System.out.println();
		}
			
				
				
	}

}
