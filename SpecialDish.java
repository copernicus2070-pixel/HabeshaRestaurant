package HabeshaRestaurant;

public class SpecialDish extends MainDish {
    private String holidaySpecial;

    public SpecialDish(String name, double price, String spiceLevel, String holidaySpecial) {
        super(name, price, spiceLevel);
        this.holidaySpecial = holidaySpecial;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Holiday Special: " + holidaySpecial);
    }
}
