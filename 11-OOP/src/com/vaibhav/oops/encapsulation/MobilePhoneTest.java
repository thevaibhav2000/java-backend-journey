package com.vaibhav.oops.encapsulation;
 class MobilePhone {

    private String model;
    private double price;

    MobilePhone(String model, double price) {
        this.model = model;
        this.price = price;
    }
    String getModel(){
        return  model;
    }

    double getPrice(){
        return  price;
    }
    void setModel(String newModel){
        if (newModel != null && !newModel.isEmpty() ){
            this.model = newModel;
        }else{
            System.out.println("Invalid input");
        }
    }

    void setPrice(double Price){
        if ( Price> 0){
            this.price  = Price;
        }else{
            System.out.println("Invalid price");
        }
    }

}


public class MobilePhoneTest {
    public static void main(String[] args) {
        MobilePhone m1 = new MobilePhone("Samsung",45000);
        System.out.println( m1.getModel());
        System.out.println(m1.getPrice());
        m1.setModel("iphone");
        m1.setPrice(65000);
        m1.setModel("");
        m1.setPrice(-5000);
        System.out.println(m1.getModel());
        System.out.println(m1.getPrice());

    }
}
