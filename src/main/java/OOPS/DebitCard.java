package OOPS;

public class DebitCard extends Card{
    DebitCard(String userName, String cardNor) {
        super(userName, cardNor);
    }

    @Override
    public void pay() {
        System.out.println("Making payment via DebitCard");
    }
}
