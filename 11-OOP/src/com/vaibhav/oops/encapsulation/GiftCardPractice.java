package com.vaibhav.oops.encapsulation;
class GiftCard {
    private String ownerName;
    private double balance;

    GiftCard(String name, double newBalance){
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid Name");

        }else{
            this.ownerName = name;
        }
        if(newBalance>0){
            this.balance = newBalance;
        }else{
            throw new IllegalArgumentException("Invalid price");
        }
    }

     String getOwnerName(){
        return ownerName;
    }
    double getBalance(){
        return balance;
    }
    void addMoney(double amount){

        if(amount>0){
            balance = balance+amount;
        }else{
            throw  new IllegalArgumentException("Invalid balance");
        }
    }

    void spendMoney(double amount){
        if(amount > 0 && amount <= balance){
            balance = balance-amount;
        }else{
            throw  new IllegalArgumentException("Insufficient Balance");

        }
    }
}
public class GiftCardPractice {
    public static void main(String[] args) {
        GiftCard card = new GiftCard("Rahul", 5000);
        card.addMoney(2000);
        card.spendMoney(1500);
        System.out.println(card.getBalance());

    }
}
