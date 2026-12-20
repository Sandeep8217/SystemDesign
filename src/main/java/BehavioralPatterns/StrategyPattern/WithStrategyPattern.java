package BehavioralPatterns.StrategyPattern;

interface PaymentStrategy{
    void ProcessPayment();
}
class PaymentProcessII {

    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void pay(){
        strategy.ProcessPayment();
    }
}
class CreditCard implements PaymentStrategy{

    @Override
    public void ProcessPayment() {
        System.out.println("Making Payment via Creedit card");
    }
}
class DebitCard implements PaymentStrategy{

    @Override
    public void ProcessPayment() {
        System.out.println("Making Payment via Debit Card");
    }
}
class UPI implements PaymentStrategy{

    @Override
    public void ProcessPayment() {
        System.out.println("Making Payment via UPI");
    }
}
public class WithStrategyPattern {
    public static void main(String[] args) {
        PaymentProcessII paymentProcessII = new PaymentProcessII();
        paymentProcessII.setPaymentStrategy(new CreditCard());
        paymentProcessII.pay();

        paymentProcessII.setPaymentStrategy(new DebitCard());
        paymentProcessII.pay();

        paymentProcessII.setPaymentStrategy(new UPI());
        paymentProcessII.pay();
    }
}
