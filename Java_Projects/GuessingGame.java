import java.util.Scanner;
import java.util.Random;

public class GuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int maxNumber = 100;
        int maxAttempts = 7;
        int secretNumber = random.nextInt(maxNumber) + 1;
        int attemptsMade = 0;
        int userGuess;
        boolean hasGuessedCorrectly = false;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and " + maxNumber + ".");
        System.out.println("You have " + maxAttempts + " attempts to guess it.");
        System.out.println("---");

        while (attemptsMade < maxAttempts && !hasGuessedCorrectly) {
            attemptsMade++;

            System.out.print("Attempt " + attemptsMade + ": Enter your guess: ");

            if (scanner.hasNextInt()) {
                userGuess = scanner.nextInt();
                
                if (userGuess == secretNumber) {
                    hasGuessedCorrectly = true;
                    System.out.println("Congratulations! You guessed the number " + secretNumber + " in " + attemptsMade + " attempts.");
                } else if (userGuess < secretNumber) {
                    System.out.println("Your guess is too LOW. Try again.");
                } else {
                    System.out.println("Your guess is too HIGH. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
            }
        }
        
        if (!hasGuessedCorrectly) {
            System.out.println("\nGame Over! You ran out of attempts.");
            System.out.println("The secret number was: " + secretNumber);
        }

        scanner.close();
    }
}