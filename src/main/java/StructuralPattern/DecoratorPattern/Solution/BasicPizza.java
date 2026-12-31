package StructuralPattern.DecoratorPattern.Solution;

public class BasicPizza implements Pizza{
    @Override
    public String getDiscription() {
        return "Basic Pizza";
    }

    @Override
    public double getCost() {
        return 5.0;
    }
}
