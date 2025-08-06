package com_5thAugust.Lab2;



public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String name, double initialBalance, double overdraftLimit) {
        super(name, initialBalance);
        this.overdraftLimit = overdraftLimit;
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

