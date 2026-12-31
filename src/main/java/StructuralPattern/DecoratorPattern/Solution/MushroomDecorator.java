package StructuralPattern.DecoratorPattern.Solution;


public class MushroomDecorator extends PizzaDecorator{

    public MushroomDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDiscription() {
        return super.getDiscription() + ", Mushroom";
    }

    @Override
    public double getCost() {
        return super.getCost() + 2.0;
    }
}

