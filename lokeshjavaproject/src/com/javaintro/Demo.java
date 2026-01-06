package com.javaintro;

public class Demo {
	int id=18;
	
	static int std_id=10;
	
	static {
		System.out.println("std_id :"+std_id);
	}
	
	
	
	static void display() {
		System.out.println(std_id);
	}
	
	void show() {
		
		System.out.println(id);
	}
	
	

	public static void main(String[] args) {
		{
			Demo d1 = new Demo();
			System.out.println(d1.id);
			d1.show();
			display();
		}
		
			

	}

}
