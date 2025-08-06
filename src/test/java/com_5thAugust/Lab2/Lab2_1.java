package com_5thAugust.Lab2;

public class Lab2_1 extends Person {
 private static int accountCounter = 1000; 
 private int accNum;
 private double balance;
 private static final double min_balance= 500;


 public Lab2_1(String name, double initialBalance) {
     super(name); 
     if (initialBalance < min_balance) {
         throw new IllegalArgumentException("Initial balance must be at least INR 500.");
     }
     this.accNum = ++accountCounter;
     this.balance = initialBalance;
 }

 
 public void deposit(double amount) {
     if (amount > 0)
     {
         balance += amount;
     } 
     else {
         System.out.println("Invalid deposit amount.");
     }
 }
 

 
 public void withdraw(double amount) {
     if (amount > 0) {
         if ((balance - amount) >= min_balance) {
             balance -= amount;
         } else {
             System.out.println("Insufficient balance. Minimum INR 500 must be maintained.");
         }
     } 
     else {
         System.out.println("Invalid withdrawl amount.");
     }
 }


 public double getBalance() {
     return balance;
 }

 @Override
 public String toString() {
     return "Account Number: " + accNum + ", Name: " + name + ", Balance: INR " + balance;
 }

 public static void main(String[] args) {
     // Creating accounts
     Lab2_1 smith = new Lab2_1("Smith", 2000);
     Lab2_1 kathy = new Lab2_1("Kathy", 3000);

   
     smith.deposit(2000);
     kathy.withdraw(2000);

     System.out.println("Updated Account Details:");
     System.out.println(smith);
     System.out.println(kathy);
 }
}
