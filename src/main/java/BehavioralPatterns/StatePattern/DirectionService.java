package BehavioralPatterns.StatePattern;
enum TransportationMode{
    Walking , Cycling , Train , Car;
}
public class DirectionService {
    private TransportationMode mode;

    public DirectionService(TransportationMode mode){
        this.mode = mode;
    }
    public void setMode(TransportationMode mode){
        this.mode = mode;
    }
    public int getETA(){
        switch(mode){
            case Walking :
                System.out.println("calc ETA for walking");
                return 10;
            case Cycling:
                System.out.println("calc ETA for Cycling");
                return 8;
            case Car :
                System.out.println("calc ETA for car");
                return 5;
            case Train:
                System.out.println("calc ETA for walking");
                return 10;
            default:
                throw new IllegalArgumentException("Unknown Mode");
        }
    }
    public String getDir(){
        switch(mode){
            case Walking:
                return "Directions for walking: Head north for 500 meters.";
            case Cycling:
                return "Directions for cycling: Take the bike lane on Elm Street.";
            case Car:
                return "Directions for driving: Use highway 50 towards downtown.";
            case Train:
                return "Directions for train: Board the Red Line at Central Station.";
            default:
                return "No directions available for the selected mode.";
        }
    }
}
