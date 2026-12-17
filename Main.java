import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String[] questions = {
        "Which keyword is used to create a class in Java?",
        "Which method is the entry point of a Java program?",
        "Which data type stores whole numbers?",
        "Which keyword is used to inherit a class?",
        "Which collection allows duplicate elements?"
    };

    static String[][] options = {
        {"A. create", "B. class", "C. define", "D. object"},
        {"A. start()", "B. run()", "C. main()", "D. execute()"},
        {"A. int", "B. String", "C. boolean", "D. char"},
        {"A. implements", "B. extends", "C. inherits", "D. super"},
        {"A. HashSet", "B. TreeSet", "C. ArrayList", "D. None"}
    };

    static char[] answers = {'B', 'C', 'A', 'B', 'C'};

    public static void main(String[] args) {

        boolean playAgain = true;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ APPLICATION");
        System.out.println("================================");

        while (playAgain) {

            int score = 0;
            char[] userAnswers = new char[questions.length];

            for (int i = 0; i < questions.length; i++) {

                System.out.println("\nQuestion " + (i + 1) + ": "
                        + questions[i]);

                for (String option : options[i]) {
                    System.out.println(option);
                }

                char choice;

                while (true) {
                    System.out.print("Enter your answer (A/B/C/D): ");
                    String input = sc.nextLine().trim().toUpperCase();

                    if (input.length() == 1 &&
                            input.charAt(0) >= 'A' &&
                            input.charAt(0) <= 'D') {
                        choice = input.charAt(0);
                        break;
                    }

                    System.out.println(
                            "Invalid input! Please enter A, B, C or D.");
                }

                userAnswers[i] = choice;

                if (choice == answers[i]) {
                    System.out.println("Correct answer!");
                    score++;
                } else {
                    System.out.println("Incorrect answer!");
                }
            }

            double percentage = (score * 100.0) / questions.length;

            System.out.println("\n================================");
            System.out.println("           QUIZ RESULT");
            System.out.println("================================");

            System.out.println("Total Questions : " + questions.length);
            System.out.println("Correct Answers: " + score);
            System.out.println("Wrong Answers  : "
                    + (questions.length - score));

            System.out.printf("Percentage     : %.2f%%\n", percentage);

            if (percentage >= 80) {
                System.out.println("Performance: Excellent!");
            } else if (percentage >= 50) {
                System.out.println("Performance: Good!");
            } else {
                System.out.println("Performance: Keep Practicing!");
            }

            System.out.println("\n----- ANSWER REVIEW -----");

            for (int i = 0; i < questions.length; i++) {
                System.out.println("Q" + (i + 1)
                        + " | Your answer: " + userAnswers[i]
                        + " | Correct answer: " + answers[i]);
            }

            System.out.print("\nDo you want to play again? (Y/N): ");
            String response = sc.nextLine().trim();

            playAgain = response.equalsIgnoreCase("Y");
        }

        System.out.println(
                "\nThank you for using Java Quiz Application!");
        sc.close();
    }
}
