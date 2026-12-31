package StructuralPattern.DecoratorPattern.Solution;


public class OliveDecorator extends PizzaDecorator{

    public OliveDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDiscription() {
        return super.getDiscription() + ", Olive";
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }
}

