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
