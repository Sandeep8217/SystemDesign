package BehavioralPatterns.StatePattern;

public class WithoutStatePattern {
    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(TransportationMode.Train);

        directionService.setMode(TransportationMode.Walking);
        System.out.println(directionService.getDir());
        directionService.getETA();

        directionService.setMode(TransportationMode.Cycling);
        System.out.println(directionService.getDir());
        directionService.getETA();
    }
}
