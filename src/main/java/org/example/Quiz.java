package org.example;

import java.util.*;

public class Quiz {
    private List<Question> questions;
    private int score = 0; // This must track correct answers [cite: 84]
    private Scanner scanner = new Scanner(System.in);

    public Quiz(List<Question> questions) {
        this.questions = questions;
    }

    public void start() {
        System.out.println("--- Indian History Quiz Starting ---");
        for (int i = 0; i < questions.size(); i++) {
            presentQuestion(i + 1, questions.get(i));
        }
        displayResult(); // Show final score summary [cite: 85]
    }

    private void presentQuestion(int num, Question q) {
        System.out.println("\nQ" + num + ": " + q.getQuestionText());
        String[] opts = q.getOptions();
        for (int i = 0; i < opts.length; i++) {
            System.out.println((i + 1) + ". " + opts[i]);
        }

        long startTime = System.currentTimeMillis();
        System.out.print("Your answer (1-4): ");

        // Capture input
        String input = scanner.next();
        long endTime = System.currentTimeMillis();

        // Check if answered within 20 seconds (increased to ensure you have time)
        if ((endTime - startTime) > 20000) {
            System.out.println("TOO SLOW! Time limit exceeded.");
        } else {
            try {
                int userChoice = Integer.parseInt(input.trim());
                // Adjusting index: user types 1-4, we compare with stored index (0-3) + 1
                if (userChoice == (q.getCorrectAnswerIndex() + 1)) {
                    System.out.println("CORRECT!");
                    this.score = this.score + 1; // Explicitly update the global score variable
                } else {
                    System.out.println("WRONG! Correct was: " + (q.getCorrectAnswerIndex() + 1));
                }
            } catch (Exception e) {
                System.out.println("INVALID INPUT. Use numbers 1-4.");
            }
        }
    }

    private void displayResult() {
        System.out.println("\n--- FINAL RESULT ---");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + this.score); // This should now reflect the score [cite: 85]
    }
}
