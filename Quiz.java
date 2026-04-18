import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public boolean askQuestion(Scanner sc) {
        System.out.println("\n" + question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        System.out.print("Your answer: ");
        int userAnswer = sc.nextInt();

        return userAnswer == correctAnswer;
    }
}

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create questions
        ArrayList<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "2 + 2 = ?",
                new String[]{"3", "4", "5", "6"},
                2
        ));

        questions.add(new Question(
                "Java is a ___?",
                new String[]{"Language", "Car", "Animal", "Food"},
                1
        ));

        questions.add(new Question(
                "5 * 3 = ?",
                new String[]{"10", "15", "20", "25"},
                2
        ));

        int score = 0;

        System.out.println("=== Welcome to Quiz Game ===");

        // Ask all questions
        for (Question q : questions) {
            if (q.askQuestion(sc)) {
                System.out.println("Correct ✅");
                score++;
            } else {
                System.out.println("Wrong ❌");
            }
        }

        // Final score
        System.out.println("\nYour Score: " + score + "/" + questions.size());

        // Performance message
        if (score == questions.size()) {
            System.out.println("Excellent! 🎉");
        } else if (score >= questions.size() / 2) {
            System.out.println("Good job 👍");
        } else {
            System.out.println("Better luck next time!");
        }

        sc.close();
    }
}