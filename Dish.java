package HabeshaRestaurant;

public class Dish {
    protected String name;
    protected double price;

    public Dish(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Dish: " + name + ", Price: " + price + " birr");
    }

    public static void staticMethod() {
        System.out.println("Static method in Dish");
    }
}
