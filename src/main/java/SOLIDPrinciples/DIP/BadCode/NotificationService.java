package SOLIDPrinciples.DIP.BadCode;

public class NotificationService {

    private final EmailNotification emailNotification;
    private final SMSNotification smsNotification;

    public NotificationService(){
        this.emailNotification = new EmailNotification();
        this.smsNotification = new SMSNotification();
    }

    public void notifyByEmail(String msg){
        emailNotification.sendEmail(msg);
    }

    public void notifyBySMS(String msg){
        smsNotification.sendSMS(msg);
    }

}
