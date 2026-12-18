package SOLIDPrinciples.DIP.GoodCode;

public class Main {
    public static void main(String[] args) {

        NotificationService emailNotification = new NotificationService((new EmailService()));
        emailNotification.notify("Your Order has been Shipped");

        NotificationService smsNotification = new NotificationService(new SMSService());
        smsNotification.notify("OTP is : 1234");
    }
}
