package com.javadata;

public class Student1 {
	int Rollno;
	String Name;
	String Branch;

	Student1(int Rollno) {
		this.Rollno = Rollno;          

	}

	Student1(Student1 s, String Name) {
		this.Rollno = s.Rollno;
		this.Name = Name;
	}

	Student1(Student1 s, Student1 s1, String Branch) {
		this.Rollno = s.Rollno;
		this.Name = s1.Name;
		this.Branch = Branch;
	}

	public static void main(String[] args) {

		Student1 s = new Student1(10);
		s.Show();
		Student1 s1 = new Student1(s, "Lokesh");
		s1.Show();
		Student1 s2 = new Student1(s, s1, "ECE");
		s2.Show();

	}

	void Show() {
		System.out.println("Student Rollno:" + Rollno);
		System.out.println("Student Name:" + Name);
		System.out.println("Student Branch:" + Branch);
	}

}
