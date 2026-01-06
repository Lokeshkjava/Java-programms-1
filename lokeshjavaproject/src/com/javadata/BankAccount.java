package com.javadata;

public class BankAccount {

	public static void main(String[] args) {
		
				Bank b = new Bank();
				b.createAccount("loki",2025101763,"12345",5000.0);
				System.out.println("Bank Balance:"+Bank.balanceEnquiry(b));
				System.out.println("Deposit amount:"+b.deposit(2000.0));
				System.out.println("Debited amount:"+b.withdraw(1000.0));
				System.out.println("Remaining balance:"+Bank.balanceEnquiry(b));
				
			}
	
}
