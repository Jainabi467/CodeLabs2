package com_5thAugust.Lab2;

public class Lab2 {
	
	    public static void main(String[] args) 
	    {
	        SavingsAccount smith = new SavingsAccount("Smith", 2000);
	        smith.deposit(2000); 
	        smith.withdraw(3000); 

	        CurrentAccount kathy = new CurrentAccount("Kathy", 3000, 2000);
	        kathy.withdraw(4500); 

	    
	        System.out.println("\n--- Account Details ---");
	        System.out.println(smith);
	        System.out.println(kathy);
	    }
	}

//Lab2(Main),person2,Account,SavingsAccount,CurrentAccount
