
package com.vaibhav.oops.downcasting;

class Alert {

    private String recipientName;

    Alert(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    void send() {
        System.out.println("General alert sent successfully");
    }
}

class EmailAlert extends Alert {

    EmailAlert(String recipientName) {
        super(recipientName);
    }

    @Override
    void send() {
        System.out.println("Email alert sent successfully");
    }

    void attachFile() {
        System.out.println("File attached");
    }
}

class SMSAlert extends Alert {

    SMSAlert(String recipientName) {
        super(recipientName);
    }

    @Override
    void send() {
        System.out.println("SMS alert sent successfully");
    }
}

public class SafeDowncastingPractice {

    static void processAttachment(Alert alert) {

        if (alert instanceof EmailAlert) {

            EmailAlert email = (EmailAlert) alert;
            email.attachFile();

        } else {

            System.out.println("Attachment is not supported");
        }
    }

    public static void main(String[] args) {

        Alert a2 = new EmailAlert("Arav");
        Alert a3 = new SMSAlert("Amit");

        processAttachment(a2);
        processAttachment(a3);
    }
}
