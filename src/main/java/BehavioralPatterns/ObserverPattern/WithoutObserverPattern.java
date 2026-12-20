package BehavioralPatterns.ObserverPattern;
class DisplayDevice{
    public void showTemp(int temp){
        System.out.println("temp is : " + temp + " celsius");
    }
}
class WeatherStation{
    private int temperature;
    private final DisplayDevice displayDevice;

    WeatherStation(DisplayDevice displayDevice) {
        this.displayDevice = displayDevice;
    }
    public void SetTemp(int temp){
        this.temperature = temp;
        NotifyDevice();
    }
    public void NotifyDevice(){
        displayDevice.showTemp(temperature);
    }
}
public class WithoutObserverPattern {
    public static void main(String[] args) {
        DisplayDevice device = new DisplayDevice();
        WeatherStation station = new WeatherStation(device);

        station.SetTemp(27);
        station.SetTemp(29);
    }
}
