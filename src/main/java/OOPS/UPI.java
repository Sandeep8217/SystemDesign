package OOPS;

public class UPI implements PaymentMethod{
    String upiId;
    UPI(String upiId){
        this.upiId = upiId;
    }
    @Override
    public void pay() {
        System.out.println("Making payment via Upi");
    }
}
