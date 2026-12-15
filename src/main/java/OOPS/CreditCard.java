package OOPS;

public class CreditCard extends Card{
    CreditCard(String userName, String cardNor) {
        super(userName, cardNor);
    }

    @Override
    public void pay() {
        System.out.println("Making payment via Credit card");
    }
}
