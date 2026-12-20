package BehavioralPatterns.ObserverPattern;

import java.util.ArrayList;

interface Observer {
    void update(int temp);
}

interface subject {
    void attach(Observer obs);
    void detach(Observer obs);
    void NotifyObservers();
}

class WeatherStationIn implements subject {
    private int temp;
    private final ArrayList<Observer> observerList;

    public WeatherStationIn(){
        observerList = new ArrayList<>();
    }

    public void setTemp(int temp){
        this.temp = temp;
        NotifyObservers();
    }

    @Override
    public void attach(Observer obs) {
        observerList.add(obs);
    }

    @Override
    public void detach(Observer obs) {
        observerList.remove(obs);
    }

    @Override
    public void NotifyObservers() {
        for (Observer obs : observerList) {
            obs.update(temp);
        }
    }
}
class DisplayDeviceIn implements Observer{
    private final String name;

    public DisplayDeviceIn(String name){
        this.name = name;
    }

    @Override
    public void update(int temp) {
        System.out.println("temp on " + name + "is " + temp);
    }
}

class MobileDevice implements Observer{
    private final String name;

    public MobileDevice(String name){
        this.name = name;
    }

    @Override
    public void update(int temp) {
        System.out.println("temp on Mobile device " + name + "device is " + temp);
    }
}

public class WithObserverPattern {
    public static void main(String[] args) {
        WeatherStationIn station = new WeatherStationIn();

        DisplayDeviceIn device = new DisplayDeviceIn("Sandeeps Device");
        MobileDevice mobileDevice = new MobileDevice("Sandeeps Mobile");

        station.attach(device);
        station.attach(mobileDevice);
        station.setTemp(25);

        station.detach(device);
        station.setTemp(26);
    }
}
