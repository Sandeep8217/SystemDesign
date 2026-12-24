package CreationalPattern.SingletonPattern.FactoryPattern.Solution;

public class Car implements Transport {
    @Override
    public void deliver() {
        System.out.println("delivering via car");
    }
}
