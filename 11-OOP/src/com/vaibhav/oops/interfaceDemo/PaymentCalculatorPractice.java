package com.vaibhav.oops.interfaceDemo;

@FunctionalInterface
interface PaymentCalculator{
    double calculate(double amount);
}

class  PaymentService{
    double processPayment(double amount, PaymentCalculator calculator){
        return calculator.calculate(amount);
    }
}
public class PaymentCalculatorPractice {
    public static void main(String[] args) {
        PaymentCalculator regularPayment   =(amount) ->{
         return  amount;
        };

        PaymentCalculator discountPayment =(amount )-> {
            return amount - amount*((double) 10 /100);
        };
        PaymentCalculator gstPayment =(amount )-> {
            return amount + amount*((double) 18 /100);
        };
        PaymentService service = new PaymentService();
        System.out.println("Regular Payment: " + service.processPayment(1000, regularPayment));
        System.out.println("Discount Payment: " + service.processPayment(1000, discountPayment));
        System.out.println("GST  Payment: " + service.processPayment(1000, gstPayment));

    }

}
