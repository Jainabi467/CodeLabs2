package com_5thAugust.Lab2;

public class CurrentAccount2_3 extends Account{
	    private double overdraftLimit = 1000;

	    public CurrentAccount2_3(String name, double initialBalance) {
	        super(name, initialBalance);
	    }

	    @Override
	    public boolean withdraw(double amount) {
	        if (amount > 0 && (balance + overdraftLimit) >= amount) {
	            balance -= amount;
	            return true;
	        } else {
	            System.out.println("Withdrawal failed! Overdraft limit exceeded.");
	            return false;
	        }
	    }
	}


