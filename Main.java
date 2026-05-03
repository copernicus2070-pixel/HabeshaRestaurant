package HabeshaRestaurant;

public class Main {
    public static void main(String[] args) {
        Dish injera = new Dish("Injera", 20);
        injera.displayInfo();

        MainDish doroWot = new MainDish("Doro Wot", 150, "Very Spicy");
        doroWot.displayInfo();

        SpecialDish kitfoMeskel = new SpecialDish("Kitfo", 200, "Medium Spicy", "Meskel Special");
        kitfoMeskel.displayInfo();

        Drink tej = new Drink("Tej", 50, "Large");
        tej.displayInfo();

        Dessert baklava = new Dessert("Baklava", 80, "Sweet");
        baklava.displayInfo();

        Dish.staticMethod();
        MainDish.staticMethod();

        RestaurantRules rules = new RestaurantRules();
        rules.showRules();
    }
}

