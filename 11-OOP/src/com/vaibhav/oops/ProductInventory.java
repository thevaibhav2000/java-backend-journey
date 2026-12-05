package com.vaibhav.oops;
class Product{

    String productName;
    double price;
    int quantity;

    static String storeName = "Amazon";

    Product( String productName,double price,int quantity){
        this.productName =productName;
        this.price = price;
        this.quantity = quantity;
    }
void displayDetails(){
    System.out.println("Product Name is : " + productName + " and the price is : " + price + " and the quanity is  : "+ quantity );
}
static void displayStoreName(){
    System.out.println("Store name is : "+ storeName);
}

    double  calculateTotalValue(){
        return price *quantity;
}
}
public class ProductInventory {
    public static void main(String[] args) {
        Product p1 = new Product("Laptop",42000,5);
        Product p2 = new Product("Mouse",500,5);
        Product.displayStoreName();
        p1.displayDetails();

        double laptopValue =p1.calculateTotalValue();
        System.out.println("Total Value is : "+  laptopValue );
        p2.displayDetails();
        double mouseValue =p2.calculateTotalValue();
        System.out.println("Total Value is : "+ mouseValue);

        double Value = laptopValue+mouseValue;

        System.out.println("Total value of the laptop and mouse is : " + Value);



    }
}
