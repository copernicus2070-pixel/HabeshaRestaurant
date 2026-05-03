package HabeshaRestaurant;

public class MainDish extends Dish {
    private String spiceLevel;

    public MainDish(String name, double price, String spiceLevel) {
        super(name, price);
        this.spiceLevel = spiceLevel;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Spice Level: " + spiceLevel);
    }

    public static void staticMethod() {
        System.out.println("Static method in MainDish");
    }
}
