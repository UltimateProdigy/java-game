import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int correctCount = 0;
        final int totalQuestions = 5;

        System.out.println("=== Simple Quiz Game ===");
        System.out.println("Type your answer using A, B, C, or D.\n");

        System.out.println("Q1) What is the output of 5 + 3 * 2?");
        System.out.println("A) 16");
        System.out.println("B) 11");
        System.out.println("C) 20");
        System.out.println("D) 8");
        String answer1 = readValidAnswer(scanner);

        if (answer1 != null) {
            switch (answer1.toUpperCase()) {
                case "B":
                    correctCount++;
                    break;
                default:
                    break;
            }
        }
        System.out.println();

        System.out.println("Q2) Which data type is used for whole numbers in Java?");
        System.out.println("A) int");
        System.out.println("B) double");
        System.out.println("C) boolean");
        System.out.println("D) char");
        String answer2 = readValidAnswer(scanner);

        if (answer2 != null) {
            switch (answer2.toUpperCase()) {
                case "A":
                    correctCount++;
                    break;
                default:
                    break;
            }
        }
        System.out.println();

        System.out.println("Q3) Which keyword is used to start a loop in Java?");
        System.out.println("A) if");
        System.out.println("B) switch");
        System.out.println("C) return");
        System.out.println("D) for");
        String answer3 = readValidAnswer(scanner);

        if (answer3 != null) {
            switch (answer3.toUpperCase()) {
                case "D":
                    correctCount++;
                    break;
                default:
                    break;
            }
        }
        System.out.println();

        System.out.println("Q4) What does the '==' operator do with primitives?");
        System.out.println("A) Compares memory addresses of objects");
        System.out.println("B) Assigns a value");
        System.out.println("C) Checks for value equality");
        System.out.println("D) Converts types automatically");
        String answer4 = readValidAnswer(scanner);

        if (answer4 != null) {
            switch (answer4.toUpperCase()) {
                case "C":
                    correctCount++;
                    break;
                default:
                    break;
            }
        }
        System.out.println();

        System.out.println("Q5) Which is a correct way to declare a constant in Java?");
        System.out.println("A) final int x = 10;");
        System.out.println("B) const int x = 10;");
        System.out.println("C) static int x = 10;");
        System.out.println("D) number int x = 10;");
        String answer5 = readValidAnswer(scanner);

        if (answer5 != null) {
            switch (answer5.toUpperCase()) {
                case "A":
                    correctCount++;
                    break;
                default:
                    break;
            }
        }
        System.out.println();


        double percentage = ((double) correctCount / totalQuestions) * 100;

        System.out.println("=== Quiz Complete ===");
        System.out.println("Correct Answers: " + correctCount + " out of " + totalQuestions);
        System.out.printf("Final Score: %.0f%%\n", percentage);

        scanner.close();
    }

    private static String readValidAnswer(Scanner scanner) {
        while (true) {
            System.out.print("Enter your answer (A, B, C, D): ");
            String input = scanner.nextLine().trim();

            if (input.length() != 1) {
                System.out.println("Invalid input. Please enter exactly one letter.");
                continue;
            }

            char ch = input.toUpperCase().charAt(0);

            if (ch == 'A' || ch == 'B' || ch == 'C' || ch == 'D') {
                return String.valueOf(ch);
            } else {
                System.out.println("Invalid input. Please enter A, B, C, or D only.");
            }
        }
    }
}