package OOPS;

abstract public class Card implements PaymentMethod{
    private final String userName;
    private final String cardNo;

    Card(String userName , String cardNor){
        this.userName = userName;
        this.cardNo = cardNor;
    }

    public String GetCardName(){
        return userName;
    }
    public String getCardNumber(){
        return cardNo;
    }

}
