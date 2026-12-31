package StructuralPattern.DecoratorPattern.Solution;

public class CheeseDecorator extends PizzaDecorator{

    public CheeseDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDiscription() {
        return super.getDiscription() + ", Cheese";
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.0;
    }
}
