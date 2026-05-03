package HabeshaRestaurant;

public class Dessert extends Dish {
    private String sweetnessLevel;

    public Dessert(String name, double price, String sweetnessLevel) {
        super(name, price);
        this.sweetnessLevel = sweetnessLevel;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sweetness Level: " + sweetnessLevel);
    }
}
