package BehavioralPatterns.StatePattern;

public class WithStatePattern {
    public static void main(String[] args) {
        DirectionServiceII directionServiceII = new DirectionServiceII(new Train());

//        directionServiceII.setMode(new Car());
        System.out.println(directionServiceII.getDir());
        directionServiceII.getETA();
    }
}
