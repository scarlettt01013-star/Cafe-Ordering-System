public class Food extends MenuItem {

    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public void displayInfo() {
        System.out.println("Food: " + getName()
                + " - €" + getPrice());
    }

}
