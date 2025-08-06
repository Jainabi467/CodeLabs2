package com_5thAugust.Lab2;

public class Lab2_3 {
	
	    public static void main(String[] args) {
	        // Create Smith's Savings Account with INR 2000
	        Account smith = new SavingsAccount("Smith", 2000);

	        // Create Kathy's Current Account with INR 3000
	        Account kathy = new CurrentAccount2_3("Kathy", 3000);

	        // Deposit 2000 to Smith
	        smith.deposit(2000);

	        // Withdraw 2000 from Kathy
	        kathy.withdraw(2000);

	        // Print updated balances
	        System.out.println("--- Updated Account Details ---");
	        System.out.println(smith);
	        System.out.println(kathy);
	    }
	}


