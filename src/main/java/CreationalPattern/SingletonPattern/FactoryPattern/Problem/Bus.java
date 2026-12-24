package CreationalPattern.SingletonPattern.FactoryPattern.Problem;

public class Bus implements Transport{
    @Override
    public void deliver() {
        System.out.println("delivering via bus");
    }
}