package com_5thAugust.Lab2;

public abstract class Account2_3  extends Person{
	 
	    private static int accountCounter = 1000;
	    protected int accNum;
	    protected double balance;

	    public Account2_3(String name, double initialBalance) {
	        super(name);
	        this.accNum = ++accountCounter;
	        this.balance = initialBalance;
	    }

	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	        } else {
	            System.out.println("Invalid deposit amount.");
	        }
	    }

	    // Abstract withdraw method
	    public abstract boolean withdraw(double amount);

	    public double getBalance() {
	        return balance;
	    }

	    public int getAccNum() {
	        return accNum;
	    }

	    @Override
	    public String toString() {
	        return "Account Number: " + accNum + ", Name: " + name + ", Balance: INR " + balance;
	    }
	}


