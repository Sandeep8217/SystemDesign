package StructuralPattern.Problem;

public class SendGridService {
    public void sendEmail(String recipient , String Title , String Content){
        System.out.println("recipent is : " + recipient);
        System.out.println("title : " + Title);
        System.out.println("content : " + Content);
    }
}
