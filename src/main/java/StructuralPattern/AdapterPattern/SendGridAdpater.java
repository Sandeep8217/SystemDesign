package StructuralPattern.AdapterPattern;

public class SendGridAdpater implements NotificationService{
    private SendGridService sendGridService;

    public SendGridAdpater(SendGridService sendGridService){
        this.sendGridService = sendGridService;
    }

    @Override
    public void send(String to, String Message, String body) {
        sendGridService.sendEmail(to , Message , body);
    }
}
