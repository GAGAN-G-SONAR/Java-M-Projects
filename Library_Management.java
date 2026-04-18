import java.util.*;

class Library {
    static HashMap<String, Boolean> books = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    // ADD BOOK
    public static void addBook() {
        System.out.print("Enter book name: ");
        String name = sc.nextLine();

        if (books.containsKey(name)) {
            System.out.println("Book already exists.");
        } else {
            books.put(name, true);
            System.out.println("Book added successfully!");
        }
    }

    // VIEW BOOKS
    public static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n--- Library Books ---");
        for (String book : books.keySet()) {
            String status = books.get(book) ? "Available" : "Issued";
            System.out.println(book + " - " + status);
        }
    }

    // ISSUE BOOK
    public static void issueBook() {
        System.out.print("Enter book name to issue: ");
        String name = sc.nextLine();

        if (books.containsKey(name)) {
            if (books.get(name)) {
                books.put(name, false);
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book already issued.");
            }
        } else {
            System.out.println("Book not found.");
        }
    }

    // RETURN BOOK
    public static void returnBook() {
        System.out.print("Enter book name to return: ");
        String name = sc.nextLine();

        if (books.containsKey(name)) {
            if (!books.get(name)) {
                books.put(name, true);
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book was not issued.");
            }
        } else {
            System.out.println("Book not found.");
        }
    }

    // DELETE BOOK
    public static void removeBook() {
        System.out.print("Enter book name to remove: ");
        String name = sc.nextLine();

        if (books.containsKey(name)) {
            books.remove(name);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found.");
        }
    }

    // MENU
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice;

            try {
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer
            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                case 5: removeBook(); break;
                case 6: 
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}