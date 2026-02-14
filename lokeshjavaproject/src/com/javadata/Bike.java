package com.javadata;

class Vehicle {
	long registrationNumber;
	double price;

	Vehicle(long registrationNumber, double price) {
		this.registrationNumber = registrationNumber;
		this.price = price;

	}

	Vehicle(Bike b, long registrationNumber) {
		this.registrationNumber = registrationNumber;

	}
}   

public class Bike extends Vehicle {
	String model;
	String ownerName;

	Bike(String model, String ownerName, long registrationNumber, double price) {
		super(registrationNumber, price);
		this.model = model;
		this.ownerName = ownerName;
	}

	Bike(Bike b, String ownerName, long registrationNumber) {
		super(b, registrationNumber);
		this.model = b.model;
		this.price = b.price;
		this.ownerName = ownerName;
		this.registrationNumber = registrationNumber;

	}

	public static void main(String[] args) {
		Bike b = new Bike("Pulser", "Lokesh", 2025101763, 175000.00);
		b.display();
		Bike b1 = new Bike(b, "Ram", 2025101764);
		b1.display();

	}

	void display() {
		System.out.println("************Vehicle Details****************");
		System.out.println("Bike model:" + model);
		System.out.println("Owner Name:" + ownerName);
		System.out.println("Vehicle RegistrationNo.:" + registrationNumber);
		System.out.println("Vehicle Price:" + price);

	}

}
