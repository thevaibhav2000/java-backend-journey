package com.vaibhav.method;

import java.util.Scanner;

public class ShoppingBillCalculator {

    static double calculateSubtotal( double price , int quantity ) {

       double subtotal = price*quantity;

        return subtotal;
    }
    static double calculateDiscount(double subtotal) {

        if (subtotal < 5000) {
            return 0.0;

        } else if (subtotal < 10000) {
            double discount = subtotal * 0.10;
            return discount;

        } else {
            double discount = subtotal * 0.20;
            return discount;
        }
    }
    static double calculateFinalAmount(double subtotal, double discount) {

        double finalAmount = subtotal - discount;

        return finalAmount;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the price here : ");
         double price  = sc.nextDouble();
        System.out.print("Enter the Quantity  here : ");
        int quantity = sc.nextInt();
        double subtotal = calculateSubtotal(price,quantity);
        double discount = calculateDiscount(subtotal);
        double finalAmount = calculateFinalAmount(subtotal,discount);
        System.out.println("Subtotal  Amount is  : "+ subtotal);
        System.out.println("Discount  Amount is  : "+ discount);
        System.out.println("Final Payable Amount is  : "+ finalAmount);

        sc.close();
    }
}
