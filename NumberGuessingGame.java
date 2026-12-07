import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("================================");

        do {
            int number = random.nextInt(100) + 1;
            int attempts = 7;
            boolean won = false;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 7 attempts!");

            while (attempts > 0) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Congratulations! Correct guess!");
                    score += attempts * 10;
                    won = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }

                attempts--;
                System.out.println("Attempts remaining: " + attempts);
            }

            if (!won) {
                System.out.println("\nGame Over! The number was: " + number);
            }

            System.out.println("Your score: " + score);

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for playing!");
        System.out.println("Final Score: " + score);

        sc.close();
    }
}