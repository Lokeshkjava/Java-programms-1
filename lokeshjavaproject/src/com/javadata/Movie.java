package com.javadata;

public class Movie {
	String Moviename;
	String Heroname;
	String Heroinename;
	double budget;

	Movie() {
		
		System.out.println("no arg constructor");
		this("DJ");
	}

	Movie(String Moviename) {
		this("DJ", "AA");
		System.out.println("one arg constructor");
	}
	Movie(String Moviename, String Heroname) {
		this("DJ", "AA", "PH");
		System.out.println("two arg constructor");
	}

	Movie(String Moviename, String Heroname, String Heroinename) {
		this("DJ", "AA", "PH", 1000000.00);
		System.out.println("three arg constructor");
 	}

	Movie(String Moviename, String Heroname, String Heroinename, double budget) {
		System.out.println("four arg constructor");
		this.Moviename = Moviename;
		this.Heroname = Heroname;
		this.Heroinename = Heroinename;
		this.budget = budget;
	}

	public static void main(String[] args) {
		Movie m = new Movie();
		m.show();

	}

	void show() {
		System.out.println("Movie name:" + Moviename);
		System.out.println("Hero name:" + Heroname);
		System.out.println("Heroine name:" + Heroinename);
		System.out.println("Budget:" + budget);
	}

}
