package com.vaibhav.oops.Abstraction;
abstract  class Payment{
    private String transactionId;
    Payment(String transactionId){
        this.transactionId=transactionId;
    }
    public String getTransactionId() {
        return transactionId;
    }
    abstract void processPayment();
}

class UPIPayment extends Payment{

    UPIPayment(String transactionId) {
        super(transactionId);
    }

    @Override
    void processPayment() {
        System.out.println("UPI payment processed");
    }
}
public class PaymentAbstractionPractice {
    public static void main(String[] args) {
        Payment p1 = new UPIPayment("txn0987");
        System.out.println(p1.getTransactionId());
        p1.processPayment();
    }

}
