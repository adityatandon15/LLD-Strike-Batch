package component;

public class Farmhouse implements Pizza {
    @Override
    public String getDescription() {
        return "Farmhouse Pizza";
    }

    @Override
    public int getCost() {
        return 300;
    }
}
