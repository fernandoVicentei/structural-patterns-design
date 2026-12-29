package decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoffeeDecoratorTest {

    @Test
    void shouldCreateSimpleCoffee() {
        Coffee coffee = new SimpleCoffee();

        assertEquals("Simple Coffee", coffee.getDescription());
        assertEquals(2.00, coffee.getCost(), 0.001);
    }

    @Test
    void shouldAddMilkToCoffee() {
        Coffee coffee = new SimpleCoffee();

        coffee = new MilkDecorator(coffee);

        assertEquals("Simple Coffee + Milk", coffee.getDescription());
        assertEquals(2.50, coffee.getCost(), 0.001);
    }

    @Test
    void shouldAddChocolateToCoffee() {
        Coffee coffee = new SimpleCoffee();

        coffee = new ChocolateDecorator(coffee);

        assertEquals("Simple Coffee + Chocolate", coffee.getDescription());
        assertEquals(2.70, coffee.getCost(), 0.001);
    }

    @Test
    void shouldCombineMilkAndChocolate() {
        Coffee coffee = new SimpleCoffee();

        coffee = new MilkDecorator(coffee);
        coffee = new ChocolateDecorator(coffee);

        assertEquals(
                "Simple Coffee + Milk + Chocolate",
                coffee.getDescription()
        );

        assertEquals(3.20, coffee.getCost(), 0.001);
    }

    @Test
    void shouldPreserveIngredientsWhenChangingDecoratorOrder() {
        Coffee coffee = new SimpleCoffee();

        coffee = new ChocolateDecorator(coffee);
        coffee = new MilkDecorator(coffee);

        assertEquals(
                "Simple Coffee + Chocolate + Milk",
                coffee.getDescription()
        );

        assertEquals(3.20, coffee.getCost(), 0.001);
    }
}