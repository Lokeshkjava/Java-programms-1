package com.arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4, 5, 6 };
		int even = 0;
		int odd = 0;

		for (int i = 0; i < num.length; i++) {
			if (i % 2 == 0) {
				even++;
				num[i] = num[i] * num[i];
				System.out.println(num[i]);
			} else {
				odd++;
				num[i] = num[i] * 2;
				System.out.println(num[i]);
			}
//			System.out.println("Even number:"+even); 
//			System.out.println("Odd numbers:"+odd);
		}

//		WAP to check the Target number ?
		System.out.println("*************************");
		int[] arr = { 125, 225, 326, 425, 525 };
		int target = 2;
		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			int n = arr[i];
			while (n > 0) {
				int r = n % 10;
				n = n / 10;
				if (r == target) {
					count++;
				}
			}
		}
		System.out.println(count);
	}

}
