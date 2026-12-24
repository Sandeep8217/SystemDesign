package CreationalPattern.SingletonPattern.FactoryPattern.Problem;

public class TransportService {
    public static void main(String[] args) {
        Transport car = new Car();
        Transport bus = new Bus();

        car.deliver();
        bus.deliver();

    }
}
