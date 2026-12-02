package decorator;


import component.Pizza;

public class Jalapeno extends ToppingDecorator {
    public Jalapeno(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Jalapeño";
    }

    @Override
    public int getCost() {
        return super.getCost() + 30;
    }
}
