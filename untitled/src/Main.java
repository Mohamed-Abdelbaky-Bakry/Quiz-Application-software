import java.util.Scanner;

public class Main {
    private static final String[][] questions = {
            {"What is the capital of France?", "1. Paris", "2. London", "3. Berlin", "4. Madrid", "1"},
            {"What is the largest planet in our Solar System?", "1. Earth", "2. Jupiter", "3. Mars", "4. Saturn", "2"},
            {"Which language is primarily spoken in Brazil?", "1. Spanish", "2. Portuguese", "3. English", "4. French", "2"},
            {"What is the chemical symbol for water?", "1. CO2", "2. H2O", "3. O2", "4. NaCl", "2"},
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            displayQuestion(questions[i], i);
            int userAnswer = getUserAnswer(scanner, questions[i]);
            boolean isCorrect = checkAnswer(questions[i], userAnswer);
            if (isCorrect) {
                score++;
            }
            displayFeedback(isCorrect, questions[i]);
        }

        displayFinalScore(score, questions.length);
        scanner.close();
    }

    private static void displayQuestion(String[] question, int questionNumber) {
        System.out.println("Question " + (questionNumber + 1) + ": " + question[0]);
        for (int i = 1; i < question.length - 1; i++) {
            System.out.println(question[i]);
        }
    }

    private static int getUserAnswer(Scanner scanner, String[] question) {
        int numOptions = question.length - 2;
        int userAnswer;

        while (true) {
            System.out.print("Enter your answer (1-" + numOptions + "): ");
            if (scanner.hasNextInt()) {
                userAnswer = scanner.nextInt();
                scanner.nextLine();

                if (userAnswer >= 1 && userAnswer <= numOptions) {
                    return userAnswer;
                } else {
                    System.out.println("Invalid number! Try again.");
                }
            } else {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    private static boolean checkAnswer(String[] question, int userAnswer) {
        int correctAnswer = Integer.parseInt(question[question.length - 1]);
        return userAnswer == correctAnswer;
    }

    private static void displayFeedback(boolean isCorrect, String[] question) {
        int correctAnswerIndex = Integer.parseInt(question[question.length - 1]);
        if (isCorrect) {
            System.out.println(" Correct!\n");
        } else {
            System.out.println(" Wrong! The correct answer was " + question[correctAnswerIndex] + ".\n");
        }
    }

    private static void displayFinalScore(int score, int totalQuestions) {
        System.out.println("Quiz Completed!");
        System.out.println("Your final score is: " + score + " out of " + totalQuestions);
    }
}
