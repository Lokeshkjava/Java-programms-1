package com.javadata;

class Book{
	String bookName;
	double bookPrice;
	
	Book(String bookName, double bookPrice ){
		this.bookName=bookName;
		this.bookPrice=bookPrice;
		
	}
}

class Auther extends Book{
	String autherName;
	String autherPlace;
	
	Auther(String autherName,String autherPlace, String bookName, double bookPrice ){
		super(bookName,bookPrice);
		this.autherName=autherName;
		this.autherPlace=autherPlace;
	}
	
	void show() {
		System.out.println("Name of the book:"+bookName);
		System.out.println("Price of the book:"+bookPrice);
		System.out.println("Name of the Auther:"+autherName);
		System.out.println("Name of thr Place:"+autherPlace);
	}
}

public class Details {

	public static void main(String[] args) {
		Auther a = new Auther("XYZ","Amazon Forest", "Jungle Book",250.00);
		a.show();

	}
	
	

}
