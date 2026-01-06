package com.javadata;
import java.math.BigDecimal;

public class Employee {
	BigDecimal BS = new BigDecimal("5000.00") ; 
	BigDecimal DARate = new BigDecimal("0.08"); 
	BigDecimal PFRate = new BigDecimal("0.03");
	BigDecimal CGSTRate = new BigDecimal("0.07");
	BigDecimal TM = new BigDecimal("12") ; 
	
	
	{
		BigDecimal DA = BS.multiply(DARate);
		BigDecimal PF = BS.multiply(PFRate);
		BigDecimal CGST = BS.multiply(CGSTRate);
		BigDecimal MS = BS.add(DA).subtract(PF).subtract(CGST);
		BigDecimal AS = MS.multiply(TM);
		
		System.out.println("Daily Allowances:"+DA);
		System.out.println("Provident fund:"+PF);  
		System.out.println("CGSTRate:"+CGST);
		System.out.println("Monthly Salary:"+MS);
		System.out.println("Annual Income:"+AS);
	}
	
	public static void main(String[] args) {
		Employee e = new Employee ();
		System.out.println("Daily Allowance:"+e.DARate.multiply(e.BS));
		System.out.println("Provident fund:"+e.PFRate.multiply(e.BS));
		System.out.println("CGSTRate:"+e.CGSTRate.multiply(e.BS));
		System.out.println("Monthly Salary:"+e.DARate.add(e.BS).subtract(e.BS).subtract(e.BS));
		System.out.println("Annual Income:"+e.TM.multiply(e.BS));
		
		
	}

}
