package com.vaibhav.oops;
class Parcel{
    String trackingId;
    double weight;

    static  String companyName ="SwiftShip";
    static  int totalParcel = 0;
    static double shippingRate =50;

    static {
        shippingRate += 10;
        System.out.println("Courier System Initialized");
    }
    {
        System.out.println("Parcel Object Initializing");
    }
    Parcel(String trackingId, double weight){
        this.trackingId =trackingId;
        this.weight = weight;
        totalParcel++;
        System.out.println("Parcel Registered");
    }
   void  displayDetails(){
       System.out.println(" Tracking ID of the parcel is : "+ trackingId + " and weight of parcel is : " + weight);
    }
    double calculateShippingCost(){
        return weight * shippingRate;
    }
    static void displayTotalParcels(){
        System.out.println("Company : " + companyName);
        System.out.println("Total Parcel  : " + totalParcel);
    }

}
public class CourierRegistrationPractice {

    public static void main(String[] args) {
        Parcel p1 = new Parcel("PKG101", 2.0);
        Parcel p2 = new Parcel("PKG102", 3.5);

        p1.displayDetails();
        p2.displayDetails();
        double shippingCost1 = p1.calculateShippingCost();
        double shippingCost2 = p2.calculateShippingCost();
        double totalCost = shippingCost1+shippingCost2;
        System.out.println("Shipping cost of 1 : " +  shippingCost1);
        System.out.println("Shipping cost of 2 : " + shippingCost2 );
        System.out.println("Total Shipping Cost : " + totalCost);
        Parcel.displayTotalParcels();
    }
}
