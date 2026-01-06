package com.javadata;

public class Student {
	int id;
	String name;
	String branch;
	int marks;

	Student() {
		id = 21;
		name = "Srikanth";
		branch = "CSD";
		marks = 250;
	}

	Student(int id, String name, String branch, int marks) {
		this.id = id;
		this.name = name;
		this.branch = branch;
		this.marks = marks;
	}

	public static void main(String[] args) {
		Student s = new Student(0, null, null, 0);
		s.display();
		Student s1 = new Student(1, "Rahul", "ECE", 300);
		s1.display();
		Student s2 = new Student(2, "Arjun", "ECE", 330);
		s2.display();
		Student s3 = new Student(3, "Kohli", "CSE", 225);
		s3.display();
		Student s4 = new Student();
		s4.display();

	}

	void display() {
		System.out.println("***********************");
		System.out.println("Student ID:" + id);
		System.out.println("Student Name:" + name);
		System.out.println("Student Branch:" + branch);
		System.out.println("Student Marks:" + marks);
	}

}
