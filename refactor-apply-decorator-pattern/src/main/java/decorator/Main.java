package decorator;

public class Main {

    public static void main(String[] args) {

        Coffee simpleCoffee = new SimpleCoffee();

        simpleCoffee = new MilkDecorator(simpleCoffee);

        simpleCoffee= new ChocolateDecorator(simpleCoffee);

        System.out.println("Descripción: " + simpleCoffee.getDescription());
        System.out.println("Coste: $" + simpleCoffee.getCost());
    }
}