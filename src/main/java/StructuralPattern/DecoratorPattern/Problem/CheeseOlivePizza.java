package StructuralPattern.DecoratorPattern.Problem;

public class CheeseOlivePizza extends CheesePizza{

    @Override
    public String getDiscription() {
        return super.getDiscription() + ", Olive";
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }
}
