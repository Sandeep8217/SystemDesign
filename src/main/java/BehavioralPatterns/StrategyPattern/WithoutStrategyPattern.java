package BehavioralPatterns.StrategyPattern;

class PaymentService{



    public void ProccessPayment(String type){
        if(type.equals("Credit Card")){
            System.out.println("Making payment via Credit card");
        }
        else if(type.equals("Debit Card")){
            System.out.println("Making payment via Debit card");
        }
        else if(type.equals("UPI")){
            System.out.println("Making payment via UPI");
        } else {
            System.out.println("unsported Payment Service");
        }
    }
}
public class WithoutStrategyPattern {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.ProccessPayment("Credit Card");
        paymentService.ProccessPayment("Debit Card");
        paymentService.ProccessPayment("UPI");
        paymentService.ProccessPayment("Credit card");
    }
}
