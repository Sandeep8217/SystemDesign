package SOLIDPrinciples.DIP.BadCode;

public class SMSNotification {
    public void sendSMS(String message){
        System.out.println("Notifying via SMS : " + message);
    }
}
