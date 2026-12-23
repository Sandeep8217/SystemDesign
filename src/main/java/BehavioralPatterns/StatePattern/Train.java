package BehavioralPatterns.StatePattern;

public class Train implements TransportationModeII{
    @Override
    public int calcETA() {
        System.out.println("calculating eta for train");
        return 6;
    }

    @Override
    public String calcDir() {
        return "Direction for Train";
    }
}
