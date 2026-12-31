package StructuralPattern.ProxyPattern.Problem;

public class Client {
    public static void main(String[] args) {
        Image img = new RealImage("Sandeep.png");

        img.display();
    }
}
