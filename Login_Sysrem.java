import java.util.*;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

public class LoginSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();

    // REGISTER USER
    public static void register() {
        System.out.print("Enter new username: ");
        String username = sc.nextLine();

        // check if exists
        for (User u : users) {
            if (u.username.equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        users.add(new User(username, password));
        System.out.println("Registration successful!");
    }

    // LOGIN USER
    public static void login() {
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            boolean found = false;

            for (User u : users) {
                if (u.username.equals(username) && u.password.equals(password)) {
                    System.out.println("Login successful! Welcome " + username);
                    found = true;
                    break;
                }
            }

            if (found) return;

            attempts--;
            System.out.println("Invalid credentials! Attempts left: " + attempts);
        }

        System.out.println("Account locked due to too many failed attempts.");
    }

    // VIEW USERS (ADMIN FEATURE)
    public static void viewUsers() {
        System.out.println("\nRegistered Users:");
        for (User u : users) {
            System.out.println("- " + u.username);
        }
    }

    // MAIN MENU
    public static void main(String[] args) {

        // default admin user
        users.add(new User("admin", "1234"));

        while (true) {
            System.out.println("\n===== LOGIN SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Users (Admin)");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: register(); break;
                case 2: login(); break;
                case 3: viewUsers(); break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}