package com.vaibhav.oops;
class Products {

    String productName;
    double price;
    static void displayProducts(Products p1) {
        System.out.println(p1. productName+ " : " + p1.price);
    }
}
public class ProductExp {
    public static void main(String[] args) {

        Products p1 = new Products();
        p1.productName = "Laptop";
        p1.price =55000;

        Products.displayProducts(p1);
    }
}
