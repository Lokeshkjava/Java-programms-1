package com.javaintro;

public class Data {
	byte bytevalue = 10;
	short shortvalue = 01;
	int intvalue = 105;
	long longvalue = 88971955;
	float floatvalue = 20f;
	double doublevalue = 2020;
	char charvalue = 11 ;
	boolean booleanvalue; 

	public static void main(String[] args) {
		Data d = new Data();
		System.out.println(d.bytevalue);
		System.out.println(d.shortvalue);
		System.out.println(d.intvalue);
		System.out.println(d.longvalue);
		System.out.println(d.floatvalue);
		System.out.println(d.doublevalue);
		System.out.println(d.charvalue);
		System.out.println(d.booleanvalue);
		
	}

}
