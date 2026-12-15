import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Cafe cafe = new Cafe();
        Order order = new Order();

        System.out.println("================================");
        System.out.println("       WELCOME TO OUR CAFE");
        System.out.println("================================");

        String name;

        while (true) {
            System.out.print("Please enter your name: ");
            name = input.nextLine();

            if (name.matches("[a-zA-Z ]+") && !name.trim().isEmpty()) {
                break;
            } else {
                System.out.println("Invalid name. Please use letters only.");
            }
        }

        System.out.println("Hello " + name + "!");

        int choice = 0;

        while (choice != 6) {

            System.out.println();
            System.out.println("========== MAIN MENU ==========");
            System.out.println("1. View Menu and Add Items");
            System.out.println("2. View Current Order");
            System.out.println("3. Remove Item from Order");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.println("===============================");

            System.out.print("Please select an option: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    cafe.displayMenu();

                    int itemNumber = -1;

                    while (itemNumber != 0) {

                        System.out.print(
                                "Enter item number to add (0 to return): ");

                        if (!input.hasNextInt()) {
                            System.out.println("Please enter a number.");
                            input.nextLine();
                            continue;
                        }

                        itemNumber = input.nextInt();

                        if (itemNumber == 0) {
                            System.out.println("Returning to main menu...");
                        } else {

                            MenuItem selectedItem =
                                    cafe.getMenuItem(itemNumber);

                            if (selectedItem != null) {
                                order.addItem(selectedItem);
                            } else {
                                System.out.println("Invalid item number.");
                            }
                        }
                    }
                    break;

                case 2:
                    order.displayOrder();
                    break;

                case 3:

                    order.displayOrder();

                    if (!order.isEmpty()) {
                        System.out.print("Enter item number to remove: ");

                        if (!input.hasNextInt()) {
                            System.out.println("Please enter a number.");
                            input.nextLine();
                            break;
                        }

                        int removeNumber = input.nextInt();
                        order.removeItem(removeNumber);
                    }
                    break;

                case 4:

                    if (order.isEmpty()) {
                        System.out.println("Your order is empty.");
                    } else {

                        order.displayOrder();

                        System.out.println("Thank you for your order, "
                                + name + "!");
                        System.out.println("Payment completed!");

                        order.clearOrder();
                    }
                    break;

                case 5:
                    System.out.println("Thank you for visiting our cafe!");
                    choice = 6;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        input.close();
    }
}
