package com.javaintro;

import java.math.BigDecimal;

public class Employee {
//	instance variables
	BigDecimal Salary = new BigDecimal("7000");
	BigDecimal Travelallowance = new BigDecimal("0.12");
	BigDecimal Providentfund = new BigDecimal("0.02");
	BigDecimal CGST = new BigDecimal("0.05");
	BigDecimal AIC = new BigDecimal("12"); 
	
//	static variables
	static BigDecimal Salary1 = new BigDecimal("7000");
	static BigDecimal Travelallowance1 = new BigDecimal("0.12");
	static BigDecimal Providentfund1 = new BigDecimal("0.02");
	static BigDecimal CGST1 = new BigDecimal("0.05");
	static BigDecimal AIC1 = new BigDecimal("12"); 
	 
	public static void main(String[] args) {
//		instance method
		System.out.println("********Instance method*********");

		Employee e = new Employee();
		BigDecimal TAT = e.Salary.multiply(e.Travelallowance); 
		BigDecimal APF = e.Salary.multiply(e.Providentfund);
		BigDecimal AGST = e.Salary.multiply(e.CGST);
		
		BigDecimal Totalsalary = e.Salary.add(TAT);
		BigDecimal Totalsalaryafterdeduction = e.Salary.add(TAT).subtract(APF).subtract(AGST);
		BigDecimal Annualincome = Totalsalaryafterdeduction.multiply(e.AIC); 
		
		System.out.println(TAT);
		System.out.println(APF); 
		System.out.println(AGST);
		System.out.println(Totalsalary);
		System.out.println(Totalsalaryafterdeduction);
		System.out.println(Annualincome);
		
//		static method
		System.out.println("********Static method*********");

		BigDecimal TAT1 = Salary1.multiply(Travelallowance1);
		BigDecimal APF1 = Salary1.multiply(Providentfund1);
		BigDecimal AGST1 = Salary1.multiply(CGST1);
		
		BigDecimal Totalsalary1  = Salary1.add(TAT1);
		BigDecimal Totalsalaryafterdeduction1 = Salary1.add(TAT1).subtract(APF1).subtract(AGST1);
		BigDecimal Annualincome1 = Totalsalaryafterdeduction.multiply(AIC1);  
		
		System.out.println(TAT1);
		System.out.println(APF1); 
		System.out.println(AGST1);
		System.out.println(Totalsalary1);
		System.out.println(Totalsalaryafterdeduction1);
		System.out.println(Annualincome1);
		
	}
	
	

}
