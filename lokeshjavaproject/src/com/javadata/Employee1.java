package com.javadata;

public class Employee1 {
	static int salary;
	static double travelallowance;
	static double internet;
	int salary1; 
	double insurance ;
	
	static void show() {
		int salary = 10000;
		double travelallowance = 0.12;
		double internet = 0.03;
		
		double travelcharge = salary*travelallowance;
		double networkcharge = salary*internet;
		double totalallowance1 = salary+travelcharge+networkcharge; 
		System.out.println("travelcharge:"+travelcharge);
		System.out.println("networkcharge:"+networkcharge);
		System.out.println("totalallowance1:"+totalallowance1);
	}
	
	void display() {
		int salary1 = 10000;
		double insurance = 0.02; 
		
		double deduction = salary1*insurance;
		double afterdeduction = salary1-deduction;
		System.out.println("deduction:"+deduction);
		System.out.println("afterdeduction:"+afterdeduction);
	}
	
	

	public static void main(String[] args) { 
		Employee1 e = new Employee1();
		show();
		e.display();
		

	}

}
