package StructuralPattern.ProxyPattern.Solution;

public class Client {
    public static void main(String[] args) {
        Image img = new ProxyImage("Sandeep.png");
        Image img1 = new ProxyImage("Sandeep.png");
        img.display();
        img.display();
    }
}
