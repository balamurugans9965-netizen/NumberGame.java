import java.util.Random;
import java.util.Scanner;

 class NumberGame {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        int min = 1, max = 100;
        int maxAttempts = 5;
        int score = 0;
        char playAgain;

        do {
            int number = rand.nextInt(max) + min;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess the number between 1 toy 100");
            System.out.println("You have " + maxAttempts + " attempts");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = scan.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println(" Correct! You guessed the number.");
                    guessedCorrectly = true;
                    score++;
                    break;
                } else if (guess > number) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("you've used all attempts.");
                System.out.println("The correct number was: " + number);
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            playAgain = scan.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("\n Game Over");
        System.out.println("Your Final Score: " + score);

        scan.close();
    }
}
