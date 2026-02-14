package com.arrays;

public class Array2 {

	public static void main(String[] args) {
		int[] num = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		for (int i = 0; i < num.length; i++) {
			System.out.println(num[i]);
		}

//		Sum of array elements
		System.out.println("****************************");
		System.out.println("Sum of array elements");
		int[] num1 = new int[4];
		int sum = 0;
		num1[0] = 2;
		num1[1] = 4;
		num1[2] = 6;
		num1[3] = 8;

		for (int i : num1) {
			sum += i;
			System.out.println("sum:" + sum);
		}

//		Average of array elements
		System.out.println("****************************");
		System.out.println("Average of elements");
		int[] num2 = { 10, 20, 30, 40 };
		int sum1 = 0;
//		int Avg = 0;

		for (int i : num2) {
			sum1 += i;
//			  Avg = sum1/num2.length;
		}
		System.out.println("Average:" + sum1 / num2.length);

//		Find largest element
		System.out.println("******************************");
		System.out.println("Find largest element");
		int[] num3 = { 10, 30, 20, 50, 40 };
		int max = num3[0];

		for (int i = 0; i < num3.length; i++) {
			if (num3[i] > max)
				max = num3[i];
		}

		System.out.println("Largest element:" + max);

//		Find smallest element
		System.out.println("******************************");
		System.out.println("Find smallest element");
		int[] a = { 12, 25, 35, 5, 72 };
		int min = a[0];

		for (int i = 0; i < a.length; i++) {
			if (a[i] < min)
				min = a[i];

		}
		System.out.println("Smallest number:" + min);

//		Count even & odd numbers
		System.out.println("******************************");
		System.out.println("Find Count even & odd numbers");
		int[] n = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 };
		int even = 0;
		int odd = 0;

		for (int i : n) {
			if (i % 2 == 0) {
				even++;
				
			} else {
				odd++;
				
			}
			System.out.println("Even number:"+even);
			System.out.println("Odd numbers:"+odd);
		}

	}

}
