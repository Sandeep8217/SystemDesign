package StructuralPattern.DecoratorPattern.Problem;

public class PizzaApp {
    public static void main(String[] args) {
        Pizza pizza = new BasePizza();
        System.out.println(pizza.getDiscription());
        System.out.println(pizza.getCost());

        Pizza Cheesepizza = new CheesePizza();
        System.out.println(Cheesepizza.getDiscription());
        System.out.println(Cheesepizza.getCost());

        Pizza OliveCheesepizza = new CheeseOlivePizza();
        System.out.println(OliveCheesepizza.getDiscription());
        System.out.println(OliveCheesepizza.getCost());
    }
}
