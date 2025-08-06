package com_5thAugust.Lab2;

	public class SavingsAccount extends Account {
	    private final double minimumBalance = 500;

	    public SavingsAccount(String name, double initialBalance) {
	        super(name, initialBalance);
	        
	        if (initialBalance < minimumBalance) {
	            throw new IllegalArgumentException("Initial balance must be at least INR 500 for Savings Account.");
	        }
	    }

	    @Override
	    public boolean withdraw(double amount) {
	        if (amount > 0 && (balance - amount) >= minimumBalance) {
	            balance -= amount;
	            return true;
	        } else {
	            System.out.println("Withdrawal failed! Minimum balance of INR 500 must be maintained...");
	            return false;
	        }
	    }
	}

