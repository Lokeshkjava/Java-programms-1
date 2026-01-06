package com.javadata;
import java.util.Scanner;

public class StudentsResults {
//	int Telugu;
//	int Hindi;
//	int English;
//	int Mathematics;
//	int Science;
//	int Social;

	public static void main(String[] args) {
		StudentsResults s = new StudentsResults();
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter marks");
		int T = sc.nextInt();
		System.out.println("Enter Telugu marks:"+T);
		int H = sc.nextInt();
		System.out.println("Enter Hindi marks:"+H);
		int E = sc.nextInt();
		System.out.println("Enter English marks:"+E);
		int M = sc.nextInt();
		System.out.println("Enter Maths marks:"+M);
		int Sc = sc.nextInt();
		System.out.println("Enter Science marks:"+Sc);
		int So = sc.nextInt();
		System.out.println("Enter Social marks:"+So);
			
		s.calculatemarks( T, H, E, M, Sc, So);
		
		
		sc.close();
		
	}
	void calculatemarks(int T, int H, int E, int M, int Sc, int So) { 
		int marks = T+H+E+M+Sc+So;
		System.out.println("Total marks:"+marks);
		average(marks);
		
	}
	
	void average(int totalmarks) {
		int avg =  totalmarks/6;
		System.out.println("Average marks:"+avg);
		
	}
}
