package BehavioralPatterns.StatePattern;

public class Car implements TransportationModeII{
    @Override
    public int calcETA() {
        System.out.println("calculating car eta");
        return 10;
    }

    @Override
    public String calcDir() {
        return "Direction for Car";
    }
}
