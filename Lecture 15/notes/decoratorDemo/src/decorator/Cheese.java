package decorator;

import component.Pizza;

public class Cheese extends ToppingDecorator {

    public Cheese(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Extra Cheese";
    }

    @Override
    public int getCost() {
        return super.getCost() + 50;
    }
}
