package SOLIDPrinciples.DIP.BadCode;

public class EmailNotification {
    public void sendEmail(String message){
        System.out.println("Notifying via email " + message);
    }
}
