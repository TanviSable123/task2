import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int round = 1;
        char playAgain;

        System.out.println("🎯 WELCOME TO NUMBER GUESSING GAME 🎯");

        do {
            int number = random.nextInt(100) + 1; // 1 to 100
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessed = false;

            System.out.println("\n--- Round " + round + " ---");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;
                    System.out.println("✅ Correct! You guessed it in " + attempts + " attempts.");
                    System.out.println("🏆 Points earned: " + points);
                    guessed = true;
                    break;
                } 
                else if (guess > number) {
                    System.out.println("📉 Too high!");
                } 
                else {
                    System.out.println("📈 Too low!");
                }
            }

            if (!guessed) {
                System.out.println("❌ Attempts over! The correct number was: " + number);
            }

            System.out.println("Total Score: " + totalScore);
            System.out.print("Do you want to play another round? (y/n): ");
            playAgain = sc.next().charAt(0);
            round++;

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("\n🎉 GAME OVER 🎉");
        System.out.println("Final Score: " + totalScore);
        System.out.println("Thank you for playing!");
        sc.close();
    }
}
