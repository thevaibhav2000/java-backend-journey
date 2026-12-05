package com.vaibhav.oops.inheritance;



public class DeviceInheritancePractice {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone();
        s1.powerOn();
        s1.makeCall();
    }



}



class User {

    User(String username, int age) {
        System.out.println(username + " : " + age);
    }
}

class PremiumUser extends  User{

    PremiumUser(String username,int age){

        super(username,age);
        System.out.println("Premium User Created");
    }

}
