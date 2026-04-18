import java.util.*;

public class SnakeLadder {

    static final int WIN = 100;
    static Map<Integer, Integer> snakes = new HashMap<>();
    static Map<Integer, Integer> ladders = new HashMap<>();

    public static void initBoard() {
        // Snakes (head -> tail)
        snakes.put(99, 10);
        snakes.put(70, 50);
        snakes.put(52, 42);
        snakes.put(25, 5);

        // Ladders (start -> end)
        ladders.put(6, 25);
        ladders.put(11, 40);
        ladders.put(60, 85);
        ladders.put(46, 90);
    }

    public static int rollDice(Random r) {
        return r.nextInt(6) + 1;
    }

    public static int movePlayer(int position, int dice) {
        if (position + dice > WIN) {
            System.out.println("Need exact number to win!");
            return position;
        }

        position += dice;
        System.out.println("Moved to: " + position);

        // Check ladder
        if (ladders.containsKey(position)) {
            System.out.println("Climbed ladder!");
            position = ladders.get(position);
        }

        // Check snake
        else if (snakes.containsKey(position)) {
            System.out.println("Bitten by snake!");
            position = snakes.get(position);
        }

        return position;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        initBoard();

        int p1 = 0, p2 = 0;
        boolean player1Turn = true;

        System.out.println("=== Snake and Ladder Game ===");

        while (true) {
            System.out.println("\nPress Enter to roll dice...");
            sc.nextLine();

            int dice = rollDice(r);
            System.out.println("Dice: " + dice);

            if (player1Turn) {
                System.out.println("Player 1 turn");
                p1 = movePlayer(p1, dice);
                System.out.println("Player 1 position: " + p1);

                if (p1 == WIN) {
                    System.out.println("🎉 Player 1 Wins!");
                    break;
                }
            } else {
                System.out.println("Player 2 turn");
                p2 = movePlayer(p2, dice);
                System.out.println("Player 2 position: " + p2);

                if (p2 == WIN) {
                    System.out.println("🎉 Player 2 Wins!");
                    break;
                }
            }

            player1Turn = !player1Turn;
        }

        sc.close();
    }
}