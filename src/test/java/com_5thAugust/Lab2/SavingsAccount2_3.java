package com_5thAugust.Lab2;

public class SavingsAccount2_3 extends Account{

	    private final double minimumBalance = 500;

	    public SavingsAccount2_3(String name, double initialBalance) {
	        super(name, initialBalance);
	        if (initialBalance < minimumBalance) {
	            throw new IllegalArgumentException("Minimum balance must be INR 500.");
	        }
	    }

	    @Override
	    public boolean withdraw(double amount) {
	        if (amount > 0 && (balance - amount) >= minimumBalance) {
	            balance -= amount;
	            return true;
	        } else {
	            System.out.println("Withdrawal failed! Maintain minimum INR 500 in Savings Account.");
	            return false;
	        }
	    }
	}


