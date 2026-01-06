package com.javaintro;

public class Customer {
	int cid;
	String cname;
	
	void welcome() {
		System.out.println("welcome started");
		Customer c = new Customer();
		c.welcome();
		System.out.println("welcome ended");
	}
	protected void finalize() {
		System.out.println("finalized called");
	}

	public static void main(String[] args) {
		
		Customer c1 = new Customer();
		Customer c2 = new Customer();
		Customer c3 = new Customer();
		
	//	  c1 = null;
		//c2 = null;
		//c3 = null;
		
		Customer c4 = new Customer();
		c2 = c4;
		
		c1.welcome();
		
		System.gc();
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		
		

	}

}
