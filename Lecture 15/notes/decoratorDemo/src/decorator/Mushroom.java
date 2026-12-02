package decorator;

import component.Pizza;

public class Mushroom extends ToppingDecorator {
    public Mushroom(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Mushroom";
    }

    @Override
    public int getCost() {
        return super.getCost() + 40;
    }
}
