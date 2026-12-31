package StructuralPattern.DecoratorPattern.Problem;

public class CheesePizza extends BasePizza{

    @Override
    public String getDiscription() {
        return super.getDiscription() + ", Cheese";
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.0;
    }
}
