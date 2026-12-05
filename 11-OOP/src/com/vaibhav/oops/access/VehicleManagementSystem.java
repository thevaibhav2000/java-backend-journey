package com.vaibhav.oops.access;


interface GPSNavigation{
    void navigate();
};
interface AutonomousDriving{
    void autoDrive();
};
abstract class  Vehicle {
    private final int registrationNumber;
    private final String brand;
    Vehicle(int registrationNumber,String brand){
        this.brand=brand;
        this.registrationNumber=registrationNumber;
    }

   abstract void startEngine();

    void showDetails(){
        System.out.println("Registration Number: "+ registrationNumber);
        System.out.println("Brand: "+ brand);
    }
}
class Bike extends  Vehicle{
    Bike(int registrationNumber, String brand) {
        super(registrationNumber, brand);
    }

    @Override
     void startEngine(){
        System.out.println("Bike Engine started");
    }

}

class  car extends  Vehicle implements GPSNavigation{

    car(int registrationNumber, String brand) {
        super(registrationNumber, brand);
    }

    @Override
    void startEngine() {
        System.out.println("Car engine started");
    }

    @Override
    public void navigate() {
        System.out.println("GPS navigation started");
    }
}
class  SmartCar extends Vehicle implements AutonomousDriving,GPSNavigation{

    SmartCar(int registrationNumber, String brand) {
        super(registrationNumber, brand);
    }



    @Override
    void startEngine() {
        System.out.println("SmartCar engine started");
    }
    @Override
    public void navigate() {
        System.out.println("GPS navigation started");
    }
    @Override
    public void autoDrive() {
        System.out.println("Autonomous driving started");
    }

}

class VehicleService {

    void startVehicle(Vehicle v) {
        v.showDetails();
        v.startEngine();

    }

    void startNavigation(GPSNavigation gps) {
        gps.navigate();
    }
    void autoDrive(AutonomousDriving ad) {
        ad.autoDrive();
    }
}

public class VehicleManagementSystem {
    public static void main(String[] args) {
        VehicleService v1 = new VehicleService();
        Bike b1 = new Bike(101, "Royal Enfield ");
        car c1 = new car(102, "Hyundai");
        SmartCar s1 = new SmartCar(103, "Tesla");
        v1.startVehicle(b1);


        v1.startVehicle(c1);
        v1.startNavigation(c1);


        v1.startVehicle(s1);
        v1.startNavigation(s1);
        v1.autoDrive(s1);
    }
}
