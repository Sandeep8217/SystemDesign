package CreationalPattern.BuilderDesignPattern.Problem;

public class WIthoutBuilderPattern {
    public static void main(String[] args) {
        House house = new House("concrete","Strong","topRoof" , true , true , false);
        System.out.println(house);
    }
}
