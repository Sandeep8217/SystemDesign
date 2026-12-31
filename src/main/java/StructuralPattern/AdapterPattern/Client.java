package StructuralPattern.AdapterPattern;

public class Client {
    public static void main(String[] args) {
        NotificationService emailService = new EmaillNotificationService();
        emailService.send("Sandeep@gmail.com" , "HelloSandeep" , "Thanks for messaging");

        NotificationService emailServieUsingSendGrid = new SendGridAdpater(new SendGridService());
        emailServieUsingSendGrid.send("Shreya@gmail.com" , "HelloShreya" , "Thanks for messaging");
    }
}
