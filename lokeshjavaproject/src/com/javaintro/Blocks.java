package com.javaintro;

public class Blocks {
	int id;
	
	static {
		System.out.println("static called");
		
	}
	static {
		
		System.out.println("static1 called");
	
	}

	public static void main(String[] args) {
		Blocks b = new Blocks();
		b.id=10;
		System.out.println("Hello mainmethod");
		
		{
			System.out.println("instance called");
		}
		
		

	}

}
