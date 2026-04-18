import java.util.*;

public class PasswordGen {

    static Scanner sc = new Scanner(System.in);

    // Character sets
    static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static final String NUMBERS = "0123456789";
    static final String SYMBOLS = "@#$%&*!";

    public static String generatePassword(int length, boolean useUpper, boolean useNumbers, boolean useSymbols) {
        String chars = LOWER;

        if (useUpper) chars += UPPER;
        if (useNumbers) chars += NUMBERS;
        if (useSymbols) chars += SYMBOLS;

        Random r = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = r.nextInt(chars.length());
            password.append(chars.charAt(index));
        }

        return password.toString();
    }

    public static void checkStrength(String password) {
        boolean hasUpper = false, hasNumber = false, hasSymbol = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSymbol = true;
        }

        if (password.length() >= 8 && hasUpper && hasNumber && hasSymbol) {
            System.out.println("Strength: Strong 💪");
        } else if (password.length() >= 6) {
            System.out.println("Strength: Medium ⚠️");
        } else {
            System.out.println("Strength: Weak ❌");
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== Password Generator ===");
            System.out.print("Enter password length: ");
            int length = sc.nextInt();

            System.out.print("Include uppercase? (true/false): ");
            boolean upper = sc.nextBoolean();

            System.out.print("Include numbers? (true/false): ");
            boolean numbers = sc.nextBoolean();

            System.out.print("Include symbols? (true/false): ");
            boolean symbols = sc.nextBoolean();

            String password = generatePassword(length, upper, numbers, symbols);

            System.out.println("Generated Password: " + password);
            checkStrength(password);

            System.out.print("\nGenerate another? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}