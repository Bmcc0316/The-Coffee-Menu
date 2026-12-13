import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CoffeeShop {

    public static void displayMenu() {
        System.out.println("\n--- Welcome to the Console Coffee Shop ---");
        System.out.println("1. Order Espresso ($3.25)");
        System.out.println("2. Order Latte ($3.75");
        System.out.println("3. Order Cappuccino ($4.25)");
        System.out.println("4. View Current Order");
        System.out.println("5. Checkout & Exit");
    }

 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> order = new ArrayList<>();
        double total = 0.0;

        while (true) {
            displayMenu();
            System.out.print("Select an option (1-5): ");
            String choice = scanner.nextLine().trim();
while (true) {
            displayMenu();
            System.out.print("Select an option (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    order.add("Espresso");
                    total += 3.25;
                    System.out.println("Success! Added Espresso to your order.");
                    break;
                case "2":
                    order.add("Latte");
                    total += 3.75;
                    System.out.println("Success! Added Latte to your order.");
                    break;
                case "3":
                    order.add("Cappuccino");
                    total += 4.25;
                    System.out.println("Success! Added Cappuccino to your order.");
                    break;
                case "4":
                    if (order.isEmpty()) {
                        System.out.println("Your order is currently empty.");
                    } else {
                        System.out.printf("Current Order: %s | Total: $%.2f%n", String.join(", ", order), total);
                    }
                    break;
                case "5":
                    System.out.printf("%nThank you for your order! Final Total: $%.2f%n", total);
                    System.out.println("Exiting application...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid input. Please enter a number between 1 and 5.");
                    break;
            }
        }
    }
}
