import java.util.ArrayList;

public class Cafe {

    private ArrayList<MenuItem> menu;

    public Cafe() {
        menu = new ArrayList<>();

        menu.add(new Food("Cheeseburger", 8.50));
        menu.add(new Food("Pizza", 10.00));
        menu.add(new Food("Sandwich", 6.50));

        menu.add(new Beverage("Coffee", 3.00));
        menu.add(new Beverage("Tea", 2.50));
        menu.add(new Beverage("Orange Juice", 4.00));
    }

    public void displayMenu() {

        System.out.println();
        System.out.println("========== CAFE MENU ==========");

        for (int i = 0; i < menu.size(); i++) {
            System.out.print((i + 1) + ". ");
            menu.get(i).displayInfo();
        }

        System.out.println("===============================");
    }

    public MenuItem getMenuItem(int itemNumber) {

        if (itemNumber >= 1 && itemNumber <= menu.size()) {
            return menu.get(itemNumber - 1);
        }

        return null;
    }

    public int getMenuSize() {
        return menu.size();
    }
}
