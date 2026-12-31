package StructuralPattern.DecoratorPattern.Problem;

public class BasePizza implements Pizza{
    @Override
    public String getDiscription() {
        return "BasePizza";
    }

    @Override
    public double getCost() {
        return 5.0;
    }
}
