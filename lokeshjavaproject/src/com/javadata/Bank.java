package com.javadata;

public class Bank {
//	instance variable
	String accountHolderName;
	long AccountNumber;
	String Password;
	double Balance;
	
//	instance method to initialize
	void createAccount(String name, long Acctnumber, String password, double balance) {
		accountHolderName = name;
		AccountNumber =  Acctnumber;
		Password = password;
		Balance = balance; 
	}
	
//	instance methods to assign
	double deposit(double amount) {
		Balance=Balance+amount;	
		return Balance;
	
	}
	
	double withdraw(double amount) {
		Balance = Balance-amount;   
		return Balance;

	}
	
//	static method
	static double balanceEnquiry(Bank acc) {
		return acc.Balance;
	}
		
}

//Main class
