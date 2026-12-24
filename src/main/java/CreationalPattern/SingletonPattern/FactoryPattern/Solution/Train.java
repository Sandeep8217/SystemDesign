package CreationalPattern.SingletonPattern.FactoryPattern.Solution;

public class Train implements Transport{
    @Override
    public void deliver() {
        System.out.println("delivering via train");
    }
}
