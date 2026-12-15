import java.util.ArrayList;

public class Order {

    private ArrayList<MenuItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.getName() + " added to your order!");
    }

    public void removeItem(int itemNumber) {

        if (itemNumber >= 1 && itemNumber <= items.size()) {

            MenuItem removedItem = items.remove(itemNumber - 1);

            System.out.println(removedItem.getName()
                    + " removed from your order.");

        } else {
            System.out.println("Invalid item number.");
        }
    }

    public void displayOrder() {

        if (items.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        System.out.println("========== YOUR ORDER ==========");

        for (int i = 0; i < items.size(); i++) {

            MenuItem item = items.get(i);

            System.out.println((i + 1) + ". "
                    + item.getName() + " - €" + item.getPrice());
        }

        System.out.println("Total: €" + calculateTotal());
        System.out.println("================================");
    }

    public double calculateTotal() {

        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clearOrder() {
        items.clear();
    }
}

