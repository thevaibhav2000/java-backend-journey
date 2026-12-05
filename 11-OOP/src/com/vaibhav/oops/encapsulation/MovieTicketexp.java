package com.vaibhav.oops.encapsulation;


class MovieTicket {

    private double ticketPrice;

    MovieTicket(double ticketPrice) {

        if(ticketPrice<= 0){
            throw new IllegalArgumentException("Invalid ticket price");
        }

        this.ticketPrice = ticketPrice;
    }
    double getTicketPrice(){
        return  ticketPrice;
    }
    void setTicketPrice(double newPrice){
        if(newPrice>0){
            this.ticketPrice=newPrice;
        }else {
            throw new IllegalArgumentException("Invalid ticket price");
        }
    }

}
public class MovieTicketexp {
    public static void main(String[] args) {

        MovieTicket t1 = new MovieTicket(500);

        t1.setTicketPrice(800);

        System.out.println(t1.getTicketPrice());

        t1.setTicketPrice(-300);

        System.out.println(t1.getTicketPrice());
    }
}
