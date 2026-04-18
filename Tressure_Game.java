import java.util.*;

public class Adventure {

    static Scanner sc = new Scanner(System.in);
    static boolean hasSword = false;
    static boolean hasKey = false;

    public static void startGame() {
        System.out.println("=== Welcome to the Adventure Game ===");
        System.out.println("You wake up in a dark forest...");
        forest();
    }

    public static void forest() {
        System.out.println("\nYou see two paths:");
        System.out.println("1. Go left (towards a cave)");
        System.out.println("2. Go right (towards a river)");

        int choice = sc.nextInt();

        if (choice == 1) {
            cave();
        } else if (choice == 2) {
            river();
        } else {
            System.out.println("Invalid choice!");
            forest();
        }
    }

    public static void cave() {
        System.out.println("\nYou enter a dark cave...");
        System.out.println("You find a sword!");

        hasSword = true;

        System.out.println("1. Go deeper");
        System.out.println("2. Go back");

        int choice = sc.nextInt();

        if (choice == 1) {
            dragon();
        } else {
            forest();
        }
    }

    public static void river() {
        System.out.println("\nYou reach a river...");
        System.out.println("You see a key near the bank.");

        hasKey = true;

        System.out.println("1. Cross river");
        System.out.println("2. Go back");

        int choice = sc.nextInt();

        if (choice == 1) {
            castle();
        } else {
            forest();
        }
    }

    public static void dragon() {
        System.out.println("\nA dragon appears!");

        if (hasSword) {
            System.out.println("You fight the dragon with your sword and win!");
            castle();
        } else {
            System.out.println("You have no weapon... You lose!");
            gameOver();
        }
    }

    public static void castle() {
        System.out.println("\nYou reach a locked castle.");

        if (hasKey) {
            System.out.println("You use the key and enter!");
            System.out.println("🎉 You found the treasure. You win!");
        } else {
            System.out.println("The door is locked. You need a key.");
            forest();
        }
    }

    public static void gameOver() {
        System.out.println("\nGame Over!");
        System.out.println("1. Restart");
        System.out.println("2. Exit");

        int choice = sc.nextInt();

        if (choice == 1) {
            hasSword = false;
            hasKey = false;
            startGame();
        } else {
            System.out.println("Thanks for playing!");
        }
    }

    public static void main(String[] args) {
        startGame();
    }
}