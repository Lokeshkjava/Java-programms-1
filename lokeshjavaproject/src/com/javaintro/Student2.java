package com.javaintro;

public class Student2 {
	int studentid;
	String studentname;
	long studentmobileno;
	
	void display(int studentid, String studentname, long studentmobileno) {
		System.out.println("studentid:"+studentid);
		System.out.println("studentname:"+studentname);
		System.out.println("studentmobileno:"+studentmobileno); 
		
	}

	static void show() {
		Student2 s = new Student2();
		s.display(1,"Loki",88971955);
	}

	public static void main(String[] args) {
		show();
		
		

	}

}
