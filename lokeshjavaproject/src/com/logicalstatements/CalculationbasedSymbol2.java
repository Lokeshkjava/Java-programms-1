package com.logicalstatements;

import java.util.Scanner;

public class CalculationbasedSymbol2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value:");
		int a = sc.nextInt();
		System.out.println("Enter b value:");
		int b = sc.nextInt();
		System.out.println("Please enter a symbol:");
		String symbol = sc.next();
		
		switch(symbol) {
		case "+" ->{
			System.out.println("Additon:");
			System.out.println(a+b);
		}
				
		case "-"->{
			System.out.println("Subtraction:");
			System.out.println(a-b);
		}
			
		case "*"->{
			System.out.println("Multiplication:");
			System.out.println(a*b);
		}
			
		case "%" ->{
			System.out.println("Modulas:");
			System.out.println(a%b);
		}
				
		case "/" ->{
			System.out.println("Divisible:");
			System.out.println(a/b);
		}
		
		default -> System.out.println("Invalid Symbol");
			
		
		}
		sc.close();
	}

}
