package com.vaibhav.oops.interfaceDemo;


@FunctionalInterface
interface MessageNotification {
    void send(String message);
}



public class functionalInterfaceDemo {
    public static void main(String[] args) {

        MessageNotification n1 = System.out::println;

        n1.send("Payment successful");
    }
}
