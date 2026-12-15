package OOPS;

public class Client {
    public static void main(String[] args) {
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod("SandeepKarenDC" , new DebitCard("Sandeep Karen" , "1234"));
        ps.addPaymentMethod("SandeepKarenCC" , new CreditCard("Sandeep Karen" , "5678"));
        ps.addPaymentMethod("Sandeep UPI" , new UPI("8217"));
        ps.addPaymentMethod("Sandeep Wallet" , new Wallet());

        ps.makePayment("SandeepKarenDC");
        ps.makePayment("Sandeep UPI");
        ps.makePayment("Sandeep Wallet");
    }
}
