package com_5thAugust.Lab2;


public abstract class Account extends Person2 {
    private static int accountCounter = 1000;
    protected int accNum;
    protected double balance;

    public Account(String name, double initialBalance) {
        super(name);
        this.accNum = ++accountCounter;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } 
        else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public abstract boolean withdraw(double amount); // Abstract method for polymorphism

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account Number: " + accNum + ", Name: " + name + ", Balance: INR " + balance;
    }
}

