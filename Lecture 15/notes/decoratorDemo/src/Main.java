import component.Farmhouse;
import component.Margherita;
import component.Pizza;
import decorator.Cheese;
import decorator.Jalapeno;
import decorator.Mushroom;

public class Main {
    public static void main(String[] args) {
        // 1. Plain pizza
        Pizza order1 = new Margherita();
        printOrder(order1);

        // 2. Add a single topping
        Pizza order2 = new Cheese(new Margherita());
        printOrder(order2);

        // 3. Combine multiple toppings using nested decorators
        Pizza order3 = new Mushroom(new Cheese(new Margherita()));
        printOrder(order3);

        // 4. Reuse the same decorator for double cheese
        Pizza order4 = new Cheese(new Cheese(new Farmhouse()));
        printOrder(order4);

        // 5. Wrap an existing pizza step by step
        Pizza order5 = new Margherita();
        order5 = new Cheese(order5);
        order5 = new Mushroom(order5);
        order5 = new Jalapeno(order5);
        printOrder(order5);

        // 6. Choose toppings dynamically (simulated customer input)
        boolean wantsCheese = false;
        boolean wantsMushroom = true;
        boolean wantsJalapeno = true;

        Pizza order6 = new Farmhouse();
        if (wantsCheese) {
            order6 = new Cheese(order6);
        }
        if (wantsMushroom) {
            order6 = new Mushroom(order6);
        }
        if (wantsJalapeno) {
            order6 = new Jalapeno(order6);
        }
        printOrder(order6);
    }

    private static void printOrder(Pizza pizza) {
        System.out.println("Pizza: " + pizza.getDescription());
        System.out.println("Cost: Rs. " + pizza.getCost());
        System.out.println("----------------------------------------");
    }
}
