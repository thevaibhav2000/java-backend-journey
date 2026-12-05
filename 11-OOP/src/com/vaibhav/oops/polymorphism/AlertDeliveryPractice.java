package com.vaibhav.oops.polymorphism;
class  Alert{
    private  String recipient;
     Alert(String recipient){
         this.recipient= recipient;
     }

     public String getRecipient( ){
         return  recipient;
     }

    void send() {
        System.out.println("General alert sent");
    }

}

class  EmailAlert extends  Alert{
    EmailAlert(String recipient) {
        super(recipient);
    }
    @Override
    void send() {
        System.out.println("Email alert sent");
    }
}
class  SMSAlert extends  Alert{
    SMSAlert(String recipient) {
        super(recipient);
    }
    @Override
    void send() {
        System.out.println("SMS alert sent");
    }
}


public class AlertDeliveryPractice {

    static void deliver(Alert alert) {
        alert.send();
    }

    public static void main(String[] args) {

//        EmailAlert email = new EmailAlert("Rahul");

//        deliver(email);
//        deliver(new SMSAlert("Amit"));

        Alert[] alerts = {
                new EmailAlert("Rahul"),
                new SMSAlert("Amit")
        };
        for (Alert alert : alerts) {
            deliver(alert);
        }
    }
}
