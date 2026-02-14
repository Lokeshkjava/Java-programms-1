package com.javaintro;

public class TestDemo {

	public static void main(String[] args) {
		
//		core java class
		Class <?> c1 = String.class;
//		user-defined class
		Class <?> c2 = TestDemo.class;
		
		System.out.println(c1.getClassLoader());
		System.out.println(java.sql.Driver.class.getClassLoader());
		System.out.println(c2.getClassLoader());
	}

}
