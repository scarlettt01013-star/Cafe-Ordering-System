public class Beverage extends MenuItem {

    public Beverage(String name, double price) {
        super(name, price);
    }

    @Override
    public void displayInfo() {
        System.out.println("Beverage: " + getName()
                + " - €" + getPrice());
    }

}

