package CreationalPattern.SingletonPattern.FactoryPattern.Problem;

public class Car implements Transport{
    @Override
    public void deliver() {
        System.out.println("delivering via car");
    }
}
