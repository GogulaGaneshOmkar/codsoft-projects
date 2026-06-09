import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int roundsWon = 0;
        int totalRounds = 0;
        String playAgain;

        do {
            totalRounds++;

            int number = random.nextInt(100) + 1; // Random number 1-100
            int maxAttempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\n=== NUMBER GAME ===");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                System.out.print("Attempt " + attempt + ": Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Congratulations! You guessed the correct number.");
                    System.out.println("Attempts used: " + attempt);
                    roundsWon++;
                    guessedCorrectly = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Too High!");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("You lost! The correct number was: " + number);
            }

            System.out.println("\nCurrent Score");
            System.out.println("Rounds Played: " + totalRounds);
            System.out.println("Rounds Won: " + roundsWon);

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n===== FINAL SCORE =====");
        System.out.println("Total Rounds Played: " + totalRounds);
        System.out.println("Total Rounds Won: " + roundsWon);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}