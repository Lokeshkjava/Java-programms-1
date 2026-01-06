package com.javaintro;

public class Sample {
	int std_id = 10 ;
	String std_name = "Pichidhi";
	long std_mobileno = 88971955;
	
	static int id = 18;
	static String name = "Kohli";
	static long mobile = 91000925;
	
	static void show() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(mobile);
	}
	
	void display() {
		System.out.println(std_id);
		System.out.println(std_name);
		System.out.println(std_mobileno);
		show();
	}

	public static void main(String[] args) {
		Sample s = new Sample();
		s.display();
		
	}

}
