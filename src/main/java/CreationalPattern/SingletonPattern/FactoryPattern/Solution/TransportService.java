package CreationalPattern.SingletonPattern.FactoryPattern.Solution;

public class TransportService {
    public static void main(String[] args) throws IllegalAccessException {
        Transport vehicle = TransportFactory.createTransport("car");

        vehicle.deliver();

    }
}
