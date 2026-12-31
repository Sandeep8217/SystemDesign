package StructuralPattern.AdapterPattern;

public class EmaillNotificationService implements NotificationService{
    @Override
    public void send(String to, String Message, String body) {
        System.out.println("Sending email to :" + to);
        System.out.println("Message : " + Message);
        System.out.println("body : " + body);
    }
}
