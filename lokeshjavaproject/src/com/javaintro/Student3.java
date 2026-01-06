package com.javaintro;

public class Student3 {
	String std_name;
	int std_rollno;
	int std_marks;
	boolean ispassed;
	
	void display(String std_name, int std_rollno, int std_marks, boolean ispassed) {
		System.out.println(std_name);
		System.out.println(std_rollno);
		System.out.println(std_marks);
		if(ispassed) {
			System.out.println("Hello World");
		}else
		
		System.out.println(ispassed);
	
		

				
	}
	
	public static void main(String[] args) {
		
		Student3 s1 = new Student3();
		Student3 s2 = new Student3();
		Student3 s3 = new Student3();
		
		s1.display("Varun", 487, 85, false);
		s2.display("Lokesh", 490, 75, true);
		s3.display("Shiva", 475, 27, true);
				
		

	}

}