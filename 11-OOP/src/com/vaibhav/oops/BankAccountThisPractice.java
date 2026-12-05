package com.vaibhav.oops;
class SavingsAccount {

    String accountHolder;
    int balance;

    void updateBalance(int balance) {
     this.balance=balance;
    }

    void displayDetails() {
        // TODO: Print account holder and balance

        System.out.println(accountHolder+ " Balance : " + balance);
    }
}
public class BankAccountThisPractice {
    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount();
        SavingsAccount s2 = new SavingsAccount();

        s1.accountHolder = "Rahul";
        s1.balance=5000;
        s2.accountHolder = "Priya";
        s2.balance=12000;

        s1.displayDetails();
        s2.displayDetails();

        System.out.println("After Updating:");

        s1.updateBalance(8000);
        s2.updateBalance(15000);

        s1.displayDetails();
        s2.displayDetails();
    }
}
