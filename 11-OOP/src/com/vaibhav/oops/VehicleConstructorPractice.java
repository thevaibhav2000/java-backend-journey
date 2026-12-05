
package com.vaibhav.oops;

class Vehicle {

    String brand = "Unknown";
    int registrationFee = 1000;
    {
        registrationFee =registrationFee+500;
        System.out.println("Initialization Block");
    }
    Vehicle() {
        this("Unknown");
        System.out.println("No-Argument Constructor");
    }

    Vehicle(String vehicleBrand) {
        brand = vehicleBrand;
        System.out.println("Parameterized Constructor");
    }
    void displayDetails() {
        System.out.println(brand + " : "+ registrationFee);

    }
}

public class VehicleConstructorPractice {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle();
        Vehicle v2 = new Vehicle("Tata");

       v1.displayDetails();
       v2.displayDetails();
    }
}
