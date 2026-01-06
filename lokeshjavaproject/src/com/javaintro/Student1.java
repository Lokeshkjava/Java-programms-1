package com.javaintro;

public class Student1 {
	int id; 
	String name;
	long mobileNo;
	void assign(int id,String name,long mobile) {
		this.id=id;
		this.name=name;
		this.mobileNo=mobile;
		System.out.println("Hello");
	}
	
	void display(int id,String name,long mobile) {
		System.out.println(id);  
		System.out.println(name);
		System.out.println(mobile);  
		
	}
	void dis() {
		System.out.println(id);  
		System.out.println(name);
		System.out.println(mobileNo);  
	}
	static void show() {
		Student1 s = new Student1();
		s.assign(2, "hi", 6543);
	s.display(1,"lokesh",1234567);
		s.dis();
		
	}

	public static void main(String[] args) {
//		show();
		
		Student1.show();
		
		

	}

}
