package com.javadata;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.math.BigDecimal;

class Dog{
	
}

public class Bigdecimal {
	BigInteger b1 = new BigInteger("8897195512");  
	BigInteger b2 = new BigInteger("9603824322");
	BigDecimal bd1 = new BigDecimal("1025.678");
	BigDecimal bd2 = new BigDecimal("1087.987");
	
	Dog d = new Dog();
	

	public static void main(String[] args) {
		Bigdecimal b1 = new Bigdecimal();
		System.out.println(b1.d);
		
		System.out.println("*************BigInteger");
		System.out.println(b1.b1.add(b1.b2));//addition
		System.out.println(b1.b1.divide(b1.b2));//division
		System.out.println(b1.b1.multiply(b1.b2));//multiplication
		System.out.println(b1.b1.subtract(b1.b2));//subtract
		
		System.out.println("*************BigDecimal");
		System.out.println(b1.bd1.add(b1.bd2));
		System.out.println(b1.bd1.subtract(b1.bd2));
		System.out.println(b1.bd1.multiply(b1.bd2));
		System.out.println(b1.bd1.divide(b1.bd2,10,RoundingMode.HALF_UP));
		
		

	}

}
