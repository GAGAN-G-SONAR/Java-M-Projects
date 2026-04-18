import java.util.*;

class Item {
    String name;
    double price;

    Item(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ShoppingCart {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Item> cart = new ArrayList<>();

    // ADD ITEM
    public static void addItem() {
        System.out.print("Enter item name: ");
        String name = sc.next();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        cart.add(new Item(name, price));
        System.out.println("Item added!");
    }

    // VIEW CART
    public static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\n--- Cart Items ---");
        for (int i = 0; i < cart.size(); i++) {
            Item item = cart.get(i);
            System.out.println((i + 1) + ". " + item.name + " - " + item.price);
        }
    }

    // REMOVE ITEM
    public static void removeItem() {
        viewCart();

        if (cart.isEmpty()) return;

        System.out.print("Enter item number to remove: ");
        int index = sc.nextInt();

        if (index > 0 && index <= cart.size()) {
            cart.remove(index - 1);
            System.out.println("Item removed!");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // TOTAL PRICE
    public static void totalPrice() {
        double sum = 0;

        for (Item i : cart) {
            sum += i.price;
        }

        System.out.println("Total Price: " + sum);
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== SHOPPING CART =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Cart");
            System.out.println("3. Remove Item");
            System.out.println("4. Total Price");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addItem(); break;
                case 2: viewCart(); break;
                case 3: removeItem(); break;
                case 4: totalPrice(); break;
                case 5:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}