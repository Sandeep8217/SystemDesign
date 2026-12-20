package BehavioralPatterns.ObserverPattern;

import java.util.ArrayList;
import java.util.Scanner;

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

class PatternPrinting{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 3 || n % 2 == 0) {
            System.out.println("Invalid input");
            return;
        }

        int mid = n / 2;
        int width = 3 * n - 2;

        // Upper portion
        for (int i = 0; i < n + 2; i++) {

            for (int j = 0; j < mid; j++) {
                System.out.print("  ");
            }

            for (int j = 0; j < width; j++) {

                if (j == 0 || j == width - 1 ||
                        (i == 0 && (j < n || j >= 2 * n - 2)) ||
                        (i < n && (j == n - 1 || j == 2 * n - 2)) ||
                        (i == n - 1 && j >= n - 1 && j <= 2 * n - 2)) {

                    System.out.print("e ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // Lower star pyramids
        for (int i = 0; i <= mid; i++) {
            for (int j = 0; j < width + 2 * mid; j++) {

                if (Math.abs(j - mid) <= i ||
                        Math.abs(j - (width - 1 + mid)) <= i) {

                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
