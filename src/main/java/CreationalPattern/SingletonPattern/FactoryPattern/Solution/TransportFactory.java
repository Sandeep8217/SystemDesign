package CreationalPattern.SingletonPattern.FactoryPattern.Solution;

public class TransportFactory{
    public static Transport createTransport(String type) throws IllegalAccessException {
        return switch (type.toLowerCase()) {
            case "car" -> new Car();
            case "bus" -> new Bus();
            case "train" -> new Train();
            default -> throw new IllegalAccessException("unspported transport type");
        };
    }
}
