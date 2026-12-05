package com.vaibhav.oops.inheritance;

public class ElectronicDevice {

    void powerOn(){
        System.out.println("Device powered on");
    }
}


class Smartphone extends ElectronicDevice{


    void makeCall(){
        System.out.println("Calling...");
    }
}