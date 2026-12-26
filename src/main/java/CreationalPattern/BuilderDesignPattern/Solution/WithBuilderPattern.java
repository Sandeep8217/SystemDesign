package CreationalPattern.BuilderDesignPattern.Solution;

public class WithBuilderPattern {
    public static void main(String[] args) {
        House house = new House.HouseBuilder("concrete","Strong","topRoof")
                .setGarden(true)
                .setGarage(false)
                .setSwimmingPool(true)
                .build();
        System.out.println(house);
    }
}
