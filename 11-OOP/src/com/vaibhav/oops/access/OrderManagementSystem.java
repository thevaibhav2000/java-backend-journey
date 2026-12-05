package com.vaibhav.oops.access;

interface Trackable{
    void track();
}
abstract class Order{
    private  final int orderId;
    private   double amount;

    static  int orderCount =0;
    Order(int orderId,double amount){
        this.orderId=orderId;
        this.amount=amount;
        orderCount++;
    }

public int getOrderId(){
        return  orderId;
}

    public double getAmount() {
        return amount;
    }

    public void updateAmount(double newAmount) {
        if (newAmount > 0) {
            amount = newAmount;
        } else {
            System.out.println("Invalid Amount");
        }
    }
    public void  showDetails(){
        System.out.println("Order ID: " + orderId);
        System.out.println("Amount : " + amount);
    }

    abstract void processOrder();
}


class OnlineOrder extends  Order implements  Trackable{

    OnlineOrder(int orderId, double amount) {
        super(orderId, amount);
    }

    @Override
    void processOrder() {
        System.out.println("Online order processed");
    }


    @Override
    public void track() {
        System.out.println("Tracking online order");
    }


}

class StoreOrder extends Order{
    StoreOrder(int orderId, double amount) {
        super(orderId, amount);
    }

    @Override
    void processOrder() {
        System.out.println("Store order processed");
    }
}

class OrderService {


    void process(Order order) {
        order.showDetails();
       order.processOrder();

    }

    void trackOrder(Trackable trackable) {
      trackable.track();
    }

    void updateOrderAmount(Order order, double newAmount) {
       order.updateAmount(newAmount);
    }
}

public class OrderManagementSystem{
    public static void main(String[] args) {
        OrderService order = new OrderService();
      OnlineOrder o1 = new OnlineOrder(101,8776);
      StoreOrder s1 = new StoreOrder(211,9878);

      order.process(o1);
      order.trackOrder(o1);

      order.process(s1);
        order.updateOrderAmount(o1, 1500);

        order.updateOrderAmount(o1, -500);

        System.out.println("Updated Online Order Amount: "
                + o1.getAmount());

        System.out.println("Total Orders Created: "
                + Order.orderCount);
    }
}
