package com.vaibhav.oops.interfaceDemo;
interface Notification{
    void send();
}

class EmailNotification implements  Notification{
    @Override
    public void send(){
        System.out.println("Email notification send successfully");
    }
}
class SMSNotification implements  Notification{
    @Override
    public void send(){
        System.out.println("SMS notification send successfully");
    }
}
class WhatsAppNotification implements  Notification{
    @Override
    public void send(){
        System.out.println("WhatsApp notification send succesfully");
    }
}
class TelegramNotification implements  Notification{
    @Override
    public void send(){
        System.out.println("Telegram notification send successfully");
    }
}
class NotificationService {
    void deliver(Notification notification) {
        notification.send();
    }

}
public class NotificationDeliverySystem {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.deliver(new EmailNotification());
        service.deliver(new SMSNotification());
        service.deliver(new WhatsAppNotification());
        service.deliver(new TelegramNotification());

    }
}
