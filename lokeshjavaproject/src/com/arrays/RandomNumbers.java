package com.arrays;

import java.util.*;

public class RandomNumbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		Random s = new Random();
		int num = s.nextInt(10);
		int chances = 3;

		while (chances != 0) {
			int r = sc.nextInt();
			if (num == r) {
				System.out.println("you won");
			} else if (num > r) {
				System.out.println("Your guess is high");
			} else {
				System.out.println("Your guess is low");
			}
			System.out.println("You have chances:" + chances);
			chances--;
		}

	}

}
