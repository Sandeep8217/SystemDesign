package StructuralPattern.DecoratorPattern.Solution;

abstract class PizzaDecorator implements Pizza{

    protected Pizza DecoratedPizza;

    public PizzaDecorator(Pizza pizza){
        this.DecoratedPizza = pizza;
    }

    @Override
    public String getDiscription() {
        return DecoratedPizza.getDiscription();
    }

    @Override
    public double getCost() {
        return DecoratedPizza.getCost();
    }
}
