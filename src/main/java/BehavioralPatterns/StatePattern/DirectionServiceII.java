package BehavioralPatterns.StatePattern;

public class DirectionServiceII {
    public TransportationModeII mode;

    public DirectionServiceII(TransportationModeII mode){
        this.mode = mode;
    }
    public void setMode(TransportationModeII mode){
        this.mode = mode;
    }

    public int getETA(){
        return mode.calcETA();
    }
    public String getDir(){
        return mode.calcDir();
    }

}
