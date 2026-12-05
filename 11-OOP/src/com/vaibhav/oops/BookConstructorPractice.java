package com.vaibhav.oops;
class Book{
    String title;
    int price;

    Book(String bookName){
        title = bookName;
    }

    Book(String bookName, int amount){
        title = bookName;
        price= amount;
    }

    void displayDetails(){
        System.out.println(title + " : " + price);
    }
}
public class BookConstructorPractice {
    public static void main(String[] args) {
        Book b1 = new Book("Core Java");
        Book b2 = new Book("SpringBoot",799);

        b1.displayDetails();
        b2.displayDetails();
    }
}
